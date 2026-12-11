package net.mcreator.flyingstuff.client.renderer.geo;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

public class SkyGeoModel<T extends GeoAnimatable> extends GeoModel<T> {
    private final Identifier model;
    private final Identifier animation;

    public SkyGeoModel(String model, String animation) {
        this.model = Identifier.fromNamespaceAndPath("flying_stuff", model);
        this.animation = Identifier.fromNamespaceAndPath("flying_stuff", animation);
    }

    @Override
    public Identifier getModelResource(GeoRenderState state) { return model; }

    @Override
    public Identifier getAnimationResource(T entity) { return animation; }

    @Override
    public Identifier getTextureResource(GeoRenderState state) {
        return Identifier.fromNamespaceAndPath("flying_stuff", "textures/entities/" + ((SkyGeoRenderState) state).texture + ".png");
    }
}
