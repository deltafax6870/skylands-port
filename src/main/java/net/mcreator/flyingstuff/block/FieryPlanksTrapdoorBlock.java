package net.mcreator.flyingstuff.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class FieryPlanksTrapdoorBlock extends TrapDoorBlock {
   public FieryPlanksTrapdoorBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         BlockSetType.OAK,
         properties
            .ignitedByLava()
            .instrument(NoteBlockInstrument.BASS)
            .sound(SoundType.WOOD)
            .strength(1.0F, 10.0F)
            .noOcclusion()
            .isRedstoneConductor((bs, br, bp) -> false)
            .dynamicShape()
      );
   }

   @Override
   public int getLightDampening(BlockState state) {
      return 0;
   }
}
