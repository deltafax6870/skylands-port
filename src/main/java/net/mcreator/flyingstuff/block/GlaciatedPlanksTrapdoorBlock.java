package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class GlaciatedPlanksTrapdoorBlock extends TrapDoorBlock {
   public GlaciatedPlanksTrapdoorBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(BlockSetType.OAK, properties.ignitedByLava().instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).strength(0.7F, 6.0F).dynamicShape());
   }
}
