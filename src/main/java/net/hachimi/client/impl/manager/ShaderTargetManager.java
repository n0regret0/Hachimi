package net.hachimi.client.impl.manager;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.function.Function;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.api.Interface8;
import net.hachimi.client.api.OverwriteBufferInterface;
import net.hachimi.client.api.enums.SolidColorGradientFadeEnum;
import net.hachimi.client.impl.module.Skybox;
import net.hachimi.client.mixin.RenderLayer_MultiPhaseAccessor;
import net.hachimi.client.mixin.RenderLayer_MultiPhaseParametersAccessor;
import net.hachimi.client.util.ApplyHelper;
import net.hachimi.client.util.Helper24;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.RenderLayer.MultiPhase;
import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import net.minecraft.client.render.RenderLayer.OutlineMode;
import net.minecraft.client.render.RenderLayer.MultiPhaseParameters.Builder;
import net.minecraft.client.render.RenderPhase.Cull;
import net.minecraft.client.render.RenderPhase.DepthTest;
import net.minecraft.client.render.RenderPhase.ShaderProgram;
import net.minecraft.client.render.RenderPhase.Target;
import net.minecraft.client.render.RenderPhase.TextureBase;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;

public class ShaderTargetManager implements Interface30 {
   private static final long LONGVAL = System.currentTimeMillis();
   private final OutlineVertexConsumerProvider outlineVertexConsumerPro;
   private final Function<TextureBase, RenderLayer> function;
   private final Target renderPhase_Target;
   private Helper24 helper24;
   private Helper24 helper241;
   public float floatVal;
   public Interface6 interface6;
   public Interface6 interface62;
   public Interface6 interface63;
   public Interface6 interface64;
   public Interface6 interface65;
   public Interface6 interface66;
   public Interface6 interface67;
   public Interface6 interface68;
   public Interface6 interface69;
   public Interface6 interface610;
   public Interface6 interface611;
   public Interface6 interface612;
   public Interface6 interface613;
   public Interface6 interface614;
   public Interface6 interface615;
   public Interface6 interface616;
   public Interface6 interface617;
   public Interface6 interface618;
   public Interface6 interface619;
   public Interface6 interface620;
   public Interface6 interface621;
   public Interface6 interface622;

   public ShaderTargetManager() {
      BufferAllocator var3 = new BufferAllocator(256);
      Immediate var15 = VertexConsumerProvider.immediate(var3);
      OutlineVertexConsumerProvider var2 = new OutlineVertexConsumerProvider(var15);
      this.outlineVertexConsumerPro = var2;
      this.floatVal = 0.0F;
      Target var10 = new Target("shader_target", () -> {}, () -> {});
      this.renderPhase_Target = var10;
      Function var12 = this.method336(var1 -> {
         VertexFormat var10x = VertexFormats.POSITION_TEXTURE_COLOR;
         DrawMode var11 = DrawMode.QUADS;
         Builder var6 = MultiPhaseParameters.builder();
         ShaderProgram var7 = RenderPhase.OUTLINE_PROGRAM;
         Builder var12x = var6.program(var7);
         Cull var18 = RenderPhase.DISABLE_CULLING;
         Builder var14 = var12x.cull(var18).texture(var1);
         DepthTest var20 = RenderPhase.ALWAYS_DEPTH_TEST;
         Builder var15x = var14.depthTest(var20);
         Target var22 = this.renderPhase_Target;
         Builder var16 = var15x.target(var22);
         OutlineMode var23 = OutlineMode.IS_OUTLINE;
         MultiPhaseParameters var17 = var16.build(var23);
         return RenderLayer.of("hachimi_overlay", var10x, var11, 1536, var17);
      });
      this.function = var12;
   }

   public void execute51() {
      if (this.helper24 == null && MINECRAFTCLIENT.getFramebuffer() != null) {
         int var55 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
         int var63 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
         Helper24 var2 = new Helper24(var55, var63);
         this.helper24 = var2;
      }

      if (this.helper241 == null && MINECRAFTCLIENT.getFramebuffer() != null) {
         int var58 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
         int var66 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
         Helper24 var29 = new Helper24(var58, var66);
         this.helper241 = var29;
      }

      if (this.interface6 == null) {
         Interface6 var32 = method318("outline");
         this.interface6 = var32;
         Interface6 var34 = this.interface6;
         this.interface62 = var34;
         Interface6 var36 = this.interface6;
         this.interface63 = var36;
         Interface6 var38 = this.interface6;
         this.interface64 = var38;
         Interface6 var40 = this.interface6;
         this.interface65 = var40;
         Interface6 var42 = this.interface6;
         this.interface66 = var42;
         Interface6 var44 = this.interface6;
         this.interface67 = var44;
      }

      if (this.interface68 == null) {
         Interface6 var47 = method318("menu");
         this.interface68 = var47;
      }

      if (this.interface69 == null) {
         Interface6 var50 = method318("blur");
         this.interface69 = var50;
      }
   }

