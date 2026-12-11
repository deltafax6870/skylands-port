package net.custom.flyingstuff.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.Map;
import net.custom.flyingstuff.entity.ModBoatEntity;
import net.custom.flyingstuff.entity.ModChestBoatEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

/** Capture variant selection with the render state; never mutate a shared renderer texture. */
public class ModBoatRenderer extends EntityRenderer<AbstractBoat, ModBoatRenderer.VariantState> {
    private final Map<ModBoatEntity.Type, BoatRenderer> variants = new EnumMap<>(ModBoatEntity.Type.class);

    public ModBoatRenderer(Context context, boolean chestBoat) {
        super(context);
        this.shadowRadius = 0.8F;
        for (ModBoatEntity.Type type : ModBoatEntity.Type.values()) {
            variants.put(type, new BoatRenderer(context, chestBoat ? createChestBoatModelName(type) : createBoatModelName(type)));
        }
    }

    @Override
    public VariantState createRenderState() { return new VariantState(); }

    @Override
    public void extractRenderState(AbstractBoat entity, VariantState state, float partialTick) {
        ModBoatEntity.Type type = entity instanceof ModBoatEntity boat ? boat.getModVariant()
                : entity instanceof ModChestBoatEntity boat ? boat.getModVariant() : ModBoatEntity.Type.GOLDEN_LEAVES;
        state.renderer = variants.get(type);
        state.renderer.extractRenderState(entity, state, partialTick);
    }

    @Override
    public void submit(VariantState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        state.renderer.submit(state, poseStack, collector, camera);
    }

    public static ModelLayerLocation createBoatModelName(ModBoatEntity.Type type) {
        return createLocation("boat/" + type.getName(), "main");
    }

    public static ModelLayerLocation createChestBoatModelName(ModBoatEntity.Type type) {
        return createLocation("chest_boat/" + type.getName(), "main");
    }

    private static ModelLayerLocation createLocation(String path, String model) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath("flying_stuff", path), model);
    }

    public static final class VariantState extends BoatRenderState {
        private BoatRenderer renderer;
    }
}
