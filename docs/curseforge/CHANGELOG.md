# 1.1.0

*   **Biome weights moved to Backport Core 1.6.0**: how often the cherry grove generates is now set in the Biome Weights section of the settings screen's Family page, or in `config/backportcore.cfg` under `biomes.weights` as `trailsandtalesbackport:cherry_grove`. This mod's own `biomes.weights` is gone: the first start with this version copies your values across, then removes the old key.
*   **Smithing in JEI and HEI** (Backport Core 1.6.0): trim templates, netherite upgrades and every armor piece in every trim material, with the smithing table's armor stand preview of the result. The smithing table's own preview is now drawn by Backport Core and looks the same.
*   **Bonus: armor trims on other mods' armor** (Modded Armor Trims, in the smithing settings): their icons show the trim, fitted to each piece, and armor with a model of its own shows it on the model, not on horns or spikes. Checked (the default) covers the RLCraft and RLCraft Dregora armor checked piece by piece, All every mod's armor, Off none. Hats, crowns and masks take no trim.
*   The coremod's shared helpers now come from Backport Core 1.6.0 (`AsmUtil`) instead of a copy in this mod. No change in game.
*   For mod authors: the cherry and bamboo wood sets, the boats and rafts, the biome weights and the composter hand-over now use Backport Core's shared code instead of copies of it. Nothing changes in game.
*   For mod authors: the unused copies of the stripped logs and wood (unused since 1.0.7, when Backport Core took them over) are removed. Worlds that had them still load them as Backport Core's.

*   Camels in desert villages: chunk population no longer looks on disk for village data the world doesn't have, once per chunk.
Needs Backport Core 1.6.0 or newer.

# 1.0.7

*   **Biome weights**: `biomes.weights` sets how often the cherry grove generates (`cherry_grove=1` is the default, 2 doubles it, 0 turns it off). Only newly generated chunks change. Caves & Cliffs' 1.18 worlds place it by 1.20's climate instead.
*   With Dynamic Trees - Backport: where Dynamic Trees refuses a tree's spot (its soil, no room), worldgen leaves it empty, as Dynamic Trees' own worldgen does, instead of placing a static cherry there.
*   Hanging signs of the six vanilla woods are made from Backport Core's stripped logs (Backport Core 1.5.1). This mod's own copies of those logs in existing worlds become Backport Core's.

Needs Backport Core 1.5.1 or newer.

# 1.0.6

*   **Farmers plant torchflower seeds and pitcher pods**, as in 1.20: with Village & Pillage Backport installed, villagers pick them up and farmers plant them on farmland. Like 1.20's, they never harvest them.
*   **Bone meal in a cherry grove grows pink petals**, a patch around where 1.12.2 grew a flower, instead of poppies and dandelions.
*   **Cactus, dead bushes and sugar cane grow on suspicious sand**, as on sand.
*   **Camels spawn in deserts** with Tricky Trials Backport installed, as in 1.21.5.
*   **The mace breaks decorated pots** (Tricky Trials Backport), as in 1.21.
*   **Walking on the bottom underwater** plays the block's step sound, muffled, with the swimming sound (part of 1.20 Step Sounds).
*   **1.20.x Bug Fixes**, a new setting on the Mechanics page (on by default):
    *   Falling anvils no longer destroy items and experience orbs.
    *   Tamed wolves no longer attack an armor stand you hit.
    *   Armor stands no longer make bubbles underwater.
    *   Slime spawners work outside slime chunks and swamps.
    *   Chorus fruit's teleport sound plays once, where you land, and you hear it too.
    *   Shulker boxes update observers when they start and finish opening or closing.
    *   A held barrier's particles show at Minimal particles.
    *   Wet wolves are no longer drawn extra dark in dim light.
    *   Arrows, thrown items and fireballs keep whoever shot them through a portal, so a kill on the other side still counts as theirs.

Needs Backport Core 1.4.9 or newer.

# 1.0.5

*   **Fixed: on a server, brushing with the brush in your offhand kicked you** ("Internal server error"). Singleplayer was not affected.
*   **Dynamic cherry trees** with Dynamic Trees - Backport installed: cherry groves grow its leaning dynamic cherry trees, and cherry saplings grow into them.

Needs Backport Core 1.4.9 or newer.

# 1.0.4

*   **1.20's look and feel is now Backport Core's**, so it shows with any 1.20 or later backport, with or without this mod: the title logo with Minceraft and "Java Edition", the window icon, 1.20.x's splashes and wording, F3 + 1 and F3 + 2, Ctrl + scroll for GUI Scale, Menu Background Blur, 1.20.5's loading and dimension-change screens, the shield arm following your look and Ctrl + pick block without "(+NBT)". Your settings are kept. The cherry grove panorama, the music and the brushing pose stay in this mod.
*   The world loading screen's blur now matches the menus' behind it.

