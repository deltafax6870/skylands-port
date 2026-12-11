package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.SkyPharaohEntity;
import net.mcreator.flyingstuff.entity.model.SkyPharaohModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class SkyPharaohRenderer extends SkyGeoEntityRenderer<SkyPharaohEntity> {
    public SkyPharaohRenderer(Context context) {
        super(context, new SkyPharaohModel(), SkyPharaohEntity::getTexture, 0.5F, true);

    }
}
