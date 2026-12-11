package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.OpenGlaciatedSkyLevel2ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.OpenGlaciatedSkyLevel2ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class OpenGlaciatedSkyLevel2ChestDisplayItemRenderer extends GeoItemRenderer<OpenGlaciatedSkyLevel2ChestDisplayItem> {
   public OpenGlaciatedSkyLevel2ChestDisplayItemRenderer() {
      super(new OpenGlaciatedSkyLevel2ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