Needs Backport Core 1.4.7 or newer.

# 1.0.3

*   **Fixed: the chiseled bookshelf broke into black and purple particles.** Its model named its particle texture in a way 1.12.2 cannot read.

# 1.0.2

*   **Realistic Terrain Generation** (and RTG Unofficial): cherry groves now generate in RTG worlds, on RTG's forest hills. RTG turned them into plains. Needs Backport Core 1.4.5.
*   **With Game Drops Backport, 26.1's babies**: baby camels, snifflets, armadillos and every wolf variant's puppies have their own models, textures and animations, and a golden dandelion puts a snifflet back to the start of its 48000 ticks. They follow Game Drops' Baby Models setting.
*   **With Game Drops Backport, more of 26.x**: poplar hanging signs, this mod's cherry trees at the abandoned camps, fingerspit's music in the biomes as in 26.2, and 26.2's flat sign editing screen, for 1.12.2's oak signs and other mods' vanilla woods too (Game Drops supplies their textures).
*   **Boats are now Backport Core's**, one boat and one boat with chest for every backport's wood. Cherry boats, bamboo rafts and their chest forms look, float, steer and drop as before, and boats already in your worlds are kept, with their wood, the chest's contents and whoever rides them.
*   **Cherry and bamboo boats with chest work as 1.19's**: right-clicking one whose seat is taken opens the chest, and hoppers fill and empty it.
*   Trail ruins are laid out by Backport Core's shared modern jigsaw placer, block for block as before.
*   With Backport Core 1.4.5 or newer, the world backup, low disk space and chunk failure toasts are drawn by Core, beside the other backports' toasts. With Core 1.4.4 they are drawn as before.

Needs Backport Core 1.4.4 or newer.

# 1.0.1

*   **Torchflowers glow**: planted or potted, a torchflower gives off light level 10, between a soul torch and a redstone torch. Not in Minecraft; turn off **Glowing Torchflowers** on the Sniffer settings page for vanilla's unlit flowers.

# 1.0.0

First full release: all of 1.20 Trails & Tales and 1.20.5's armadillo and wolf armor on Minecraft 1.12.2. Since the betas:

*   **All 18 languages**: German, Spanish (5 variants), French, Italian, Japanese, Korean, Dutch, Polish, Brazilian Portuguese, Russian, Turkish, Ukrainian and Chinese (Simplified and Traditional).
*   **Camels can be ridden**: in the betas a saddled camel stood still under its rider.
*   **Suspicious sand and gravel stay put**: those that generate over air or water no longer fall before you dig them.
*   **Relic gives a comparator signal of 14** from a jukebox, as in 1.20.
*   **1.20's changes to things 1.12.2 already has**, each with its own setting on the Mechanics page:
    *   mobs hit only what they can reach and see: no hits through thin walls, or on a player riding a horse from below; endermen reach higher;
    *   shields block while looking straight up or down;
    *   the area kept loaded around the world spawn is 5 by 5 chunks, as in 1.20.5;
    *   beds, wool and carpets of any color can be dyed another color;
    *   Jump Boost works on slimes and magma cubes;
    *   eating chorus fruit resets fall distance;
    *   a named arrow keeps its name when shot and picked up;
    *   bookshelves power an enchanting table through grass, snow layers and other replaceable blocks;
    *   1.20's block sounds for jukeboxes, levers, repeaters, comparators, tripwire hooks, sponges and cobwebs;
    *   the 1.20.3 bat model and animations;
    *   hoppers under a full block pick up no items;
    *   an ender pearl plays a sound where it lands;
    *   the custom name of a non-mob entity shows when you look at it;
    *   the 1.20 game rules `enderPearlsVanishOnDeath`, `projectilesCanBreakBlocks`, `playersNetherPortalDefaultDelay`, `playersNetherPortalCreativeDelay` and `spawnChunkRadius`;
    *   no dust when landing on a barrier;
    *   the Wither effect's 1.20 color.

Needs Backport Core 1.4.0 or newer.

# 0.2.0 (beta)

Second beta: the 18 languages, suspicious blocks that stay put, Relic's comparator signal and the first 1.20 mechanics changes.

# 0.1.0 (beta)

First beta. Everything from 1.20 Trails & Tales is in: cherry groves, bamboo wood, the sniffer and its ancient plants, camels, archaeology with suspicious sand and gravel, trail ruins, desert well and ocean ruin archaeology, pottery sherds and decorated pots, hanging signs, chiseled bookshelves, the calibrated sculk sensor, smithing templates and armor trims, the Relic music disc, and 1.20.5's armadillo and wolf armor. Every part can be switched off on its own in the Backport settings screen.
