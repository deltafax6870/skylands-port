package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.util.TriState;

public class LavicSkymetalGrassBlock extends Block {
   public LavicSkymetalGrassBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.STONE).strength(1.1F, 15.0F).requiresCorrectToolForDrops());
   }

   @Override
   public boolean propagatesSkylightDown(BlockState state) {
      return true;
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 0;
   }

   public TriState canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, BlockState plant) {
      return TriState.TRUE;
   }
}
