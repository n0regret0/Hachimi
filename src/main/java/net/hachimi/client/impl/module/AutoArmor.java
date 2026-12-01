package net.hachimi.client.impl.module;

import java.util.PriorityQueue;
import java.util.Queue;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BLASTPROTECTIONPROTECTIONEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.CompareToHelper3;
import net.hachimi.client.util.Helper63;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

public class AutoArmor extends Toggle {
   private static AutoArmor autoArmorModule;
   public Config<BLASTPROTECTIONPROTECTIONEnum> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   public Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   private final Queue<CompareToHelper3> queue;
   private final Queue<CompareToHelper3> queue10;
   private final Queue<CompareToHelper3> queue11;
   private final Queue<CompareToHelper3> queue12;
   private boolean flag;

   public static AutoArmor getAutoArmorModule1469() {
      return autoArmorModule;
   }

   public AutoArmor() {
      super("AutoArmor", "Automatically replaces armor pieces", COMBATMISCEnum.PLAYER);
      BLASTPROTECTIONPROTECTIONEnum var79 = BLASTPROTECTIONPROTECTIONEnum.BLAST_PROTECTION;
      BLASTPROTECTIONPROTECTIONEnum[] var100 = BLASTPROTECTIONPROTECTIONEnum.values();
      EnumConfig var41 = new EnumConfig<>("Priority", "Armor enchantment priority", var79, var100);
      Config var24 = this.register(var41);
      this.config1 = var24;
      Float var83 = 0.0F;
      Float var103 = 0.0F;
      Float var108 = 20.0F;
      NONEDEFAULTEnum var10 = NONEDEFAULTEnum.PERCENT;
      NumberConfig var42 = new NumberConfig<>("MinDurability", "Durability percent to replace armor", var83, var103, var108, var10);
      Config var26 = this.register(var42);
      this.config2 = var26;
      Boolean var87 = true;
      BooleanConfig var43 = new BooleanConfig("ElytraPriority", "Prioritizes existing elytras in the chestplate armor slot", var87);
      Config var28 = this.register(var43);
      this.config6 = var28;
      Boolean var91 = true;
      BooleanConfig var44 = new BooleanConfig("Leggings-BlastPriority", "Prioritizes Blast Protection leggings", var91);
      Config var30 = this.register(var44);
      this.config7 = var30;
      Boolean var95 = true;
      BooleanConfig var45 = new BooleanConfig("NoBinding", "Avoids armor with the Curse of Binding enchantment", var95);
      Config var32 = this.register(var45);
      this.config8 = var32;
      Boolean var99 = false;
      BooleanConfig var46 = new BooleanConfig("AllowInventory", "Allows armor to be swapped while in the inventory menu", var99);
      Config var34 = this.register(var46);
      this.config9 = var34;
      PriorityQueue var35 = new PriorityQueue();
      this.queue = var35;
      PriorityQueue var36 = new PriorityQueue();
      this.queue10 = var36;
      PriorityQueue var37 = new PriorityQueue();
      this.queue11 = var37;
      PriorityQueue var38 = new PriorityQueue();
      this.queue12 = var38;
      autoArmorModule = this;
   }

