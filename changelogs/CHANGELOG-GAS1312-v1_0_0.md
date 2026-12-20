# Changelog — Universal Pokemon Randomizer ZX-GAS1312

## v1.0.0 (2026-12-20) — Enhanced Fork by GAS1312 (based on UPR ZX v4.6.1)

### Highlights
- Bilingual UI (**Italiano** & **English**) switchable live in *General Options* and saved in `config.ini` (`language=it|en`), including dynamic `MiscTweak` localization.
- Added **GAS1312** pixel-art logo (`gaslogo3.png`) in the bottom footer next to the version label, updated credits in GUI/logs/`README.md`, and bumped internal version to `323` (`v1.0.0`) with backwards-safe `SettingsUpdater` buffer handling.
- Added **Professor Intro Pokémon selector** (*Unchanged*, *Random*, *Match 1st Starter*, *Specific Pokémon*) across supported Gen 1–6 games, and fixed *Pokémon Emerald* ignoring forced intro Pokémon.

### Gameplay & Randomizer Options
- **Starters**: Same-Type Base (with type dropdown), 3-way Type Triangle, No Evolutions, per-slot filters (Type / Generation / Evolutions) enabled on both *Random (completely)* and *Custom*, plus *Set All Random* button.
- **Wild Encounters**: *Keep Legendaries Separate* and *Evolution Stage* filter (*All Stages*, *First Stage Only*, *Match Original Stage*) with safe fallback.
- **Trainers & Gen 7 Totems/Allies**: *Keep Legendaries Separate* and *Evolution Stage* dropdown (*All Stages*, *Base->Base / Single->Single*, *Match All 4 Stages*), persisted in `"ZX"` v2 settings serialization.
- **Quality of Life & Presets**: *Early Game Move Safety*, *Guarantee TMs in Shops*, *Export Spoiler-Free Level Caps* (`*_level_caps.txt`), and 4 one-click presets (*Classic Nuzlocke*, *Hardcore Anti-Grind*, *Total Chaos*, *Vanilla+*).
