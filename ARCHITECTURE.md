# Architecture

Trails & Tales Backport brings Minecraft 1.20.x (1.20 through 1.20.6) to 1.12.2. The plan is in
[docs/PLAN.md](docs/PLAN.md); this file only says where things are.

Code: `src/main/java/com/exiledradio/trailsandtalesbackport/`. Entry points: `TrailsAndTalesBackport` (the `@Mod`
class) and `ModConfig` (`config/trailsandtalesbackport.cfg`).

## Layout

| Class | Path |
| --- | --- |
| `ModConfig` | `ModConfig.java` (top level) |
| `Content` | `common/Content.java` |
| `ClientSetup` | `client/ClientSetup.java` |
| `Owners` | `common/Owners.java` |
| `NetworkHandler` | `network/NetworkHandler.java` |
| `LookAndFeel` | `lookfeel/LookAndFeel.java` |

Other top-level classes:

- `PatchCheck`: the release-jar check (`-Dtrailsandtalesbackport.loadPatched=true`), see [docs/PATCHES.md](docs/PATCHES.md).
- `TrailsAndTalesBackport.BIOME_WEIGHTS`: registers this mod's biomes with Backport Core's one `biomes.weights` list and reads
  them (Core 1.6.0 `worldgen.BiomeWeights`, set on Core's Biome Weights page).

Also in `common/`: `Compat` (composting), `Vibrations` (game event calls), `BlockPotted`, and `common/wood/`, the
wood set code shared by cherry and bamboo. No `ConfigMigration` or `GuiHandler`.

## Features

| Package | What it is | Vanilla version |
| --- | --- | --- |
| `cherry` | Cherry wood, leaves, saplings, pink petals | 1.20 |
| `bamboo` | Bamboo wood set; `bamboo.plant` is the copy of the bamboo plant | 1.20 (plant 1.14) |
| `boat` | Cherry boats, bamboo rafts, chest boats | 1.20 |
| `biome` | Cherry grove | 1.20 |
| `hangingsign` | Hanging signs and the chain copy | 1.20 |
| `sign` | 1.20's sign changes | 1.20 |
| `woodcopy` | Copies of the stripped logs and wood for hanging sign recipes | 1.13 (copy) |
| `bookshelf` | Chiseled bookshelf | 1.20 |
| `archaeology` | Brush, suspicious blocks, sherds, decorated pot | 1.20 |
| `structure` | Trail ruins, archaeology in desert pyramids, wells and ocean ruins, Relic | 1.20 |
| `sniffer` | Sniffer, egg, torchflower, pitcher plant | 1.20 |
| `camel` | Camels | 1.20 |
| `smithing` | Smithing templates, armor trims; `smithing.copy` for the copies | 1.20 |
| `armadillo` | Armadillo and scutes | 1.20.5 |
| `wolf` | Wolf armor, variants, tamed wolf changes | 1.20.5 |
| `sculk` | Calibrated sculk sensor and the sculk sensor copy | 1.20 |
| `heads` | Piglin head, heads on note blocks | 1.20 |
| `misc` | Death messages, step sounds | 1.20 |
| `music` | Biome music | 1.20 |
| `mechanics` | Changes to existing behavior (mechanics audit), bat model | 1.20-1.20.5 |
| `effectparticles` | Per-effect particles | 1.20.5 |
| `presentation1205` | Chunk toasts, low disk space, world recovery, Viossa | 1.20.5 |
| `lookfeel` | Look and feel (most of it is Core's now) | - |
| `asm` | Coremod | - |
| `client` | `ClientSetup` | - |
| `common` | Content, owners, compat, wood set code | - |
| `network` | Packets | - |
| `migrate` | Pairs with the other mod that adds some of the same blocks | - |

## What comes from Backport Core

From the imports of `com.exiledradio.backportcore`:

- `gameevent.*`: game events and vibrations (sculk sensors, `common/Vibrations`).
- `structure.*`: jigsaw and template structures (trail ruins).
- `presentation.*`: look system, options, `Look120`, 1.20.5 screens.
- `waterlog.*`: waterlogging.
- `smithing.*`: smithing templates, armor trims, upgrades.
- `ownership.*`: block and item ownership (`common/Owners`).
- `boat.*`: boats and chest boats.
- `locate.*`: `/locate` for biomes and structures.
- `worldgen.FlatWorlds`, `terrain.*`: superflat and world heights.
- `migrate.*`, `duplicate.DuplicateBlocks`: the other-mod tables (`migrate/FutureMcPairs`).
- `pose.client.*`: player poses (brush).
- `settings.Setting`, `mechanics.AgeLockable`, `creative.CreativePlacement`.

See [Core's API](https://github.com/ExiledRadio/BackportCore/blob/main/docs/API.md).

## Moving into Core 1.6.0

- Q2 (coremod helpers, merged into Core `release-1128`; this repo's branch `claude/q2-asm-helpers` not merged yet):
  `asm/Asm` is trimmed to `LOG`, `APPLIED` and `applied()` (the self-tests read `APPLIED`); the helpers come from
  Core's `asm.AsmUtil`. `PatchCheck` calls Core's `util.PatchCheck.verifyPatchedClasses`.
- Q3 (merged into Core `release-1128`; this repo's branch `claude/q3-helpers` not merged yet): cherry and bamboo
  (`common/wood/WoodSet`) become Core `wood.WoodSet` calls; `boat/BoatWood` is replaced by Core's `boat.BoatItems`;
  `BiomeWeights` becomes Core's `worldgen.BiomeWeights`; `common/Compat` (composting) goes to Core's
  `compat.Composting`.

## Coremod

Loading plugin: `asm/TrailsAndTalesCore` (named in the jar manifest and, for dev runs, `fml.coreMods.load` in
`build.gradle`). 24 transformers in `asm/` (`*Transformer.java`), with `asm/BugFixesHooks` for P22-P25. Patches
P1-P25 (P1 retired to Core) are documented in [docs/PATCHES.md](docs/PATCHES.md), with the release-jar check.

## Self-tests

Tests live in `src/selftest/java/com/exiledradio/trailsandtalesbackport/selftest/` (plus
`biome/GroveTestAccess`). `build.gradle` adds that source directory only when `-Pselftest` is set and passes the value
as `trailsandtalesbackport.selftest`; the value is a comma list of test names, `all` runs every server test except
`jigsawdump` (by name only).

    ./gradlew runServer -Pselftest=all
    ./gradlew runServer -Pselftest=cherry,bamboo
    ./gradlew runClient -Pselftest=client         # look and feel and release-check client scenes
    ./gradlew runClient -Pselftest=liveeffects    # effect particles on a client

Results: `eclipse/selftest-report.txt`, plus `selftest-states.txt` and `selftest-items.txt` for
`tools/check_assets.py`. `-PnoFluidlogged` runs without Fluidlogged API.

A test run puts the test classes in the jar: build the release jar after the last test run.

- `tools/flat/selftest.sh`: the `flat` test in a fresh superflat world (presets `default`, `grove`, ...), then puts
  `server.properties` back.

## tools/

| Folder / script | What it does |
| --- | --- |
| `assets.py` | Shared asset porting from the 1.20.6 client jar and asset index |
| `check_assets.py` | Checks the self-test's state and item dumps against the resources |
| `lang/` | `build_langs.py` (the family's 18 languages), `vanilla_keys.py` (vanilla name keys), translations |
| `release/boot-server.sh` | Boots release jars on a plain Forge server (the `PatchCheck` run) |
| `flat/selftest.sh` | Superflat self-test runner |
| `common/` | `woodset.py`: wood set models for cherry and bamboo; `generate.py` |
| `archaeology/`, `armadillo/`, `bamboo/`, `bambooplant/`, `biome/`, `boat/`, `bookshelf/`, `camel/`, `cherry/`, `hangingsign/`, `heads/`, `lookfeel/`, `mechanics/`, `presentation1205/`, `sculk/`, `sign/`, `smithing/`, `sniffer/`, `wolf/` | Asset, model, animation and lang generators for each feature (`.sounds` lists each one's sound events) |
| `babies/` | 26.1 baby camel and armadillo animations and textures, from 26.3's jar |
| `bamboo/copy_from_owner.py`, `smithing/copy_from_owner.py`, `woodcopy/copy_from_owner.py` | Copy the owner mods' classes and assets for this mod's copies |
| `structures/` | `generate.py` copies 1.20.1's trail ruins files; `oracle/` runs a vanilla 1.20.1 server for reference positions (`oracle120/`) |
| `futuremc/states.py` | Writes the other-mod state table (`migration/futuremc_states.json`) |

## docs/

Plain Markdown: hand-written plans, API notes, patch notes and checklists, read on GitHub and in the editor and
diffed with the code. Nothing is generated.

- [PLAN.md](docs/PLAN.md): scope, ownership, streams, decisions.
- [PATCHES.md](docs/PATCHES.md): every bytecode patch and the release-jar check.
- [CORE_REQUESTS.md](docs/CORE_REQUESTS.md): what this mod asked of Backport Core.
- [CREATIVE_TABS.md](docs/CREATIVE_TABS.md): where each item sits in the vanilla creative tabs.
- [streams/](docs/streams/): one file per stream (changelog section, notes, what was checked).
- [curseforge/](docs/curseforge/): CurseForge description, changelog, screenshots.
