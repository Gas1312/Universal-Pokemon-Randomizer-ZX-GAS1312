# Universal Pokemon Randomizer ZX-GAS1312 (`v1.0.0`)

An enhanced, bilingual (**Italiano / English**) fork of **Universal Pokemon Randomizer ZX v4.6.1**, created and expanded by **GAS1312**.

---

## What's New in GAS1312 Edition (`v1.0.0`)

- **Dual Language Interface (Italiano / English)**: switch languages live from *General Options* (`Opzioni Generali`) without losing your loaded ROM or settings; saved automatically in `config.ini` (`language=it|en`).
- **Expanded Starter Options**:
  - **Random (Same-Type Base)**: pick 3 base Pokémon with evolutions sharing a selected primary/secondary type.
  - **Random (Type Triangle)**: maintains an effective 3-way weakness cycle using the active type chart.
  - **Random (No Evolutions)**: 3 single-stage starters (preferring non-legendary).
  - **Per-Slot Starter Filters** (*Type*, *Generation*, *Evolutions*): active both under *Random (completely)* and *Custom*, plus a 1-click **Set All Random** button.
- **Wild Encounters Improvements**:
  - **Keep Legendaries Separate**: keeps Legendaries / Ultra Beasts separated from standard Pokémon.
  - **Evolution Stage Filter**: *All Stages*, *First Stage Only*, or *Match Original Stage* (with safe cascading fallback).
- **Opponents (Trainers & Gen 7 Totems / Allies)**:
  - **Keep Legendaries Separate**: prevents common opponent Pokémon from turning into Legendaries and vice versa (combinable with *Don't Use Legendaries*).
  - **Evolution Stage Filter**: *All Stages*, *Base -> Base, Single -> Single*, or *Match All 4 Stages* (Base, Single, Middle, Final).
- **Professor Intro Selector (Gen 1–6)**: *Unchanged*, *Random*, *Match 1st Starter*, or *Specific Pokemon* (now also fixed for *Pokémon Emerald*).
- **Quality of Life & Nuzlocke Features**:
  - **Early Game Move Safety**: replaces early self-KO/suicide moves (<= Lv 15) and guarantees a usable damaging move by Lv 5.
  - **Guarantee TMs in Shops**: ensures randomized shops stock purchasable TMs.
  - **Spoiler-Free Level Caps**: exports boss/Totem level caps to `*_level_caps.txt` respecting level modifiers without spoiling teams.
  - **1-Click Presets**: *Classic Nuzlocke*, *Hardcore Anti-Grind*, *Total Chaos*, and *Vanilla+*.

---

## Credits & Acknowledgements

This fork stands on the shoulders of the original creators and the UPR community:

- **Enhanced & Modified by:** **GAS1312** (2026) — custom features, bilingual IT/EN localization, GUI enhancements, and `v1.0.0` release.
- **Based on *Universal Pokemon Randomizer ZX* by:** **Ajarmar** and the **UPR-ZX Team**, with significant contributions from **darkeye** and **cleartonic**.  
  Original repository: <https://github.com/Ajarmar/universal-pokemon-randomizer-zx>
- **Originally based on *Universal Pokemon Randomizer* by:** **Dabomstew**.  
  Original site: <http://pokehacks.dabomstew.com/randomizer/>
- **Code Tweaks & Patch Credits** (preserved from UPR / UPR-ZX): **Mountebank** (*Nerf X Accuracy*), **Revo**, **Kaphotics**, and community contributors for Gen 6/7 codes.

Thank you to all original authors and contributors for keeping the project open source under GPLv3!

---

## How to Run (End Users)

1. Download the latest release ZIP from the [Releases page](https://github.com/Gas1312/Universal-Pokemon-Randomizer-ZX-GAS1312/releases) and extract it to a folder.
2. Make sure **Java 8 (64-bit)** (or compatible JRE) is installed.
3. Launch using the script for your OS (required for 3DS games):
   - **Windows**: `launcher_WINDOWS.bat`
   - **macOS**: `launcher_MAC.command`
   - **Linux / Unix**: `launcher_UNIX.sh`

## Building from Source

- See the [UPR-ZX build notes](https://github.com/Ajarmar/universal-pokemon-randomizer-zx/wiki/Building-Universal-Pokemon-Randomizer-ZX) for IDE/form setup (NetBeans / IntelliJ GUI Designer).
- Compiled resource bundles (`Bundle.properties`, `Bundle_en.properties`, `Bundle_it.properties`) and `gaslogo3.png` live in `src/com/dabomstew/pkrandom/newgui/`.

---

## License & Legal

Licensed under the **GNU General Public License v3.0 (GPLv3)** — see [LICENSE.txt](LICENSE.txt).  
Pokémon and all associated names are trademarks and © Nintendo / Creatures Inc. / GAME FREAK inc.  
**This repository contains source code and tooling only — NO ROMs or copyrighted game files are included or distributed.**
