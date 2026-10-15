package net.mcreator.flyingstuff.procedures;

import java.util.Map.Entry;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class SmokeFlowerPlantGrowStageUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (Mth.nextDouble(RandomSource.create(), 0.0, 1.0) <= 0.4) {
         BlockPos _bp = BlockPos.containing(x, y, z);
         BlockState _bs = ((Block)FlyingStuffModBlocks.SMOKE_FLOWER_PLANT.get()).defaultBlockState();
         BlockState _bso = world.getBlockState(_bp);

         for (Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
            Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
            if (_property != null && _bs.getValue(_property) != null) {
               try {
                  _bs = (BlockState)_bs.setValue(_property, (Comparable) entry.getValue());
               } catch (Exception var14) {
               }
            }
         }

         world.setBlock(_bp, _bs, 3);
      }
   }
}
