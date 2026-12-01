package net.hachimi.client.util;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.function.BiConsumer;
import net.hachimi.client.api.Interface21;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.NormalHorizontalEnum;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.module.UI;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ColorHelper.Argb;
import org.joml.Matrix4f;

public abstract class StringScaledHelper implements Interface21, Interface30 {
   protected float x;
   protected float y;
   protected float width;
   protected float height;

   @Override
   public abstract void render(DrawContext var1, float var2, float var3, float var4);

   protected void drawStringScaled(DrawContext var1, String var2, float var3, float var4, int var5) {
      int var32 = UI.getUIModule845().method851(var5);
      MatrixStack var14 = var1.getMatrices();
      float var20 = UI.floatVal1;
      float var8 = UI.floatVal1;
      var14.scale(var20, var8, 0.0F);
      float var21 = UI.floatVal1;
      float var11 = 1.0F / var21;
      float var27 = var11;
      float var25 = var3 * var27;
      float var10 = var11;
      float var29 = var4 * var10;
      int var31 = var32;
      Helper12.method195(var1, var2, var25, var29, var31);
      MatrixStack var19 = var1.getMatrices();
      float var23 = var11;
      float var26 = var11;
      var19.scale(var23, var26, 0.0F);
   }

   protected void drawIconScaled(DrawContext var1, String var2, float var3, float var4, int var5) {
      int var48 = UI.getUIModule845().method851(var5);
      MatrixStack var17 = var1.getMatrices();
      float var25 = UI.floatVal1;
      float var8 = UI.floatVal1;
      var17.scale(var25, var8, 0.0F);
      float var26 = UI.floatVal1;
      float var14 = 1.0F / var26;
      if (HachimiclientHelper2.closeHelper2 != null) {
         CloseHelper var24 = HachimiclientHelper2.closeHelper2;
         MatrixStack var30 = var1.getMatrices();
         float var44 = var14;
         double var41 = var3 * var44;
         float var12 = var14;
         double var46 = var4 * var12;
         int var13 = var48;
         var24.method440(var30, var2, var41, var46, var13);
      } else {
         float var35 = var14;
         float var32 = var3 * var35;
         float var10 = var14;
         float var37 = var4 * var10;
         int var43 = var48;
         Helper12.method195(var1, var2, var32, var37, var43);
      }

      MatrixStack var23 = var1.getMatrices();
      float var28 = var14;
      float var33 = var14;
      var23.scale(var28, var33, 0.0F);
   }

   protected void rect(DrawContext var1, int var2) {
      float var14 = this.width;
      float var4 = UI.floatVal1;
      float var12 = var14 * var4;
      float var17 = this.height;
      float var23 = UI.floatVal1;
      float var13 = var17 * var23;
      if (UI.getUIModule845().isFlag770()) {
         float var26 = this.x;
         float var31 = this.y;
         float var6 = var12;
         float var35 = var13;
         UShaderTimeHelper.method2003(var1, var26, var31, var6, var35, var2);
      } else {
         double var28 = this.x;
         double var33 = this.y;
         double var36 = var12;
         double var38 = var13;
         this.fillStyledButton(var1, var28, var33, var36, var38, var2);
      }
   }

