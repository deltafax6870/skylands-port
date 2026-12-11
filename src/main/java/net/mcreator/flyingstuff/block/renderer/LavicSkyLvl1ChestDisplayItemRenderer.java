package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.LavicSkyLvl1ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.LavicSkyLvl1ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class LavicSkyLvl1ChestDisplayItemRenderer extends GeoItemRenderer<LavicSkyLvl1ChestDisplayItem> {
   public LavicSkyLvl1ChestDisplayItemRenderer() {
      super(new LavicSkyLvl1ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
