package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;

public class Helper106 implements Interface30 {
   public static final double DOUBLEVAL = 0.2872999906539917;

   public static boolean isFlag84() {
      boolean var16;
      if (MINECRAFTCLIENT.options.forwardKey.isPressed() || MINECRAFTCLIENT.options.backKey.isPressed() || MINECRAFTCLIENT.options.leftKey.isPressed()) {
         var16 = true;
      } else if (MINECRAFTCLIENT.options.rightKey.isPressed()) {
         var16 = true;
      } else {
         var16 = false;
      }

      return var16;
   }

   public static boolean isFlag86() {
      boolean var11;
      if (MINECRAFTCLIENT.player.input.movementForward == 0.0F) {
         if (MINECRAFTCLIENT.player.input.movementSideways != 0.0F) {
            var11 = true;
         } else {
            var11 = false;
         }
      } else {
         var11 = true;
      }

      return var11;
   }

   public static boolean isFlag87() {
      double var11 = MINECRAFTCLIENT.player.getX();
      double var34 = MINECRAFTCLIENT.player.lastX;
      double var4 = var11 - var34;
      double var17 = MINECRAFTCLIENT.player.getY();
      double var38 = MINECRAFTCLIENT.player.lastBaseY;
      double var6 = var17 - var38;
      double var23 = MINECRAFTCLIENT.player.getZ();
      double var42 = MINECRAFTCLIENT.player.lastZ;
      double var8 = var23 - var42;
      double var27 = var4;
      double var44 = var6;
      double var2 = var8;
      double var29 = MathHelper.squaredMagnitude(var27, var44, var2);
      double var48 = MathHelper.square(2.0E-4);
      boolean var32;
      if (var29 > var48) {
         var32 = true;
      } else {
         var32 = false;
      }

      return var32;
   }

