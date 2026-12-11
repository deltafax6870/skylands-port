package net.mcreator.flyingstuff.block;

import net.mcreator.flyingstuff.init.FlyingStuffModFluids;
import net.mcreator.flyingstuff.procedures.MoltenMetalMobplayerCollidesBlockProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class MoltenMetalBlock extends LiquidBlock {
   public MoltenMetalBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(
         (FlowingFluid)FlyingStuffModFluids.MOLTEN_METAL.get(),
         properties
            .mapColor(MapColor.FIRE)
            .strength(100.0F)
            .postProcess((bs, br, bp) -> bp)
            .emissiveRendering((bs, br, bp) -> true)
            .lightLevel(s -> 15)
            .noCollision()
            .noLootTable()
            .liquid()
            .pushReaction(PushReaction.DESTROY)
            .sound(SoundType.EMPTY)
            .replaceable()
      );
   }

   public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity, net.minecraft.world.entity.InsideBlockEffectApplier effectApplier, boolean isPrecise) {
      super.entityInside(blockstate, world, pos, entity, effectApplier, isPrecise);
      MoltenMetalMobplayerCollidesBlockProcedure.execute(entity);
   }
}
