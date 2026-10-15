package net.mcreator.flyingstuff.procedures;

import java.util.Map.Entry;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.mcreator.flyingstuff.init.FlyingStuffModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class AbyssalDoorOnBlockRightClickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null
         && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == FlyingStuffModItems.MASTER_KEY.get()) {
         BlockPos _bp = BlockPos.containing(x, y, z);
         BlockState _bs = ((Block)FlyingStuffModBlocks.WALKABLE_ABYSSAL_DOOR.get()).defaultBlockState();
         BlockState _bso = world.getBlockState(_bp);

         for (Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
            Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
            if (_property != null && _bs.getValue(_property) != null) {
               try {
                  _bs = (BlockState)_bs.setValue(_property, (Comparable) entry.getValue());
               } catch (Exception var17) {
               }
            }
         }

         world.setBlock(_bp, _bs, 3);
         int _value = 1;
         BlockPos _pos = BlockPos.containing(x, y, z);
         _bso = world.getBlockState(_pos);
         if (_bso.getBlock().getStateDefinition().getProperty("animation") instanceof IntegerProperty _integerPropx
            && _integerPropx.getPossibleValues().contains(_value)) {
            world.setBlock(_pos, (BlockState)_bso.setValue(_integerPropx, _value), 3);
         }

         world.setBlock(BlockPos.containing(x, y + 1.0, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y + 2.0, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y, z + 1.0), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y + 1.0, z + 1.0), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y + 2.0, z + 1.0), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y, z - 1.0), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y + 1.0, z - 1.0), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x, y + 2.0, z - 1.0), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x + 1.0, y, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x + 1.0, y + 1.0, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x + 1.0, y + 2.0, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x - 1.0, y, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x - 1.0, y + 1.0, z), Blocks.AIR.defaultBlockState(), 3);
         world.setBlock(BlockPos.containing(x - 1.0, y + 2.0, z), Blocks.AIR.defaultBlockState(), 3);
      }
   }
}
