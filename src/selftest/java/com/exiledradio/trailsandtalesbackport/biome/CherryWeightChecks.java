package com.exiledradio.trailsandtalesbackport.biome;

import com.exiledradio.backportcore.CoreConfig;
import com.exiledradio.backportcore.worldgen.BiomeWeights;
import com.exiledradio.trailsandtalesbackport.TrailsAndTalesBackport;
import com.exiledradio.trailsandtalesbackport.selftest.Check;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

/**
 * For the self-test: Backport Core's {@code biomes.weights} line {@code trailsandtalesbackport:cherry_grove} on the cherry grove
 * cells ({@link CherryGroveLayer.Cells}), read from Core's list as a world's layers read it: weight 1 is the old one-in-{@link
 * CherryGroveLayer#CHANCE} draw on every cell, 0 none, 0.5 a subset of about half, 2 a superset of about twice. The
 * page lists the biome and its default.
 */
public final class CherryWeightChecks {

    private static final int SIDE = 256;

    private CherryWeightChecks() {
    }

    public static void run(Check check, long seed) {
        check.ok(BiomeWeights.registered(TrailsAndTalesBackport.MOD_ID, "cherry_grove") != null, "cherry_grove is on Core's Biome Weights page");
        check.eq(1.0D, BiomeWeights.defaultWeight(TrailsAndTalesBackport.MOD_ID, "cherry_grove"), "cherry_grove default weight");
        String[] saved = CoreConfig.biomes.weights;
        try {
            weights(check, seed);
        } finally {
            CoreConfig.biomes.weights = saved;
        }
    }

    private static void weights(Check check, long seed) {
        // The rule before weights, as it was: one cell in CHANCE, by the cells' own seed.
        GenLayer old = new GenLayer(CherryGroveLayer.MASK_SEED) {
            @Override
            public int[] getInts(int x, int z, int width, int depth) {
                int[] out = IntCache.getIntCache(width * depth);
                for (int dz = 0; dz < depth; dz++) {
                    for (int dx = 0; dx < width; dx++) {
                        initChunkSeed(x + dx, z + dz);
                        out[dx + dz * width] = nextInt(CherryGroveLayer.CHANCE) == 0 ? 1 : 0;
                    }
                }
                return out;
            }
        };
        old.initWorldGenSeed(seed);
        GenLayer w1 = cells(seed, "1"), w0 = cells(seed, "0"), wh = cells(seed, "0.5"), w2 = cells(seed, "2");
        // An empty list, or another mod's line, is the default too.
        CoreConfig.biomes.weights = new String[] {"othermod:cherry_grove=0"};
        GenLayer none = new CherryGroveLayer.Cells(CherryGroveLayer.MASK_SEED);
        none.initWorldGenSeed(seed);
        int cells = 0, same = 0, sameOther = 0, def = 0, zero = 0, half = 0, twice = 0, notSubset = 0, notSuperset = 0;
        for (int bx = -2; bx < 2; bx++) {
            for (int bz = -2; bz < 2; bz++) {
                int x = bx * SIDE, z = bz * SIDE;
                int[] o = old.getInts(x, z, SIDE, SIDE).clone();
                int[] a = w1.getInts(x, z, SIDE, SIDE).clone();
                int[] n = none.getInts(x, z, SIDE, SIDE).clone();
                int[] b = w0.getInts(x, z, SIDE, SIDE).clone();
                int[] h = wh.getInts(x, z, SIDE, SIDE).clone();
                int[] t = w2.getInts(x, z, SIDE, SIDE).clone();
                for (int i = 0; i < o.length; i++) {
                    cells++;
                    boolean d = a[i] == 1;
                    same += d == (o[i] == 1) ? 1 : 0;
                    sameOther += n[i] == o[i] ? 1 : 0;
                    def += d ? 1 : 0;
                    zero += b[i];
                    if (h[i] == 1) {
                        half++;
                        notSubset += d ? 0 : 1;
                    }
                    twice += t[i];
                    notSuperset += d && t[i] != 1 ? 1 : 0;
                }
            }
        }
        TrailsAndTalesBackport.LOGGER.info("SELFTEST cherry_grove weights over {} cells: w1 {} w0 {} w0.5 {} w2 {}", cells, def, zero, half, twice);
        check.eq(cells, same, "cherry_grove weight 1: the old rule on every cell (seed parity)");
        check.eq(cells, sameOther, "cherry_grove: another mod's line leaves the old rule");
        check.eq(0, zero, "cherry_grove weight 0: no cell");
        check.eq(0, notSubset, "cherry_grove weight 0.5: only default cells");
        check.ok(half > def * 0.4 && half < def * 0.6, "cherry_grove weight 0.5: about half (" + half + " of " + def + ")");
        check.eq(0, notSuperset, "cherry_grove weight 2: every default cell");
        check.ok(twice > def * 1.85 && twice < def * 2.15, "cherry_grove weight 2: about twice (" + twice + " of " + def + ")");
    }

    /** The cells as a new world builds them under Core's list with this mod's line at {@code weight}. */
    private static GenLayer cells(long seed, String weight) {
        CoreConfig.biomes.weights = new String[] {TrailsAndTalesBackport.MOD_ID + ":cherry_grove=" + weight};
        GenLayer l = new CherryGroveLayer.Cells(CherryGroveLayer.MASK_SEED);
        l.initWorldGenSeed(seed);
        return l;
    }
}
