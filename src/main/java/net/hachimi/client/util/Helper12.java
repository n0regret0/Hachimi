package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.module.Font;
import net.hachimi.client.impl.module.Nametags;
import net.hachimi.client.mixin.TextRendererAccessor;
import net.hachimi.client.mixin.WorldRendererAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.ColorHelper.Argb;
import net.minecraft.util.shape.VoxelShapes;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

public class Helper12 implements Interface30 {
   public static final Tessellator TESSELLATOR = RenderSystem.renderThreadTesselator();
   public static final ScissorStackUnderflowHelper SCISSORSTACKUNDERFLOWHEL;

   public static void setValue154(Runnable var0) {
      Helper10.setValue144(var0);
   }

   public static void method155(MatrixStack var0, BlockPos var1, int var2) {
      Box var4 = new Box(var1);
      method156(var0, var4, var2);
   }

   public static void method156(MatrixStack var0, Box var1, int var2) {
      if (method180(var1)) {
         var0.push();
         method158(var0, var1, var2);
         var0.pop();
      }
   }

   public static void method157(MatrixStack var0, Box var1, Color var2, Color var3, boolean var4, boolean var5) {
      if (var4 && var2 != null) {
         int var16 = var2.getRGB();
         method156(var0, var1, var16);
      }

      if (var5 && var3 != null) {
         int var18 = var3.getRGB();
         method170(var0, var1, 1.5F, var18);
      }
   }

   public static void method158(MatrixStack var0, Box var1, int var2) {
      double var11 = var1.minX;
      double var13 = var1.minY;
      double var15 = var1.minZ;
      double var17 = var1.maxX;
      double var19 = var1.maxY;
      double var21 = var1.maxZ;
      method159(var0, var11, var13, var15, var17, var19, var21, var2);
   }

   public static void method159(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      Helper10.HELPER11.setValue146(var0);
      Helper10.HELPER11.setValue152(var13);
      Helper11 var25 = Helper10.HELPER11.method149(var1, var3, var5).method149(var7, var3, var5).method149(var7, var3, var11).method149(var1, var3, var11);
      Helper11 var30 = Helper10.HELPER11.method149(var1, var9, var5).method149(var1, var9, var11).method149(var7, var9, var11).method149(var7, var9, var5);
      Helper11 var35 = Helper10.HELPER11.method149(var1, var3, var5).method149(var1, var9, var5).method149(var7, var9, var5).method149(var7, var3, var5);
      Helper11 var40 = Helper10.HELPER11.method149(var7, var3, var5).method149(var7, var9, var5).method149(var7, var9, var11).method149(var7, var3, var11);
      Helper11 var45 = Helper10.HELPER11.method149(var1, var3, var11).method149(var7, var3, var11).method149(var7, var9, var11).method149(var1, var9, var11);
      Helper11 var50 = Helper10.HELPER11.method149(var1, var3, var5).method149(var1, var3, var11).method149(var1, var9, var11).method149(var1, var9, var5);
      Helper10.HELPER11.execute148();
   }

   public static void method160(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, float var6, Direction var7, int var8) {
      var0.push();
      double var20 = var1;
      double var22 = var2;
      double var24 = var3;
      double var26 = var4;
      double var28 = var5;
      double var30 = var6;
      method162(var0, var20, var22, var24, var26, var28, var30, var7, var8);
      var0.pop();
   }

   public static void method161(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, Direction var13, int var14) {
      var0.push();
      method162(var0, var1, var3, var5, var7, var9, var11, var13, var14);
      var0.pop();
   }

   public static void method162(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, Direction var13, int var14) {
      Helper10.HELPER11.setValue146(var0);
      Helper10.HELPER11.setValue152(var14);
      if (var13.getAxis().isVertical()) {
         Helper11 var29 = Helper10.HELPER11.method149(var1, var3, var5).method149(var7, var3, var5).method149(var7, var3, var11).method149(var1, var3, var11);
      } else {
         Direction var52 = Direction.NORTH;
         if (var13 != var52) {
            Direction var53 = Direction.SOUTH;
            if (var13 == var53) {
               Helper11 var33 = Helper10.HELPER11;
               double var54 = var1;
               double var76 = var3;
               double var98 = var5;
               Helper11 var34 = var33.method149(var54, var76, var98);
               double var56 = var1;
               double var78 = var9;
               double var100 = var5;
               Helper11 var35 = var34.method149(var56, var78, var100);
               double var58 = var7;
               double var80 = var9;
               double var102 = var5;
               Helper11 var36 = var35.method149(var58, var80, var102);
               double var60 = var7;
               double var82 = var3;
               double var104 = var5;
               Helper11 var37 = var36.method149(var60, var82, var104);
            } else {
               Helper11 var42 = Helper10.HELPER11
                  .method149(var1, var3, var5)
                  .method149(var1, var3, var11)
                  .method149(var1, var9, var11)
                  .method149(var1, var9, var5);
            }
         } else {
            Helper11 var106 = Helper10.HELPER11;
            double var111 = var1;
            double var115 = var3;
            double var119 = var5;
            Helper11 var107 = var106.method149(var111, var115, var119);
            double var112 = var1;
            double var116 = var9;
            double var120 = var5;
            Helper11 var108 = var107.method149(var112, var116, var120);
            double var113 = var7;
            double var117 = var9;
            double var121 = var5;
            Helper11 var109 = var108.method149(var113, var117, var121);
            double var114 = var7;
            double var118 = var3;
            double var122 = var5;
            Helper11 var110 = var109.method149(var114, var118, var122);
         }
      }

      Helper10.HELPER11.execute148();
   }

