package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.GoldenSkyLevel2ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.GoldenSkyLevel2ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class GoldenSkyLevel2ChestDisplayItemRenderer extends GeoItemRenderer<GoldenSkyLevel2ChestDisplayItem> {
   public GoldenSkyLevel2ChestDisplayItemRenderer() {
      super(new GoldenSkyLevel2ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