   public void execute59() {
      this.flag = true;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (this.flag) {
         this.flag = false;
      } else {
         int var8;
         if (MINECRAFTCLIENT.currentScreen != null) {
            if (!(MINECRAFTCLIENT.currentScreen instanceof InventoryScreen)) {
               return;
            }

            if (!this.config9.getValue()) {
               return;
            }

            AutoArmor var25 = this;
            Queue var26 = var25.queue;
            var26.clear();
            AutoArmor var27 = this;
            Queue var28 = var27.queue10;
            var28.clear();
            AutoArmor var29 = this;
            Queue var30 = var29.queue11;
            var30.clear();
            AutoArmor var31 = this;
            Queue var32 = var31.queue12;
            var32.clear();
            byte var33 = 0;
            var8 = var33;
         } else {
            AutoArmor var190 = this;
            Queue var191 = var190.queue;
            var191.clear();
            AutoArmor var192 = this;
            Queue var193 = var192.queue10;
            var193.clear();
            AutoArmor var194 = this;
            Queue var195 = var194.queue11;
            var195.clear();
            AutoArmor var196 = this;
            Queue var197 = var196.queue12;
            var197.clear();
            byte var198 = 0;
            var8 = var198;
         }

         for (; var8 < 36; var8++) {
            PlayerInventory var92 = MINECRAFTCLIENT.player.getInventory();
            int var155 = var8;
            ItemStack var182 = var92.getStack(var155);
            if (!var182.isEmpty() && var182.getItem() instanceof ArmorItem var183) {
               int var188;
               if (this.config8.getValue()) {
                  ItemStack var156 = var182;
                  RegistryKey var179 = Enchantments.BINDING_CURSE;
                  if (this.method1471(var156, var179)) {
                     continue;
                  }

                  ArmorItem var109 = var183;
                  EquipmentSlot var110 = var109.getSlotType();
                  int var111 = var110.getEntitySlotId();
                  var188 = var111;
                  ItemStack var112 = var182;
                  int var113 = var112.getMaxDamage();
                  ItemStack var157 = var182;
                  int var158 = var157.getDamage();
                  int var114 = var113 - var158;
                  float var115 = var114;
                  ItemStack var159 = var182;
                  int var160 = var159.getMaxDamage();
                  float var161 = var160;
                  float var116 = var115 / var161;
                  float var12 = var116;
                  float var117 = var12;
                  AutoArmor var162 = this;
                  Config var163 = var162.config2;
                  Object var164 = var163.getValue();
                  Float var165 = (Float)var164;
                  float var166 = var165;
                  float var231;
                  int var118 = (var231 = var117 - var166) == 0.0F ? 0 : (var231 < 0.0F ? -1 : 1);
                  if (var118 < 0) {
                     continue;
                  }
               } else {
                  ArmorItem var206 = var183;
                  EquipmentSlot var207 = var206.getSlotType();
                  int var208 = var207.getEntitySlotId();
                  var188 = var208;
                  ItemStack var209 = var182;
                  int var210 = var209.getMaxDamage();
                  ItemStack var221 = var182;
                  int var222 = var221.getDamage();
                  int var211 = var210 - var222;
                  float var212 = var211;
                  ItemStack var223 = var182;
                  int var224 = var223.getMaxDamage();
                  float var225 = var224;
                  float var213 = var212 / var225;
                  float var189 = var213;
                  float var214 = var189;
                  AutoArmor var226 = this;
                  Config var227 = var226.config2;
                  Object var228 = var227.getValue();
                  Float var229 = (Float)var228;
                  float var230 = var229;
                  float var232;
                  int var215 = (var232 = var214 - var230) == 0.0F ? 0 : (var232 < 0.0F ? -1 : 1);
                  if (var215 < 0) {
                     continue;
                  }
               }

               int var5 = var188;
               int var6 = var8;
               ItemStack var7 = var182;
               CompareToHelper3 var119 = new CompareToHelper3(this, var5, var6, var7);
               CompareToHelper3 var13 = var119;
               switch (var188) {
                  case 0:
                     Queue var122 = this.queue;
                     CompareToHelper3 var167 = var13;
                     boolean var123 = var122.add(var167);
                     break;
                  case 1:
                     Queue var128 = this.queue10;
                     CompareToHelper3 var169 = var13;
                     boolean var129 = var128.add(var169);
                     break;
                  case 2:
                     Queue var125 = this.queue11;
                     CompareToHelper3 var168 = var13;
                     boolean var126 = var125.add(var168);
                     break;
                  case 3:
                     Queue var131 = this.queue12;
                     CompareToHelper3 var170 = var13;
                     boolean var132 = var131.add(var170);
               }
            }
         }

         for (byte var181 = 0; var181 < 4; var181 += 1) {
            PlayerInventory var39 = MINECRAFTCLIENT.player.getInventory();
            byte var135 = var181;
            ItemStack var9 = var39.getArmorStack(var135);
            float var10;
            if (this.config6.getValue()) {
               Item var47 = var9.getItem();
               Item var136 = Items.ELYTRA;
               if (var47 == var136) {
                  continue;
               }

               ItemStack var48 = var9;
               int var49 = var48.getMaxDamage();
               ItemStack var137 = var9;
               int var138 = var137.getDamage();
               int var50 = var49 - var138;
               float var51 = var50;
               ItemStack var139 = var9;
               int var140 = var139.getMaxDamage();
               float var141 = var140;
               float var52 = var51 / var141;
               var10 = var52;
               ItemStack var53 = var9;
               boolean var54 = var53.isEmpty();
               if (!var54) {
                  continue;
               }
            } else {
               ItemStack var199 = var9;
               int var200 = var199.getMaxDamage();
               ItemStack var216 = var9;
               int var217 = var216.getDamage();
               int var201 = var200 - var217;
               float var202 = var201;
               ItemStack var218 = var9;
               int var219 = var218.getMaxDamage();
               float var220 = var219;
               float var203 = var202 / var220;
               var10 = var203;
               ItemStack var204 = var9;
               boolean var205 = var204.isEmpty();
               if (!var205) {
                  continue;
               }
            }

            float var55 = var10;
            float var146 = this.config2.getValue();
            if (!(var55 >= var146)) {
               switch (var181) {
                  case 0:
                     if (!this.queue.isEmpty()) {
                        CompareToHelper3 var186 = this.queue.poll();
                        int var154 = var186.method1473();
                        int var178 = var186.method1474();
                        this.method203(var154, var178);
                     }
                     break;
                  case 1:
                     if (!this.queue10.isEmpty()) {
                        CompareToHelper3 var184 = this.queue10.poll();
                        int var150 = var184.method1473();
                        int var174 = var184.method1474();
                        this.method203(var150, var174);
                     }
                     break;
                  case 2:
                     if (!this.queue11.isEmpty()) {
                        CompareToHelper3 var185 = this.queue11.poll();
                        int var152 = var185.method1473();
                        int var176 = var185.method1474();
                        this.method203(var152, var176);
                     }
                     break;
                  case 3:
                     if (!this.queue12.isEmpty()) {
                        CompareToHelper3 var11 = this.queue12.poll();
                        int var148 = var11.method1473();
                        int var172 = var11.method1474();
                        this.method203(var148, var172);
                     }
               }
            }
         }
      }
   }

