package net.mcreator.flyingstuff.client.animation;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.mcreator.flyingstuff.network.PlayerAnimationMessage;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Client implementation kept outside shared tick handlers and packet classes. */
public final class SkyPlayerAnimations {
    public static void play(Player player, Identifier id, boolean override) {
        var layer = PlayerAnimationAccess.getPlayerAnimationLayer(player,
                Identifier.fromNamespaceAndPath("flying_stuff", "player_animation"));
        if (layer instanceof PlayerAnimationController controller && (override || !controller.isActive())) {
            controller.triggerAnimation(id);
        }
    }

    public static void handle(PlayerAnimationMessage message, IPayloadContext context) {
        var entity = context.player().level().getEntity(message.target());
        if (entity instanceof Player player) {
            play(player, Identifier.fromNamespaceAndPath("flying_stuff", message.animation().getString()), message.override());
        }
    }
}
