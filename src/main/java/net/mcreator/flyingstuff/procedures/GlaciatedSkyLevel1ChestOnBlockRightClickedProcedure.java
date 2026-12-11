package net.mcreator.flyingstuff.procedures;

import java.util.Map.Entry;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.mcreator.flyingstuff.init.FlyingStuffModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class GlaciatedSkyLevel1ChestOnBlockRightClickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null
         && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == FlyingStuffModItems.DIAMOND_LEVEL_1_KEY.get()) {
         (entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY)
            .setCount((entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
         BlockPos _bp = BlockPos.containing(x, y, z);
         BlockState _bs = ((Block)FlyingStuffModBlocks.OPEN_GLACIATED_SKY_LEVEL_1_CHEST.get()).defaultBlockState();
         BlockState _bso = world.getBlockState(_bp);

         for (var entry : _bso.getValues().toList()) {
            Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.property().getName());
            if (_property != null && _bs.getValue(_property) != null) {
               try {
                  _bs = (BlockState)_bs.setValue(_property, (Comparable) entry.value());
               } catch (Exception var18) {
               }
            }
         }

         BlockEntity _bex = world.getBlockEntity(_bp);
         CompoundTag _bnbt = null;
         if (_bex != null) {
            _bnbt = _bex.saveWithFullMetadata(_bex.getLevel().registryAccess());
            _bex.setRemoved();
         }

         world.setBlock(_bp, _bs, 3);
         if (_bnbt != null) {
            BlockEntity var22 = world.getBlockEntity(_bp);
            if (var22 != null) {
               try {
                  var22.loadWithComponents(net.minecraft.world.level.storage.TagValueInput.create(net.minecraft.util.ProblemReporter.DISCARDING, var22.getLevel().registryAccess(), _bnbt));
               } catch (Exception var17) {
               }
            }
         }

         if (world instanceof Level _level) {
            if (!_level.isClientSide()) {
               _level.playSound(
                  null,
                  BlockPos.containing(x, y, z),
                  (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("flying_stuff:chest_unlock")),
                  SoundSource.NEUTRAL,
                  0.8F,
                  1.0F
               );
            } else {
               _level.playLocalSound(
                  x,
                  y,
                  z,
                  (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("flying_stuff:chest_unlock")),
                  SoundSource.NEUTRAL,
                  0.8F,
                  1.0F,
                  false
               );
            }
         }
      }
   }
}
