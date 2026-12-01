package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.VANILLASTATICEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.manager.Manager10;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;

public class Flight extends Toggle {
   private static Flight flightModule;
   Config<VANILLASTATICEnum> config1;
   Config<Float> config2;
   Config<Float> config6;
   Config<Float> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Float> config10;
   Config<Float> config11;
   private boolean flag;
   private boolean flag12;
   private boolean flag13;
   private float floatVal;
   private long longVal;
   private int intVal;
   private VANILLASTATICEnum vANILLASTATICEnum;

   public Flight() {
      super("Flight", "Allows the player to fly in survival", COMBATMISCEnum.MOVEMENT);
      VANILLASTATICEnum var89 = VANILLASTATICEnum.VANILLA;
      VANILLASTATICEnum[] var118 = VANILLASTATICEnum.values();
      EnumConfig var39 = new EnumConfig<>("Mode", "The mode for flight", var89, var118);
      Config var22 = this.register(var39);
      this.config1 = var22;
      Float var93 = 0.1F;
      Float var121 = 1.0F;
      Float var140 = 10.0F;
      NumberConfig var40 = new NumberConfig<>("Speed", "The horizontal flight speed", var93, var121, var140);
      Config var24 = this.register(var40);
      this.config2 = var24;
      Float var97 = 0.0F;
      Float var124 = 1.0F;
      Float var142 = 5.0F;
      NumberConfig var41 = new NumberConfig<>("Vertical", "The vertical flight speed", var97, var124, var142, () -> {
         Object var4 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.STATIC;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var26 = this.register(var41);
      this.config6 = var26;
      Float var101 = 0.0F;
      Float var127 = 0.0F;
      Float var144 = 5.0F;
      NumberConfig var42 = new NumberConfig<>("Glide", "Downward drift while idle", var101, var127, var144, () -> {
         Object var4 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.STATIC;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var28 = this.register(var42);
      this.config7 = var28;
      Boolean var105 = false;
      BooleanConfig var43 = new BooleanConfig("AntiKick", "Prevents vanilla flight detection", var105, () -> {
         Object var4 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.STATIC;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var30 = this.register(var43);
      this.config8 = var30;
      Boolean var109 = false;
      BooleanConfig var44 = new BooleanConfig("Accelerate", "Accelerate as you fly", var109, () -> {
         Object var4 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.JETPACK;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var32 = this.register(var44);
      this.config9 = var32;
      Float var113 = 0.0F;
      Float var136 = 1.0F;
      Float var146 = 5.0F;
      NumberConfig var45 = new NumberConfig<>("StartSpeed", "Speed to start accelerating from", var113, var136, var146, () -> {
         Object var4 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.JETPACK;
         boolean var11;
         if (var4 != var2 && this.config9.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var34 = this.register(var45);
      this.config10 = var34;
      Float var117 = 0.1F;
      Float var139 = 1.0F;
      Float var148 = 10.0F;
      NumberConfig var46 = new NumberConfig<>("Time", "Seconds to reach full speed", var117, var139, var148, () -> {
         Object var4 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.JETPACK;
         boolean var11;
         if (var4 != var2) {
            if (this.config9.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var36 = this.register(var46);
      this.config11 = var36;
      flightModule = this;
   }

   public static Flight getFlightModule1387() {
      return flightModule;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void execute54() {
      VANILLASTATICEnum var12 = this.config1.getValue();
      this.vANILLASTATICEnum = var12;
      if (MINECRAFTCLIENT.player != null) {
         VANILLASTATICEnum var6 = this.vANILLASTATICEnum;
         VANILLASTATICEnum var13 = VANILLASTATICEnum.VANILLA;
         if (var6 == var13) {
            this.execute60();
         }
      }

      long var14 = System.currentTimeMillis();
      this.longVal = var14;
      this.intVal = 0;
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            Flight var12 = this;
            boolean var13 = false;
            var12.flag = var13;
         } else {
            Object var8 = this.config1.getValue();
            VANILLASTATICEnum var2 = VANILLASTATICEnum.VANILLA;
            if (var8 == var2) {
               this.execute61();
            }
         }
      } else {
         Flight var10 = this;
         boolean var11 = false;
         var10.flag = var11;
      }
   }

   private void execute59() {
      VANILLASTATICEnum var3 = this.config1.getValue();
      VANILLASTATICEnum var7 = var3;
      VANILLASTATICEnum var12 = this.vANILLASTATICEnum;
      if (var7 != var12) {
         VANILLASTATICEnum var13 = var3;
         this.vANILLASTATICEnum = var13;
         VANILLASTATICEnum var9 = var3;
         VANILLASTATICEnum var14 = VANILLASTATICEnum.VANILLA;
         if (var9 == var14) {
            this.execute60();
         } else {
            this.execute61();
         }
      }
   }

   private double method138() {
      if (this.config9.getValue()) {
         Object var12 = this.config1.getValue();
         VANILLASTATICEnum var2 = VANILLASTATICEnum.JETPACK;
         if (var12 != var2) {
            double var25 = this.config2.getValue().floatValue();
            double var33 = this.config10.getValue().floatValue();
            double var39 = this.config11.getValue().floatValue();
            long var41 = this.longVal;
            return Helper106.method1942(var25, var33, var39, var41);
         } else {
            Flight var43 = this;
            Config var44 = var43.config2;
            Object var45 = var44.getValue();
            Float var46 = (Float)var45;
            float var47 = var46;
            return var47;
         }
      } else {
         Flight var13 = this;
         Config var14 = var13.config2;
         Object var15 = var14.getValue();
         Float var16 = (Float)var15;
         float var17 = var16;
         return var17;
      }
   }

   private void execute60() {
      boolean var8 = MINECRAFTCLIENT.player.getAbilities().allowFlying;
      this.flag12 = var8;
      boolean var12 = MINECRAFTCLIENT.player.getAbilities().flying;
      this.flag13 = var12;
      float var16 = MINECRAFTCLIENT.player.getAbilities().getFlySpeed();
      this.floatVal = var16;
      this.flag = true;
   }

   private void execute61() {
      if (this.flag) {
         if (MINECRAFTCLIENT.player != null) {
            PlayerAbilities var8 = MINECRAFTCLIENT.player.getAbilities();
            boolean var16 = this.flag12;
            var8.allowFlying = var16;
            PlayerAbilities var11 = MINECRAFTCLIENT.player.getAbilities();
            boolean var18 = this.flag13;
            var11.flying = var18;
            PlayerAbilities var14 = MINECRAFTCLIENT.player.getAbilities();
            float var20 = this.floatVal;
            var14.setFlySpeed(var20);
            this.flag = false;
         }
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      if (MINECRAFTCLIENT.player != null) {
         this.execute59();
         Object var11 = this.config1.getValue();
         VANILLASTATICEnum var3 = VANILLASTATICEnum.JETPACK;
         if (var11 == var3 && MINECRAFTCLIENT.player.input.jumping) {
            Manager10 var16 = Managers.manager10;
            double var21 = this.method138() * 0.1;
            var16.method640(0.0, var21, 0.0);
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         MovementType var15 = var1.getMovementType383();
         MovementType var3 = MovementType.SELF;
         if (var15 == var3) {
            if (!Helper106.isFlag86()) {
               long var52 = System.currentTimeMillis();
               this.longVal = var52;
            }

            Vec3d var8;
            label43: {
               label42: {
                  var8 = var1.getVec3d349();
                  switch ((VANILLASTATICEnum)this.config1.getValue()) {
                     case VANILLA:
                        this.execute62();
                        Flight var67 = this;
                        Config var68 = var67.config8;
                        Object var69 = var68.getValue();
                        Boolean var70 = (Boolean)var69;
                        boolean var71 = var70;
                        if (!var71) {
                           break label43;
                        }
                        break label42;
                     case STATIC:
                        this.setValue1388(var1);
                        break;
                     case SOURCE:
                        this.setValue1389(var1);
                  }

                  Flight var26 = this;
                  Config var27 = var26.config8;
                  Object var28 = var27.getValue();
                  Boolean var29 = (Boolean)var28;
                  boolean var30 = var29;
                  if (!var30) {
                     break label43;
                  }
               }

               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  double var9 = 0.04;
                  if (MINECRAFTCLIENT.player.age % 2 == 0) {
                     var9 = -var9;
                  }

                  double var56 = var1.method139();
                  double var4 = var9;
                  double var58 = var56 + var4;
                  var1.setValue360(var58);
                  Manager10 var45 = Managers.manager10;
                  double var65 = var9;
                  var45.method640(0.0, var65, 0.0);
               }
            }

            Vec3d var47 = var1.getVec3d349();
            Vec3d var62 = var8;
            if (!var47.equals(var62)) {
               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket) {
         long var3 = System.currentTimeMillis();
         this.longVal = var3;
      }
   }

   private void execute62() {
      MINECRAFTCLIENT.player.getAbilities().allowFlying = true;
      MINECRAFTCLIENT.player.getAbilities().flying = true;
      PlayerAbilities var12 = MINECRAFTCLIENT.player.getAbilities();
      float var19 = (float)(this.method138() * 0.05000000074505806);
      var12.setFlySpeed(var19);
   }

   private void setValue1388(ClientPlayerEntityMoveEvent var1) {
      double var9 = this.config6.getValue().floatValue();
      if (MINECRAFTCLIENT.player.input.jumping) {
         int var96 = this.intVal + 1;
         this.intVal = var96;
         if (this.config8.getValue()) {
            if (this.intVal >= 17) {
               var9 = -0.15;
            }

            if (this.intVal >= 21) {
               this.intVal = 0;
            }
         }

         double var100 = var9;
         var1.setValue360(var100);
         Manager10 var67 = Managers.manager10;
         double var102 = var9;
         var67.setValue360(var102);
      } else if (MINECRAFTCLIENT.player.input.sneaking) {
         double var89 = -var9;
         var1.setValue360(var89);
         Manager10 var52 = Managers.manager10;
         double var93 = -var9;
         var52.setValue360(var93);
      } else {
         double var29;
         if (MINECRAFTCLIENT.player.isOnGround()) {
            var29 = MINECRAFTCLIENT.player.getVelocity().y;
         } else {
            var29 = 0.0;
         }

         float var11 = (float)var29;
         double var68 = var11;
         var1.setValue360(var68);
         Manager10 var33 = Managers.manager10;
         double var71 = var11;
         var33.setValue360(var71);
         if (!MINECRAFTCLIENT.player.verticalCollision && this.config7.getValue() != 0.0F) {
            Manager10 var43 = Managers.manager10;
            double var109 = this.config7.getValue().floatValue();
            var43.method640(0.0, var109, 0.0);
            double var79 = MINECRAFTCLIENT.player.getVelocity().y;
            var1.setValue360(var79);
         }
      }

      double var82 = this.method138();
      double[] var119 = Helper106.method1941(var1, var82);
      Manager10 var47 = Managers.manager10;
      double var85 = var119[0];
      double var114 = MINECRAFTCLIENT.player.getVelocity().y;
      double var117 = var119[1];
      var47.method381(var85, var114, var117);
   }

   private void setValue1389(ClientPlayerEntityMoveEvent var1) {
      double var7 = this.method138();
      double var3 = var7;
      double[] var16 = Helper106.method1941(var1, var3);
      if (Helper106.isFlag86()) {
         double var9 = Math.signum(MINECRAFTCLIENT.player.input.movementForward);
         double var11 = Math.toRadians(MINECRAFTCLIENT.player.getPitch());
         double var34 = var9;
         double var42 = Math.sin(var11);
         double var36 = var34 * var42;
         double var44 = var7;
         double var38 = var36 * var44;
         var1.setValue360(var38);
      } else {
         var1.setValue360(0.0);
      }
   }
}
