package net.hachimi.client.util;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Arrays;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class Helper13 implements Interface30 {
   public static boolean flag = false;
   public boolean flag1 = false;
   public double doubleVal = 1.0;
   private final boolean flag2;
   private float[] array;
   private float[] array3;
   private float[] array4;
   private int[] array5;
   private int[] array6;
   private int[] array7;
   private int[] array8;
   private int[] array9;
   private int intVal;
   private int intVal10;
   private boolean flag11;
   private double doubleVal12;
   private double doubleVal13;
   private double doubleVal14;

   public Helper13(boolean var1) {
      float[] var24 = new float[1024];
      this.array = var24;
      float[] var26 = new float[1024];
      this.array3 = var26;
      float[] var28 = new float[1024];
      this.array4 = var28;
      int[] var30 = new int[1024];
      this.array5 = var30;
      int[] var32 = new int[1024];
      this.array6 = var32;
      int[] var34 = new int[1024];
      this.array7 = var34;
      int[] var36 = new int[1024];
      this.array8 = var36;
      int[] var38 = new int[2048];
      this.array9 = var38;
      this.intVal = 0;
      this.intVal10 = 0;
      this.flag11 = false;
      this.doubleVal12 = 0.0;
      this.doubleVal13 = 0.0;
      this.doubleVal14 = 0.0;
      this.flag2 = var1;
   }

   private void setValue83(int var1) {
      int var19 = this.array.length;
      if (var1 > var19) {
         int var5 = Math.max(this.array.length * 2, var1);
         float[] var23 = this.array;
         int var4 = var5;
         float[] var24 = Arrays.copyOf(var23, var4);
         this.array = var24;
         float[] var26 = this.array3;
         int var43 = var5;
         float[] var27 = Arrays.copyOf(var26, var43);
         this.array3 = var27;
         float[] var29 = this.array4;
         int var44 = var5;
         float[] var30 = Arrays.copyOf(var29, var44);
         this.array4 = var30;
         int[] var32 = this.array5;
         int var45 = var5;
         int[] var33 = Arrays.copyOf(var32, var45);
         this.array5 = var33;
         int[] var35 = this.array6;
         int var46 = var5;
         int[] var36 = Arrays.copyOf(var35, var46);
         this.array6 = var36;
         int[] var38 = this.array7;
         int var47 = var5;
         int[] var39 = Arrays.copyOf(var38, var47);
         this.array7 = var39;
         int[] var41 = this.array8;
         int var48 = var5;
         int[] var42 = Arrays.copyOf(var41, var48);
         this.array8 = var42;
      }
   }

   private void setValue199(int var1) {
      int var13 = this.array9.length;
      if (var1 > var13) {
         int var5 = Math.max(this.array9.length * 2, var1);
         int[] var17 = this.array9;
         int var4 = var5;
         int[] var18 = Arrays.copyOf(var17, var4);
         this.array9 = var18;
      }
   }

   public void execute51() {
      this.intVal = 0;
      this.intVal10 = 0;
      this.flag11 = true;
      if (MINECRAFTCLIENT.gameRenderer != null) {
         if (MINECRAFTCLIENT.gameRenderer.getCamera() != null) {
            Vec3d var3 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
            double var24 = var3.x;
            this.doubleVal12 = var24;
            double var27 = var3.y;
            this.doubleVal13 = var27;
            double var30 = var3.z;
            this.doubleVal14 = var30;
         } else {
            Helper13 var18 = this;
            double var32 = 0.0;
            var18.doubleVal12 = var32;
            Helper13 var19 = this;
            double var34 = 0.0;
            var19.doubleVal13 = var34;
            Helper13 var20 = this;
            double var36 = 0.0;
            var20.doubleVal14 = var36;
         }
      } else {
         Helper13 var38 = this;
         double var41 = 0.0;
         var38.doubleVal12 = var41;
         Helper13 var39 = this;
         double var42 = 0.0;
         var39.doubleVal13 = var42;
         Helper13 var40 = this;
         double var43 = 0.0;
         var40.doubleVal14 = var43;
      }
   }

   public Helper13 method200(double var1, double var3, double var5) {
      int var19 = this.intVal + 1;
      this.setValue83(var19);
      float[] var12 = this.array;
      int var21 = this.intVal;
      double var41 = this.doubleVal12;
      float var30 = (float)(var1 - var41);
      var12[var21] = var30;
      float[] var14 = this.array3;
      int var23 = this.intVal;
      double var44 = this.doubleVal13;
      float var35 = (float)(var3 - var44);
      var14[var23] = var35;
      float[] var16 = this.array4;
      int var25 = this.intVal;
      double var47 = this.doubleVal14;
      float var40 = (float)(var5 - var47);
      var16[var25] = var40;
      return this;
   }

   public Helper13 method201(double var1, double var3) {
      int var16 = this.intVal + 1;
      this.setValue83(var16);
      float[] var9 = this.array;
      int var18 = this.intVal;
      float var25 = (float)var1;
      var9[var18] = var25;
      float[] var11 = this.array3;
      int var20 = this.intVal;
      float var28 = (float)var3;
      var11[var20] = var28;
      float[] var13 = this.array4;
      int var22 = this.intVal;
      var13[var22] = 0.0F;
      return this;
   }

   public Helper13 method202(Color var1) {
      int var26 = this.intVal + 1;
      this.setValue83(var26);
      if (var1 != null) {
         int[] var9 = this.array5;
         int var28 = this.intVal;
         int var44 = var1.getRed();
         var9[var28] = var44;
         int[] var11 = this.array6;
         int var30 = this.intVal;
         int var46 = var1.getGreen();
         var11[var30] = var46;
         int[] var13 = this.array7;
         int var32 = this.intVal;
         int var48 = var1.getBlue();
         var13[var32] = var48;
         int[] var15 = this.array8;
         int var34 = this.intVal;
         double var51 = var1.getAlpha();
         double var63 = this.doubleVal;
         int var58 = Math.clamp((int)(var51 * var63), 0, 255);
         var15[var34] = var58;
      } else {
         int[] var18 = this.array5;
         int var36 = this.intVal;
         var18[var36] = 255;
         int[] var20 = this.array6;
         int var38 = this.intVal;
         var20[var38] = 255;
         int[] var22 = this.array7;
         int var40 = this.intVal;
         var22[var40] = 255;
         int[] var24 = this.array8;
         int var42 = this.intVal;
         var24[var42] = 255;
      }

      return this;
   }

   public int method76() {
      int var2 = this.intVal;
      int var3 = var2 + 1;
      this.intVal = var3;
      return var2;
   }

   public void method203(int var1, int var2) {
      int var11 = this.intVal10 + 2;
      this.setValue199(var11);
      int[] var7 = this.array9;
      int var14 = this.intVal10;
      int var18 = var14 + 1;
      this.intVal10 = var18;
      var7[var14] = var1;
      int[] var9 = this.array9;
      int var16 = this.intVal10;
      int var19 = var16 + 1;
      this.intVal10 = var19;
      var9[var16] = var2;
   }

   public void method204(int var1, int var2, int var3, int var4) {
      int var21 = this.intVal10 + 6;
      this.setValue199(var21);
      int[] var9 = this.array9;
      int var28 = this.intVal10;
      int var40 = var28 + 1;
      this.intVal10 = var40;
      var9[var28] = var1;
      int[] var11 = this.array9;
      int var30 = this.intVal10;
      int var41 = var30 + 1;
      this.intVal10 = var41;
      var11[var30] = var2;
      int[] var13 = this.array9;
      int var32 = this.intVal10;
      int var42 = var32 + 1;
      this.intVal10 = var42;
      var13[var32] = var3;
      int[] var15 = this.array9;
      int var34 = this.intVal10;
      int var43 = var34 + 1;
      this.intVal10 = var43;
      var15[var34] = var3;
      int[] var17 = this.array9;
      int var36 = this.intVal10;
      int var44 = var36 + 1;
      this.intVal10 = var44;
      var17[var36] = var4;
      int[] var19 = this.array9;
      int var38 = this.intVal10;
      int var45 = var38 + 1;
      this.intVal10 = var45;
      var19[var38] = var1;
   }

   public void method205(int var1, int var2, int var3) {
      int var14 = this.intVal10 + 3;
      this.setValue199(var14);
      int[] var8 = this.array9;
      int var18 = this.intVal10;
      int var24 = var18 + 1;
      this.intVal10 = var24;
      var8[var18] = var1;
      int[] var10 = this.array9;
      int var20 = this.intVal10;
      int var25 = var20 + 1;
      this.intVal10 = var25;
      var10[var20] = var2;
      int[] var12 = this.array9;
      int var22 = this.intVal10;
      int var26 = var22 + 1;
      this.intVal10 = var26;
      var12[var22] = var3;
   }

   public void execute52() {
      int var6 = this.intVal + 16;
      this.setValue83(var6);
      int var9 = this.intVal10 + 32;
      this.setValue199(var9);
   }

   public void execute53() {
      this.flag11 = false;
   }

   public boolean isFlag84() {
      return this.flag11;
   }

   public void setValue100(MatrixStack var1) {
      if (this.flag11) {
         this.execute53();
      }

      if (this.intVal10 > 0) {
         RenderSystem.enableBlend();
         if (flag) {
            SrcFactor var18 = SrcFactor.SRC_ALPHA;
            DstFactor var3 = DstFactor.ONE;
            SrcFactor var4 = SrcFactor.ONE;
            DstFactor var5 = DstFactor.ZERO;
            RenderSystem.blendFuncSeparate(var18, var3, var4, var5);
         } else {
            RenderSystem.defaultBlendFunc();
         }

         RenderSystem.disableCull();
         RenderSystem.depthMask(false);
         if (this.flag2) {
            RenderSystem.lineWidth(1.5F);
         }

         if (this.flag1) {
            RenderSystem.depthMask(true);
            if (this.flag2) {
               RenderSystem.lineWidth(1.0F);
            }

            RenderSystem.enableDepthTest();
         } else {
            RenderSystem.disableDepthTest();
         }

         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         Matrix4f var31;
         if (var1 != null) {
            var31 = var1.peek().getPositionMatrix();
         } else {
            var31 = new Matrix4f();
         }

         Matrix4f var8 = var31;
         DrawMode var56;
         if (this.flag2) {
            var56 = DrawMode.DEBUG_LINES;
         } else {
            var56 = DrawMode.TRIANGLES;
         }

         DrawMode var9 = var56;
         Tessellator var34 = Tessellator.getInstance();
         DrawMode var57 = var9;
         VertexFormat var67 = VertexFormats.POSITION_COLOR;
         BufferBuilder var10 = var34.begin(var57, var67);
         int var11 = 0;

         while (true) {
            int var37 = var11;
            int var59 = this.intVal10;
            if (var37 >= var59) {
               BuiltBuffer var91 = var10.endNullable();
               if (var91 != null) {
                  BufferRenderer.drawWithGlobalProgram(var91);
               }

               RenderSystem.depthMask(true);
               if (this.flag2) {
                  RenderSystem.lineWidth(1.0F);
               }

               RenderSystem.enableDepthTest();
               RenderSystem.enableCull();
               RenderSystem.defaultBlendFunc();
               RenderSystem.disableBlend();
               return;
            }

            int[] var47 = this.array9;
            int var60 = var11;
            int var12 = var47[var60];
            if (var12 >= 0) {
               int var50 = var12;
               int var62 = this.intVal;
               if (var50 < var62) {
                  BufferBuilder var51 = var10;
                  Matrix4f var63 = var8;
                  float[] var69 = this.array;
                  int var75 = var12;
                  float var70 = var69[var75];
                  float[] var77 = this.array3;
                  int var6 = var12;
                  float var78 = var77[var6];
                  float[] var84 = this.array4;
                  int var7 = var12;
                  float var85 = var84[var7];
                  VertexConsumer var52 = var51.vertex(var63, var70, var78, var85);
                  int[] var65 = this.array5;
                  int var71 = var12;
                  int var66 = var65[var71];
                  int[] var73 = this.array6;
                  int var79 = var12;
                  int var74 = var73[var79];
                  int[] var81 = this.array7;
                  int var86 = var12;
                  int var82 = var81[var86];
                  int[] var88 = this.array8;
                  int var90 = var12;
                  int var89 = var88[var90];
                  VertexConsumer var53 = var52.color(var66, var74, var82, var89);
               }
            }

            var11++;
         }
      }
   }
}
