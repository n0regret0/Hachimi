package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BothSidesEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NORMALFILLEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.EndCrystalEntityRendererRenderEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorld2Event;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.HeldItemRendererRenderArmEvent;
import net.hachimi.client.impl.event.LivingEntityRendererRender1Event;
import net.hachimi.client.impl.event.LivingEntityRendererRenderEvent;
import net.hachimi.client.impl.manager.ShaderTargetManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper14;
import net.hachimi.client.util.Helper17;
import net.hachimi.client.util.Helper69;
import net.hachimi.client.util.Helper88;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LimbAnimator;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Chams extends Toggle {
   private static Chams chamsModule;
   Config<Float> config1;
   Config<NORMALFILLEnum> config2;
   Config<BothSidesEnum> config6;
   Config<Float> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Color> config10;
   Config<Color> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<BothSidesEnum> config14;
   Config<Float> config15;
   Config<Integer> config16;
   Config<Float> config17;
   Config<Boolean> config18;
   Config<Boolean> config19;
   Config<Boolean> config20;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Integer> v;
   private final Map<Helper69, Animation> u;
   private static final String a = "Error in hash";

   public Chams() {
      super("Chams", "Renders entity models through walls", COMBATMISCEnum.RENDER);
      Float var220 = 10.0F;
      Float var301 = 50.0F;
      Float var348 = 200.0F;
      NumberConfig var85 = new NumberConfig<>("Range", "The chams render range", var220, var301, var348);
      Config var39 = this.register(var85);
      this.config1 = var39;
      NORMALFILLEnum var223 = NORMALFILLEnum.FILL;
      NORMALFILLEnum[] var303 = NORMALFILLEnum.values();
      EnumConfig var86 = new EnumConfig<>("Mode", "The rendering mode", var223, var303);
      Config var41 = this.register(var86);
      this.config2 = var41;
      BothSidesEnum var226 = BothSidesEnum.Both;
      BothSidesEnum[] var305 = BothSidesEnum.values();
      EnumConfig var87 = new EnumConfig<>("Shape", "Which part to render", var226, var305, () -> {
         Object var4 = this.config2.getValue();
         NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var43 = this.register(var87);
      this.config6 = var43;
      Float var230 = 1.0F;
      Float var308 = 1.5F;
      Float var352 = 5.0F;
      NumberConfig var88 = new NumberConfig<>("Width", "Line width", var230, var308, var352, () -> {
         Object var4 = this.config2.getValue();
         NORMALFILLEnum var2 = NORMALFILLEnum.FILL;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config6.getValue();
            BothSidesEnum var10 = BothSidesEnum.Sides;
            if (var7 != var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var45 = this.register(var88);
      this.config7 = var45;
      Boolean var234 = true;
      BooleanConfig var89 = new BooleanConfig("ThroughWalls", "Renders through walls", var234, () -> {
         Object var4 = this.config2.getValue();
         NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var47 = this.register(var89);
      this.config8 = var47;
      Boolean var238 = false;
      BooleanConfig var90 = new BooleanConfig("Texture", "Renders entity texture", var238, () -> {
         boolean var11;
         if (this.config8.getValue()) {
            Object var9 = this.config2.getValue();
            NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
            if (var9 != var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var49 = this.register(var90);
      this.config9 = var49;
      Color var241 = new Color(255, 0, 0, 60);
      ColorConfig var91 = new ColorConfig("SideColor", "Fill side color", var241, () -> {
         Object var4 = this.config6.getValue();
         BothSidesEnum var2 = BothSidesEnum.Lines;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            NORMALFILLEnum var10 = NORMALFILLEnum.NORMAL;
            if (var7 != var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var51 = this.register(var91);
      this.config10 = var51;
      Color var244 = new Color(255, 0, 0, 145);
      ColorConfig var92 = new ColorConfig("LineColor", "Outline line color", var244, () -> {
         Object var4 = this.config6.getValue();
         BothSidesEnum var2 = BothSidesEnum.Sides;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            NORMALFILLEnum var10 = NORMALFILLEnum.NORMAL;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var53 = this.register(var92);
      this.config11 = var53;
      Boolean var248 = false;
      BooleanConfig var93 = new BooleanConfig("Shine", "Additive glow pass", var248, () -> {
         Object var4 = this.config2.getValue();
         NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
         if (var4 != var2) {
            Object var7 = this.config6.getValue();
            BothSidesEnum var10 = BothSidesEnum.Lines;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var55 = this.register(var93);
      this.config12 = var55;
      Boolean var252 = false;
      BooleanConfig var94 = new BooleanConfig("Bloom", "Bloom glow effect", var252, () -> {
         Object var4 = this.config2.getValue();
         NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var57 = this.register(var94);
      this.config13 = var57;
      BothSidesEnum var255 = BothSidesEnum.Both;
      BothSidesEnum[] var328 = BothSidesEnum.values();
      EnumConfig var95 = new EnumConfig<>("BloomShape", "Which part blooms", var255, var328, () -> {
         if (this.config13.getValue()) {
            Object var9 = this.config2.getValue();
            NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
            if (var9 != var2) {
               boolean var12 = true;
               return var12;
            }
         }

         boolean var11 = false;
         return var11;
      });
      Config var59 = this.register(var95);
      this.config14 = var59;
      Float var259 = 0.1F;
      Float var331 = 1.0F;
      Float var358 = 5.0F;
      NumberConfig var96 = new NumberConfig<>("Intensity", "Bloom intensity", var259, var331, var358, () -> {
         boolean var11;
         if (this.config13.getValue()) {
            Object var9 = this.config2.getValue();
            NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
            if (var9 != var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var61 = this.register(var96);
      this.config15 = var61;
      Integer var263 = 1;
      Integer var334 = 3;
      Integer var360 = 6;
      NumberConfig var97 = new NumberConfig<>("BlurLevel", "Bloom blur passes", var263, var334, var360, () -> {
         if (this.config13.getValue()) {
            Object var9 = this.config2.getValue();
            NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
            if (var9 != var2) {
               boolean var12 = true;
               return var12;
            }
         }

         boolean var11 = false;
         return var11;
      });
      Config var63 = this.register(var97);
      this.config16 = var63;
      Float var267 = 0.5F;
      Float var337 = 1.0F;
      Float var362 = 3.0F;
      NumberConfig var98 = new NumberConfig<>("BlurOffset", "Bloom blur spread", var267, var337, var362, () -> {
         boolean var11;
         if (this.config13.getValue()) {
            Object var9 = this.config2.getValue();
            NORMALFILLEnum var2 = NORMALFILLEnum.NORMAL;
            if (var9 != var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var65 = this.register(var98);
      this.config17 = var65;
      Boolean var271 = true;
      BooleanConfig var99 = new BooleanConfig("Players", "Render on other players", var271);
      Config var67 = this.register(var99);
      this.config18 = var67;
      Boolean var275 = true;
      BooleanConfig var100 = new BooleanConfig("Self", "Render on self", var275);
      Config var69 = this.register(var100);
      this.config19 = var69;
      Boolean var279 = true;
      BooleanConfig var101 = new BooleanConfig("Hands", "Render on first-person hands", var279);
      Config var71 = this.register(var101);
      this.config20 = var71;
      Boolean var283 = true;
      BooleanConfig var102 = new BooleanConfig("Monsters", "Render on monsters", var283);
      Config var73 = this.register(var102);
      this.z = var73;
      Boolean var287 = true;
      BooleanConfig var103 = new BooleanConfig("Animals", "Render on animals", var287);
      Config var75 = this.register(var103);
      this.y = var75;
      Boolean var291 = true;
      BooleanConfig var104 = new BooleanConfig("Crystals", "Render on crystals", var291);
      Config var77 = this.register(var104);
      this.x = var77;
      Boolean var295 = false;
      BooleanConfig var105 = new BooleanConfig("Pops", "Render on totem pops", var295);
      Config var79 = this.register(var105);
      this.w = var79;
      Integer var299 = 0;
      Integer var347 = 1000;
      Integer var364 = 3000;
      NumberConfig var106 = new NumberConfig<>("Fade-Time", "Timer for the fade", var299, var347, var364, () -> false);
      Config var81 = this.register(var106);
      this.v = var81;
      ConcurrentHashMap var82 = new ConcurrentHashMap();
      this.u = var82;
      chamsModule = this;
   }

   public static Chams getChamsModule1630() {
      return chamsModule;
   }

   @Override
   public void onDisable() {
      this.u.clear();
   }

   @EventListener
   public void onLivingEntityRendererRender1Event(LivingEntityRendererRender1Event var1) {
      Object var5 = this.config2.getValue();
      NORMALFILLEnum var3 = NORMALFILLEnum.NORMAL;
      if (var5 == var3) {
         LivingEntity var10 = var1.getLivingEntity372();
         if (this.method917(var10)) {
            var1.cancel();
         }
      }
   }

   @EventListener(priority = 2147483647)
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      Helper10.execute142();
      RenderSystem.disableDepthTest();
      Set<Entry<Helper69, Animation>> var110 = this.u.entrySet();

      for (Entry<Helper69, Animation> var13 : new HashSet<>(var110)) {
         ((Animation)var13.getValue()).setValue2027(false);
         float var14 = (float)((Animation)var13.getValue()).method2029();
         int var36 = this.config10.getValue().getRGB();
         float var90 = this.config10.getValue().getAlpha();
         float var111 = var14;
         int var92 = (int)(var90 * var111);
         int var15 = Helper116.method1984(var36, var92);
         int var42 = this.config11.getValue().getRGB();
         float var98 = this.config11.getValue().getAlpha();
         float var112 = var14;
         int var100 = (int)(var98 * var112);
         int var16 = Helper116.method1984(var42, var100);
         MatrixStack var45 = var1.getMatrixStack135();
         AbstractClientPlayerEntity var103 = (AbstractClientPlayerEntity)var13.getKey();
         Helper17 var116 = ((Helper69)var13.getKey()).getHelper171640();
         float var120 = var1.method137();
         int var5 = var15;
         int var6 = var16;
         float var127 = this.config7.getValue();
         boolean var131 = this.config6.getValue().isFlag1642();
         boolean var135 = this.config6.getValue().isFlag1641();
         boolean var139 = this.config12.getValue();
         Helper14.method206(var45, var103, var116, var120, var5, var6, var127, var131, var135, var139, false);
      }

      boolean var49 = this.u.entrySet().removeIf(var0 -> {
         boolean var9;
         if (var0.getValue().method2029() == 0.0) {
            var9 = true;
         } else {
            var9 = false;
         }

         return var9;
      });
      Helper10.execute143();
      Object var52 = this.config2.getValue();
      NORMALFILLEnum var105 = NORMALFILLEnum.NORMAL;
      if (var52 != var105) {
         label42: {
            label54: {
               if (Shaders.getShadersModule1734().isFlag84()) {
                  if (!this.config9.getValue()) {
                     return;
                  }

                  if (!this.config8.getValue()) {
                     return;
                  }

                  Chams var65 = this;
                  Config var66 = var65.config13;
                  Object var67 = var66.getValue();
                  Boolean var68 = (Boolean)var67;
                  boolean var69 = var68;
                  boolean var140 = var69;
                  boolean var70 = var140;
                  if (var70) {
                     break label54;
                  }
               } else {
                  Chams var141 = this;
                  Config var142 = var141.config13;
                  Object var143 = var142.getValue();
                  Boolean var144 = (Boolean)var143;
                  boolean var145 = var144;
                  boolean var147 = var145;
                  boolean var146 = var147;
                  if (var146) {
                     break label54;
                  }
               }

               Helper10.execute142();
               if (!this.config8.getValue()) {
                  RenderSystem.enableDepthTest();
               }

               this.method1636(var1, false);
               Helper10.execute143();
               break label42;
            }

            ShaderTargetManager var83 = Managers.shaderTargetManager;
            Interface6 var108 = Managers.shaderTargetManager.getInterface6339();
            var83.method334(var108, () -> this.execute59(), () -> this.method1636(var1, true));
         }

         if (!this.config8.getValue()) {
            RenderSystem.depthMask(true);
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorld2Event(GameRendererRenderWorld2Event var1) {
      Object var11 = this.config2.getValue();
      NORMALFILLEnum var3 = NORMALFILLEnum.NORMAL;
      if (var11 != var3) {
         label26: {
            if (Shaders.getShadersModule1734().isFlag84()) {
               if (!this.config9.getValue()) {
                  return;
               }

               if (!this.config8.getValue()) {
                  return;
               }

               Helper10.execute142();
               Chams var24 = this;
               Config var25 = var24.config20;
               Object var26 = var25.getValue();
               Boolean var27 = (Boolean)var26;
               boolean var28 = var27;
               if (!var28) {
                  break label26;
               }
            } else {
               Helper10.execute142();
               Chams var57 = this;
               Config var58 = var57.config20;
               Object var59 = var58.getValue();
               Boolean var60 = (Boolean)var59;
               boolean var61 = var60;
               if (!var61) {
                  break label26;
               }
            }

            MatrixStack var30 = var1.getMatrixStack135();
            float var32 = var1.method137();
            int var36 = this.config11.getValue().getRGB();
            int var40 = this.config10.getValue().getRGB();
            float var44 = this.config7.getValue();
            boolean var48 = this.config6.getValue().isFlag1642();
            boolean var52 = this.config6.getValue().isFlag1641();
            boolean var56 = this.config12.getValue();
            Helper14.method214(var30, var32, var36, var40, var44, var48, var52, var56);
         }

         Helper10.execute143();
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.getPacket417() instanceof EntityStatusS2CPacket var8 && var8.getStatus() == 35 && this.w.getValue()) {
            EntityStatusS2CPacket var26 = var8;
            ClientWorld var38 = MINECRAFTCLIENT.world;
            Entity var51 = var26.getEntity(var38);
            Entity var28 = var51;
            ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
            if (var28 == var40) {
               return;
            }

            if (!(var51 instanceof PlayerEntity var10)) {
               return;
            }

            float var47 = this.v.getValue().intValue();
            Animation var33 = new Animation(true, var47);
            Animation var11 = var33;
            Map var35 = this.u;
            PlayerEntity var48 = var10;
            float var50 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
            Helper69 var41 = new Helper69(var48, var50);
            Animation var42 = var11;
            Object var36 = var35.put(var41, var42);
         }
      }
   }

   @EventListener
   public void onEndCrystalEntityRendererRenderEvent(EndCrystalEntityRendererRenderEvent var1) {
      Object var6 = this.config2.getValue();
      NORMALFILLEnum var3 = NORMALFILLEnum.NORMAL;
      if (var6 != var3) {
         if (MINECRAFTCLIENT.player != null) {
            if (this.config9.getValue()) {
               if (this.config8.getValue()) {
                  return;
               }

               Chams var19 = this;
               Config var20 = var19.x;
               Object var21 = var20.getValue();
               Boolean var22 = (Boolean)var21;
               boolean var23 = var22;
               if (!var23) {
                  return;
               }
            } else {
               Chams var36 = this;
               Config var37 = var36.x;
               Object var38 = var37.getValue();
               Boolean var39 = (Boolean)var38;
               boolean var40 = var39;
               if (!var40) {
                  return;
               }
            }

            ClientPlayerEntity var25 = MINECRAFTCLIENT.player;
            EndCrystalEntity var31 = var1.endCrystalEntity;
            double var26 = var25.squaredDistanceTo(var31);
            double var34 = ((NumberConfig)this.config1).getValueSq();
            if (var26 <= var34) {
               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onLivingEntityRendererRenderEvent(LivingEntityRendererRenderEvent var1) {
      Object var24 = this.config2.getValue();
      NORMALFILLEnum var3 = NORMALFILLEnum.NORMAL;
      if (var24 != var3) {
         if (MINECRAFTCLIENT.player != null) {
            if (this.config9.getValue()) {
               if (this.config8.getValue()) {
                  return;
               }

               Chams var37 = this;
               LivingEntityRendererRenderEvent var173 = var1;
               LivingEntity var174 = var173.livingEntity;
               boolean var38 = var37.method917(var174);
               if (!var38) {
                  return;
               }
            } else {
               Chams var300 = this;
               LivingEntityRendererRenderEvent var304 = var1;
               LivingEntity var305 = var304.livingEntity;
               boolean var301 = var300.method917(var305);
               if (!var301) {
                  return;
               }
            }

            ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
            LivingEntity var176 = var1.livingEntity;
            double var41 = var40.squaredDistanceTo(var176);
            double var240 = ((NumberConfig)this.config1).getValueSq();
            if (!(var41 > var240)) {
               var1.cancel();
               var1.matrixStack.push();
               EntityModel var48 = var1.entityModel;
               LivingEntity var178 = var1.livingEntity;
               float var243 = var1.floatVal1;
               float var179 = var178.getHandSwingProgress(var243);
               var48.handSwingProgress = var179;
               EntityModel var50 = var1.entityModel;
               boolean var182 = var1.livingEntity.hasVehicle();
               var50.riding = var182;
               EntityModel var52 = var1.entityModel;
               boolean var185 = var1.livingEntity.isBaby();
               var52.child = var185;
               float var54 = var1.floatVal1;
               float var188 = var1.livingEntity.prevBodyYaw;
               float var246 = var1.livingEntity.bodyYaw;
               float var15 = MathHelper.lerpAngleDegrees(var54, var188, var246);
               float var57 = var1.floatVal1;
               float var191 = var1.livingEntity.prevHeadYaw;
               float var249 = var1.livingEntity.headYaw;
               float var16 = MathHelper.lerpAngleDegrees(var57, var191, var249);
               float var59 = var16;
               float var192 = var15;
               float var17 = var59 - var192;
               if (var1.livingEntity.hasVehicle() && var1.livingEntity.getVehicle() instanceof LivingEntity var18) {
                  float var72 = var1.floatVal1;
                  float var194 = var18.prevBodyYaw;
                  float var251 = var18.bodyYaw;
                  float var295 = MathHelper.lerpAngleDegrees(var72, var194, var251);
                  float var74 = var16;
                  float var195 = var295;
                  float var298 = MathHelper.wrapDegrees(var74 - var195);
                  if (var298 < -85.0F) {
                     var298 = -85.0F;
                  }

                  if (var298 >= 85.0F) {
                     var298 = 85.0F;
                  }

                  float var84 = var16;
                  float var198 = var298;
                  var15 = var84 - var198;
                  float var86 = var298;
                  float var199 = var298;
                  if (var86 * var199 > 2500.0F) {
                     float var89 = var15;
                     float var202 = var298 * 0.2F;
                     var15 = var89 + var202;
                  }

                  float var91 = var16;
                  float var203 = var15;
                  var17 = var91 - var203;
               }

               float var94 = var1.floatVal1;
               float var206 = var1.livingEntity.prevPitch;
               float var255 = var1.livingEntity.getPitch();
               float var297 = MathHelper.lerp(var94, var206, var255);
               if (LivingEntityRenderer.shouldFlipUpsideDown(var1.livingEntity)) {
                  var297 *= -1.0F;
                  var17 *= -1.0F;
               }

               LivingEntity var104 = var1.livingEntity;
               EntityPose var209 = EntityPose.SLEEPING;
               if (var104.isInPose(var209)) {
                  Direction var108 = var1.livingEntity.getSleepingDirection();
                  Direction var14 = var108;
                  if (var108 != null) {
                     LivingEntity var110 = var1.livingEntity;
                     EntityPose var210 = EntityPose.STANDING;
                     float var13 = var110.getEyeHeight(var210) - 0.1F;
                     MatrixStack var114 = var1.matrixStack;
                     float var215 = -var14.getOffsetX();
                     float var256 = var13;
                     float var216 = var215 * var256;
                     float var271 = -var14.getOffsetZ();
                     float var6 = var13;
                     float var272 = var271 * var6;
                     var114.translate(var216, 0.0F, var272);
                  }
               }

               LivingEntity var218 = var1.livingEntity;
               float var259 = var1.floatVal1;
               float var299 = this.method1639(var218, var259);
               if (var1.livingEntity instanceof PlayerEntity) {
                  AbstractClientPlayerEntity var172 = (AbstractClientPlayerEntity)var1.livingEntity;
                  MatrixStack var237 = var1.matrixStack;
                  float var268 = var299;
                  float var281 = var15;
                  float var290 = var1.floatVal1;
                  Helper14.method207(var172, var237, var268, var281, var290);
               } else {
                  LivingEntity var121 = var1.livingEntity;
                  MatrixStack var220 = var1.matrixStack;
                  float var260 = var299;
                  float var273 = var15;
                  float var283 = var1.floatVal1;
                  Helper14.method208(var121, var220, var260, var273, var283);
               }

               var1.matrixStack.scale(-1.0F, -1.0F, 1.0F);
               var1.matrixStack.scale(0.9375F, 0.9375F, 0.9375F);
               var1.matrixStack.translate(0.0F, -1.501F, 0.0F);
               float var294 = 0.0F;
               float var20 = 0.0F;
               if (!var1.livingEntity.hasVehicle() && var1.livingEntity.isAlive()) {
                  LimbAnimator var138 = var1.livingEntity.limbAnimator;
                  float var225 = var1.floatVal1;
                  var294 = var138.getSpeed(var225);
                  LimbAnimator var142 = var1.livingEntity.limbAnimator;
                  float var227 = var1.floatVal1;
                  var20 = var142.getPos(var227);
                  if (var1.livingEntity.isBaby()) {
                     var20 *= 3.0F;
                  }

                  if (var294 > 1.0F) {
                     var294 = 1.0F;
                  }
               }

               EntityModel var153 = var1.entityModel;
               LivingEntity var231 = var1.livingEntity;
               float var264 = var20;
               float var277 = var294;
               float var285 = var1.floatVal1;
               var153.animateModel(var231, var264, var277, var285);
               EntityModel var155 = var1.entityModel;
               LivingEntity var233 = var1.livingEntity;
               float var265 = var20;
               float var278 = var294;
               float var286 = var299;
               float var7 = var17;
               float var8 = var297;
               var155.setAngles(var233, var265, var278, var286, var7, var8);
               if (var1.livingEntity.isSpectator()) {
                  LivingEntityRendererRenderEvent var302 = var1;
                  MatrixStack var303 = var302.matrixStack;
                  var303.pop();
               } else {
                  for (FeatureRenderer var167 : (java.util.List<FeatureRenderer>)var1.list) {
                     MatrixStack var235 = var1.matrixStack;
                     VertexConsumerProvider var267 = var1.vertexConsumerProvider;
                     int var280 = var1.intVal;
                     LivingEntity var288 = var1.livingEntity;
                     float var291 = var20;
                     float var292 = var294;
                     float var293 = var1.floatVal1;
                     float var10 = var299;
                     float var11 = var17;
                     float var12 = var297;
                     var167.render(var235, var267, var280, var288, var291, var292, var293, var10, var11, var12);
                  }

                  LivingEntityRendererRenderEvent var168 = var1;
                  MatrixStack var169 = var168.matrixStack;
                  var169.pop();
               }
            }
         }
      }
   }

   @EventListener
   public void onHeldItemRendererRenderArmEvent(HeldItemRendererRenderArmEvent var1) {
      Object var5 = this.config2.getValue();
      NORMALFILLEnum var3 = NORMALFILLEnum.NORMAL;
      if (var5 != var3) {
         if (this.config20.getValue() && !this.config9.getValue()) {
            var1.cancel();
         }
      }
   }

   private void method1636(GameRendererRenderWorldEvent2 var1, boolean var2) {
      if (!var2) {
         Helper10.execute142();
         if (!this.config8.getValue()) {
            RenderSystem.enableDepthTest();
         }
      }

      for (Entity var8 : MINECRAFTCLIENT.world.getEntities()) {
         double var9;
         double var11;
         double var13;
         Vec3d var70;
         label74: {
            label73: {
               if (NoRender.getNoRenderModule1687().isFlag84()) {
                  NoRender var34 = NoRender.getNoRenderModule1687();
                  Entity var4 = var8;
                  if (var34.method576(var4)) {
                     continue;
                  }

                  MinecraftClient var36 = MINECRAFTCLIENT;
                  GameRenderer var37 = var36.gameRenderer;
                  Camera var38 = var37.getCamera();
                  Vec3d var39 = var38.getPos();
                  double var40 = var39.x;
                  Entity var5 = var8;
                  double var109 = var5.getX();
                  double var42 = var40 - var109;
                  double var44 = Math.abs(var42);
                  var9 = var44;
                  MinecraftClient var46 = MINECRAFTCLIENT;
                  GameRenderer var47 = var46.gameRenderer;
                  Camera var48 = var47.getCamera();
                  Vec3d var49 = var48.getPos();
                  double var50 = var49.z;
                  Entity var111 = var8;
                  double var112 = var111.getZ();
                  double var52 = var50 - var112;
                  double var54 = Math.abs(var52);
                  var11 = var54;
                  MinecraftClient var56 = MINECRAFTCLIENT;
                  GameOptions var57 = var56.options;
                  SimpleOption var58 = var57.getViewDistance();
                  Object var59 = var58.getValue();
                  Integer var60 = (Integer)var59;
                  int var61 = var60;
                  byte var102 = 1;
                  int var62 = var61 + var102;
                  byte var103 = 16;
                  int var63 = var62 * var103;
                  double var64 = var63;
                  var13 = var64;
                  Freecam var66 = Freecam.getFreecamModule1504();
                  boolean var67 = var66.isFlag84();
                  if (var67) {
                     break label73;
                  }
               } else {
                  MinecraftClient var126 = MINECRAFTCLIENT;
                  GameRenderer var127 = var126.gameRenderer;
                  Camera var128 = var127.getCamera();
                  Vec3d var129 = var128.getPos();
                  double var130 = var129.x;
                  Entity var125 = var8;
                  double var160 = var125.getX();
                  double var131 = var130 - var160;
                  double var132 = Math.abs(var131);
                  var9 = var132;
                  MinecraftClient var133 = MINECRAFTCLIENT;
                  GameRenderer var134 = var133.gameRenderer;
                  Camera var135 = var134.getCamera();
                  Vec3d var136 = var135.getPos();
                  double var137 = var136.z;
                  Entity var161 = var8;
                  double var162 = var161.getZ();
                  double var138 = var137 - var162;
                  double var139 = Math.abs(var138);
                  var11 = var139;
                  MinecraftClient var140 = MINECRAFTCLIENT;
                  GameOptions var141 = var140.options;
                  SimpleOption var142 = var141.getViewDistance();
                  Object var143 = var142.getValue();
                  Integer var144 = (Integer)var143;
                  int var145 = var144;
                  byte var158 = 1;
                  int var146 = var145 + var158;
                  byte var159 = 16;
                  int var147 = var146 * var159;
                  double var148 = var147;
                  var13 = var148;
                  Freecam var149 = Freecam.getFreecamModule1504();
                  boolean var150 = var149.isFlag84();
                  if (var150) {
                     break label73;
                  }
               }

               var70 = MINECRAFTCLIENT.player.getPos();
               break label74;
            }

            var70 = Freecam.getFreecamModule1504().getVec3d349();
         }

         Vec3d var71 = var70;
         Vec3d var105 = var8.getPos();
         double var72 = var71.squaredDistanceTo(var105);
         double var117 = ((NumberConfig)this.config1).getValueSq();
         if (!(var72 > var117)) {
            double var75 = var9;
            double var119 = var13;
            if (!(var75 > var119)) {
               double var78 = var11;
               double var121 = var13;
               if (!(var78 > var121)) {
                  label64: {
                     label81: {
                        if (var8 instanceof LivingEntity var106) {
                           if (this.method917(var106)) {
                              Chams var94 = this;
                              Config var95 = var94.config8;
                              Object var96 = var95.getValue();
                              Boolean var97 = (Boolean)var96;
                              boolean var98 = var97;
                              if (var98) {
                                 break label64;
                              }
                              break label81;
                           }

                           Entity var87 = var8;
                           boolean var88 = var87 instanceof EndCrystalEntity;
                           if (!var88) {
                              continue;
                           }
                        } else {
                           Entity var151 = var8;
                           boolean var152 = var151 instanceof EndCrystalEntity;
                           if (!var152) {
                              continue;
                           }
                        }

                        if (!this.x.getValue()) {
                           continue;
                        }

                        Chams var153 = this;
                        Config var154 = var153.config8;
                        Object var155 = var154.getValue();
                        Boolean var156 = (Boolean)var155;
                        boolean var157 = var156;
                        if (var157) {
                           break label64;
                        }
                     }

                     RenderSystem.depthMask(false);
                  }

                  MatrixStack var108 = var1.getMatrixStack135();
                  Entity var123 = var8;
                  float var124 = var1.method137();
                  this.method1637(var108, var123, var124);
               }
            }
         }
      }

      if (!var2) {
         Helper10.execute143();
      }
   }

   private void execute59() {
      Interface6 var7 = Managers.shaderTargetManager.getInterface6339();
      if (var7 != null) {
         if (var7.getPostEffectProcessor259() != null) {
            try {
               var7.method262("sobel", 1);
               var7.method262("mode", 0);
               var7.method262("image", 0);
               var7.method262("dots", 0);
               var7.method262("syncColor", 1);
               Interface6 var18 = var7;
               float var98 = MINECRAFTCLIENT.getWindow().getScaledWidth();
               float var70 = 1.0F / var98;
               float var120 = MINECRAFTCLIENT.getWindow().getScaledHeight();
               float var100 = 1.0F / var120;
               var18.method264("texelSize", var70, var100);
               var7.method266("color", 1.0F, 1.0F, 1.0F, 1.0F);
               var7.method262("samples", 8);
               var7.method262("steps", 4);
               var7.method262("fastOutline", 1);
               Interface6 var23 = var7;
               float var111 = this.config17.getValue();
               float var127 = this.config16.getValue().intValue();
               float var112 = var111 * var127;
               float var81 = Math.max(1.0F, var112);
               var23.method263("radius", var81);
               var7.method262("glow", 1);
               var7.method262("inner", 1);
               Interface6 var26 = var7;
               float var132 = this.config15.getValue();
               float var117 = 0.35F * var132;
               float var88 = Math.max(0.1F, var117);
               var26.method263("glowRadius", var88);
               Interface6 var27 = var7;
               float var58 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
               var27.setValue260(var58);
            } catch (Exception var133) {
            }
         }
      }
   }

   public void method1637(MatrixStack var1, Entity var2, float var3) {
      int var13 = this.config10.getValue().getRGB();
      int var17 = this.config11.getValue().getRGB();
      this.method1638(var1, var2, var3, var13, var17);
   }

   public void method1638(MatrixStack var1, Entity var2, float var3, int var4, int var5) {
      float var18 = this.config7.getValue();
      boolean var22 = this.config6.getValue().isFlag1642();
      boolean var26 = this.config6.getValue().isFlag1641();
      boolean var30 = this.config12.getValue();
      Helper14.method210(var1, var2, var3, var4, var5, var18, var22, var26, var30);
   }

   private float method1639(LivingEntity var1, float var2) {
      if (var1 instanceof SquidEntity) {
         float var20 = ((SquidEntity)var1).prevTentacleAngle;
         float var23 = ((SquidEntity)var1).tentacleAngle;
         return MathHelper.lerp(var2, var20, var23);
      }

      float var18;
      if (var1 instanceof WolfEntity) {
         var18 = ((WolfEntity)var1).getTailAngle();
      } else {
         var18 = var1.age + var2;
      }

      return var18;
   }

   public boolean method917(LivingEntity var1) {
      if (var1 instanceof PlayerEntity) {
         ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
         if (var1 == var40) {
            boolean var17;
            if (this.config19.getValue()) {
               if (MINECRAFTCLIENT.options.getPerspective().isFirstPerson()) {
                  if (Freecam.getFreecamModule1504().isFlag84()) {
                     var17 = true;
                  } else {
                     var17 = false;
                  }
               } else {
                  var17 = true;
               }
            } else {
               var17 = false;
            }

            return var17;
         } else {
            return this.config18.getValue();
         }
      } else {
         label70: {
            if (Helper88.method576(var1)) {
               if (this.z.getValue()) {
                  return true;
               }

               LivingEntity var30 = var1;
               boolean var31 = Helper88.method937(var30);
               if (var31) {
                  break label70;
               }
            } else {
               LivingEntity var41 = var1;
               boolean var42 = Helper88.method937(var41);
               if (var42) {
                  break label70;
               }
            }

            if (!Helper88.method938(var1)) {
               return false;
            }

            Chams var34 = this;
            Config var35 = var34.y;
            Object var36 = var35.getValue();
            Boolean var37 = (Boolean)var36;
            boolean var38 = var37;
            if (var38) {
               return true;
            }

            return false;
         }

         Chams var43 = this;
         Config var44 = var43.y;
         Object var45 = var44.getValue();
         Boolean var46 = (Boolean)var45;
         return var46;
      }
   }
}
