package net.hachimi.client.impl.module;

import com.google.common.collect.Lists;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper133;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class MainHand extends Toggle {
   private static MainHand mainHandModule;
   public final Config<Boolean> config1;
   private final Interface31 interface31;
   public final Config<Float> config2;
   public final Config<Boolean> config6;
   public final Config<Boolean> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Integer> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Float> config15;
   public final Config<ToJsonHelper> config16;
   private boolean flag;
   private int intVal;
   private boolean flag17;
   private Item z;
   private static final String a = "-chorusswap";

   public MainHand() {
      super("MainHand", "Automatically replenishes the item in your main hand", COMBATMISCEnum.COMBAT);
      Boolean var145 = false;
      BooleanConfig var64 = new BooleanConfig("Totem", "Swaps to a totem in your mainhand", var145);
      Config var31 = this.register(var64);
      this.config1 = var31;
      Helper98 var32 = new Helper98();
      this.interface31 = var32;
      Float var149 = 0.0F;
      Float var198 = 14.0F;
      Float var220 = 36.0F;
      NumberConfig var65 = new NumberConfig<>("Health", "The health required to fall below before swapping to a totem", var149, var198, var220);
      Config var34 = this.register(var65);
      this.config2 = var34;
      Boolean var153 = true;
      BooleanConfig var66 = new BooleanConfig("Crapple", "Uses a normal golden apple if Absorption is present", var153);
      Config var36 = this.register(var66);
      this.config6 = var36;
      Boolean var157 = false;
      BooleanConfig var67 = new BooleanConfig("SwordGap", "Equips a golden apple if holding down the item use button", var157);
      Config var38 = this.register(var67);
      this.config7 = var38;
      Boolean var161 = false;
      BooleanConfig var68 = new BooleanConfig("PickaxeGap", "Equips a golden apple if holding down the item use button", var161);
      Config var40 = this.register(var68);
      this.config8 = var40;
      Boolean var165 = true;
      BooleanConfig var69 = new BooleanConfig("SwitchBack", "Switch to old slot", var165);
      Config var42 = this.register(var69);
      this.config9 = var42;
      Boolean var169 = false;
      BooleanConfig var70 = new BooleanConfig("Lethal", "Calculates lethal damage sources", var169);
      Config var44 = this.register(var70);
      this.config10 = var44;
      Boolean var173 = false;
      BooleanConfig var71 = new BooleanConfig("Fall", "Calculates fall damage sources", var173);
      Config var46 = this.register(var71);
      this.config11 = var46;
      Integer var177 = 1;
      Integer var207 = 1;
      Integer var222 = 9;
      NumberConfig var72 = new NumberConfig<>("TotemSlot", "Slot to use for mainhand totem", var177, var207, var222, () -> this.config1.getValue());
      Config var48 = this.register(var72);
      this.config12 = var48;
      Boolean var181 = true;
      BooleanConfig var73 = new BooleanConfig("TotemGap", "Equips a golden apple if holding down the item use button", var181, () -> this.config1.getValue());
      Config var50 = this.register(var73);
      this.config13 = var50;
      Boolean var185 = true;
      BooleanConfig var74 = new BooleanConfig("Always", "Always equips a golden apple if holding down the item use button", var185, () -> {
         boolean var12;
         if (this.config1.getValue() && this.config13.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var52 = this.register(var74);
      this.config14 = var52;
      Float var189 = 0.0F;
      Float var216 = 0.15F;
      Float var224 = 2.0F;
      NumberConfig var75 = new NumberConfig<>("Delay", "The item steal delay", var189, var216, var224);
      Config var54 = this.register(var75);
      this.config15 = var54;
      this.intVal = -1;
      ToJsonHelper var195 = method1191(this.getId() + a, () -> {
         if (this.isFlag84()) {
            MainHand var4 = this;
            boolean var6;
            if (!this.flag17) {
               var6 = true;
            } else {
               var6 = false;
            }

            var4.flag17 = var6;
         }
      });
      MacroConfig var76 = new MacroConfig("Chorus", "Swaps chorus item when click", var195);
      Config var57 = this.register(var76);
      this.config16 = var57;
      mainHandModule = this;
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var28 = Managers.errorInHashManager;
         ToJsonHelper var61 = this.config16.getValue();
         var28.setValue561(var61);
      }
   }

   public static MainHand getMainHandModule1189() {
      return mainHandModule;
   }

   @Override
   public void onDisable() {
      Object var2 = null;
      this.z = (Item)var2;
   }

   public boolean isFlag87() {
      boolean var10;
      if (!this.isFlag84() || !this.isFlag415()) {
         var10 = false;
      } else if (this.config1.getValue()) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }

   @EventListener(priority = 2147483646)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         StageEvent.EventStage var18 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
         if (var18 == var3) {
            int var8 = this.config12.getValue() - 1;
            boolean var9 = this.isFlag415();
            if (var9 && this.config1.getValue() && !this.flag17) {
               Item var212 = Items.TOTEM_OF_UNDYING;
               this.z = var212;
               Item var38 = Managers.manager6.getItemStack631().getItem();
               Item var213 = Items.TOTEM_OF_UNDYING;
               if (var38 != var213) {
                  int var40 = Managers.manager6.method396();
                  int var214 = var8;
                  if (var40 != var214) {
                     PlayerInventory var43 = MINECRAFTCLIENT.player.getInventory();
                     int var215 = var8;
                     Item var45 = var43.getStack(var215).getItem();
                     Item var216 = Items.TOTEM_OF_UNDYING;
                     if (var45 == var216) {
                        if (this.config9.getValue()) {
                           int var220 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
                           this.intVal = var220;
                        }

                        PlayerInventory var54 = MINECRAFTCLIENT.player.getInventory();
                        int var221 = var8;
                        var54.selectedSlot = var221;
                        Manager6 var55 = Managers.manager6;
                        int var222 = var8;
                        var55.setValue83(var222);
                     }
                  }
               }

               Managers.manager6.execute53();
            }

            if (this.flag17) {
               ItemCooldownManager var62 = MINECRAFTCLIENT.player.getItemCooldownManager();
               Item var223 = Items.CHORUS_FRUIT;
               if (var62.isCoolingDown(var223)) {
                  this.flag17 = false;
                  this.onMinecraftClient2TickPreEvent(var1);
                  return;
               }

               Item var226 = Items.CHORUS_FRUIT;
               this.z = var226;
               Item var70 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
               Item var227 = Items.CHORUS_FRUIT;
               if (var70 != var227) {
                  int var74 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
                  int var228 = var8;
                  if (var74 != var228) {
                     PlayerInventory var77 = MINECRAFTCLIENT.player.getInventory();
                     int var229 = var8;
                     Item var79 = var77.getStack(var229).getItem();
                     Item var230 = Items.CHORUS_FRUIT;
                     if (var79 == var230) {
                        Manager6 var80 = Managers.manager6;
                        int var231 = var8;
                        var80.setValue624(var231);
                     }
                  }
               }
            } else {
               label197: {
                  label196: {
                     HitResult var279;
                     label207: {
                        label194: {
                           if (MINECRAFTCLIENT.options.useKey.isPressed() && this.config13.getValue() && this.config1.getValue()) {
                              int var128 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
                              int var251 = var8;
                              if (var128 == var251) {
                                 if (!var9) {
                                    MinecraftClient var285 = MINECRAFTCLIENT;
                                    HitResult var286 = var285.crosshairTarget;
                                    var279 = var286;
                                    HitResult var287 = var279;
                                    boolean var288 = var287 instanceof BlockHitResult;
                                    if (!var288) {
                                       break label196;
                                    }
                                    break label207;
                                 }

                                 if (this.config14.getValue()) {
                                    MinecraftClient var135 = MINECRAFTCLIENT;
                                    HitResult var136 = var135.crosshairTarget;
                                    var279 = var136;
                                    HitResult var137 = var279;
                                    boolean var138 = var137 instanceof BlockHitResult;
                                    if (!var138) {
                                       break label196;
                                    }
                                    break label207;
                                 }

                                 boolean var289 = var9;
                                 if (var289) {
                                    break label197;
                                 }
                                 break label194;
                              }
                           }

                           boolean var151 = var9;
                           if (var151) {
                              break label197;
                           }
                        }

                        if (this.flag) {
                           this.flag = false;
                           Item var260 = Items.TOTEM_OF_UNDYING;
                           this.z = var260;
                        }

                        label209: {
                           int var13;
                           int var282;
                           Item var284;
                           label174: {
                              label210: {
                                 label214: {
                                    Item var280 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
                                    label170:
                                    if (MINECRAFTCLIENT.options.useKey.isPressed()) {
                                       if (var280 instanceof PickaxeItem) {
                                          if (this.config8.getValue()) {
                                             byte var178 = -1;
                                             var282 = var178;
                                             MainHand var179 = this;
                                             Item var180 = var179.getItem371();
                                             var284 = var180;
                                             byte var181 = 0;
                                             var13 = var181;
                                             break label174;
                                          }

                                          Item var171 = var280;
                                          boolean var172 = var171 instanceof SwordItem;
                                          if (!var172) {
                                             break label170;
                                          }
                                       } else {
                                          Item var290 = var280;
                                          boolean var291 = var290 instanceof SwordItem;
                                          if (!var291) {
                                             break label170;
                                          }
                                       }

                                       if (this.config7.getValue()) {
                                          byte var292 = -1;
                                          var282 = var292;
                                          MainHand var293 = this;
                                          Item var294 = var293.getItem371();
                                          var284 = var294;
                                          byte var295 = 0;
                                          var13 = var295;
                                          break label174;
                                       }

                                       MinecraftClient var192 = MINECRAFTCLIENT;
                                       GameOptions var193 = var192.options;
                                       KeyBinding var194 = var193.useKey;
                                       boolean var195 = var194.isPressed();
                                       if (!var195) {
                                          break label210;
                                       }
                                       break label214;
                                    }

                                    MinecraftClient var297 = MINECRAFTCLIENT;
                                    GameOptions var298 = var297.options;
                                    KeyBinding var299 = var298.useKey;
                                    boolean var300 = var299.isPressed();
                                    if (!var300) {
                                       break label210;
                                    }
                                 }

                                 if (!this.config1.getValue()) {
                                    break label197;
                                 }

                                 Item var204 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
                                 Item var270 = Items.TOTEM_OF_UNDYING;
                                 if (var204 != var270) {
                                    break label197;
                                 }

                                 MainHand var205 = this;
                                 Item var271 = Items.TOTEM_OF_UNDYING;
                                 var205.z = var271;
                                 MainHand var206 = this;
                                 int var207 = var206.intVal;
                                 byte var272 = -1;
                                 if (var207 == var272) {
                                    break label197;
                                 }
                                 break label209;
                              }

                              MainHand var301 = this;
                              Item var305 = Items.TOTEM_OF_UNDYING;
                              var301.z = var305;
                              MainHand var302 = this;
                              int var303 = var302.intVal;
                              byte var306 = -1;
                              if (var303 == var306) {
                                 break label197;
                              }
                              break label209;
                           }

                           while (true) {
                              if (var13 >= 9) {
                                 int var296 = var282;
                                 byte var304 = -1;
                                 if (var296 == var304) {
                                    break label197;
                                 }
                                 break;
                              }

                              PlayerInventory var185 = MINECRAFTCLIENT.player.getInventory();
                              int var262 = var13;
                              Item var187 = var185.getStack(var262).getItem();
                              Item var263 = var284;
                              if (var187 == var263) {
                                 var282 = var13;
                                 int var189 = var282;
                                 byte var264 = -1;
                                 if (var189 == var264) {
                                    break label197;
                                 }
                                 break;
                              }

                              var13++;
                           }

                           int var268 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
                           this.intVal = var268;
                           Manager6 var191 = Managers.manager6;
                           int var269 = var282;
                           var191.setValue624(var269);
                           break label197;
                        }

                        Manager6 var208 = Managers.manager6;
                        int var274 = this.intVal;
                        var208.setValue624(var274);
                        this.intVal = -1;
                        break label197;
                     }

                     BlockPos var283 = ((BlockHitResult)var279).getBlockPos();
                     ClientWorld var146 = MINECRAFTCLIENT.world;
                     BlockPos var255 = var283;
                     if (!Helper133.method940(var146.getBlockState(var255))) {
                        Item var257 = this.getItem371();
                        this.z = var257;
                        this.flag = true;
                     }
                     break label197;
                  }

                  Item var253 = this.getItem371();
                  this.z = var253;
                  this.flag = true;
               }
            }

            if (this.config1.getValue()) {
               Interface31 var87 = this.interface31;
               Long var240 = (long)(this.config15.getValue() * 1000.0F);
               if (!var87.method1912(var240)) {
                  return;
               }

               if (this.z != null) {
                  PlayerInventory var93 = MINECRAFTCLIENT.player.getInventory();
                  int var241 = var8;
                  Item var95 = var93.getStack(var241).getItem();
                  Item var243 = this.z;
                  if (var95 != var243) {
                     PlayerInventory var278 = MINECRAFTCLIENT.player.getInventory();

                     for (byte var11 = 35; var11 >= 0; var11 += -1) {
                        PlayerInventory var101 = var278;
                        byte var244 = var11;
                        Item var103 = var101.getStack(var244).getItem();
                        Item var246 = this.z;
                        if (var103 == var246) {
                           int var210;
                           if (var11 < 9) {
                              var210 = var11 + 36;
                           } else {
                              var210 = var11;
                           }

                           int var12 = var210;
                           ClientPlayerInteractionManager var106 = MINECRAFTCLIENT.interactionManager;
                           int var276 = var12;
                           int var5 = var8;
                           SlotActionType var6 = SlotActionType.SWAP;
                           ClientPlayerEntity var277 = MINECRAFTCLIENT.player;
                           var106.clickSlot(0, var276, var5, var6, var277);
                           this.interface31.execute1919();
                           Object var249 = null;
                           this.z = (Item)var249;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean isFlag415() {
      float var3 = Helper149.method137();
      float var4 = var3;
      float var29 = this.config2.getValue();
      if (!(var4 <= var29)) {
         if (this.config10.getValue()) {
            float var30 = var3;
            if (this.method1190(var30)) {
               return true;
            }

            MainHand var13 = this;
            Config var14 = var13.config11;
            Object var15 = var14.getValue();
            Boolean var16 = (Boolean)var15;
            boolean var17 = var16;
            if (!var17) {
               return false;
            }
         } else {
            MainHand var36 = this;
            Config var37 = var36.config11;
            Object var38 = var37.getValue();
            Boolean var39 = (Boolean)var38;
            boolean var40 = var39;
            if (!var40) {
               return false;
            }
         }

         float var23 = Helper149.method1945(MINECRAFTCLIENT.player.fallDistance, 1.0F) + 0.5F;
         float var35 = MINECRAFTCLIENT.player.getHealth();
         boolean var25;
         if (var23 > var35) {
            var25 = true;
         } else {
            var25 = false;
         }

         return var25;
      } else {
         return true;
      }
   }

   private boolean method1190(float var1) {
      for (Entity var7 : Lists.newArrayList(MINECRAFTCLIENT.world.getEntities())) {
         if (var7 != null && var7.isAlive() && var7 instanceof EndCrystalEntity var8) {
            ClientPlayerEntity var29 = MINECRAFTCLIENT.player;
            EndCrystalEntity var3 = var8;
            if (!(var29.squaredDistanceTo(var3) > 144.0)) {
               ClientPlayerEntity var34 = MINECRAFTCLIENT.player;
               Vec3d var45 = var8.getPos();
               double var9 = ErrorInHashHelper3.method2152(var34, var45, false);
               double var38 = var1;
               double var47 = var9;
               double var40 = var38 - var47;
               double var54 = this.config2.getValue().floatValue();
               if (!(var40 > var54)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private Item getItem371() {
      if (this.config6.getValue()) {
         if (!Offhand.method1195(Items.GOLDEN_APPLE)) {
            return Items.ENCHANTED_GOLDEN_APPLE;
         }

         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         RegistryEntry var2 = StatusEffects.ABSORPTION;
         if (var10.hasStatusEffect(var2)) {
            return Items.GOLDEN_APPLE;
         }

         if (!Offhand.method1195(Items.ENCHANTED_GOLDEN_APPLE)) {
            return Items.GOLDEN_APPLE;
         }
      }

      return Items.ENCHANTED_GOLDEN_APPLE;
   }

   private static ToJsonHelper method1191(String var0, Runnable var1) {
      return new ToJsonHelper(var0, -1, var1);
   }
}
