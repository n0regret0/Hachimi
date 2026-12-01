package net.hachimi.client.impl.module;

import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class AutoPotion extends Rotation {
   public static AutoPotion autoPotionModule;
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<NormalPacketEnum6> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   private final Helper98 helper98;

   public AutoPotion() {
      super("AutoPotion", "Automatically throws pot silently.", COMBATMISCEnum.COMBAT, 900);
      Float var154 = 0.0F;
      Float var190 = 2.0F;
      Float var211 = 10.0F;
      NumberConfig var60 = new NumberConfig<>("Delay", "Interval between throwing potions (seconds)", var154, var190, var211);
      Config var35 = this.register(var60);
      this.config1 = var35;
      Boolean var158 = true;
      BooleanConfig var61 = new BooleanConfig("SwapAlternative", "Uses inventory swap for swapping to potions", var158);
      Config var37 = this.register(var61);
      this.config2 = var37;
      Boolean var162 = false;
      BooleanConfig var62 = new BooleanConfig("Always", "Always inventory swap", var162, () -> this.config2.getValue());
      Config var39 = this.register(var62);
      this.config6 = var39;
      NormalPacketEnum6 var165 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var196 = NormalPacketEnum6.values();
      EnumConfig var63 = new EnumConfig<>("Swing", "Swing side for throw", var165, var196);
      Config var41 = this.register(var63);
      this.config7 = var41;
      Boolean var169 = false;
      BooleanConfig var64 = new BooleanConfig("Speed", "Throw out the Speed potion", var169);
      Config var43 = this.register(var64);
      this.config8 = var43;
      Boolean var173 = false;
      BooleanConfig var65 = new BooleanConfig("Resistance", "Throw out the Resistance potion", var173);
      Config var45 = this.register(var65);
      this.config9 = var45;
      Boolean var177 = false;
      BooleanConfig var66 = new BooleanConfig("Strength", "Throw out the Strength potion", var177);
      Config var47 = this.register(var66);
      this.config10 = var47;
      Boolean var181 = true;
      BooleanConfig var67 = new BooleanConfig("MultiTask", "Allows throwing while using items", var181);
      Config var49 = this.register(var67);
      this.config11 = var49;
      Boolean var185 = false;
      BooleanConfig var68 = new BooleanConfig("GroundOnly", "Only throw potions while on ground", var185);
      Config var51 = this.register(var68);
      this.config12 = var51;
      Helper98 var52 = new Helper98();
      this.helper98 = var52;
      autoPotionModule = this;
      String var204 = this.getId() + "-resistance";
      ToJsonHelper var145 = new ToJsonHelper(var204, -1, () -> {
         RegistryEntry var2 = StatusEffects.RESISTANCE;
         boolean var3 = this.method1136(var2);
      });
      MacroConfig var53 = new MacroConfig("ResistanceKey", "Press to throw out the Resistance potion", var145);
      Config var11 = this.register(var53);
      String var207 = this.getId() + "-strength";
      ToJsonHelper var148 = new ToJsonHelper(var207, -1, () -> {
         RegistryEntry var2 = StatusEffects.STRENGTH;
         boolean var3 = this.method1136(var2);
      });
      MacroConfig var54 = new MacroConfig("StrengthKey", "Press to throw out the Strength potion", var148);
      Config var12 = this.register(var54);
      String var210 = this.getId() + "-speed";
      ToJsonHelper var151 = new ToJsonHelper(var210, -1, () -> {
         RegistryEntry var2 = StatusEffects.SPEED;
         boolean var3 = this.method1136(var2);
      });
      MacroConfig var55 = new MacroConfig("SpeedKey", "Press to throw out the Speed potion", var151);
      Config var13 = this.register(var55);
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var32 = Managers.errorInHashManager;
         ToJsonHelper[] var57 = new ToJsonHelper[3];
         ToJsonHelper var110 = (ToJsonHelper)var13.getValue();
         var57[0] = var110;
         ToJsonHelper var113 = (ToJsonHelper)var12.getValue();
         var57[1] = var113;
         ToJsonHelper var116 = (ToJsonHelper)var11.getValue();
         var57[2] = var116;
         var32.setValue560(var57);
      }
   }

   public static AutoPotion getAutoPotionModule1135() {
      return autoPotionModule;
   }

   public int method872(RegistryEntry<StatusEffect> var1) {
      if (MINECRAFTCLIENT.player == null) {
         return -1;
      }

      byte var43;
      if (this.config2.getValue()) {
         var43 = 45;
      } else {
         var43 = 9;
      }

      byte var5 = var43;
      int var6 = 0;

      while (true) {
         int var19 = var6;
         byte var3 = var5;
         if (var19 >= var3) {
            return -1;
         }

         PlayerInventory var22 = MINECRAFTCLIENT.player.getInventory();
         int var44 = var6;
         ItemStack var7 = var22.getStack(var44);
         Item var25 = var7.getItem();
         Item var45 = Items.SPLASH_POTION;
         if (var25 == var45) {
            ItemStack var26 = var7;
            ComponentType var46 = DataComponentTypes.POTION_CONTENTS;
            PotionContentsComponent var4 = PotionContentsComponent.DEFAULT;
            Iterator var9 = var26.getOrDefault(var46, var4).getEffects().iterator();

            while (var9.hasNext()) {
               if (((StatusEffectInstance)var9.next()).getEffectType() == var1) {
                  int var40;
                  if (var6 < 9) {
                     var40 = var6 + 36;
                  } else {
                     var40 = var6;
                  }

                  return var40;
               }
            }

            var6++;
         } else {
            var6++;
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Helper98 var11 = this.helper98;
            Float var80 = this.config1.getValue() * 1000.0F;
            if (var11.method1912(var80)) {
               if (!this.config11.getValue()) {
                  if (MINECRAFTCLIENT.player.isUsingItem()) {
                     return;
                  }

                  boolean var21 = Blink.isFlag415();
                  if (var21) {
                     return;
                  }
               } else {
                  boolean var92 = Blink.isFlag415();
                  if (var92) {
                     return;
                  }
               }

               label116: {
                  label88: {
                     label106: {
                        label86: {
                           label85: {
                              label84: {
                                 if (this.config12.getValue()) {
                                    if (MINECRAFTCLIENT.player.isOnGround()) {
                                       AutoPotion var93 = this;
                                       Config var94 = var93.config9;
                                       Object var95 = var94.getValue();
                                       Boolean var96 = (Boolean)var95;
                                       boolean var97 = var96;
                                       if (!var97) {
                                          break label85;
                                       }
                                       break label84;
                                    }

                                    if (!Helper149.method2224(1.0)) {
                                       return;
                                    }

                                    ClientPlayerEntity var34 = MINECRAFTCLIENT.player;
                                    BlockPos var91 = MINECRAFTCLIENT.player.getBlockPos().down();
                                    Box var81 = new Box(var91);
                                    if (!Velocity.method922(var34, var81)) {
                                       return;
                                    }
                                 }

                                 AutoPotion var36 = this;
                                 Config var37 = var36.config9;
                                 Object var38 = var37.getValue();
                                 Boolean var39 = (Boolean)var38;
                                 boolean var40 = var39;
                                 if (!var40) {
                                    break label85;
                                 }
                              }

                              ClientPlayerEntity var42 = MINECRAFTCLIENT.player;
                              RegistryEntry var82 = StatusEffects.RESISTANCE;
                              StatusEffectInstance var6 = var42.getStatusEffect(var82);
                              if (var6 != null) {
                                 if (var6.getAmplifier() >= 1) {
                                    AutoPotion var51 = this;
                                    Config var52 = var51.config8;
                                    Object var53 = var52.getValue();
                                    Boolean var54 = (Boolean)var53;
                                    boolean var55 = var54;
                                    if (!var55) {
                                       break label106;
                                    }
                                    break label86;
                                 }

                                 AutoPotion var47 = this;
                                 RegistryEntry var84 = StatusEffects.RESISTANCE;
                                 boolean var48 = var47.method1136(var84);
                                 if (var48) {
                                    break label116;
                                 }
                              } else {
                                 AutoPotion var98 = this;
                                 RegistryEntry var110 = StatusEffects.RESISTANCE;
                                 boolean var99 = var98.method1136(var110);
                                 if (var99) {
                                    break label116;
                                 }
                              }
                           }

                           AutoPotion var100 = this;
                           Config var101 = var100.config8;
                           Object var102 = var101.getValue();
                           Boolean var103 = (Boolean)var102;
                           boolean var104 = var103;
                           if (!var104) {
                              break label106;
                           }
                        }

                        ClientPlayerEntity var57 = MINECRAFTCLIENT.player;
                        RegistryEntry var85 = StatusEffects.SPEED;
                        if (var57.hasStatusEffect(var85)) {
                           AutoPotion var61 = this;
                           Config var62 = var61.config10;
                           Object var63 = var62.getValue();
                           Boolean var64 = (Boolean)var63;
                           boolean var65 = var64;
                           if (!var65) {
                              return;
                           }
                           break label88;
                        }

                        RegistryEntry var86 = StatusEffects.SPEED;
                        if (this.method1136(var86)) {
                           this.helper98.execute1919();
                           return;
                        }
                     }

                     AutoPotion var105 = this;
                     Config var106 = var105.config10;
                     Object var107 = var106.getValue();
                     Boolean var108 = (Boolean)var107;
                     boolean var109 = var108;
                     if (!var109) {
                        return;
                     }
                  }

                  ClientPlayerEntity var67 = MINECRAFTCLIENT.player;
                  RegistryEntry var87 = StatusEffects.STRENGTH;
                  if (!var67.hasStatusEffect(var87)) {
                     RegistryEntry var88 = StatusEffects.STRENGTH;
                     if (this.method1136(var88)) {
                        this.helper98.execute1919();
                     }
                  }

                  return;
               }

               this.helper98.execute1919();
            }
         }
      }
   }

   public boolean method1136(RegistryEntry<StatusEffect> var1) {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      int var5;
      if (!this.config11.getValue()) {
         if (MINECRAFTCLIENT.player.isUsingItem()) {
            return false;
         }

         AutoPotion var17 = this;
         RegistryEntry var3 = var1;
         int var18 = var17.method872(var3);
         var5 = var18;
         int var19 = var5;
         byte var72 = -1;
         if (var19 == var72) {
            return false;
         }
      } else {
         AutoPotion var89 = this;
         RegistryEntry var88 = var1;
         int var90 = var89.method872(var88);
         var5 = var90;
         int var91 = var5;
         byte var94 = -1;
         if (var91 == var94) {
            return false;
         }
      }

      int var6;
      float var7;
      label56: {
         label55: {
            var6 = Managers.manager6.method77();
            var7 = MINECRAFTCLIENT.player.getYaw();
            if (this.config2.getValue()) {
               if (this.config6.getValue()) {
                  Manager6 var35 = Managers.manager6;
                  int var73 = var5;
                  int var4 = var6;
                  var35.method203(var73, var4);
                  break label56;
               }

               int var62 = var5;
               byte var82 = 9;
               if (var62 < var82) {
                  break label55;
               }
            } else {
               int var93 = var5;
               byte var96 = 9;
               if (var93 < var96) {
                  break label55;
               }
            }

            if (this.config2.getValue()) {
               Manager6 var68 = Managers.manager6;
               int var83 = var5;
               int var87 = var6;
               var68.method203(var83, var87);
            }
            break label56;
         }

         Manager6 var69 = Managers.manager6;
         int var84 = var5;
         var69.setValue83(var84);
      }

      label46: {
         label45: {
            Helper110.method755(var7, 90.0F);
            Managers.singleplayerManager.setValue614(var1x -> {
               Hand var3x = Hand.MAIN_HAND;
               return new PlayerInteractItemC2SPacket(var3x, var1x, var7, 90.0F);
            });
            NormalPacketEnum6 var41 = this.config7.getValue();
            Hand var77 = Hand.MAIN_HAND;
            var41.swing(var77);
            if (this.config2.getValue()) {
               if (this.config6.getValue()) {
                  Manager6 var52 = Managers.manager6;
                  int var78 = var5;
                  int var85 = var6;
                  var52.method203(var78, var85);
                  break label46;
               }

               int var54 = var5;
               byte var79 = 9;
               if (var54 < var79) {
                  break label45;
               }
            } else {
               int var92 = var5;
               byte var95 = 9;
               if (var92 < var95) {
                  break label45;
               }
            }

            if (this.config2.getValue()) {
               Manager6 var61 = Managers.manager6;
               int var81 = var5;
               int var86 = var6;
               var61.method203(var81, var86);
            }
            break label46;
         }

         Manager6 var55 = Managers.manager6;
         int var80 = var6;
         var55.setValue83(var80);
      }

      Helper110.execute52();
      return true;
   }
}
