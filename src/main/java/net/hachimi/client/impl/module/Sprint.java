package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LEGITRAGEEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.LivingEntityJumpGetYawEvent;
import net.hachimi.client.impl.event.LivingEntitySetSprintingEvent;
import net.hachimi.client.impl.event.PlayerEntityAttackEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;

public class Sprint extends Rotation {
   private static Sprint sprintModule;
   public static boolean flag;
   public final Config<LEGITRAGEEnum> config1;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Config<Boolean> config7;

   public Sprint() {
      super("Sprint", "Automatically sprints", COMBATMISCEnum.MOVEMENT, 110);
      LEGITRAGEEnum var52 = LEGITRAGEEnum.LEGIT;
      LEGITRAGEEnum[] var65 = LEGITRAGEEnum.values();
      EnumConfig var25 = new EnumConfig<>("Mode", "Sprinting mode. Rage allows for multi-directional sprinting.", var52, var65);
      Config var16 = this.register(var25);
      this.config1 = var16;
      Boolean var56 = true;
      BooleanConfig var26 = new BooleanConfig("JumpFix", "Fixes jumping slowdown in Rage sprint", var56, () -> {
         Object var4 = this.config1.getValue();
         LEGITRAGEEnum var2 = LEGITRAGEEnum.RAGE;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            LEGITRAGEEnum var10 = LEGITRAGEEnum.RAGE_STRICT;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var18 = this.register(var26);
      this.config2 = var18;
      Boolean var60 = true;
      BooleanConfig var27 = new BooleanConfig("WebFix", "Stop sprinting when you in web", var60);
      Config var20 = this.register(var27);
      this.config6 = var20;
      Boolean var64 = false;
      BooleanConfig var28 = new BooleanConfig("KeepSprint", "Removes sprint reset when attacking", var64);
      Config var22 = this.register(var28);
      this.config7 = var22;
      sprintModule = this;
   }

   public static Sprint getSprintModule1438() {
      return sprintModule;
   }

   @Override
   public String getModuleData() {
      return this.config1.getValue().name();
   }

   @EventListener
   public void onPlayerEntityAttackEvent(PlayerEntityAttackEvent var1) {
      if (this.config7.getValue()) {
         var1.cancel();
      } else {
         flag = true;
      }
   }

   @EventListener
   public void onClientPlayerEntityTickEvent(ClientPlayerEntityTickEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (flag) {
            flag = false;
            if (!this.config7.getValue()) {
               MINECRAFTCLIENT.player.setSprinting(false);
               return;
            }

            Sprint var15 = this;
            boolean var23 = false;
            boolean var16 = var15.method753(var23);
            if (!var16) {
               return;
            }
         } else {
            Sprint var28 = this;
            boolean var30 = false;
            boolean var29 = var28.method753(var30);
            if (!var29) {
               return;
            }
         }

         float var26 = MINECRAFTCLIENT.player.getYaw();
         float var27 = this.method222(var26);
         if (!this.method1190(var27)) {
            MINECRAFTCLIENT.player.setSprinting(true);
         }
      }
   }

   @EventListener
   public void onLivingEntitySetSprintingEvent(LivingEntitySetSprintingEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (flag) {
            if (!this.config7.getValue()) {
               return;
            }

            Sprint var12 = this;
            boolean var3 = false;
            boolean var13 = var12.method753(var3);
            if (!var13) {
               return;
            }
         } else {
            Sprint var24 = this;
            boolean var23 = false;
            boolean var25 = var24.method753(var23);
            if (!var25) {
               return;
            }
         }

         float var21 = MINECRAFTCLIENT.player.getYaw();
         float var22 = this.method222(var21);
         if (!this.method1190(var22)) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.method753(true)) {
            Object var10 = this.config1.getValue();
            LEGITRAGEEnum var15 = LEGITRAGEEnum.RAGE_STRICT;
            if (var10 != var15) {
               Object var13 = this.config1.getValue();
               LEGITRAGEEnum var16 = LEGITRAGEEnum.GRIM;
               if (var13 == var16) {
                  Sprint var14 = this;
                  Sprint var17 = this;
                  MinecraftClient var4 = MINECRAFTCLIENT;
                  ClientPlayerEntity var19 = var4.player;
                  float var20 = var19.getYaw();
                  float var18 = var17.method222(var20);
                  MinecraftClient var21 = MINECRAFTCLIENT;
                  ClientPlayerEntity var22 = var21.player;
                  float var23 = var22.getPitch();
                  var14.method682(var18, var23);
               }
            } else {
               Sprint var25 = this;
               Sprint var26 = this;
               MinecraftClient var24 = MINECRAFTCLIENT;
               ClientPlayerEntity var28 = var24.player;
               float var29 = var28.getYaw();
               float var27 = var26.method222(var29);
               MinecraftClient var30 = MINECRAFTCLIENT;
               ClientPlayerEntity var31 = var30.player;
               float var32 = var31.getPitch();
               var25.method682(var27, var32);
            }
         }
      }
   }

   @EventListener
   public void onLivingEntityJumpGetYawEvent(LivingEntityJumpGetYawEvent var1) {
      if (this.config2.getValue()) {
         float var5;
         float var6;
         float var7;
         label26: {
            Object var14 = this.config1.getValue();
            LEGITRAGEEnum var3 = LEGITRAGEEnum.RAGE;
            if (var14 != var3) {
               Object var17 = this.config1.getValue();
               LEGITRAGEEnum var39 = LEGITRAGEEnum.RAGE_STRICT;
               if (var17 != var39) {
                  return;
               }

               LivingEntityJumpGetYawEvent var18 = var1;
               float var19 = var18.method137();
               var5 = var19;
               MinecraftClient var20 = MINECRAFTCLIENT;
               ClientPlayerEntity var21 = var20.player;
               Input var22 = var21.input;
               float var23 = var22.movementForward;
               float var24 = Math.signum(var23);
               var6 = var24;
               float var25 = 90.0F;
               MinecraftClient var40 = MINECRAFTCLIENT;
               ClientPlayerEntity var41 = var40.player;
               Input var42 = var41.input;
               float var43 = var42.movementSideways;
               float var44 = Math.signum(var43);
               float var26 = var25 * var44;
               var7 = var26;
               float var27 = var6;
               float var45 = 0.0F;
               float var70;
               int var28 = (var70 = var27 - var45) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1);
               if (var28 == 0) {
                  break label26;
               }
            } else {
               LivingEntityJumpGetYawEvent var53 = var1;
               float var54 = var53.method137();
               var5 = var54;
               MinecraftClient var55 = MINECRAFTCLIENT;
               ClientPlayerEntity var56 = var55.player;
               Input var57 = var56.input;
               float var58 = var57.movementForward;
               float var59 = Math.signum(var58);
               var6 = var59;
               float var60 = 90.0F;
               MinecraftClient var64 = MINECRAFTCLIENT;
               ClientPlayerEntity var65 = var64.player;
               Input var66 = var65.input;
               float var67 = var66.movementSideways;
               float var68 = Math.signum(var67);
               float var61 = var60 * var68;
               var7 = var61;
               float var62 = var6;
               float var69 = 0.0F;
               float var71;
               int var63 = (var71 = var62 - var69) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1);
               if (var63 == 0) {
                  break label26;
               }
            }

            float var29 = var7;
            float var47 = var6 * 0.5F;
            var7 = var29 * var47;
         }

         float var31 = var5;
         float var48 = var7;
         float var52 = var31 - var48;
         if (var6 < 0.0F) {
            var52 -= 180.0F;
         }

         var1.cancel();
         float var51 = var52;
         var1.setValue358(var51);
      }
   }

   private boolean method753(boolean var1) {
      Object var5 = this.config1.getValue();
      LEGITRAGEEnum var3 = LEGITRAGEEnum.OFF;
      if (var5 == var3) {
         return false;
      }

      if (this.config6.getValue()) {
         if (Helper149.method1028(0.3)) {
            return false;
         }

         boolean var15 = var1;
         if (var15) {
            return Helper106.isFlag84();
         }
      } else {
         boolean var48 = var1;
         if (var48) {
            return Helper106.isFlag84();
         }
      }

      if (Helper106.isFlag86() && !MINECRAFTCLIENT.player.isSneaking() && !MINECRAFTCLIENT.player.isRiding()) {
         if (MINECRAFTCLIENT.player.isFallFlying()) {
            return false;
         }

         if (!MINECRAFTCLIENT.player.isTouchingWater() && !MINECRAFTCLIENT.player.isInLava() && !MINECRAFTCLIENT.player.isHoldingOntoLadder()) {
            ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
            RegistryEntry var47 = StatusEffects.BLINDNESS;
            if (!var37.hasStatusEffect(var47) && MINECRAFTCLIENT.player.getHungerManager().getFoodLevel() > 6.0F) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean method1190(float var1) {
      Object var5 = this.config1.getValue();
      LEGITRAGEEnum var3 = LEGITRAGEEnum.RAGE_STRICT;
      if (var5 == var3) {
         float var30 = Managers.manager8.method366();
         boolean var28;
         if (MathHelper.angleBetween(var1, var30) > 0.0F) {
            var28 = true;
         } else {
            var28 = false;
         }

         return var28;
      } else {
         Object var11 = this.config1.getValue();
         LEGITRAGEEnum var32 = LEGITRAGEEnum.GRIM;
         if (var11 != var32) {
            Object var14 = this.config1.getValue();
            LEGITRAGEEnum var33 = LEGITRAGEEnum.LEGIT;
            if (var14 != var33) {
               return false;
            }

            MinecraftClient var15 = MINECRAFTCLIENT;
            ClientPlayerEntity var16 = var15.player;
            Input var17 = var16.input;
            float var18 = var17.movementForward;
            float var34 = 1.0E-5F;
            float var41;
            int var19 = (var41 = var18 - var34) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
            if (var19 <= 0) {
               return true;
            }
         } else {
            MinecraftClient var35 = MINECRAFTCLIENT;
            ClientPlayerEntity var36 = var35.player;
            Input var37 = var36.input;
            float var38 = var37.movementForward;
            float var40 = 1.0E-5F;
            float var42;
            int var39 = (var42 = var38 - var40) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
            if (var39 <= 0) {
               return true;
            }
         }

         return MINECRAFTCLIENT.player.horizontalCollision && !MINECRAFTCLIENT.player.collidedSoftly;
      }
   }

   public float method222(float var1) {
      label76: {
         boolean var6;
         boolean var7;
         label75: {
            label74: {
               label78: {
                  boolean var4 = MINECRAFTCLIENT.options.forwardKey.isPressed();
                  boolean var5 = MINECRAFTCLIENT.options.backKey.isPressed();
                  var6 = MINECRAFTCLIENT.options.leftKey.isPressed();
                  var7 = MINECRAFTCLIENT.options.rightKey.isPressed();
                  if (var4) {
                     if (!var5) {
                        if (var6) {
                           if (!var7) {
                              var1 -= 45.0F;
                              break label76;
                           }

                           boolean var33 = var7;
                           if (!var33) {
                              break label76;
                           }
                        } else {
                           boolean var63 = var7;
                           if (!var63) {
                              break label76;
                           }
                        }

                        if (!var6) {
                           var1 += 45.0F;
                        }
                        break label76;
                     }

                     boolean var37 = var5;
                     if (!var37) {
                        break label78;
                     }
                  } else {
                     boolean var64 = var5;
                     if (!var64) {
                        break label78;
                     }
                  }

                  if (!var4) {
                     var1 += 180.0F;
                     if (var6) {
                        if (!var7) {
                           var1 += 45.0F;
                           break label76;
                        }

                        boolean var51 = var7;
                        if (!var51) {
                           break label76;
                        }
                     } else {
                        boolean var66 = var7;
                        if (!var66) {
                           break label76;
                        }
                     }

                     if (!var6) {
                        var1 -= 45.0F;
                     }
                     break label76;
                  }

                  boolean var39 = var6;
                  if (!var39) {
                     break label75;
                  }
                  break label74;
               }

               boolean var65 = var6;
               if (!var65) {
                  break label75;
               }
            }

            if (!var7) {
               var1 -= 90.0F;
               break label76;
            }
         }

         if (var7 && !var6) {
            var1 += 90.0F;
         }
      }

      float var29 = var1;
      float var59 = MINECRAFTCLIENT.player.getYaw();
      float var31 = MathHelper.wrapDegrees(var29 - var59);
      float var62 = MINECRAFTCLIENT.player.getYaw();
      return var31 + var62;
   }
}