   public static void method163(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      var0.push();
      method164(var0, var1, var3, var5, var7, var9, var11, var13);
      var0.pop();
   }

   public static void method164(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      Helper10.HELPER11.setValue146(var0);
      Helper10.HELPER11.setValue152(var13);
      Helper11 var25 = Helper10.HELPER11.method149(var1, var3, var5).method149(var1, var9, var5).method149(var7, var9, var11).method149(var7, var3, var11);
      Helper10.HELPER11.execute148();
   }

   public static void method165(MatrixStack var0, BlockPos var1, float var2, int var3) {
      Box var5 = new Box(var1);
      method166(var0, var5, var2, var3);
   }

   public static void method166(MatrixStack var0, Box var1, float var2, int var3) {
      if (method180(var1)) {
         var0.push();
         RenderSystem.lineWidth(var2);
         method167(var0, var1, var3);
         var0.pop();
      }
   }

   public static void method167(MatrixStack var0, Box var1, int var2) {
      double var11 = var1.minX;
      double var13 = var1.minY;
      double var15 = var1.minZ;
      double var17 = var1.maxX;
      double var19 = var1.maxY;
      double var21 = var1.maxZ;
      method168(var0, var11, var13, var15, var17, var19, var21, var2);
   }

   public static void method168(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      Helper10.HELPER112.setValue146(var0);
      Helper10.HELPER112.setValue152(var13);
      Helper11 var28 = Helper10.HELPER112.method151(var1, var3, var5, var7, var3, var11);
      Helper11 var30 = Helper10.HELPER112.method151(var7, var3, var5, var1, var3, var11);
      Helper10.HELPER112.execute148();
   }

   public static void method169(MatrixStack var0, BlockPos var1, float var2, int var3) {
      Box var5 = new Box(var1);
      method170(var0, var5, var2, var3);
   }

   public static void method170(MatrixStack var0, Box var1, float var2, int var3) {
      if (method180(var1)) {
         var0.push();
         RenderSystem.lineWidth(var2);
         method171(var0, var1, var3);
         var0.pop();
      }
   }

   public static void method171(MatrixStack var0, Box var1, int var2) {
      double var11 = var1.minX;
      double var13 = var1.minY;
      double var15 = var1.minZ;
      double var17 = var1.maxX;
      double var19 = var1.maxY;
      double var21 = var1.maxZ;
      method172(var0, var11, var13, var15, var17, var19, var21, var2);
   }

   public static void method172(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      Helper10.HELPER112.setValue146(var0);
      Helper10.HELPER112.setValue152(var13);
      double var36 = var7 - var1;
      double var38 = var9 - var3;
      double var40 = var11 - var5;
      if (var38 == 0.0) {
         Helper11 var59 = Helper10.HELPER112.method151(var1, var3, var5, var7, var3, var5);
         Helper11 var61 = Helper10.HELPER112.method151(var1, var3, var5, var1, var3, var11);
         Helper11 var63 = Helper10.HELPER112.method151(var7, var3, var11, var1, var3, var11);
         Helper11 var65 = Helper10.HELPER112.method151(var7, var3, var11, var7, var3, var5);
         Helper10.HELPER112.execute148();
      } else {
         double var24 = var36;
         double var28 = var38;
         double var32 = var40;
         VoxelShapes.cuboid(0.0, 0.0, 0.0, var24, var28, var32).forEachEdge((var6, var8, var10, var12, var14, var16) -> {
            Helper11 var18 = Helper10.HELPER112;
            double var34 = var6 + var1;
            double var38x = var8 + var3;
            double var42 = var10 + var5;
            double var46 = var12 + var1;
            double var50 = var14 + var3;
            double var54 = var16 + var5;
            Helper11 var33 = var18.method151(var34, var38x, var42, var46, var50, var54);
         });
         Helper10.HELPER112.execute148();
      }
   }

