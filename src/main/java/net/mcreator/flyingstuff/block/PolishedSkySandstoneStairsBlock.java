package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class PolishedSkySandstoneStairsBlock extends StairBlock {
   public PolishedSkySandstoneStairsBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         Blocks.AIR.defaultBlockState(),
         properties.instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.STONE).strength(0.8F, 7.0F).requiresCorrectToolForDrops().dynamicShape()
      );
   }

   public float getExplosionResistance() {
      return 7.0F;
   }

   public boolean isRandomlyTicking(BlockState state) {
      return false;
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 0;
   }
}
