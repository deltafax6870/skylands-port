package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.LavicSkyLvl2ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.LavicSkyLvl2ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class LavicSkyLvl2ChestDisplayItemRenderer extends GeoItemRenderer<LavicSkyLvl2ChestDisplayItem> {
   public LavicSkyLvl2ChestDisplayItemRenderer() {
      super(new LavicSkyLvl2ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
