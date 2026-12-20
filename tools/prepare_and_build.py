import pathlib
import shutil
import subprocess
import zipfile

ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC_DIR = ROOT / "dev" / "src" / "universal-pokemon-randomizer-zx-4.6.1" / "src"
if not SRC_DIR.exists():
    # Support running directly inside the standalone git repository root
    SRC_DIR = ROOT / "src"
DECOMP_GUI = ROOT / "dev" / "decompiled_gui2" / "com" / "dabomstew" / "pkrandom" / "newgui" / "NewRandomizerGUI.java"
ORIG_GUI = SRC_DIR / "com" / "dabomstew" / "pkrandom" / "newgui" / "NewRandomizerGUI.java"
BUILD_OUT = ROOT / "dev" / "build_out"
LOCAL_JAVAC = ROOT / "dev" / "jdk8" / "jdk8u514-b01" / "bin" / "javac.exe"
JAVAC = LOCAL_JAVAC if LOCAL_JAVAC.exists() else pathlib.Path(shutil.which("javac") or "javac")
BASE_JAR = ROOT / "PokeRandoZX.jar"
NEWGUI_DIR = SRC_DIR / "com" / "dabomstew" / "pkrandom" / "newgui"
EN_BUNDLE = NEWGUI_DIR / "Bundle_en.properties"
IT_BUNDLE = NEWGUI_DIR / "Bundle_it.properties"
DEFAULT_BUNDLE = NEWGUI_DIR / "Bundle.properties"
GAS_LOGO = NEWGUI_DIR / "gaslogo3.png"
OUT_JAR = ROOT / "dev" / "PokeRandoZX_built.jar"


def inject_setup_ui_if_needed():
    orig_text = ORIG_GUI.read_text(encoding="utf-8")
    if "$$$setupUI$$$" in orig_text:
        print("NewRandomizerGUI.java already has $$$setupUI$$$.")
        return

    decomp_lines = DECOMP_GUI.read_text(encoding="utf-8").splitlines()
    start_idx = next(
        i for i, l in enumerate(decomp_lines)
        if "void $$$setupUI$$$()" in l
    )
    end_idx = next(
        i for i, l in enumerate(decomp_lines[start_idx:], start_idx)
        if l.strip().startswith("private static enum SaveType")
    )
    generated_block = "\n".join(decomp_lines[start_idx:end_idx])
    generated_block = generated_block.replace("/* synthetic */ ", "")

    # Add missing imports for FontUIResource, StyleContext, uiDesigner
    import_anchor = "import javax.swing.border.TitledBorder;"
    extra_imports = (
        "import javax.swing.border.TitledBorder;\n"
        "import javax.swing.plaf.FontUIResource;\n"
        "import javax.swing.text.StyleContext;\n"
        "import com.intellij.uiDesigner.core.*;"
    )
    assert import_anchor in orig_text
    orig_text = orig_text.replace(import_anchor, extra_imports, 1)

    # Call $$$setupUI$$$() at start of constructor
    ctor_anchor = "    public NewRandomizerGUI() {\n"
    assert ctor_anchor in orig_text
    orig_text = orig_text.replace(
        ctor_anchor,
        "    public NewRandomizerGUI() {\n        $$$setupUI$$$();\n",
        1,
    )

    # Insert generated methods right before final closing brace
    last_brace = orig_text.rfind("}")
    assert last_brace != -1
    patched = orig_text[:last_brace] + "\n" + generated_block + "\n}\n"
    ORIG_GUI.write_text(patched, encoding="utf-8")
    print("Injected $$$setupUI$$$ into NewRandomizerGUI.java cleanly.")


def compile_all():
    if BUILD_OUT.exists():
        for p in sorted(BUILD_OUT.rglob("*"), reverse=True):
            if p.is_file():
                p.unlink()
            elif p.is_dir():
                p.rmdir()
    BUILD_OUT.mkdir(parents=True, exist_ok=True)

    unchanged_forms = {"BatchRandomizationSettingsDialog.java", "NewGenerationLimitDialog.java"}
    files = [str(p) for p in SRC_DIR.rglob("*.java") if p.name not in unchanged_forms]
    argfile = ROOT / "dev" / "sources_all.txt"
    argfile.write_text("\n".join(files), encoding="utf-8")
    print(f"Compiling {len(files)} Java files...")

    res = subprocess.run(
        [
            str(JAVAC),
            "-encoding", "UTF-8",
            "-cp", str(BASE_JAR),
            "-d", str(BUILD_OUT),
            f"@{argfile}",
        ],
        capture_output=True,
        text=True,
    )
    if res.stdout:
        print(res.stdout)
    if res.stderr:
        print(res.stderr)
    if res.returncode != 0:
        raise RuntimeError(f"javac failed with exit code {res.returncode}")

    compiled = list(BUILD_OUT.rglob("*.class"))
    print(f"Compilation succeeded! Generated {len(compiled)} .class files.")


def pack_jar():
    compiled_map = {}
    for p in BUILD_OUT.rglob("*.class"):
        rel = p.relative_to(BUILD_OUT).as_posix()
        compiled_map[rel] = p.read_bytes()

    with zipfile.ZipFile(BASE_JAR, "r") as zin, zipfile.ZipFile(OUT_JAR, "w", zipfile.ZIP_DEFLATED) as zout:
        seen = set()
        for info in zin.infolist():
            name = info.filename
            if name in compiled_map:
                zout.writestr(name, compiled_map[name])
                seen.add(name)
            elif name.endswith(".class") and any(name.startswith(prefix) for prefix in (
                "com/dabomstew/pkrandom/newgui/BatchRandomizationSettingsDialog",
                "com/dabomstew/pkrandom/newgui/NewGenerationLimitDialog",
                "com/intellij/uiDesigner/core/",
            )):
                zout.writestr(info, zin.read(name))
                seen.add(name)
            elif name.startswith("com/dabomstew/pkrandom/newgui/Bundle") and name.endswith(".properties"):
                continue
            elif name == "com/dabomstew/pkrandom/newgui/gaslogo3.png":
                continue
            elif not name.endswith(".class"):
                zout.writestr(info, zin.read(name))
                seen.add(name)

        base_en = EN_BUNDLE if EN_BUNDLE.exists() else DEFAULT_BUNDLE
        if DEFAULT_BUNDLE.exists():
            zout.writestr("com/dabomstew/pkrandom/newgui/Bundle.properties", DEFAULT_BUNDLE.read_bytes())
        elif base_en.exists():
            zout.writestr("com/dabomstew/pkrandom/newgui/Bundle.properties", base_en.read_bytes())
        if EN_BUNDLE.exists():
            zout.writestr("com/dabomstew/pkrandom/newgui/Bundle_en.properties", EN_BUNDLE.read_bytes())
        if IT_BUNDLE.exists():
            zout.writestr("com/dabomstew/pkrandom/newgui/Bundle_it.properties", IT_BUNDLE.read_bytes())
        if GAS_LOGO.exists():
            zout.writestr("com/dabomstew/pkrandom/newgui/gaslogo3.png", GAS_LOGO.read_bytes())

        # Write any new anonymous/inner classes created by javac
        for rel, data in sorted(compiled_map.items()):
            if rel not in seen:
                zout.writestr(rel, data)

    with zipfile.ZipFile(OUT_JAR, "r") as zchk:
        assert zchk.testzip() is None
        print(f"Packed {OUT_JAR} ({len(zchk.infolist())} entries, {OUT_JAR.stat().st_size} bytes)")


if __name__ == "__main__":
    inject_setup_ui_if_needed()
    compile_all()
    pack_jar()
