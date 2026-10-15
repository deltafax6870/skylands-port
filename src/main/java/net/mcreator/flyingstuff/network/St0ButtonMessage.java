package net.mcreator.flyingstuff.network;

import java.util.HashMap;
import net.mcreator.flyingstuff.procedures.St0page1Procedure;
import net.mcreator.flyingstuff.world.inventory.St0Menu;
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

public record St0ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
   public static final Type<St0ButtonMessage> TYPE = new Type(ResourceLocation.fromNamespaceAndPath("flying_stuff", "st0_button"));
   public static final StreamCodec<RegistryFriendlyByteBuf, St0ButtonMessage> STREAM_CODEC = StreamCodec.composite(
      ByteBufCodecs.INT,
      St0ButtonMessage::buttonID,
      ByteBufCodecs.INT,
      St0ButtonMessage::x,
      ByteBufCodecs.INT,
      St0ButtonMessage::y,
      ByteBufCodecs.INT,
      St0ButtonMessage::z,
      St0ButtonMessage::new
   );

   public Type<? extends CustomPacketPayload> type() {
      return TYPE;
   }

   public static void handle(St0ButtonMessage message, IPayloadContext context) {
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
      HashMap guistate = St0Menu.guistate;
      if (world.hasChunkAt(new BlockPos(x, y, z)) && buttonID == 0) {
         St0page1Procedure.execute(world, (double)x, (double)y, (double)z, entity);
      }
   }
}
