package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.SkyBirdEntity;
import net.mcreator.flyingstuff.entity.model.SkyBirdModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class SkyBirdRenderer extends SkyGeoEntityRenderer<SkyBirdEntity> {
    public SkyBirdRenderer(Context context) {
        super(context, new SkyBirdModel(), SkyBirdEntity::getTexture, 0.5F, true);

    }
}
