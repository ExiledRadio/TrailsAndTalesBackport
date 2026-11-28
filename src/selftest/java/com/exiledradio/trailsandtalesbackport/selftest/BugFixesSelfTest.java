package com.exiledradio.trailsandtalesbackport.selftest;

import com.exiledradio.backportcore.gameevent.GameEvent;
import com.exiledradio.backportcore.gameevent.GameEvents;
import com.exiledradio.trailsandtalesbackport.bookshelf.BookshelfContent;
import com.exiledradio.trailsandtalesbackport.camel.CamelContent;
import com.exiledradio.trailsandtalesbackport.camel.EntityCamel;
import com.exiledradio.trailsandtalesbackport.hangingsign.BlockHangingSign;
import com.exiledradio.trailsandtalesbackport.hangingsign.client.HangingSignRenderer;
import com.exiledradio.trailsandtalesbackport.ModConfig;
import com.exiledradio.trailsandtalesbackport.archaeology.ArchaeologyContent;
import com.exiledradio.trailsandtalesbackport.asm.Asm;
import com.exiledradio.trailsandtalesbackport.biome.CherryGroveContent;
import com.exiledradio.trailsandtalesbackport.cherry.BlockPinkPetals;
import com.exiledradio.trailsandtalesbackport.cherry.CherryContent;
import com.exiledradio.trailsandtalesbackport.common.Owners;
import com.exiledradio.trailsandtalesbackport.mechanics.BugFixes;
import com.exiledradio.trailsandtalesbackport.misc.StepSounds;
import com.exiledradio.trailsandtalesbackport.sniffer.SnifferContent;
import com.exiledradio.trailsandtalesbackport.sniffer.VillagerSeeds;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.ITeleporter;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IWorldEventListener;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;

