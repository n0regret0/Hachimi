package net.hachimi.client.api.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.hachimi.client.impl.module.Tooltips;
import net.hachimi.client.util.Helper116;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;

public record Data22(ItemStack itemStack, boolean flag, int intVal, int intVal1, List<ItemStack> list) {
   public static Data22 method1362(ItemStack var0, int var1) {
      ShulkerBoxBlock var9 = method1365(var0);
      if (var9 == null) {
         return null;
      }

      ItemStack var3 = ItemStack.EMPTY;
      DefaultedList var10 = DefaultedList.ofSize(27, var3);
      ComponentMap var24 = var0.getComponents();
      ComponentType<ContainerComponent> var81 = DataComponentTypes.CONTAINER;
      ContainerComponent var12 = var24.get(var81);
      boolean var79;
      if (Tooltips.tooltipsModule != null && Tooltips.tooltipsModule.config10.getValue()) {
         var79 = true;
      } else {
         var79 = false;
      }

      boolean var13;
      label76: {
         label75: {
            var13 = var79;
            if (var12 != null) {
               List var14 = var12.stream().toList();
               int var15 = 0;

               label71:
               while (true) {
                  int var38 = var15;
                  int var83 = var14.size();
                  if (var38 >= var83) {
                     boolean var114 = var13;
                     if (!var114) {
                        break label76;
                     }
                     break label75;
                  }

                  List var39 = var14;
                  int var84 = var15;
                  ItemStack var16 = (ItemStack)var39.get(var84);
                  DefaultedList var42 = var10;
                  int var85 = var15;
                  ItemStack var4 = var16;
                  Object var43 = var42.set(var85, var4);
                  if (var16.getMaxCount() == 1) {
                     ItemStack var46 = var16;
                     Item var47 = var46.getItem();
                     Item var17 = var47;

                     while (true) {
                        int var48 = ++var15;
                        int var88 = var14.size();
                        if (var48 >= var88) {
                           break label71;
                        }

                        List var52 = var14;
                        int var89 = var15;
                        var16 = (ItemStack)var52.get(var89);
                        DefaultedList var55 = var10;
                        int var90 = var15;
                        ItemStack var100 = var16;
                        Object var56 = var55.set(var90, var100);
                        if (var16.getMaxCount() == 1) {
                           if (var17 != null) {
                              Item var61 = var16.getItem();
                              Item var92 = var17;
                              if (!var61.equals(var92)) {
                                 boolean var63 = false;
                                 boolean var109 = var63;

                                 while (true) {
                                    Item var110 = var16.getItem();

                                    do {
                                       int var66 = ++var15;
                                       int var94 = var14.size();
                                       if (var66 >= var94) {
                                          boolean var103 = var109;
                                          int var106 = method1363(var9);
                                          DefaultedList var108 = var10;
                                          return new Data22(var0, var103, var106, var1, var108);
                                       }

                                       List var67 = var14;
                                       int var95 = var15;
                                       var16 = (ItemStack)var67.get(var95);
                                       DefaultedList var70 = var10;
                                       int var96 = var15;
                                       ItemStack var101 = var16;
                                       Object var71 = var70.set(var96, var101);
                                    } while (var16.getMaxCount() != 1);

                                    if (var110 != null) {
                                       Item var76 = var16.getItem();
                                       Item var98 = var110;
                                       if (!var76.equals(var98)) {
                                          var63 = false;
                                          var109 = var63;
                                       }
                                    }
                                 }
                              }
                           }

                           var46 = var16;
                           var47 = var46.getItem();
                           var17 = var47;
                        }
                     }
                  }

                  var15++;
               }
            }

            boolean var49 = var13;
            if (!var49) {
               break label76;
            }
         }

         setValue1364(var10);
      }

      boolean var5 = var13;
      int var104 = method1363(var9);
      DefaultedList var8 = var10;
      return new Data22(var0, var5, var104, var1, var8);
   }

   public static int method1363(ShulkerBoxBlock var0) {
      int var4;
      if (var0.getColor() != null) {
         var4 = Helper116.method1984(var0.getColor().getMapColor().color, 255);
      } else {
         var4 = -6728784;
      }

      return var4;
   }

   private static void setValue1364(List<ItemStack> var0) {
      HashMap<Item, Integer> var1 = new HashMap<>();
      HashMap<Item, Integer> var6 = var1;

      for (ItemStack var8 : var0) {
         if (!var8.isEmpty()) {
            HashMap<Item, Integer> var19 = var6;
            Item var34 = var8.getItem();
            Integer var37 = var8.getCount();
            Object var20 = var19.merge(var34, var37, Integer::sum);
         }
      }

      var0.clear();
      int var44 = 0;

      for (Entry<Item, Integer> var9 : var6.entrySet()) {
         int var35 = var44++;
         ItemConvertible var40 = (ItemConvertible)var9.getKey();
         int var43 = (Integer)var9.getValue();
         ItemStack var38 = new ItemStack(var40, var43);
         Object var32 = var0.set(var35, var38);
      }
   }

   private static ShulkerBoxBlock method1365(ItemStack var0) {
      Item var2 = var0.getItem();
      if (var2 instanceof BlockItem) {
         Block var4 = ((BlockItem)var2).getBlock();
         return var4 instanceof ShulkerBoxBlock ? (ShulkerBoxBlock)var4 : null;
      } else {
         return null;
      }
   }

   public int method1366() {
      return this.intVal1;
   }
}
