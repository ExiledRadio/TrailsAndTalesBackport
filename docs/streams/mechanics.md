# Mechanics: 1.20's changes to existing behavior (branch `tt-mechanics`)

From the family's mechanics audit (2026-11-16, owner T&T). Each change has its own setting on the **Mechanics** page
of this mod in Backport Core's settings screen (`ModConfig.mechanics`), on by default; off, the game behaves as
1.12.2. Code in `mechanics/`, patches P8 to P12 in `docs/PATCHES.md`.

## Changelog

- **Mob melee reach (1.20.2, 23w31a; P8, `meleeReach`).** A melee mob hits when its box, widened by
  `sqrt(2.04) - 0.6` (0.83) to each side and not at all up or down, touches the target's hitbox, and it can see the
  target (`Mob.isWithinMeleeAttackRange`, `getAttackBoundingBox`, `LivingEntity.getHitbox`,
  `MeleeAttackGoal.canPerformAttack`, read from 1.20.2's decompiled client). So: wide mobs no longer reach through
  walls (an iron golem's reach drops from 2.9 blocks to 1.83), nothing hits through glass panes or fences it cannot
  see through (MC-1297, MC-2310), a rider is reached only from its seat up (a baby zombie cannot reach a horse's
  rider), and a tall mob reaches up to its own height (an enderman reaches a player
  standing 2 blocks up; the safe height goes from 1.5 to 3, as minecraft.wiki's 1.20.2 page says; no enderman-only
  code, it follows from the box). A riding attacker's box is joined with its mount's. Covers vanilla's
  `EntityAIAttackMelee` and its subclasses (zombie, polar bear, spider, rabbit) and other mods' AIs that extend
  `EntityAIAttackMelee` or `EntityAIZombieAttack`, whether or not they override `getAttackReachSqr` or
  `checkAndPerformAttack`.
- **Shields at any pitch (1.20.3, 23w40a; P9, `shieldPitch`).** Blocking compares the attack's direction with the
  way the player faces, not with the pitched look vector, so a shield blocks while looking straight up or down.
- **Spawn chunks (1.20.5, 24w03a; P10, `spawnChunks`).** The area kept loaded around the world spawn is the spawn's
  chunk and 2 chunks around it (5 by 5; 1.12.2: 17 by 17), and the server prepares that same area when it starts
  (1.12.2: 25 by 25). `SpawnChunks.radius` is the one value: Tricky Trials Backport sets it to 0 for 1.21.9 (none
  kept, none prepared).
- **Re-dyeing (1.20, 23w12a; `redyeing`, restart).** `dye_<color>_wool` and `dye_<color>_bed` (one dye with a wool
  block or bed of any other color) and `dye_<color>_carpet` (one dye surrounded by eight carpets of other colors,
  mixed). The dye is the color's ore name, as 1.12.2's other dye recipes. 1.12.2's white-only recipes stay (same
  result).
- **Jump Boost on slimes and magma cubes (1.20; P11, `slimeJumpBoost`).** Their jump adds Jump Boost's
  `0.1 * (level)`, as 1.20's `Slime.jumpFromGround` uses `getJumpPower()`.
- **Chorus fruit resets fall distance (1.20; `chorusFallDistance`).** After eating teleports the eater (1.20's
  `ChorusFruitItem.finishUsingItem` calls `resetFallDistance()`).
- **Arrows keep custom names (1.20.3, 23w43a; P12, `arrowNames`).** An arrow shot from a bow with a named arrow item
  takes the name, keeps the item (`trailsandtalesbackport:item` in the arrow's Forge data, as 1.20.3's
  `pickupItemStack`) and gives it back when picked up.


### The low-impact 1.20.x items (second round)

- **Enchanting through replaceable blocks (1.20, 23w12a, MC-2474; P13, `enchantingGaps`).** A bookshelf at one of
  the 32 places two blocks out counts when the one block halfway to it, at its own height, is air or a replaceable
  block (grass, ferns, dead bushes, vines, fire, snow layers, water, lava: 1.20's `#replaceable`, read as 1.12.2's
  replaceable materials). Forge's per-shelf power is kept. Particles follow the same test (client).
- **Block sounds (1.20.2, 23w31a; 1.20.5, 24w10a; P15, `blockSounds`).** Jukeboxes and tripwire hooks sound like
  wood, levers, repeaters and comparators like stone; sponges and wet sponges (per state) and cobwebs get 1.20's
  own sounds; a sponge soaking up water plays `block.sponge.absorb`.
- **The 1.20.3 bat (`batModel`, client).** `BatModel`'s parts and 32x32 texture, posed by `BatAnimation`'s flying
  and resting keyframes (`tools/mechanics/bat_animations.py`); off, 1.12.2's renderer.
- **Hoppers under full blocks (1.20.5, 24w04a; P14, `hopperPickup`).** A hopper block whose block above has a full
  collision box (not a beehive or bee nest) picks up no items; hopper minecarts are unchanged. In 1.12.2 this only
  shows for items inside that block, as 1.12.2's pickup box already stops at the top of the block above.
- **Ender pearl landing sound (1.20.3, 23w43a; `pearlSound`).** `entity.player.teleport` where a player's pearl lands.
- **Names of looked-at entities (1.20.3; P20, `entityNames`, client).** A custom name of an entity that is not a mob
  shows while it is under the crosshair.
- **Game rules (`gameRules`).** `enderPearlsVanishOnDeath` (1.20.2, P17), `projectilesCanBreakBlocks` (1.20.3,
  decorated pots), `playersNetherPortalDefaultDelay` / `playersNetherPortalCreativeDelay` (1.20.3, P18),
  `spawnChunkRadius` (1.20.5, read by `SpawnChunks.effectiveRadius`; Tricky Trials' radius 0 still wins), and
  `randomTickSpeed` for snow, ice and cauldrons in the rain (1.20.2, P19).
- **Barrier landings (1.20.2; P16, `barrierParticles`).** No dust when landing on a barrier.
- **Wither's color (1.20; `witherColor`).** 7561558 instead of 3484199.

Checked and left alone: re-dyeing (done in the first round); camels and sniffers panic while leashed (1.20.2) already
(their panic behaviors ignore the lead); spiders fear armadillos (1.20.5) already in the armadillo stream; shulker
bullets and llama spit never broke armor stands in 1.12.2 (their damage is not "player" or "arrow"); special arrows
already pick up as themselves. Not done: `maxCommandForkCount` (1.12.2 has no command forks); 1.20.5's mob item
pickup change (a side effect of item components); 1.20.5's bees and parrots overshooting and the shulker bullet's
melee hitbox (no 1.12.2 code to match found); end portal arrival tickets (1.12.2 has no chunk tickets).

## How it works

- P8 sets `checkAndPerformAttack`'s distance argument on its first line to a value that answers 1.20.2's question
  against the method's own reach (`MeleeReach.distance`), so the method's comparisons follow 1.20.2 without the
  transformer knowing what they are. Only classes whose direct superclass is one of the two are found (the
  transformer reads each class's superclass name; it loads nothing).
- The chorus fruit change records the eater's position in `LivingEntityUseItemEvent.Tick`, which runs just before the
  fruit is eaten in the same tick, and compares it in `Finish`.
- Named arrows: a bow spawns its arrow from `onPlayerStoppedUsing` while the bow is still the active item and before
  the ammunition shrinks, so `EntityJoinWorldEvent` finds the ammunition as `ItemBow.findAmmo` does.

## Tested

`-Pselftest=mechanics` (`MechanicsSelfTest`), each with the setting on and off where 1.12.2 differs:

- P8 through the patched `checkAndPerformAttack` of real AIs: a zombie one block away hits; a zombie behind a glass
  pane post 0.8 blocks away hits only when off; an iron golem 2.5 blocks away hits only when off, 1.7 blocks away
  always; an enderman hits a villager standing 2 blocks up only when on, 3 blocks up never; a horse's rider's
  hitbox starts at the seat, a baby zombie cannot reach it and an adult can; a zombie reaches exactly its height up;
  P8 reaches the polar bear's own method.
- P9: with the shield raised, pitch -90, 0 and 90 block a zombie in front and not one behind.
- P10: radius 2 keeps chunks 2 away, not 3; the overworld drops chunks 5 away; the start area is 25 chunks; radius 0
  keeps and prepares none; off, 1.12.2's 128-block area and 192-block start area.
- P11: slime 0.42, with Jump Boost II 0.62; magma cube with Jump Boost I; off, no change.
- Chorus fruit teleports the test player; fall distance 0 after (off: kept).
- A bow shot from named arrows makes a named arrow; picking it up gives back the named item.
- Re-dyeing: blue wool to red, lime bed to red, mixed carpets to black, white wool still dyes, red on red is no
  recipe.

- `-Pselftest=mechanicslow` (`MechanicsLowSelfTest`): a real `ContainerEnchantment` offers level 30 through grass,
  snow and vines (off: at most 8), stone halfway blocks one shelf only; `pullItems` skips an item inside a stone block
  above (off: takes it), not under air or a slab, minecart-aligned positions unchanged; every swapped sound type and
  the sponge's states, and the absorb sound heard by a world listener; barrier landings; each game rule (pearls of a
  dead player, portal delays, the snow/ice chance at 0, 3 and 300, `spawnChunkRadius` and Tricky Trials' 0); the
  pearl sound (and none for a teleport without a pearl); Wither's color. Each with its setting off.

## The xisumavoid audit's gaps (1.0.6)

Checked against the 1.20.6 jar (Mojang's names), behind `mechanics.bugFixes` unless said:

- P22: `FallingBlockEntity.causeFallDamage` hurts `LIVING_ENTITY_STILL_ALIVE` and `NO_CREATIVE_OR_SPECTATOR` only, so a
  landing anvil leaves items and experience orbs (1.12.2 destroyed them).
- P25: `Wolf.wantsToAttack` adds `ArmorStand` to creepers and ghasts. (1.20.6 also leaves tamed animals alone; that
  clause is older than 1.20 and was not part of the audit, so it is not added.)
- P24: `ChorusFruitItem.finishUsingItem` plays one `CHORUS_FRUIT_TELEPORT`, at the destination, with `playSound(null, ...)`.
- P23: the barrier's `block_marker` particle overrides the limiter (`ParticleTypes.BLOCK_MARKER` is registered with
  `overrideLimiter`); 1.12.2's barrier particle is dropped at Minimal. Client-only patch; its hook is tested on the server.
- Shulker boxes: 1.20.2's `doNeighborUpdates` adds `updateNeighbourShapes`, which observers see, at the four moments the
  lid starts or stops. Done here as `updateObservingBlocksAt`, from a per-tick look at each box's status. The plain
  neighbor update is 1.19.3's and Wild Update Backport's (`changes.shulkerBoxes`), so it is not done twice.
- Armor stands: `#can_breathe_under_water` lists `armor_stand` (1.20.3), so no air runs out and no bubbles come out.
- Slime spawners: `Slime.checkSlimeSpawnRules` returns `checkMobSpawnRules` (a block below to spawn on) first for
  `MobSpawnType.isSpawner`; the spawner still wants room. Magma cubes keep theirs.
- Wet wolves: `WolfRenderer.render` tints the body by `getWetShade` alone and resets it before the layers; 1.12.2's
  `RenderWolf` also multiplied by `getBrightness()`, which the light map already applies.
- Under water, a player walking on the bottom also plays the block's step muffled (P2, `misc.stepSounds`):
  `Player.playStepSound` when `isInWater()`.
- Projectiles through portals: 1.20.3's `Projectile.restoreFrom` keeps the cached owner on the copy a portal makes.
  1.12.2 copies the entity through its saved data, which keeps no arrow's or fireball's shooter and finds a throwable's
  thrower only by name in the new world. `EntityTravelToDimensionEvent` notes the owner by UUID (the copy keeps it) and
  `EntityJoinWorldEvent` gives it back (arrows, `EntityThrowable`s, fireballs).
- Already right, now tested: the camel's dash, sit, stand and eat game events (1.20.6's `Camel`), a hopper filling a
  chiseled bookshelf posting `block_change` (1.20.2), hanging sign lines 60 pixels wide, and chorus plants holding no
  hanging sign (1.20.2; 1.12.2's chorus box has no bottom center without a plant below).
- Backport Core 1.5.0: works with it unchanged (T&T still needs only 1.4.9). Its P77 chorus part logs "skipped"
  because P24 already took the call; T&T's hooks keep a silent eater quiet, as P77 would. Its P82 posts
  `block_destroy` from `World.destroyBlock`, so a decorated pot a projectile shatters is now broken by hand (1.12.2's
  `destroyBlock` steps) and posts one event, from the projectile, on either Core.
- Creative players breaking an armor stand in one hit (1.20.2's fix) was already 1.12.2's: `isCreativePlayer` breaks it
  at once. Checked, not changed.

Tests (`-Pselftest=fixes`, `BugFixesSelfTest`): an anvil's `fall` over an item, an orb and a pig (off: item and orb
gone); a world listener sees the barrier particle forced (off: not); a zombie eating chorus fruit makes one sound where
it lands (off: two); a tamed wolf and an armor stand, a zombie (off: attacks the stand); a shulker box ticked open and
shut updates an observer four times and the observer has a tick pending; an armor stand under water for 400 ticks keeps
its air (off: runs out); `canEntitySpawnSpawner` for a slime at y 100 outside a swamp (off: refused; needs a floor);
a creative player's one hit; the muffled step on stone, none when off the bottom or with step sounds off.

Left: the supporting-block rule (23w18a; a rewrite of how 1.12.2 finds the block under an entity), riding with slow falling,
levitation or Jump Boost (slow falling is Update Aquatic's effect, and a ridden mob's effects are Backport Core's
riding work), seed-deterministic loot (random sequences for
every loot table), minecart passenger positions (1.20.2's attachment points), map icons for monuments and mansions
(explorer maps are other backports'), chorus flowers and `projectilesCanBreakBlocks` (1.12.2's projectiles never break chorus flowers, so the
rule has nothing to cover), "Grass" to "Short Grass" (Core's version wording), and the creeper and wither glow layer and
spawner rendering fixes (not checked against 1.12.2's renderers). Dispensed boats sitting in the water (1.20's dispenser puts the boat 1.25 blocks out, not 1.125): boats and their
dispenser behavior are Backport Core's, so that is a Core request.

## Not done, not tested

- `EntityAIAttackMelee.shouldExecute`'s case with no path (1.20.2 starts the goal when already in melee range) keeps
  1.12.2's distance check. A class extending another mod's melee AI (two levels below `EntityAIAttackMelee`) that
  overrides `checkAndPerformAttack` without calling `super` is not patched. The polar bear's warning range stays
  1.12.2's (twice its reach); 1.20.2 measures it from the bear's center.
- Arrows shot by dispensers do not take a name (1.20.3's dispensers do); only bows that find ammunition as vanilla's.
- Not tested in a client: shields and named arrows were only checked on the server.
- Not tested in a client: the bat, P13's particles, P20, and hearing the new sounds; P19 allows at most one snow or
  ice try per chunk per tick, so very high `randomTickSpeed` values are slower than 1.20.2's; raising
  `spawnChunkRadius` keeps new chunks loaded only once something else loads them (1.12.2 has no chunk tickets).
