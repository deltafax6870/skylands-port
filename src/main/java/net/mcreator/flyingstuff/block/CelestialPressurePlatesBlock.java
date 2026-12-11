package net.mcreator.flyingstuff.block;

import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class CelestialPressurePlatesBlock extends PressurePlateBlock {
   public CelestialPressurePlatesBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         BlockSetType.OAK,
         properties.ignitedByLava().instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).strength(1.1F, 11.0F).dynamicShape().forceSolidOn()
      );
   }
}
