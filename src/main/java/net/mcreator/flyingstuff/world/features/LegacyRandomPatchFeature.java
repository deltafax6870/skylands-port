package net.mcreator.flyingstuff.world.features;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/** Recreates the original triangular patch spread after removal of the vanilla feature. */
public final class LegacyRandomPatchFeature extends Feature<LegacyRandomPatchConfiguration> {
    public LegacyRandomPatchFeature() { super(LegacyRandomPatchConfiguration.CODEC); }

    @Override
    public boolean place(FeaturePlaceContext<LegacyRandomPatchConfiguration> context) {
        var config = context.config();
        var random = context.random();
        var pos = new BlockPos.MutableBlockPos();
        int xz = config.xzSpread() + 1;
        int y = config.ySpread() + 1;
        int placed = 0;
        for (int i = 0; i < config.tries(); i++) {
            pos.setWithOffset(context.origin(), random.nextInt(xz) - random.nextInt(xz),
                    random.nextInt(y) - random.nextInt(y), random.nextInt(xz) - random.nextInt(xz));
            if (config.feature().value().place(context.level(), context.chunkGenerator(), random, pos)) placed++;
        }
        return placed > 0;
    }
}