   public void fillStyledButton(DrawContext var1, double var2, double var4, double var6, double var8, int var10) {
      NormalHorizontalEnum var24 = UI.getAstolfoMioEnum848().getNormalHorizontalEnum864();
      int[] var31 = SwitchMapNetHachimiClientImplModuleCHelper.$SwitchMap$net$hachimi$client$impl$module$client$UiModule$FadeButtonMode;
      int var98 = var24.ordinal();
      switch (var31[var98]) {
         case 1:
            int var162 = UI.getUIModule845().method851(var10);
            this.fill(var1, var2, var4, var6, var8, var162);
            break;
         case 2:
            int var25 = var10 >> 24 & 0xFF;
            int var26 = (int)((var10 >> 16 & 0xFF) * 0.76);
            int var27 = (int)((var10 >> 8 & 0xFF) * 0.76);
            int var28 = (int)((var10 & 0xFF) * 0.76);
            int var60 = var25 << 24;
            int var108 = var26 << 16;
            int var61 = var60 | var108;
            int var110 = var27 << 8;
            int var62 = var61 | var110;
            int var111 = var28;
            int var29 = var62 | var111;
            int var160 = UI.getUIModule845().method851(var10);
            UI var165 = UI.getUIModule845();
            int var23 = var29;
            int var166 = var165.method851(var23);
            this.fillGradientHorizontal(var1, var2, var4, var6, var8, var160, var166);
            break;
         case 3:
            int var172 = var10 >> 24 & 0xFF;
            int var173 = (int)((var10 >> 16 & 0xFF) * 0.87);
            int var174 = (int)((var10 >> 8 & 0xFF) * 0.87);
            int var175 = (int)((var10 & 0xFF) * 0.87);
            int var93 = var172 << 24;
            int var123 = var173 << 16;
            int var94 = var93 | var123;
            int var125 = var174 << 8;
            int var95 = var94 | var125;
            int var126 = var175;
            int var176 = var95 | var126;
            int var164 = UI.getUIModule845().method851(var10);
            UI var169 = UI.getUIModule845();
            int var171 = var176;
            int var170 = var169.method851(var171);
            this.fillGradient(var1, var2, var4, var6, var8, var164, var170);
      }
   }

   protected void rectGradient(DrawContext var1, int var2, int var3) {
      double var15 = this.x;
      double var18 = this.y;
      float var20 = this.width;
      float var9 = UI.floatVal1;
      double var22 = var20 * var9;
      float var24 = this.height;
      float var11 = UI.floatVal1;
      double var26 = var24 * var11;
      this.fillGradient(var1, var15, var18, var22, var26, var2, var3);
   }

   protected void scale(DrawContext var1, float var2) {
   }

   protected void drawRoundedRect(DrawContext var1, double var2, double var4, double var6, double var8, int var10) {
      this.drawRoundedRect(var1, var2, var4, var6, var8, 0.0, var10);
   }

   protected void drawRoundedRect(DrawContext var1, double var2, double var4, double var6, double var8, double var10, int var12) {
      this.fill(var1, var2, var4, var6, var8, var10, var12);
   }

   protected void drawCircle(DrawContext var1, double var2, double var4, double var6, int var8) {
      this.drawCircle(var1, var2, var4, 0.0, var6, var8);
   }

   protected void drawCircle(DrawContext var1, double var2, double var4, double var6, double var8, int var10) {
   }

   protected void drawHorizontalLine(DrawContext var1, double var2, double var4, double var6, int var8) {
      double var9 = var4;
      double var12 = var2;
      if (var9 < var12) {
         double var22 = var2;
         var2 = var4;
         var4 = var22;
      }

      double var32 = var2;
      double var16 = var2;
      double var18 = var4;
      double var36 = var16 + var18 + 1.0;
      double var42 = var6 + 1.0;
      this.fill(var1, var32, var6, var36, var42, var8);
   }

   protected void drawVerticalLine(DrawContext var1, double var2, double var4, double var6, int var8) {
      double var9 = var6;
      double var12 = var4;
      if (var9 < var12) {
         double var22 = var4;
         var4 = var6;
         var6 = var22;
      }

      double var34 = var4 + 1.0;
      double var38 = var2 + 1.0;
      double var40 = var4;
      double var20 = var6;
      double var42 = var40 + var20;
      this.fill(var1, var2, var34, var38, var42, var8);
   }

   public void fill(DrawContext var1, double var2, double var4, double var6, double var8, int var10) {
      this.fill(var1, var2, var4, var6, var8, 0.0, var10);
   }