import javax.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * {@code -Pselftest=fixes}: the vanilla-parity gaps the xisumavoid audit found. Farmers and the sniffer's seeds (P21,
 * and Village &amp; Pillage's own farming goal when it is installed); bone meal in a cherry grove; plants on suspicious
 * sand; the muffled underwater step (P2); and {@code mechanics.bugFixes}: falling blocks (P22), barrier particles
 * (P23's hook), chorus fruit's sound (P24), wolves and armor stands (P25), shulker boxes and observers, armor stands'
 * air, slime spawners. Each with its setting off where 1.12.2's answer differs. Creative players breaking an armor stand
 * in one hit is checked as already true in 1.12.2.
 */
public final class BugFixesSelfTest implements SelfTest {

    @Override
    public String name() {
        return "fixes";
    }

    @Override
    public void run(Check c) throws Exception {
        farmers(c);
        groveBonemeal(c);
        suspiciousSoil(c);
        underwaterSteps(c);
        camelEvents(c);
        snifferEvents(c);
        bookshelfEvent(c);
        hangingSigns(c);
        boolean was = ModConfig.mechanics.bugFixes;
        try {
            ModConfig.mechanics.bugFixes = true;
            fallingBlocks(c);
            barrierParticles(c);
            chorus(c);
            wolves(c);
            shulkers(c);
            armorStandAir(c);
            slimeSpawners(c);
            creativeArmorStand(c);
            projectileOwners(c);
        } finally {
            ModConfig.mechanics.bugFixes = was;
        }
    }

    private static boolean applied(String what) {
        return Asm.APPLIED.contains(what);
    }

    // ---- farmers (P21) -----------------------------------------------------------------------------------------

    private static void farmers(Check c) throws Exception {
        Item seeds = SnifferContent.torchflowerSeeds;
        Item pod = SnifferContent.pitcherPod;
        if (!c.ok(seeds != null && pod != null, "the sniffer's seeds are registered")) {
            return;
        }
        BlockPos at = c.area().add(4, 0, 4);
        EntityVillager villager = new EntityVillager(c.world, 0);
        villager.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        c.world.spawnEntity(villager);
        // isFarmItemInInventory is checked first: the villager's own class is patched the moment it loads.
        villager.isFarmItemInInventory();
        c.ok(applied("P21 EntityVillager.updateEquipmentIfNeeded, isFarmItemInInventory"), "P21 is applied: " + Asm.APPLIED);
        boolean vp = Loader.isModLoaded(Owners.VILLAGE_AND_PILLAGE);
        Boolean force = VillagerSeeds.forceFarmers;
        try {
            VillagerSeeds.forceFarmers = null;
            c.eq(vp, VillagerSeeds.enabled(), "farmers take the seeds exactly when Village & Pillage is installed");

            VillagerSeeds.forceFarmers = true;
            c.ok(!villager.isFarmItemInInventory(), "an empty villager has nothing to plant");
            pickUp(villager, new ItemStack(seeds, 3));
            pickUp(villager, new ItemStack(pod, 2));
            c.eq(3, count(villager, seeds), "a villager picks up torchflower seeds (1.20's WANTED_ITEMS)");
            c.eq(2, count(villager, pod), "a villager picks up pitcher pods");
            c.ok(villager.isFarmItemInInventory(), "torchflower seeds and pitcher pods count as seeds to plant");
            pickUp(villager, new ItemStack(Items.WHEAT_SEEDS, 1));
            c.eq(1, count(villager, Items.WHEAT_SEEDS), "vanilla's seeds are still picked up");
            pickUp(villager, new ItemStack(Items.APPLE, 1));
            c.eq(0, count(villager, Items.APPLE), "an apple is still not picked up");

            VillagerSeeds.forceFarmers = false;
            villager.getVillagerInventory().clear();
            pickUp(villager, new ItemStack(seeds, 1));
            c.eq(0, count(villager, seeds), "without Village & Pillage's farmers, villagers leave the seeds (1.12.2)");
            villager.getVillagerInventory().addItem(new ItemStack(seeds, 1));
            c.ok(!villager.isFarmItemInInventory(), "without Village & Pillage, the seeds are nothing to plant");
        } finally {
            VillagerSeeds.forceFarmers = force;
        }

        if (vp) {
            vpPlants(c, at.add(8, 0, 0), seeds, SnifferContent.torchflowerCrop);
            vpPlants(c, at.add(12, 0, 0), pod, SnifferContent.pitcherCrop);
        }
        villager.setDead();
    }

    /** Village &amp; Pillage's own goal plants the seed on farmland, as 1.20's HarvestFarmland does. */
    private static void vpPlants(Check c, BlockPos at, Item seed, Block crop) throws Exception {
        c.world.setBlockState(at.down(), Blocks.FARMLAND.getDefaultState(), 2);
        EntityVillager villager = new EntityVillager(c.world, 0);
        villager.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        villager.getVillagerInventory().addItem(new ItemStack(seed, 1));
        Class<?> farm = Class.forName("com.exiledradio.villagerbackport.job.EntityAIFarm");
        Constructor<?> make = farm.getConstructor(EntityVillager.class, double.class);
        Object goal = make.newInstance(villager, 0.6D);
        Method plant = farm.getDeclaredMethod("plant", World.class, BlockPos.class);
        plant.setAccessible(true);
        boolean planted = (Boolean) plant.invoke(goal, c.world, at);
        c.ok(planted, "Village & Pillage's farmer plants " + seed.getRegistryName());
        c.eq(crop, c.world.getBlockState(at).getBlock(), "Village & Pillage's farmer plants " + seed.getRegistryName() + " as its crop");
        c.eq(0, count(villager, seed), "the planted seed is used up");
    }

    private static void pickUp(EntityVillager villager, ItemStack stack) throws Exception {
        EntityItem item = new EntityItem(villager.world, villager.posX, villager.posY, villager.posZ, stack);
        Method m = ReflectionHelper.findMethod(EntityLiving.class, "updateEquipmentIfNeeded", "func_175445_a", EntityItem.class);
        m.invoke(villager, item);
    }

    private static int count(EntityVillager villager, Item item) {
        int n = 0;
        for (int i = 0; i < villager.getVillagerInventory().getSizeInventory(); i++) {
            ItemStack s = villager.getVillagerInventory().getStackInSlot(i);
            if (s.getItem() == item) {
                n += s.getCount();
            }
        }
        return n;
    }

    // ---- bone meal in a cherry grove ---------------------------------------------------------------------------

    private static void groveBonemeal(Check c) {
        if (!c.ok(CherryGroveContent.biome != null && CherryContent.petals != null, "the cherry grove and pink petals are registered")) {
            return;
        }
        int[] grove = growFlowers(c, CherryGroveContent.biome);
        c.ok(grove[0] > 0, "bone meal on grass in a cherry grove grows pink petals: " + grove[0]);
        c.eq(0, grove[1], "bone meal in a cherry grove grows none of 1.12.2's flowers");
        int[] plains = growFlowers(c, Biome.getBiome(1));
        c.eq(0, plains[0], "bone meal in plains grows no pink petals");
        c.ok(plains[1] > 0, "bone meal in plains still grows 1.12.2's flowers: " + plains[1]);
    }

    /** Bone meals a 16 by 16 grass field set to a biome until done; @return {petals, other flowers} on it */
    private static int[] growFlowers(Check c, Biome biome) {
        BlockPos corner = c.area();
        c.fill(corner.add(0, -1, 0), corner.add(31, -1, 31), Blocks.GRASS.getDefaultState());
        byte id = (byte) Biome.getIdForBiome(biome);
        for (int cx = corner.getX() >> 4; cx <= (corner.getX() + 31) >> 4; cx++) {
            for (int cz = corner.getZ() >> 4; cz <= (corner.getZ() + 31) >> 4; cz++) {
                Chunk chunk = c.world.getChunk(cx, cz);
                java.util.Arrays.fill(chunk.getBiomeArray(), id);
            }
        }
        Random random = new Random(42L);
        BlockPos middle = corner.add(16, -1, 16);
        for (int i = 0; i < 30; i++) {
            Blocks.GRASS.grow(c.world, random, middle, c.world.getBlockState(middle));
        }
        int petals = 0;
        int flowers = 0;
        for (BlockPos p : BlockPos.getAllInBox(corner, corner.add(31, 3, 31))) {
            Block b = c.world.getBlockState(p).getBlock();
            if (b instanceof BlockPinkPetals) {
                petals++;
            } else if (b instanceof BlockFlower) {
                flowers++;
            }
        }
        return new int[] {petals, flowers};
    }

    // ---- plants on suspicious sand -----------------------------------------------------------------------------

    private static void suspiciousSoil(Check c) {
        if (!c.ok(ArchaeologyContent.suspiciousSand != null, "suspicious sand is registered")) {
            return;
        }
        BlockPos at = c.area().add(4, 0, 4);
        IBlockState sand = ArchaeologyContent.suspiciousSand.getDefaultState();
        IBlockState gravel = ArchaeologyContent.suspiciousGravel.getDefaultState();

        c.world.setBlockState(at.down(), sand, 2);
        c.ok(Blocks.CACTUS.canPlaceBlockAt(c.world, at), "cactus can be placed on suspicious sand (1.20's #sand)");
        c.ok(Blocks.DEADBUSH.canPlaceBlockAt(c.world, at), "a dead bush can be placed on suspicious sand");
        c.ok(!Blocks.REEDS.canPlaceBlockAt(c.world, at), "sugar cane needs water beside suspicious sand");
        c.world.setBlockState(at.down().east(), Blocks.WATER.getDefaultState(), 2);
        c.ok(Blocks.REEDS.canPlaceBlockAt(c.world, at), "sugar cane grows on suspicious sand beside water");
        c.ok(!Blocks.RED_FLOWER.canPlaceBlockAt(c.world, at), "a poppy still cannot be planted on suspicious sand");

        BlockPos g = at.add(4, 0, 0);
        c.world.setBlockState(g.down(), gravel, 2);
        c.world.setBlockState(g.down().east(), Blocks.WATER.getDefaultState(), 2);
        c.ok(!Blocks.CACTUS.canPlaceBlockAt(c.world, g), "cactus cannot be placed on suspicious gravel");
        c.ok(!Blocks.DEADBUSH.canPlaceBlockAt(c.world, g), "a dead bush cannot be placed on suspicious gravel");
        c.ok(!Blocks.REEDS.canPlaceBlockAt(c.world, g), "sugar cane cannot be placed on suspicious gravel");
    }

    // ---- underwater steps (P2) ---------------------------------------------------------------------------------

    private static void underwaterSteps(Check c) {
        c.ok(applied("P2 Entity.move swim sound"), "P2's swim part is applied: " + Asm.APPLIED);
        BlockPos at = c.area().add(4, 0, 4);
        c.world.setBlockState(at, Blocks.WATER.getDefaultState(), 2);
        c.world.setBlockState(at.up(), Blocks.WATER.getDefaultState(), 2);
        EntityPlayerMP player = c.player("underwater", at);
        boolean was = ModConfig.misc.stepSounds;
        try {
            ModConfig.misc.stepSounds = true;
            if (!StepSounds.enabled()) {
                c.ok(true, "step sounds are off by the look version; underwater steps not checked");
                return;
            }
            StepSounds.lastUnderwater = null;
            player.onGround = true;
            StepSounds.swimSound(player, SoundEvents.ENTITY_PLAYER_SWIM, 0.1F, 1.0F);
            c.eq(Blocks.STONE, StepSounds.lastUnderwater, "walking on the bottom plays the stone's step, muffled");
            StepSounds.lastUnderwater = null;
            player.onGround = false;
            StepSounds.swimSound(player, SoundEvents.ENTITY_PLAYER_SWIM, 0.1F, 1.0F);
            c.eq(null, StepSounds.lastUnderwater, "swimming above the bottom plays no step");
            ModConfig.misc.stepSounds = false;
            player.onGround = true;
            StepSounds.swimSound(player, SoundEvents.ENTITY_PLAYER_SWIM, 0.1F, 1.0F);
            c.eq(null, StepSounds.lastUnderwater, "with step sounds off, the swim sound plays alone (1.12.2)");
        } finally {
            ModConfig.misc.stepSounds = was;
        }
    }

    // ---- P22 ---------------------------------------------------------------------------------------------------

    private static void fallingBlocks(Check c) {
        boolean[] on = drop(c);
        c.ok(applied("P22 EntityFallingBlock.fall"), "P22 is applied: " + Asm.APPLIED);
        c.ok(on[0], "a landing anvil leaves the item under it");
        c.ok(on[1], "a landing anvil leaves the experience orb under it");
        c.ok(on[2], "a landing anvil still hurts the pig under it");
        ModConfig.mechanics.bugFixes = false;
        boolean[] off = drop(c);
        ModConfig.mechanics.bugFixes = true;
        c.ok(!off[0] && !off[1], "with the fixes off, the anvil destroys the item and the orb (1.12.2)");
    }

    /** @return {item alive, orb alive, pig hurt} after an anvil lands on them from 10 blocks */
    private static boolean[] drop(Check c) {
        BlockPos at = c.area().add(4, 0, 4);
        double x = at.getX() + 0.5;
        double z = at.getZ() + 0.5;
        EntityItem item = new EntityItem(c.world, x, at.getY(), z, new ItemStack(Items.STICK));
        EntityXPOrb orb = new EntityXPOrb(c.world, x, at.getY(), z, 3);
        EntityPig pig = new EntityPig(c.world);
        pig.setPosition(x, at.getY(), z);
        c.world.spawnEntity(item);
        c.world.spawnEntity(orb);
        c.world.spawnEntity(pig);
        EntityFallingBlock anvil = new EntityFallingBlock(c.world, x, at.getY(), z, Blocks.ANVIL.getDefaultState());
        anvil.setHurtEntities(true);
        anvil.fall(10.0F, 1.0F);
        boolean[] out = {!item.isDead && item.isEntityAlive(), !orb.isDead, pig.getHealth() < pig.getMaxHealth()};
        item.setDead();
        orb.setDead();
        pig.setDead();
        return out;
    }

    // ---- P23 ---------------------------------------------------------------------------------------------------

    private static void barrierParticles(Check c) {
        // The patch is client-only (WorldClient); its hook's decision is checked here.
        c.ok(BugFixes.barrierForced(EnumParticleTypes.BARRIER), "a barrier's particle is forced past the Particles setting (1.20.3's block_marker)");
        ModConfig.mechanics.bugFixes = false;
        c.ok(!BugFixes.barrierForced(EnumParticleTypes.BARRIER), "with the fixes off, it is an ordinary particle (1.12.2)");
        ModConfig.mechanics.bugFixes = true;
    }

    // ---- P24 ---------------------------------------------------------------------------------------------------

    private static void chorus(Check c) {
        BlockPos at = c.area().add(16, 0, 16);
        Listener l = new Listener();
        c.world.addEventListener(l);
        try {
            // A zombie eats it: a fake player has no connection to be teleported through.
            EntityZombie eater = new EntityZombie(c.world);
            eater.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
            c.world.spawnEntity(eater);
            double sx = eater.posX;
            double sz = eater.posZ;
            Items.CHORUS_FRUIT.onItemUseFinish(new ItemStack(Items.CHORUS_FRUIT), c.world, eater);
            c.ok(applied("P24 ItemChorusFruit.onItemUseFinish"), "P24 is applied: " + Asm.APPLIED);
            c.ok(eater.posX != sx || eater.posZ != sz, "the eater was teleported");
            c.eq(1, l.chorus.size(), "chorus fruit plays one teleport sound (1.20.3)");
            if (!l.chorus.isEmpty()) {
                double[] s = l.chorus.get(0);
                c.ok(s[3] == 0 && Math.abs(s[0] - eater.posX) < 1.0E-6 && Math.abs(s[2] - eater.posZ) < 1.0E-6,
                        "it plays where the eater landed, for everyone: " + s[0] + "," + s[2] + " vs " + eater.posX + "," + eater.posZ);
            }
            l.chorus.clear();
            eater.setSilent(true);
            Items.CHORUS_FRUIT.onItemUseFinish(new ItemStack(Items.CHORUS_FRUIT), c.world, eater);
            c.eq(0, l.chorus.size(), "a silent eater makes no teleport sound");
            eater.setSilent(false);
            ModConfig.mechanics.bugFixes = false;
            Items.CHORUS_FRUIT.onItemUseFinish(new ItemStack(Items.CHORUS_FRUIT), c.world, eater);
            c.eq(2, l.chorus.size(), "with the fixes off, it plays where the eater stood and where it landed (1.12.2)");
            ModConfig.mechanics.bugFixes = true;
            eater.setDead();
        } finally {
            c.world.removeEventListener(l);
        }
    }

    // ---- P25 ---------------------------------------------------------------------------------------------------

    private static void wolves(Check c) {
        BlockPos at = c.area().add(4, 0, 4);
        EntityPlayerMP owner = c.player("wolfowner", at);
        EntityWolf wolf = new EntityWolf(c.world);
        wolf.setPosition(at.getX(), at.getY(), at.getZ());
        wolf.setTamedBy(owner);
        EntityArmorStand stand = new EntityArmorStand(c.world, at.getX(), at.getY(), at.getZ());
        EntityZombie zombie = new EntityZombie(c.world);
        c.ok(!wolf.shouldAttackEntity(stand, owner), "a tamed wolf does not attack an armor stand its owner hits (1.20.5)");
        c.ok(applied("P25 EntityWolf.shouldAttackEntity"), "P25 is applied: " + Asm.APPLIED);
        c.ok(wolf.shouldAttackEntity(zombie, owner), "it still attacks a zombie its owner hits");
        ModConfig.mechanics.bugFixes = false;
        c.ok(wolf.shouldAttackEntity(stand, owner), "with the fixes off, it attacks the armor stand (1.12.2)");
        ModConfig.mechanics.bugFixes = true;
    }

    // ---- shulker boxes and observers ---------------------------------------------------------------------------

    private static void shulkers(Check c) {
        BlockPos at = c.area().add(4, 0, 4);
        c.world.setBlockState(at, Blocks.PURPLE_SHULKER_BOX.getDefaultState(), 3);
        BlockPos observer = at.east();
        // Facing west: its face looks at the box.
        c.world.setBlockState(observer, Blocks.OBSERVER.getDefaultState().withProperty(net.minecraft.block.BlockObserver.FACING, EnumFacing.WEST), 2 | 16);
        TileEntityShulkerBox box = (TileEntityShulkerBox) c.world.getTileEntity(at);
        if (!c.ok(box != null, "the shulker box has its tile")) {
            return;
        }
        int before = BugFixes.shulkerUpdates;
        tick(c, box, 1);
        // The block event openInventory queues, delivered at once.
        box.receiveClientEvent(1, 1);
        tick(c, box, 15);
        int opened = BugFixes.shulkerUpdates - before;
        c.eq(2, opened, "opening a shulker box updates observers as the lid starts and stops (1.20.2)");
        c.ok(c.world.isUpdateScheduled(observer, Blocks.OBSERVER), "the observer facing it fires");
        box.receiveClientEvent(1, 0);
        tick(c, box, 15);
        c.eq(4, BugFixes.shulkerUpdates - before, "closing it updates them twice more");
        c.world.setBlockToAir(at);
        c.world.setBlockToAir(observer);
    }

    private static void tick(Check c, TileEntityShulkerBox box, int ticks) {
        for (int i = 0; i < ticks; i++) {
            box.update();
            BugFixes.worldTick(new TickEvent.WorldTickEvent(Side.SERVER, TickEvent.Phase.END, c.world));
        }
    }

    // ---- armor stands underwater -------------------------------------------------------------------------------

    private static void armorStandAir(Check c) {
        BlockPos at = c.area().add(4, 0, 4);
        c.fill(at, at.up(2), Blocks.WATER.getDefaultState());
        EntityArmorStand stand = new EntityArmorStand(c.world, at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        c.world.spawnEntity(stand);
        for (int i = 0; i < 400; i++) {
            stand.onUpdate();
        }
        c.ok(stand.getAir() >= 299, "an armor stand under water keeps its air, so it makes no bubbles (1.20.3): " + stand.getAir());
        ModConfig.mechanics.bugFixes = false;
        for (int i = 0; i < 400; i++) {
            stand.onUpdate();
        }
        c.ok(stand.getAir() < 300, "with the fixes off, it runs out of air (1.12.2): " + stand.getAir());
        ModConfig.mechanics.bugFixes = true;
        stand.setDead();
    }

    // ---- slime spawners ----------------------------------------------------------------------------------------

    private static void slimeSpawners(Check c) {
        BlockPos at = c.area().add(4, 0, 4);
        c.world.setBlockState(at.add(4, 0, 0), Blocks.MOB_SPAWNER.getDefaultState(), 2);
        MobSpawnerBaseLogic logic = ((TileEntityMobSpawner) c.world.getTileEntity(at.add(4, 0, 0))).getSpawnerBaseLogic();
        EnumDifficulty difficulty = c.world.getDifficulty();
        c.world.getWorldInfo().setDifficulty(EnumDifficulty.NORMAL);
        try {
            // y 100 in a plains-like test area: no slime chunk (below 40 only) and no swamp.
            EntitySlime slime = new EntitySlime(c.world);
            slime.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
            c.ok(ForgeEventFactory.canEntitySpawnSpawner(slime, c.world, (float) slime.posX, (float) slime.posY, (float) slime.posZ, logic),
                    "a slime spawner spawns a slime outside a slime chunk (1.20.3)");
            c.ok(!slime.getCanSpawnHere(), "1.12.2's natural spawn rules would refuse it here");
            BlockPos air = at.add(8, 20, 8);
            slime.setPosition(air.getX() + 0.5, air.getY(), air.getZ() + 0.5);
            c.ok(!ForgeEventFactory.canEntitySpawnSpawner(slime, c.world, (float) slime.posX, (float) slime.posY, (float) slime.posZ, logic),
                    "it still needs a block to stand on");
            slime.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
            ModConfig.mechanics.bugFixes = false;
            c.ok(!ForgeEventFactory.canEntitySpawnSpawner(slime, c.world, (float) slime.posX, (float) slime.posY, (float) slime.posZ, logic),
                    "with the fixes off, the spawner spawns nothing here (1.12.2)");
            ModConfig.mechanics.bugFixes = true;
        } finally {
            c.world.getWorldInfo().setDifficulty(difficulty);
        }
    }

    // ---- creative players and armor stands (already 1.12.2's) --------------------------------------------------

    private static void creativeArmorStand(Check c) {
        BlockPos at = c.area().add(4, 0, 4);
        EntityArmorStand stand = new EntityArmorStand(c.world, at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        c.world.spawnEntity(stand);
        EntityPlayerMP player = c.player("creativestand", at);
        // Not setGameType: a fake player has no connection to tell.
        player.capabilities.isCreativeMode = true;
        stand.attackEntityFrom(DamageSource.causePlayerDamage(player), 1.0F);
        c.ok(stand.isDead, "a creative player breaks an armor stand in one hit (already so in 1.12.2)");
        player.capabilities.isCreativeMode = false;
    }

    // ---- camels' and the bookshelf's game events (1.20, 1.20.2) -----------------------------------------------

    private static boolean eventsOn(Check c) {
        boolean on = GameEvents.active();
        if (!on) {
            c.ok(true, "game events are off (no backport asks for them); camel and bookshelf events not checked");
        }
        return on;
    }

    private static void camelEvents(Check c) throws Exception {
        if (!eventsOn(c) || CamelContent.enabled() == false) {
            return;
        }
        BlockPos at = c.area().add(16, 0, 16);
        SensorSelfTest.Ears ears = new SensorSelfTest.Ears(at.west(3));
        GameEvents.add(c.world, ears);
        try {
            EntityCamel camel = new EntityCamel(c.world);
            camel.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
            c.world.spawnEntity(camel);
            ears.clear();
            camel.handleStartJump(80);
            c.ok(ears.heard.contains(GameEvent.ENTITY_ACTION), "a camel's dash is an entity_action (1.20's Camel.handleStartJump): " + ears.heard);
            ears.clear();
            camel.sitDown();
            c.ok(ears.heard.contains(GameEvent.ENTITY_ACTION), "a camel sitting down is an entity_action: " + ears.heard);
            ears.clear();
            camel.standUp();
            c.ok(ears.heard.contains(GameEvent.ENTITY_ACTION), "a camel standing up is an entity_action: " + ears.heard);
            ears.clear();
            camel.standUpInstantly();
            c.ok(ears.heard.contains(GameEvent.ENTITY_ACTION), "a camel standing up at once is an entity_action: " + ears.heard);
            ears.clear();
            camel.setHealth(camel.getMaxHealth() - 4.0F);
            Method eat = EntityCamel.class.getDeclaredMethod("handleEating", EntityPlayer.class, ItemStack.class);
            eat.setAccessible(true);
            boolean ate = (Boolean) eat.invoke(camel, c.player("cameleater", at), new ItemStack(Blocks.CACTUS));
            c.ok(ate && ears.heard.contains(GameEvent.EAT), "a camel eating cactus is an eat event: " + ears.heard);
            camel.setDead();
        } finally {
            GameEvents.remove(c.world, ears);
        }
    }

    private static void snifferEvents(Check c) {
        if (!eventsOn(c) || SnifferContent.snifferEgg == null) {
            return;
        }
        BlockPos at = c.area().add(16, 0, 16);
        SensorSelfTest.Ears ears = new SensorSelfTest.Ears(at.west(3));
        GameEvents.add(c.world, ears);
        try {
            com.exiledradio.trailsandtalesbackport.sniffer.EntitySniffer sniffer = new com.exiledradio.trailsandtalesbackport.sniffer.EntitySniffer(c.world);
            sniffer.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
            c.world.spawnEntity(sniffer);
            sniffer.transitionTo(com.exiledradio.trailsandtalesbackport.sniffer.SnifferState.DIGGING);
            ears.clear();
            for (int i = 0; i < 10; i++) {
                sniffer.onUpdate();
            }
            c.ok(ears.heard.contains(GameEvent.ENTITY_ACTION) && ears.sources.contains(sniffer),
                    "a digging sniffer is an entity_action every 10 ticks (1.20's Sniffer): " + ears.heard);
            sniffer.setDead();
            ears.clear();
            c.world.setBlockState(at.add(2, 0, 0), SnifferContent.snifferEgg.getDefaultState(), 3);
            c.ok(ears.heard.contains(GameEvent.BLOCK_PLACE), "a sniffer egg placed is a block_place: " + ears.heard);
        } finally {
            GameEvents.remove(c.world, ears);
        }
    }

    private static void bookshelfEvent(Check c) {
        if (!eventsOn(c) || BookshelfContent.shelf == null) {
            return;
        }
        BlockPos at = c.area().add(16, 0, 16);
        c.world.setBlockState(at, BookshelfContent.shelf.getDefaultState(), 3);
        c.world.setBlockState(at.up(), Blocks.HOPPER.getDefaultState(), 3);
        TileEntityHopper hopper = (TileEntityHopper) c.world.getTileEntity(at.up());
        hopper.setInventorySlotContents(0, new ItemStack(Items.BOOK, 1));
        SensorSelfTest.Ears ears = new SensorSelfTest.Ears(at.west(3));
        GameEvents.add(c.world, ears);
        try {
            for (int i = 0; i < 40; i++) {
                hopper.update();
            }
            c.ok(hopper.getStackInSlot(0).isEmpty(), "the hopper put its book in the shelf");
            c.ok(ears.heard.contains(GameEvent.BLOCK_CHANGE), "a hopper filling a chiseled bookshelf is a block_change (1.20.2): " + ears.heard);
        } finally {
            GameEvents.remove(c.world, ears);
        }
    }

    // ---- hanging signs (rows the audit did not check) ----------------------------------------------------------

    private static void hangingSigns(Check c) {
        c.eq(60, HangingSignRenderer.MAX_WIDTH, "a hanging sign's lines are 60 pixels wide (1.20-pre3's longer lines)");
        BlockPos at = c.area().add(4, 4, 4);
        c.world.setBlockState(at, Blocks.CHORUS_PLANT.getDefaultState(), 2 | 16);
        c.world.setBlockState(at.up(), Blocks.CHORUS_PLANT.getDefaultState(), 2 | 16);
        c.ok(!BlockHangingSign.Ceiling.holdsCenter(c.world, at), "a chorus plant holds no hanging sign below it (1.20.2)");
        c.world.setBlockState(at, Blocks.OAK_FENCE.getDefaultState(), 2 | 16);
        c.ok(BlockHangingSign.Ceiling.holdsCenter(c.world, at), "a fence still holds one");
    }

    // ---- projectiles through portals (1.20.3) ------------------------------------------------------------------

    private static void projectileOwners(Check c) {
        WorldServer nether = c.world.getMinecraftServer().getWorld(-1);
        if (!c.ok(nether != null, "the Nether is loaded")) {
            return;
        }
        BlockPos at = c.area().add(4, 0, 4);
        EntityZombie shooter = new EntityZombie(c.world);
        shooter.setPosition(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        c.world.spawnEntity(shooter);

        Entity moved = through(c, new EntityTippedArrow(c.world, shooter), at);
        c.ok(moved instanceof EntityArrow && ((EntityArrow) moved).shootingEntity == shooter, "an arrow keeps its shooter through a portal (1.20.3)");
        moved = through(c, new EntitySnowball(c.world, shooter), at);
        c.ok(moved instanceof EntityThrowable && ((EntityThrowable) moved).getThrower() == shooter, "a snowball keeps its thrower through a portal");
        moved = through(c, new EntitySmallFireball(c.world, shooter, 0, 0, 1), at);
        c.ok(moved instanceof EntityFireball && ((EntityFireball) moved).shootingEntity == shooter, "a fireball keeps its shooter through a portal");

        ModConfig.mechanics.bugFixes = false;
        moved = through(c, new EntityTippedArrow(c.world, shooter), at);
        ModConfig.mechanics.bugFixes = true;
        c.ok(moved instanceof EntityArrow && ((EntityArrow) moved).shootingEntity == null, "with the fixes off, the arrow arrives with no shooter (1.12.2)");
        shooter.setDead();
    }

    /** Sends a projectile from the overworld to the Nether, straight across (no portal built); @return its copy there */
    @Nullable
    private static Entity through(Check c, Entity projectile, BlockPos at) {
        projectile.setPosition(at.getX() + 0.5, at.getY() + 1, at.getZ() + 0.5);
        c.world.spawnEntity(projectile);
        Entity copy = projectile.changeDimension(-1, new ITeleporter() {
            @Override
            public void placeEntity(World world, Entity entity, float yaw) {
                entity.setPosition(at.getX() + 0.5, 100, at.getZ() + 0.5);
            }
        });
        if (copy != null) {
            copy.setDead();
        }
        return copy;
    }

    // ---- a recording listener ----------------------------------------------------------------------------------

    private static final class Listener implements IWorldEventListener {
        /** Each chorus teleport sound: x, y, z, 1 if a player was left out. */
        final List<double[]> chorus = new ArrayList<double[]>();

        @Override
        public void playSoundToAllNearExcept(@Nullable EntityPlayer player, SoundEvent sound, SoundCategory category,
                                             double x, double y, double z, float volume, float pitch) {
            if (sound == SoundEvents.ITEM_CHORUS_FRUIT_TELEPORT) {
                this.chorus.add(new double[] {x, y, z, player == null ? 0 : 1});
            }
        }

        @Override public void spawnParticle(int id, boolean i, double x, double y, double z, double a, double b, double c, int... p) { }

        @Override public void notifyBlockUpdate(World w, BlockPos p, IBlockState o, IBlockState n, int f) { }
        @Override public void notifyLightSet(BlockPos p) { }
        @Override public void markBlockRangeForRenderUpdate(int a, int b, int c, int d, int e, int f) { }
        @Override public void playRecord(SoundEvent s, BlockPos p) { }
        @Override public void spawnParticle(int id, boolean i, boolean m, double x, double y, double z, double a, double b, double c, int... p) { }
        @Override public void onEntityAdded(Entity e) { }
        @Override public void onEntityRemoved(Entity e) { }
        @Override public void broadcastSound(int id, BlockPos p, int d) { }
        @Override public void playEvent(EntityPlayer pl, int t, BlockPos p, int d) { }
        @Override public void sendBlockBreakProgress(int id, BlockPos p, int prog) { }
    }
}
