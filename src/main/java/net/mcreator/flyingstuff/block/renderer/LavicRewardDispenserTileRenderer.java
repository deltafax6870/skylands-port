package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.entity.LavicRewardDispenserTileEntity;
import net.mcreator.flyingstuff.block.model.LavicRewardDispenserBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoBlockRenderer;

public class LavicRewardDispenserTileRenderer extends GeoBlockRenderer<LavicRewardDispenserTileEntity, SkyGeoBlockRenderState> {
   public LavicRewardDispenserTileRenderer(BlockEntityRendererProvider.Context context) {
      super(context, new LavicRewardDispenserBlockModel());
   }

   public RenderType getRenderType(SkyGeoBlockRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
   @Override
   public SkyGeoBlockRenderState createRenderState() { return new SkyGeoBlockRenderState(); }
}