   public void fill(DrawContext var1, double var2, double var4, double var6, double var8, double var10, int var12) {
      int var166 = UI.getUIModule845().method851(var12);
      float var21 = Argb.getAlpha(var166) / 255.0F;
      if (!(var21 <= 0.01F)) {
         double var15 = var2;
         double var162 = var6 + var15;
         double var111 = var4;
         double var164 = var8 + var111;
         Matrix4f var22 = var1.getMatrices().peek().getPositionMatrix();
         double var48 = var2;
         double var113 = var162;
         if (var48 < var113) {
            double var23 = var2;
            var2 = var162;
            var162 = var23;
         }

         double var57 = var4;
         double var115 = var164;
         if (var57 < var115) {
            double var167 = var4;
            var4 = var164;
            var164 = var167;
         }

         float var25 = Argb.getRed(var166) / 255.0F;
         float var26 = Argb.getGreen(var166) / 255.0F;
         float var27 = Argb.getBlue(var166) / 255.0F;
         RenderSystem.enableBlend();
         ShaderProgram var78 = RenderSystem.getShader();
         ShaderProgram var101 = GameRenderer.getPositionColorProgram();
         if (var78 != var101) {
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         }

         Tessellator var80 = Tessellator.getInstance();
         DrawMode var102 = DrawMode.QUADS;
         VertexFormat var117 = VertexFormats.POSITION_COLOR;
         BufferBuilder var28 = var80.begin(var102, var117);
         BufferBuilder var82 = var28;
         Matrix4f var103 = var22;
         float var120 = (float)var2;
         float var134 = (float)var4;
         float var148 = (float)var10;
         VertexConsumer var83 = var82.vertex(var103, var120, var134, var148);
         float var104 = var25;
         float var121 = var26;
         float var135 = var27;
         float var149 = var21;
         VertexConsumer var84 = var83.color(var104, var121, var135, var149);
         BufferBuilder var85 = var28;
         Matrix4f var105 = var22;
         float var124 = (float)var2;
         float var138 = (float)var164;
         float var152 = (float)var10;
         VertexConsumer var86 = var85.vertex(var105, var124, var138, var152);
         float var106 = var25;
         float var125 = var26;
         float var139 = var27;
         float var153 = var21;
         VertexConsumer var87 = var86.color(var106, var125, var139, var153);
         BufferBuilder var88 = var28;
         Matrix4f var107 = var22;
         float var128 = (float)var162;
         float var142 = (float)var164;
         float var156 = (float)var10;
         VertexConsumer var89 = var88.vertex(var107, var128, var142, var156);
         float var108 = var25;
         float var129 = var26;
         float var143 = var27;
         float var157 = var21;
         VertexConsumer var90 = var89.color(var108, var129, var143, var157);
         BufferBuilder var91 = var28;
         Matrix4f var109 = var22;
         float var132 = (float)var162;
         float var146 = (float)var4;
         float var160 = (float)var10;
         VertexConsumer var92 = var91.vertex(var109, var132, var146, var160);
         float var110 = var25;
         float var133 = var26;
         float var147 = var27;
         float var161 = var21;
         VertexConsumer var93 = var92.color(var110, var133, var147, var161);
         BufferRenderer.drawWithGlobalProgram(var28.end());
         RenderSystem.disableBlend();
      }
   }

