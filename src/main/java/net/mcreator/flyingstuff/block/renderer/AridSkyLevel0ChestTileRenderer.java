package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.entity.AridSkyLevel0ChestTileEntity;
import net.mcreator.flyingstuff.block.model.AridSkyLevel0ChestBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoBlockRenderer;

public class AridSkyLevel0ChestTileRenderer extends GeoBlockRenderer<AridSkyLevel0ChestTileEntity, SkyGeoBlockRenderState> {
   public AridSkyLevel0ChestTileRenderer(BlockEntityRendererProvider.Context context) {
      super(context, new AridSkyLevel0ChestBlockModel());
   }

   public RenderType getRenderType(SkyGeoBlockRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
   @Override
   public SkyGeoBlockRenderState createRenderState() { return new SkyGeoBlockRenderState(); }
}
