package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class CristalizediceBlock extends Block {
   public CristalizediceBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         properties
            .sound(SoundType.AMETHYST)
            .strength(0.6F, 4.0F)
            .lightLevel(s -> 3)
            .requiresCorrectToolForDrops()
            .friction(0.9F)
            .postProcess((bs, br, bp) -> bp)
            .emissiveRendering((bs, br, bp) -> true)
      );
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 13;
   }
}
