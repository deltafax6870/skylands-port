package net.mcreator.flyingstuff.procedures;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.warden.Warden;

public class HiddenOnEffectActiveTickProcedure {
   public static void execute(Entity entity) {
      if (entity != null && !(entity instanceof Warden)) {
         if (!entity.level().isClientSide() && entity.level().getServer() != null) {
            entity.level().getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(
                     CommandSource.NULL,
                     entity.position(),
                     entity.getRotationVector(),
                     entity.level() instanceof ServerLevel ? (ServerLevel)entity.level() : null,
                     net.minecraft.server.permissions.PermissionSet.ALL_PERMISSIONS,
                     entity.getName().getString(),
                     entity.getDisplayName(),
                     entity.level().getServer(),
                     entity
                  ),
                  "team add mobc"
               );
         }

         if (!entity.level().isClientSide() && entity.level().getServer() != null) {
            entity.level().getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(
                     CommandSource.NULL,
                     entity.position(),
                     entity.getRotationVector(),
                     entity.level() instanceof ServerLevel ? (ServerLevel)entity.level() : null,
                     net.minecraft.server.permissions.PermissionSet.ALL_PERMISSIONS,
                     entity.getName().getString(),
                     entity.getDisplayName(),
                     entity.level().getServer(),
                     entity
                  ),
                  "team join mobc"
               );
         }
      }
   }
}
