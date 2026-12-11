package net.mcreator.flyingstuff.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record PlayerAnimationMessage(Component animation, int target, boolean override) implements CustomPacketPayload {
    public static final Type<PlayerAnimationMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath("flying_stuff", "player_animation_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PlayerAnimationMessage> STREAM_CODEC = StreamCodec.composite(
            ComponentSerialization.STREAM_CODEC, PlayerAnimationMessage::animation,
            ByteBufCodecs.INT, PlayerAnimationMessage::target,
            ByteBufCodecs.BOOL, PlayerAnimationMessage::override, PlayerAnimationMessage::new);

    @Override
    public Type<PlayerAnimationMessage> type() { return TYPE; }

    public static void handle(PlayerAnimationMessage message, IPayloadContext context) {
        context.enqueueWork(() -> net.mcreator.flyingstuff.client.animation.SkyPlayerAnimations.handle(message, context));
    }
}
