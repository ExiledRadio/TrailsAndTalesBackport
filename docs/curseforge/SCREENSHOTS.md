# Trails & Tales Backport: screenshots

The twelve images for `DESCRIPTION.md`, one per `PENDING image` marker, in `screenshots/` as JPEG (1920x1080, all
under 1 MB). Every scene is hand-built in generated terrain: the mod's blocks and items sit where they would be used,
and every mob is posed (no AI, silent, invulnerable). The settings screen (`tt-settings`) is the user's own screenshot,
as on the other pages.

## Where they were taken

* **World:** `TrailsAndTalesShowcase`, seed 7, Caves & Cliffs world type, made with 1.20's biomes (Tricky Trials held
  out at creation, added back after). Time, weather and mob spawning are frozen; `randomTickSpeed` is 0.
* **Build server:** `G:\VBPTest\showcase120` (Forge 2860, ports 25698/25699, the ShowcaseHelper mod). Scene scripts:
  `tools\scenes\tt*.py` (re-running one rebuilds its scene; `tt3_trailruins.py` digs from the current surface, so it
  runs once, then `tt3b_dress.py`). `tools\shot.py` takes a picture in the connected client.
* **Client:** Prism instance `BackportShowcaseTT`, a copy of Backport Showcase at
  `G:\VBPTest\showcase120\client\BackportShowcaseTT` (OptiFine, Complementary Reimagined r5.7.1, FOV 70, 1920x1080).
* **Jars:** Backport Core 1.4.0, Trails & Tales 0.2.0, Caves & Cliffs 1.1.0, Village & Pillage 2.6.0, Update Aquatic
  1.1.1, Buzzy Bees 1.0.1, Nether Update 1.0.0, Tricky Trials 0.1.0 from their `build/libs` (2026-11-17), and the
  Wild Update 1.0.0 jar from the Backport Showcase instance (the new build fails a dedicated server boot, see the
  report).
* Each camera stands on a barrier block, so the teleport puts you exactly there.

## Shots

| # | File | Description section | Teleport | Time | In frame |
| --- | --- | --- | --- | --- | --- |
| 1 | `tt-cherry-grove` | Cherry groves | `/tp @p 597.5 95 -600.5 -88 10` | `/time set 10800` | A cherry-wood pavilion terraced into the slope of a generated cherry grove: stripped cherry posts, cherry stairs roof, fence rails, benches, a hanging lantern, a potted cherry sapling, pink petals everywhere, two rabbits |
| 2 | `tt-bamboo` | Bamboo wood | `/tp @p -948.5 66 -1819.5 50 6` | `/time set 11500` | A fisher's hut on blocks-of-bamboo stilts at a jungle lake: bamboo planks and mosaic, stripped bamboo corners, door, open trapdoor shutters, a mosaic-slab dock with a fence rail and lantern, a bamboo chest raft and raft, bamboo along the shore, late sun through the jungle |
| 3 | `tt-trail-ruins` | Archaeology, trail ruins | `/tp @p -1243.5 71 -1881.5 135 36` | `/time set 4000` | The generated trail ruins tower in a jungle clearing, its fill dug out (only the ruin's own terracotta, glazed terracotta and suspicious gravel left standing), one suspicious gravel half-brushed, scaffolding into the pit, a tent with decorated pots of trail ruins sherds and a hanging sign |
| 4 | `tt-dig-site` | Archaeology, decorated pots | `/tp @p -1862.5 81 -1384.5 96 15` | `/time set 3000` | A dig beside a desert well outside the village: the archaeologist (a posed armor stand in leather) brushing suspicious sand in the pit wall with a sherd showing, an emerald in the floor, a camp of decorated pots with sherd faces, a chest and a "Dig site" hanging sign |
| 5 | `tt-sniffer` | The sniffer | `/tp @p 663.5 88 -813.5 160 22` | `/time set 3000` | A fenced sniffer garden beside the smithy: the sniffer nosing a moss bed with dug patches, a snifflet facing you, a sniffer egg in a hay nest, azaleas, beds of torchflowers and pitcher plants in bloom and growing, a torchflower seed on the moss |
| 6 | `tt-camel` | Camels | `/tp @p -1804.5 85 -1413.5 88 3` | `/time set 2200` | A saddled camel carrying a wandering trader on the desert village road, a desert farmer walking beside it, the village and the badlands behind |
| 7 | `tt-armadillo` | Armadillos and wolves, first paragraph | `/tp @p -1804.5 97 -1428.5 -160 18` | `/time set 2200` | A badlands ledge above the village: an armadillo walking on red sand, one rolled up, a baby on the step behind, a scute on the ground, dead bushes, a cactus, terracotta bands |
| 8 | `tt-wolves` | Armadillos and wolves, second paragraph | `/tp @p 947.5 79 -317.5 88 6` | `/time set 2500` | A camp in an old-growth pine taiga clearing: a tamed wolf in teal-dyed wolf armor sitting by the campfire, the local pack of black wolves at the trees, a wool tent, bedroll, chest and lantern |
| 9 | `tt-trims` | Armor trims | `/tp @p 649.5 87 -812.5 176 4` | `/time set 6000` | The village smithy: iron armor with a gold coast trim and diamond armor with an emerald wild trim on posed armor stands, the netherite upgrade and coast templates framed over the smithing table, a campfire hearth, anvil, grindstone |
| 10 | `tt-shop` | Blocks, first image | `/tp @p 643.5 87 -811.5 -60 2` | `/time set 10200` | The village lane: the "Bakery" cherry hanging sign on chains under a beam, the "Smithy" spruce hanging sign across the lane, a decorated pot, potted torchflower and barrels by the cherry-plank bakery, a lamp post, hay and oaks at the lane's end |
| 11 | `tt-study` | Blocks, second image | `/tp @p 635.5 87 -803.5 -47 6` | `/time set 5000` | A study: chiseled bookshelves with gaps among plain shelves around the window, a desk with a skeleton skull and lit candles, a brick fireplace with a lit campfire and a piglin head on the mantel |
| 12 | `tt-sensor` | Blocks, third image | `/tp @p 636.5 81 -803.5 -12 13` | `/time set 6000` | The study's cellar: a calibrated sculk sensor (active, its amethyst crown) set by a comparator reading a chiseled bookshelf, redstone dust lighting floor and wall lamps, amethyst and a note block beside it |

## Markers in DESCRIPTION.md

Each image replaces its `<!-- PENDING image: tt-... -->` line once it is on the project's Media page.

## Known limits

* Frozen (NoAI) camels keep facing south whatever their saved yaw, and a camel summoned with two riders drops the
  second, so scene 6 has one rider and a villager walking beside it.
* A NoAI sniffer can't be posed mid-dig (its state isn't saved), so scene 5 shows it standing over the moss it has
  dug, with the seed beside it.

