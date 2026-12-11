package net.mcreator.flyingstuff.block;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class LavicFungusBlockBlock extends LeavesBlock {
   public LavicFungusBlockBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(0.0F,
         properties
            .sound(SoundType.SHROOMLIGHT)
            .strength(0.3F, 6.0F)
            .lightLevel(s -> 1)
            .noOcclusion()
            .postProcess((bs, br, bp) -> bp)
            .emissiveRendering((bs, br, bp) -> true)
            .isRedstoneConductor((bs, br, bp) -> false)
      );
   }



   @Override
   public int getLightDampening(BlockState state) {
      return 10;
   }

   public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
      return Shapes.empty();
   }
   @Override
   protected void spawnFallingLeavesParticle(net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random) {
      // Original leaves had no falling-leaf particle effect.
   }
   public static final com.mojang.serialization.MapCodec<LavicFungusBlockBlock> CODEC = simpleCodec(LavicFungusBlockBlock::new);
   @Override
   public com.mojang.serialization.MapCodec<LavicFungusBlockBlock> codec() { return CODEC; }
}