   public static void method173(MatrixStack var0, Vec3d var1, Vec3d var2, float var3, int var4) {
      double var14 = var1.x;
      double var16 = var1.y;
      double var18 = var1.z;
      double var20 = var2.x;
      double var22 = var2.y;
      double var24 = var2.z;
      method174(var0, var14, var16, var18, var20, var22, var24, var3, var4);
   }

   public static void method174(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14) {
      var0.push();
      RenderSystem.lineWidth(var13);
      method175(var0, var1, var3, var5, var7, var9, var11, var14);
      var0.pop();
   }

   public static void method175(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      var0.push();
      Helper10.HELPER112.setValue146(var0);
      Helper10.HELPER112.setValue152(var13);
      Helper11 var29 = Helper10.HELPER112.method151(var1, var3, var5, var7, var9, var11);
      Helper10.HELPER112.execute148();
      var0.pop();
   }

   public static void method176(String var0, Vec3d var1, int var2) {
      double var8 = var1.getX();
      double var10 = var1.getY();
      double var12 = var1.getZ();
      method178(var0, var8, var10, var12, var2);
   }

   public static void method177(String var0, Vec3d var1, float var2, int var3) {
      double var10 = var1.getX();
      double var12 = var1.getY();
      double var14 = var1.getZ();
      method179(var0, var10, var12, var14, var2, var3);
   }

   public static void method178(String var0, double var1, double var3, double var5, int var7) {
      double var22 = Math.sqrt(MINECRAFTCLIENT.gameRenderer.getCamera().getPos().squaredDistanceTo(var1, var3, var5));
      double var47 = Nametags.getNametagsModule1670().method137();
      double var14 = var22;
      double var49 = var47 * var14;
      float var24 = (float)(0.0017999999690800905 + var49);
      if (var22 <= 8.0) {
         var24 = 0.0245F;
      }

      float var18 = var24;
      method179(var0, var1, var3, var5, var18, var7);
   }

   public static void method179(String var0, double var1, double var3, double var5, float var7, int var8) {
      Camera var14 = MINECRAFTCLIENT.gameRenderer.getCamera();
      Vec3d var15 = var14.getPos();
      MatrixStack var22 = new MatrixStack();
      MatrixStack var16 = var22;
      MatrixStack var23 = var16;
      RotationAxis var36 = RotationAxis.POSITIVE_X;
      float var52 = var14.getPitch();
      Quaternionf var37 = var36.rotationDegrees(var52);
      var23.multiply(var37);
      MatrixStack var24 = var16;
      RotationAxis var38 = RotationAxis.POSITIVE_Y;
      float var55 = var14.getYaw() + 180.0F;
      Quaternionf var39 = var38.rotationDegrees(var55);
      var24.multiply(var39);
      MatrixStack var25 = var16;
      double var63 = var15.getX();
      double var42 = var1 - var63;
      double var71 = var15.getY();
      double var67 = var3 - var71;
      double var77 = var15.getZ();
      double var75 = var5 - var77;
      var25.translate(var42, var67, var75);
      MatrixStack var26 = var16;
      RotationAxis var44 = RotationAxis.POSITIVE_Y;
      float var57 = var14.getYaw();
      Quaternionf var45 = var44.rotationDegrees(var57);
      var26.multiply(var45);
      MatrixStack var27 = var16;
      RotationAxis var46 = RotationAxis.POSITIVE_X;
      float var59 = var14.getPitch();
      Quaternionf var47 = var46.rotationDegrees(var59);
      var27.multiply(var47);
      var16.scale(var7, var7, -1.0F);
      float var17 = MINECRAFTCLIENT.textRenderer.getWidth(var0) / 2.0F;
      MatrixStack var34 = var16;
      float var61 = var17;
      setValue154(() -> {
         RenderSystem.enableBlend();
         RenderSystem.defaultBlendFunc();
         GL11.glDepthFunc(519);
         if (Font.getFontModule796().isFlag84()) {
            CloseHelper var19 = HachimiclientHelper2.closeHelper1;
            double var38x = var61;
            var19.method440(var34, var0, var38x, 0.0, var8);
         } else {
            Immediate var16x = MINECRAFTCLIENT.getBufferBuilders().getEntityVertexConsumers();
            TextRendererAccessor var26x = (TextRendererAccessor)(Object)MINECRAFTCLIENT.textRenderer;
            int var42x = TextRenderer.tweakTransparency(var8);
            Matrix4f var48 = var34.peek().getPositionMatrix();
            Immediate var52x = var16x;
            TextLayerType var13 = TextLayerType.SEE_THROUGH;
            float var27x = var26x.hookDrawLayer(var0, var61, 0.0F, var42x, true, var48, var52x, var13, 0, 15728880);
            var16x.draw();
            TextRendererAccessor var31 = (TextRendererAccessor)(Object)MINECRAFTCLIENT.textRenderer;
            int var44x = TextRenderer.tweakTransparency(var8);
            Matrix4f var51 = var34.peek().getPositionMatrix();
            Immediate var53 = var16x;
            TextLayerType var54 = TextLayerType.SEE_THROUGH;
            float var32 = var31.hookDrawLayer(var0, var61, 0.0F, var44x, false, var51, var53, var54, 0, 15728880);
            var16x.draw();
         }

         GL11.glDepthFunc(515);
         RenderSystem.disableBlend();
      });
   }

