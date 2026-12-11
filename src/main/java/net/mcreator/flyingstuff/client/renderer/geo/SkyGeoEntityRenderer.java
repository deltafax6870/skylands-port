package net.mcreator.flyingstuff.client.renderer.geo;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.RenderPassInfo;
import java.util.function.Function;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;

public class SkyGeoEntityRenderer<T extends LivingEntity & GeoAnimatable> extends GeoEntityRenderer<T, SkyGeoRenderState> {
    private final Function<T, String> texture;
    private final boolean trackHead;

    public SkyGeoEntityRenderer(EntityRendererProvider.Context context, GeoModel<T> model,
            Function<T, String> texture, float shadowRadius, boolean trackHead) {
        super(context, model);
        this.texture = texture;
        this.shadowRadius = shadowRadius;
        this.trackHead = trackHead;
    }

    @Override
    public SkyGeoRenderState createRenderState(T entity, Void relatedObject) { return new SkyGeoRenderState(); }

    @Override
    public void addRenderData(T entity, Void relatedObject, SkyGeoRenderState state, float partialTick) {
        state.texture = texture.apply(entity);
    }

    @Override
    public RenderType getRenderType(SkyGeoRenderState state, Identifier texture) {
        return RenderTypes.entityTranslucent(texture);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo<SkyGeoRenderState> info, BoneSnapshots snapshots) {
        super.adjustModelBonesForRender(info, snapshots);
        if (trackHead) {
            SkyGeoRenderState state = info.renderState();
            snapshots.ifPresent("head", head -> {
                head.setRotX(state.xRot * ((float) Math.PI / 180));
                head.setRotY(state.yRot * ((float) Math.PI / 180));
            });
        }
    }
}
