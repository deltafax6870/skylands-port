package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.entity.GoldenSkyLevel1ChestTileEntity;
import net.mcreator.flyingstuff.block.model.GoldenSkyLevel1ChestBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoBlockRenderer;

public class GoldenSkyLevel1ChestTileRenderer extends GeoBlockRenderer<GoldenSkyLevel1ChestTileEntity, SkyGeoBlockRenderState> {
   public GoldenSkyLevel1ChestTileRenderer(BlockEntityRendererProvider.Context context) {
      super(context, new GoldenSkyLevel1ChestBlockModel());
   }

   public RenderType getRenderType(SkyGeoBlockRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
   @Override
   public SkyGeoBlockRenderState createRenderState() { return new SkyGeoBlockRenderState(); }
}