   protected void fillGradientHorizontal(DrawContext var1, double var2, double var4, double var6, double var8, int var10, int var11) {
      double var20 = var2;
      double var22 = var4;
      double var24 = var2 + var6;
      double var26 = var4 + var8;
      double var49 = var20;
      double var144 = var24;
      if (var49 < var144) {
         double var28 = var20;
         var20 = var24;
         var24 = var28;
      }

      double var58 = var22;
      double var146 = var26;
      if (var58 < var146) {
         double var188 = var22;
         var22 = var26;
         var26 = var188;
      }

      int var186 = UI.getUIModule845().method851(var10);
      int var187 = UI.getUIModule845().method851(var11);
      float var190 = Argb.getAlpha(var186) / 255.0F;
      float var30 = Argb.getRed(var186) / 255.0F;
      float var31 = Argb.getGreen(var186) / 255.0F;
      float var32 = Argb.getBlue(var186) / 255.0F;
      float var33 = Argb.getAlpha(var187) / 255.0F;
      float var34 = Argb.getRed(var187) / 255.0F;
      float var35 = Argb.getGreen(var187) / 255.0F;
      float var36 = Argb.getBlue(var187) / 255.0F;
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Matrix4f var37 = var1.getMatrices().peek().getPositionMatrix();
      Tessellator var108 = Tessellator.getInstance();
      DrawMode var133 = DrawMode.QUADS;
      VertexFormat var148 = VertexFormats.POSITION_COLOR;
      BufferBuilder var38 = var108.begin(var133, var148);
      BufferBuilder var110 = var38;
      Matrix4f var134 = var37;
      float var151 = (float)var20;
      float var165 = (float)var22;
      VertexConsumer var111 = var110.vertex(var134, var151, var165, 0.0F);
      float var135 = var34;
      float var152 = var35;
      float var166 = var36;
      float var179 = var33;
      VertexConsumer var112 = var111.color(var135, var152, var166, var179);
      BufferBuilder var113 = var38;
      Matrix4f var136 = var37;
      float var155 = (float)var20;
      float var169 = (float)var26;
      VertexConsumer var114 = var113.vertex(var136, var155, var169, 0.0F);
      float var137 = var34;
      float var156 = var35;
      float var170 = var36;
      float var181 = var33;
      VertexConsumer var115 = var114.color(var137, var156, var170, var181);
      BufferBuilder var116 = var38;
      Matrix4f var138 = var37;
      float var159 = (float)var24;
      float var173 = (float)var26;
      VertexConsumer var117 = var116.vertex(var138, var159, var173, 0.0F);
      float var139 = var30;
      float var160 = var31;
      float var174 = var32;
      float var183 = var190;
      VertexConsumer var118 = var117.color(var139, var160, var174, var183);
      BufferBuilder var119 = var38;
      Matrix4f var140 = var37;
      float var163 = (float)var24;
      float var177 = (float)var22;
      VertexConsumer var120 = var119.vertex(var140, var163, var177, 0.0F);
      float var141 = var30;
      float var164 = var31;
      float var178 = var32;
      float var185 = var190;
      VertexConsumer var121 = var120.color(var141, var164, var178, var185);
      BufferRenderer.drawWithGlobalProgram(var38.end());
      RenderSystem.disableBlend();
   }

   protected void fillGradient(DrawContext var1, double var2, double var4, double var6, double var8, int var10, int var11) {
      this.fillGradient(var1, var2, var4, var6, var8, var10, var11, 0);
   }

   protected void fillGradient(DrawContext var1, double var2, double var4, double var6, double var8, int var10, int var11, int var12) {
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var30 = Tessellator.getInstance();
      DrawMode var14 = DrawMode.QUADS;
      VertexFormat var15 = VertexFormats.POSITION_COLOR;
      BufferBuilder var28 = var30.begin(var14, var15);
      Matrix4f var38 = var1.getMatrices().peek().getPositionMatrix();
      BufferBuilder var39 = var28;
      double var40 = var12;
      this.fillGradient(var38, var39, var2, var4, var6, var8, var40, var10, var11);
      BufferRenderer.drawWithGlobalProgram(var28.end());
      RenderSystem.disableBlend();
   }

