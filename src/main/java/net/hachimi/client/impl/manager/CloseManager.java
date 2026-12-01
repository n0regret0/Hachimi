package net.hachimi.client.impl.manager;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.GameRendererInitEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorld3Event;
import net.hachimi.client.impl.event.GameRendererTickEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.dimension.DimensionType;
import org.joml.Vector3f;

public class CloseManager implements AutoCloseable, Interface30 {
   private NativeImageBackedTexture nativeImageBackedTexture;
   private NativeImage nativeImage;
   private Identifier identifier;
   private boolean flag;
   private float floatVal;
   private GameRenderer gameRenderer;

   public CloseManager() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onGameRendererInitEvent(GameRendererInitEvent var1) {
      GameRenderer var20 = MINECRAFTCLIENT.gameRenderer;
      this.gameRenderer = var20;
      NativeImageBackedTexture var21 = new NativeImageBackedTexture(16, 16, false);
      this.nativeImageBackedTexture = var21;
      TextureManager var23 = MINECRAFTCLIENT.getTextureManager();
      NativeImageBackedTexture var36 = this.nativeImageBackedTexture;
      Identifier var24 = var23.registerDynamicTexture("hachimi_light_map", var36);
      this.identifier = var24;
      NativeImage var27 = this.nativeImageBackedTexture.getImage();
      this.nativeImage = var27;

      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            NativeImage var17 = this.nativeImage;
            int var30 = var8;
            int var33 = var7;
            var17.setColor(var30, var33, -1);
         }
      }

      this.nativeImageBackedTexture.upload();
   }

   @EventListener
   public void onGameRendererTickEvent(GameRendererTickEvent var1) {
      float var9 = this.floatVal;
      double var3 = Math.random();
      double var5 = Math.random();
      double var14 = var3 - var5;
      double var24 = Math.random();
      double var16 = var14 * var24;
      double var26 = Math.random();
      float var22 = (float)(var16 * var26 * 0.1);
      float var10 = var9 + var22;
      this.floatVal = var10;
      float var12 = this.floatVal * 0.9F;
      this.floatVal = var12;
      this.flag = true;
   }

   @EventListener
   public void onGameRendererRenderWorld3Event(GameRendererRenderWorld3Event var1) {
      if (this.gameRenderer != null && this.nativeImageBackedTexture != null) {
         if (this.nativeImage != null) {
            if (this.flag) {
               this.flag = false;
               ClientWorld var8 = MINECRAFTCLIENT.world;
               if (var8 != null) {
                  float var9 = var8.getSkyBrightness(1.0F);
                  float var171;
                  if (var8.getLightningTicksLeft() > 0) {
                     var171 = 1.0F;
                  } else {
                     var171 = var9 * 0.95F + 0.05F;
                  }

                  float var10 = var171;
                  float var11 = MINECRAFTCLIENT.options.getDarknessEffectScale().getValue().floatValue();
                  float var176 = var1.method137();
                  float var56 = this.method222(var176);
                  float var177 = var11;
                  float var12 = var56 * var177;
                  ClientPlayerEntity var179 = MINECRAFTCLIENT.player;
                  float var4 = var12;
                  float var256 = var1.method137();
                  float var59 = this.method223(var179, var4, var256);
                  float var180 = var11;
                  float var13 = var59 * var180;
                  float var14 = MINECRAFTCLIENT.player.getUnderwaterVisibility();
                  ClientPlayerEntity var65 = MINECRAFTCLIENT.player;
                  RegistryEntry var181 = StatusEffects.NIGHT_VISION;
                  float var296;
                  if (var65.hasStatusEffect(var181)) {
                     ClientPlayerEntity var169 = MINECRAFTCLIENT.player;
                     float var228 = var1.method137();
                     var296 = GameRenderer.getNightVisionStrength(var169, var228);
                  } else {
                     label91: {
                        if (var14 > 0.0F) {
                           ClientPlayerEntity var70 = MINECRAFTCLIENT.player;
                           RegistryEntry var183 = StatusEffects.CONDUIT_POWER;
                           if (var70.hasStatusEffect(var183)) {
                              var296 = var14;
                              break label91;
                           }
                        }

                        var296 = 0.0F;
                     }
                  }

                  float var229 = var9;
                  float var257 = var9;
                  Vector3f var73 = new Vector3f(var229, var257, 1.0F);
                  Vector3f var184 = new Vector3f(1.0F, 1.0F, 1.0F);
                  Vector3f var15 = var73.lerp(var184, 0.35F);
                  float var16 = this.floatVal + 1.5F;
                  Vector3f var78 = new Vector3f();
                  Vector3f var17 = var78;

                  for (int var18 = 0; var18 < 16; var18++) {
                     for (int var19 = 0; var19 < 16; var19++) {
                        DimensionType var84 = var8.getDimension();
                        int var188 = var18;
                        float var85 = method226(var84, var188);
                        float var189 = var10;
                        float var20 = var85 * var189;
                        DimensionType var88 = var8.getDimension();
                        int var190 = var19;
                        float var89 = method226(var88, var190);
                        float var191 = var16;
                        float var21 = var89 * var191;
                        float var91 = var21;
                        float var196 = (var21 * 0.6F + 0.4F) * 0.6F + 0.4F;
                        float var22 = var91 * var196;
                        float var93 = var21;
                        float var197 = var21;
                        float var235 = var21;
                        float var200 = var197 * var235 * 0.6F + 0.4F;
                        float var23 = var93 * var200;
                        Vector3f var95 = var17;
                        float var201 = var21;
                        float var238 = var22;
                        float var259 = var23;
                        Vector3f var96 = var95.set(var201, var238, var259);
                        boolean var24 = var8.getDimensionEffects().shouldBrightenLighting();
                        if (var24) {
                           Vector3f var162 = var17;
                           Vector3f var226 = new Vector3f(0.99F, 1.12F, 1.0F);
                           Vector3f var163 = var162.lerp(var226, 0.25F);
                           setValue224(var17);
                        } else {
                           Vector3f var239 = var15;
                           Vector3f var101 = new Vector3f(var239);
                           float var202 = var20;
                           Vector3f var27 = var101.mul(var202);
                           Vector3f var103 = var17;
                           Vector3f var203 = var27;
                           Vector3f var104 = var103.add(var203);
                           Vector3f var105 = var17;
                           Vector3f var204 = new Vector3f(0.75F, 0.75F, 0.75F);
                           Vector3f var106 = var105.lerp(var204, 0.04F);
                           GameRenderer var108 = this.gameRenderer;
                           float var206 = var1.method137();
                           if (var108.getSkyDarkness(var206) > 0.0F) {
                              GameRenderer var112 = this.gameRenderer;
                              float var209 = var1.method137();
                              float var25 = var112.getSkyDarkness(var209);
                              Vector3f var241 = var17;
                              Vector3f var114 = new Vector3f(var241);
                              Vector3f var26 = var114.mul(0.7F, 0.6F, 0.6F);
                              Vector3f var116 = var17;
                              Vector3f var211 = var26;
                              float var243 = var25;
                              Vector3f var117 = var116.lerp(var211, var243);
                           }
                        }

                        if (var296 > 0.0F) {
                           float var121 = var17.x();
                           float var214 = var17.y();
                           float var245 = var17.z();
                           float var215 = Math.max(var214, var245);
                           float var299 = Math.max(var121, var215);
                           if (var299 < 1.0F) {
                              float var217 = var299;
                              float var297 = 1.0F / var217;
                              Vector3f var246 = var17;
                              Vector3f var127 = new Vector3f(var246);
                              float var218 = var297;
                              Vector3f var298 = var127.mul(var218);
                              Vector3f var129 = var17;
                              Vector3f var219 = var298;
                              float var247 = var296;
                              Vector3f var130 = var129.lerp(var219, var247);
                           }
                        }

                        if (!var24) {
                           if (var13 > 0.0F) {
                              Vector3f var134 = var17;
                              float var221 = var13;
                              float var248 = var13;
                              float var262 = var13;
                              Vector3f var135 = var134.add(var221, var248, var262);
                           }

                           setValue224(var17);
                        }

                        float var300 = MINECRAFTCLIENT.options.getGamma().getValue().floatValue();
                        float var264 = var17.x;
                        float var250 = this.method225(var264);
                        float var278 = var17.y;
                        float var266 = this.method225(var278);
                        float var291 = var17.z;
                        float var280 = this.method225(var291);
                        Vector3f var143 = new Vector3f(var250, var266, var280);
                        Vector3f var28 = var143;
                        Vector3f var144 = var17;
                        Vector3f var222 = var28;
                        float var267 = var300;
                        float var281 = var12;
                        float var268 = var267 - var281;
                        float var252 = Math.max(0.0F, var268);
                        Vector3f var145 = var144.lerp(var222, var252);
                        Vector3f var146 = var17;
                        Vector3f var223 = new Vector3f(0.75F, 0.75F, 0.75F);
                        Vector3f var147 = var146.lerp(var223, 0.04F);
                        setValue224(var17);
                        Vector3f var150 = var17.mul(255.0F);
                        int var29 = (int)var17.x();
                        int var30 = (int)var17.y();
                        int var31 = (int)var17.z();
                        NativeImage var161 = this.nativeImage;
                        int var225 = var19;
                        int var254 = var18;
                        int var284 = var31 << 16;
                        int var271 = 0xFF000000 | var284;
                        int var286 = var30 << 8;
                        int var272 = var271 | var286;
                        int var287 = var29;
                        int var273 = var272 | var287;
                        var161.setColor(var225, var254, var273);
                     }
                  }

                  this.nativeImageBackedTexture.upload();
               }
            }
         }
      }
   }

   @Override
   public void close() {
      this.nativeImageBackedTexture.close();
   }

   public void execute51() {
      RenderSystem.setShaderTexture(2, 0);
   }

   public void execute52() {
      if (this.identifier != null) {
         Identifier var10 = this.identifier;
         RenderSystem.setShaderTexture(2, var10);
         TextureManager var7 = MINECRAFTCLIENT.getTextureManager();
         Identifier var12 = this.identifier;
         var7.bindTexture(var12);
         RenderSystem.texParameter(3553, 10241, 9729);
         RenderSystem.texParameter(3553, 10240, 9729);
      }
   }

   private float method222(float var1) {
      ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
      RegistryEntry var3 = StatusEffects.DARKNESS;
      StatusEffectInstance var5 = var6.getStatusEffect(var3);
      float var10;
      if (var5 != null) {
         StatusEffectInstance var9 = var5;
         ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
         var10 = var9.getFadeFactor(var12, var1);
      } else {
         var10 = 0.0F;
      }

      return var10;
   }

   private float method223(LivingEntity var1, float var2, float var3) {
      float var7 = 0.45F * var2;
      float var17 = MathHelper.cos((var1.age - var3) * 3.1415927F * 0.025F);
      float var21 = var7;
      float var18 = var17 * var21;
      return Math.max(0.0F, var18);
   }

   private static void setValue224(Vector3f var0) {
      float var9 = MathHelper.clamp(var0.x, 0.0F, 1.0F);
      float var12 = MathHelper.clamp(var0.y, 0.0F, 1.0F);
      float var16 = MathHelper.clamp(var0.z, 0.0F, 1.0F);
      Vector3f var7 = var0.set(var9, var12, var16);
   }

   private float method225(float var1) {
      float var5 = 1.0F - var1;
      float var9 = var5;
      float var4 = var5;
      float var10 = var9 * var4;
      float var13 = var5;
      float var11 = var10 * var13;
      float var14 = var5;
      float var12 = var11 * var14;
      return 1.0F - var12;
   }

   public static float method226(DimensionType var0, int var1) {
      float var6 = var1 / 15.0F;
      float var10 = var6;
      float var5 = var6;
      float var18 = 3.0F * var5;
      float var16 = 4.0F - var18;
      float var7 = var10 / var16;
      float var13 = var0.ambientLight();
      float var17 = var7;
      return MathHelper.lerp(var13, var17, 1.0F);
   }

   public static int method227(int var0, int var1) {
      int var5 = var0 << 4;
      int var8 = var1 << 20;
      return var5 | var8;
   }
}
