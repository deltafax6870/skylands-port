package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class PolishedBedrockBlock extends Block {
   public PolishedBedrockBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.LODESTONE).strength(-1.0F, 3600000.0F).requiresCorrectToolForDrops());
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 15;
   }
}
