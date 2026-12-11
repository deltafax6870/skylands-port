package net.mcreator.flyingstuff.procedures;

import net.mcreator.flyingstuff.entity.SkyPharaohEntity;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class SkyPharaohOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null && (entity instanceof Mob _mobEnt ? _mobEnt.getTarget() : null) instanceof Player && Math.random() < 0.008) {
         if (entity instanceof SkyPharaohEntity) {
            ((SkyPharaohEntity)entity).setAnimation("animation.model.evoke");
         }

         if (world instanceof ServerLevel _level) {
            _level.getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, net.minecraft.server.permissions.PermissionSet.ALL_PERMISSIONS, "", Component.literal(""), _level.getServer(), null)
                     .withSuppressedOutput(),
                  "summon minecraft:husk"
               );
         }
      }
   }
}
