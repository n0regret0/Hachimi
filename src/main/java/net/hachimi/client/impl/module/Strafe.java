package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.mixin.EntityVelocityUpdateS2CPacketAccessor;
import net.hachimi.client.mixin.ExplosionS2CPacketAccessor;
import net.hachimi.client.util.Helper106;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class Strafe extends Toggle {
   private static Strafe strafeModule;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Float> config12;
   private double doubleVal;

   public Strafe() {
      super("Strafe", "Removes sprint acceleration", COMBATMISCEnum.MOVEMENT);
      Boolean var99 = true;
      BooleanConfig var42 = new BooleanConfig("AirStatic", "Static when you are not moving", var99);
      Config var23 = this.register(var42);
      this.config1 = var23;
      Boolean var103 = true;
      BooleanConfig var43 = new BooleanConfig("Air", "Removes acceleration while in the air", var103);
      Config var25 = this.register(var43);
      this.config2 = var25;
      Boolean var107 = true;
      BooleanConfig var44 = new BooleanConfig("Downwards", "Removes acceleration while descending", var107);
      Config var27 = this.register(var44);
      this.config6 = var27;
      Boolean var111 = true;
      BooleanConfig var45 = new BooleanConfig("Speed", "Apply speed effect", var111);
      Config var29 = this.register(var45);
      this.config7 = var29;
      Boolean var115 = true;
      BooleanConfig var46 = new BooleanConfig("Slow", "Apply slow effect", var115);
      Config var31 = this.register(var46);
      this.config8 = var31;
      Boolean var119 = true;
      BooleanConfig var47 = new BooleanConfig("MotionSync", "Apply motion", var119);
      Config var33 = this.register(var47);
      this.config9 = var33;
      Boolean var123 = true;
      BooleanConfig var48 = new BooleanConfig("VelocitySync", "Apply velocity", var123);
      Config var35 = this.register(var48);
      this.config10 = var35;
      Boolean var127 = false;
      BooleanConfig var49 = new BooleanConfig("VelocityBoost", "Velocity Boost", var127);
      Config var37 = this.register(var49);
      this.config11 = var37;
      Float var131 = 0.0F;
      Float var141 = 1.0F;
      Float var142 = 5.0F;
      NumberConfig var50 = new NumberConfig<>("Amplifier", "Amplifier for velocity", var131, var141, var142, () -> this.config11.getValue());
      Config var39 = this.register(var50);
      this.config12 = var39;
      strafeModule = this;
   }

   public static Strafe getStrafeModule1441() {
      return strafeModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Vec3d var6 = MINECRAFTCLIENT.player.getVelocity();
         double var12 = var6.getX();
         double var20 = var6.getX();
         double var14 = var12 * var20;
         double var23 = var6.getZ();
         double var27 = var6.getZ();
         double var25 = var23 * var27;
         double var18 = Math.sqrt(var14 + var25);
         this.doubleVal = var18;
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (!Speed.getSpeedModule1430().isFlag84() && !Flight.getFlightModule1387().isFlag84()) {
            MovementType var24 = var1.getMovementType383();
            MovementType var3 = MovementType.SELF;
            if (var24 == var3) {
               if (!Helper106.isFlag84()) {
                  if (this.config1.getValue()) {
                     var1.cancel();
                     var1.setValue359(0.0);
                     var1.setValue361(0.0);
                  }
               } else {
                  double var10;
                  double var12;
                  label65: {
                     label64: {
                        label75: {
                           if (!MINECRAFTCLIENT.player.isOnGround()) {
                              if (!this.config2.getValue()) {
                                 return;
                              }

                              MinecraftClient var42 = MINECRAFTCLIENT;
                              ClientPlayerEntity var43 = var42.player;
                              Vec3d var44 = var43.getVelocity();
                              double var45 = var44.y;
                              double var4 = 0.0;
                              double var204;
                              int var47 = (var204 = var45 - var4) == 0.0 ? 0 : (var204 < 0.0 ? -1 : 1);
                              if (var47 >= 0) {
                                 break label75;
                              }
                           } else {
                              MinecraftClient var192 = MINECRAFTCLIENT;
                              ClientPlayerEntity var193 = var192.player;
                              Vec3d var194 = var193.getVelocity();
                              double var195 = var194.y;
                              double var191 = 0.0;
                              double var205;
                              int var196 = (var205 = var195 - var191) == 0.0 ? 0 : (var205 < 0.0 ? -1 : 1);
                              if (var196 >= 0) {
                                 break label75;
                              }
                           }

                           if (!this.config6.getValue()) {
                              return;
                           }

                           double var53 = 1.0;
                           var10 = var53;
                           double var55 = 1.0;
                           var12 = var55;
                           Strafe var57 = this;
                           Config var58 = var57.config7;
                           Object var59 = var58.getValue();
                           Boolean var60 = (Boolean)var59;
                           boolean var61 = var60;
                           if (!var61) {
                              break label65;
                           }
                           break label64;
                        }

                        double var197 = 1.0;
                        var10 = var197;
                        double var198 = 1.0;
                        var12 = var198;
                        Strafe var199 = this;
                        Config var200 = var199.config7;
                        Object var201 = var200.getValue();
                        Boolean var202 = (Boolean)var201;
                        boolean var203 = var202;
                        if (!var203) {
                           break label65;
                        }
                     }

                     ClientPlayerEntity var63 = MINECRAFTCLIENT.player;
                     RegistryEntry var135 = StatusEffects.SPEED;
                     if (var63.hasStatusEffect(var135)) {
                        ClientPlayerEntity var66 = MINECRAFTCLIENT.player;
                        RegistryEntry var136 = StatusEffects.SPEED;
                        double var175 = var66.getStatusEffect(var136).getAmplifier() + 1.0;
                        double var152 = 0.2 * var175;
                        var10 = 1.0 + var152;
                     }
                  }

                  if (this.config8.getValue()) {
                     ClientPlayerEntity var81 = MINECRAFTCLIENT.player;
                     RegistryEntry var137 = StatusEffects.SLOWNESS;
                     if (var81.hasStatusEffect(var137)) {
                        ClientPlayerEntity var84 = MINECRAFTCLIENT.player;
                        RegistryEntry var138 = StatusEffects.SLOWNESS;
                        double var179 = var84.getStatusEffect(var138).getAmplifier() + 1.0;
                        double var156 = 0.2 * var179;
                        var12 = 1.0 + var156;
                     }
                  }

                  double var158 = var10;
                  double var95 = 0.2872999906539917 * var158;
                  double var160 = var12;
                  double var188 = var95 / var160;
                  if (this.config9.getValue()) {
                     double var105 = var1.method138();
                     double var163 = var1.method138();
                     double var107 = var105 * var163;
                     double var166 = var1.method140();
                     double var182 = var1.method140();
                     double var168 = var166 * var182;
                     double var16 = Math.sqrt(var107 + var168);
                     double var113 = var188;
                     double var170 = var16;
                     var188 = Math.max(var113, var170);
                  }

                  if (this.config10.getValue()) {
                     double var122 = var188;
                     double var173 = this.doubleVal;
                     var188 = Math.max(var122, var173);
                  }

                  Speed var126 = Speed.getSpeedModule1430();
                  float var141 = (float)var188;
                  Vec2f var190 = var126.method1437(var141);
                  var1.cancel();
                  double var144 = var190.x;
                  var1.setValue359(var144);
                  double var148 = var190.y;
                  var1.setValue361(var148);
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (this.config11.getValue()) {
            Packet var8 = var1.getPacket417();
            if (var8 instanceof EntityVelocityUpdateS2CPacket var9) {
               int var47 = var9.getEntityId();
               int var78 = MINECRAFTCLIENT.player.getId();
               if (var47 != var78) {
                  return;
               }

               double var49 = var9.getVelocityX();
               double var110 = var9.getVelocityX();
               double var51 = var49 * var110;
               double var113 = var9.getVelocityZ();
               double var129 = var9.getVelocityZ();
               double var115 = var113 * var129;
               double var131 = Math.sqrt(var51 + var115);
               Speed var57 = Speed.getSpeedModule1430();
               float var81 = (float)var131;
               Vec2f var133 = var57.method1437(var81);
               EntityVelocityUpdateS2CPacketAccessor var60 = (EntityVelocityUpdateS2CPacketAccessor)(Object)var9;
               float var83 = var133.x;
               float var121 = this.config12.getValue();
               int var89 = (int)(var83 * var121 * 8000.0);
               var60.setVelocityX(var89);
               EntityVelocityUpdateS2CPacketAccessor var62 = (EntityVelocityUpdateS2CPacketAccessor)(Object)var9;
               float var91 = var133.y;
               float var126 = this.config12.getValue();
               int var97 = (int)(var91 * var126 * 8000.0);
               var62.setVelocityZ(var97);
            } else if (var8 instanceof ExplosionS2CPacket var10) {
               float var31 = var10.getPlayerVelocityX();
               float var63 = var10.getPlayerVelocityX();
               float var32 = var31 * var63;
               float var65 = var10.getPlayerVelocityZ();
               float var98 = var10.getPlayerVelocityZ();
               float var66 = var65 * var98;
               double var11 = Math.sqrt(var32 + var66);
               Speed var38 = Speed.getSpeedModule1430();
               float var69 = (float)var11;
               Vec2f var13 = var38.method1437(var69);
               ExplosionS2CPacketAccessor var41 = (ExplosionS2CPacketAccessor)(Object)var10;
               float var71 = var13.x;
               float var103 = this.config12.getValue();
               float var72 = var71 * var103;
               var41.setPlayerVelocityX(var72);
               ExplosionS2CPacketAccessor var43 = (ExplosionS2CPacketAccessor)(Object)var10;
               float var74 = var13.y;
               float var108 = this.config12.getValue();
               float var75 = var74 * var108;
               var43.setPlayerVelocityZ(var75);
            }
         }
      }
   }
}
