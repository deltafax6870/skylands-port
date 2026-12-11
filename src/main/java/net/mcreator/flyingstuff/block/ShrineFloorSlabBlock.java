package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class ShrineFloorSlabBlock extends SlabBlock {
   public ShrineFloorSlabBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties.instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.DEEPSLATE_TILES).strength(-1.0F, 3600000.0F).dynamicShape());
   }
}
