package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class DeactivatedStormBlockBlock extends Block {
   public DeactivatedStormBlockBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         properties
            .sound(SoundType.LODESTONE)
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
}
