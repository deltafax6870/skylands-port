package net.mcreator.flyingstuff.client.gui;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import java.util.HashMap;
import net.mcreator.flyingstuff.world.inventory.ProtoChestGuiMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ProtoChestGuiScreen extends AbstractContainerScreen<ProtoChestGuiMenu> {
   private static final HashMap<String, Object> guistate = ProtoChestGuiMenu.guistate;
   private final Level world;
   private final int x;
   private final int y;
   private final int z;
   private final Player entity;
   private static final Identifier texture = Identifier.parse("flying_stuff:textures/screens/proto_chest_gui.png");

   public ProtoChestGuiScreen(ProtoChestGuiMenu container, Inventory inventory, Component text) {
      super(container, inventory, text, 220, 192);
      this.world = container.world;
      this.x = container.x;
      this.y = container.y;
      this.z = container.z;
      this.entity = container.entity;
   }



   public void extractBackground(GuiGraphicsExtractor guiGraphics, int gx, int gy, float partialTicks) {
      super.extractBackground(guiGraphics, gx, gy, partialTicks);



      guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

   }

   public boolean keyPressed(KeyEvent event) {
      if (event.key() == 256) {
         this.minecraft.player.closeContainer();
         return true;
      } else {
         return super.keyPressed(event);
      }
   }

   public void containerTick() {
      super.containerTick();
   }

   protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
      guiGraphics.text(this.font, Component.translatable("gui.flying_stuff.proto_chest_gui.label_protochest"), 83, 2, -12829636, false);
   }

   public void init() {
      super.init();
   }
}
