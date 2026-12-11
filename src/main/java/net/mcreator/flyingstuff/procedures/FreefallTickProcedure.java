package net.mcreator.flyingstuff.procedures;

import javax.annotation.Nullable;
import net.mcreator.flyingstuff.init.FlyingStuffModParticleTypes;
import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent.Post;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber
public class FreefallTickProcedure {
   @SubscribeEvent
   public static void onPlayerTick(Post event) {
      execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (!((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).is_freefall) {
            if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).was_freefall) {
               if (world.isClientSide() && entity instanceof Player playerxx) {
                  net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.play(playerxx, Identifier.fromNamespaceAndPath("flying_stuff", "freefalltransition"), true);
               }

               if (!world.isClientSide() && entity instanceof Player) {
                  PacketDistributor.sendToAllPlayers(
                     new net.mcreator.flyingstuff.network.PlayerAnimationMessage(Component.literal("freefalltransition"), entity.getId(), true),
                     new CustomPacketPayload[0]
                  );
               }
            }

            entity.setNoGravity(false);
            boolean _setval = false;
            FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capability.was_freefall = _setval;
            capability.syncPlayerVariables(entity);
         } else {
            if (entity.isShiftKeyDown()) {
               if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).was_freefall
                  || !((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).is_fast_freefalling) {
                  if (world.isClientSide() && entity instanceof Player player) {
                  net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.play(player, Identifier.fromNamespaceAndPath("flying_stuff", "freefallfast"), true);
               }

                  if (!world.isClientSide() && entity instanceof Player) {
                     PacketDistributor.sendToAllPlayers(
                        new net.mcreator.flyingstuff.network.PlayerAnimationMessage(Component.literal("freefallfast"), entity.getId(), true),
                        new CustomPacketPayload[0]
                     );
                  }

                  boolean _setval = true;
                  FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
                     FlyingStuffModVariables.PLAYER_VARIABLES.get()
                  );
                  capability.is_fast_freefalling = _setval;
                  capability.syncPlayerVariables(entity);
                  if (Mth.nextDouble(RandomSource.create(), 0.0, 1.0) < 0.1 && world instanceof Level _level) {
                     if (!_level.isClientSide()) {
                        _level.playSound(
                           null,
                           BlockPos.containing(x, y, z),
                           (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("flying_stuff:freefall_fast")),
                           SoundSource.PLAYERS,
                           0.3F,
                           1.5F
                        );
                     } else {
                        _level.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("flying_stuff:freefall_fast")),
                           SoundSource.PLAYERS,
                           0.3F,
                           1.5F,
                           false
                        );
                     }
                  }
               }

               entity.setDeltaMovement(
                  new Vec3(entity.getDeltaMovement().x(), Math.min(entity.getDeltaMovement().y() + 0.02, -4.5), entity.getDeltaMovement().z())
               );
            } else {
               if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).was_freefall
                  || ((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).is_fast_freefalling) {
                  if (world.isClientSide() && entity instanceof Player playerx) {
                  net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.play(playerx, Identifier.fromNamespaceAndPath("flying_stuff", "freefall"), true);
               }

                  if (!world.isClientSide() && entity instanceof Player) {
                     PacketDistributor.sendToAllPlayers(
                        new net.mcreator.flyingstuff.network.PlayerAnimationMessage(Component.literal("freefall"), entity.getId(), true),
                        new CustomPacketPayload[0]
                     );
                  }

                  boolean _setval = false;
                  FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
                     FlyingStuffModVariables.PLAYER_VARIABLES.get()
                  );
                  capability.is_fast_freefalling = _setval;
                  capability.syncPlayerVariables(entity);
                  if (Mth.nextDouble(RandomSource.create(), 0.0, 1.0) < 0.1 && world instanceof Level _levelx) {
                     if (!_levelx.isClientSide()) {
                        _levelx.playSound(
                           null,
                           BlockPos.containing(x, y, z),
                           (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("flying_stuff:freefall")),
                           SoundSource.PLAYERS,
                           0.2F,
                           1.0F
                        );
                     } else {
                        _levelx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("flying_stuff:freefall")),
                           SoundSource.PLAYERS,
                           0.2F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               entity.setDeltaMovement(
                  new Vec3(entity.getDeltaMovement().x(), Math.max(entity.getDeltaMovement().y() - 0.02, -1.1), entity.getDeltaMovement().z())
               );
            }

            boolean _setval = true;
            FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capability.was_freefall = _setval;
            capability.syncPlayerVariables(entity);
            entity.setNoGravity(true);
            world.addParticle(
               (SimpleParticleType)FlyingStuffModParticleTypes.FAST.get(),
               x + Mth.nextDouble(RandomSource.create(), -15.0, 15.0),
               y + Mth.nextDouble(RandomSource.create(), -15.0, 15.0),
               z + Mth.nextDouble(RandomSource.create(), -15.0, 15.0),
               0.0,
               1.0,
               0.0
            );
            world.addParticle(
               (SimpleParticleType)FlyingStuffModParticleTypes.FAST.get(),
               x + Mth.nextDouble(RandomSource.create(), -15.0, 15.0),
               y + Mth.nextDouble(RandomSource.create(), -15.0, 15.0),
               z + Mth.nextDouble(RandomSource.create(), -15.0, 15.0),
               0.0,
               1.0,
               0.0
            );
         }

         if (entity.onGround() || entity.isInWater() || entity instanceof LivingEntity _livEnt28 && _livEnt28.isFallFlying() || entity.isPassenger()) {
            if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).was_freefall) {
               if (world.isClientSide() && entity instanceof Player playerxxx) {
                  net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.play(playerxxx, Identifier.fromNamespaceAndPath("flying_stuff", "freefalltransition"), true);
               }

               if (!world.isClientSide() && entity instanceof Player) {
                  PacketDistributor.sendToAllPlayers(
                     new net.mcreator.flyingstuff.network.PlayerAnimationMessage(Component.literal("freefalltransition"), entity.getId(), true),
                     new CustomPacketPayload[0]
                  );
               }
            }

            boolean _setval = false;
            FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capability.is_freefall = _setval;
            capability.syncPlayerVariables(entity);
         }
      }
   }
}
