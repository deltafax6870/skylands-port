package net.mcreator.flyingstuff.network;

import java.util.function.Supplier;
import me.shedaniel.clothconfig2.gui.entries.BooleanListEntry;
import me.shedaniel.clothconfig2.gui.entries.IntegerSliderEntry;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.Clone;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class FlyingStuffModVariables {
   public static boolean CloudActive = true;
   public static BooleanListEntry CloudActiveBolean;
   public static BooleanListEntry CloudBlockActive;
   public static IntegerSliderEntry CloudDist;
   public static BooleanListEntry CloudActiveOutside;
   public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, "flying_stuff");
   public static final Supplier<AttachmentType<FlyingStuffModVariables.PlayerVariables>> PLAYER_VARIABLES = ATTACHMENT_TYPES.register(
      "player_variables", () -> AttachmentType.serializable(FlyingStuffModVariables.PlayerVariables::new).copyOnDeath().build()
   );

   @EventBusSubscriber
   public static class EventBusVariableHandlers {
      @SubscribeEvent
      public static void onPlayerLoggedInSyncPlayerVariables(PlayerLoggedInEvent event) {
         if (!event.getEntity().level().isClientSide()) {
            ((FlyingStuffModVariables.PlayerVariables)event.getEntity().getData(FlyingStuffModVariables.PLAYER_VARIABLES.get()))
               .syncPlayerVariables(event.getEntity());
         }
      }

      @SubscribeEvent
      public static void onPlayerRespawnedSyncPlayerVariables(PlayerRespawnEvent event) {
         if (!event.getEntity().level().isClientSide()) {
            ((FlyingStuffModVariables.PlayerVariables)event.getEntity().getData(FlyingStuffModVariables.PLAYER_VARIABLES.get()))
               .syncPlayerVariables(event.getEntity());
         }
      }

      @SubscribeEvent
      public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerChangedDimensionEvent event) {
         if (!event.getEntity().level().isClientSide()) {
            ((FlyingStuffModVariables.PlayerVariables)event.getEntity().getData(FlyingStuffModVariables.PLAYER_VARIABLES.get()))
               .syncPlayerVariables(event.getEntity());
         }
      }

      @SubscribeEvent
      public static void clonePlayer(Clone event) {
         event.getOriginal().revive();
         FlyingStuffModVariables.PlayerVariables original = (FlyingStuffModVariables.PlayerVariables)event.getOriginal()
            .getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
         FlyingStuffModVariables.PlayerVariables clone = (FlyingStuffModVariables.PlayerVariables)event.getEntity()
            .getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
         if (!event.isWasDeath()) {
            clone.is_freefall = original.is_freefall;
            clone.is_gliding = original.is_gliding;
            clone.was_freefall = original.was_freefall;
            clone.is_fast_freefalling = original.is_fast_freefalling;
            clone.gliding_stamina = original.gliding_stamina;
            clone.is_on_stamina_cooldown = original.is_on_stamina_cooldown;
         }
      }
   }

   public static class PlayerVariables implements INBTSerializable<CompoundTag> {
      public boolean is_freefall = false;
      public boolean is_gliding = false;
      public boolean was_freefall = false;
      public boolean is_fast_freefalling = false;
      public double gliding_stamina = 5.0;
      public boolean is_on_stamina_cooldown = false;

      public void syncPlayerVariables(Entity entity) {
         if (entity instanceof ServerPlayer serverPlayer) {
            PacketDistributor.sendToPlayer(
               serverPlayer,
               new FlyingStuffModVariables.PlayerVariablesSyncMessage(
                  this.is_freefall, this.is_gliding, this.was_freefall, this.is_fast_freefalling, this.gliding_stamina, this.is_on_stamina_cooldown
               ),
               new CustomPacketPayload[0]
            );
         }
      }

      public CompoundTag serializeNBT(Provider provider) {
         CompoundTag nbt = new CompoundTag();
         nbt.putBoolean("is_freefall", this.is_freefall);
         nbt.putBoolean("is_gliding", this.is_gliding);
         nbt.putBoolean("was_freefall", this.was_freefall);
         nbt.putBoolean("is_fast_freefalling", this.is_fast_freefalling);
         nbt.putDouble("gliding_stamina", this.gliding_stamina);
         nbt.putBoolean("is_on_stamina_cooldown", this.is_on_stamina_cooldown);
         return nbt;
      }

      public void deserializeNBT(Provider provider, CompoundTag nbt) {
         this.is_freefall = nbt.getBoolean("is_freefall");
         this.is_gliding = nbt.getBoolean("is_gliding");
         this.was_freefall = nbt.getBoolean("was_freefall");
         this.is_fast_freefalling = nbt.getBoolean("is_fast_freefalling");
         this.gliding_stamina = nbt.getDouble("gliding_stamina");
         this.is_on_stamina_cooldown = nbt.getBoolean("is_on_stamina_cooldown");
      }
   }

   public static record PlayerVariablesSyncMessage(
      boolean is_freefall, boolean is_gliding, boolean was_freefall, boolean is_fast_freefalling, double gliding_stamina, boolean is_on_stamina_cooldown
   ) implements CustomPacketPayload {
      public static final Type<FlyingStuffModVariables.PlayerVariablesSyncMessage> TYPE = new Type(
         ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_variables")
      );
      public static final StreamCodec<RegistryFriendlyByteBuf, FlyingStuffModVariables.PlayerVariablesSyncMessage> STREAM_CODEC = StreamCodec.composite(
         ByteBufCodecs.BOOL,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::is_freefall,
         ByteBufCodecs.BOOL,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::is_gliding,
         ByteBufCodecs.BOOL,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::was_freefall,
         ByteBufCodecs.BOOL,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::is_fast_freefalling,
         ByteBufCodecs.DOUBLE,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::gliding_stamina,
         ByteBufCodecs.BOOL,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::is_on_stamina_cooldown,
         FlyingStuffModVariables.PlayerVariablesSyncMessage::new
      );

      public Type<? extends CustomPacketPayload> type() {
         return TYPE;
      }

      public static void handle(FlyingStuffModVariables.PlayerVariablesSyncMessage message, IPayloadContext context) {
         context.enqueueWork(
            () -> {
               if (!context.flow().isServerbound()) {
                  FlyingStuffModVariables.PlayerVariables variables = (FlyingStuffModVariables.PlayerVariables)context.player()
                     .getData(FlyingStuffModVariables.PLAYER_VARIABLES.get());
                  variables.is_freefall = message.is_freefall();
                  variables.is_gliding = message.is_gliding();
                  variables.was_freefall = message.was_freefall();
                  variables.is_fast_freefalling = message.is_fast_freefalling();
                  variables.gliding_stamina = message.gliding_stamina();
                  variables.is_on_stamina_cooldown = message.is_on_stamina_cooldown();
               }
            }
         );
      }
   }
}
