package net.mcreator.flyingstuff.block;

import net.mcreator.flyingstuff.procedures.LighthouseBlockRedstoneOnProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class LighthouseBlockBlock extends Block {
   public LighthouseBlockBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         properties
            .sound(SoundType.METAL)
            .strength(-1.0F, 3600000.0F)
            .lightLevel(s -> 15)
            .requiresCorrectToolForDrops()
            .postProcess((bs, br, bp) -> bp)
            .emissiveRendering((bs, br, bp) -> true)
      );
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 15;
   }

   public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, net.minecraft.world.level.redstone.Orientation orientation, boolean moving) {
      super.neighborChanged(blockstate, world, pos, neighborBlock, orientation, moving);
      if (world.getBestNeighborSignal(pos) > 0) {
         LighthouseBlockRedstoneOnProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
      }
   }
}
