package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.PLAYERCAMERAEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.CameraUpdatePositionEvent;
import net.hachimi.client.impl.event.CameraUpdateRotationEvent;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.EntityCameraPositionVecEvent;
import net.hachimi.client.impl.event.EntityGetCameraPosVecEvent;
import net.hachimi.client.impl.event.GameRendererBobViewEvent;
import net.hachimi.client.impl.event.HeldItemRendererRenderFirstPersonIteEvent2;
import net.hachimi.client.impl.event.KeyboardOnKeyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.MouseOnUpdateEvent;
import net.hachimi.client.impl.event.WorldRenderer2IsThirdPersonEvent;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper108;
import net.hachimi.client.util.Helper109;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper65;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class Freecam extends Toggle {
   private static Freecam freecamModule;
   public Config<Float> config1;
   Config<ToJsonHelper> config2;
   Config<Boolean> config6;
   Config<PLAYERCAMERAEnum> config7;
   Config<Boolean> config8;
   public Vec3d vec3d;
   public Vec3d vec3d9;
   public float floatVal;
   public float floatVal10;
   public boolean flag;
   private static final String a = "-control";

   public Freecam() {
      super("Freecam", "Allows you to control the camera separately from the player", COMBATMISCEnum.PLAYER);
      Float var65 = 0.1F;
      Float var80 = 4.0F;
      Float var85 = 10.0F;
      NumberConfig var33 = new NumberConfig<>("Speed", "The move speed of the camera", var65, var80, var85);
      Config var21 = this.register(var33);
      this.config1 = var21;
      String var88 = this.getId() + a;
      ToJsonHelper var67 = new ToJsonHelper(var88, 342, () -> {});
      MacroConfig var34 = new MacroConfig("ControlKey", "", var67);
      Config var23 = this.register(var34);
      this.config2 = var23;
      Boolean var71 = false;
      BooleanConfig var35 = new BooleanConfig("ToggleControl", "Allows toggling control key instead of holding", var71);
      Config var25 = this.register(var35);
      this.config6 = var25;
      PLAYERCAMERAEnum var74 = PLAYERCAMERAEnum.CAMERA;
      PLAYERCAMERAEnum[] var83 = PLAYERCAMERAEnum.values();
      EnumConfig var36 = new EnumConfig<>("Interact", "The interaction type of the camera", var74, var83);
      Config var27 = this.register(var36);
      this.config7 = var27;
      Boolean var78 = false;
      BooleanConfig var37 = new BooleanConfig("Rotate", "Rotate to the point of interaction", var78);
      Config var29 = this.register(var37);
      this.config8 = var29;
      this.flag = false;
      freecamModule = this;
   }

   public static Freecam getFreecamModule1504() {
      return freecamModule;
   }

   @Override
   protected void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         this.flag = false;
         Vec3d var16 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
         this.vec3d = var16;
         Vec3d var18 = this.vec3d;
         this.vec3d9 = var18;
         float var21 = MINECRAFTCLIENT.player.getYaw();
         this.floatVal = var21;
         float var24 = MINECRAFTCLIENT.player.getPitch();
         this.floatVal10 = var24;
         ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
         GameOptions var26 = MINECRAFTCLIENT.options;
         Helper65 var25 = new Helper65(this, var26);
         var12.input = var25;
      }
   }

   @Override
   protected void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
         GameOptions var7 = MINECRAFTCLIENT.options;
         KeyboardInput var2 = new KeyboardInput(var7);
         var6.input = var2;
      }
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      LivingEntity var4 = var1.getLivingEntity372();
      ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
      if (var4 == var6) {
         this.execute53();
      }
   }

   @EventListener
   public void onKeyboardOnKeyEvent(KeyboardOnKeyEvent var1) {
      if (var1.method77() != 2) {
         int var7 = var1.method76();
         int var21 = this.config2.getValue().method76();
         if (var7 == var21) {
            if (!this.config6.getValue()) {
               Freecam var13 = this;
               boolean var28;
               if (var1.method77() == 1) {
                  var28 = true;
               } else {
                  var28 = false;
               }

               var13.flag = var28;
            } else if (var1.method77() == 1) {
               Freecam var16 = this;
               boolean var27;
               if (!this.flag) {
                  var27 = true;
               } else {
                  var27 = false;
               }

               var16.flag = var27;
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.execute53();
   }

   @EventListener
   public void onCameraUpdatePositionEvent(CameraUpdatePositionEvent var1) {
      Vec3d var10;
      if (this.flag) {
         var10 = this.vec3d;
      } else {
         Vec3d var8 = this.vec3d9;
         Vec3d var11 = this.vec3d;
         double var13 = var1.method137();
         var10 = var8.lerp(var11, var13);
      }

      var1.setValue362(var10);
   }

   @EventListener
   public void onCameraUpdateRotationEvent(CameraUpdateRotationEvent var1) {
      float var6 = this.floatVal;
      float var7 = this.floatVal10;
      Vec2f var3 = new Vec2f(var6, var7);
      var1.setValue365(var3);
   }

   @EventListener
   public void onMouseOnUpdateEvent(MouseOnUpdateEvent var1) {
      if (!this.flag) {
         var1.cancel();
         double var8 = var1.method138();
         double var10 = var1.method139();
         this.method642(var8, var10);
      }
   }

   @EventListener
   public void onEntityCameraPositionVecEvent(EntityCameraPositionVecEvent var1) {
      Entity var4 = var1.getEntity350();
      ClientPlayerEntity var11 = MINECRAFTCLIENT.player;
      if (var4 == var11) {
         if (!this.flag) {
            Object var9 = this.config7.getValue();
            PLAYERCAMERAEnum var12 = PLAYERCAMERAEnum.CAMERA;
            if (var9 == var12) {
               Vec3d var14 = this.vec3d;
               var1.setValue362(var14);
            }
         }
      }
   }

   @EventListener
   public void onEntityGetCameraPosVecEvent(EntityGetCameraPosVecEvent var1) {
      Entity var5 = var1.getEntity350();
      ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
      if (var5 == var12) {
         if (!this.flag) {
            Object var10 = this.config7.getValue();
            PLAYERCAMERAEnum var13 = PLAYERCAMERAEnum.CAMERA;
            if (var10 == var13) {
               float var15 = this.floatVal10;
               float var17 = this.floatVal;
               Vec3d var16 = Helper109.method1425(var15, var17);
               var1.setValue362(var16);
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var13 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var13 == var3) {
         if (!this.flag && this.config8.getValue()) {
            float[] var22 = new float[2];
            float var43 = this.floatVal;
            var22[0] = var43;
            float var45 = this.floatVal10;
            var22[1] = var45;
            float[] var9 = var22;
            Vec3d var10 = this.vec3d;
            double var27 = MINECRAFTCLIENT.player.getBlockInteractionRange();
            Vec3d var42 = var10;
            float[] var46 = var9;
            HitResult var11 = Helper108.method1950(var27, var42, var46);
            Type var31 = var11.getType();
            Type var37 = Type.BLOCK;
            if (var31 == var37) {
               Vec3d var34 = MINECRAFTCLIENT.player.getEyePos();
               Vec3d var39 = var11.getPos();
               float[] var12 = Helper109.method1953(var34, var39);
               Manager8 var36 = Managers.manager8;
               float var48 = var12[0];
               float var50 = var12[1];
               Helper40 var40 = new Helper40(1, var48, var50);
               var36.setValue681(var40);
            }
         }
      }
   }

   @EventListener
   public void onWorldRenderer2IsThirdPersonEvent(WorldRenderer2IsThirdPersonEvent var1) {
      var1.cancel();
   }

   @EventListener
   public void onHeldItemRendererRenderFirstPersonIteEvent2(HeldItemRendererRenderFirstPersonIteEvent2 var1) {
      var1.cancel();
   }

   @EventListener
   public void onGameRendererBobViewEvent(GameRendererBobViewEvent var1) {
      if (this.flag) {
         var1.cancel();
      }
   }

   public float method1511(boolean var1, boolean var2) {
      if (var1 == var2) {
         return 0.0F;
      }

      float var7;
      if (var1) {
         var7 = 1.0F;
      } else {
         var7 = -1.0F;
      }

      return var7;
   }

   public Vec2f method1512(float var1, float var2, float var3) {
      label21: {
         if (var2 == 0.0F) {
            if (var3 == 0.0F) {
               return Vec2f.ZERO;
            }

            float var15 = var2;
            float var26 = 0.0F;
            float var105;
            int var16 = (var105 = var15 - var26) == 0.0F ? 0 : (var105 < 0.0F ? -1 : 1);
            if (var16 == 0) {
               break label21;
            }
         } else {
            float var102 = var2;
            float var104 = 0.0F;
            float var106;
            int var103 = (var106 = var102 - var104) == 0.0F ? 0 : (var106 < 0.0F ? -1 : 1);
            if (var103 == 0) {
               break label21;
            }
         }

         if (var3 != 0.0F) {
            float var19 = var2;
            float var32 = (float)Math.sin(0.7853981633974483);
            var2 = var19 * var32;
            float var21 = var3;
            float var37 = (float)Math.cos(0.7853981633974483);
            var3 = var21 * var37;
         }
      }

      double var39 = var2 * var1;
      double var62 = -Math.sin(Math.toRadians(this.floatVal));
      double var41 = var39 * var62;
      double var66 = var3 * var1;
      double var90 = Math.cos(Math.toRadians(this.floatVal));
      double var68 = var66 * var90;
      float var45 = (float)(var41 + var68);
      double var48 = var2 * var1;
      double var77 = Math.cos(Math.toRadians(this.floatVal));
      double var50 = var48 * var77;
      double var81 = var3 * var1;
      double var100 = -Math.sin(Math.toRadians(this.floatVal));
      double var83 = var81 * var100;
      float var54 = (float)(var50 - var83);
      return new Vec2f(var45, var54);
   }

   private void method642(double var1, double var3) {
      float var10 = (float)var3 * 0.15F;
      float var11 = (float)var1 * 0.15F;
      float var22 = this.floatVal10;
      float var8 = var10;
      float var23 = var22 + var8;
      this.floatVal10 = var23;
      float var24 = this.floatVal;
      float var29 = var11;
      float var25 = var24 + var29;
      this.floatVal = var25;
      float var28 = MathHelper.clamp(this.floatVal10, -90.0F, 90.0F);
      this.floatVal10 = var28;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }

   public Vec3d getVec3d374() {
      return this.vec3d9;
   }

   public float[] method1110() {
      float[] var4 = new float[2];
      float var6 = this.floatVal;
      var4[0] = var6;
      float var8 = this.floatVal10;
      var4[1] = var8;
      return var4;
   }
}
