package net.mcreator.flyingstuff.network;

import java.util.HashMap;
import net.mcreator.flyingstuff.procedures.St0page2Procedure;
import net.mcreator.flyingstuff.world.inventory.St1Menu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record St1ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
   public static final Type<St1ButtonMessage> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("flying_stuff", "st1_button"));
   public static final StreamCodec<RegistryFriendlyByteBuf, St1ButtonMessage> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.INT,
      St1ButtonMessage::buttonID,
      ByteBufCodecs.INT,
      St1ButtonMessage::x,
      ByteBufCodecs.INT,
      St1ButtonMessage::y,
      ByteBufCodecs.INT,
      St1ButtonMessage::z,
      St1ButtonMessage::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(St1ButtonMessage message, IPayloadContext context) {
      context.enqueueWork(() -> {
         Player entity = context.player();
         int buttonID = message.buttonID();
         int x = message.x();
         int y = message.y();
         int z = message.z();
         handleButtonAction(entity, buttonID, x, y, z);
      });
   }

   public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
      Level world = entity.level();
      HashMap guistate = St1Menu.guistate;
      if (world.hasChunkAt(new BlockPos(x, y, z)) && buttonID == 1) {
         St0page2Procedure.execute(world, (double)x, (double)y, (double)z, entity);
      }
   }
}