   public static boolean method180(Box var0) {
      net.minecraft.client.render.Frustum frustum = ((WorldRendererAccessor)(Object)MINECRAFTCLIENT.worldRenderer).getFrustum();
      return frustum == null || frustum.isVisible(var0);
   }

   public static void method181(MatrixStack var0, double var1, double var3, double var5, double var7, int var9) {
      method184(var0, var1, var3, var5, var7, 0.0, var9);
   }

   public static void method182(MatrixStack var0, double var1, double var3, double var5, double var7, int var9, double var10) {
      double var28 = var1 - var10;
      double var46 = var3 - var10;
      double var112 = var10 * 2.0;
      double var96 = var7 + var112;
      method181(var0, var28, var46, var10, var96, var9);
      double var32 = var1 + var5;
      double var52 = var3 - var10;
      double var117 = var10 * 2.0;
      double var100 = var7 + var117;
      method181(var0, var32, var52, var10, var100, var9);
      double var37 = (float)var1;
      double var61 = (float)(var3 - var10 - 1.0);
      double var85 = (float)var5;
      double var105 = (float)var10;
      method181(var0, var37, var61, var85, var105, var9);
      double var42 = (float)var1;
      double var70 = (float)(var3 + var7 + 1.0);
      double var94 = (float)var5;
      double var110 = (float)var10;
      method181(var0, var42, var70, var94, var110, var9);
   }

   public static void method183(MatrixStack var0, double var1, double var3, double var5, double var7, int var9) {
      method185(var0, var1, var3, 0.0, var7, var9);
      double var25 = var1 + var5;
      method185(var0, var25, var3, 0.0, var7, var9);
      method185(var0, var1, var3, var5, 0.0, var9);
      double var39 = var3 + var7;
      method185(var0, var1, var39, var5, 0.0, var9);
   }

   public static void method184(MatrixStack var0, double var1, double var3, double var5, double var7, double var9, int var11) {
      double var15 = var1;
      double var152 = var5 + var15;
      double var101 = var3;
      double var154 = var7 + var101;
      Matrix4f var21 = var0.peek().getPositionMatrix();
      double var38 = var1;
      double var103 = var152;
      if (var38 < var103) {
         double var22 = var1;
         var1 = var152;
         var152 = var22;
      }

      double var47 = var3;
      double var105 = var154;
      if (var47 < var105) {
         double var156 = var3;
         var3 = var154;
         var154 = var156;
      }

      float var24 = Argb.getAlpha(var11) / 255.0F;
      float var25 = Argb.getRed(var11) / 255.0F;
      float var26 = Argb.getGreen(var11) / 255.0F;
      float var27 = Argb.getBlue(var11) / 255.0F;
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var73 = TESSELLATOR;
      DrawMode var92 = DrawMode.QUADS;
      VertexFormat var107 = VertexFormats.POSITION_COLOR;
      BufferBuilder var28 = var73.begin(var92, var107);
      BufferBuilder var75 = var28;
      Matrix4f var93 = var21;
      float var110 = (float)var1;
      float var124 = (float)var3;
      float var138 = (float)var9;
      VertexConsumer var76 = var75.vertex(var93, var110, var124, var138);
      float var94 = var25;
      float var111 = var26;
      float var125 = var27;
      float var139 = var24;
      VertexConsumer var77 = var76.color(var94, var111, var125, var139);
      BufferBuilder var78 = var28;
      Matrix4f var95 = var21;
      float var114 = (float)var1;
      float var128 = (float)var154;
      float var142 = (float)var9;
      VertexConsumer var79 = var78.vertex(var95, var114, var128, var142);
      float var96 = var25;
      float var115 = var26;
      float var129 = var27;
      float var143 = var24;
      VertexConsumer var80 = var79.color(var96, var115, var129, var143);
      BufferBuilder var81 = var28;
      Matrix4f var97 = var21;
      float var118 = (float)var152;
      float var132 = (float)var154;
      float var146 = (float)var9;
      VertexConsumer var82 = var81.vertex(var97, var118, var132, var146);
      float var98 = var25;
      float var119 = var26;
      float var133 = var27;
      float var147 = var24;
      VertexConsumer var83 = var82.color(var98, var119, var133, var147);
      BufferBuilder var84 = var28;
      Matrix4f var99 = var21;
      float var122 = (float)var152;
      float var136 = (float)var3;
      float var150 = (float)var9;
      VertexConsumer var85 = var84.vertex(var99, var122, var136, var150);
      float var100 = var25;
      float var123 = var26;
      float var137 = var27;
      float var151 = var24;
      VertexConsumer var86 = var85.color(var100, var123, var137, var151);
      BufferRenderer.drawWithGlobalProgram(var28.end());
      RenderSystem.disableBlend();
   }

