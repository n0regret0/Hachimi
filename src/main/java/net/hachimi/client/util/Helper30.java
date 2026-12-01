package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class Helper30 extends ButtonWidget {
   private final Identifier identifier;
   private final Identifier identifier1;
   private final int intVal;

   public Helper30(int var1, int var2, int var3, int var4, Identifier var5, Identifier var6, Text var7, PressAction var8) {
      super(var1, var2, var3, var4, var7, var8, DEFAULT_NARRATION_SUPPLIER);
      this.identifier = var5;
      this.identifier1 = var6;
      this.intVal = var1;
      int var26 = -var3 - 50;
      this.setX(var26);
   }

   public void setValue489(float var1) {
      float var10 = -this.getWidth() - 50;
      int var14 = this.intVal;
      int var20 = -this.getWidth() - 50;
      float var17 = (var14 - var20) * var1;
      int var12 = (int)(var10 + var17);
      this.setX(var12);
   }

   @Override
   protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      Identifier var15;
      if (this.isHovered()) {
         var15 = this.identifier1;
      } else {
         var15 = this.identifier;
      }

      int var19 = this.getX();
      int var22 = this.getY();
      int var26 = this.getWidth();
      int var33 = this.getHeight();
      Helper119.method2026(var1, var15, var19, var22, var26, var33);
      DrawContext var12 = var1;
      TextRenderer var17 = MinecraftClient.getInstance().textRenderer;
      Text var21 = this.getMessage();
      int var24 = this.getX();
      int var29 = this.getWidth() / 2;
      int var25 = var24 + var29;
      int var31 = this.getY();
      int var38 = (this.getHeight() - 8) / 2;
      int var32 = var31 + var38;
      byte var41;
      if (this.isHovered()) {
         var41 = -96;
      } else {
         var41 = -1;
      }

      var12.drawCenteredTextWithShadow(var17, var21, var25, var32, var41);
   }
}
