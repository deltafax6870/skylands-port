package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class CelestineblockBlock extends Block {
   public CelestineblockBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.sound(SoundType.AMETHYST).strength(1.4F, 15.0F).lightLevel(s -> 1).requiresCorrectToolForDrops());
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 15;
   }
}