   public void execute52() {
      if (MINECRAFTCLIENT.getFramebuffer() != null) {
         if (this.helper241 == null) {
            int var22 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
            int var24 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
            Helper24 var2 = new Helper24(var22, var24);
            this.helper241 = var2;
         }

         Skybox var5 = Skybox.getSkyboxModule1775();
         if (var5 != null && var5.isFlag84()) {
            SolidColorGradientFadeEnum var6 = var5.method1776();
            if (var6 != null) {
               SolidColorGradientFadeEnum var20 = var6;
               Interface6 var19 = this.method320(var20);
            }
         }
      }
   }

   public void execute53() {
      if (MINECRAFTCLIENT.getFramebuffer() == null) {
         return;
      }
      if (this.helper24 != null) {
         this.helper24.delete();
      }
      if (this.helper241 != null) {
         this.helper241.delete();
      }
      int var41 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
      int var49 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
      Helper24 var2 = new Helper24(var41, var49);
      this.helper24 = var2;
      int var44 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
      int var52 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
      Helper24 var15 = new Helper24(var44, var52);
      this.helper241 = var15;
      Interface6 var18 = method318("outline");
      this.interface6 = var18;
      Interface6 var20 = this.interface6;
      this.interface62 = var20;
      Interface6 var22 = this.interface6;
      this.interface63 = var22;
      Interface6 var24 = this.interface6;
      this.interface64 = var24;
      Interface6 var26 = this.interface6;
      this.interface65 = var26;
      Interface6 var28 = this.interface6;
      this.interface66 = var28;
      Interface6 var30 = this.interface6;
      this.interface67 = var30;
      Interface6 var33 = method318("menu");
      this.interface68 = var33;
      Interface6 var36 = method318("blur");
      this.interface69 = var36;
   }

   private static Interface6 method318(String var0) {
      Interface8 var1 = Interface8.getInterface8317();
      String var9 = "shaders/post/" + var0 + ".json";
      Identifier var7 = Identifier.of("hachimiclient", var9);
      return var1.method283(var7);
   }

   private void method319(Helper24 var1, int var2, int var3) {
      if (var1 == null || var2 <= 0 || var3 <= 0) {
         return;
      }
      if (var1.textureWidth == var2) {
         if (var1.textureHeight != var3) {
            Helper24 var11 = var1;
            int var13 = var2;
            int var6 = var3;
            boolean var7 = false;
            var11.resize(var13, var6, var7);
         }
      } else {
         Helper24 var16 = var1;
         int var17 = var2;
         int var14 = var3;
         boolean var15 = false;
         var16.resize(var17, var14, var15);
      }
   }

   public boolean isFlag84() {
      if (this.helper24 != null) {
         if (this.helper241 != null) {
            return false;
         }

         MinecraftClient var9 = MINECRAFTCLIENT;
         Framebuffer var10 = var9.getFramebuffer();
         if (var10 == null) {
            return true;
         }
      } else {
         MinecraftClient var30 = MINECRAFTCLIENT;
         Framebuffer var31 = var30.getFramebuffer();
         if (var31 == null) {
            return true;
         }
      }

      if (this.helper24 == null) {
         int var21 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
         int var26 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
         Helper24 var2 = new Helper24(var21, var26);
         this.helper24 = var2;
      }

      if (this.helper241 == null) {
         int var24 = MINECRAFTCLIENT.getFramebuffer().textureWidth;
         int var29 = MINECRAFTCLIENT.getFramebuffer().textureHeight;
         Helper24 var19 = new Helper24(var24, var29);
         this.helper241 = var19;
      }

      return false;
   }