   protected void fillGradient(Matrix4f var1, BufferBuilder var2, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      double var18 = var3;
      double var173 = var7 + var18;
      double var123 = var5;
      double var175 = var9 + var123;
      double var40 = var3;
      double var125 = var173;
      if (var40 < var125) {
         double var24 = var3;
         var3 = var173;
         var173 = var24;
      }

      double var49 = var5;
      double var127 = var175;
      if (var49 < var127) {
         double var179 = var5;
         var5 = var175;
         var175 = var179;
      }

      int var177 = UI.getUIModule845().method851(var13);
      int var178 = UI.getUIModule845().method851(var14);
      float var26 = Argb.getAlpha(var177) / 255.0F;
      float var27 = Argb.getRed(var177) / 255.0F;
      float var28 = Argb.getGreen(var177) / 255.0F;
      float var29 = Argb.getBlue(var177) / 255.0F;
      float var30 = Argb.getAlpha(var178) / 255.0F;
      float var31 = Argb.getRed(var178) / 255.0F;
      float var32 = Argb.getGreen(var178) / 255.0F;
      float var33 = Argb.getBlue(var178) / 255.0F;
      float var131 = (float)var3;
      float var145 = (float)var5;
      float var159 = (float)var11;
      VertexConsumer var95 = var2.vertex(var1, var131, var145, var159);
      float var116 = var31;
      float var132 = var32;
      float var146 = var33;
      float var160 = var30;
      VertexConsumer var96 = var95.color(var116, var132, var146, var160);
      float var135 = (float)var3;
      float var149 = (float)var175;
      float var163 = (float)var11;
      VertexConsumer var98 = var2.vertex(var1, var135, var149, var163);
      float var118 = var26;
      float var136 = var27;
      float var150 = var28;
      float var164 = var29;
      VertexConsumer var99 = var98.color(var118, var136, var150, var164);
      float var139 = (float)var173;
      float var153 = (float)var175;
      float var167 = (float)var11;
      VertexConsumer var101 = var2.vertex(var1, var139, var153, var167);
      float var120 = var26;
      float var140 = var27;
      float var154 = var28;
      float var168 = var29;
      VertexConsumer var102 = var101.color(var120, var140, var154, var168);
      float var143 = (float)var173;
      float var157 = (float)var5;
      float var171 = (float)var11;
      VertexConsumer var104 = var2.vertex(var1, var143, var157, var171);
      float var122 = var31;
      float var144 = var32;
      float var158 = var33;
      float var172 = var30;
      VertexConsumer var105 = var104.color(var122, var144, var158, var172);
   }

   protected void fillGradientQuad(DrawContext var1, float var2, float var3, float var4, float var5, int var6, int var7, boolean var8) {
      int var185 = UI.getUIModule845().method851(var6);
      int var186 = UI.getUIModule845().method851(var7);
      float var14 = (var185 >> 24 & 0xFF) / 255.0F;
      float var15 = (var185 >> 16 & 0xFF) / 255.0F;
      float var16 = (var185 >> 8 & 0xFF) / 255.0F;
      float var17 = (var185 & 0xFF) / 255.0F;
      float var18 = (var186 >> 24 & 0xFF) / 255.0F;
      float var19 = (var186 >> 16 & 0xFF) / 255.0F;
      float var20 = (var186 >> 8 & 0xFF) / 255.0F;
      float var21 = (var186 & 0xFF) / 255.0F;
      Tessellator var65 = Tessellator.getInstance();
      DrawMode var122 = DrawMode.QUADS;
      VertexFormat var11 = VertexFormats.POSITION_COLOR;
      BufferBuilder var22 = var65.begin(var122, var11);
      Matrix4f var23 = var1.getMatrices().peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      if (var8) {
         BufferBuilder var73 = var22;
         Matrix4f var123 = var23;
         VertexConsumer var74 = var73.vertex(var123, var2, var3, 0.0F);
         float var124 = var15;
         float var140 = var16;
         float var155 = var17;
         float var170 = var14;
         VertexConsumer var75 = var74.color(var124, var140, var155, var170);
         BufferBuilder var76 = var22;
         Matrix4f var125 = var23;
         VertexConsumer var77 = var76.vertex(var125, var2, var5, 0.0F);
         float var126 = var15;
         float var142 = var16;
         float var157 = var17;
         float var172 = var14;
         VertexConsumer var78 = var77.color(var126, var142, var157, var172);
         BufferBuilder var79 = var22;
         Matrix4f var127 = var23;
         VertexConsumer var80 = var79.vertex(var127, var4, var5, 0.0F);
         float var128 = var19;
         float var144 = var20;
         float var159 = var21;
         float var174 = var18;
         VertexConsumer var81 = var80.color(var128, var144, var159, var174);
         BufferBuilder var82 = var22;
         Matrix4f var129 = var23;
         VertexConsumer var83 = var82.vertex(var129, var4, var3, 0.0F);
         float var130 = var19;
         float var146 = var20;
         float var161 = var21;
         float var176 = var18;
         VertexConsumer var84 = var83.color(var130, var146, var161, var176);
      } else {
         BufferBuilder var87 = var22;
         Matrix4f var131 = var23;
         VertexConsumer var88 = var87.vertex(var131, var4, var3, 0.0F);
         float var132 = var15;
         float var148 = var16;
         float var163 = var17;
         float var178 = var14;
         VertexConsumer var89 = var88.color(var132, var148, var163, var178);
         BufferBuilder var90 = var22;
         Matrix4f var133 = var23;
         VertexConsumer var91 = var90.vertex(var133, var2, var3, 0.0F);
         float var134 = var15;
         float var150 = var16;
         float var165 = var17;
         float var180 = var14;
         VertexConsumer var92 = var91.color(var134, var150, var165, var180);
         BufferBuilder var93 = var22;
         Matrix4f var135 = var23;
         VertexConsumer var94 = var93.vertex(var135, var2, var5, 0.0F);
         float var136 = var19;
         float var152 = var20;
         float var167 = var21;
         float var182 = var18;
         VertexConsumer var95 = var94.color(var136, var152, var167, var182);
         BufferBuilder var96 = var22;
         Matrix4f var137 = var23;
         VertexConsumer var97 = var96.vertex(var137, var4, var5, 0.0F);
         float var138 = var19;
         float var154 = var20;
         float var169 = var21;
         float var184 = var18;
         VertexConsumer var98 = var97.color(var138, var154, var169, var184);
      }

      BufferRenderer.drawWithGlobalProgram(var22.end());
      RenderSystem.disableBlend();
   }

