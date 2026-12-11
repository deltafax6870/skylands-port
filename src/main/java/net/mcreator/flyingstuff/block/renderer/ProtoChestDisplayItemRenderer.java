package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.ProtoChestDisplayItem;
import net.mcreator.flyingstuff.block.model.ProtoChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class ProtoChestDisplayItemRenderer extends GeoItemRenderer<ProtoChestDisplayItem> {
   public ProtoChestDisplayItemRenderer() {
      super(new ProtoChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