   public static void method185(MatrixStack var0, double var1, double var3, double var5, double var7, int var9) {
      double var13 = var1;
      double var112 = var5 + var13;
      double var88 = var3;
      double var114 = var7 + var88;
      Matrix4f var18 = var0.peek().getPositionMatrix();
      double var35 = var1;
      double var90 = var112;
      if (var35 < var90) {
         double var19 = var1;
         var1 = var112;
         var112 = var19;
      }

      double var44 = var3;
      double var92 = var114;
      if (var44 < var92) {
         double var116 = var3;
         var3 = var114;
         var114 = var116;
      }

      float var21 = Argb.getAlpha(var9) / 255.0F;
      float var22 = Argb.getRed(var9) / 255.0F;
      float var23 = Argb.getGreen(var9) / 255.0F;
      float var24 = Argb.getBlue(var9) / 255.0F;
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var70 = TESSELLATOR;
      DrawMode var83 = DrawMode.DEBUG_LINES;
      VertexFormat var94 = VertexFormats.POSITION_COLOR;
      BufferBuilder var25 = var70.begin(var83, var94);
      BufferBuilder var72 = var25;
      Matrix4f var84 = var18;
      float var97 = (float)var1;
      float var103 = (float)var3;
      VertexConsumer var73 = var72.vertex(var84, var97, var103, 0.0F);
      float var85 = var22;
      float var98 = var23;
      float var104 = var24;
      float var109 = var21;
      VertexConsumer var74 = var73.color(var85, var98, var104, var109);
      BufferBuilder var75 = var25;
      Matrix4f var86 = var18;
      float var101 = (float)var112;
      float var107 = (float)var114;
      VertexConsumer var76 = var75.vertex(var86, var101, var107, 0.0F);
      float var87 = var22;
      float var102 = var23;
      float var108 = var24;
      float var111 = var21;
      VertexConsumer var77 = var76.color(var87, var102, var108, var111);
      BufferRenderer.drawWithGlobalProgram(var25.end());
      RenderSystem.disableBlend();
   }

   public static void method186(MatrixStack var0, double var1, double var3, double var5, double var7, int var9, int var10) {
      double var15 = var1;
      double var63 = var5 + var15;
      double var52 = var3;
      double var65 = var7 + var52;
      double var32 = var1;
      double var54 = var63;
      if (var32 < var54) {
         double var24 = var1;
         var1 = var63;
         var63 = var24;
      }

      double var41 = var3;
      double var56 = var65;
      if (var41 < var56) {
         double var67 = var3;
         var3 = var65;
         var65 = var67;
      }

      float var51 = (float)var1;
      float var60 = (float)var3;
      float var61 = (float)var63;
      float var62 = (float)var65;
      method188(var0, var51, var60, var61, var62, var10, var9, true);
   }

   public static void method187(DrawContext var0, float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      method188(var0.getMatrices(), var1, var2, var3, var4, var5, var6, var7);
   }