   public void drawWithOutline(int var1, int var2, BiConsumer<Integer, Integer> var3) {
      SrcFactor var4 = SrcFactor.ZERO;
      DstFactor var5 = DstFactor.ONE_MINUS_SRC_ALPHA;
      SrcFactor var6 = SrcFactor.SRC_ALPHA;
      DstFactor var7 = DstFactor.ONE_MINUS_SRC_ALPHA;
      RenderSystem.blendFuncSeparate(var4, var5, var6, var7);
      Integer var15 = var1 + 1;
      Integer var27 = var2;
      var3.accept(var15, var27);
      Integer var18 = var1 - 1;
      Integer var30 = var2;
      var3.accept(var18, var30);
      Integer var20 = var1;
      Integer var33 = var2 + 1;
      var3.accept(var20, var33);
      Integer var22 = var1;
      Integer var36 = var2 - 1;
      var3.accept(var22, var36);
      RenderSystem.defaultBlendFunc();
      Integer var24 = var1;
      Integer var38 = var2;
      var3.accept(var24, var38);
   }

   public void drawSprite(DrawContext var1, int var2, int var3, int var4, int var5, int var6, Sprite var7) {
      Matrix4f var21 = var1.getMatrices().peek().getPositionMatrix();
      float var22 = var2;
      float var24 = var2 + var5;
      float var26 = var3;
      float var28 = var3 + var6;
      float var30 = var4;
      float var31 = var7.getMinU();
      float var32 = var7.getMaxU();
      float var33 = var7.getMinV();
      float var34 = var7.getMaxV();
      this.drawTexturedQuad(var21, var22, var24, var26, var28, var30, var31, var32, var33, var34);
   }

   public void drawSprite(DrawContext var1, int var2, int var3, int var4, int var5, int var6, Sprite var7, float var8, float var9, float var10, float var11) {
      Matrix4f var29 = var1.getMatrices().peek().getPositionMatrix();
      float var30 = var2;
      float var32 = var2 + var5;
      float var34 = var3;
      float var36 = var3 + var6;
      float var38 = var4;
      float var39 = var7.getMinU();
      float var40 = var7.getMaxU();
      float var41 = var7.getMinV();
      float var42 = var7.getMaxV();
      this.drawTexturedQuad(var29, var30, var32, var34, var36, var38, var39, var40, var41, var42, var8, var9, var10, var11);
   }

