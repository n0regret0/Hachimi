package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import net.hachimi.client.api.Interface11;
import net.hachimi.client.api.Interface12;
import net.hachimi.client.api.Interface13;
import net.hachimi.client.api.Interface17;
import net.hachimi.client.api.Interface4;
import net.hachimi.client.impl.module.UI;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class UShaderTimeHelper {
   private static final long LONGVAL = System.currentTimeMillis();
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "gui_fill");
   private static Interface4 interface4;
   private static Interface11 interface11;
   private static Interface13 interface13;
   private static Interface12 interface12;
   private static Interface11 interface111;
   private static Interface17 interface17;
   private static Interface11 interface112;
   private static Interface11 interface113;
   private static Interface11 interface114;
   private static Interface11 interface115;
   private static Interface11 interface116;

   public static void execute2002() {
      Helper23 var0 = Helper23.HELPER23;
      Identifier var1 = IDENTIFIER;
      VertexFormat var2 = VertexFormats.POSITION_COLOR;
      interface4 = var0.method287(var1, var2, var0x -> {
         interface11 = var0x.method307("u_ShaderTime");
         interface13 = var0x.method308("u_Resolution");
         interface12 = var0x.method303("u_FillMode");
         interface111 = var0x.method307("u_FillAlpha");
         interface17 = var0x.method310("u_GradientColor");
         interface112 = var0x.method307("u_GradientFactor");
         interface113 = var0x.method307("u_FlowSpeed");
         interface114 = var0x.method307("u_FlowFactor");
         interface115 = var0x.method307("u_LiquidIntensity");
         interface116 = var0x.method307("u_LiquidFactor");
      });
   }

   public static void method2003(DrawContext var0, float var1, float var2, float var3, float var4, int var5) {
      if (interface4 != null) {
         if (interface4.getShaderProgram247() == null) {
            DrawContext var89 = var0;
            float var84 = var1;
            int var90 = (int)var84;
            float var85 = var2;
            int var91 = (int)var85;
            float var86 = var1;
            float var87 = var3;
            float var92 = var86 + var87;
            int var93 = (int)var92;
            float var94 = var2;
            float var88 = var4;
            float var95 = var94 + var88;
            int var96 = (int)var95;
            int var97 = var5;
            var89.fill(var90, var91, var93, var96, var97);
         } else {
            UI var12 = UI.getUIModule845();
            MinecraftClient var13 = MinecraftClient.getInstance();
            UI var23 = var12;
            MinecraftClient var51 = var13;
            method2004(var23, var51);
            float var14 = var1 + var3;
            float var15 = var2 + var4;
            Interface4 var28 = interface4;
            Object var54 = Objects.requireNonNull(var28);
            RenderSystem.setShader(var28::getShaderProgram247);
            Matrix4f var16 = var0.getMatrices().peek().getPositionMatrix();
            Tessellator var34 = Tessellator.getInstance();
            DrawMode var55 = DrawMode.QUADS;
            VertexFormat var65 = VertexFormats.POSITION_COLOR;
            BufferBuilder var17 = var34.begin(var55, var65);
            BufferBuilder var36 = var17;
            Matrix4f var56 = var16;
            VertexConsumer var38 = var36.vertex(var56, var1, var2, 0.0F).color(var5);
            BufferBuilder var39 = var17;
            Matrix4f var58 = var16;
            float var73 = var15;
            VertexConsumer var41 = var39.vertex(var58, var1, var73, 0.0F).color(var5);
            BufferBuilder var42 = var17;
            Matrix4f var60 = var16;
            float var68 = var14;
            float var74 = var15;
            VertexConsumer var44 = var42.vertex(var60, var68, var74, 0.0F).color(var5);
            BufferBuilder var45 = var17;
            Matrix4f var62 = var16;
            float var69 = var14;
            VertexConsumer var47 = var45.vertex(var62, var69, var2, 0.0F).color(var5);
            BufferRenderer.drawWithGlobalProgram(var17.end());
         }
      } else {
         DrawContext var20 = var0;
         float var7 = var1;
         int var50 = (int)var7;
         float var8 = var2;
         int var64 = (int)var8;
         float var9 = var1;
         float var10 = var3;
         float var70 = var9 + var10;
         int var71 = (int)var70;
         float var76 = var2;
         float var11 = var4;
         float var77 = var76 + var11;
         int var78 = (int)var77;
         int var83 = var5;
         var20.fill(var50, var64, var71, var78, var83);
      }
   }

   private static void method2004(UI var0, MinecraftClient var1) {
      long var2 = System.currentTimeMillis();
      long var5 = LONGVAL;
      float var10 = (float)(var2 - var5);
      float var11 = var1.getWindow().getFramebufferWidth();
      float var12 = var1.getWindow().getFramebufferHeight();
      if (interface11 != null) {
         Interface11 var26 = interface11;
         float var4 = var10;
         var26.setValue272(var4);
      }

      if (interface13 != null) {
         Interface13 var28 = interface13;
         float var47 = var11;
         float var67 = var12;
         var28.method273(var47, var67);
      }

      if (interface12 != null) {
         Interface12 var30 = interface12;
         int var50 = var0.getDEFAULTGRADIENTEnum854().ordinal();
         var30.setValue257(var50);
      }

      if (interface111 != null) {
         Interface11 var32 = interface111;
         float var52 = var0.method429();
         var32.setValue272(var52);
      }

      if (interface112 != null) {
         Interface11 var34 = interface112;
         float var54 = var0.method687();
         var34.setValue272(var54);
      }

      Color var13 = var0.getColor855();
      if (interface17 != null) {
         Interface17 var38 = interface17;
         float var58 = var13.getRed() / 255.0F;
         float var72 = var13.getGreen() / 255.0F;
         float var76 = var13.getBlue() / 255.0F;
         float var80 = var13.getAlpha() / 255.0F;
         var38.method277(var58, var72, var76, var80);
      }

      if (interface113 != null) {
         Interface11 var40 = interface113;
         float var60 = var0.method856();
         var40.setValue272(var60);
      }

      if (interface114 != null) {
         Interface11 var42 = interface114;
         float var62 = var0.method857();
         var42.setValue272(var62);
      }

      if (interface115 != null) {
         Interface11 var44 = interface115;
         float var64 = var0.method858();
         var44.setValue272(var64);
      }

      if (interface116 != null) {
         Interface11 var46 = interface116;
         float var66 = var0.method859();
         var46.setValue272(var66);
      }
   }
}
