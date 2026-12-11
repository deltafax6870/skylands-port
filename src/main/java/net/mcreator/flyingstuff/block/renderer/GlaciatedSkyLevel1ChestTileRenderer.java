package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.entity.GlaciatedSkyLevel1ChestTileEntity;
import net.mcreator.flyingstuff.block.model.GlaciatedSkyLevel1ChestBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoBlockRenderer;

public class GlaciatedSkyLevel1ChestTileRenderer extends GeoBlockRenderer<GlaciatedSkyLevel1ChestTileEntity, SkyGeoBlockRenderState> {
   public GlaciatedSkyLevel1ChestTileRenderer(BlockEntityRendererProvider.Context context) {
      super(context, new GlaciatedSkyLevel1ChestBlockModel());
   }

   public RenderType getRenderType(SkyGeoBlockRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
   @Override
   public SkyGeoBlockRenderState createRenderState() { return new SkyGeoBlockRenderState(); }
}
