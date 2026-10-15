package net.mcreator.flyingstuff.procedures;

import java.util.Map.Entry;
import javax.annotation.Nullable;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock;

@EventBusSubscriber
public class FieryLogOnBlockRightClickedProcedure {
   @SubscribeEvent
   public static void onRightClickBlock(RightClickBlock event) {
      if (event.getHand() == event.getEntity().getUsedItemHand()) {
         execute(event, event.getLevel(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ(), event.getEntity());
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof AxeItem) {
         if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == FlyingStuffModBlocks.FIERY_LOG.get()) {
            BlockPos _bp = BlockPos.containing(x, y, z);
            BlockState _bs = ((Block)FlyingStuffModBlocks.STRIPPED_FIERYLOG.get()).defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);

            for (Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
               Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
               if (_property != null && _bs.getValue(_property) != null) {
                  try {
                     _bs = (BlockState)_bs.setValue(_property, (Comparable) entry.getValue());
                  } catch (Exception var19) {
                  }
               }
            }

            world.setBlock(_bp, _bs, 3);
            ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
            if (world instanceof ServerLevel && entity instanceof ServerPlayer) {
               _ist.hurtAndBreak(1, (ServerLevel)world, (ServerPlayer)entity, _broken -> {
               });
            }
         }

         if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == FlyingStuffModBlocks.GLACIATED_LOG.get()) {
            BlockPos _bp = BlockPos.containing(x, y, z);
            BlockState _bs = ((Block)FlyingStuffModBlocks.STRIPPED_GLACIATEDLOG.get()).defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);

            for (Entry<Property<?>, Comparable<?>> entryx : _bso.getValues().entrySet()) {
               Property _property = _bs.getBlock().getStateDefinition().getProperty(entryx.getKey().getName());
               if (_property != null && _bs.getValue(_property) != null) {
                  try {
                     _bs = (BlockState)_bs.setValue(_property, (Comparable) entryx.getValue());
                  } catch (Exception var18) {
                  }
               }
            }

            world.setBlock(_bp, _bs, 3);
            ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
            if (world instanceof ServerLevel && entity instanceof ServerPlayer) {
               _ist.hurtAndBreak(1, (ServerLevel)world, (ServerPlayer)entity, _broken -> {
               });
            }
         }

         if (world.getBlockState(BlockPos.containing(x, y, z)).getBlock() == FlyingStuffModBlocks.LAVIC_STEM.get()) {
            BlockPos _bp = BlockPos.containing(x, y, z);
            BlockState _bs = ((Block)FlyingStuffModBlocks.STRIPPED_LAVIC_STEM.get()).defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);

            for (Entry<Property<?>, Comparable<?>> entryxx : _bso.getValues().entrySet()) {
               Property _property = _bs.getBlock().getStateDefinition().getProperty(entryxx.getKey().getName());
               if (_property != null && _bs.getValue(_property) != null) {
                  try {
                     _bs = (BlockState)_bs.setValue(_property, (Comparable) entryxx.getValue());
                  } catch (Exception var17) {
                  }
               }
            }

            world.setBlock(_bp, _bs, 3);
            ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
            if (world instanceof ServerLevel && entity instanceof ServerPlayer) {
               _ist.hurtAndBreak(1, (ServerLevel)world, (ServerPlayer)entity, _broken -> {
               });
            }
         }
      }
   }
}
