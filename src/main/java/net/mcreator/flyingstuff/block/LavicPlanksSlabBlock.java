package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class LavicPlanksSlabBlock extends SlabBlock {
   public LavicPlanksSlabBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.ignitedByLava().instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).strength(1.1F, 11.0F).dynamicShape());
   }
}
