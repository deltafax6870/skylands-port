package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.OpenLavicSkyLvl1ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.OpenLavicSkyLvl1ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class OpenLavicSkyLvl1ChestDisplayItemRenderer extends GeoItemRenderer<OpenLavicSkyLvl1ChestDisplayItem> {
   public OpenLavicSkyLvl1ChestDisplayItemRenderer() {
      super(new OpenLavicSkyLvl1ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
