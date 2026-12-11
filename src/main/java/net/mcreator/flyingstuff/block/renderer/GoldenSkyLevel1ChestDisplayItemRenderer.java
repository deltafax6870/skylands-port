package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.GoldenSkyLevel1ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.GoldenSkyLevel1ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class GoldenSkyLevel1ChestDisplayItemRenderer extends GeoItemRenderer<GoldenSkyLevel1ChestDisplayItem> {
   public GoldenSkyLevel1ChestDisplayItemRenderer() {
      super(new GoldenSkyLevel1ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
