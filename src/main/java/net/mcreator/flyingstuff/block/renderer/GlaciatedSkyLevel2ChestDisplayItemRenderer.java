package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.GlaciatedSkyLevel2ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.GlaciatedSkyLevel2ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class GlaciatedSkyLevel2ChestDisplayItemRenderer extends GeoItemRenderer<GlaciatedSkyLevel2ChestDisplayItem> {
   public GlaciatedSkyLevel2ChestDisplayItemRenderer() {
      super(new GlaciatedSkyLevel2ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