   public void setValue154(Runnable var1) {
      Skybox var7 = Skybox.getSkyboxModule1775();
      if (var7 != null && var7.isFlag84() && !this.isFlag84()) {
         SolidColorGradientFadeEnum var8 = var7.method1776();
         if (var8 == null) {
            var8 = SolidColorGradientFadeEnum.CosmicHorizon;
         }

         RenderSystem.assertOnRenderThreadOrInit();
         Framebuffer var9 = MinecraftClient.getInstance().getFramebuffer();
         float var100 = var7.method366();
         float var66 = Math.min(1.0F, var100);
         float var10 = Math.max(0.25F, var66);
         float var69 = var9.textureWidth;
         float var101 = var10;
         int var71 = Math.round(var69 * var101);
         int var11 = Math.max(1, var71);
         float var74 = var9.textureHeight;
         float var102 = var10;
         int var76 = Math.round(var74 * var102);
         int var12 = Math.max(1, var76);
         Helper24 var78 = this.helper241;
         int var103 = var11;
         int var5 = var12;
         this.method319(var78, var103, var5);
         int var81 = this.helper241.fbo;
         GlStateManager._glBindFramebuffer(36009, var81);
         this.helper241.setClearColor(1.0F, 1.0F, 1.0F, 1.0F);
         this.helper241.beginWrite(true);
         this.helper241.clear(false);
         this.helper241.endWrite();
         this.helper241.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         int var87 = var9.fbo;
         GlStateManager._glBindFramebuffer(36009, var87);
         var9.beginWrite(false);
         SolidColorGradientFadeEnum var89 = var8;
         Interface6 var13 = this.method320(var89);
         if (var13 == null) {
            SolidColorGradientFadeEnum var90 = SolidColorGradientFadeEnum.CosmicHorizon;
            var13 = this.method320(var90);
         }

         if (var13 != null) {
            PostEffectProcessor var14 = var13.getPostEffectProcessor259();
            if (var14 != null) {
               OverwriteBufferInterface var57 = (OverwriteBufferInterface)var14;
               Helper24 var108 = this.helper241;
               var57.overwriteBuffer("bufIn", var108);
               Framebuffer var15 = var14.getSecondaryTarget("bufOut");
               if (var15 != null) {
                  SolidColorGradientFadeEnum var95 = var8;
                  Interface6 var110 = var13;
                  Skybox var117 = var7;
                  this.method321(var95, var110, var117);
                  this.helper241.clear(false);
                  var9.beginWrite(false);
                  RenderSystem.disableBlend();
                  RenderSystem.backupProjectionMatrix();
                  Framebuffer var65 = var15;
                  int var99 = var15.textureWidth;
                  int var112 = var15.textureHeight;
                  var65.draw(var99, var112, false);
                  RenderSystem.restoreProjectionMatrix();
                  RenderSystem.disableBlend();
               }
            }
         }
      }
   }

   public Interface6 method320(SolidColorGradientFadeEnum var1) {
      return switch (var1) {
         case SolidColor -> {
            ShaderTargetManager var15 = this;
            yield var15.getInterface6338();
         }
         case GradientFade, GlowingFlow, RainbowAura -> {
            ShaderTargetManager var11 = this;
            yield var11.getInterface6338();
         }
         default -> {
            if (this.interface622 == null) {
               Interface6 var14 = method318("skybox");
               this.interface622 = var14;
            }

            yield this.interface622;
         }
      };
   }

