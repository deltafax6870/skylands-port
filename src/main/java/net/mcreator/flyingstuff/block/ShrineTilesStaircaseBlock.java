package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class ShrineTilesStaircaseBlock extends StairBlock {
   public ShrineTilesStaircaseBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         Blocks.AIR.defaultBlockState(),
         properties.instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.DEEPSLATE_TILES).strength(-1.0F, 3600000.0F).dynamicShape()
      );
   }

   public float getExplosionResistance() {
      return 10.0F;
   }

   public boolean isRandomlyTicking(BlockState state) {
      return false;
   }
}
