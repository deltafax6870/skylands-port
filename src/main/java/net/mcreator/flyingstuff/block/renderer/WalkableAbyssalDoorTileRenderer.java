package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.entity.WalkableAbyssalDoorTileEntity;
import net.mcreator.flyingstuff.block.model.WalkableAbyssalDoorBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.mcreator.flyingstuff.client.renderer.geo.SkyGeoBlockRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoBlockRenderer;

public class WalkableAbyssalDoorTileRenderer extends GeoBlockRenderer<WalkableAbyssalDoorTileEntity, SkyGeoBlockRenderState> {
   public WalkableAbyssalDoorTileRenderer(BlockEntityRendererProvider.Context context) {
      super(context, new WalkableAbyssalDoorBlockModel());
   }

   public RenderType getRenderType(SkyGeoBlockRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
   @Override
   public SkyGeoBlockRenderState createRenderState() { return new SkyGeoBlockRenderState(); }
}
