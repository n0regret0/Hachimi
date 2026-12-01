package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NORMALPACKETEnum5;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityDismountVehicleEvent;
import net.hachimi.client.impl.event.LivingEntityTravelPreEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent;
import net.hachimi.client.mixin.VehicleMoveC2SPacketAccessor;
import net.hachimi.client.util.Helper106;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BoatFly extends Toggle {
   Config<Float> config1;
   Config<Float> config2;
   Config<NORMALPACKETEnum5> config6;
   Config<Boolean> config7;
   Config<Float> config8;
   Config<Float> config9;
   private double doubleVal;
   private double doubleVal10;
   private boolean flag;
   private int intVal;
   private boolean flag11;

   public BoatFly() {
      super("BoatFly", "Allows you fly with entities", COMBATMISCEnum.MOVEMENT);
      Float var71 = 0.1F;
      Float var92 = 2.5F;
      Float var105 = 10.0F;
      NumberConfig var32 = new NumberConfig<>("Speed", "The horizontal flight speed", var71, var92, var105);
      Config var19 = this.register(var32);
      this.config1 = var19;
      Float var75 = 0.1F;
      Float var95 = 1.0F;
      Float var107 = 5.0F;
      NumberConfig var33 = new NumberConfig<>("VerticalSpeed", "The vertical flight speed", var75, var95, var107);
      Config var21 = this.register(var33);
      this.config2 = var21;
      NORMALPACKETEnum5 var78 = NORMALPACKETEnum5.NORMAL;
      NORMALPACKETEnum5[] var97 = NORMALPACKETEnum5.values();
      EnumConfig var34 = new EnumConfig<>("AntiKick", "Prevents vanilla flight detection", var78, var97);
      Config var23 = this.register(var34);
      this.config6 = var23;
      Boolean var82 = false;
      BooleanConfig var35 = new BooleanConfig("Accelerate", "Accelerate as you fly", var82);
      Config var25 = this.register(var35);
      this.config7 = var25;
      Float var86 = 0.01F;
      Float var101 = 0.2F;
      Float var109 = 1.0F;
      NumberConfig var36 = new NumberConfig<>("AccelerateSpeed", "Speed to accelerate as", var86, var101, var109, () -> this.config7.getValue());
      Config var27 = this.register(var36);
      this.config8 = var27;
      Float var90 = 1.0F;
      Float var104 = 5.0F;
      Float var111 = 10.0F;
      NumberConfig var37 = new NumberConfig<>("MaxSpeed", "Max speed to accelerate to", var90, var104, var111, () -> this.config7.getValue());
      Config var29 = this.register(var37);
      this.config9 = var29;
   }

   @Override
   public void execute54() {
      this.doubleVal = 0.0;
   }

   @Override
   public void onDisable() {
      this.flag11 = false;
   }

   @EventListener
   public void onLivingEntityTravelPreEvent(LivingEntityTravelPreEvent var1) {
      if (var1.isFlag84() && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.getVehicle() != null) {
         int var12 = var1.getLivingEntity372().getId();
         int var16 = MINECRAFTCLIENT.player.getVehicle().getId();
         if (var12 == var16) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityDismountVehicleEvent(ClientPlayerEntityDismountVehicleEvent var1) {
      if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onPlayerEntityTravelHeadEvent(PlayerEntityTravelHeadEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.getVehicle() != null) {
         Entity var9 = MINECRAFTCLIENT.player.getVehicle();
         if (this.config7.getValue()) {
            if (Helper106.isFlag84()) {
               if (var9.horizontalCollision) {
                  BoatFly var131 = this;
                  double var192 = 0.0;
                  var131.doubleVal = var192;
               }
            } else {
               BoatFly var341 = this;
               double var345 = 0.0;
               var341.doubleVal = var345;
            }

            double var195 = this.doubleVal;
            double var276 = this.config8.getValue().floatValue();
            double var197 = var195 + var276;
            this.doubleVal = var197;
            double var134 = this.doubleVal;
            double var235 = this.config9.getValue().floatValue();
            if (var134 > var235) {
               double var204 = this.config9.getValue().floatValue();
               this.doubleVal = var204;
            }
         } else {
            double var142 = this.config1.getValue().floatValue();
            this.doubleVal = var142;
         }

         Entity var35 = var9;
         float var146 = MINECRAFTCLIENT.player.getYaw();
         var35.setYaw(var146);
         if (var9 instanceof LlamaEntity var40) {
            float var149 = MINECRAFTCLIENT.player.getYaw();
            var40.headYaw = var149;
         }

         boolean var313 = false;
         if (this.flag) {
            int var151 = this.intVal + 1;
            this.intVal = var151;
            if (this.intVal >= 20) {
               Object var49 = this.config6.getValue();
               NORMALPACKETEnum5 var153 = NORMALPACKETEnum5.PACKET;
               if (var49 == var153) {
                  this.flag11 = true;
               } else {
                  Object var126 = this.config6.getValue();
                  NORMALPACKETEnum5 var188 = NORMALPACKETEnum5.NORMAL;
                  if (var126 == var188) {
                     Entity var127 = var9;
                     double var190 = var9.getX();
                     double var269 = var9.getY() - 0.0313;
                     double var311 = var9.getZ();
                     var127.setPosition(var190, var269, var311);
                  }
               }

               this.intVal = 0;
               this.flag = false;
               Entity var53 = var9;
               double var159 = var9.getVelocity().x;
               double var288 = var9.getVelocity().z;
               var53.setVelocity(var159, 0.0, var288);
               var313 = true;
            }
         }

         if (!var313) {
            Entity var56 = var9;
            double var163 = var9.getVelocity().x;
            double var292 = var9.getVelocity().z;
            var56.setVelocity(var163, 0.0, var292);
            if (MINECRAFTCLIENT.options.jumpKey.isPressed()) {
               Entity var61 = var9;
               double var167 = var9.getVelocity().x;
               double var244 = this.config2.getValue().floatValue();
               double var296 = var9.getVelocity().z;
               var61.setVelocity(var167, var244, var296);
            } else if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
               Entity var118 = var9;
               double var182 = var9.getVelocity().x;
               double var257 = this.config2.getValue().floatValue();
               double var302 = var9.getVelocity().z;
               var118.setVelocity(var182, var257, var302);
            }
         } else if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
            Entity var123 = var9;
            double var186 = var9.getVelocity().x;
            double var264 = this.config2.getValue().floatValue();
            double var306 = var9.getVelocity().z;
            var123.setVelocity(var186, var264, var306);
         }

         double var172 = Math.max(this.doubleVal, 0.2872999906539917);
         this.doubleVal = var172;
         float var11 = MINECRAFTCLIENT.player.input.movementForward;
         float var12 = MINECRAFTCLIENT.player.input.movementSideways;
         float var13 = MINECRAFTCLIENT.player.getYaw();
         if (var11 == 0.0F) {
            if (var12 != 0.0F) {
               float var78 = var13;
               float var176 = 90.0F;
               float var79 = var78 + var176;
               double var80 = var79;
               double var82 = Math.toRadians(var80);
               double var84 = Math.cos(var82);
               double var14 = var84;
               float var86 = var13;
               float var177 = 90.0F;
               float var87 = var86 + var177;
               double var88 = var87;
               double var90 = Math.toRadians(var88);
               double var92 = Math.sin(var90);
               double var16 = var92;
               float var94 = var11;
               double var95 = var94;
               BoatFly var206 = this;
               double var207 = var206.doubleVal;
               double var97 = var95 * var207;
               double var209 = var14;
               double var99 = var97 * var209;
               float var211 = var12;
               double var212 = var211;
               BoatFly var7 = this;
               double var278 = var7.doubleVal;
               double var214 = var212 * var278;
               double var280 = var16;
               double var216 = var214 * var280;
               double var101 = var99 + var216;
               double var18 = var101;
               float var103 = var11;
               double var104 = var103;
               BoatFly var218 = this;
               double var219 = var218.doubleVal;
               double var106 = var104 * var219;
               double var221 = var16;
               double var108 = var106 * var221;
               float var223 = var12;
               double var224 = var223;
               BoatFly var282 = this;
               double var283 = var282.doubleVal;
               double var226 = var224 * var283;
               double var285 = var14;
               double var228 = var226 * var285;
               double var110 = var108 - var228;
               double var20 = var110;
               Entity var112 = var9;
               double var178 = var18;
               Entity var248 = var9;
               Vec3d var249 = var248.getVelocity();
               double var250 = var249.y;
               double var298 = var20;
               var112.setVelocity(var178, var250, var298);
               PlayerEntityTravelHeadEvent var113 = var1;
               var113.cancel();
            }
         } else {
            float var319 = var13;
            float var342 = 90.0F;
            float var320 = var319 + var342;
            double var321 = var320;
            double var322 = Math.toRadians(var321);
            double var323 = Math.cos(var322);
            double var315 = var323;
            float var324 = var13;
            float var343 = 90.0F;
            float var325 = var324 + var343;
            double var326 = var325;
            double var327 = Math.toRadians(var326);
            double var328 = Math.sin(var327);
            double var316 = var328;
            float var329 = var11;
            double var330 = var329;
            BoatFly var346 = this;
            double var347 = var346.doubleVal;
            double var331 = var330 * var347;
            double var348 = var315;
            double var332 = var331 * var348;
            float var349 = var12;
            double var350 = var349;
            BoatFly var314 = this;
            double var363 = var314.doubleVal;
            double var351 = var350 * var363;
            double var364 = var316;
            double var352 = var351 * var364;
            double var333 = var332 + var352;
            double var317 = var333;
            float var334 = var11;
            double var335 = var334;
            BoatFly var353 = this;
            double var354 = var353.doubleVal;
            double var336 = var335 * var354;
            double var355 = var316;
            double var337 = var336 * var355;
            float var356 = var12;
            double var357 = var356;
            BoatFly var365 = this;
            double var366 = var365.doubleVal;
            double var358 = var357 * var366;
            double var367 = var315;
            double var359 = var358 * var367;
            double var338 = var337 - var359;
            double var318 = var338;
            Entity var339 = var9;
            double var344 = var317;
            Entity var360 = var9;
            Vec3d var361 = var360.getVelocity();
            double var362 = var361.y;
            double var368 = var318;
            var339.setVelocity(var344, var362, var368);
            PlayerEntityTravelHeadEvent var340 = var1;
            var340.cancel();
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.getVehicle() != null) {
         Entity var7 = MINECRAFTCLIENT.player.getVehicle();
         if (var1.getPacket417() instanceof VehicleMoveC2SPacket var9) {
            Object var27 = this.config6.getValue();
            NORMALPACKETEnum5 var3 = NORMALPACKETEnum5.OFF;
            if (var27 != var3) {
               double var10 = var9.getY();
               if (this.flag11) {
                  VehicleMoveC2SPacketAccessor var34 = (VehicleMoveC2SPacketAccessor)(Object)var9;
                  double var57 = this.doubleVal10 - 0.04;
                  var34.hookSetY(var57);
                  this.flag11 = false;
               } else {
                  VehicleMoveC2SPacket var4 = var9;
                  Entity var65 = var7;
                  boolean var62 = this.method1373(var4, var65);
                  this.flag = var62;
                  double var63 = var10;
                  this.doubleVal10 = var63;
               }
            }
         }

         Packet var66 = var1.getPacket417();
         if (var66 instanceof ClientCommandC2SPacket) {
            Mode var43 = ((ClientCommandC2SPacket)var66).getMode();
            Mode var60 = Mode.PRESS_SHIFT_KEY;
            if (var43 == var60 && MINECRAFTCLIENT.player.getVehicle() != null && !MINECRAFTCLIENT.player.getVehicle().isOnGround()) {
               var1.cancel();
            }
         }
      }
   }

   private boolean method1373(VehicleMoveC2SPacket var1, Entity var2) {
      double var11 = MathHelper.clamp(var1.getY(), -2.0E7, 2.0E7);
      double var22 = this.doubleVal10;
      if (var11 - var22 >= -0.03125) {
         if (var2.groundCollision) {
            return false;
         }

         if (this.method576(var2)) {
            return true;
         }
      }

      return false;
   }

   private boolean method576(Entity var1) {
      Box var9 = var1.getBoundingBox().expand(0.0625).stretch(0.0, -0.55, 0.0);
      World var15 = var1.getWorld();
      Box var21 = var9;
      return var15.getStatesInBox(var21).allMatch(AbstractBlockState::isAir);
   }
}
