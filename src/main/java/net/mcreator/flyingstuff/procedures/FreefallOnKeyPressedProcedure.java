package net.mcreator.flyingstuff.procedures;

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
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
               if (world.isClientSide() && entity instanceof AbstractClientPlayer player) {
                  ModifierLayer<IAnimation> animation = (ModifierLayer<IAnimation>)PlayerAnimationAccess.getPlayerAssociatedData(player)
                     .get(ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_animation"));
                  if (animation != null) {
                     animation.setAnimation(
                        PlayerAnimationRegistry.getAnimation(ResourceLocation.fromNamespaceAndPath("flying_stuff", "freefall")).playAnimation()
                     );
                  }
               }

               if (!world.isClientSide() && entity instanceof Player) {
                  PacketDistributor.sendToAllPlayers(
                     new SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage(Component.literal("freefall"), entity.getId(), true),
                     new CustomPacketPayload[0]
                  );
               }

               if (entity instanceof Player _player) {
                  _player.getAbilities().flying = false;
                  _player.onUpdateAbilities();
               }
            }
         } else {
            if (world.isClientSide() && entity instanceof AbstractClientPlayer playerx) {
               ModifierLayer<IAnimation> animation = (ModifierLayer<IAnimation>)PlayerAnimationAccess.getPlayerAssociatedData(playerx)
                  .get(ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_animation"));
               if (animation != null) {
                  animation.setAnimation(
                     PlayerAnimationRegistry.getAnimation(ResourceLocation.fromNamespaceAndPath("flying_stuff", "freefalltransition")).playAnimation()
                  );
               }
            }

            if (!world.isClientSide() && entity instanceof Player) {
               PacketDistributor.sendToAllPlayers(
                  new SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage(Component.literal("freefalltransition"), entity.getId(), true),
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
