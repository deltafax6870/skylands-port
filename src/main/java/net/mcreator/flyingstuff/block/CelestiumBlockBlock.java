package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class CelestiumBlockBlock extends Block {
   public CelestiumBlockBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.sound(SoundType.LODESTONE).strength(1.7F, 19.0F).lightLevel(s -> 8).requiresCorrectToolForDrops());
   }

   @Override
   public boolean propagatesSkylightDown(BlockState state) {
      return true;
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 0;
   }
}
