package net.hachimi.client.impl.module;

import com.google.common.collect.Lists;
import java.util.LinkedHashSet;
import java.util.Set;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DisableAlwaysEnum;
import net.hachimi.client.api.enums.TOTEMGAPPLEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.LivingEntityTravelPreEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper133;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Offhand extends Toggle {
   private static Offhand offhandModule;
   public final Config<TOTEMGAPPLEEnum> config1;
   public final Config<Float> config2;
   public final Config<Boolean> config6;
   public final Config<Boolean> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<DisableAlwaysEnum> config15;
   public final Config<Boolean> config16;
   public final Config<ToJsonHelper> config17;
   public final Config<ToJsonHelper> config18;
   private boolean flag;
   private boolean flag19;
   private int z;
   private int y;
   private Item x;
   private Item w;
   private boolean v;
   private long u;
   private boolean t;
   private int s;

   public Offhand() {
      super("Offhand", "Automatically replenishes the item in your offhand", COMBATMISCEnum.COMBAT);
      TOTEMGAPPLEEnum var171 = TOTEMGAPPLEEnum.TOTEM;
      TOTEMGAPPLEEnum[] var231 = TOTEMGAPPLEEnum.values();
      EnumConfig var69 = new EnumConfig<>("Item", "The item to wield in your offhand", var171, var231);
      Config var33 = this.register(var69);
      this.config1 = var33;
      Float var175 = 0.0F;
      Float var234 = 14.0F;
      Float var253 = 36.0F;
      NumberConfig var70 = new NumberConfig<>("Health", "The health required to fall below before swapping to a totem", var175, var234, var253);
      Config var35 = this.register(var70);
      this.config2 = var35;
      Boolean var179 = true;
      BooleanConfig var71 = new BooleanConfig("SwordGap", "Equips a golden apple if holding down the item use button", var179);
      Config var37 = this.register(var71);
      this.config6 = var37;
      Boolean var183 = false;
      BooleanConfig var72 = new BooleanConfig("PickaxeGap", "Equips a golden apple if holding down the item use button", var183);
      Config var39 = this.register(var72);
      this.config7 = var39;
      Boolean var187 = false;
      BooleanConfig var73 = new BooleanConfig("TotemGap", "Equips a golden apple if holding down the item use button", var187);
      Config var41 = this.register(var73);
      this.config8 = var41;
      Boolean var191 = false;
      BooleanConfig var74 = new BooleanConfig("RightclickGap", "Equips a golden apple if holding down the item use button", var191);
      Config var43 = this.register(var74);
      this.config9 = var43;
      Boolean var195 = true;
      BooleanConfig var75 = new BooleanConfig("Crapple", "Uses a normal golden apple if Absorption is present", var195);
      Config var45 = this.register(var75);
      this.config10 = var45;
      Boolean var199 = false;
      BooleanConfig var76 = new BooleanConfig("Lethal", "Calculates lethal damage sources", var199);
      Config var47 = this.register(var76);
      this.config11 = var47;
      Boolean var203 = false;
      BooleanConfig var77 = new BooleanConfig("Fall", "Calculates fall damage sources", var203);
      Config var49 = this.register(var77);
      this.config12 = var49;
      Boolean var207 = false;
      BooleanConfig var78 = new BooleanConfig("Alternative", "Replaces totem using the swap packet", var207);
      Config var51 = this.register(var78);
      this.config13 = var51;
      Boolean var211 = true;
      BooleanConfig var79 = new BooleanConfig("Screen", "Replace the totem in a non-inventory screen.", var211);
      Config var53 = this.register(var79);
      this.config14 = var53;
      DisableAlwaysEnum var214 = DisableAlwaysEnum.Disable;
      DisableAlwaysEnum[] var245 = DisableAlwaysEnum.values();
      EnumConfig var80 = new EnumConfig<>("AntiMiss", "Force replace totem to prevents fail", var214, var245);
      Config var55 = this.register(var80);
      this.config15 = var55;
      Boolean var218 = false;
      BooleanConfig var81 = new BooleanConfig("Debug", "Debug on death", var218);
      Config var57 = this.register(var81);
      this.config16 = var57;
      this.z = -1;
      this.s = -1;
      ToJsonHelper var224 = method1191(this.getId() + "-chorusswap", () -> {
         if (this.isFlag84()) {
            Offhand var4 = this;
            boolean var6;
            if (!this.flag) {
               var6 = true;
            } else {
               var6 = false;
            }

            var4.flag = var6;
         }
      });
      MacroConfig var82 = new MacroConfig("Chorus", "Swaps chorus item when click", var224);
      Config var61 = this.register(var82);
      this.config17 = var61;
      ToJsonHelper var230 = method1191(this.getId() + "-shieldswap", () -> {
         if (this.isFlag84()) {
            Offhand var4 = this;
            boolean var6;
            if (!this.flag19) {
               var6 = true;
            } else {
               var6 = false;
            }

            var4.flag19 = var6;
         }
      });
      MacroConfig var83 = new MacroConfig("Shield", "Swaps shield item when click", var230);
      Config var63 = this.register(var83);
      this.config18 = var63;
      this.s = -1;
      offhandModule = this;
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var30 = Managers.errorInHashManager;
         ToJsonHelper[] var66 = new ToJsonHelper[2];
         ToJsonHelper var121 = this.config17.getValue();
         var66[0] = var121;
         ToJsonHelper var125 = this.config18.getValue();
         var66[1] = var125;
         var30.setValue560(var66);
      }
   }

   public static Offhand getOffhandModule1193() {
      return offhandModule;
   }

   @Override
   public String getModuleData() {
      int var2 = method906(Items.TOTEM_OF_UNDYING);
      if (this.flag19) {
         return "Shield," + var2;
      }

      String var11;
      if (this.flag) {
         var11 = "Chorus, " + var2;
      } else {
         var11 = String.valueOf(var2);
      }

      return var11;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.z = -1;
      Object var6 = null;
      this.x = (Item)var6;
      Object var7 = null;
      this.w = (Item)var7;
   }

   @EventListener
   public void onLivingEntityTravelPreEvent(LivingEntityTravelPreEvent var1) {
      int var4 = method906(Items.TOTEM_OF_UNDYING);
      this.y = var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventListener(priority = 2147483646)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         StageEvent.EventStage var16 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
         if (var16 == var3) {
            Item var234 = this.config1.getValue().getItem1196();
            this.w = var234;
            if (!this.flag) {
               if (!this.flag19) {
                  if (!this.isFlag87()) {
                     Item var349 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
                     label243:
                     if (MINECRAFTCLIENT.options.useKey.isPressed()) {
                        label241: {
                           label240: {
                              label239: {
                                 label253: {
                                    label237: {
                                       label254: {
                                          label260: {
                                             label227:
                                             if (this.config6.getValue()) {
                                                if (!(var349 instanceof SwordItem) && !(var349 instanceof TridentItem) && !(var349 instanceof MaceItem)) {
                                                   if (!(var349 instanceof AxeItem)) {
                                                      break label227;
                                                   }

                                                   MinecraftClient var363 = MINECRAFTCLIENT;
                                                   ClientPlayerEntity var364 = var363.player;
                                                   ItemStack var365 = var364.getMainHandStack();
                                                   boolean var366 = method499(var365);
                                                   if (!var366) {
                                                      break label240;
                                                   }
                                                } else {
                                                   MinecraftClient var183 = MINECRAFTCLIENT;
                                                   ClientPlayerEntity var184 = var183.player;
                                                   ItemStack var185 = var184.getMainHandStack();
                                                   boolean var186 = method499(var185);
                                                   if (!var186) {
                                                      break label240;
                                                   }
                                                }

                                                Offhand var187 = this;
                                                Config var188 = var187.config7;
                                                Object var189 = var188.getValue();
                                                Boolean var190 = (Boolean)var189;
                                                boolean var191 = var190;
                                                if (!var191) {
                                                   break label254;
                                                }
                                                break label260;
                                             }

                                             Offhand var367 = this;
                                             Config var368 = var367.config7;
                                             Object var369 = var368.getValue();
                                             Boolean var370 = (Boolean)var369;
                                             boolean var371 = var370;
                                             if (!var371) {
                                                break label254;
                                             }
                                          }

                                          if (var349 instanceof PickaxeItem) {
                                             break label240;
                                          }

                                          Offhand var194 = this;
                                          Config var195 = var194.config8;
                                          Object var196 = var195.getValue();
                                          Boolean var197 = (Boolean)var196;
                                          boolean var198 = var197;
                                          if (!var198) {
                                             break label253;
                                          }
                                          break label237;
                                       }

                                       Offhand var372 = this;
                                       Config var373 = var372.config8;
                                       Object var374 = var373.getValue();
                                       Boolean var375 = (Boolean)var374;
                                       boolean var376 = var375;
                                       if (!var376) {
                                          break label253;
                                       }
                                    }

                                    Item var199 = var349;
                                    Item var301 = Items.TOTEM_OF_UNDYING;
                                    if (var199 == var301) {
                                       break label240;
                                    }

                                    Offhand var200 = this;
                                    Config var201 = var200.config9;
                                    Object var202 = var201.getValue();
                                    Boolean var203 = (Boolean)var202;
                                    boolean var204 = var203;
                                    if (!var204) {
                                       break label243;
                                    }
                                    break label239;
                                 }

                                 Offhand var377 = this;
                                 Config var378 = var377.config9;
                                 Object var379 = var378.getValue();
                                 Boolean var380 = (Boolean)var379;
                                 boolean var381 = var380;
                                 if (!var381) {
                                    break label243;
                                 }
                              }

                              float var382 = Helper149.method137();
                              Offhand var386 = this;
                              Config var387 = var386.config2;
                              Object var388 = var387.getValue();
                              Float var389 = (Float)var388;
                              float var390 = var389;
                              float var391;
                              int var383 = (var391 = var382 - var390) == 0.0F ? 0 : (var391 < 0.0F ? -1 : 1);
                              if (var383 < 0) {
                                 break label243;
                              }
                              break label241;
                           }

                           float var205 = Helper149.method137();
                           Offhand var302 = this;
                           Config var303 = var302.config2;
                           Object var304 = var303.getValue();
                           Float var305 = (Float)var304;
                           float var306 = var305;
                           float var392;
                           int var206 = (var392 = var205 - var306) == 0.0F ? 0 : (var392 < 0.0F ? -1 : 1);
                           if (var206 < 0) {
                              break label243;
                           }
                        }

                        HitResult var354 = MINECRAFTCLIENT.crosshairTarget;
                        if (var354 instanceof BlockHitResult) {
                           BlockPos var11 = ((BlockHitResult)var354).getBlockPos();
                           ClientWorld var216 = MINECRAFTCLIENT.world;
                           BlockPos var307 = var11;
                           if (!Helper133.method940(var216.getBlockState(var307))) {
                              Item var309 = this.getItem371();
                              this.w = var309;
                           }
                        } else {
                           Item var311 = this.getItem371();
                           this.w = var311;
                        }
                     }
                  } else {
                     Item var235 = Items.TOTEM_OF_UNDYING;
                     this.w = var235;
                  }
               } else {
                  Item var312 = Items.SHIELD;
                  this.w = var312;
               }
            } else {
               ItemCooldownManager var225 = MINECRAFTCLIENT.player.getItemCooldownManager();
               Item var313 = Items.CHORUS_FRUIT;
               if (var225.isCoolingDown(var313)) {
                  this.flag = false;
                  this.onMinecraftClient2TickPreEvent(var1);
                  return;
               }

               Item var316 = Items.CHORUS_FRUIT;
               this.w = var316;
            }

            Object var27 = this.config15.getValue();
            DisableAlwaysEnum var236 = DisableAlwaysEnum.Disable;
            if (var27 != var236) {
               Item var29 = this.w;
               Item var237 = Items.TOTEM_OF_UNDYING;
               if (var29 == var237) {
                  Offhand var65;
                  boolean var300;
                  label197: {
                     label196: {
                        label195: {
                           label194: {
                              int var8;
                              int var9;
                              if (!this.t) {
                                 Object var34 = this.config15.getValue();
                                 DisableAlwaysEnum var238 = DisableAlwaysEnum.Always;
                                 if (var34 != var238) {
                                    break label194;
                                 }

                                 MinecraftClient var35 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var36 = var35.player;
                                 ScreenHandler var37 = var36.currentScreenHandler;
                                 DefaultedList var38 = var37.slots;
                                 int var39 = var38.size();
                                 var8 = var39;
                                 byte var40 = 0;
                                 var9 = var40;
                              } else {
                                 MinecraftClient var355 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var356 = var355.player;
                                 ScreenHandler var357 = var356.currentScreenHandler;
                                 DefaultedList var358 = var357.slots;
                                 int var359 = var358.size();
                                 var8 = var359;
                                 byte var360 = 0;
                                 var9 = var360;
                              }

                              while (true) {
                                 int var41 = var9;
                                 int var239 = var8;
                                 if (var41 >= var239) {
                                    var65 = this;
                                    Offhand var384 = this;
                                    boolean var385 = var384.t;
                                    if (!var385) {
                                       break label196;
                                    }
                                    break label195;
                                 }

                                 int var241 = this.s + 1;
                                 this.s = var241;
                                 if (this.s == 45) {
                                    int var48 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                                    int var246 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                                    if (var48 == var246) {
                                       int var248 = this.s + 1;
                                       this.s = var248;
                                    }
                                 }

                                 int var51 = this.s;
                                 int var249 = var8;
                                 if (var51 >= var249) {
                                    this.s = 0;
                                 }

                                 int var10 = this.s;
                                 DefaultedList var58 = MINECRAFTCLIENT.player.currentScreenHandler.slots;
                                 int var251 = var10;
                                 Item var62 = ((Slot)var58.get(var251)).getStack().getItem();
                                 Item var252 = Items.TOTEM_OF_UNDYING;
                                 if (var62 == var252) {
                                    ClientPlayerInteractionManager var64 = MINECRAFTCLIENT.interactionManager;
                                    int var318 = var10;
                                    SlotActionType var6 = SlotActionType.SWAP;
                                    ClientPlayerEntity var336 = MINECRAFTCLIENT.player;
                                    var64.clickSlot(0, var318, 40, var6, var336);
                                    break;
                                 }

                                 var9++;
                              }
                           }

                           var65 = this;
                           Offhand var254 = this;
                           boolean var255 = var254.t;
                           if (!var255) {
                              break label196;
                           }
                        }

                        var300 = false;
                        break label197;
                     }

                     var300 = true;
                  }

                  var65.t = var300;
               }
            }

            Item var69 = MINECRAFTCLIENT.player.getOffHandStack().getItem();
            Item var257 = this.w;
            if (var69 != var257) {
               if (MINECRAFTCLIENT.player.currentScreenHandler.syncId == 0) {
                  int var348 = 35;
                  if (this.z != -1) {
                     if (this.x != null) {
                        PlayerInventory var102 = MINECRAFTCLIENT.player.getInventory();
                        int var266 = this.z;
                        Item var104 = var102.getStack(var266).getItem();
                        Item var268 = this.w;
                        if (var104.equals(var268)) {
                           Item var107 = this.x;
                           Item var272 = MINECRAFTCLIENT.player.getOffHandStack().getItem();
                           if (var107.equals(var272)) {
                              var348 = this.z;
                              this.z = -1;
                              Object var274 = null;
                              this.x = (Item)var274;
                           }
                        }
                     }

                     if (var348 < 0) {
                        return;
                     }

                     int var114 = var348;
                     if (var114 < 0) {
                        return;
                     }
                  } else {
                     int var361 = var348;
                     if (var361 < 0) {
                        return;
                     }
                  }

                  int var362;
                  do {
                     PlayerInventory var117 = MINECRAFTCLIENT.player.getInventory();
                     int var275 = var348;
                     Item var119 = var117.getStack(var275).getItem();
                     Item var277 = this.w;
                     if (var119 == var277) {
                        if (var348 < 9) {
                           Item var280 = this.w;
                           this.x = var280;
                           int var281 = var348;
                           this.z = var281;
                        }

                        int var161;
                        if (var348 >= 9) {
                           var161 = var348;
                        } else {
                           var161 = var348 + 36;
                        }

                        int var353 = var161;
                        this.v = true;
                        if (this.config13.getValue()) {
                           ClientPlayerInteractionManager var132 = MINECRAFTCLIENT.interactionManager;
                           int var321 = var353;
                           SlotActionType var332 = SlotActionType.SWAP;
                           ClientPlayerEntity var340 = MINECRAFTCLIENT.player;
                           var132.clickSlot(0, var321, 40, var332, var340);
                           this.v = false;
                           return;
                        }

                        Item var138 = MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().getItem();
                        Item var288 = this.w;
                        if (var138 != var288) {
                           ClientPlayerInteractionManager var140 = MINECRAFTCLIENT.interactionManager;
                           int var322 = var353;
                           SlotActionType var333 = SlotActionType.PICKUP;
                           ClientPlayerEntity var342 = MINECRAFTCLIENT.player;
                           var140.clickSlot(0, var322, 0, var333, var342);
                        }

                        Item var145 = MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().getItem();
                        Item var291 = this.w;
                        if (var145 == var291) {
                           ClientPlayerInteractionManager var147 = MINECRAFTCLIENT.interactionManager;
                           SlotActionType var334 = SlotActionType.PICKUP;
                           ClientPlayerEntity var344 = MINECRAFTCLIENT.player;
                           var147.clickSlot(0, 45, 0, var334, var344);
                           int var295 = method906(Items.TOTEM_OF_UNDYING) + 1;
                           this.y = var295;
                        }

                        this.v = false;
                        if (!MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                           Item var158 = MINECRAFTCLIENT.player.getOffHandStack().getItem();
                           Item var298 = this.w;
                           if (var158 == var298) {
                              ClientPlayerInteractionManager var160 = MINECRAFTCLIENT.interactionManager;
                              int var325 = var353;
                              SlotActionType var335 = SlotActionType.PICKUP;
                              ClientPlayerEntity var346 = MINECRAFTCLIENT.player;
                              var160.clickSlot(0, var325, 0, var335, var346);
                              break;
                           }
                        }

                        var348 += -1;
                     } else {
                        var348 += -1;
                     }

                     var362 = var348;
                  } while (var362 >= 0);
               } else {
                  if (this.config14.getValue()) {
                     for (Slot var351 : MINECRAFTCLIENT.player.currentScreenHandler.slots) {
                        Item var91 = var351.getStack().getItem();
                        Item var259 = this.w;
                        if (var91 == var259) {
                           ClientPlayerInteractionManager var93 = MINECRAFTCLIENT.interactionManager;
                           int var263 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                           int var320 = var351.id;
                           SlotActionType var331 = SlotActionType.SWAP;
                           ClientPlayerEntity var338 = MINECRAFTCLIENT.player;
                           var93.clickSlot(var263, var320, 40, var331, var338);
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Packet var5 = var1.getPacket417();
            if (var5 instanceof HealthUpdateS2CPacket && ((HealthUpdateS2CPacket)var5).getHealth() <= 0.0F && this.config16.getValue()) {
               if (this.y <= 0) {
                  return;
               }

               Set var7 = this.getSet63();
               if (var7.isEmpty()) {
                  long var33 = System.currentTimeMillis();
                  long var67 = this.u;
                  HachimiHelper2.setValue55("Failed to replace totem in " + (var33 - var67) + "ms!");
               } else {
                  Set var66 = var7;
                  HachimiHelper2.setValue55("Failed to replace totem! Possible reasons: " + String.join(", ", var66));
               }
            }

            if (var5 instanceof ScreenHandlerSlotUpdateS2CPacket var70 && var70.getSlot() == 45) {
               Item var47 = this.w;
               Item var61 = Items.TOTEM_OF_UNDYING;
               if (var47 == var61) {
                  Item var51 = MINECRAFTCLIENT.player.getOffHandStack().getItem();
                  Item var62 = Items.TOTEM_OF_UNDYING;
                  if (var51 != var62) {
                     return;
                  }

                  if (!var70.getStack().isEmpty()) {
                     return;
                  }

                  long var63 = System.currentTimeMillis();
                  this.u = var63;
               }
            }
         }
      }
   }

   private Set<String> getSet63() {
      LinkedHashSet var1 = new LinkedHashSet();
      LinkedHashSet var4 = var1;
      if (MINECRAFTCLIENT.player.currentScreenHandler.syncId != 0) {
         boolean var10 = var4.add("Current screen handler is not the player inventory");
      }

      if (!MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
         boolean var17 = var4.add("Totem was not placed in offhand on time");
      }

      return var4;
   }

   public boolean isFlag87() {
      float var3 = Helper149.method137();
      float var4 = var3;
      float var29 = this.config2.getValue();
      if (!(var4 <= var29)) {
         if (this.config11.getValue()) {
            float var30 = var3;
            if (this.method1190(var30)) {
               return true;
            }

            Offhand var13 = this;
            Config var14 = var13.config12;
            Object var15 = var14.getValue();
            Boolean var16 = (Boolean)var15;
            boolean var17 = var16;
            if (!var17) {
               return false;
            }
         } else {
            Offhand var36 = this;
            Config var37 = var36.config12;
            Object var38 = var37.getValue();
            Boolean var39 = (Boolean)var38;
            boolean var40 = var39;
            if (!var40) {
               return false;
            }
         }

         float var23 = Helper149.method1945(MINECRAFTCLIENT.player.fallDistance, 1.0F) + 0.5F;
         float var35 = MINECRAFTCLIENT.player.getHealth();
         return var23 > var35;
      } else {
         return true;
      }
   }

   private boolean method1190(float var1) {
      for (Entity var7 : Lists.newArrayList(MINECRAFTCLIENT.world.getEntities())) {
         if (var7 != null && var7.isAlive() && var7 instanceof EndCrystalEntity var8) {
            ClientPlayerEntity var28 = MINECRAFTCLIENT.player;
            EndCrystalEntity var3 = var8;
            if (!(var28.squaredDistanceTo(var3) > 144.0)) {
               ClientPlayerEntity var33 = MINECRAFTCLIENT.player;
               Vec3d var45 = var8.getPos();
               double var9 = ErrorInHashHelper3.method2152(var33, var45, false);
               double var37 = var1;
               double var47 = var9;
               double var39 = var37 - var47;
               double var54 = this.config2.getValue().floatValue();
               if (!(var39 > var54)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private Item getItem371() {
      if (this.config10.getValue()) {
         if (!method1195(Items.GOLDEN_APPLE)) {
            return Items.ENCHANTED_GOLDEN_APPLE;
         }

         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         RegistryEntry var2 = StatusEffects.ABSORPTION;
         if (var10.hasStatusEffect(var2)) {
            return Items.GOLDEN_APPLE;
         }

         if (!method1195(Items.ENCHANTED_GOLDEN_APPLE)) {
            return Items.GOLDEN_APPLE;
         }
      }

      return Items.ENCHANTED_GOLDEN_APPLE;
   }

   public static boolean method1195(Item var0) {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      int var3 = 0;

      while (var3 < 36) {
         PlayerInventory var11 = MINECRAFTCLIENT.player.getInventory();
         int var19 = var3;
         ItemStack var4 = var11.getStack(var19);
         if (!var4.isEmpty()) {
            if (var4.getItem() == var0) {
               return true;
            }

            var3++;
         } else {
            var3++;
         }
      }

      return false;
   }

   public static int method906(Item var0) {
      if (MINECRAFTCLIENT.player == null) {
         return 0;
      }

      int var3 = 0;
      ItemStack var4 = MINECRAFTCLIENT.player.getOffHandStack();
      if (var4.getItem() == var0) {
         int var15 = var3;
         int var29 = var4.getCount();
         var3 = var15 + var29;
      }

      for (int var5 = 0; var5 < 36; var5++) {
         PlayerInventory var21 = MINECRAFTCLIENT.player.getInventory();
         int var31 = var5;
         ItemStack var6 = var21.getStack(var31);
         if (var6.getItem() == var0) {
            int var25 = var3;
            int var34 = var6.getCount();
            var3 = var25 + var34;
         }
      }

      return var3;
   }

   public static boolean method499(ItemStack var0) {
      if (!(var0.getItem() instanceof SwordItem)) {
         return false;
      }

      ComponentType<NbtComponent> var2 = DataComponentTypes.CUSTOM_DATA;
      NbtComponent var5 = var0.get(var2);
      boolean var16;
      if (var5 != null) {
         if (var5.toString().contains("\"VB|Protocol1_21_11To1_21_9|id\":1302")) {
            var16 = true;
         } else {
            var16 = false;
         }
      } else {
         var16 = false;
      }

      return var16;
   }

   private static ToJsonHelper method1191(String var0, Runnable var1) {
      return new ToJsonHelper(var0, -1, var1);
   }
}
