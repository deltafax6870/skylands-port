package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class CobbledGlaciatedSkyrockStairBlock extends StairBlock {
   public CobbledGlaciatedSkyrockStairBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         Blocks.AIR.defaultBlockState(),
         properties.instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.STONE).strength(1.05F, 10.5F).requiresCorrectToolForDrops().dynamicShape()
      );
   }

   public float getExplosionResistance() {
      return 10.5F;
   }

   public boolean isRandomlyTicking(BlockState state) {
      return false;
   }
}
