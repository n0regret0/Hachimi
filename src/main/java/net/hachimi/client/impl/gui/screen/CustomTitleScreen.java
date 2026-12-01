package net.hachimi.client.impl.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper98;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class CustomTitleScreen extends Screen implements Interface30 {
   private static final double DOUBLEVAL = 1.7777777777777777;
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/background.png");
   private static final Identifier IDENTIFIER1 = Identifier.of("hachimiclient", "textures/logo.png");
   private static final Interface31 INTERFACE31;
   public static boolean flag;
   private static double doubleVal = 0.5;
   private static double doubleVal2 = 0.5;

   public CustomTitleScreen(boolean var1) {
      super(Text.of("CustomTitleScreen"));
   }

   public static void method204(int var0, int var1, int var2, int var3) {
      label52: {
         label56: {
            if (MINECRAFTCLIENT != null) {
               if (MINECRAFTCLIENT.currentScreen instanceof ConnectScreen || MINECRAFTCLIENT.currentScreen instanceof DownloadingTerrainScreen) {
                  double var83 = 0.5;
                  doubleVal = var83;
                  double var84 = 0.5;
                  doubleVal2 = var84;
                  return;
               }

               if (MINECRAFTCLIENT.currentScreen instanceof MessageScreen) {
                  double var19 = 0.5;
                  doubleVal = var19;
                  double var21 = 0.5;
                  doubleVal2 = var21;
                  return;
               }

               int var23 = var0;
               if (var23 != 0) {
                  break label56;
               }
            } else {
               int var85 = var0;
               if (var85 != 0) {
                  break label56;
               }
            }

            if (var1 == 0) {
               return;
            }

            int var25 = var2;
            if (var25 <= 0) {
               return;
            }
            break label52;
         }

         int var86 = var2;
         if (var86 <= 0) {
            return;
         }
      }

      if (var3 > 0) {
         Settings var7 = Settings.getSettingsModule836();
         double var55;
         if (var7 != null && var7.isFlag86()) {
            var55 = 0.01;
         } else {
            var55 = 0.02;
         }

         double var8 = var55;
         double var31 = doubleVal;
         double var57 = var0;
         double var74 = var2;
         double var59 = var57 / var74;
         double var76 = var8;
         doubleVal = method130(var31, var59, var76);
         double var35 = doubleVal2;
         double var62 = var1;
         double var79 = var3;
         double var64 = var62 / var79;
         double var81 = var8;
         doubleVal2 = method130(var35, var64, var81);
         doubleVal = Math.min(doubleVal, 1.0);
         doubleVal2 = Math.min(doubleVal2, 1.0);
         doubleVal = Math.max(doubleVal, 0.0);
         doubleVal2 = Math.max(doubleVal2, 0.0);
      }
   }

   public static void method501(DrawContext var0, float var1, float var2) {
      if (!(var1 <= 0.0F)) {
         if (var2 <= 0.0F) {
            DrawContext var18 = var0;
            int var19 = var18.getScaledWindowWidth();
            float var20 = var19;
            var1 = var20;
            DrawContext var21 = var0;
            int var22 = var21.getScaledWindowHeight();
            float var23 = var22;
            var2 = var23;
         }
      } else {
         DrawContext var128 = var0;
         int var129 = var128.getScaledWindowWidth();
         float var130 = var129;
         var1 = var130;
         DrawContext var131 = var0;
         int var132 = var131.getScaledWindowHeight();
         float var133 = var132;
         var2 = var133;
      }

      float var24 = var1;
      float var70 = var2;
      double var11 = var24 / var70;
      float var124;
      float var125;
      if (var11 < 1.7777777777777777) {
         float var84 = (float)(var2 * 1.7777777777777777);
         float var110 = var1;
         float var85 = var84 - var110;
         var124 = 40.0F + var85;
         var125 = 40.0F;
      } else if (var11 > 1.7777777777777777) {
         float var126 = (float)(var1 / 1.7777777777777777);
         var124 = 40.0F;
         float var82 = var126;
         float var107 = var2;
         float var83 = var82 - var107;
         var125 = 40.0F + var83;
      } else {
         var124 = 40.0F;
         var125 = 40.0F;
      }

      Settings var13 = Settings.getSettingsModule836();
      if (var13 != null) {
         if (var13.isFlag86() && Managers.shaderTargetManager != null) {
            Managers.shaderTargetManager.execute51();
            Interface6 var14 = Managers.shaderTargetManager.getInterface6346();
            if (var14 != null) {
               Interface6 var45 = var14;
               float var92 = MINECRAFTCLIENT.getWindow().getScaledWidth();
               float var114 = MINECRAFTCLIENT.getWindow().getScaledHeight();
               var45.method264("resolution", var92, var114);
               Interface6 var46 = var14;
               float var98 = (float)INTERFACE31.method1914() / 1000.0F;
               var46.method263("time", var98);
               Interface6 var47 = var14;
               float var102 = (float)doubleVal;
               double var9 = doubleVal2;
               float var122 = (float)(1.0 - var9);
               var47.method264("mouse", var102, var122);
               Interface6 var48 = var14;
               float var79 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
               var48.setValue260(var79);
               return;
            }
         }

         byte var134 = 0;
         Identifier var136 = IDENTIFIER;
         RenderSystem.setShaderTexture(var134, var136);
         DrawContext var135 = var0;
         float var137 = var124;
         float var138 = var125;
         float var139 = var1;
         float var127 = var2;
         method506(var135, var137, var138, var139, var127);
      } else {
         byte var49 = 0;
         Identifier var80 = IDENTIFIER;
         RenderSystem.setShaderTexture(var49, var80);
         DrawContext var50 = var0;
         float var81 = var124;
         float var104 = var125;
         float var123 = var1;
         float var8 = var2;
         method506(var50, var81, var104, var123, var8);
      }
   }

   public static void method502(DrawContext var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      method503(var0, var1, var2, var3, var4, var3, var4, var5, var6);
   }

   private static void method503(DrawContext var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var18 = var1 + var3;
      float var20 = var2 + var4;
      method504(var0, var1, var18, var2, var20, var5, var6, var7, var8);
   }

   private static void method504(DrawContext var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      Matrix4f var21 = var0.getMatrices().peek().getPositionMatrix();
      float var22 = 0.0F / var7;
      float var25 = (0.0F + var5) / var7;
      float var28 = 0.0F / var8;
      float var31 = (0.0F + var6) / var8;
      method505(var21, var1, var2, var3, var4, var22, var25, var28, var31);
   }

   private static void method505(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      RenderSystem.setShader(GameRenderer::getPositionTexProgram);
      Tessellator var15 = Tessellator.getInstance();
      DrawMode var10 = DrawMode.QUADS;
      VertexFormat var11 = VertexFormats.POSITION_TEXTURE;
      BufferBuilder var14 = var15.begin(var10, var11);
      VertexConsumer var19 = var14.vertex(var0, var1, var3, 0.0F).texture(var5, var7);
      VertexConsumer var22 = var14.vertex(var0, var1, var4, 0.0F).texture(var5, var8);
      VertexConsumer var25 = var14.vertex(var0, var2, var4, 0.0F).texture(var6, var8);
      VertexConsumer var28 = var14.vertex(var0, var2, var3, 0.0F).texture(var6, var7);
      BufferRenderer.drawWithGlobalProgram(var14.end());
   }

   private static void method506(DrawContext var0, float var1, float var2, float var3, float var4) {
      double var15 = var1;
      double var8 = doubleVal;
      float var19 = (float)(var15 * var8);
      double var20 = var2;
      double var10 = doubleVal2;
      float var24 = (float)(var20 * var10);
      float var26 = var3 + var1;
      float var29 = var4 + var2;
      float var31 = var3 + var1;
      float var33 = var4 + var2;
      method502(var0, var19, var24, var26, var29, var31, var33);
   }

   private static double method130(double var0, double var2, double var4) {
      if (var4 >= 1.0) {
         return var2;
      }

      if (var4 <= 0.0) {
         return var0;
      }

      double var30 = (var2 - var0) * var4;
      return var0 + var30;
   }

   static {
      Helper98 var9 = new Helper98();
      INTERFACE31 = var9;
   }
}
