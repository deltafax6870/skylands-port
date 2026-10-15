package net.mcreator.flyingstuff.network;

import net.mcreator.flyingstuff.procedures.FreefallOnKeyPressedProcedure;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record FreefallMessage(int kind, int pressedms) implements CustomPacketPayload {
   public static final Type<FreefallMessage> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("flying_stuff", "freefall"));
   public static final StreamCodec<RegistryFriendlyByteBuf, FreefallMessage> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.INT, FreefallMessage::kind, ByteBufCodecs.INT, FreefallMessage::pressedms, FreefallMessage::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(FreefallMessage message, IPayloadContext context) {
      context.enqueueWork(() -> pressAction(context.player(), message.kind(), message.pressedms()));
   }

   public static void pressAction(Player entity, int type, int pressedms) {
      Level world = entity.level();
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      if (world.hasChunkAt(entity.blockPosition()) && type == 0) {
         FreefallOnKeyPressedProcedure.execute(world, entity);
      }
   }
}
