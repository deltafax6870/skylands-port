package net.mcreator.flyingstuff.block;

import net.mcreator.flyingstuff.procedures.SkyCactusUpdateTickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SkyCactusBlock extends Block {
   public SkyCactusBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.sound(SoundType.BAMBOO).strength(0.9F, 5.0F).noOcclusion().randomTicks().isRedstoneConductor((bs, br, bp) -> false));
   }

   @Override
   public boolean propagatesSkylightDown(BlockState state) {
      return true;
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 0;
   }

   public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
      return Shapes.empty();
   }

   public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
      super.tick(blockstate, world, pos, random);
      int x = pos.getX();
      int y = pos.getY();
      int z = pos.getZ();
      SkyCactusUpdateTickProcedure.execute(world, (double)x, (double)y, (double)z);
   }
}
