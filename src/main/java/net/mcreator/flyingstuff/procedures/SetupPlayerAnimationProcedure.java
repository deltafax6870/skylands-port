package net.mcreator.flyingstuff.procedures;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.enums.PlayState;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = "flying_stuff", value = Dist.CLIENT)
public final class SetupPlayerAnimationProcedure {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(
                Identifier.fromNamespaceAndPath("flying_stuff", "player_animation"), 1000,
                player -> new PlayerAnimationController(player, (controller, data, setter) -> PlayState.STOP));
    }
}
