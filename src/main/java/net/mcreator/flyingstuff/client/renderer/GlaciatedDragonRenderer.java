package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.GlaciatedDragonEntity;
import net.mcreator.flyingstuff.entity.model.GlaciatedDragonModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class GlaciatedDragonRenderer extends SkyGeoEntityRenderer<GlaciatedDragonEntity> {
    public GlaciatedDragonRenderer(Context context) {
        super(context, new GlaciatedDragonModel(), GlaciatedDragonEntity::getTexture, 2.0F, true);

    }

    @Override
    protected float getDeathMaxRotation(GeoRenderState state) { return 0.0F; }
}
