package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.IgneoRoboFelineEntity;
import net.mcreator.flyingstuff.entity.model.IgneoRoboFelineModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class IgneoRoboFelineRenderer extends SkyGeoEntityRenderer<IgneoRoboFelineEntity> {
    public IgneoRoboFelineRenderer(Context context) {
        super(context, new IgneoRoboFelineModel(), IgneoRoboFelineEntity::getTexture, 1.5F, true);

    }

    @Override
    protected float getDeathMaxRotation(GeoRenderState state) { return 0.0F; }
}
