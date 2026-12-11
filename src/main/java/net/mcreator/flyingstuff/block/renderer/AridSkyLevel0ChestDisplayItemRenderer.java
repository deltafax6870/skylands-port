package net.mcreator.flyingstuff.block.renderer;

import net.mcreator.flyingstuff.block.display.AridSkyLevel0ChestDisplayItem;
import net.mcreator.flyingstuff.block.model.AridSkyLevel0ChestDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.geckolib.renderer.GeoItemRenderer;

public class AridSkyLevel0ChestDisplayItemRenderer extends GeoItemRenderer<AridSkyLevel0ChestDisplayItem> {
   public AridSkyLevel0ChestDisplayItemRenderer() {
      super(new AridSkyLevel0ChestDisplayModel());
   }

   public RenderType getRenderType(GeoRenderState state, Identifier texture) {
      return RenderTypes.entityTranslucent(texture);
   }
}