   public static void execute51() {
      ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
      EquipmentSlot var2 = EquipmentSlot.FEET;
      ItemStack var13 = var12.getEquippedStack(var2);
      RegistryKey var22 = Enchantments.SWIFT_SNEAK;
      float var16 = Helper103.method1935(var13, var22) * 0.15F;
      float var3 = MathHelper.clamp(0.3F + var16, 0.0F, 1.0F);
      Input var8 = MINECRAFTCLIENT.player.input;
      float var18 = var8.movementForward;
      float var25 = var3;
      float var19 = var18 * var25;
      var8.movementForward = var19;
      Input var11 = MINECRAFTCLIENT.player.input;
      float var20 = var11.movementSideways;
      float var26 = var3;
      float var21 = var20 * var26;
      var11.movementSideways = var21;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static Vec2f method1938(double var0, double var2) {
      double var14 = 0.05;
      double var16 = var0;
      double var18 = var2;
      float var20 = MINECRAFTCLIENT.player.getStepHeight();
      if (!MINECRAFTCLIENT.player.isOnGround()) {
         var20 = -1.5F;
      }

      label112: {
         label111: {
            label110:
            while (true) {
               if (var16 != 0.0) {
                  ClientWorld var36 = MINECRAFTCLIENT.world;
                  ClientPlayerEntity var130 = MINECRAFTCLIENT.player;
                  Box var137 = MINECRAFTCLIENT.player.getBoundingBox();
                  double var9 = var16;
                  double var203 = var20;
                  Box var138 = var137.offset(var9, var203, 0.0);
                  if (var36.isSpaceEmpty(var130, var138)) {
                     label60: {
                        if (var16 < 0.05) {
                           if (var16 >= -0.05) {
                              var16 = 0.0;
                              continue;
                           }

                           double var46 = var16;
                           double var143 = 0.0;
                           double var249;
                           int var48 = (var249 = var46 - var143) == 0.0 ? 0 : (var249 < 0.0 ? -1 : 1);
                           if (var48 > 0) {
                              break label60;
                           }
                        } else {
                           double var215 = var16;
                           double var235 = 0.0;
                           double var250;
                           int var216 = (var250 = var215 - var235) == 0.0 ? 0 : (var250 < 0.0 ? -1 : 1);
                           if (var216 > 0) {
                              break label60;
                           }
                        }

                        var16 += 0.05;
                        continue;
                     }

                     var16 -= 0.05;
                     continue;
                  }

                  double var57 = var18;
                  double var149 = 0.0;
                  double var251;
                  int var59 = (var251 = var57 - var149) == 0.0 ? 0 : (var251 < 0.0 ? -1 : 1);
                  if (var59 == 0) {
                     double var63 = var16;
                     double var155 = 0.0;
                     double var252;
                     int var65 = (var252 = var63 - var155) == 0.0 ? 0 : (var252 < 0.0 ? -1 : 1);
                     if (var65 == 0) {
                        break label111;
                     }
                     break;
                  }
               } else {
                  double var217 = var18;
                  double var236 = 0.0;
                  double var253;
                  int var219 = (var253 = var217 - var236) == 0.0 ? 0 : (var253 < 0.0 ? -1 : 1);
                  if (var219 == 0) {
                     double var223 = var16;
                     double var240 = 0.0;
                     double var254;
                     int var227 = (var254 = var223 - var240) == 0.0 ? 0 : (var254 < 0.0 ? -1 : 1);
                     if (var227 == 0) {
                        break label111;
                     }
                     break;
                  }
               }

               int var220;
               do {
                  ClientWorld var61 = MINECRAFTCLIENT.world;
                  ClientPlayerEntity var132 = MINECRAFTCLIENT.player;
                  Box var153 = MINECRAFTCLIENT.player.getBoundingBox();
                  double var206 = var20;
                  double var211 = var18;
                  Box var154 = var153.offset(0.0, var206, var211);
                  if (!var61.isSpaceEmpty(var132, var154)) {
                     double var222 = var16;
                     double var239 = 0.0;
                     double var255;
                     int var226 = (var255 = var222 - var239) == 0.0 ? 0 : (var255 < 0.0 ? -1 : 1);
                     if (var226 == 0) {
                        break label111;
                     }
                     break label110;
                  }

                  if (var18 < 0.05) {
                     if (var18 >= -0.05) {
                        var18 = 0.0;
                     } else {
                        double var117 = var18;
                        double var190 = 0.0;
                        double var256;
                        int var119 = (var256 = var117 - var190) == 0.0 ? 0 : (var256 < 0.0 ? -1 : 1);
                        if (var119 > 0) {
                           var18 -= 0.05;
                        } else {
                           var18 += 0.05;
                        }
                     }
                  } else {
                     double var233 = var18;
                     double var246 = 0.0;
                     double var257;
                     int var234 = (var257 = var233 - var246) == 0.0 ? 0 : (var257 < 0.0 ? -1 : 1);
                     if (var234 > 0) {
                        var18 -= 0.05;
                     } else {
                        var18 += 0.05;
                     }
                  }

                  double var218 = var18;
                  double var237 = 0.0;
                  double var258;
                  var220 = (var258 = var218 - var237) == 0.0 ? 0 : (var258 < 0.0 ? -1 : 1);
               } while (var220 != 0);

               double var221 = var16;
               double var238 = 0.0;
               double var259;
               int var225 = (var259 = var221 - var238) == 0.0 ? 0 : (var259 < 0.0 ? -1 : 1);
               if (var225 == 0) {
                  break label111;
               }
               break;
            }

            int var228;
            do {
               if (var18 == 0.0) {
                  break label112;
               }

               ClientWorld var70 = MINECRAFTCLIENT.world;
               ClientPlayerEntity var134 = MINECRAFTCLIENT.player;
               Box var161 = MINECRAFTCLIENT.player.getBoundingBox();
               double var198 = var16;
               double var209 = var20;
               double var213 = var18;
               Box var162 = var161.offset(var198, var209, var213);
               if (!var70.isSpaceEmpty(var134, var162)) {
                  break label112;
               }

               if (var16 < 0.05) {
                  if (var16 >= -0.05) {
                     var16 = 0.0;
                  } else {
                     double var99 = var16;
                     double var177 = 0.0;
                     double var260;
                     int var101 = (var260 = var99 - var177) == 0.0 ? 0 : (var260 < 0.0 ? -1 : 1);
                     if (var101 > 0) {
                        var16 -= 0.05;
                     } else {
                        var16 += 0.05;
                     }
                  }
               } else {
                  double var231 = var16;
                  double var243 = 0.0;
                  double var261;
                  int var232 = (var261 = var231 - var243) == 0.0 ? 0 : (var261 < 0.0 ? -1 : 1);
                  if (var232 > 0) {
                     var16 -= 0.05;
                  } else {
                     var16 += 0.05;
                  }
               }

               if (var18 < 0.05) {
                  if (var18 >= -0.05) {
                     var18 = 0.0;
                  } else {
                     double var88 = var18;
                     double var171 = 0.0;
                     double var262;
                     int var90 = (var262 = var88 - var171) == 0.0 ? 0 : (var262 < 0.0 ? -1 : 1);
                     if (var90 > 0) {
                        var18 -= 0.05;
                     } else {
                        var18 += 0.05;
                     }
                  }
               } else {
                  double var229 = var18;
                  double var242 = 0.0;
                  double var263;
                  int var230 = (var263 = var229 - var242) == 0.0 ? 0 : (var263 < 0.0 ? -1 : 1);
                  if (var230 > 0) {
                     var18 -= 0.05;
                  } else {
                     var18 += 0.05;
                  }
               }

               double var224 = var16;
               double var241 = 0.0;
               double var264;
               var228 = (var264 = var224 - var241) == 0.0 ? 0 : (var264 < 0.0 ? -1 : 1);
            } while (var228 != 0);
         }

         double var244 = var16;
         float var245 = (float)var244;
         double var247 = var18;
         float var248 = (float)var247;
         return new Vec2f(var245, var248);
      }

      double var183 = var16;
      float var185 = (float)var183;
      double var200 = var18;
      float var202 = (float)var200;
      return new Vec2f(var185, var202);
   }

   public static float method1939(Input var0, float var1) {
      if (var0.movementForward < 0.0F) {
         var1 += 180.0F;
      }

      float var5 = 1.0F;
      if (var0.movementForward < 0.0F) {
         var5 = -0.5F;
      } else if (var0.movementForward > 0.0F) {
         var5 = 0.5F;
      }

      float var6 = var0.movementSideways;
      if (var6 > 0.0F) {
         float var23 = var1;
         float var4 = var5;
         float var36 = 90.0F * var4;
         var1 = var23 - var36;
      }

      if (var6 < 0.0F) {
         float var27 = var1;
         float var40 = var5;
         float var39 = 90.0F * var40;
         var1 = var27 + var39;
      }

      return var1;
   }

   public static double[] method1940(float var0, Input var1, double var2) {
      float var11 = var1.movementForward;
      float var12 = var1.movementSideways;
      if (var11 != 0.0F) {
         if (var12 > 0.0F) {
            float var26 = var0;
            float var69;
            if (var11 > 0.0F) {
               var69 = -45.0F;
            } else {
               var69 = 45.0F;
            }

            var0 = var26 + var69;
         } else if (var12 < 0.0F) {
            float var59 = var0;
            float var68;
            if (var11 > 0.0F) {
               var68 = 45.0F;
            } else {
               var68 = -45.0F;
            }

            var0 = var59 + var68;
         }

         var12 = 0.0F;
         float var56;
         if (var11 > 0.0F) {
            var56 = 1.0F;
         } else {
            var56 = -1.0F;
         }

         var11 = var56;
      }

      double var13 = Math.toRadians(var0);
      double var39 = var11 * var2;
      double var76 = -Math.sin(var13);
      double var41 = var39 * var76;
      double var81 = var12 * var2;
      double var105 = Math.cos(var13);
      double var83 = var81 * var105;
      double var15 = var41 + var83;
      double var48 = var11 * var2;
      double var89 = Math.cos(var13);
      double var50 = var48 * var89;
      double var94 = var12 * var2;
      double var113 = -Math.sin(var13);
      double var96 = var94 * var113;
      double var17 = var50 - var96;
      double[] var55 = new double[2];
      double var7 = var15;
      var55[0] = var7;
      double var101 = var17;
      var55[1] = var101;
      return var55;
   }

   public static float method137() {
      float var5 = MINECRAFTCLIENT.player.prevYaw;
      float var8 = MINECRAFTCLIENT.player.getYaw();
      float var12 = MINECRAFTCLIENT.player.prevYaw;
      float var9 = var8 - var12;
      float var15 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      float var10 = var9 * var15;
      return var5 + var10;
   }

   public static double[] method1941(ClientPlayerEntityMoveEvent var0, double var1) {
      if (!isFlag86()) {
         var0.setValue359(0.0);
         var0.setValue361(0.0);
         return new double[]{0.0, 0.0};
      } else {
         float var14 = method137();
         Input var23 = MINECRAFTCLIENT.player.input;
         double[] var9 = method1940(var14, var23, var1);
         double var25 = var9[0];
         var0.setValue359(var25);
         double var28 = var9[1];
         var0.setValue361(var28);
         return var9;
      }
   }

   public static double method1942(double var0, double var2, double var4, long var6) {
      if (var2 >= var0) {
         return var0;
      }

      double var23 = System.currentTimeMillis() - var6;
      double var43 = var4 * 1000.0;
      double var16 = MathHelper.clamp(var23 / var43, 0.0, 1.0);
      double var49 = var0 - var2;
      double var59 = var16;
      double var51 = var49 * var59;
      return Math.min(var2 + var51, var0);
   }

   public static double method1943(boolean var0, double var1) {
      double var12 = var1;
      ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
      RegistryEntry var5 = StatusEffects.SPEED;
      if (var15.hasStatusEffect(var5)) {
         double var17 = var12;
         ClientPlayerEntity var44 = MINECRAFTCLIENT.player;
         RegistryEntry var11 = StatusEffects.SPEED;
         double var48 = var44.getStatusEffect(var11).getAmplifier() + 1;
         double var38 = 0.2 * var48;
         double var32 = 1.0 + var38;
         var12 = var17 * var32;
      }

      if (var0) {
         ClientPlayerEntity var23 = MINECRAFTCLIENT.player;
         RegistryEntry var31 = StatusEffects.SLOWNESS;
         if (var23.hasStatusEffect(var31)) {
            double var25 = var12;
            ClientPlayerEntity var51 = MINECRAFTCLIENT.player;
            RegistryEntry var58 = StatusEffects.SLOWNESS;
            double var55 = var51.getStatusEffect(var58).getAmplifier() + 1;
            double var42 = 0.2 * var55;
            double var36 = 1.0 + var42;
            var12 = var25 / var36;
         }
      }

      return var12;
   }

   public static double method1944(boolean var0) {
      return method1943(var0, 0.2872999906539917);
   }

   public static double method138() {
      ClientPlayerEntity var4 = MINECRAFTCLIENT.player;
      RegistryEntry var1 = StatusEffects.JUMP_BOOST;
      if (!var4.hasStatusEffect(var1)) {
         return 0.0;
      }

      ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
      RegistryEntry var17 = StatusEffects.JUMP_BOOST;
      return (var9.getStatusEffect(var17).getAmplifier() + 1) * 0.1;
   }
}
