package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.OpenGlaciatedSkyLvl2ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.OpenGlaciatedSkyLvl2ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class OpenGlaciatedSkyLvl2ChestDisplayItemRenderer extends GeoItemRenderer<OpenGlaciatedSkyLvl2ChestDisplayItem> {
   public OpenGlaciatedSkyLvl2ChestDisplayItemRenderer() {
      super(new OpenGlaciatedSkyLvl2ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
