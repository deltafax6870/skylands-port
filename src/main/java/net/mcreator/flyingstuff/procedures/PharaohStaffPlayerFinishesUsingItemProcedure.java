package net.mcreator.flyingstuff.procedures;

import net.mcreator.flyingstuff.init.FlyingStuffModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class PharaohStaffPlayerFinishesUsingItemProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
      if (entity != null) {
         if (entity instanceof Player _player) {
            _player.getCooldowns().addCooldown(itemstack, 260);
         }

         if (world instanceof ServerLevel && entity instanceof ServerPlayer) {
            itemstack.hurtAndBreak(1, (ServerLevel)world, (ServerPlayer)entity, _broken -> {
            });
         }

         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = ((EntityType)FlyingStuffModEntities.FRIENDLY_VEX.get())
               .spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
            if (entityToSpawn != null) {
               entityToSpawn.setYRot(world.getRandom().nextFloat() * 360.0F);
            }
         }

         if (world instanceof ServerLevel _levelx) {
            Entity entityToSpawn = ((EntityType)FlyingStuffModEntities.FRIENDLY_VEX.get())
               .spawn(_levelx, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
            if (entityToSpawn != null) {
               entityToSpawn.setYRot(world.getRandom().nextFloat() * 360.0F);
            }
         }

         if (world instanceof ServerLevel _levelxx) {
            Entity entityToSpawn = ((EntityType)FlyingStuffModEntities.FRIENDLY_VEX.get())
               .spawn(_levelxx, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
            if (entityToSpawn != null) {
               entityToSpawn.setYRot(world.getRandom().nextFloat() * 360.0F);
            }
         }
      }
   }
}
