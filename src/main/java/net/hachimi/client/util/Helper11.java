package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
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
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.ColorHelper.Argb;
import org.joml.Matrix3f;
import org.joml.Matrix4d;
import org.joml.Vector3f;
import org.joml.Vector4d;

public class Helper11 {
   public BufferBuilder bufferBuilder;
   private final DrawMode vertexFormat_DrawMode;
   private final VertexFormat vertexFormat;
   private Matrix4d matrix4d;
   private Matrix3f matrix3f;
   private int intVal;

   public Helper11(DrawMode var1, VertexFormat var2) {
      this.vertexFormat_DrawMode = var1;
      this.vertexFormat = var2;
      this.intVal = -1;
   }

   public void setValue146(MatrixStack var1) {
      this.setValue147(var1);
      Tessellator var7 = Tessellator.getInstance();
      DrawMode var9 = this.vertexFormat_DrawMode;
      VertexFormat var10 = this.vertexFormat;
      BufferBuilder var8 = var7.begin(var9, var10);
      this.bufferBuilder = var8;
   }

   public void setValue147(MatrixStack var1) {
      Matrix4d var17 = Helper10.method145(var1.peek().getPositionMatrix());
      this.matrix4d = var17;
      Matrix3f var20 = var1.peek().getNormalMatrix();
      this.matrix3f = var20;
      var camera = MinecraftClient.getInstance().getBlockEntityRenderDispatcher().camera;
      if (camera != null) {
         Vec3d var6 = camera.getPos();
         Matrix4d var13 = this.matrix4d;
         double var24 = -var6.x;
         double var28 = -var6.y;
         double var32 = -var6.z;
         Matrix4d var14 = var13.translate(var24, var28, var32);
      }
   }

   public void execute148() {
      this.execute153();
   }

   public Helper11 method149(double var1, double var3, double var5) {
      if (this.bufferBuilder == null) {
         return this;
      }

      Matrix4d var21 = this.matrix4d;
      Vector4d var8 = new Vector4d(var1, var3, var5, 1.0);
      Vector4d var18 = var21.transform(var8);
      BufferBuilder var24 = this.bufferBuilder;
      float var32 = (float)var18.x();
      float var39 = (float)var18.y();
      float var46 = (float)var18.z();
      VertexConsumer var25 = var24.vertex(var32, var39, var46);
      int var35 = Argb.getRed(this.intVal);
      int var42 = Argb.getGreen(this.intVal);
      int var49 = Argb.getBlue(this.intVal);
      int var51 = Argb.getAlpha(this.intVal);
      VertexConsumer var26 = var25.color(var35, var42, var49, var51);
      return this;
   }

   public Helper11 method150(double var1, double var3, double var5, float var7, float var8) {
      if (this.bufferBuilder == null) {
         return this;
      }

      Matrix4d var23 = this.matrix4d;
      Vector4d var10 = new Vector4d(var1, var3, var5, 1.0);
      Vector4d var20 = var23.transform(var10);
      BufferBuilder var26 = this.bufferBuilder;
      float var35 = (float)var20.x();
      float var43 = (float)var20.y();
      float var51 = (float)var20.z();
      VertexConsumer var28 = var26.vertex(var35, var43, var51).texture(var7, var8);
      int var39 = Argb.getRed(this.intVal);
      int var47 = Argb.getGreen(this.intVal);
      int var54 = Argb.getBlue(this.intVal);
      int var56 = Argb.getAlpha(this.intVal);
      VertexConsumer var29 = var28.color(var39, var47, var54, var56);
      return this;
   }

   public Helper11 method151(double var1, double var3, double var5, double var7, double var9, double var11) {
      if (this.bufferBuilder == null) {
         return this;
      }

      float var23 = (float)(var7 - var1);
      float var24 = (float)(var9 - var3);
      float var25 = (float)(var11 - var5);
      float var46 = var23;
      float var14 = var23;
      float var47 = var46 * var14;
      float var79 = var24;
      float var111 = var24;
      float var80 = var79 * var111;
      float var48 = var47 + var80;
      float var81 = var25;
      float var112 = var25;
      float var82 = var81 * var112;
      float var26 = MathHelper.sqrt(var48 + var82);
      if (var26 < 1.0E-6F) {
         return this;
      }
      float var51 = var23;
      float var83 = var26;
      float var168 = var51 / var83;
      float var53 = var24;
      float var84 = var26;
      float var169 = var53 / var84;
      float var55 = var25;
      float var85 = var26;
      float var170 = var55 / var85;
      Matrix3f var58 = this.matrix3f;
      float var86 = var168;
      float var113 = var169;
      float var17 = var170;
      Vector3f var18 = new Vector3f();
      Vector3f var27 = var58.transform(var86, var113, var17, var18).normalize();
      Matrix4d var62 = this.matrix4d;
      Vector4d var87 = new Vector4d(var1, var3, var5, 1.0);
      Vector4d var28 = var62.transform(var87);
      BufferBuilder var65 = this.bufferBuilder;
      float var91 = (float)var28.x();
      float var117 = (float)var28.y();
      float var137 = (float)var28.z();
      VertexConsumer var66 = var65.vertex(var91, var117, var137);
      float var93 = var27.x;
      float var119 = var27.y;
      float var139 = var27.z;
      VertexConsumer var67 = var66.normal(var93, var119, var139);
      int var96 = Argb.getRed(this.intVal);
      int var122 = Argb.getGreen(this.intVal);
      int var142 = Argb.getBlue(this.intVal);
      int var156 = Argb.getAlpha(this.intVal);
      VertexConsumer var68 = var67.color(var96, var122, var142, var156);
      Matrix4d var70 = this.matrix4d;
      Vector4d var97 = new Vector4d(var7, var9, var11, 1.0);
      Vector4d var29 = var70.transform(var97);
      BufferBuilder var73 = this.bufferBuilder;
      float var101 = (float)var29.x();
      float var126 = (float)var29.y();
      float var148 = (float)var29.z();
      VertexConsumer var74 = var73.vertex(var101, var126, var148);
      float var103 = var27.x;
      float var128 = var27.y;
      float var150 = var27.z;
      VertexConsumer var75 = var74.normal(var103, var128, var150);
      int var106 = Argb.getRed(this.intVal);
      int var131 = Argb.getGreen(this.intVal);
      int var153 = Argb.getBlue(this.intVal);
      int var159 = Argb.getAlpha(this.intVal);
      VertexConsumer var76 = var75.color(var106, var131, var153, var159);
      return this;
   }

   public void setValue152(int var1) {
      this.intVal = var1;
   }

   public void execute153() {
      if (this.bufferBuilder != null) {
         VertexFormat var6 = this.vertexFormat;
         VertexFormat var2 = VertexFormats.LINES;
         if (var6 == var2) {
            RenderSystem.setShader(GameRenderer::getRenderTypeLinesProgram);
         } else {
            VertexFormat var8 = this.vertexFormat;
            VertexFormat var20 = VertexFormats.POSITION_COLOR;
            if (var8 == var20) {
               RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            } else {
               VertexFormat var10 = this.vertexFormat;
               VertexFormat var21 = VertexFormats.POSITION_TEXTURE;
               if (var10 == var21) {
                  RenderSystem.setShader(GameRenderer::getPositionTexProgram);
               }
            }
         }

         BuiltBuffer var3 = this.bufferBuilder.endNullable();
         this.bufferBuilder = null;
         if (var3 != null) {
            BufferRenderer.drawWithGlobalProgram(var3);
         }
      }
   }
}
