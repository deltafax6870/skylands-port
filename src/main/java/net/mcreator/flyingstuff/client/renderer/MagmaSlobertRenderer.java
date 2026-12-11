package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.MagmaSlobertEntity;
import net.mcreator.flyingstuff.entity.model.MagmaSlobertModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class MagmaSlobertRenderer extends SkyGeoEntityRenderer<MagmaSlobertEntity> {
    public MagmaSlobertRenderer(Context context) {
        super(context, new MagmaSlobertModel(), MagmaSlobertEntity::getTexture, 1.0F, false);

    }
}
