package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class SkySandstoneWallBlock extends WallBlock {
   public SkySandstoneWallBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         properties
            .instrument(NoteBlockInstrument.BASEDRUM)
            .sound(SoundType.STONE)
            .strength(0.75F, 7.0F)
            .requiresCorrectToolForDrops()
            .dynamicShape()
            .forceSolidOn()
      );
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 0;
   }
}
