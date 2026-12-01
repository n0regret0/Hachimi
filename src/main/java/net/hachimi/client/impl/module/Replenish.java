package net.hachimi.client.impl.module;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.util.Helper104;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;

public class Replenish extends Toggle {
   private static Replenish replenishModule;
   private final Map<Integer, ItemStack> map;
   private final Interface31 interface31;
   Config<Integer> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;

   public Replenish() {
      super("Replenish", "Automatically replaces items in your hotbar", COMBATMISCEnum.PLAYER);
      ConcurrentHashMap var17 = new ConcurrentHashMap();
      this.map = var17;
      Helper98 var18 = new Helper98();
      this.interface31 = var18;
      Integer var48 = 1;
      Integer var58 = 25;
      Integer var61 = 80;
      NumberConfig var27 = new NumberConfig<>("Percent", "The minimum percent of total stack before replenishing", var48, var58, var61);
      Config var20 = this.register(var27);
      this.config1 = var20;
      Boolean var52 = false;
      BooleanConfig var28 = new BooleanConfig("PauseInScreen", ":)", var52);
      Config var22 = this.register(var28);
      this.config2 = var22;
      Boolean var56 = false;
      BooleanConfig var29 = new BooleanConfig("AllowResistant", "Refills obsidian with other types of resistant blocks", var56);
      Config var24 = this.register(var29);
      this.config6 = var24;
      replenishModule = this;
   }

   public static Replenish getReplenishModule1544() {
      return replenishModule;
   }

