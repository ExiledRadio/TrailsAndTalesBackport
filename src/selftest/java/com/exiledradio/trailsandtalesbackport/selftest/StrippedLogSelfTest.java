package com.exiledradio.trailsandtalesbackport.selftest;

import com.exiledradio.backportcore.ownership.BlockOwnership;
import com.exiledradio.backportcore.ownership.CopyRemapping;
import com.exiledradio.backportcore.shared.SharedBlocks;
import com.exiledradio.backportcore.shared.Wood;
import com.exiledradio.trailsandtalesbackport.hangingsign.HangingWood;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

/**
 * The stripped logs hanging signs are made of: Backport Core's shared blocks (Core 1.5.1 and later), and the copies
 * this mod registered before that become Core's in an old world.
 */
public final class StrippedLogSelfTest implements SelfTest {

    @Override
    public String name() {
        return "strippedlogs";
    }

    @Override
    public void run(Check c) {
        c.ok(SharedBlocks.registers("stripped_oak_log"), "Backport Core supplies the stripped logs");
        for (HangingWood w : new HangingWood[] {HangingWood.OAK, HangingWood.SPRUCE, HangingWood.DARK_OAK}) {
            c.eq("backportcore", w.log().getItem().getRegistryName().getNamespace(), "hanging signs use Core's stripped log: " + w);
        }
        c.eq("backportcore", BlockOwnership.owner("stripped_birch_wood"), "Core owns them");
        int copies = 0;
        for (ResourceLocation name : ForgeRegistries.BLOCKS.getKeys()) {
            if ("trailsandtalesbackport".equals(name.getNamespace()) && name.getPath().matches("stripped_(oak|spruce|birch|jungle|acacia|dark_oak)_(log|wood)")) {
                copies++;
            }
        }
        c.eq(0, copies, "no copies of our own");
        c.ok(CopyRemapping.target(ForgeRegistries.BLOCKS, new ResourceLocation("trailsandtalesbackport", "stripped_spruce_log"), "backportcore")
                == SharedBlocks.strippedLog(Wood.SPRUCE), "a world's copies become Core's");
    }
}
