package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class Helper31 extends ButtonWidget {
   private final Identifier identifier;
   private final Identifier identifier1;

   public Helper31(int var1, int var2, int var3, int var4, Identifier var5, Identifier var6, Text var7, PressAction var8) {
      super(var1, var2, var3, var4, var7, var8, DEFAULT_NARRATION_SUPPLIER);
      this.identifier = var5;
      this.identifier1 = var6;
   }

   @Override
   protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      Identifier var17;
      if (this.isHovered()) {
         var17 = this.identifier1;
      } else {
         var17 = this.identifier;
      }

      Identifier var6 = var17;
      int var45 = this.getX();
      int var49 = this.getY();
      int var51 = this.getWidth();
      int var53 = this.getHeight();
      Helper119.method2026(var1, var6, var45, var49, var51, var53);
      if (this.isHovered()) {
         int var22 = this.getX();
         int var36 = this.getWidth() / 2;
         int var12 = var22 + var36;
         int var25 = this.getY();
         int var39 = this.getHeight() / 2;
         int var13 = var25 + var39;
         int var28 = this.getWidth();
         int var41 = this.getHeight();
         int var14 = Math.min(var28, var41) / 2 + 2;
         int var48 = var12;
         int var50 = var13;
         int var52 = var14;
         this.method490(var1, var48, var50, var52, 822083583);
      }
   }

   private void method490(DrawContext var1, int var2, int var3, int var4, int var5) {
      for (int var12 = -var4; var12 <= var4; var12++) {
         for (int var13 = -var4; var13 <= var4; var13++) {
            int var23 = var12;
            int var45 = var12;
            int var24 = var23 * var45;
            int var46 = var13;
            int var8 = var13;
            int var47 = var46 * var8;
            float var14 = (float)Math.sqrt(var24 + var47);
            float var31 = var14;
            float var49 = var4;
            if (var31 <= var49) {
               float var50 = var14;
               float var64 = var4;
               float var52 = var50 / var64 * 0.7F;
               float var15 = 1.0F - var52;
               if (var15 > 0.1F) {
                  float var37 = var15;
                  float var57 = var5 >>> 24 & 0xFF;
                  int var41 = (int)(var37 * var57) << 24;
                  int var60 = var5 & 16777215;
                  int var17 = var41 | var60;
                  int var69 = var12;
                  int var62 = var2 + var69;
                  int var9 = var13;
                  int var71 = var3 + var9;
                  int var10 = var12;
                  int var74 = var2 + var10 + 1;
                  int var11 = var13;
                  int var78 = var3 + var11 + 1;
                  int var80 = var17;
                  var1.fill(var62, var71, var74, var78, var80);
               }
            }
         }
      }
   }
}
