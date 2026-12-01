package net.hachimi.client.impl.module;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.HandledScreenMouseDraggedEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper100;
import net.hachimi.client.util.Helper105;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class InventoryManager extends Toggle {
   private static InventoryManager inventoryManagerModule;
   private final Helper100 helper100;
   private final Helper100 helper1001;
   Config<Boolean> config2;
   Config<Integer> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Integer> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Integer> config15;
   Config<List<Item>> config16;
   Config<List<Item>> config17;

   public InventoryManager() {
      super("InventoryManager", "Automatically organizes your inventory", COMBATMISCEnum.PLAYER);
      Helper100 var28 = new Helper100();
      this.helper100 = var28;
      Helper100 var29 = new Helper100();
      this.helper1001 = var29;
      Boolean var139 = false;
      BooleanConfig var58 = new BooleanConfig("FastDrop", "Drops items from the hotbar faster", var139);
      Config var31 = this.register(var58);
      this.config2 = var31;
      Integer var143 = 0;
      Integer var190 = 0;
      Integer var210 = 20;
      NumberConfig var59 = new NumberConfig<>("FastDropDelay", "The delay for dropping items", var143, var190, var210, () -> this.config2.getValue());
      Config var33 = this.register(var59);
      this.config6 = var33;
      Boolean var147 = true;
      BooleanConfig var60 = new BooleanConfig("DragItemMove", "Allows you to hold down shift and drag move items.", var147);
      Config var35 = this.register(var60);
      this.config7 = var35;
      Boolean var151 = true;
      BooleanConfig var61 = new BooleanConfig("Stack", "Automatically sorts stacks in inventory", var151);
      Config var37 = this.register(var61);
      this.config8 = var37;
      Boolean var155 = false;
      BooleanConfig var62 = new BooleanConfig("KitMode", "Manage the items according to the kit", var155);
      Config var39 = this.register(var62);
      this.config9 = var39;
      Boolean var159 = false;
      BooleanConfig var63 = new BooleanConfig("Sort", "Automatically sorts stacks in inventory", var159);
      Config var41 = this.register(var63);
      this.config10 = var41;
      Integer var163 = 0;
      Integer var197 = 0;
      Integer var212 = 20;
      NumberConfig var64 = new NumberConfig<>("SortDelay", "The delay for dropping items", var163, var197, var212, () -> {
         boolean var12;
         if (!this.config10.getValue()) {
            if (this.config8.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = true;
         }

         return var12;
      });
      Config var43 = this.register(var64);
      this.config11 = var43;
      Boolean var167 = true;
      BooleanConfig var65 = new BooleanConfig("Cleaner", "Automatically cleans the player inventory", var167);
      Config var45 = this.register(var65);
      this.config12 = var45;
      Boolean var171 = false;
      BooleanConfig var66 = new BooleanConfig("Rename", "Items to drop", var171, () -> this.config12.getValue());
      Config var47 = this.register(var66);
      this.config13 = var47;
      Boolean var175 = true;
      BooleanConfig var67 = new BooleanConfig("Hotbar", "Cleans the hotbar inventory slots", var175, () -> this.config12.getValue());
      Config var49 = this.register(var67);
      this.config14 = var49;
      Integer var179 = 0;
      Integer var207 = 0;
      Integer var214 = 20;
      NumberConfig var68 = new NumberConfig<>(
         "CleanerDelay", "The delay between removing items from the inventory", var179, var207, var214, () -> this.config12.getValue()
      );
      Config var51 = this.register(var68);
      this.config15 = var51;
      Item[] var183 = new Item[0];
      ItemListConfig var69 = new ItemListConfig("Blacklist", "The items to throw", var183);
      Config var53 = this.register(var69);
      this.config16 = var53;
      Item[] var187 = new Item[0];
      ItemListConfig var70 = new ItemListConfig("WhiteList", "The white list of items", var187);
      Config var55 = this.register(var70);
      this.config17 = var55;
      inventoryManagerModule = this;
   }

   public static InventoryManager method1515() {
      return inventoryManagerModule;
   }

   @EventListener
   public void onHandledScreenMouseDraggedEvent(HandledScreenMouseDraggedEvent var1) {
      if (this.config7.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var16 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var16 == var3 && MINECRAFTCLIENT.player != null && this.config2.getValue() && MINECRAFTCLIENT.options.dropKey.isPressed()) {
         Helper100 var29 = this.helper1001;
         Number var157 = this.config6.getValue();
         if (var29.method1912(var157)) {
            SingleplayerManager var31 = Managers.singleplayerManager;
            Action var4 = Action.DROP_ITEM;
            BlockPos var5 = BlockPos.ORIGIN;
            Direction var6 = Direction.DOWN;
            PlayerActionC2SPacket var158 = new PlayerActionC2SPacket(var4, var5, var6);
            var31.setValue612(var158);
            this.helper1001.execute1919();
         }
      }

      StageEvent.EventStage var35 = var1.getStage();
      StageEvent.EventStage var159 = StageEvent.EventStage.PRE;
      if (var35 == var159 && MINECRAFTCLIENT.player != null) {
         int var41 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
         int var163 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
         if (var41 == var163) {
            Helper100 var43 = this.helper100;
            Number var167 = this.config15.getValue();
            if (var43.method1912(var167) && this.config12.getValue()) {
               HashMap var7 = null;
               if (this.config9.getValue()) {
                  HashMap var56 = new HashMap();
                  var7 = var56;
                  setValue1518(var7);
               }

               HashMap var168 = var7;
               if (this.method1517(var168)) {
                  return;
               }

               InventoryManager var223 = this;
               Helper100 var224 = var223.helper100;
               InventoryManager var236 = this;
               Config var237 = var236.config11;
               Object var238 = var237.getValue();
               Number var239 = (Number)var238;
               boolean var225 = var224.method1912(var239);
               if (!var225) {
                  return;
               }
            } else {
               InventoryManager var60 = this;
               Helper100 var61 = var60.helper100;
               InventoryManager var169 = this;
               Config var170 = var169.config11;
               Object var171 = var170.getValue();
               Number var172 = (Number)var171;
               boolean var62 = var61.method1912(var172);
               if (!var62) {
                  return;
               }
            }

            if (this.config8.getValue()) {
               if (this.isFlag87()) {
                  return;
               }

               InventoryManager var70 = this;
               Config var71 = var70.config10;
               Object var72 = var71.getValue();
               Boolean var73 = (Boolean)var72;
               boolean var74 = var73;
               if (!var74) {
                  return;
               }
            } else {
               InventoryManager var226 = this;
               Config var227 = var226.config10;
               Object var228 = var227.getValue();
               Boolean var229 = (Boolean)var228;
               boolean var230 = var229;
               if (!var230) {
                  return;
               }
            }

            if (!this.config9.getValue()) {
               byte var214 = 9;

               while (true) {
                  PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
                  PlayerInventory var84 = var8;
                  byte var173 = var214;
                  int var9 = Item.getRawId(var84.getStack(var173).getItem());
                  PlayerInventory var88 = var8;
                  byte var174 = var214;
                  if (var88.getStack(var174).isEmpty()) {
                     var9 = 114514;
                  }

                  byte var175 = var214;
                  int var201 = var9;
                  int var10 = this.method1496(var175, var201);
                  int var94 = var10;
                  int var176 = var9;
                  if (var94 < var176) {
                     byte var11 = 35;

                     while (true) {
                        byte var96 = var11;
                        byte var177 = var214;
                        if (var96 <= var177) {
                           var214 += 1;
                           byte var231 = var214;
                           byte var240 = 36;
                           if (var231 >= var240) {
                              return;
                           }
                           break;
                        }

                        PlayerInventory var97 = var8;
                        byte var178 = var11;
                        ItemStack var12 = var97.getStack(var178);
                        if (!var12.isEmpty()) {
                           int var103 = Item.getRawId(var12.getItem());
                           int var179 = var10;
                           if (var103 == var179) {
                              byte var180 = var214;
                              byte var202 = var11;
                              this.method203(var180, var202);
                              this.helper100.execute1919();
                              return;
                           }

                           var11 += -1;
                        } else {
                           var11 += -1;
                        }
                     }
                  } else {
                     var214 += 1;
                     byte var107 = var214;
                     byte var181 = 36;
                     if (var107 >= var181) {
                        return;
                     }
                  }
               }
            }

            ItemStack[] var215 = new ItemStack[36];
            Helper105[] var216 = new Helper105[36];
            Helper105[] var217 = new Helper105[36];

            for (byte var218 = 0; var218 < 36; var218 += 1) {
               PlayerInventory var118 = MINECRAFTCLIENT.player.getInventory();
               byte var183 = var218;
               ItemStack var220 = var118.getStack(var183);
               ItemStack[] var120 = var215;
               byte var184 = var218;
               ItemStack var203 = var220;
               var120[var184] = var203;
               Helper105[] var121 = var216;
               byte var185 = var218;
               Helper105 var211;
               if (!var220.isEmpty()) {
                  var211 = Kit.method1311(var220);
               } else {
                  var211 = null;
               }

               var121[var185] = var211;
               Helper105[] var122 = var217;
               byte var186 = var218;
               Map var206 = Kit.getMap1309();
               Integer var213 = Integer.valueOf(var218);
               Helper105 var208 = (Helper105)var206.get(var213);
               var122[var186] = var208;
            }

            byte var219 = 0;

            int var13;
            label149:
            while (true) {
               if (var219 >= 36) {
                  return;
               }

               Helper105[] var125 = var217;
               byte var188 = var219;
               Helper105 var221 = var125[var188];
               Helper105[] var127 = var216;
               byte var189 = var219;
               Helper105 var222 = var127[var189];
               if (var221 != null) {
                  if (var222 != null) {
                     String var132 = var221.string;
                     String var191 = var222.string;
                     if (var132.equals(var191)) {
                        var219 += 1;
                        continue;
                     }

                     byte var134 = 0;
                     var13 = var134;
                  } else {
                     byte var232 = 0;
                     var13 = var232;
                  }

                  while (var13 < 36) {
                     ItemStack[] var136 = var215;
                     int var193 = var13;
                     if (!var136[var193].isEmpty()) {
                        Helper105[] var139 = var216;
                        int var194 = var13;
                        Helper105 var14 = var139[var194];
                        label138:
                        if (var14 != null) {
                           Helper105[] var142 = var217;
                           int var195 = var13;
                           Helper105 var15 = var142[var195];
                           if (var15 != null) {
                              String var146 = var15.string;
                              String var197 = var14.string;
                              if (var146.equals(var197)) {
                                 break label138;
                              }

                              Helper105 var148 = var221;
                              String var149 = var148.string;
                              Helper105 var198 = var14;
                              String var199 = var198.string;
                              boolean var150 = var149.equals(var199);
                              if (var150) {
                                 break label149;
                              }
                           } else {
                              Helper105 var233 = var221;
                              String var234 = var233.string;
                              Helper105 var241 = var14;
                              String var242 = var241.string;
                              boolean var235 = var234.equals(var242);
                              if (var235) {
                                 break label149;
                              }
                           }

                           var13++;
                           continue;
                        }
                     }

                     var13++;
                  }
               }

               var219 += 1;
            }

            byte var200 = var219;
            int var210 = var13;
            this.method203(var200, var210);
            this.helper100.execute1919();
            return;
         }
      }
   }

   private boolean isFlag87() {
      int var4 = 9;

      while (var4 < 36) {
         PlayerInventory var11 = MINECRAFTCLIENT.player.getInventory();
         int var35 = var4;
         ItemStack var5 = var11.getStack(var35);
         if (!var5.isEmpty()) {
            if (!var5.isStackable()) {
               var4++;
               continue;
            }

            int var18 = var5.getCount();
            int var37 = var5.getMaxCount();
            if (var18 != var37) {
               byte var6 = 35;

               while (var6 >= 9) {
                  int var21 = var4;
                  byte var39 = var6;
                  if (var21 != var39) {
                     PlayerInventory var24 = MINECRAFTCLIENT.player.getInventory();
                     byte var40 = var6;
                     ItemStack var7 = var24.getStack(var40);
                     int var27 = var7.getCount();
                     int var42 = var7.getMaxCount();
                     if (var27 != var42) {
                        ItemStack var43 = var5;
                        ItemStack var3 = var7;
                        if (this.method634(var43, var3)) {
                           int var44 = var4;
                           byte var45 = var6;
                           this.method203(var44, var45);
                           this.helper100.execute1919();
                           return true;
                        }

                        var6 += -1;
                        continue;
                     }
                  }

                  var6 += -1;
               }
            }
         }

         var4++;
      }

      return false;
   }

   private boolean method1517(Map<Helper105, Integer> var1) {
      List var5 = this.config17.getValue();
      List var6 = this.config16.getValue();
      boolean var7 = this.config13.getValue();
      boolean var8 = this.config9.getValue();
      byte var83;
      if (this.config14.getValue()) {
         var83 = 0;
      } else {
         var83 = 9;
      }

      byte var9 = var83;
      byte var10 = 35;

      while (true) {
         byte var38 = var10;
         byte var3 = var9;
         if (var38 < var3) {
            return false;
         }

         label75: {
            PlayerInventory var42 = MINECRAFTCLIENT.player.getInventory();
            byte var84 = var10;
            ItemStack var11 = var42.getStack(var84);
            label53:
            if (!var11.isEmpty()) {
               Item var12 = var11.getItem();
               List var48 = var5;
               Item var85 = var12;
               if (var48.contains(var85)) {
                  var10 += -1;
                  continue;
               }

               label73: {
                  if (var7) {
                     ItemStack var86 = var11;
                     if (this.method499(var86)) {
                        byte var87 = var10;
                        this.setValue199(var87);
                        this.helper100.execute1919();
                        return true;
                     }

                     boolean var57 = var8;
                     if (!var57) {
                        break label73;
                     }
                  } else {
                     boolean var99 = var8;
                     if (!var99) {
                        break label73;
                     }
                  }

                  Helper105 var13 = Kit.method1311(var11);
                  if (var13 == null) {
                     byte var97 = var10;
                     this.setValue199(var97);
                     this.helper100.execute1919();
                     return true;
                  }

                  Helper105 var88 = var13;
                  Integer var98 = 0;
                  int var14 = var1.getOrDefault(var88, var98);
                  if (var14 < 0) {
                     int var66 = var14;
                     int var91 = -var11.getMaxCount();
                     if (var66 <= var91) {
                        InventoryManager var100 = this;
                        byte var105 = var10;
                        var100.setValue199(var105);
                        InventoryManager var101 = this;
                        Helper100 var102 = var101.helper100;
                        var102.execute1919();
                        return true;
                     }

                     int var68 = var11.getCount();
                     int var93 = Math.abs(var14);
                     if (var68 <= var93) {
                        InventoryManager var69 = this;
                        byte var94 = var10;
                        var69.setValue199(var94);
                        InventoryManager var70 = this;
                        Helper100 var71 = var70.helper100;
                        var71.execute1919();
                        return true;
                     }
                  }

                  List var73 = var6;
                  Item var95 = var12;
                  boolean var74 = var73.contains(var95);
                  if (var74) {
                     break label75;
                  }
                  break label53;
               }

               List var103 = var6;
               Item var106 = var12;
               boolean var104 = var103.contains(var106);
               if (var104) {
                  break label75;
               }
            }

            var10 += -1;
            continue;
         }

         byte var96 = var10;
         this.setValue199(var96);
         this.helper100.execute1919();
         return true;
      }
   }

   private static void setValue1518(Map<Helper105, Integer> var0) {
      HashMap<String, Integer> var1 = new HashMap<>();
      HashMap<String, Integer> var4 = var1;

      for (Helper105 var86 : Kit.getMap1309().values()) {
         HashMap<String, Integer> var54 = var4;
         String var69 = var86.string;
         Integer var81 = var86.intVal;
         Object var55 = var54.merge(var69, var81, Integer::sum);
      }

      HashMap<String, Integer> var16 = new HashMap<>();
      HashMap<String, Integer> var84 = var16;

      for (int var6 = 0; var6 < 41; var6++) {
         PlayerInventory var21 = MINECRAFTCLIENT.player.getInventory();
         int var57 = var6;
         ItemStack var7 = var21.getStack(var57);
         Helper105 var8 = Kit.method1311(var7);
         if (var8 != null) {
            HashMap<String, Integer> var26 = var84;
            String var59 = var8.string;
            Integer var71 = var7.getCount();
            Object var27 = var26.merge(var59, var71, Integer::sum);
         }
      }

      for (int var85 = 0; var85 < 36; var85++) {
         PlayerInventory var32 = MINECRAFTCLIENT.player.getInventory();
         int var61 = var85;
         ItemStack var87 = var32.getStack(var61);
         if (!var87.isEmpty()) {
            Helper105 var88 = Kit.method1311(var87);
            if (var88 != null) {
               Helper105 var62 = var88;
               if (!var0.containsKey(var62)) {
                  HashMap<String, Integer> var41 = var4;
                  String var64 = var88.string;
                  Integer var73 = 0;
                  int var9 = var41.getOrDefault(var64, var73);
                  HashMap<String, Integer> var45 = var84;
                  String var66 = var88.string;
                  Integer var75 = 0;
                  int var10 = var45.getOrDefault(var66, var75);
                  Helper105 var67 = var88;
                  int var76 = var9;
                  int var82 = var10;
                  Integer var78 = var76 - var82;
                  Object var50 = var0.put(var67, var78);
               }
            }
         }
      }
   }

   private int method1496(int var1, int var2) {
      int var5 = var2;

      for (int var6 = var1 + 1; var6 < 36; var6++) {
         PlayerInventory var14 = MINECRAFTCLIENT.player.getInventory();
         int var25 = var6;
         ItemStack var7 = var14.getStack(var25);
         if (!var7.isEmpty()) {
            int var8 = Item.getRawId(var7.getItem());
            int var21 = var8;
            int var26 = var5;
            if (var21 < var26) {
               var5 = var8;
            }
         }
      }

      return var5;
   }

   private boolean method634(ItemStack var1, ItemStack var2) {
      return ItemStack.areItemsAndComponentsEqual(var1, var2);
   }

   private void method203(int var1, int var2) {
      int var9 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
      int var10 = this.method626(var1);
      int var11 = this.method626(var2);
      ClientPlayerInteractionManager var20 = MINECRAFTCLIENT.interactionManager;
      int var26 = var9;
      int var5 = var10;
      SlotActionType var7 = SlotActionType.PICKUP;
      ClientPlayerEntity var35 = MINECRAFTCLIENT.player;
      var20.clickSlot(var26, var5, 0, var7, var35);
      ClientPlayerInteractionManager var22 = MINECRAFTCLIENT.interactionManager;
      int var27 = var9;
      int var29 = var11;
      SlotActionType var33 = SlotActionType.PICKUP;
      ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
      var22.clickSlot(var27, var29, 0, var33, var37);
      ClientPlayerInteractionManager var24 = MINECRAFTCLIENT.interactionManager;
      int var28 = var9;
      int var30 = var10;
      SlotActionType var34 = SlotActionType.PICKUP;
      ClientPlayerEntity var39 = MINECRAFTCLIENT.player;
      var24.clickSlot(var28, var30, 0, var34, var39);
   }

   private void setValue199(int var1) {
      ClientPlayerInteractionManager var8 = MINECRAFTCLIENT.interactionManager;
      int var11 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
      int var12 = this.method626(var1);
      SlotActionType var6 = SlotActionType.THROW;
      ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
      var8.clickSlot(var11, var12, 1, var6, var14);
   }

   private int method626(int var1) {
      int var5;
      if (var1 < 9) {
         var5 = var1 + 36;
      } else {
         var5 = var1;
      }

      return var5;
   }

   private boolean method499(ItemStack var1) {
      Item var4 = var1.getItem();
      Item var8 = var4;
      Item var3 = Items.COMPASS;
      if (var8 != var3) {
         Item var9 = var4;
         Item var23 = Items.EMERALD;
         if (var9 != var23) {
            if (var1.isStackable()) {
               String var5 = var1.getName().getString();
               String var6 = var4.getName().getString();
               String var19 = var5;
               String var24 = var6;
               boolean var21;
               if (!var19.equals(var24)) {
                  var21 = true;
               } else {
                  var21 = false;
               }

               return var21;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