   public static void method188(MatrixStack var0, float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      float var13 = (var5 >> 24 & 0xFF) / 255.0F;
      float var14 = (var5 >> 16 & 0xFF) / 255.0F;
      float var15 = (var5 >> 8 & 0xFF) / 255.0F;
      float var16 = (var5 & 0xFF) / 255.0F;
      float var17 = (var6 >> 24 & 0xFF) / 255.0F;
      float var18 = (var6 >> 16 & 0xFF) / 255.0F;
      float var19 = (var6 >> 8 & 0xFF) / 255.0F;
      float var20 = (var6 & 0xFF) / 255.0F;
      Matrix4f var21 = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var64 = Tessellator.getInstance();
      DrawMode var114 = DrawMode.QUADS;
      VertexFormat var10 = VertexFormats.POSITION_COLOR;
      BufferBuilder var22 = var64.begin(var114, var10);
      if (var7) {
         BufferBuilder var81 = var22;
         Matrix4f var123 = var21;
         VertexConsumer var82 = var81.vertex(var123, var1, var2, 0.0F);
         float var124 = var14;
         float var140 = var15;
         float var155 = var16;
         float var170 = var13;
         VertexConsumer var83 = var82.color(var124, var140, var155, var170);
         BufferBuilder var84 = var22;
         Matrix4f var125 = var21;
         VertexConsumer var85 = var84.vertex(var125, var1, var4, 0.0F);
         float var126 = var14;
         float var142 = var15;
         float var157 = var16;
         float var172 = var13;
         VertexConsumer var86 = var85.color(var126, var142, var157, var172);
         BufferBuilder var87 = var22;
         Matrix4f var127 = var21;
         VertexConsumer var88 = var87.vertex(var127, var3, var4, 0.0F);
         float var128 = var18;
         float var144 = var19;
         float var159 = var20;
         float var174 = var17;
         VertexConsumer var89 = var88.color(var128, var144, var159, var174);
         BufferBuilder var90 = var22;
         Matrix4f var129 = var21;
         VertexConsumer var91 = var90.vertex(var129, var3, var2, 0.0F);
         float var130 = var18;
         float var146 = var19;
         float var161 = var20;
         float var176 = var17;
         VertexConsumer var92 = var91.color(var130, var146, var161, var176);
      } else {
         BufferBuilder var67 = var22;
         Matrix4f var115 = var21;
         VertexConsumer var68 = var67.vertex(var115, var3, var2, 0.0F);
         float var116 = var14;
         float var132 = var15;
         float var147 = var16;
         float var162 = var13;
         VertexConsumer var69 = var68.color(var116, var132, var147, var162);
         BufferBuilder var70 = var22;
         Matrix4f var117 = var21;
         VertexConsumer var71 = var70.vertex(var117, var1, var2, 0.0F);
         float var118 = var14;
         float var134 = var15;
         float var149 = var16;
         float var164 = var13;
         VertexConsumer var72 = var71.color(var118, var134, var149, var164);
         BufferBuilder var73 = var22;
         Matrix4f var119 = var21;
         VertexConsumer var74 = var73.vertex(var119, var1, var4, 0.0F);
         float var120 = var18;
         float var136 = var19;
         float var151 = var20;
         float var166 = var17;
         VertexConsumer var75 = var74.color(var120, var136, var151, var166);
         BufferBuilder var76 = var22;
         Matrix4f var121 = var21;
         VertexConsumer var77 = var76.vertex(var121, var3, var4, 0.0F);
         float var122 = var18;
         float var138 = var19;
         float var153 = var20;
         float var168 = var17;
         VertexConsumer var78 = var77.color(var122, var138, var153, var168);
      }

      BufferRenderer.drawWithGlobalProgram(var22.end());
      RenderSystem.disableBlend();
   }

   public static void method189(
      MatrixStack var0,
      Identifier var1,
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
      Matrix4f var20 = var0.peek().getPositionMatrix();
      RenderSystem.setShaderTexture(0, var1);
      RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
      RenderSystem.enableBlend();
      Tessellator var26 = Tessellator.getInstance();
      DrawMode var46 = DrawMode.QUADS;
      VertexFormat var17 = VertexFormats.POSITION_TEXTURE_COLOR;
      BufferBuilder var21 = var26.begin(var46, var17);
      BufferBuilder var28 = var21;
      Matrix4f var47 = var20;
      VertexConsumer var31 = var28.vertex(var47, var2, var4, var6).color(var11, var12, var13, var14).texture(var7, var9);
      BufferBuilder var32 = var21;
      Matrix4f var50 = var20;
      VertexConsumer var35 = var32.vertex(var50, var2, var5, var6).color(var11, var12, var13, var14).texture(var7, var10);
      BufferBuilder var36 = var21;
      Matrix4f var53 = var20;
      VertexConsumer var39 = var36.vertex(var53, var3, var5, var6).color(var11, var12, var13, var14).texture(var8, var10);
      BufferBuilder var40 = var21;
      Matrix4f var56 = var20;
      VertexConsumer var43 = var40.vertex(var56, var3, var4, var6).color(var11, var12, var13, var14).texture(var8, var9);
      BufferRenderer.drawWithGlobalProgram(var21.end());
      RenderSystem.disableBlend();
   }