   private void method321(SolidColorGradientFadeEnum var1, Interface6 var2, Skybox var3) {
      long var4 = System.currentTimeMillis();
      long var8 = LONGVAL;
      float var54 = (float)(var4 - var8) / 5.0F;
      float var108 = var3.method137();
      float var56 = var54 * var108 * 0.004F;
      this.floatVal = var56;
      switch (var1) {
         case SolidColor:
            this.method322(var2, var3);
            break;
         case GradientFade:
            this.method323(var2, var3);
            break;
         case GlowingFlow:
            this.method324(var2, var3);
            break;
         case RainbowAura:
            this.method325(var2, var3);
            break;
         case CosmicHorizon:
            var2.method262("skyMode", 0);
            Color var113 = var3.getColor368();
            this.method326(var2, var113);
            break;
         case MonolithFlow:
            var2.method262("skyMode", 1);
            this.method327(var2, var3);
            break;
         case NebulaOrb:
            var2.method262("skyMode", 2);
            Color var126 = var3.getColor368();
            float var181 = this.floatVal;
            this.method328(var2, var126, var181);
            break;
         case NetworkMesh:
            var2.method262("skyMode", 3);
            Color var160 = var3.getColor368();
            float var203 = this.floatVal;
            this.method328(var2, var160, var203);
            break;
         case SphereTunnel:
            var2.method262("skyMode", 4);
            Color var122 = var3.getColor368();
            float var178 = this.floatVal;
            this.method328(var2, var122, var178);
            break;
         case ISMFractal:
            var2.method262("skyMode", 5);
            Color var141 = var3.getColor368();
            float var190 = this.floatVal;
            this.method328(var2, var141, var190);
            break;
         case SwirlBloom:
            var2.method262("skyMode", 6);
            Color var145 = var3.getColor368();
            float var193 = this.floatVal;
            float var213 = var3.method429();
            this.method329(var2, var145, var193, var213);
            break;
         case Colorful:
            var2.method262("skyMode", 7);
            Color var137 = var3.getColor368();
            float var187 = this.floatVal;
            this.method330(var2, var137, var187);
            break;
         case Fract:
            var2.method262("skyMode", 8);
            Color var149 = var3.getColor368();
            float var196 = this.floatVal;
            this.method330(var2, var149, var196);
            break;
         case Grid:
            var2.method262("skyMode", 9);
            Color var118 = var3.getColor368();
            float var175 = this.floatVal;
            this.method330(var2, var118, var175);
            break;
         case Marble:
            var2.method262("skyMode", 10);
            Color var156 = var3.getColor368();
            float var200 = this.floatVal;
            this.method330(var2, var156, var200);
            break;
         case Plasma:
            var2.method262("skyMode", 11);
            Color var164 = var3.getColor368();
            float var206 = this.floatVal;
            this.method330(var2, var164, var206);
            break;
         case Euabe:
            var2.method262("skyMode", 12);
            Color var172 = var3.getColor368();
            float var212 = this.floatVal;
            this.method330(var2, var172, var212);
            break;
         case Aurora:
            var2.method262("skyMode", 13);
            Color var168 = var3.getColor368();
            float var209 = this.floatVal;
            this.method330(var2, var168, var209);
            break;
         case Star:
            var2.method262("skyMode", 14);
            Color var133 = var3.getColor368();
            float var184 = this.floatVal;
            this.method330(var2, var133, var184);
      }
   }