   public void drawBorder(DrawContext var1, double var2, double var4, double var6, double var8, int var10) {
      double var57 = var2 + var6;
      double var81 = var4 + 1.0;
      this.fill(var1, var2, var4, var57, var81, var10);
      double var43 = var4 + var8 - 1.0;
      double var65 = var2 + var6;
      double var87 = var4 + var8;
      this.fill(var1, var2, var43, var65, var87, var10);
      double var47 = var4 + 1.0;
      double var71 = var2 + 1.0;
      double var95 = var4 + var8 - 1.0;
      this.fill(var1, var2, var47, var71, var95, var10);
      double var37 = var2 + var6 - 1.0;
      double var55 = var4 + 1.0;
      double var77 = var2 + var6;
      double var103 = var4 + var8 - 1.0;
      this.fill(var1, var37, var55, var77, var103, var10);
   }

   public void drawTexture(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      float var19 = var4;
      float var20 = var5;
      this.drawTexture(var1, var2, var3, 0, var19, var20, var6, var7, 256, 256);
   }

   public void drawTexture(DrawContext var1, int var2, int var3, int var4, float var5, float var6, int var7, int var8, int var9, int var10) {
      float var24 = var2;
      float var26 = var2 + var7;
      float var28 = var3;
      float var30 = var3 + var8;
      float var32 = var4;
      float var33 = var7;
      float var34 = var8;
      float var35 = var9;
      float var36 = var10;
      this.drawTexture(var1, var24, var26, var28, var30, var32, var33, var34, var5, var6, var35, var36);
   }

   public void drawTexture(
      DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var25 = var2 + var4;
      float var27 = var3 + var5;
      this.drawTexture(var1, var2, var25, var3, var27, 0.0F, var8, var9, var6, var7, var10, var11);
   }

   public void drawTexture(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.drawTexture(var1, var2, var3, var6, var7, var4, var5, var6, var7, var8, var9);
   }

   private void drawTexture(
      DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12
   ) {
      Matrix4f var27 = var1.getMatrices().peek().getPositionMatrix();
      float var29 = (var9 + 0.0F) / var11;
      float var33 = (var9 + var7) / var11;
      float var37 = (var10 + 0.0F) / var12;
      float var41 = (var10 + var8) / var12;
      this.drawTexturedQuad(var27, var2, var3, var4, var5, var6, var29, var33, var37, var41);
   }

   public void drawTexturedQuad(Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      RenderSystem.setShader(GameRenderer::getPositionTexProgram);
      Tessellator var17 = Tessellator.getInstance();
      DrawMode var12 = DrawMode.QUADS;
      VertexFormat var13 = VertexFormats.POSITION_TEXTURE;
      BufferBuilder var16 = var17.begin(var12, var13);
      VertexConsumer var21 = var16.vertex(var1, var2, var4, var6).texture(var7, var9);
      VertexConsumer var24 = var16.vertex(var1, var2, var5, var6).texture(var7, var10);
      VertexConsumer var27 = var16.vertex(var1, var3, var5, var6).texture(var8, var10);
      VertexConsumer var30 = var16.vertex(var1, var3, var4, var6).texture(var8, var9);
      BufferRenderer.drawWithGlobalProgram(var16.end());
   }

