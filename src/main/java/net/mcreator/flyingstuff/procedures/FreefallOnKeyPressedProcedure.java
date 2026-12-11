package net.mcreator.flyingstuff.procedures;

import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.network.PacketDistributor;

public class FreefallOnKeyPressedProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (!((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).is_freefall) {
            if (!entity.onGround()) {
               boolean _setval = true;
               FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
                  FlyingStuffModVariables.PLAYER_VARIABLES.get()
               );
               capability.is_freefall = _setval;
               capability.syncPlayerVariables(entity);
               _setval = true;
               capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
               capability.was_freefall = _setval;
               capability.syncPlayerVariables(entity);
               if (world.isClientSide() && entity instanceof Player player) {
                  net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.play(player, Identifier.fromNamespaceAndPath("flying_stuff", "freefall"), true);
               }

               if (!world.isClientSide() && entity instanceof Player) {
                  PacketDistributor.sendToAllPlayers(
                     new net.mcreator.flyingstuff.network.PlayerAnimationMessage(Component.literal("freefall"), entity.getId(), true),
                     new CustomPacketPayload[0]
                  );
               }

               if (entity instanceof Player _player) {
                  _player.getAbilities().flying = false;
                  _player.onUpdateAbilities();
               }
            }
         } else {
            if (world.isClientSide() && entity instanceof Player playerx) {
                  net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.play(playerx, Identifier.fromNamespaceAndPath("flying_stuff", "freefalltransition"), true);
               }

            if (!world.isClientSide() && entity instanceof Player) {
               PacketDistributor.sendToAllPlayers(
                  new net.mcreator.flyingstuff.network.PlayerAnimationMessage(Component.literal("freefalltransition"), entity.getId(), true),
                  new CustomPacketPayload[0]
               );
            }

            boolean _setvalx = false;
            FlyingStuffModVariables.PlayerVariables capabilityx = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capabilityx.is_freefall = _setvalx;
            capabilityx.syncPlayerVariables(entity);
            _setvalx = false;
            capabilityx = (FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
            capabilityx.was_freefall = _setvalx;
            capabilityx.syncPlayerVariables(entity);
         }
      }
   }
}
