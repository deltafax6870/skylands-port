package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.ArtificialAracnidEntity;
import net.mcreator.flyingstuff.entity.model.ArtificialAracnidModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;
import net.mcreator.flyingstuff.entity.layer.ArtificialAracnidLayer;

public class ArtificialAracnidRenderer extends SkyGeoEntityRenderer<ArtificialAracnidEntity> {
    public ArtificialAracnidRenderer(Context context) {
        super(context, new ArtificialAracnidModel(), ArtificialAracnidEntity::getTexture, 0.5F, true);
        withRenderLayer(new ArtificialAracnidLayer(this));
    }
}
