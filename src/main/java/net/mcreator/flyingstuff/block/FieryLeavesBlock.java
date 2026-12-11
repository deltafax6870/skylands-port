package net.mcreator.flyingstuff.block;

import java.util.List;
import net.mcreator.flyingstuff.procedures.FieryLeavesClientDisplayRandomTickProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.api.distmarker.Dist;

public class FieryLeavesBlock extends LeavesBlock {
   public FieryLeavesBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(0.0F, properties);
   }



   @Override
   public int getLightDampening(BlockState state) {
      return 5;
   }

   public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
      return Shapes.empty();
   }
   public void animateTick(BlockState blockstate, Level world, BlockPos pos, RandomSource random) {
      super.animateTick(blockstate, world, pos, random);
      Player entity = Minecraft.getInstance().player;
      int x = pos.getX();
      int y = pos.getY();
      int z = pos.getZ();
      FieryLeavesClientDisplayRandomTickProcedure.execute(world, (double)x, (double)y, (double)z);
   }
   @Override
   protected void spawnFallingLeavesParticle(net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random) {
      // Original leaves had no falling-leaf particle effect.
   }
   public static final com.mojang.serialization.MapCodec<FieryLeavesBlock> CODEC = simpleCodec(FieryLeavesBlock::new);
   @Override
   public com.mojang.serialization.MapCodec<FieryLeavesBlock> codec() { return CODEC; }
}
