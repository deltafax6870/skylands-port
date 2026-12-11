package net.mcreator.flyingstuff.client.renderer;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;

/** Retain the canvas component and thresholds used by existing gliders. */
@EventBusSubscriber(modid = "flying_stuff", value = Dist.CLIENT)
public final class GliderCanvasProperty implements RangeSelectItemModelProperty {
    public static final MapCodec<GliderCanvasProperty> CODEC = MapCodec.unit(GliderCanvasProperty::new);

    @Override
    public float get(ItemStack stack, ClientLevel level, ItemOwner owner, int seed) {
        return (float) stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("canvas", 0.0);
    }

    @Override
    public MapCodec<GliderCanvasProperty> type() { return CODEC; }

    @SubscribeEvent
    public static void register(RegisterRangeSelectItemModelPropertyEvent event) {
        event.register(Identifier.fromNamespaceAndPath("flying_stuff", "glider_canvas"), CODEC);
    }
}
