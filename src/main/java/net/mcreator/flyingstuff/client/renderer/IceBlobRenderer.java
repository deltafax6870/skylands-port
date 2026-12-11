package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.IceBlobEntity;
import net.mcreator.flyingstuff.entity.model.IceBlobModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class IceBlobRenderer extends SkyGeoEntityRenderer<IceBlobEntity> {
    public IceBlobRenderer(Context context) {
        super(context, new IceBlobModel(), IceBlobEntity::getTexture, 1.0F, false);

    }
}