   public static void method190(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Color var6) {
      double var16 = var1;
      double var18 = var2;
      double var21 = var3 + var1;
      double var24 = var4 + var2;
      double var26 = var5;
      method191(var0, var6, var16, var18, var21, var24, var26);
   }

   public static void method191(MatrixStack var0, Color var1, double var2, double var4, double var6, double var8, double var10) {
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      RenderSystem.enableBlend();
      Matrix4f var28 = var0.peek().getPositionMatrix();
      float var31 = var1.getRed() / 255.0F;
      float var35 = var1.getGreen() / 255.0F;
      float var39 = var1.getBlue() / 255.0F;
      float var43 = var1.getAlpha() / 255.0F;
      method192(var28, var31, var35, var39, var43, var2, var4, var6, var8, var10);
      RenderSystem.disableBlend();
   }

   public static void method192(
      Matrix4f var0, float var1, float var2, float var3, float var4, double var5, double var7, double var9, double var11, double var13
   ) {
      Tessellator var43 = Tessellator.getInstance();
      DrawMode var16 = DrawMode.TRIANGLE_FAN;
      VertexFormat var17 = VertexFormats.POSITION_COLOR;
      BufferBuilder var25 = var43.begin(var16, var17);
      double[][] var46 = new double[4][];
      double[] var191 = new double[3];
      double var224 = var9 - var13;
      var191[0] = var224;
      double var228 = var11 - var13;
      var191[1] = var228;
      var191[2] = var13;
      var46[0] = var191;
      double[] var193 = new double[3];
      double var234 = var9 - var13;
      var193[0] = var234;
      double var238 = var7 + var13;
      var193[1] = var238;
      var193[2] = var13;
      var46[1] = var193;
      double[] var195 = new double[3];
      double var244 = var5 + var13;
      var195[0] = var244;
      double var248 = var7 + var13;
      var195[1] = var248;
      var195[2] = var13;
      var46[2] = var195;
      double[] var197 = new double[3];
      double var254 = var5 + var13;
      var197[0] = var254;
      double var258 = var11 - var13;
      var197[1] = var258;
      var197[2] = var13;
      var46[3] = var197;
      double[][] var26 = var46;
      int var27 = 0;
      double[] var28 = var26[0];
      double var29 = var28[2];
      double var31 = 0.0;

      while (true) {
         float var33 = (float)Math.toRadians(var31);
         double var63 = Math.sin(var33);
         double var166 = var29;
         float var34 = (float)(var63 * var166);
         double var71 = Math.cos(var33);
         double var168 = var29;
         float var35 = (float)(var71 * var168);
         float var79 = (float)var28[0];
         float var148 = var34;
         float var36 = var79 + var148;
         float var84 = (float)var28[1];
         float var150 = var35;
         float var37 = var84 + var150;
         BufferBuilder var86 = var25;
         float var170 = var36;
         float var198 = var37;
         VertexConsumer var88 = var86.vertex(var0, var170, var198, 0.0F).color(var1, var2, var3, var4);
         var31 += 22.5;

         while (true) {
            double var93 = var31;
            double var207 = var27 * 90.0;
            double var176 = 90.0 + var207;
            if (var93 < var176) {
               break;
            }

            double var181 = var27 * 90.0;
            float var38 = (float)Math.toRadians(90.0 + var181);
            double var106 = Math.sin(var38);
            double var183 = var29;
            float var39 = (float)(var106 * var183);
            double var114 = Math.cos(var38);
            double var185 = var29;
            float var40 = (float)(var114 * var185);
            float var122 = (float)var28[0];
            float var154 = var39;
            float var41 = var122 + var154;
            float var127 = (float)var28[1];
            float var156 = var40;
            float var42 = var127 + var156;
            BufferBuilder var129 = var25;
            float var187 = var41;
            float var200 = var42;
            VertexConsumer var131 = var129.vertex(var0, var187, var200, 0.0F).color(var1, var2, var3, var4);
            if (++var27 >= 4) {
               BufferRenderer.drawWithGlobalProgram(var25.end());
               return;
            }

            double[][] var135 = var26;
            int var160 = var27;
            var28 = var135[var160];
            var29 = var28[2];
            var31 = var27 * 90.0;
         }
      }
   }

   public static void method193(double var0, double var2, double var4, double var6) {
      double var47 = Math.floor(var0);
      double var49 = Math.floor(var2);
      double var51 = Math.ceil(var4);
      double var53 = Math.ceil(var6);
      ScissorStackUnderflowHelper var37 = SCISSORSTACKUNDERFLOWHEL;
      int var39 = (int)var47;
      int var40 = (int)var49;
      double var15 = var51;
      double var19 = var47;
      int var43 = (int)(var15 - var19);
      double var17 = var53;
      double var21 = var49;
      int var46 = (int)(var17 - var21);
      ScreenRect var10 = new ScreenRect(var39, var40, var43, var46);
      setValue194(var37.push(var10));
   }

