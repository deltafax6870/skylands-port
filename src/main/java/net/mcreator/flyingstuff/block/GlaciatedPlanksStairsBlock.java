package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class GlaciatedPlanksStairsBlock extends StairBlock {
   public GlaciatedPlanksStairsBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         Blocks.AIR.defaultBlockState(),
         properties.ignitedByLava().instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).strength(0.7F, 6.0F).dynamicShape()
      );
   }

   public float getExplosionResistance() {
      return 6.0F;
   }

   public boolean isRandomlyTicking(BlockState state) {
      return false;
   }
}