   public void drawTexturedQuad(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
      RenderSystem.enableBlend();
      Tessellator var21 = Tessellator.getInstance();
      DrawMode var16 = DrawMode.QUADS;
      VertexFormat var17 = VertexFormats.POSITION_TEXTURE_COLOR;
      BufferBuilder var20 = var21.begin(var16, var17);
      VertexConsumer var26 = var20.vertex(var1, var2, var4, var6).color(var11, var12, var13, var14).texture(var7, var9);
      VertexConsumer var30 = var20.vertex(var1, var2, var5, var6).color(var11, var12, var13, var14).texture(var7, var10);
      VertexConsumer var34 = var20.vertex(var1, var3, var5, var6).color(var11, var12, var13, var14).texture(var8, var10);
      VertexConsumer var38 = var20.vertex(var1, var3, var4, var6).color(var11, var12, var13, var14).texture(var8, var9);
      BufferRenderer.drawWithGlobalProgram(var20.end());
      RenderSystem.disableBlend();
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public float getHeight() {
      float var3 = this.height;
      float var2 = UI.floatVal1;
      return var3 * var2;
   }

   public void setHeight(float var1) {
      this.height = var1;
   }

   public float getWidth() {
      float var3 = this.width;
      float var2 = UI.floatVal1;
      return var3 * var2;
   }

   public void setWidth(float var1) {
      this.width = var1;
   }

   public boolean isWithin(double var1, double var3) {
      float var11 = (float)var1;
      float var12 = (float)var3;
      return this.isWithin(var11, var12);
   }

   public boolean isWithin(float var1, float var2) {
      double var13 = var1;
      double var15 = var2;
      double var18 = this.x;
      double var21 = this.y;
      float var23 = this.width;
      float var9 = UI.floatVal1;
      double var25 = var23 * var9;
      float var27 = this.height;
      float var11 = UI.floatVal1;
      double var29 = var27 * var11;
      return this.isMouseOver(var13, var15, var18, var21, var25, var29);
   }

   public boolean isMouseOver(double var1, double var3, double var5, double var7, double var9, double var11) {
      boolean var29;
      if (var1 >= var5) {
         double var32 = var5 + var9;
         if (var1 <= var32 && var3 >= var7) {
            double var38 = var7 + var11;
            if (var3 < var38) {
               var29 = true;
               return var29;
            }
         }

         var29 = false;
      } else {
         var29 = false;
      }

      return var29;
   }

   public void setPos(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public void setDimensions(float var1, float var2) {
      this.setWidth(var1);
      this.setHeight(var2);
   }

   public void enableScissor(double var1, double var3, double var5, double var7) {
      float var24 = UI.getUIModule845().method366();
      if (var24 != 1.0F) {
         float var34 = MINECRAFTCLIENT.getWindow().getScaledHeight() / 8.0F;
         float var65 = var24 - 1.0F;
         double var25 = var34 * var65;
         double var38 = var3;
         double var68 = var25;
         var3 = var38 + var68;
         double var42 = var7;
         double var70 = var25;
         var7 = var42 + var70;
      }

      double var81 = Math.floor(var1);
      double var83 = Math.floor(var3);
      double var85 = Math.ceil(var5);
      double var87 = Math.ceil(var7);
      ScissorStackUnderflowHelper var66 = ClickGuiScreen.SCISSOR_STACK;
      int var73 = (int)var81;
      int var74 = (int)var83;
      double var16 = var85;
      double var20 = var81;
      int var77 = (int)(var16 - var20);
      double var18 = var87;
      double var22 = var83;
      int var80 = (int)(var18 - var22);
      ScreenRect var72 = new ScreenRect(var73, var74, var77, var80);
      ScreenRect var67 = var66.push(var72);
      this.setScissor(var67);
   }

   public void disableScissor() {
      ScreenRect var3 = ClickGuiScreen.SCISSOR_STACK.pop();
      this.setScissor(var3);
   }

   private void setScissor(ScreenRect var1) {
      if (var1 != null) {
         Window var11 = MINECRAFTCLIENT.getWindow();
         int var12 = var11.getFramebufferHeight();
         double var13 = var11.getScaleFactor();
         double var32 = var1.getLeft();
         double var5 = var13;
         double var15 = var32 * var5;
         double var37 = var12;
         double var59 = var1.getBottom();
         double var9 = var13;
         double var61 = var59 * var9;
         double var17 = var37 - var61;
         double var43 = var1.width();
         double var63 = var13;
         double var19 = var43 * var63;
         double var49 = var1.height();
         double var65 = var13;
         double var21 = var49 * var65;
         int var55 = (int)var15;
         int var56 = (int)var17;
         int var69 = (int)var19;
         int var68 = Math.max(0, var69);
         int var74 = (int)var21;
         int var71 = Math.max(0, var74);
         RenderSystem.enableScissor(var55, var56, var68, var71);
      } else {
         RenderSystem.disableScissor();
      }
   }
}
