package net.hachimi.client.util;

import java.util.Set;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.client.mixin.PlayerInteractItemC2SPacketAccessor;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Helper111 implements Interface30 {
   public static final Helper111 HELPER111;
   public static boolean flag = false;
   public static boolean flag1 = true;
   public static boolean flag2 = false;
   public static final boolean FLAG = true;
   public static float floatVal = 0.0F;
   public static float floatVal3 = 0.0F;
   public static float floatVal4 = 0.0F;
   public static float floatVal5 = 0.0F;
   public static boolean flag6 = false;
   public static boolean flag7 = true;
   private boolean flag8 = false;

   private Helper111() {
   }

   public void execute51() {
      if (!this.flag8) {
         EventBus.INSTANCE.subscribe(this);
         this.flag8 = true;
      }
   }

   public void execute52() {
      if (this.flag8) {
         EventBus.INSTANCE.unsubscribe(this);
         this.flag8 = false;
      }
   }

   public static void execute53() {
      flag = false;
      flag6 = false;
      floatVal4 = 0.0F;
      floatVal5 = 0.0F;
      if (MINECRAFTCLIENT.player != null) {
         floatVal = MINECRAFTCLIENT.player.getYaw();
         floatVal3 = MINECRAFTCLIENT.player.getPitch();
      }
   }

   public static void method682(float var0, float var1) {
      if (flag) {
         flag6 = true;
         floatVal4 = var0;
         floatVal5 = var1;
      } else if (flag1) {
         method683(var0, var1);
      } else {
         ClientPlayNetworkHandler var10 = MINECRAFTCLIENT.getNetworkHandler();
         boolean var16 = MINECRAFTCLIENT.player.isOnGround();
         LookAndOnGround var14 = new LookAndOnGround(var0, var1, var16);
         var10.sendPacket(var14);
      }
   }

   public static void setValue362(Vec3d var0) {
      float[] var4 = method1953(MINECRAFTCLIENT.player.getEyePos(), var0);
      float var9 = var4[0];
      float var12 = var4[1];
      method682(var9, var12);
   }

   public static void setValue1966(Box var0) {
      setValue362(method1126(MINECRAFTCLIENT.player.getEyePos(), var0));
   }

   public static void execute54() {
      if (flag2) {
         if (!flag) {
            if (MINECRAFTCLIENT.player != null) {
               float var5 = floatVal;
               float var1 = floatVal3;
               method683(var5, var1);
            }
         }
      }
   }

   @EventListener(priority = -999)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (flag6 && var1.getPacket417() instanceof PlayerInteractItemC2SPacket var4) {
            PlayerInteractItemC2SPacketAccessor var15 = (PlayerInteractItemC2SPacketAccessor)(Object)var4;
            float var3 = floatVal4;
            var15.setYaw(var3);
            PlayerInteractItemC2SPacketAccessor var17 = (PlayerInteractItemC2SPacketAccessor)(Object)var4;
            float var32 = floatVal5;
            var17.setPitch(var32);
         }

         if (var1.getPacket417() instanceof PlayerMoveC2SPacket var35) {
            if (var35.changesLook()) {
               PlayerMoveC2SPacket var26 = var35;
               float var33 = floatVal;
               floatVal = var26.getYaw(var33);
               PlayerMoveC2SPacket var28 = var35;
               float var34 = floatVal3;
               floatVal3 = var28.getPitch(var34);
            }

            flag7 = var35.isOnGround();
         }
      }
   }

   @EventListener
   public void onEntityEvent(EntityEvent var1) {
      if (flag6) {
         float var3 = floatVal4;
         var1.setValue358(var3);
         float var6 = floatVal5;
         var1.setValue364(var6);
      }
   }

   @EventListener
   public void onKeyboardInputTickPreEvent(KeyboardInputTickPreEvent var1) {
      if (flag6) {
         StageEvent.EventStage var5 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var5 == var3) {
            setValue1967(var1);
         }
      }
   }

   @EventListener(priority = 999)
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var4) {
            Set var34 = var4.getFlags();
            Set var17 = var34;
            PositionFlag var3 = PositionFlag.Y_ROT;
            boolean var6 = var17.contains(var3);
            Set var19 = var34;
            PositionFlag var29 = PositionFlag.X_ROT;
            boolean var7 = var19.contains(var29);
            float var28;
            if (var6) {
               float var22 = floatVal;
               float var31 = var4.getYaw();
               var28 = var22 + var31;
            } else {
               var28 = var4.getYaw();
            }

            floatVal = var28;
            float var25;
            if (var7) {
               float var24 = floatVal3;
               float var33 = var4.getPitch();
               var25 = var24 + var33;
            } else {
               var25 = var4.getPitch();
            }

            floatVal3 = var25;
         }
      }
   }

   private static void setValue1967(KeyboardInputTickPreEvent var0) {
      float var7;
      double var8;
      float var12;
      float var13;
      label39: {
         label38: {
            float var5 = var0.getInput405().movementForward;
            float var6 = var0.getInput405().movementSideways;
            double var10;
            if (var5 == 0.0F) {
               if (var6 == 0.0F) {
                  return;
               }

               float var23 = var5;
               float var24 = Math.abs(var23);
               float var69 = var6;
               float var70 = Math.abs(var69);
               float var25 = Math.max(var24, var70);
               var7 = var25;
               float var26 = var5;
               float var71 = var6;
               float var27 = method1959(var26, var71);
               float var72 = floatVal4;
               float var28 = var27 - var72;
               float var29 = MathHelper.wrapDegrees(var28);
               double var30 = var29;
               var8 = var30;
               double var32 = var8;
               double var34 = Math.abs(var32);
               var10 = var34;
               float var36 = 0.0F;
               var12 = var36;
               float var37 = 0.0F;
               var13 = var37;
               double var38 = var10;
               double var3 = 67.5;
               double var106;
               int var40 = (var106 = var38 - var3) == 0.0 ? 0 : (var106 < 0.0 ? -1 : 1);
               if (var40 <= 0) {
                  break label38;
               }
            } else {
               float var88 = var5;
               float var89 = Math.abs(var88);
               float var102 = var6;
               float var103 = Math.abs(var102);
               float var90 = Math.max(var89, var103);
               var7 = var90;
               float var91 = var5;
               float var104 = var6;
               float var92 = method1959(var91, var104);
               float var105 = floatVal4;
               float var93 = var92 - var105;
               float var94 = MathHelper.wrapDegrees(var93);
               double var95 = var94;
               var8 = var95;
               double var96 = var8;
               double var97 = Math.abs(var96);
               var10 = var97;
               float var98 = 0.0F;
               var12 = var98;
               float var99 = 0.0F;
               var13 = var99;
               double var100 = var10;
               double var87 = 67.5;
               double var107;
               int var101 = (var107 = var100 - var87) == 0.0 ? 0 : (var107 < 0.0 ? -1 : 1);
               if (var101 <= 0) {
                  break label38;
               }
            }

            if (var10 >= 112.5) {
               var12--;
            }
            break label39;
         }

         var12++;
      }

      if (var8 >= 22.5 && var8 <= 157.5) {
         var13--;
      } else if (var8 <= -22.5 && var8 >= -157.5) {
         var13++;
      }

      Input var52 = var0.getInput405();
      float var75 = var12;
      float var85 = var7;
      float var76 = var75 * var85;
      var52.movementForward = var76;
      Input var54 = var0.getInput405();
      float var77 = var13;
      float var86 = var7;
      float var78 = var77 * var86;
      var54.movementSideways = var78;
   }

   private static float method1959(float var0, float var1) {
      float var4;
      label108: {
         label92: {
            label98: {
               label90: {
                  label99: {
                     label88: {
                        label100: {
                           label86: {
                              label101: {
                                 label84: {
                                    label102: {
                                       var4 = MINECRAFTCLIENT.player.getYaw();
                                       if (var0 == 0.0F) {
                                          if (var1 == 0.0F) {
                                             return var4;
                                          }

                                          float var12 = var0;
                                          float var54 = 0.0F;
                                          float var93;
                                          int var13 = (var93 = var12 - var54) == 0.0F ? 0 : (var93 < 0.0F ? -1 : 1);
                                          if (var13 >= 0) {
                                             break label102;
                                          }
                                       } else {
                                          float var72 = var0;
                                          float var86 = 0.0F;
                                          float var94;
                                          int var73 = (var94 = var72 - var86) == 0.0F ? 0 : (var94 < 0.0F ? -1 : 1);
                                          if (var73 >= 0) {
                                             break label102;
                                          }
                                       }

                                       if (var1 == 0.0F) {
                                          return var4 + 180.0F;
                                       }

                                       float var18 = var0;
                                       float var57 = 0.0F;
                                       float var95;
                                       int var19 = (var95 = var18 - var57) == 0.0F ? 0 : (var95 < 0.0F ? -1 : 1);
                                       if (var19 <= 0) {
                                          break label101;
                                       }
                                       break label84;
                                    }

                                    float var74 = var0;
                                    float var87 = 0.0F;
                                    float var96;
                                    int var75 = (var96 = var74 - var87) == 0.0F ? 0 : (var96 < 0.0F ? -1 : 1);
                                    if (var75 <= 0) {
                                       break label101;
                                    }
                                 }

                                 if (var1 < 0.0F) {
                                    return var4 + 45.0F;
                                 }

                                 float var24 = var0;
                                 float var60 = 0.0F;
                                 float var97;
                                 int var25 = (var97 = var24 - var60) == 0.0F ? 0 : (var97 < 0.0F ? -1 : 1);
                                 if (var25 <= 0) {
                                    break label100;
                                 }
                                 break label86;
                              }

                              float var76 = var0;
                              float var88 = 0.0F;
                              float var98;
                              int var77 = (var98 = var76 - var88) == 0.0F ? 0 : (var98 < 0.0F ? -1 : 1);
                              if (var77 <= 0) {
                                 break label100;
                              }
                           }

                           if (var1 > 0.0F) {
                              return var4 - 45.0F;
                           }

                           float var30 = var0;
                           float var63 = 0.0F;
                           float var99;
                           int var31 = (var99 = var30 - var63) == 0.0F ? 0 : (var99 < 0.0F ? -1 : 1);
                           if (var31 != 0) {
                              break label99;
                           }
                           break label88;
                        }

                        float var78 = var0;
                        float var89 = 0.0F;
                        float var100;
                        int var79 = (var100 = var78 - var89) == 0.0F ? 0 : (var100 < 0.0F ? -1 : 1);
                        if (var79 != 0) {
                           break label99;
                        }
                     }

                     if (var1 < 0.0F) {
                        return var4 + 90.0F;
                     }

                     float var36 = var0;
                     float var66 = 0.0F;
                     float var101;
                     int var37 = (var101 = var36 - var66) == 0.0F ? 0 : (var101 < 0.0F ? -1 : 1);
                     if (var37 != 0) {
                        break label98;
                     }
                     break label90;
                  }

                  float var80 = var0;
                  float var90 = 0.0F;
                  float var102;
                  int var81 = (var102 = var80 - var90) == 0.0F ? 0 : (var102 < 0.0F ? -1 : 1);
                  if (var81 != 0) {
                     break label98;
                  }
               }

               if (var1 > 0.0F) {
                  return var4 - 90.0F;
               }

               float var42 = var0;
               float var69 = 0.0F;
               float var103;
               int var43 = (var103 = var42 - var69) == 0.0F ? 0 : (var103 < 0.0F ? -1 : 1);
               if (var43 >= 0) {
                  break label108;
               }
               break label92;
            }

            float var82 = var0;
            float var91 = 0.0F;
            float var104;
            int var83 = (var104 = var82 - var91) == 0.0F ? 0 : (var104 < 0.0F ? -1 : 1);
            if (var83 >= 0) {
               break label108;
            }
         }

         if (var1 < 0.0F) {
            return var4 + 135.0F;
         }

         float var46 = var0;
         float var71 = 0.0F;
         float var105;
         int var47 = (var105 = var46 - var71) == 0.0F ? 0 : (var105 < 0.0F ? -1 : 1);
         if (var47 < 0) {
            return var4 - 135.0F;
         }

         return var4;
      }

      float var84 = var0;
      float var92 = 0.0F;
      float var106;
      int var85 = (var106 = var84 - var92) == 0.0F ? 0 : (var106 < 0.0F ? -1 : 1);
      return var85 < 0 ? var4 - 135.0F : var4;
   }

   public static float[] method1953(Vec3d var0, Vec3d var1) {
      double var19 = var1.x;
      double var60 = var0.x;
      double var9 = var19 - var60;
      double var24 = var1.y;
      double var63 = var0.y;
      double var11 = var24 - var63;
      double var29 = var1.z;
      double var66 = var0.z;
      double var13 = var29 - var66;
      double var33 = var9;
      double var68 = var9;
      double var35 = var33 * var68;
      double var70 = var13;
      double var6 = var13;
      double var72 = var70 * var6;
      double var15 = Math.sqrt(var35 + var72);
      double var41 = var13;
      double var74 = var9;
      float var17 = (float)Math.toDegrees(Math.atan2(var41, var74)) - 90.0F;
      double var49 = var11;
      double var76 = var15;
      float var18 = (float)(-Math.toDegrees(Math.atan2(var49, var76)));
      float[] var59 = new float[2];
      float var80 = MathHelper.wrapDegrees(var17);
      var59[0] = var80;
      float var82 = MathHelper.clamp(var18, -90.0F, 90.0F);
      var59[1] = var82;
      return var59;
   }

   public static Vec3d method1126(Vec3d var0, Box var1) {
      double var13 = var0.x;
      double var28 = var1.minX;
      double var38 = var1.maxX;
      double var7 = MathHelper.clamp(var13, var28, var38);
      double var18 = var0.y;
      double var31 = var1.minY;
      double var41 = var1.maxY;
      double var9 = MathHelper.clamp(var18, var31, var41);
      double var23 = var0.z;
      double var34 = var1.minZ;
      double var44 = var1.maxZ;
      double var11 = MathHelper.clamp(var23, var34, var44);
      double var36 = var7;
      double var46 = var9;
      double var5 = var11;
      return new Vec3d(var36, var46, var5);
   }

   private static void method683(float var0, float var1) {
      ClientPlayNetworkHandler var10 = MINECRAFTCLIENT.getNetworkHandler();
      double var12 = MINECRAFTCLIENT.player.getX();
      double var15 = MINECRAFTCLIENT.player.getY();
      double var18 = MINECRAFTCLIENT.player.getZ();
      boolean var21 = MINECRAFTCLIENT.player.isOnGround();
      Full var3 = new Full(var12, var15, var18, var0, var1, var21);
      var10.sendPacket(var3);
   }

   static {
      Helper111 var0 = new Helper111();
      HELPER111 = var0;
   }
}
