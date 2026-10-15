package net.mcreator.flyingstuff.procedures;

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import javax.annotation.Nullable;
import net.mcreator.flyingstuff.init.FlyingStuffModBlocks;
import net.mcreator.flyingstuff.init.FlyingStuffModEnchantments;
import net.mcreator.flyingstuff.init.FlyingStuffModItems;
import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent.Post;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber
public class GliderItemInHandTickProcedure {
   @SubscribeEvent
   public static void onPlayerTick(Post event) {
      execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity.onGround()
            || ((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).is_on_stamina_cooldown
            || (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() != FlyingStuffModItems.GLIDER.get()) {
            entity.setNoGravity(false);
            if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).is_gliding) {
               if (world.isClientSide() && entity instanceof AbstractClientPlayer player) {
                  ModifierLayer<IAnimation> animation = (ModifierLayer<IAnimation>)PlayerAnimationAccess.getPlayerAssociatedData(player)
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
            }

            boolean _setval = false;
            FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capability.is_gliding = _setval;
            capability.syncPlayerVariables(entity);
            double _setvalx = Math.min(
               ((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).gliding_stamina + 0.05, 6.0
            );
            FlyingStuffModVariables.PlayerVariables capabilityx = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capabilityx.gliding_stamina = _setvalx;
            capabilityx.syncPlayerVariables(entity);
            if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).gliding_stamina > 5.0) {
               _setval = false;
               capabilityx = (FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
               capabilityx.is_on_stamina_cooldown = _setval;
               capabilityx.syncPlayerVariables(entity);
            }
         } else if (((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).gliding_stamina > 0.2) {
            boolean _setval = false;
            FlyingStuffModVariables.PlayerVariables capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capability.is_freefall = _setval;
            capability.syncPlayerVariables(entity);
            if (world.isClientSide() && entity instanceof AbstractClientPlayer playerx) {
               ModifierLayer<IAnimation> animation = (ModifierLayer<IAnimation>)PlayerAnimationAccess.getPlayerAssociatedData(playerx)
                  .get(ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_animation"));
               if (animation != null) {
                  animation.setAnimation(
                     PlayerAnimationRegistry.getAnimation(ResourceLocation.fromNamespaceAndPath("flying_stuff", "animation.player.glide")).playAnimation()
                  );
               }
            }

            if (!world.isClientSide() && entity instanceof Player) {
               PacketDistributor.sendToAllPlayers(
                  new SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage(Component.literal("animation.player.glide"), entity.getId(), true),
                  new CustomPacketPayload[0]
               );
            }

            entity.setNoGravity(true);
            if (world.getBlockState(BlockPos.containing(x, y - 4.0, z)).getBlock() != FlyingStuffModBlocks.MECHANICAL_GEYSER.get()
               && world.getBlockState(BlockPos.containing(x, y - 3.0, z)).getBlock() != FlyingStuffModBlocks.MECHANICAL_GEYSER.get()
               && world.getBlockState(BlockPos.containing(x, y - 2.0, z)).getBlock() != FlyingStuffModBlocks.MECHANICAL_GEYSER.get()
               && world.getBlockState(BlockPos.containing(x, y - 1.0, z)).getBlock() != FlyingStuffModBlocks.MECHANICAL_GEYSER.get()) {
               entity.setDeltaMovement(
                  new Vec3(entity.getDeltaMovement().x(), Math.max(entity.getDeltaMovement().y() - 0.02, -0.04), entity.getDeltaMovement().z())
               );
            } else {
               entity.setDeltaMovement(
                  new Vec3(entity.getDeltaMovement().x(), Math.min(entity.getDeltaMovement().y() + 0.065, 15.0), entity.getDeltaMovement().z())
               );
            }

            entity.fallDistance = 0.0F;
            _setval = true;
            capability = (FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
            capability.is_gliding = _setval;
            capability.syncPlayerVariables(entity);
            if (entity instanceof LivingEntity _livEnt) {
               _livEnt.getMainHandItem();
            }

            double _setvalx = ((FlyingStuffModVariables.PlayerVariables)entity.getData(FlyingStuffModVariables.PLAYER_VARIABLES.get())).gliding_stamina
               - (
                  0.024
                     - 0.004
                        * (double)(
                           entity instanceof LivingEntity _le
                              ? EnchantmentHelper.getEnchantmentLevel(FlyingStuffModEnchantments.lightweight(entity.level().registryAccess()), _le)
                              : 0
                        )
               );
            FlyingStuffModVariables.PlayerVariables capabilityx = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capabilityx.gliding_stamina = _setvalx;
            capabilityx.syncPlayerVariables(entity);
         } else {
            boolean _setvalx = true;
            FlyingStuffModVariables.PlayerVariables capabilityx = (FlyingStuffModVariables.PlayerVariables)entity.getData(
               FlyingStuffModVariables.PLAYER_VARIABLES.get()
            );
            capabilityx.is_on_stamina_cooldown = _setvalx;
            capabilityx.syncPlayerVariables(entity);
         }
      }
   }
}
