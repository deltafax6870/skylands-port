package net.mcreator.flyingstuff.client.gui;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import java.util.HashMap;
import net.mcreator.flyingstuff.network.St0ButtonMessage;
import net.mcreator.flyingstuff.world.inventory.St0Menu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class St0Screen extends AbstractContainerScreen<St0Menu> {
   private static final HashMap<String, Object> guistate = St0Menu.guistate;
   private final Level world;
   private final int x;
   private final int y;
   private final int z;
   private final Player entity;
   ImageButton imagebutton_arrowr;

   public St0Screen(St0Menu container, Inventory inventory, Component text) {
      super(container, inventory, text, 128, 196);
      this.world = container.world;
      this.x = container.x;
      this.y = container.y;
      this.z = container.z;
      this.entity = container.entity;
   }



   public void extractBackground(GuiGraphicsExtractor guiGraphics, int gx, int gy, float partialTicks) {
      super.extractBackground(guiGraphics, gx, gy, partialTicks);



      guiGraphics.blit(RenderPipelines.GUI_TEXTURED,
         Identifier.parse("flying_stuff:textures/screens/book_page0.png"), this.leftPos + 0, this.topPos + 0, 0.0F, 0.0F, 128, 196, 128, 196
      );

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
   }

   public void init() {
      super.init();
      this.imagebutton_arrowr = new ImageButton(
         this.leftPos + 120,
         this.topPos + 178,
         22,
         18,
         new WidgetSprites(
            Identifier.parse("flying_stuff:textures/screens/atlas/imagebutton_arrowr.png"),
            Identifier.parse("flying_stuff:textures/screens/atlas/imagebutton_arrowr.png")
         ),
         e -> {
            net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(new St0ButtonMessage(0, this.x, this.y, this.z), new CustomPacketPayload[0]);
            St0ButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z);
         }
      );
      guistate.put("button:imagebutton_arrowr", this.imagebutton_arrowr);
      this.addRenderableWidget(this.imagebutton_arrowr);
   }
}
