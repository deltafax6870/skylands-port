package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class CelestialPlanksBlock extends Block {
   public CelestialPlanksBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.ignitedByLava().instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).strength(1.1F, 11.0F));
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 15;
   }
}
