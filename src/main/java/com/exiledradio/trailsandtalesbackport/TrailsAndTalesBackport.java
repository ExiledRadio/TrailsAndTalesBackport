package com.exiledradio.trailsandtalesbackport;

import com.exiledradio.backportcore.worldgen.BiomeWeights;
import com.exiledradio.trailsandtalesbackport.common.Content;
import com.exiledradio.trailsandtalesbackport.network.NetworkHandler;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Trails & Tales Backport: Minecraft 1.20's Trails & Tales (with 1.20.5's armadillo and wolf armor) for
 * 1.12.2.
 *
 * <h2>Layout</h2>
 * One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
 * entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
 * category's {@code enabled} switch. {@code common} holds what several streams share. This class only
 * calls each stream's lifecycle hooks, one line per stream.
 *
 * <h2>Behavior source</h2>
 * Current Java Edition as minecraft.wiki describes it, with 1.14.4's decompiled code for the numbers the
 * wiki leaves out. Where today's game differs from 1.20, today's wins.
 */
@Mod(
        modid = TrailsAndTalesBackport.MOD_ID,
        name = TrailsAndTalesBackport.MOD_NAME,
        version = TrailsAndTalesBackport.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        // Loaded before quark, so recipes are listed first: its trapdoor recipe takes any planks, and listed
        // ahead of this mod's it turned this mod's planks into oak trapdoors instead of their own.
        // Newer releases, read by Forge's update check and Backport Core's settings screen.
        updateJSON = "https://raw.githubusercontent.com/ExiledRadio/BackportCore/main/updates/trailsandtalesbackport.json",
        dependencies = "required-after:backportcore@[1.9.0,);before:quark"
)
public final class TrailsAndTalesBackport {

    public static final String MOD_ID = "trailsandtalesbackport";
    public static final String MOD_NAME = "Trails & Tales Backport";
    public static final String VERSION = "@VERSION@";

    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    /**
     * How often each of this mod's biomes generates: its lines in Backport Core's one {@code biomes.weights} list
     * (Core 1.6.0), set on Core's Biome Weights page. Core read this mod's own list, from before, across once.
     */
    public static final BiomeWeights BIOME_WEIGHTS = BiomeWeights.of(MOD_ID)
            .register("cherry_grove", 1.0D, "trailsandtalesbackport:cherry_log");

    @Mod.Instance(MOD_ID)
    public static TrailsAndTalesBackport instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // This mod's spawn eggs in Miscellaneous where vanilla lists each mob's (Backport Core's creative
        // placement).
        com.exiledradio.backportcore.creative.CreativePlacement.placeSpawnEggs(MOD_ID);
        NetworkHandler.init();
        com.exiledradio.trailsandtalesbackport.mechanics.VanillaSounds.init();
        com.exiledradio.trailsandtalesbackport.smithing.ModdedArmorTrims.register();
        com.exiledradio.trailsandtalesbackport.cherry.CherryContent.preInit();
        com.exiledradio.trailsandtalesbackport.bamboo.BambooWoodContent.preInit();
        com.exiledradio.trailsandtalesbackport.migrate.FutureMcPairs.preInit();
        com.exiledradio.trailsandtalesbackport.bookshelf.BookshelfContent.preInit();
        com.exiledradio.trailsandtalesbackport.hangingsign.HangingSignContent.preInit();
        com.exiledradio.trailsandtalesbackport.sign.SignsContent.preInit();
        com.exiledradio.trailsandtalesbackport.archaeology.ArchaeologyContent.preInit();
        com.exiledradio.trailsandtalesbackport.sniffer.SnifferContent.preInit();
        com.exiledradio.trailsandtalesbackport.armadillo.ArmadilloContent.preInit();
        com.exiledradio.trailsandtalesbackport.camel.CamelContent.preInit();
        com.exiledradio.trailsandtalesbackport.wolf.WolfContent.preInit();
        com.exiledradio.trailsandtalesbackport.lookfeel.LookAndFeel.preInit();
        com.exiledradio.trailsandtalesbackport.heads.HeadsContent.preInit();
        com.exiledradio.trailsandtalesbackport.biome.CherryGroveContent.preInit();
        com.exiledradio.trailsandtalesbackport.smithing.SmithingContent.preInit();
        com.exiledradio.trailsandtalesbackport.sculk.SensorContent.preInit();
        // Boats are Backport Core's (boat/; Core's placer covers their game event); ours saved before load as Core's.
        com.exiledradio.trailsandtalesbackport.boat.BoatContent.preInit();
        com.exiledradio.trailsandtalesbackport.presentation1205.Presentation1205.preInit();
        com.exiledradio.trailsandtalesbackport.structure.StructuresContent.preInit();

        // Client-only setup lives in a class a dedicated server never loads. The call names no client
        // type, so this class verifies on a server - a guarded method here would not.
        if (event.getSide().isClient()) {
            com.exiledradio.trailsandtalesbackport.client.ClientSetup.init();
        }
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        com.exiledradio.trailsandtalesbackport.sniffer.SnifferContent.init();
        Content.COMPOST.handOver();
        com.exiledradio.trailsandtalesbackport.armadillo.ArmadilloContent.init();
        com.exiledradio.trailsandtalesbackport.camel.CamelContent.init();
        com.exiledradio.trailsandtalesbackport.wolf.WolfContent.init();
        com.exiledradio.trailsandtalesbackport.heads.HeadsContent.init();
        com.exiledradio.trailsandtalesbackport.sign.SignsContent.init();
        com.exiledradio.trailsandtalesbackport.biome.CherryGroveContent.init();
        com.exiledradio.trailsandtalesbackport.cherry.CherryContent.init();
        com.exiledradio.trailsandtalesbackport.smithing.SmithingContent.init();
        com.exiledradio.trailsandtalesbackport.sculk.SensorContent.init();
        com.exiledradio.trailsandtalesbackport.structure.StructuresContent.init();
        com.exiledradio.trailsandtalesbackport.mechanics.BlockSounds.apply();
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        com.exiledradio.trailsandtalesbackport.smithing.SmithingContent.postInit();
        if (event.getSide().isClient()) {
            com.exiledradio.trailsandtalesbackport.client.ClientSetup.postInit();
        }
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
    }

    /**
     * Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
     *
     * <p>Reached by name, so a release jar - which has no test classes - never links against them.
     */
    @Mod.EventHandler
    public void serverStarted(FMLServerStartedEvent event) {
        PatchCheck.runIfAsked();
        String selftest = System.getProperty(MOD_ID + ".selftest");
        if (selftest == null || selftest.isEmpty()) {
            return;
        }
        try {
            Class.forName("com.exiledradio.trailsandtalesbackport.selftest.SelfTestRunner")
                    .getMethod("start", String.class).invoke(null, selftest);
        } catch (ReflectiveOperationException e) {
            LOGGER.error("SELFTEST DONE pass=0 fail=1: '{}' requested but the test classes are not in this build.", selftest, e);
            // A test run must always end, or it holds its port and its log files.

            net.minecraftforge.fml.common.FMLCommonHandler.instance().getMinecraftServerInstance().initiateShutdown();
        }
    }
}
