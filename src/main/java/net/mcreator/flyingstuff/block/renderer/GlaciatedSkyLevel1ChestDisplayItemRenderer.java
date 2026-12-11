package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.GlaciatedSkyLevel1ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.GlaciatedSkyLevel1ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class GlaciatedSkyLevel1ChestDisplayItemRenderer extends GeoItemRenderer<GlaciatedSkyLevel1ChestDisplayItem> {
   public GlaciatedSkyLevel1ChestDisplayItemRenderer() {
      super(new GlaciatedSkyLevel1ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