   @Override
   public void onDisable() {
      this.map.clear();
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.map.clear();
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      if (var1.getLivingEntity372() instanceof ClientPlayerEntity) {
         this.map.clear();
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.options.dropKey.isPressed()) {
            this.interface31.execute1919();
         }

         boolean var75;
         label91: {
            label90: {
               label89: {
                  int var19 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                  int var87 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                  if (var19 == var87) {
                     int var5;
                     if (MINECRAFTCLIENT.currentScreen instanceof InventoryScreen) {
                        if (this.config2.getValue()) {
                           MinecraftClient var51 = MINECRAFTCLIENT;
                           Screen var52 = var51.currentScreen;
                           boolean var53 = var52 instanceof InventoryScreen;
                           if (var53) {
                              break label90;
                           }
                           break label89;
                        }

                        byte var28 = 0;
                        var5 = var28;
                     } else {
                        byte var127 = 0;
                        var5 = var127;
                     }

                     while (var5 < 9) {
                        PlayerInventory var32 = MINECRAFTCLIENT.player.getInventory();
                        int var89 = var5;
                        ItemStack var6 = var32.getStack(var89);
                        if (var6.isEmpty()) {
                           Map var77 = this.map;
                           Integer var102 = var5;
                           Object var121 = null;
                           ItemStack var126 = (ItemStack)var77.getOrDefault(var102, var121);
                           if (var126 != null) {
                              if (var126.isEmpty()) {
                                 var5++;
                                 continue;
                              }

                              int var103 = var5;
                              ItemStack var122 = var126;
                              if (this.method1545(var103, var122)) {
                                 break;
                              }
                           }
                        } else if (var6.isStackable()) {
                           double var40 = var6.getCount();
                           double var105 = var6.getMaxCount();
                           double var46 = var40 / var105 * 100.0;
                           double var114 = this.config1.getValue().intValue();
                           if (var46 <= var114) {
                              int var90 = var5;
                              ItemStack var116 = var6;
                              if (this.method1545(var90, var116)) {
                                 break;
                              }
                           }
                        }

                        var5++;
                     }
                  }

                  MinecraftClient var128 = MINECRAFTCLIENT;
                  Screen var129 = var128.currentScreen;
                  boolean var130 = var129 instanceof InventoryScreen;
                  if (var130) {
                     break label90;
                  }
               }

               Interface31 var55 = this.interface31;
               Integer var92 = 100;
               if (!var55.method1912(var92)) {
                  var75 = true;
               } else {
                  var75 = false;
               }
               break label91;
            }

            var75 = true;
         }

         boolean var123 = var75;

         for (int var124 = 0; var124 < 9; var124++) {
            ItemStack var125;
            label59: {
               PlayerInventory var61 = MINECRAFTCLIENT.player.getInventory();
               int var94 = var124;
               var125 = var61.getStack(var94);
               if (var125.isEmpty()) {
                  if (!var123) {
                     continue;
                  }

                  Replenish var66 = this;
                  Map var67 = var66.map;
                  int var95 = var124;
                  Integer var96 = var95;
                  boolean var68 = var67.containsKey(var96);
                  if (var68) {
                     break label59;
                  }
               } else {
                  Replenish var131 = this;
                  Map var132 = var131.map;
                  int var134 = var124;
                  Integer var135 = var134;
                  boolean var133 = var132.containsKey(var135);
                  if (var133) {
                     break label59;
                  }
               }

               Map var70 = this.map;
               Integer var98 = var124;
               ItemStack var118 = var125.copy();
               Object var71 = var70.put(var98, var118);
               continue;
            }

            Map var73 = this.map;
            Integer var100 = var124;
            ItemStack var120 = var125.copy();
            Object var74 = var73.replace(var100, var120);
         }
      }
   }

   public boolean isFlag87() {
      boolean var10;
      if (MINECRAFTCLIENT.currentScreen instanceof GenericContainerScreen || MINECRAFTCLIENT.currentScreen instanceof ShulkerBoxScreen) {
         var10 = true;
      } else if (MINECRAFTCLIENT.currentScreen instanceof InventoryScreen) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }

   private boolean method1545(int var1, ItemStack var2) {
      int var9 = -1;
      Item var15 = var2.getItem();
      Item var4 = Items.OBSIDIAN;
      boolean var62;
      if (var15 == var4) {
         if (Helper104.method906(Items.OBSIDIAN) <= 1) {
            var62 = true;
         } else {
            var62 = false;
         }
      } else {
         var62 = false;
      }

      boolean var10 = var62;

      for (int var11 = 9; var11 < 36; var11++) {
         PlayerInventory var53 = MINECRAFTCLIENT.player.getInventory();
         int var72 = var11;
         ItemStack var92 = var53.getStack(var72);
         if (!var92.isEmpty()) {
            ItemStack var78 = var92;
            boolean var83 = var10;
            if (this.method1546(var2, var78, var83) && var92.isStackable()) {
               var9 = var11;
            }
         }
      }

      for (int var91 = 0; var91 < 4; var91++) {
         DefaultedList var39 = MINECRAFTCLIENT.player.currentScreenHandler.slots;
         int var70 = var91;
         ItemStack var13 = ((Slot)var39.get(var70)).getStack();
         if (!var13.isEmpty()) {
            ItemStack var77 = var13;
            boolean var82 = var10;
            if (this.method1546(var2, var77, var82) && var13.isStackable()) {
               var9 = var91;
            }
         }
      }

      if (var9 != -1) {
         ClientPlayerInteractionManager var25 = MINECRAFTCLIENT.interactionManager;
         int var5 = var9;
         SlotActionType var7 = SlotActionType.PICKUP;
         ClientPlayerEntity var86 = MINECRAFTCLIENT.player;
         var25.clickSlot(0, var5, 0, var7, var86);
         ClientPlayerInteractionManager var27 = MINECRAFTCLIENT.interactionManager;
         int var75 = var1 + 36;
         SlotActionType var84 = SlotActionType.PICKUP;
         ClientPlayerEntity var88 = MINECRAFTCLIENT.player;
         var27.clickSlot(0, var75, 0, var84, var88);
         if (!MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
            ClientPlayerInteractionManager var34 = MINECRAFTCLIENT.interactionManager;
            int var76 = var9;
            SlotActionType var85 = SlotActionType.PICKUP;
            ClientPlayerEntity var90 = MINECRAFTCLIENT.player;
            var34.clickSlot(0, var76, 0, var85, var90);
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean method1546(ItemStack var1, ItemStack var2, boolean var3) {
      if (this.config6.getValue()) {
         Item var11 = var1.getItem();
         Item var5 = Items.OBSIDIAN;
         if (var11 == var5 && var3) {
            Item var16 = var2.getItem();
            Item var21 = Items.ENDER_CHEST;
            boolean var19;
            if (var16 != var21) {
               Item var18 = var2.getItem();
               Item var22 = Items.CRYING_OBSIDIAN;
               if (var18 == var22) {
                  var19 = true;
               } else {
                  var19 = false;
               }
            } else {
               var19 = true;
            }

            return var19;
         } else {
            ItemStack var23 = var1;
            ItemStack var24 = var2;
            return ItemStack.areItemsAndComponentsEqual(var23, var24);
         }
      } else {
         ItemStack var13 = var1;
         ItemStack var20 = var2;
         return ItemStack.areItemsAndComponentsEqual(var13, var20);
      }
   }
}
