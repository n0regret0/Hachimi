package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.EndCrystalEntityRendererRenderEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class CrystalModel extends Toggle {
   private static CrystalModel crystalModelModule;
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/glow.png");
   Config<Boolean> config1;
   Config<Color> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<Float> config8;
   Config<Float> config9;

   public CrystalModel() {
      super("CrystalModel", "Renders the crystal model", COMBATMISCEnum.RENDER);
      Boolean var74 = false;
      BooleanConfig var35 = new BooleanConfig("Glow", "Draw bloom on crystals", var74);
      Config var22 = this.register(var35);
      this.config1 = var22;
      Color var77 = new Color(255, 255, 255, 100);
      ColorConfig var36 = new ColorConfig("Color", "Color of glow", var77, true, true, () -> this.config1.getValue());
      Config var24 = this.register(var36);
      this.config2 = var24;
      Float var81 = 0.0F;
      Float var98 = 1.0F;
      Float var108 = 10.0F;
      NumberConfig var37 = new NumberConfig<>("Spin", "The spin speed of crystals", var81, var98, var108);
      Config var26 = this.register(var37);
      this.config6 = var26;
      Boolean var85 = true;
      BooleanConfig var38 = new BooleanConfig("Bounce", "The crystal bounce", var85);
      Config var28 = this.register(var38);
      this.config7 = var28;
      Float var89 = 0.1F;
      Float var102 = 1.0F;
      Float var110 = 1.5F;
      NumberConfig var39 = new NumberConfig<>("Scale", "The scale of crystals", var89, var102, var110);
      Config var30 = this.register(var39);
      this.config8 = var30;
      Float var93 = -1.0F;
      Float var105 = 0.0F;
      Float var112 = 1.0F;
      NumberConfig var40 = new NumberConfig<>("Offset", "The offset of crystals", var93, var105, var112);
      Config var32 = this.register(var40);
      this.config9 = var32;
      crystalModelModule = this;
   }

   public static CrystalModel getCrystalModelModule1643() {
      return crystalModelModule;
   }

   @EventListener(priority = 1)
   public void onEndCrystalEntityRendererRenderEvent(EndCrystalEntityRendererRenderEvent var1) {
      float var69 = this.config6.getValue();
      var1.setValue358(var69);
      boolean var74 = this.config7.getValue();
      var1.setValue85(var74);
      float var79 = this.config8.getValue();
      var1.setValue364(var79);
      float var84 = this.config9.getValue();
      var1.setValue425(var84);
      if (this.config1.getValue() && MINECRAFTCLIENT.gameRenderer != null) {
         float var28;
         if (!var1.isFlag84()) {
            var28 = -1.2F;
         } else {
            EndCrystalEntity var65 = var1.endCrystalEntity;
            float var121 = var1.floatVal1;
            var28 = EndCrystalEntityRenderer.getYOffset(var65, var121);
         }

         float var29 = var28;
         float var86 = var1.method366();
         float var10 = var29 + var86;
         MatrixStack var11 = var1.matrixStack;
         Camera var12 = MINECRAFTCLIENT.gameRenderer.getCamera();
         Vec3d var13 = var12.getPos();
         var11.push();
         MatrixStack var39 = var11;
         Quaternionf var89 = MINECRAFTCLIENT.getEntityRenderDispatcher().getRotation();
         var39.multiply(var89);
         MatrixStack var40 = var11;
         RotationAxis var90 = RotationAxis.POSITIVE_X;
         float var122 = var12.getPitch();
         Quaternionf var91 = var90.rotationDegrees(var122);
         var40.multiply(var91);
         MatrixStack var41 = var11;
         RotationAxis var92 = RotationAxis.POSITIVE_Y;
         float var125 = var12.getYaw() + 180.0F;
         Quaternionf var93 = var92.rotationDegrees(var125);
         var41.multiply(var93);
         MatrixStack var42 = var11;
         double var96 = var1.endCrystalEntity.getX();
         double var143 = var13.getX();
         double var98 = var96 - var143;
         double var147 = var1.endCrystalEntity.getY();
         double var164 = var13.getY();
         double var149 = var147 - var164;
         double var168 = var1.endCrystalEntity.getZ();
         double var172 = var13.getZ();
         double var170 = var168 - var172;
         var42.translate(var98, var149, var170);
         float var14 = var1.method363();
         MatrixStack var45 = var11;
         float var100 = var14;
         float var126 = var14;
         float var151 = var14;
         var45.scale(var100, var126, var151);
         var11.scale(2.0F, 2.0F, 2.0F);
         MatrixStack var47 = var11;
         float var154 = var10 / 2.0F;
         float var129 = 1.5F + var154;
         var47.translate(0.0F, var129, 0.0F);
         MatrixStack var48 = var11;
         RotationAxis var103 = RotationAxis.POSITIVE_Y;
         float var131 = var12.getYaw();
         Quaternionf var104 = var103.rotationDegrees(var131);
         var48.multiply(var104);
         MatrixStack var49 = var11;
         RotationAxis var105 = RotationAxis.POSITIVE_X;
         float var133 = var12.getPitch();
         Quaternionf var106 = var105.rotationDegrees(var133);
         var49.multiply(var106);
         MatrixStack var50 = var11;
         Quaternionf var108 = RotationAxis.POSITIVE_Z.rotationDegrees(180.0F);
         var50.multiply(var108);
         RenderSystem.enableBlend();
         RenderSystem.disableDepthTest();
         Identifier var109 = IDENTIFIER;
         RenderSystem.setShaderTexture(0, var109);
         var11.translate(-2.5F, -2.5F, 0.0F);
         Color var15 = this.config2.getValue();
         float var60 = var15.getRed() / 255.0F;
         float var115 = var15.getGreen() / 255.0F;
         float var140 = var15.getBlue() / 255.0F;
         float var161 = var15.getAlpha() / 255.0F;
         RenderSystem.setShaderColor(var60, var115, var140, var161);
         Matrix4f var118 = var11.peek().getPositionMatrix();
         this.setValue1644(var118);
         RenderSystem.enableDepthTest();
         RenderSystem.disableBlend();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         var11.pop();
      }
   }

   private void setValue1644(Matrix4f var1) {
      RenderSystem.setShader(GameRenderer::getPositionTexProgram);
      Tessellator var8 = Tessellator.getInstance();
      DrawMode var3 = DrawMode.QUADS;
      VertexFormat var4 = VertexFormats.POSITION_TEXTURE;
      BufferBuilder var7 = var8.begin(var3, var4);
      VertexConsumer var12 = var7.vertex(var1, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F);
      VertexConsumer var15 = var7.vertex(var1, 0.0F, 5.0F, 0.0F).texture(0.0F, 1.0F);
      VertexConsumer var18 = var7.vertex(var1, 5.0F, 5.0F, 0.0F).texture(1.0F, 1.0F);
      VertexConsumer var21 = var7.vertex(var1, 5.0F, 0.0F, 0.0F).texture(1.0F, 0.0F);
      BufferRenderer.drawWithGlobalProgram(var7.end());
   }

   public boolean isFlag87() {
      return this.config7.getValue();
   }

   public float method137() {
      return this.config6.getValue();
   }

   public float method363() {
      return this.config8.getValue();
   }

   public float method366() {
      return this.config9.getValue();
   }
}
