package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.entity.LavicSkyLvl2ChestTileEntity;
import net.mcreator.flyingstuff.block.model.LavicSkyLvl2ChestBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoBlockRenderer;

public class LavicSkyLvl2ChestTileRenderer extends GeoBlockRenderer<LavicSkyLvl2ChestTileEntity, SkyGeoBlockRenderState> {
   public LavicSkyLvl2ChestTileRenderer(BlockEntityRendererProvider.Context context) {
      super(context, new LavicSkyLvl2ChestBlockModel());
   }

   public RenderType getRenderType(SkyGeoBlockRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
   @Override
   public SkyGeoBlockRenderState createRenderState() { return new SkyGeoBlockRenderState(); }
}