   private void method322(Interface6 var1, Skybox var2) {
      this.method331(var1, var2);
      var1.method262("mode", 0);
      var1.method262("sobel", 0);
      var1.method262("dots", 0);
      var1.method262("dotRadius", 1);
      float var22 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var22);
   }

   private void method323(Interface6 var1, Skybox var2) {
      this.method331(var1, var2);
      Color var10 = var2.getColor838();
      var1.method262("mode", 1);
      var1.method262("sobel", 0);
      float var40 = var10.getRed() / 255.0F;
      float var55 = var10.getGreen() / 255.0F;
      float var64 = var10.getBlue() / 255.0F;
      float var68 = var10.getAlpha() / 255.0F;
      var1.method266("color2", var40, var55, var64, var68);
      float var58 = var2.method363();
      float var43 = Math.max(0.1F, var58);
      var1.method263("factor", var43);
      float var47 = this.floatVal * 300.0F;
      var1.method263("time", var47);
      float var31 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var31);
   }

   private void method324(Interface6 var1, Skybox var2) {
      this.method331(var1, var2);
      var1.method262("mode", 2);
      var1.method262("sobel", 0);
      float var31 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var42 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("resolution", var31, var42);
      float var35 = this.floatVal * 100.0F;
      var1.method263("time", var35);
      float var22 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var22);
   }

   private void method325(Interface6 var1, Skybox var2) {
      this.method331(var1, var2);
      var1.method262("mode", 3);
      var1.method262("sobel", 0);
      float var40 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var57 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("resolution", var40, var57);
      var1.method263("factor", 1.0F);
      var1.method263("saturation", 1.0F);
      var1.method263("brightness", 1.0F);
      float var50 = this.floatVal * 500.0F;
      var1.method263("time", var50);
      float var31 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var31);
   }

   private void method326(Interface6 var1, Color var2) {
      float var21 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var34 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("u_Resolution", var21, var34);
      float var24 = this.floatVal;
      var1.method263("u_Time", var24);
      float var29 = var2.getAlpha() / 255.0F;
      var1.method263("u_Opacity", var29);
      float var17 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var17);
   }

   private void method327(Interface6 var1, Skybox var2) {
      Color var9 = var2.getColor368();
      Color var10 = var2.getColor838();
      float var44 = var9.getRed() / 255.0F;
      float var77 = var9.getGreen() / 255.0F;
      float var101 = var9.getBlue() / 255.0F;
      var1.method266("u_Color", var44, var77, var101, 1.0F);
      float var49 = var10.getRed() / 255.0F;
      float var83 = var10.getGreen() / 255.0F;
      float var106 = var10.getBlue() / 255.0F;
      var1.method266("u_Color2", var49, var83, var106, 1.0F);
      float var54 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var88 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("u_Resolution", var54, var88);
      float var57 = this.method332(var2);
      float var92 = this.method333(var2);
      var1.method264("u_Mouse", var57, var92);
      float var60 = var2.method429();
      var1.method263("u_Scale", var60);
      float var63 = this.floatVal;
      var1.method263("u_Time", var63);
      float var66 = var2.method687();
      var1.method263("u_Intensity", var66);
      float var71 = var9.getAlpha() / 255.0F;
      var1.method263("u_Opacity", var71);
      float var40 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var40);
   }

   private void method328(Interface6 var1, Color var2, float var3) {
      float var22 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var34 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("u_Resolution", var22, var34);
      var1.method263("u_Time", var3);
      float var29 = var2.getAlpha() / 255.0F;
      var1.method263("u_Opacity", var29);
      float var18 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var18);
   }

   private void method329(Interface6 var1, Color var2, float var3, float var4) {
      float var26 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var41 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("u_Resolution", var26, var41);
      var1.method263("u_Time", var3);
      float var33 = var2.getAlpha() / 255.0F;
      var1.method263("u_Opacity", var33);
      float var36 = Math.max(0.1F, var4);
      var1.method263("u_Scale", var36);
      float var22 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var22);
   }

   private void method330(Interface6 var1, Color var2, float var3) {
      float var27 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var44 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      var1.method264("u_Resolution", var27, var44);
      var1.method263("u_Time", var3);
      float var34 = var2.getAlpha() / 255.0F;
      var1.method263("u_Opacity", var34);
      float var39 = var2.getRed() / 255.0F;
      float var53 = var2.getGreen() / 255.0F;
      float var57 = var2.getBlue() / 255.0F;
      var1.method266("u_Color", var39, var53, var57, 1.0F);
      float var23 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      var1.setValue260(var23);
   }

   private void method331(Interface6 var1, Skybox var2) {
      Color var10 = var2.getColor368();
      float var31 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var11 = Math.max(1.0F, var31);
      float var35 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      float var12 = Math.max(1.0F, var35);
      float var83 = var11;
      float var59 = 1.0F / var83;
      float var7 = var12;
      float var85 = 1.0F / var7;
      var1.method264("texelSize", var59, var85);
      var1.method262("samples", 1);
      var1.method262("steps", 1);
      var1.method262("image", 0);
      var1.method262("dots", 0);
      float var72 = var10.getRed() / 255.0F;
      float var95 = var10.getGreen() / 255.0F;
      float var105 = var10.getBlue() / 255.0F;
      float var109 = var10.getAlpha() / 255.0F;
      var1.method266("color", var72, var95, var105, var109);
      var1.method262("fastOutline", 1);
      var1.method263("radius", 0.0F);
      var1.method262("glow", 0);
      var1.method262("inner", 0);
      var1.method263("glowRadius", 1.0F);
   }

   private float method332(Skybox var1) {
      if (var1.isFlag87() && MINECRAFTCLIENT.getWindow() != null) {
         double var27 = MINECRAFTCLIENT.getWindow().getWidth();
         double var4 = Math.max(1.0, var27);
         double var16 = MINECRAFTCLIENT.mouse.getX();
         double var29 = var4;
         return (float)((var16 / var29 - 0.5) * 0.4);
      } else {
         return 0.0F;
      }
   }

   private float method333(Skybox var1) {
      if (var1.isFlag87()) {
         if (MINECRAFTCLIENT.getWindow() != null) {
            double var27 = MINECRAFTCLIENT.getWindow().getHeight();
            double var4 = Math.max(1.0, var27);
            double var15 = MINECRAFTCLIENT.mouse.getY();
            double var29 = var4;
            return (float)((var15 / var29 - 0.5) * 0.4);
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   public void method334(Interface6 var1, Runnable var2, Runnable var3) {
      if (var1 == null || this.isFlag84()) {
         return;
      }
      Framebuffer var8 = MINECRAFTCLIENT.getFramebuffer();
      if (var8 == null || var8.textureWidth <= 0 || var8.textureHeight <= 0) {
         return;
      }
      RenderSystem.assertOnRenderThreadOrInit();
      int var14 = this.helper24.textureWidth;
      int var41 = var8.textureWidth;
      if (var14 == var41) {
         int var17 = this.helper24.textureHeight;
         int var43 = var8.textureHeight;
         if (var17 != var43) {
            ShaderTargetManager var18 = this;
            Helper24 var19 = var18.helper24;
            Framebuffer var44 = var8;
            int var45 = var44.textureWidth;
            Framebuffer var6 = var8;
            int var62 = var6.textureHeight;
            boolean var7 = false;
            var19.resize(var45, var62, var7);
         }
      } else {
         ShaderTargetManager var75 = this;
         Helper24 var76 = var75.helper24;
         Framebuffer var77 = var8;
         int var78 = var77.textureWidth;
         Framebuffer var73 = var8;
         int var79 = var73.textureHeight;
         boolean var74 = false;
         var76.resize(var78, var79, var74);
      }

      int var48 = this.helper24.fbo;
      GlStateManager._glBindFramebuffer(36009, var48);
      this.helper24.beginWrite(false);
      var3.run();
      this.helper24.endWrite();
      int var51 = var8.fbo;
      GlStateManager._glBindFramebuffer(36009, var51);
      var8.beginWrite(false);
      PostEffectProcessor var9 = var1.getPostEffectProcessor259();
      if (var9 != null) {
         OverwriteBufferInterface var32 = (OverwriteBufferInterface)var9;
         Helper24 var65 = this.helper24;
         var32.overwriteBuffer("bufIn", var65);
         Framebuffer var10 = var9.getSecondaryTarget("bufOut");
         if (var10 == null) {
            return;
         }
         var2.run();
         this.helper24.clear(false);
         var8.beginWrite(false);
         RenderSystem.enableBlend();
         SrcFactor var39 = SrcFactor.SRC_ALPHA;
         DstFactor var59 = DstFactor.ONE_MINUS_SRC_ALPHA;
         SrcFactor var67 = SrcFactor.ZERO;
         DstFactor var72 = DstFactor.ONE;
         RenderSystem.blendFuncSeparate(var39, var59, var67, var72);
         RenderSystem.backupProjectionMatrix();
         Framebuffer var40 = var10;
         int var61 = var10.textureWidth;
         int var69 = var10.textureHeight;
         var40.draw(var61, var69, false);
         RenderSystem.restoreProjectionMatrix();
         RenderSystem.defaultBlendFunc();
         RenderSystem.disableBlend();
      }
   }

   public VertexConsumerProvider method335(VertexConsumerProvider var1, Color var2) {
      return var3 -> {
         VertexConsumer var9 = var1.getBuffer(var3);
         if (var3 instanceof MultiPhase) {
            OutlineMode var18 = ((RenderLayer_MultiPhaseParametersAccessor)(Object)((RenderLayer_MultiPhaseAccessor)(Object)var3).hookGetPhases()).hookGetOutlineMode();
            OutlineMode var27 = OutlineMode.NONE;
            if (var18 == var27) {
               return var9;
            }

            OutlineVertexConsumerProvider var20 = this.outlineVertexConsumerPro;
            int var29 = var2.getRed();
            int var34 = var2.getGreen();
            int var40 = var2.getBlue();
            var20.setColor(var29, var34, var40, 255);
            OutlineVertexConsumerProvider var22 = this.outlineVertexConsumerPro;
            Function var31 = this.function;
            TextureBase var39 = ((RenderLayer_MultiPhaseParametersAccessor)(Object)((RenderLayer_MultiPhaseAccessor)(Object)var3).hookGetPhases()).hookGetTexture();
            RenderLayer var33 = (RenderLayer)var31.apply(var39);
            VertexConsumer var10 = var22.getBuffer(var33);
            VertexConsumer var25;
            if (var10 != null) {
               var25 = var10;
            } else {
               var25 = var9;
            }

            return var25;
         } else {
            return var9;
         }
      };
   }

   private Function<TextureBase, RenderLayer> method336(Function<TextureBase, RenderLayer> var1) {
      return new ApplyHelper(this, var1);
   }

   public OutlineVertexConsumerProvider method337() {
      return this.outlineVertexConsumerPro;
   }

   public Interface6 getInterface6338() {
      if (this.interface6 == null) {
         this.execute51();
      }

      return this.interface6;
   }

   public Interface6 getInterface6339() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6340() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6341() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6342() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6343() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6344() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6345() {
      return this.getInterface6338();
   }

   public Interface6 getInterface6346() {
      if (this.interface68 == null) {
         this.execute51();
      }

      return this.interface68;
   }

   public Interface6 getInterface6347() {
      if (this.interface69 == null) {
         this.execute51();
      }

      return this.interface69;
   }
}
