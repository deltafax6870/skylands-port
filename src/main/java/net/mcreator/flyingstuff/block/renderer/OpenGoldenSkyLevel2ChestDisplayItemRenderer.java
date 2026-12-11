package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.OpenGoldenSkyLevel2ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.OpenGoldenSkyLevel2ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class OpenGoldenSkyLevel2ChestDisplayItemRenderer extends GeoItemRenderer<OpenGoldenSkyLevel2ChestDisplayItem> {
   public OpenGoldenSkyLevel2ChestDisplayItemRenderer() {
      super(new OpenGoldenSkyLevel2ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
