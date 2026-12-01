package net.hachimi.client.impl.module;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.CustomBooleanConfig3;
import net.hachimi.client.api.config.setting.CustomBooleanConfig4;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.manager.Manager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper105;
import net.hachimi.client.util.Helper4;
import net.hachimi.client.util.Helper5;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class Kit extends Toggle {
   private static Kit kitModule;
   public static final Map<Integer, Helper105> MAP;
   public Config<String> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;

   public Kit() {
      super("Kit", "Saves and loads inventory kits", COMBATMISCEnum.MISC);
      StringConfig var23 = new StringConfig("Name", "The name of the kit to save/load", "default");
      Config var16 = this.register(var23);
      this.config1 = var16;
      Boolean var51 = false;
      CustomBooleanConfig3 var24 = new CustomBooleanConfig3(this, "Save", "Saves your current inventory as the named kit", var51);
      Config var18 = this.register(var24);
      this.config2 = var18;
      Boolean var55 = false;
      CustomBooleanConfig4 var25 = new CustomBooleanConfig4(this, "Load", "Loads the named kit into memory", var55);
      Config var20 = this.register(var25);
      this.config6 = var20;
      kitModule = this;
   }

   public static Kit getKitModule1308() {
      return kitModule;
   }

   @Override
   public void execute54() {
      Helper4 var3 = Managers.manager.getHelper4555();
      if (var3 != null) {
         String var7 = var3.string;
         String var13 = this.config1.getValue();
         if (!var7.equalsIgnoreCase(var13)) {
            Config var10 = this.config1;
            String var15 = var3.string;
            var10.setValue(var15);
         }
      }

      execute59();
   }

   public String getString89() {
      return this.config1.getValue();
   }

   public void setValue913(String var1) {
      this.config1.setValue(var1);
   }

   public static void execute59() {
      if (Managers.manager != null) {
         Helper4 var5 = Managers.manager.getHelper4555();
         if (var5 != null) {
            if (!var5.map.isEmpty()) {
               if (MAP.isEmpty()) {
                  for (Entry var7 : var5.map.entrySet()) {
                     Identifier var8 = Identifier.tryParse(((Helper5)var7.getValue()).string);
                     String var36;
                     if (var8 != null) {
                        var36 = var8.getPath();
                     } else {
                        var36 = ((Helper5)var7.getValue()).string;
                     }

                     String var9 = var36;
                     Item var40;
                     if (var8 != null) {
                        DefaultedRegistry var38 = Registries.ITEM;
                        Identifier var1 = var8;
                        var40 = (Item)var38.get(var1);
                     } else {
                        var40 = Items.AIR;
                     }

                     int var44;
                     label44: {
                        Item var10 = var40;
                        if (var10 != null) {
                           Item var42 = var10;
                           Item var51 = Items.AIR;
                           if (var42 != var51) {
                              var44 = var10.getMaxCount();
                              break label44;
                           }
                        }

                        int var58 = ((Helper5)var7.getValue()).intVal;
                        var44 = Math.max(1, var58);
                     }

                     int var11 = var44;
                     Map var45 = MAP;
                     Integer var54 = (Integer)var7.getKey();
                     String var3 = var9;
                     int var4 = var11;
                     Helper105 var2 = new Helper105(var3, var4);
                     Object var46 = var45.put(var54, var2);
                  }
               }
            }
         }
      }
   }

   public static Map<Integer, Helper105> getMap1309() {
      if (MAP.isEmpty()) {
         execute59();
      }

      return MAP;
   }

   public static String method1310(ItemStack var0) {
      label30: {
         PotionContentsComponent var3;
         label27: {
            Item var6 = var0.getItem();
            Item var2 = Items.POTION;
            if (!var6.equals(var2)) {
               Item var9 = var0.getItem();
               Item var41 = Items.SPLASH_POTION;
               if (!var9.equals(var41)) {
                  Item var12 = var0.getItem();
                  Item var42 = Items.LINGERING_POTION;
                  if (!var12.equals(var42)) {
                     break label30;
                  }

                  ItemStack var50 = var0;
                  ComponentType var56 = DataComponentTypes.POTION_CONTENTS;
                  Object var51 = var50.get(var56);
                  PotionContentsComponent var52 = (PotionContentsComponent)var51;
                  var3 = var52;
                  PotionContentsComponent var53 = var3;
                  if (var53 == null) {
                     break label30;
                  }
                  break label27;
               }
            }

            ItemStack var14 = var0;
            ComponentType var43 = DataComponentTypes.POTION_CONTENTS;
            Object var15 = var14.get(var43);
            PotionContentsComponent var16 = (PotionContentsComponent)var15;
            var3 = var16;
            PotionContentsComponent var17 = var3;
            if (var17 == null) {
               break label30;
            }
         }

         if (!var3.potion().isPresent()) {
            DefaultedRegistry var38 = Registries.ITEM;
            ItemStack var48 = var0;
            Item var49 = var48.getItem();
            Identifier var39 = var38.getId(var49);
            return var39.getPath();
         }

         Iterator var4 = var3.potion().get().value().getEffects().iterator();
         if (var4.hasNext()) {
            StatusEffectInstance var5 = (StatusEffectInstance)var4.next();
            DefaultedRegistry var34 = Registries.ITEM;
            Item var45 = var0.getItem();
            String var36 = var34.getId(var45).getPath();
            String var47 = var5.getTranslationKey();
            return var36 + var47;
         }
      }

      DefaultedRegistry var54 = Registries.ITEM;
      ItemStack var57 = var0;
      Item var58 = var57.getItem();
      Identifier var55 = var54.getId(var58);
      return var55.getPath();
   }

   public static Helper105 method1311(ItemStack var0) {
      for (Helper105 var4 : getMap1309().values()) {
         String var13 = var4.string;
         String var17 = method1310(var0);
         if (var13.equals(var17)) {
            return var4;
         }
      }

      return null;
   }

   public static boolean method499(ItemStack var0) {
      Iterator var3 = getMap1309().values().iterator();

      while (var3.hasNext()) {
         String var13 = ((Helper105)var3.next()).string;
         String var17 = method1310(var0);
         if (var13.equals(var17)) {
            return true;
         }
      }

      return false;
   }

   public static int method969(ItemStack var0) {
      int var3 = 0;

      for (Helper105 var5 : getMap1309().values()) {
         String var15 = var5.string;
         String var20 = method1310(var0);
         if (var15.equals(var20)) {
            int var17 = var3;
            int var22 = var5.intVal;
            var3 = var17 + var22;
         }
      }

      return var3;
   }

   public boolean method1195(Item var1) {
      Helper4 var4 = Managers.manager.getHelper4555();
      if (var4 != null) {
         return var4.map.isEmpty() ? true : var4.map.values().stream().anyMatch(var1x -> {
            Identifier var4x = Identifier.tryParse(var1x.string);
            if (var4x == null) {
               return false;
            }

            DefaultedRegistry var10 = Registries.ITEM;
            Identifier var3 = var4x;
            boolean var14;
            if ((Item)var10.get(var3) == var1) {
               var14 = true;
            } else {
               var14 = false;
            }

            return var14;
         });
      } else {
         return true;
      }
   }

   public boolean isFlag87() {
      Helper4 var2 = Managers.manager.getHelper4555();
      boolean var8;
      if (var2 != null) {
         if (!var2.map.isEmpty()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public Map<Integer, ItemStack> getMap1312() {
      Helper4 var5 = Managers.manager.getHelper4555();
      if (var5 == null) {
         return Collections.emptyMap();
      }

      LinkedHashMap var13 = new LinkedHashMap();
      LinkedHashMap var6 = var13;

      for (Entry var8 : var5.map.entrySet()) {
         Identifier var9 = Identifier.tryParse(((Helper5)var8.getValue()).string);
         if (var9 != null) {
            DefaultedRegistry var29 = Registries.ITEM;
            Identifier var38 = var9;
            Item var10 = (Item)var29.get(var38);
            Item var32 = var10;
            Item var39 = Items.AIR;
            if (var32 != var39) {
               LinkedHashMap var33 = var6;
               Integer var42 = (Integer)var8.getKey();
               Item var3 = var10;
               int var45 = ((Helper5)var8.getValue()).intVal;
               ItemStack var2 = new ItemStack(var3, var45);
               Object var34 = var33.put(var42, var2);
            }
         }
      }

      return Collections.unmodifiableMap(var6);
   }

   public String getString1313() {
      Helper4 var2 = Managers.manager.getHelper4555();
      String var5;
      if (var2 == null) {
         var5 = null;
      } else {
         var5 = var2.string;
      }

      return var5;
   }

   public boolean method438(BlockPos var1) {
      return false;
   }

   public void execute60() {
      if (MINECRAFTCLIENT.player != null) {
         Helper4 var7 = Managers.manager.getHelper4555();
         if (var7 != null) {
            if (!var7.map.isEmpty()) {
               int var8 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;

               for (Entry var10 : var7.map.entrySet()) {
                  int var11 = (Integer)var10.getKey();
                  Identifier var12 = Identifier.tryParse(((Helper5)var10.getValue()).string);
                  if (var12 != null) {
                     DefaultedRegistry var48 = Registries.ITEM;
                     Identifier var2 = var12;
                     Item var13 = (Item)var48.get(var2);
                     Item var51 = var13;
                     Item var74 = Items.AIR;
                     if (var51 != var74) {
                        PlayerInventory var54 = MINECRAFTCLIENT.player.getInventory();
                        int var75 = var11;
                        Item var57 = var54.getStack(var75).getItem();
                        Item var76 = var13;
                        if (var57 != var76) {
                           Item var77 = var13;
                           int var3 = var11;
                           int var15 = this.method1314(var77, var3);
                           if (var15 != -1) {
                              int var79 = var11;
                              int var16 = this.method626(var79);
                              int var80 = var15;
                              int var17 = this.method626(var80);
                              ClientPlayerInteractionManager var66 = MINECRAFTCLIENT.interactionManager;
                              int var81 = var8;
                              int var84 = var17;
                              SlotActionType var5 = SlotActionType.PICKUP;
                              ClientPlayerEntity var91 = MINECRAFTCLIENT.player;
                              var66.clickSlot(var81, var84, 0, var5, var91);
                              ClientPlayerInteractionManager var68 = MINECRAFTCLIENT.interactionManager;
                              int var82 = var8;
                              int var85 = var16;
                              SlotActionType var89 = SlotActionType.PICKUP;
                              ClientPlayerEntity var93 = MINECRAFTCLIENT.player;
                              var68.clickSlot(var82, var85, 0, var89, var93);
                              ClientPlayerInteractionManager var70 = MINECRAFTCLIENT.interactionManager;
                              int var83 = var8;
                              int var86 = var17;
                              SlotActionType var90 = SlotActionType.PICKUP;
                              ClientPlayerEntity var95 = MINECRAFTCLIENT.player;
                              var70.clickSlot(var83, var86, 0, var90, var95);
                           }
                        }
                     }
                  }
               }

               HachimiHelper2.setValue55("§7Kit §s" + var7.string + "§7 loaded.");
            }
         }
      }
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

   private int method1314(Item var1, int var2) {
      int var5 = 0;

      while (var5 < 36) {
         if (var5 == var2) {
            var5++;
         } else {
            PlayerInventory var11 = MINECRAFTCLIENT.player.getInventory();
            int var16 = var5;
            if (var11.getStack(var16).getItem() == var1) {
               return var5;
            }

            var5++;
         }
      }

      return -1;
   }

   public void setValue1315(String var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (Managers.manager.method552(var1) != null) {
            Managers.manager.setValue551(var1);
         }

         MAP.clear();
         LinkedHashMap var19 = new LinkedHashMap();
         LinkedHashMap var9 = var19;

         for (int var10 = 0; var10 < 36; var10++) {
            PlayerInventory var30 = MINECRAFTCLIENT.player.getInventory();
            int var44 = var10;
            ItemStack var11 = var30.getStack(var44);
            if (!var11.isEmpty()) {
               DefaultedRegistry var34 = Registries.ITEM;
               Item var46 = var11.getItem();
               Identifier var12 = var34.getId(var46);
               LinkedHashMap var36 = var9;
               Integer var48 = var10;
               String var53 = var12.toString();
               int var56 = var11.getCount();
               Helper5 var51 = new Helper5(var53, var56);
               Object var37 = var36.put(var48, var51);
               Map var38 = MAP;
               Integer var50 = var10;
               String var55 = method1310(var11);
               int var58 = var11.getMaxCount();
               Helper105 var52 = new Helper105(var55, var58);
               Object var39 = var38.put(var50, var52);
            }
         }

         LinkedHashMap var5 = var9;
         Helper4 var22 = new Helper4(var1, var5);
         Helper4 var59 = var22;
         Manager var23 = Managers.manager;
         Helper4 var42 = var59;
         var23.setValue549(var42);
         Manager var24 = Managers.manager;
         Helper4 var43 = var59;
         var24.setValue554(var43);
         Managers.manager.execute557();
         HachimiHelper2.setValue55("§7Kit §s" + var1 + "§7 saved successfully.");
      }
   }

   static {
      HashMap var7 = new HashMap();
      MAP = var7;
   }
}
