package net.mcreator.flyingstuff.procedures;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

/** Preserve the underground distance fog using the mutable 26.1.2 fog data. */
@EventBusSubscriber(modid = "flying_stuff", value = Dist.CLIENT)
public final class UnderGroundFogProcedure {
    @SubscribeEvent
    public static void renderFog(ViewportEvent.RenderFog event) {
        var level = Minecraft.getInstance().level;
        if (level != null && event.getType() == FogType.NONE
                && level.dimension().identifier().equals(Identifier.fromNamespaceAndPath("flying_stuff", "under_ground"))) {
            event.setNearPlaneDistance(-10.0F);
            event.setFarPlaneDistance(Minecraft.getInstance().options.getEffectiveRenderDistance() * 16.0F);
        }
    }
}