   public static void execute51() {
      setValue194(SCISSORSTACKUNDERFLOWHEL.pop());
   }

   private static void setValue194(ScreenRect var0) {
      if (var0 != null) {
         Window var10 = MINECRAFTCLIENT.getWindow();
         int var11 = var10.getFramebufferHeight();
         double var12 = var10.getScaleFactor();
         double var31 = var0.getLeft();
         double var4 = var12;
         double var14 = var31 * var4;
         double var36 = var11;
         double var58 = var0.getBottom();
         double var8 = var12;
         double var60 = var58 * var8;
         double var16 = var36 - var60;
         double var42 = var0.width();
         double var62 = var12;
         double var18 = var42 * var62;
         double var48 = var0.height();
         double var64 = var12;
         double var20 = var48 * var64;
         int var54 = (int)var14;
         int var55 = (int)var16;
         int var68 = (int)var18;
         int var67 = Math.max(0, var68);
         int var73 = (int)var20;
         int var70 = Math.max(0, var73);
         RenderSystem.enableScissor(var54, var55, var67, var70);
      } else {
         RenderSystem.disableScissor();
      }
   }

   public static void method195(DrawContext var0, String var1, float var2, float var3, int var4) {
      if (Font.getFontModule796().isFlag84()) {
         if (HachimiclientHelper2.closeHelper != null) {
            CloseHelper var17 = HachimiclientHelper2.closeHelper;
            MatrixStack var20 = var0.getMatrices();
            double var24 = var2;
            double var28 = var3;
            var17.method440(var20, var1, var24, var28, var4);
         } else {
            DrawContext var36 = var0;
            MinecraftClient var30 = MINECRAFTCLIENT;
            TextRenderer var38 = var30.textRenderer;
            String var31 = var1;
            float var32 = var2;
            int var39 = (int)var32;
            float var33 = var3;
            int var40 = (int)var33;
            int var34 = var4;
            boolean var35 = true;
            int var37 = var36.drawText(var38, var31, var39, var40, var34, var35);
         }
      } else {
         DrawContext var15 = var0;
         MinecraftClient var6 = MINECRAFTCLIENT;
         TextRenderer var18 = var6.textRenderer;
         String var7 = var1;
         float var8 = var2;
         int var22 = (int)var8;
         float var9 = var3;
         int var26 = (int)var9;
         int var10 = var4;
         boolean var11 = true;
         int var16 = var15.drawText(var18, var7, var22, var26, var10, var11);
      }
   }

   public static int method71(String var0) {
      if (Font.getFontModule796().isFlag84()) {
         if (HachimiclientHelper2.closeHelper != null) {
            return (int)HachimiclientHelper2.closeHelper.method450(var0);
         }

         MinecraftClient var12 = MINECRAFTCLIENT;
         TextRenderer var13 = var12.textRenderer;
         String var14 = var0;
         return var13.getWidth(var14);
      } else {
         MinecraftClient var8 = MINECRAFTCLIENT;
         TextRenderer var9 = var8.textRenderer;
         String var11 = var0;
         return var9.getWidth(var11);
      }
   }

   public static int method76() {
      if (Font.getFontModule796().isFlag84()) {
         if (HachimiclientHelper2.closeHelper != null) {
            return (int)HachimiclientHelper2.closeHelper.method137();
         }

         MinecraftClient var10 = MINECRAFTCLIENT;
         TextRenderer var11 = var10.textRenderer;
         Object var12 = Objects.requireNonNull(var11);
         return 9;
      } else {
         MinecraftClient var6 = MINECRAFTCLIENT;
         TextRenderer var7 = var6.textRenderer;
         Object var8 = Objects.requireNonNull(var7);
         return 9;
      }
   }

   public static void method196(MatrixStack var0, String var1, Vec3d var2, int var3) {
      double var9 = var2.getX();
      double var11 = var2.getY();
      double var13 = var2.getZ();
      method178(var1, var9, var11, var13, var3);
   }

   public static void method197(MatrixStack var0, String var1, double var2, double var4, double var6, int var8) {
      method178(var1, var2, var4, var6, var8);
   }

   public static void method198(MatrixStack var0, String var1, double var2, double var4, double var6, float var8, int var9) {
      method179(var1, var2, var4, var6, var8, var9);
   }

   static {
      ScissorStackUnderflowHelper var1 = new ScissorStackUnderflowHelper();
      SCISSORSTACKUNDERFLOWHEL = var1;
   }
}