## Revamp, 2026-12-01 (REVAMP_PLAN R2, R3, R5)

Replacement shots for the trims and sensor rooms, a relit study, a hero shot and four GIFs. The drafts were approved
on 2026-12-01; the finals are still to be taken.

* **Where the scenes are built:** a copy of `TrailsAndTalesShowcase` at `G:\VBPTest\showcase-tntgd\tt` (Forge 2860,
  ports 25744/25745, the 1.5.1 jar set from `showcase119\mods` plus the SceneAct mod). Start it with
  `bash G:\VBPTest\showcase-tntgd\tt\tools\start_server.sh`. Scene scripts: `tt\tools\scenes\tt13_trimraid.py`,
  `tt14_sensordoor.py`, `tt15_herodig.py`. A few edits after the scripts were made by hand (lanterns on the lamp
  posts, extra hidden lights, the hero's armor stand and snifflet moved); they are saved in that world.
* **Finals:** shoot in Backport Showcase with the family Complementary preset (`SCENES.md`), with this world copied
  in as a new save. The draft frames came from a shader-on scratch client, for framing only; none get uploaded.
* **Brightness** is `lumcheck.py`'s mean of the draft (the gate is 60).

### Stills

| File | Replaces | Teleport | Time | In frame | Draft brightness |
| --- | --- | --- | --- | --- | --- |
| `tt-hero` | new, first image on the page | `/tp @p -1243.4 69.8 -1876.8 125 18` | `/time set 3500` | The trail ruins dig in the morning: the sniffer and snifflet at the pit's edge, the saddled camel by the tent, two armadillos (one rolled up), the archaeologist with a brush over half-brushed gravel, found sherds on a spruce slab table, decorated pots | 97 |
| `tt-trims` | `tt-trims` (the smithy room) | `/tp @p 677.6 72 -810 -90 -2` | `/time set 9500` | Five armored mobs climbing the lakeside slope toward the village in trimmed armor: skeletons in iron (ward, gold) and gold (snout, netherite), a wither skeleton in diamond (sentry, redstone), a zombie in netherite (silence, amethyst), a stray in chainmail (wild, emerald) | 126 |
| `tt-sensor` | `tt-sensor` (the cellar room) | `/tp @p 641 87.8 -812 32 22` | `/time set 6000` | A doorbell at the study's open front door: a calibrated sculk sensor (active) tuned by a comparator off a chiseled bookshelf, dust to two lit lamp posts with lanterns, amethyst and a note block | 113 |
| `tt-study` | `tt-study` (was too dark, 34) | `/tp @p 635.2 87.4 -803.2 -40 10` | `/time set 6000` | The same study, lit with hidden light blocks | 63 |

### GIFs

Captured with the GIF tools in `G:\VBPTest\showcase-tntgd\tools` (`gif_tt.py <which>`, then `mkgif.py`): full
frames, no transparency, one palette, under 4 MB. That size cap holds full frames to 560-640 px wide.

| File | Section | Camera | What happens |
| --- | --- | --- | --- |
| `tt-sniffer-dig.gif` | The sniffer | `665.6 88.2 -816.8 100 16`, time 3000 | The garden sniffer sniffs, digs into the moss and brings up a seed |
| `tt-brush-sherd.gif` | Archaeology | first person, `-1805.5 80 -1405.2 180 34`, holding a brush | Brushing a suspicious sand block on the desert plaza down to an archer pottery sherd |
| `tt-armadillo-roll.gif` | Armadillos and wolves | `-1800.9 96.2 -1431.9 -150 24`, time 3000 | An armadillo on the badlands ledge rolls up |
| `tt-camel-dash.gif` | Camels | `-1829.5 86.8 -1416 180 8`, time 3000 | A saddled camel on the plaza dashes west across the frame (a part-charged dash, power 0.6, played at 0.8x) |

### Known limits found while shooting

* Trims on iron and diamond armor don't render on zombies or husks (gold, netherite and chainmail do, and every
  skeleton type is fine), so the trims shot uses skeleton types for those suits. Not looked into yet.
