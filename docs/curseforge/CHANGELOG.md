# 1.3.1

*   Fixed: in a world hosted from a player's own game (such as Open to LAN), friends could be disconnected when a mob or player near them got a potion effect, and again each time they rejoined. A wolf's armor or variant changing could do the same.

# 1.3.0

*   With Tricky Trials Backport 1.4.0, camels have an undead kind: the camel husk, ridden by a husk and a parched in deserts.
*   Data packs can add and change wolf variants.
*   Data pack advancements can test for the loot you brush out of suspicious sand and gravel.
*   A note block under a player head plays the sound a data pack gave the head.
*   Fixed: pink petals that a data pack's structure put on paths dropped as items. New chunks only.
*   Fixed: placing a sign closed the editing screen before you could write, on servers and in laggy single player.
*   1.20's sounds: wooden doors, trapdoors and fence gates are a little quieter, gold and iron pressure plates click lower and sound like metal, and slimes follow the Hostile slider. Setting: Core's Newer Sounds (on).
*   Needs Backport Core 1.9.0 or later.

# 1.2.1

*   Fixed a server crash (ConcurrentModificationException in PlayerAdvancements) when a world loaded or after `/reload` in large packs. Adding the armadillo, camel and sniffer to Two by Two and the new seeds to A Seedy Place no longer reloads every player's advancements.
*   Fixed: mobs placed by world generation were checked for room at the wrong spot (near 0, 0), which could load chunks there.
*   Effect particles show for Tricky Trials Backport's effects under their `minecraft:` ids.
*   The mod list shows the mod's icon.
*   Needs Backport Core 1.8.0 or later.

# 1.2.0

*   Pink petals' stems take the biome's grass color.
*   Music now uses Mojang's current vanilla audio files, about half the size, same tracks.
*   Sound effects and title panoramas shared with other backports now come from Backport Core, so the jar is smaller. Nothing sounds or looks different.
*   Needs Backport Core 1.7.0 or later.

# 1.1.0

*   **Armor trims on other mods' armor** (Modded Armor Trims, in the smithing settings): icons show the trim, and armor with its own model shows it on the model. Checked (default) covers the RLCraft and RLCraft Dregora armor checked piece by piece, All covers every mod's armor, Off none. Hats, crowns and masks take no trim.
*   **Smithing in JEI and HEI** (Backport Core 1.6.0), with the armor stand preview. The smithing table's own preview is now Backport Core's and looks the same.
*   **Biome weights moved to Backport Core**: the cherry grove is set in the Biome Weights section at the bottom of Backport Core's Family page, or `biomes.weights` in `config/backportcore.cfg`. Your old `biomes.weights` values are copied over on first start.
*   Less lag: camel villages no longer check the disk for missing village data.
*   The jar is now named `Backport-TrailsAndTales-1.1.0.jar`. If you install by hand, delete the old `TrailsAndTalesBackport-*.jar` first, or Forge stops with a duplicate mod error.
*   For mod authors: the coremod helpers, wood sets, boats and rafts, biome weights and composter hand-over use Backport Core's shared code. The unused stripped log copies are gone; worlds that had them load them as Backport Core's.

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
