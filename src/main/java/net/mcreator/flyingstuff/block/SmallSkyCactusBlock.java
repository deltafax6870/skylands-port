package net.mcreator.flyingstuff.block;

import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.OffsetType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class SmallSkyCactusBlock extends FlowerBlock {
   public SmallSkyCactusBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         MobEffects.SPEED,
         100.0F,
         properties
            .mapColor(MapColor.PLANT)
            .sound(SoundType.GRASS)
            .strength(0.2F, 0.5F)
            .noCollision()
            .replaceable()
            .offsetType(OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)
      );
   }

   public int m_53522_() {
      return 100;
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 100;
   }

   public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 60;
   }

   public boolean mayPlaceOn(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
      return groundState.is(Blocks.SAND)
         || groundState.is((Block)FlyingStuffModBlocks.SKY_SAND.get())
         || groundState.is((Block)FlyingStuffModBlocks.MOSSY_SKY_SANDSTONE_BRICKS.get())
         || groundState.is((Block)FlyingStuffModBlocks.MOSSY_SKY_SANDSTONE.get());
   }

   public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
      BlockPos blockpos = pos.below();
      BlockState groundState = worldIn.getBlockState(blockpos);
      return this.mayPlaceOn(groundState, worldIn, blockpos);
   }
}
