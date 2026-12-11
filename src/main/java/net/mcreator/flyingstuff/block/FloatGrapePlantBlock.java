package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FloatGrapePlantBlock extends Block {
   public FloatGrapePlantBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.sound(SoundType.GRASS).strength(0.15F, 1.0F).noCollision().noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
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
}
