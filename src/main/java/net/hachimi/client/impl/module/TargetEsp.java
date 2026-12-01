package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.GHOSTTAPEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper117;
import net.hachimi.client.util.Helper9;
import net.hachimi.client.util.SaturationOutOfRangeHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class TargetEsp extends Toggle {
   private static TargetEsp targetEspModule;
   Config<GHOSTTAPEEnum> config1;
   Config<Color> config2;
   Config<Boolean> config6;
   private long longVal;
   private int intVal;
   private long longVal7;
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/glow.png");

   public TargetEsp() {
      super("TargetEsp", "See targets through walls (Ghost/Tape/Jello/PVZ)", COMBATMISCEnum.RENDER);
      GHOSTTAPEEnum var54 = GHOSTTAPEEnum.JELLO;
      GHOSTTAPEEnum[] var62 = GHOSTTAPEEnum.values();
      EnumConfig var34 = new EnumConfig<>("Mode", "TargetESP render mode", var54, var62);
      Config var22 = this.register(var34);
      this.config1 = var22;
      Color var57 = new Color(0, 0, 0, 255);
      ColorConfig var35 = new ColorConfig("Color", "ESP color", var57, true, true, () -> {
         Object var4 = this.config1.getValue();
         GHOSTTAPEEnum var2 = GHOSTTAPEEnum.PVZ;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var24 = this.register(var35);
      this.config2 = var24;
      Boolean var61 = false;
      BooleanConfig var36 = new BooleanConfig("Shine", "Enables color shine", var61, () -> {
         Object var4 = this.config1.getValue();
         GHOSTTAPEEnum var2 = GHOSTTAPEEnum.TAPE;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            GHOSTTAPEEnum var10 = GHOSTTAPEEnum.JELLO;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var26 = this.register(var36);
      this.config6 = var26;
      this.longVal = 0L;
      this.intVal = 0;
      this.longVal7 = 0L;
      targetEspModule = this;
   }

   public static TargetEsp getTargetEspModule1778() {
      return targetEspModule;
   }

   @Override
   public void execute54() {
      long var2 = System.currentTimeMillis();
      this.longVal = var2;
      this.intVal = 0;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.gameRenderer != null && MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.getCameraEntity() != null) {
            Entity var12 = this.getEntity350();
            if (var12 != null) {
               if (var12.isAlive()) {
                  Box var13 = var12.getBoundingBox().expand(1.0, 1.0, 1.0);
                  Vec3d var14 = MINECRAFTCLIENT.getEntityRenderDispatcher().camera.getPos();
                  Vec3d var35 = Vec3d.ofCenter(var12.getBlockPos());
                  Vec3d var50 = var14;
                  if (!(var35.squaredDistanceTo(var50) > 1.6777216E7)) {
                     float var15 = var1.method137();
                     switch ((GHOSTTAPEEnum)this.config1.getValue()) {
                        case GHOST:
                           MatrixStack var54 = var1.getMatrixStack135();
                           Entity var60 = var12;
                           float var64 = var15;
                           this.method1637(var54, var60, var64);
                           break;
                        case TAPE:
                           MatrixStack var52 = var1.getMatrixStack135();
                           Entity var59 = var12;
                           float var63 = var15;
                           Color var69 = this.config2.getValue();
                           this.method1780(var52, var59, var63, var69);
                           break;
                        case JELLO:
                           MatrixStack var58 = var1.getMatrixStack135();
                           Entity var62 = var12;
                           float var66 = var15;
                           Color var73 = this.config2.getValue();
                           this.method1779(var58, var62, var66, var73);
                           break;
                        case PVZ:
                           MatrixStack var56 = var1.getMatrixStack135();
                           Entity var61 = var12;
                           float var65 = var15;
                           this.method1781(var56, var61, var65);
                     }
                  }
               }
            }
         }
      }
   }

   private void method1779(MatrixStack var1, Entity var2, float var3, Color var4) {
      long var5 = System.currentTimeMillis();
      long var156 = this.longVal;
      double var12 = (var5 - var156) / 300.0;
      double var14 = method1782(var12 - 0.45);
      double var16 = method1782(var12);
      double var64 = var2.prevX;
      double var163 = var2.getX();
      double var231 = var2.prevX;
      double var165 = var163 - var231;
      double var234 = var3;
      double var167 = var165 * var234;
      double var18 = var64 + var167;
      double var69 = var2.prevY;
      double var170 = var2.getY();
      double var237 = var2.prevY;
      double var172 = var170 - var237;
      double var240 = var3;
      double var174 = var172 * var240;
      double var20 = var69 + var174;
      double var74 = var2.prevZ;
      double var177 = var2.getZ();
      double var243 = var2.prevZ;
      double var179 = var177 - var243;
      double var246 = var3;
      double var181 = var179 * var246;
      double var22 = var74 + var181;
      Vec3d var24 = MINECRAFTCLIENT.getEntityRenderDispatcher().camera.getPos();
      double var82 = var18;
      double var184 = var24.getX();
      double var25 = var82 - var184;
      double var86 = var20;
      double var187 = var24.getY();
      double var27 = var86 - var187;
      double var90 = var22;
      double var190 = var24.getZ();
      double var29 = var90 - var190;
      Box var31 = var2.getBoundingBox();
      double var97 = var31.maxX;
      double var193 = var31.minX;
      double var99 = var97 - var193;
      double var196 = var31.maxZ;
      double var249 = var31.minZ;
      double var198 = var196 - var249;
      double var32 = (var99 + var198) * 0.5;
      double var105 = var27;
      double var202 = var16;
      double var253 = var2.getHeight();
      double var204 = var202 * var253;
      double var34 = var105 + var204;
      double var109 = var27;
      double var206 = var14;
      double var257 = var2.getHeight();
      double var208 = var206 * var257;
      double var36 = var109 + var208;
      int var38 = var4.getRGB();
      int var39 = SaturationOutOfRangeHelper.method1994(var4, 0).getRGB();
      var1.push();
      RenderSystem.enableBlend();
      RenderSystem.disableCull();
      RenderSystem.disableDepthTest();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var120 = Tessellator.getInstance();
      DrawMode var150 = DrawMode.TRIANGLE_STRIP;
      VertexFormat var210 = VertexFormats.POSITION_COLOR;
      BufferBuilder var40 = var120.begin(var150, var210);
      Matrix4f var41 = var1.peek().getPositionMatrix();

      for (int var42 = 0; var42 <= 30; var42++) {
         double var43 = var42 * 0.20943951023931953;
         double var132 = var25;
         double var215 = Math.cos(var43);
         double var259 = var32;
         double var217 = var215 * var259;
         float var45 = (float)(var132 + var217);
         double var137 = var29;
         double var221 = Math.sin(var43);
         double var261 = var32;
         double var223 = var221 * var261;
         float var46 = (float)(var137 + var223);
         BufferBuilder var142 = var40;
         Matrix4f var152 = var41;
         float var225 = var45;
         float var227 = (float)var34;
         float var263 = var46;
         VertexConsumer var143 = var142.vertex(var152, var225, var227, var263);
         int var153 = var38;
         VertexConsumer var144 = var143.color(var153);
         BufferBuilder var145 = var40;
         Matrix4f var154 = var41;
         float var226 = var45;
         float var230 = (float)var36;
         float var264 = var46;
         VertexConsumer var146 = var145.vertex(var154, var226, var230, var264);
         int var155 = var39;
         VertexConsumer var147 = var146.color(var155);
      }

      Helper117.setValue2005(var40);
      RenderSystem.enableCull();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
      var1.pop();
   }

   private void method1780(MatrixStack var1, Entity var2, float var3, Color var4) {
      long var5 = System.currentTimeMillis();
      long var193 = this.longVal;
      double var14 = (var5 - var193) / 5.0;
      double var52 = var2.prevX;
      double var198 = var2.getX();
      double var301 = var2.prevX;
      double var200 = var198 - var301;
      double var304 = var3;
      double var202 = var200 * var304;
      double var16 = var52 + var202;
      double var57 = var2.prevY;
      double var205 = var2.getY();
      double var307 = var2.prevY;
      double var207 = var205 - var307;
      double var310 = var3;
      double var209 = var207 * var310;
      double var18 = var57 + var209;
      double var62 = var2.prevZ;
      double var212 = var2.getZ();
      double var313 = var2.prevZ;
      double var214 = var212 - var313;
      double var316 = var3;
      double var216 = var214 * var316;
      double var20 = var62 + var216;
      double var22 = var2.getHeight();
      Vec3d var24 = MINECRAFTCLIENT.getEntityRenderDispatcher().camera.getPos();
      double var74 = var16;
      double var219 = var24.getX();
      double var25 = var74 - var219;
      double var78 = var18;
      double var222 = var24.getY();
      double var80 = var78 - var222;
      double var224 = var22;
      double var27 = var80 + var224;
      double var84 = var20;
      double var227 = var24.getZ();
      double var29 = var84 - var227;
      ArrayList[] var31 = new ArrayList[3];

      for (int var32 = 0; var32 < 3; var32++) {
         ArrayList[] var92 = var31;
         int var158 = var32;
         ArrayList var229 = new ArrayList();
         var92[var158] = var229;
      }

      double var344 = var22;

      for (int var33 = 0; var33 <= 361; var33++) {
         for (int var34 = 0; var34 < 3; var34++) {
            int var99 = var33;
            int var162 = var34 * 120;
            int var35 = (var99 + var162) % 360;
            double var102 = var25;
            double var238 = Math.cos(Math.toRadians(var35)) * 0.5;
            double var36 = var102 + var238;
            double var106 = var27;
            double var240 = var344;
            double var39 = var106 - var240;
            double var110 = var29;
            double var249 = Math.sin(Math.toRadians(var35)) * 0.5;
            double var42 = var110 + var249;
            ArrayList[] var114 = var31;
            int var164 = var34;
            ArrayList var115 = var114[var164];
            double var279 = var36;
            double var10 = var39;
            double var12 = var42;
            Vec3d var165 = new Vec3d(var279, var10, var12);
            boolean var116 = var115.add(var165);
         }

         var344 -= 0.004;
      }

      var1.push();
      RenderSystem.enableBlend();
      RenderSystem.disableCull();
      RenderSystem.disableDepthTest();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Matrix4f var346 = var1.peek().getPositionMatrix();

      for (byte var347 = 0; var347 < 3; var347 += 1) {
         ArrayList[] var128 = var31;
         byte var167 = var347;
         ArrayList var348 = var128[var167];
         Tessellator var130 = Tessellator.getInstance();
         DrawMode var168 = DrawMode.TRIANGLE_STRIP;
         VertexFormat var253 = VertexFormats.POSITION_COLOR;
         BufferBuilder var349 = var130.begin(var168, var253);
         int var38 = 0;

         while (true) {
            int var133 = var38;
            int var171 = var348.size() - 1;
            if (var133 >= var171) {
               Helper117.setValue2005(var349);
               break;
            }

            float var173 = var38;
            float var259 = (float)(var14 % 360.0);
            float var176 = (var173 + var259) % 360.0F / 60.0F;
            float var177 = 1.0F - var176;
            Color var41 = method1783(var4, var177);
            ArrayList var139 = var348;
            int var178 = var38;
            Vec3d var351 = (Vec3d)var139.get(var178);
            ArrayList var142 = var348;
            int var180 = var38 + 1;
            Vec3d var44 = (Vec3d)var142.get(var180);
            BufferBuilder var145 = var349;
            Matrix4f var181 = var346;
            float var266 = (float)var351.x;
            float var286 = (float)(var351.y + 0.1);
            float var327 = (float)var351.z;
            VertexConsumer var146 = var145.vertex(var181, var266, var286, var327);
            int var183 = var41.getRGB();
            VertexConsumer var147 = var146.color(var183);
            BufferBuilder var148 = var349;
            Matrix4f var184 = var346;
            float var270 = (float)var351.x;
            float var290 = (float)var351.y;
            float var331 = (float)var351.z;
            VertexConsumer var149 = var148.vertex(var184, var270, var290, var331);
            int var186 = var41.getRGB();
            VertexConsumer var150 = var149.color(var186);
            BufferBuilder var151 = var349;
            Matrix4f var187 = var346;
            float var274 = (float)var44.x;
            float var296 = (float)(var44.y + 0.1);
            float var335 = (float)var44.z;
            VertexConsumer var152 = var151.vertex(var187, var274, var296, var335);
            int var189 = var41.getRGB();
            VertexConsumer var153 = var152.color(var189);
            BufferBuilder var154 = var349;
            Matrix4f var190 = var346;
            float var278 = (float)var44.x;
            float var300 = (float)var44.y;
            float var339 = (float)var44.z;
            VertexConsumer var155 = var154.vertex(var190, var278, var300, var339);
            int var192 = var41.getRGB();
            VertexConsumer var156 = var155.color(var192);
            var38++;
         }
      }

      RenderSystem.enableCull();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
      var1.pop();
   }

   private void method1637(MatrixStack var1, Entity var2, float var3) {
      Color var11 = this.config2.getValue();
      Vec3d var12 = MINECRAFTCLIENT.getEntityRenderDispatcher().camera.getPos();
      float var13 = MINECRAFTCLIENT.gameRenderer.getCamera().getYaw();
      float var14 = MINECRAFTCLIENT.gameRenderer.getCamera().getPitch();
      double var56 = var2.prevX;
      double var206 = var2.getX();
      double var271 = var3;
      double var58 = Helper9.method131(var56, var206, var271);
      double var209 = var12.getX();
      double var15 = var58 - var209;
      double var63 = var2.prevY;
      double var212 = var2.getY();
      double var274 = var3;
      double var65 = Helper9.method131(var63, var212, var274);
      double var215 = var12.getY();
      double var17 = var65 - var215;
      double var70 = var2.prevZ;
      double var218 = var2.getZ();
      double var277 = var3;
      double var72 = Helper9.method131(var70, var218, var277);
      double var221 = var12.getZ();
      double var19 = var72 - var221;
      long var76 = System.currentTimeMillis();
      long var224 = this.longVal;
      float var21 = (float)((var76 - var224) / 50.0);
      var1.push();
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableDepthTest();
      Identifier var5 = IDENTIFIER;
      RenderSystem.setShaderTexture(0, var5);
      RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);

      for (int var22 = 0; var22 < 3; var22++) {
         for (int var23 = 0; var23 <= 14; var23++) {
            float var95 = var23 / 1.5F;
            float var172 = var21;
            float var97 = (var95 + var172) * 8.0F;
            float var176 = var22 * 120;
            double var24 = Math.toRadians((var97 + var176) % 2880.0);
            float var106 = var21 * 2.5F;
            int var178 = var23;
            int var232 = var22 + 1;
            float var180 = var178 * var232;
            double var26 = Math.sin(Math.toRadians(var106 + var180) * 3.0) / 1.8;
            float var28 = var23 / 14.0F;
            Color var121 = var11;
            float var237 = var28;
            int var184 = (int)(180.0F * var237);
            int var29 = SaturationOutOfRangeHelper.method1994(var121, var184).getRGB();
            float var185 = var28;
            float var30 = Math.max(0.24F * var185, 0.2F);
            double var127 = var15;
            double var240 = Math.cos(var24);
            double var281 = var2.getWidth();
            double var242 = var240 * var281;
            double var31 = var127 + var242;
            double var133 = var17 + 1.0;
            double var246 = var26;
            double var33 = var133 + var246;
            double var137 = var19;
            double var250 = Math.sin(var24);
            double var285 = var2.getWidth();
            double var252 = var250 * var285;
            double var35 = var137 + var252;
            var1.push();
            double var187 = var31;
            double var265 = var33;
            double var9 = var35;
            var1.translate(var187, var265, var9);
            RotationAxis var189 = RotationAxis.POSITIVE_Y;
            float var254 = var13;
            Quaternionf var190 = var189.rotationDegrees(var254);
            var1.multiply(var190);
            RotationAxis var191 = RotationAxis.POSITIVE_X;
            float var255 = var14;
            Quaternionf var192 = var191.rotationDegrees(var255);
            var1.multiply(var192);
            Matrix4f var37 = var1.peek().getPositionMatrix();
            Tessellator var149 = Tessellator.getInstance();
            DrawMode var193 = DrawMode.QUADS;
            VertexFormat var256 = VertexFormats.POSITION_TEXTURE_COLOR;
            BufferBuilder var39 = var149.begin(var193, var256);
            BufferBuilder var151 = var39;
            Matrix4f var194 = var37;
            float var257 = var30;
            float var267 = var30;
            VertexConsumer var153 = var151.vertex(var194, var257, var267, 0.0F).texture(0.0F, 1.0F);
            int var196 = var29;
            VertexConsumer var154 = var153.color(var196);
            BufferBuilder var155 = var39;
            Matrix4f var197 = var37;
            float var259 = var30;
            float var268 = var30;
            VertexConsumer var157 = var155.vertex(var197, var259, var268, 0.0F).texture(1.0F, 1.0F);
            int var199 = var29;
            VertexConsumer var158 = var157.color(var199);
            BufferBuilder var159 = var39;
            Matrix4f var200 = var37;
            float var261 = var30;
            float var269 = var30;
            VertexConsumer var161 = var159.vertex(var200, var261, var269, 0.0F).texture(1.0F, 0.0F);
            int var202 = var29;
            VertexConsumer var162 = var161.color(var202);
            BufferBuilder var163 = var39;
            Matrix4f var203 = var37;
            float var263 = var30;
            float var270 = var30;
            VertexConsumer var165 = var163.vertex(var203, var263, var270, 0.0F).texture(0.0F, 0.0F);
            int var205 = var29;
            VertexConsumer var166 = var165.color(var205);
            Helper117.setValue2005(var39);
            var1.pop();
         }
      }

      RenderSystem.enableDepthTest();
      RenderSystem.disableBlend();
      var1.pop();
   }

   private void method1781(MatrixStack var1, Entity var2, float var3) {
      long var13 = System.currentTimeMillis();
      long var29 = var13;
      long var126 = this.longVal7;
      if (var29 - var126 > 30L) {
         int var99 = (this.intVal + 1) % 30;
         this.intVal = var99;
         long var100 = var13;
         this.longVal7 = var100;
      }

      String var106 = "textures/wtf/frame_" + (this.intVal + 1) + ".png";
      Identifier var15 = Identifier.of("hachimiclient", var106);
      Vec3d var16 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
      float var17 = MINECRAFTCLIENT.gameRenderer.getCamera().getYaw();
      float var18 = MINECRAFTCLIENT.gameRenderer.getCamera().getPitch();
      Box var19 = var2.getBoundingBox();
      double var54 = var2.prevX;
      double var135 = var2.getX();
      double var170 = var3;
      double var20 = Helper9.method131(var54, var135, var170);
      double var61 = var19.getLengthY() / 2.0;
      double var140 = var2.prevY;
      double var173 = var2.getY();
      double var188 = var3;
      double var142 = Helper9.method131(var140, var173, var188);
      double var22 = var61 + var142;
      double var66 = var2.prevZ;
      double var145 = var2.getZ();
      double var176 = var3;
      double var24 = Helper9.method131(var66, var145, var176);
      var1.push();
      RenderSystem.disableDepthTest();
      Identifier var107 = var15;
      RenderSystem.setShaderTexture(0, var107);
      RenderSystem.setShader(GameRenderer::getPositionTexProgram);
      double var108 = var20;
      double var159 = var16.getX();
      double var110 = var108 - var159;
      double var161 = var22;
      double var182 = var16.getY();
      double var163 = var161 - var182;
      double var184 = var24;
      double var190 = var16.getZ();
      double var186 = var184 - var190;
      var1.translate(var110, var163, var186);
      RotationAxis var112 = RotationAxis.POSITIVE_Y;
      float var147 = var17;
      Quaternionf var113 = var112.rotationDegrees(var147);
      var1.multiply(var113);
      RotationAxis var114 = RotationAxis.POSITIVE_X;
      float var148 = var18;
      Quaternionf var115 = var114.rotationDegrees(var148);
      var1.multiply(var115);
      var1.scale(-0.1F, -0.1F, 1.0F);
      Matrix4f var26 = var1.peek().getPositionMatrix();
      Tessellator var81 = Tessellator.getInstance();
      DrawMode var117 = DrawMode.QUADS;
      VertexFormat var150 = VertexFormats.POSITION_TEXTURE;
      BufferBuilder var28 = var81.begin(var117, var150);
      BufferBuilder var83 = var28;
      Matrix4f var118 = var26;
      VertexConsumer var85 = var83.vertex(var118, -10.0F, -10.0F, 0.0F).texture(0.0F, 0.0F);
      BufferBuilder var86 = var28;
      Matrix4f var120 = var26;
      VertexConsumer var88 = var86.vertex(var120, -10.0F, 10.0F, 0.0F).texture(0.0F, 1.0F);
      BufferBuilder var89 = var28;
      Matrix4f var122 = var26;
      VertexConsumer var91 = var89.vertex(var122, 10.0F, 10.0F, 0.0F).texture(1.0F, 1.0F);
      BufferBuilder var92 = var28;
      Matrix4f var124 = var26;
      VertexConsumer var94 = var92.vertex(var124, 10.0F, -10.0F, 0.0F).texture(1.0F, 0.0F);
      Helper117.setValue2005(var28);
      RenderSystem.enableDepthTest();
      var1.pop();
   }

   private Entity getEntity350() {
      Entity var2 = null;
      AutoCrystal var3 = AutoCrystal.getAutoCrystalModule1001();
      if (var3 != null && var3.isFlag84()) {
         var2 = var3.getEntity384();
      }

      if (var2 == null) {
         PistonCrystal var4 = PistonCrystal.getPistonCrystalModule1199();
         if (var4 != null && var4.isFlag84()) {
            var2 = var4.getEntity350();
         }
      }

      if (var2 == null) {
         Aura var33 = Aura.getAuraModule982();
         if (var33 != null && var33.isFlag84()) {
            var2 = var33.getEntity384();
         }
      }

      if (var2 == null) {
         AutoMine var34 = AutoMine.getAutoMineModule1127();
         if (var34 != null && var34.isFlag84()) {
            var2 = var34.getEntity350();
         }
      }

      return var2;
   }

   private static double method1782(double var0) {
      double var12 = Math.sin(var0);
      return Math.abs(1.0 + var12) / 2.0;
   }

   private static Color method1783(Color var0, float var1) {
      int var13 = (int)(var1 * 255.0F);
      int var10 = Math.max(0, var13);
      int var11 = Math.min(255, var10);
      return SaturationOutOfRangeHelper.method1994(var0, var11);
   }
}
