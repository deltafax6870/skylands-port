package net.mcreator.flyingstuff.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class SulfurSandBlock extends FallingBlock {
   public static final MapCodec<SulfurSandBlock> CODEC = RecordCodecBuilder.mapCodec(
      instance -> instance.group(Properties.CODEC.fieldOf("properties").forGetter(BlockBehaviour::properties)).apply(instance, props -> new SulfurSandBlock())
   );

   public MapCodec<SulfurSandBlock> codec() {
      return CODEC;
   }

   public SulfurSandBlock() {
      super(Properties.of().instrument(NoteBlockInstrument.SNARE).sound(SoundType.SAND).strength(1.0F, 8.5F).requiresCorrectToolForDrops());
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 15;
   }
}
