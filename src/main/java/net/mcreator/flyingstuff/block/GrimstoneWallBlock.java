package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class GrimstoneWallBlock extends WallBlock {
   public GrimstoneWallBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         properties
            .instrument(NoteBlockInstrument.BASEDRUM)
            .sound(SoundType.STONE)
            .strength(1.3F, 10.0F)
            .requiresCorrectToolForDrops()
            .dynamicShape()
            .forceSolidOn()
      );
   }
}