* A sitting camel dashes in its lying pose. The village's camels sit and wander, so the GIF summons its own camel
  (`tag dashcam`) and calls `standUpInstantly` before the dash. A dash east from that spot hits a house.
* The brushing GIF is tight: the player stands low in a corner of the plaza. Reframe it for the final if needed.

### Finals, 2026-12-02 (ready to upload)

Shot with shaders (Complementary Reimagined r5.7.1, the family preset; the GIFs use its GIF copy). Stills are
1920x1080 JPEG in `Releases/screenshot-scenes/tntgd-review/finals/`; GIFs are in the 2 MB format (840x473, one
global table, transparent deltas) in `Releases/screenshot-scenes/gifs-2mb/trails-and-tales/`. Recordings are kept in
`G:\VBPTest\gifs50\tntgd\`, recorded with `G:\VBPTest\showcase-tntgd\tools\rec50.py`.

| File | Size | On the live page |
| --- | --- | --- |
| `tt-hero.jpg` | 0.99 MB | New: the first image on the page, above the cherry grove |
| `tt-trims.jpg` | 0.50 MB | Replaces `tt-trims-jpg.jpg` (Armor trims) |
| `tt-study.jpg` | 0.56 MB | Replaces `tt-study-jpg.jpg` (Blocks, second image) |
| `tt-sensor.jpg` | 0.60 MB | Replaces `tt-sensor-jpg.jpg` (Blocks, third image) |
| `tt-sniffer-dig.gif` | 1.57 MB, 6 s, 33 fps | New, after `tt-sniffer-jpg.jpg` (The sniffer). Filmed face-on from the south so the pitcher pod shows at the nose |
| `tt-brush-sherd.gif` | 1.79 MB, 4 s, 25 fps | New, after `tt-dig-site-jpg.jpg` (Archaeology). Moved to open ground on the desert plaza (suspicious sand at -1828 84 -1422, player at -1825 85 -1421.5 facing 86 / 37) |
| `tt-armadillo-roll.gif` | 0.77 MB, 4 s, 50 fps | New, after `tt-armadillo-jpg.jpg` (Armadillos and wolves) |
| `tt-camel-dash.gif` | 1.28 MB, 4 s, 50 fps | New, after `tt-camel-jpg.jpg` (Camels). Played at 0.8x |

Brightness (`lumcheck.py`): hero 97, trims 126, sensor 113, study 63.
