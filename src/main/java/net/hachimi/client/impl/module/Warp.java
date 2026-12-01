package net.hachimi.client.impl.module;

import java.util.Queue;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.HOLDINSTANTEnum;
import net.hachimi.client.api.enums.PLAINALTERNATIVEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.manager.Manager11;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper62;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;

public class Warp extends Toggle {
   private static Warp warpModule;
   public final Config<PLAINALTERNATIVEEnum> config1;
   public final Config<Integer> config2;
   public final Config<Integer> config6;
   public final Config<Integer> config7;
   public final Config<HOLDINSTANTEnum> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Helper62 helper62;
   public boolean flag;
   public volatile int intVal;
   private static final String a = "Error in hash";

   public Warp() {
      super("Warp", "Allows you to dash forward after standing still for a certain amount of time.", COMBATMISCEnum.MOVEMENT);
      PLAINALTERNATIVEEnum var92 = PLAINALTERNATIVEEnum.PLAIN;
      PLAINALTERNATIVEEnum[] var120 = PLAINALTERNATIVEEnum.values();
      EnumConfig var41 = new EnumConfig<>("Mode", "The warp mode", var92, var120);
      Config var23 = this.register(var41);
      this.config1 = var23;
      Integer var96 = 1;
      Integer var123 = 2;
      Integer var137 = 50;
      NumberConfig var42 = new NumberConfig<>("Boost", "Tick multiplier while warping", var96, var123, var137);
      Config var25 = this.register(var42);
      this.config2 = var25;
      Integer var100 = 1;
      Integer var126 = 20;
      Integer var139 = 100;
      NumberConfig var43 = new NumberConfig<>("Charge", "Max stored ticks", var100, var126, var139);
      Config var27 = this.register(var43);
      this.config6 = var27;
      Integer var104 = 1;
      Integer var129 = 1;
      Integer var141 = 4;
      NumberConfig var44 = new NumberConfig<>("ChargeSpeed", "Ticks stored per tick while standing still", var104, var129, var141, () -> {
         Object var4 = this.config1.getValue();
         PLAINALTERNATIVEEnum var2 = PLAINALTERNATIVEEnum.PLAIN;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var29 = this.register(var44);
      this.config7 = var29;
      HOLDINSTANTEnum var107 = HOLDINSTANTEnum.NONE;
      HOLDINSTANTEnum[] var131 = HOLDINSTANTEnum.values();
      EnumConfig var45 = new EnumConfig<>("Recharge", "How the charge is refilled", var107, var131, () -> {
         Object var4 = this.config1.getValue();
         PLAINALTERNATIVEEnum var2 = PLAINALTERNATIVEEnum.PLAIN;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var31 = this.register(var45);
      this.config8 = var31;
      Boolean var111 = false;
      BooleanConfig var46 = new BooleanConfig("FakeLag", "Enables FakeLag while warping", var111);
      Config var33 = this.register(var46);
      this.config9 = var33;
      Boolean var115 = false;
      BooleanConfig var47 = new BooleanConfig("DisableGround", "Only lags while on the ground", var115, () -> this.config9.getValue());
      Config var35 = this.register(var47);
      this.config10 = var35;
      Boolean var119 = false;
      BooleanConfig var48 = new BooleanConfig("AutoDisable", "Disables once the charge is used up", var119);
      Config var37 = this.register(var48);
      this.config11 = var37;
      warpModule = this;
      Helper62 var38 = new Helper62(this);
      this.helper62 = var38;
   }

   public static Warp getWarpModule1460() {
      return warpModule;
   }

   public int method76() {
      Object var4 = this.config1.getValue();
      PLAINALTERNATIVEEnum var2 = PLAINALTERNATIVEEnum.ALTERNATIVE;
      int var8;
      if (var4 == var2) {
         var8 = this.helper62.queue.size();
      } else {
         var8 = this.intVal;
      }

      return var8;
   }

   public int method77() {
      return this.config6.getValue();
   }

   @Override
   public String getModuleData() {
      return String.valueOf(this.method76());
   }

   @Override
   public void execute54() {
      this.flag = false;
      Object var5 = this.config8.getValue();
      HOLDINSTANTEnum var7 = HOLDINSTANTEnum.INSTANT;
      if (var5 == var7) {
         int var12 = this.config6.getValue();
         this.intVal = var12;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void onDisable() {
      this.setValue416(false);
      Managers.manager11.setValue743(this);
      Object var7 = this.config1.getValue();
      PLAINALTERNATIVEEnum var28 = PLAINALTERNATIVEEnum.ALTERNATIVE;
      if (var7 == var28 && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         label36: {
            try {
               Warp var12 = this;
               Helper62 var13 = var12.helper62;
               Queue var14 = var13.queue;
               boolean var15 = var14.isEmpty();
               if (var15) {
                  break label36;
               }
            } catch (Exception var32) {
               break label36;
            }

            while (true) {
               try {
                  Packet var3 = this.helper62.queue.poll();
                  if (var3 != null) {
                     SingleplayerManager var22 = Managers.singleplayerManager;
                     Packet var29 = var3;
                     var22.setValue613(var29);
                  }
               } catch (Exception var33) {
                  break;
               }

               try {
                  Warp var34 = this;
                  Helper62 var35 = var34.helper62;
                  Queue var36 = var35.queue;
                  boolean var37 = var36.isEmpty();
                  if (var37) {
                     break;
                  }
               } catch (Exception var31) {
                  break;
               }
            }
         }

         this.helper62.queue.clear();
      }
   }

   private void execute59() {
      if (!this.isFlag87()) {
         Managers.manager11.setValue743(this);
         this.setValue416(false);
         this.flag = false;
      } else {
         label50: {
            if (this.intVal != 0) {
               if (!this.flag) {
                  if (this.intVal > 0) {
                     if (this.config9.getValue()) {
                        Blink var4 = Blink.getBlinkModule1255();
                        boolean var47;
                        if (var4 != null) {
                           if (var4.isFlag84()) {
                              var47 = true;
                           } else {
                              var47 = false;
                           }
                        } else {
                           var47 = false;
                        }

                        boolean var5 = var47;
                        boolean var6 = true;
                        if (!MINECRAFTCLIENT.player.isOnGround()) {
                           boolean var43;
                           if (!this.config10.getValue()) {
                              var43 = true;
                           } else {
                              var43 = false;
                           }

                           var6 = var43;
                        }

                        boolean var52 = var6;
                        this.setValue416(var52);
                        if (!var5) {
                           return;
                        }
                     }

                     Manager11 var46 = Managers.manager11;
                     float var58 = this.config2.getValue().intValue();
                     var46.method744(this, var58);
                  }

                  return;
               }

               Manager11 var15 = Managers.manager11;
               Warp var50 = this;
               var15.setValue743(var50);
               Warp var16 = this;
               Config var17 = var16.config11;
               Object var18 = var17.getValue();
               Boolean var19 = (Boolean)var18;
               boolean var20 = var19;
               if (!var20) {
                  break label50;
               }
            } else {
               Manager11 var59 = Managers.manager11;
               Warp var65 = this;
               var59.setValue743(var65);
               Warp var60 = this;
               Config var61 = var60.config11;
               Object var62 = var61.getValue();
               Boolean var63 = (Boolean)var62;
               boolean var64 = var63;
               if (!var64) {
                  break label50;
               }
            }

            this.execute51();
         }

         this.setValue416(false);
      }
   }

   private void execute60() {
      label35: {
         label38: {
            if (!this.helper62.queue.isEmpty()) {
               if (this.isFlag415()) {
                  Manager11 var10 = Managers.manager11;
                  float var39 = this.config2.getValue().intValue();
                  var10.method744(this, var39);
                  Packet var4 = this.helper62.queue.poll();
                  if (var4 != null) {
                     SingleplayerManager var17 = Managers.singleplayerManager;
                     Packet var32 = var4;
                     var17.setValue613(var32);
                  }

                  return;
               }

               Warp var18 = this;
               Helper62 var19 = var18.helper62;
               Queue var20 = var19.queue;
               boolean var21 = var20.isEmpty();
               if (var21) {
                  break label38;
               }
            } else {
               Warp var40 = this;
               Helper62 var41 = var40.helper62;
               Queue var42 = var41.queue;
               boolean var43 = var42.isEmpty();
               if (var43) {
                  break label38;
               }
            }

            if (!this.flag) {
               Managers.manager11.setValue743(this);
               return;
            }

            Manager11 var24 = Managers.manager11;
            Warp var33 = this;
            var24.setValue743(var33);
            Warp var25 = this;
            Config var26 = var25.config11;
            Object var27 = var26.getValue();
            Boolean var28 = (Boolean)var27;
            boolean var29 = var28;
            if (!var29) {
               return;
            }
            break label35;
         }

         Manager11 var44 = Managers.manager11;
         Warp var50 = this;
         var44.setValue743(var50);
         Warp var45 = this;
         Config var46 = var45.config11;
         Object var47 = var46.getValue();
         Boolean var48 = (Boolean)var47;
         boolean var49 = var48;
         if (!var49) {
            return;
         }
      }

      this.execute51();
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Object var11 = this.config1.getValue();
            PLAINALTERNATIVEEnum var14 = PLAINALTERNATIVEEnum.ALTERNATIVE;
            if (var11 == var14) {
               this.execute60();
            } else {
               this.execute59();
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket) {
         this.flag = true;
      }
   }

   private void setValue416(boolean var1) {
      if (this.config9.getValue()) {
         if (MINECRAFTCLIENT.player != null) {
            Blink var4 = Blink.getBlinkModule1255();
            if (var4 != null && var4.isFlag84() != var1) {
               if (var1) {
                  var4.execute52();
               } else {
                  var4.execute53();
               }
            }
         }
      }
   }

   public boolean isFlag87() {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      Vec3d var13 = MINECRAFTCLIENT.player.getPos();
      double var19 = MINECRAFTCLIENT.player.prevX;
      double var22 = MINECRAFTCLIENT.player.prevY;
      double var25 = MINECRAFTCLIENT.player.prevZ;
      boolean var17;
      if (var13.squaredDistanceTo(var19, var22, var25) > 0.0) {
         var17 = true;
      } else {
         var17 = false;
      }

      return var17;
   }

   public boolean isFlag415() {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      if (MINECRAFTCLIENT.player.input != null) {
         if (MINECRAFTCLIENT.player.input.getMovementInput().length() > 0.0F) {
            return true;
         }

         MinecraftClient var15 = MINECRAFTCLIENT;
         ClientPlayerEntity var16 = var15.player;
         double var17 = var16.getX();
         MinecraftClient var3 = MINECRAFTCLIENT;
         ClientPlayerEntity var38 = var3.player;
         double var39 = var38.prevX;
         double var19 = var17 - var39;
         double var41 = 0.0;
         double var62;
         int var21 = (var62 = var19 - var41) == 0.0 ? 0 : (var62 < 0.0 ? -1 : 1);
         if (var21 != 0) {
            return true;
         }
      } else {
         MinecraftClient var54 = MINECRAFTCLIENT;
         ClientPlayerEntity var55 = var54.player;
         double var56 = var55.getX();
         MinecraftClient var53 = MINECRAFTCLIENT;
         ClientPlayerEntity var59 = var53.player;
         double var60 = var59.prevX;
         double var57 = var56 - var60;
         double var61 = 0.0;
         double var63;
         int var58 = (var63 = var57 - var61) == 0.0 ? 0 : (var63 < 0.0 ? -1 : 1);
         if (var58 != 0) {
            return true;
         }
      }

      double var24 = MINECRAFTCLIENT.player.getY();
      double var45 = MINECRAFTCLIENT.player.prevY;
      if (var24 - var45 == 0.0) {
         double var31 = MINECRAFTCLIENT.player.getZ();
         double var51 = MINECRAFTCLIENT.player.prevZ;
         boolean var36;
         if (var31 - var51 != 0.0) {
            var36 = true;
         } else {
            var36 = false;
         }

         return var36;
      } else {
         return true;
      }
   }

   public boolean isFlag764() {
      return this.isFlag87();
   }

   public PLAINALTERNATIVEEnum getPLAINALTERNATIVEEnum1461() {
      return this.config1.getValue();
   }

   public int method396() {
      return this.config2.getValue();
   }

   public int method397() {
      return this.config7.getValue();
   }

   public HOLDINSTANTEnum getHOLDINSTANTEnum1462() {
      return this.config8.getValue();
   }
}
