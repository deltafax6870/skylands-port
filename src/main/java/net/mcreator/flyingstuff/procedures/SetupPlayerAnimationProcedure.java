package net.mcreator.flyingstuff.procedures;

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationFactory;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import javax.annotation.Nullable;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

@EventBusSubscriber(
   modid = "flying_stuff",
   bus = Bus.MOD,
   value = {Dist.CLIENT}
)
public class SetupPlayerAnimationProcedure {
   @SubscribeEvent
   public static void onClientSetup(FMLClientSetupEvent event) {
      PlayerAnimationFactory.ANIMATION_DATA_FACTORY
         .registerFactory(
            ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_animation"), 1000, SetupPlayerAnimationProcedure::registerPlayerAnimations
         );
   }

   private static IAnimation registerPlayerAnimations(AbstractClientPlayer player) {
      return new ModifierLayer();
   }

   public static void execute() {
      execute(null);
   }

   private static void execute(@Nullable Event event) {
   }

   public static record FlyingStuffModAnimationMessage(Component animation, int target, boolean override) implements CustomPacketPayload {
      public static final Type<SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage> TYPE = new Type(
         ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_animation_sync")
      );
      public static final StreamCodec<RegistryFriendlyByteBuf, SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage> STREAM_CODEC = StreamCodec.composite(
         ComponentSerialization.STREAM_CODEC,
         SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage::animation,
         ByteBufCodecs.INT,
         SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage::target,
         ByteBufCodecs.BOOL,
         SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage::override,
         SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage::new
      );

      public Type<? extends CustomPacketPayload> type() {
         return TYPE;
      }

      public static void handle(SetupPlayerAnimationProcedure.FlyingStuffModAnimationMessage message, IPayloadContext context) {
         context.enqueueWork(
            () -> {
               Level level = context.player().level();
               if (level.getEntity(message.target()) != null) {
                  Player player = (Player)level.getEntity(message.target());
                  if (player instanceof AbstractClientPlayer player_) {
                     ModifierLayer<IAnimation> animation = (ModifierLayer<IAnimation>)PlayerAnimationAccess.getPlayerAssociatedData(player_)
                        .get(ResourceLocation.fromNamespaceAndPath("flying_stuff", "player_animation"));
                     if (animation != null && (message.override() || !animation.isActive())) {
                        animation.setAnimation(
                           PlayerAnimationRegistry.getAnimation(ResourceLocation.fromNamespaceAndPath("flying_stuff", message.animation().getString()))
                              .playAnimation()
                        );
                     }
                  }
               }
            }
         );
      }
   }
}
