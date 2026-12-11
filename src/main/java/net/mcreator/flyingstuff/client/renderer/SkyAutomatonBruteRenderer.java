package net.mcreator.flyingstuff.client.renderer;

import net.mcreator.flyingstuff.entity.SkyAutomatonBruteEntity;
import net.mcreator.flyingstuff.entity.model.SkyAutomatonBruteModel;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoEntityRenderer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import com.geckolib.renderer.base.GeoRenderState;


public class SkyAutomatonBruteRenderer extends SkyGeoEntityRenderer<SkyAutomatonBruteEntity> {
    public SkyAutomatonBruteRenderer(Context context) {
        super(context, new SkyAutomatonBruteModel(), SkyAutomatonBruteEntity::getTexture, 0.5F, true);

    }
}
