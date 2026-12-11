package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.OpenGlaciatedSkyLevel1ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.OpenGlaciatedSkyLevel1ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class OpenGlaciatedSkyLevel1ChestDisplayItemRenderer extends GeoItemRenderer<OpenGlaciatedSkyLevel1ChestDisplayItem> {
   public OpenGlaciatedSkyLevel1ChestDisplayItemRenderer() {
      super(new OpenGlaciatedSkyLevel1ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