   public int method1470(EquipmentSlot var1) {
      if (MINECRAFTCLIENT.player == null) {
         return -1;
      }

      CompareToHelper3 var42;
      label64: {
         label63: {
            label62: {
               label61: {
                  label60: {
                     label59: {
                        int[] var7 = Helper63.ARRAY;
                        int var43 = var1.ordinal();
                        byte var44;
                        switch (var7[var43]) {
                           case 1:
                              var44 = 3;
                              break;
                           case 2:
                              var44 = 2;
                              byte var10 = var44;
                              switch (var10) {
                                 case 0:
                                    break label59;
                                 case 1:
                                    break label60;
                                 case 2:
                                    break label61;
                                 case 3:
                                    break label62;
                                 default:
                                    break label63;
                              }
                           case 3:
                              var44 = 1;
                              break;
                           case 4:
                              var44 = 0;
                              break;
                           default:
                              return -1;
                        }

                        byte var45 = var44;
                        switch (var45) {
                           case 0:
                              break;
                           case 1:
                              break label60;
                           case 2:
                              break label61;
                           case 3:
                              break label62;
                           default:
                              break label63;
                        }
                     }

                     if (this.queue12.isEmpty()) {
                        var42 = null;
                     } else {
                        var42 = this.queue12.peek();
                     }
                     break label64;
                  }

                  if (this.queue11.isEmpty()) {
                     var42 = null;
                  } else {
                     var42 = this.queue11.peek();
                  }
                  break label64;
               }

               if (this.queue10.isEmpty()) {
                  var42 = null;
               } else {
                  var42 = this.queue10.peek();
               }
               break label64;
            }

            if (this.queue.isEmpty()) {
               var42 = null;
            } else {
               var42 = this.queue.peek();
            }
            break label64;
         }

         var42 = null;
      }

      CompareToHelper3 var4 = var42;
      int var41;
      if (var4 != null) {
         var41 = var4.method1474();
      } else {
         var41 = -1;
      }

      return var41;
   }

   public void method203(int var1, int var2) {
      ItemStack var6 = MINECRAFTCLIENT.player.getInventory().getArmorStack(var1);
      int var34 = 8 - var1;
      Manager6 var13 = Managers.manager6;
      int var30;
      if (var2 < 9) {
         var30 = var2 + 36;
      } else {
         var30 = var2;
      }

      int var14 = var13.method626(var30);
      boolean var22;
      if (!var6.isEmpty()) {
         var22 = true;
      } else {
         var22 = false;
      }

      boolean var7 = var22;
      Manager6 var17 = Managers.manager6;
      int var26 = var34;
      int var18 = var17.method626(var26);
      if (var7) {
         Manager6 var20 = Managers.manager6;
         int var29;
         if (var2 < 9) {
            var29 = var2 + 36;
         } else {
            var29 = var2;
         }

         int var21 = var20.method626(var29);
      }
   }

   public boolean method1471(ItemStack var1, RegistryKey<Enchantment> var2) {
      ComponentMap var7 = var1.getComponents();
      ComponentType var4 = DataComponentTypes.ENCHANTMENTS;
      if (var7.contains(var4)) {
         ComponentMap var10 = var1.getComponents();
         ComponentType var30 = DataComponentTypes.ENCHANTMENTS;

         for (RegistryEntry var6 : var10.<ItemEnchantmentsComponent>get(var30).getEnchantments()) {
            if (var6.getKey().isPresent() && ((RegistryKey)var6.getKey().get()).equals(var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
