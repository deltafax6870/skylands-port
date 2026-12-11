package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.HappySlobertEntity;
import net.mcreator.flyingstuff.entity.model.HappySlobertModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class HappySlobertRenderer extends SkyGeoEntityRenderer<HappySlobertEntity> {
    public HappySlobertRenderer(Context context) {
        super(context, new HappySlobertModel(), HappySlobertEntity::getTexture, 1.0F, false);

    }
}
