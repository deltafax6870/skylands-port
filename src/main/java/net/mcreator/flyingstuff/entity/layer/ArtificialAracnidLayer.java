package net.mcreator.flyingstuff.entity.layer;

import com.geckolib.renderer.base.GeoRenderer;
import com.geckolib.renderer.layer.builtin.TextureLayerGeoLayer;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoRenderState;
import net.mcreator.flyingstuff.entity.ArtificialAracnidEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class ArtificialAracnidLayer extends TextureLayerGeoLayer<ArtificialAracnidEntity, Void, SkyGeoRenderState> {
    public ArtificialAracnidLayer(GeoRenderer<ArtificialAracnidEntity, Void, SkyGeoRenderState> renderer) {
        super(renderer, Identifier.fromNamespaceAndPath("flying_stuff", "textures/entities/artificial_aracnid_glow.png"), RenderTypes::eyes);
    }
}
