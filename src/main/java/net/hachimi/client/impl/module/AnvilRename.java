package net.hachimi.client.impl.module;

import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.ALLWHITELISTEnum2;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.util.Helper100;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class AnvilRename extends Toggle {
   Config<ALLWHITELISTEnum2> config1;
   Config<List<Item>> config2;
   Config<List<Item>> config6;
   Config<String> config7;
   Config<Integer> config8;
   Config<Boolean> config9;
   private final Helper100 helper100;
   private static final String a = "Successfully renamed item in slot: ";

   public AnvilRename() {
      super("AnvilRename", "Automatically renames items in anvils.", COMBATMISCEnum.MISC);
      ALLWHITELISTEnum2 var86 = ALLWHITELISTEnum2.ALL;
      ALLWHITELISTEnum2[] var101 = ALLWHITELISTEnum2.values();
      EnumConfig var39 = new EnumConfig<>("Selection", "The selection of items to rename", var86, var101);
      Config var25 = this.register(var39);
      this.config1 = var25;
      Item[] var14 = new Item[2];
      Item var52 = Items.GOLDEN_APPLE;
      var14[0] = var52;
      Item var53 = Items.ENCHANTED_GOLDEN_APPLE;
      var14[1] = var53;
      Item[] var10 = var14;
      Item[] var89 = var10;
      ItemListConfig var42 = new ItemListConfig("Whitelist", "The items to rename.", var89);
      Config var27 = this.register(var42);
      this.config2 = var27;
      Item[] var17 = new Item[1];
      Item var54 = Items.EXPERIENCE_BOTTLE;
      var17[0] = var54;
      Item[] var11 = var17;
      Item[] var92 = var11;
      ItemListConfig var44 = new ItemListConfig("Blacklist", "The items to not rename.", var92);
      Config var29 = this.register(var44);
      this.config6 = var29;
      StringConfig var47 = method1288("Text", "The text to rename the items to.");
      Config var31 = this.register(var47);
      this.config7 = var31;
      Integer var96 = 0;
      Integer var106 = 10;
      Integer var108 = 100;
      NumberConfig var48 = new NumberConfig<>("Delay", "The delay between renaming items.", var96, var106, var108);
      Config var33 = this.register(var48);
      this.config8 = var33;
      Boolean var100 = false;
      BooleanConfig var49 = new BooleanConfig("Debug", "Prints debug information to chat.", var100);
      Config var35 = this.register(var49);
      this.config9 = var35;
      Helper100 var36 = new Helper100();
      this.helper100 = var36;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      AnvilScreenHandler var10;
      label95: {
         if (MINECRAFTCLIENT.player != null
            && MINECRAFTCLIENT.world != null
            && MINECRAFTCLIENT.interactionManager != null
            && MINECRAFTCLIENT.currentScreen instanceof AnvilScreen var9) {
            Helper100 var26 = this.helper100;
            Number var113 = this.config8.getValue();
            if (!var26.method1912(var113)) {
               return;
            }

            this.helper100.execute1919();
            if (MINECRAFTCLIENT.player.experienceLevel <= 0) {
               if (!MINECRAFTCLIENT.player.isCreative()) {
                  if (this.config9.getValue()) {
                     this.setValue55("Not enough experience levels.");
                  }

                  return;
               }

               AnvilScreen var36 = var9;
               ScreenHandler var37 = var36.getScreenHandler();
               AnvilScreenHandler var38 = (AnvilScreenHandler)var37;
               var10 = var38;
               AnvilScreenHandler var39 = var10;
               byte var114 = 1;
               Slot var40 = var39.getSlot(var114);
               ItemStack var41 = var40.getStack();
               boolean var42 = var41.isEmpty();
               if (!var42) {
                  break label95;
               }
            } else {
               AnvilScreen var173 = var9;
               ScreenHandler var174 = var173.getScreenHandler();
               AnvilScreenHandler var175 = (AnvilScreenHandler)var174;
               var10 = var175;
               AnvilScreenHandler var176 = var10;
               byte var194 = 1;
               Slot var177 = var176.getSlot(var194);
               ItemStack var178 = var177.getStack();
               boolean var179 = var178.isEmpty();
               if (!var179) {
                  break label95;
               }
            }

            if (!var10.getSlot(0).getStack().isEmpty()) {
               AnvilScreenHandler var139 = var10;
               this.method1286(var139, 0);
               return;
            }

            if (!var10.getSlot(2).getStack().isEmpty()) {
               AnvilScreenHandler var118 = var10;
               this.method1286(var118, 2);
               return;
            }

            int var11 = 3;

            while (var11 < 39) {
               AnvilScreenHandler var55 = var10;
               int var120 = var11;
               ItemStack var12 = var55.getSlot(var120).getStack();
               String var103;
               if (!this.config7.getValue().trim().isEmpty()) {
                  var103 = this.config7.getValue();
               } else {
                  var103 = "";
               }

               String var13 = var103;
               label60:
               if (!var12.isEmpty()) {
                  ItemStack var121 = var12;
                  String var143 = var13;
                  if (this.method1287(var121, var143)) {
                     var11++;
                     continue;
                  }

                  label74: {
                     label73: {
                        label100: {
                           Object var73 = this.config1.getValue();
                           ALLWHITELISTEnum2 var122 = ALLWHITELISTEnum2.BLACKLIST;
                           if (var73 == var122) {
                              List var77 = this.config6.getValue();
                              Item var124 = var12.getItem();
                              if (var77.contains(var124)) {
                                 break label60;
                              }

                              AnvilRename var79 = this;
                              Config var80 = var79.config1;
                              Object var81 = var80.getValue();
                              ALLWHITELISTEnum2 var125 = ALLWHITELISTEnum2.WHITELIST;
                              if (var81 != var125) {
                                 break label100;
                              }
                           } else {
                              AnvilRename var180 = this;
                              Config var181 = var180.config1;
                              Object var182 = var181.getValue();
                              ALLWHITELISTEnum2 var195 = ALLWHITELISTEnum2.WHITELIST;
                              if (var182 != var195) {
                                 break label100;
                              }
                           }

                           List var85 = this.config2.getValue();
                           Item var127 = var12.getItem();
                           if (!var85.contains(var127)) {
                              break label60;
                           }

                           MinecraftClient var87 = MINECRAFTCLIENT;
                           ClientPlayerInteractionManager var88 = var87.interactionManager;
                           AnvilScreenHandler var128 = var10;
                           int var129 = var128.syncId;
                           int var144 = var11;
                           byte var5 = 0;
                           SlotActionType var6 = SlotActionType.PICKUP;
                           MinecraftClient var7 = MINECRAFTCLIENT;
                           ClientPlayerEntity var163 = var7.player;
                           var88.clickSlot(var129, var144, var5, var6, var163);
                           MinecraftClient var89 = MINECRAFTCLIENT;
                           ClientPlayerInteractionManager var90 = var89.interactionManager;
                           AnvilScreenHandler var130 = var10;
                           int var131 = var130.syncId;
                           AnvilScreenHandler var145 = var10;
                           byte var154 = 0;
                           Slot var146 = var145.getSlot(var154);
                           int var147 = var146.id;
                           byte var155 = 0;
                           SlotActionType var160 = SlotActionType.PICKUP;
                           MinecraftClient var164 = MINECRAFTCLIENT;
                           ClientPlayerEntity var165 = var164.player;
                           var90.clickSlot(var131, var147, var155, var160, var165);
                           AnvilScreen var91 = var9;
                           TextFieldWidget var92 = var91.nameField;
                           String var132 = var13;
                           var92.setText(var132);
                           AnvilRename var93 = this;
                           Config var94 = var93.config9;
                           Object var95 = var94.getValue();
                           Boolean var96 = (Boolean)var95;
                           boolean var97 = var96;
                           if (!var97) {
                              break label74;
                           }
                           break label73;
                        }

                        MinecraftClient var183 = MINECRAFTCLIENT;
                        ClientPlayerInteractionManager var184 = var183.interactionManager;
                        AnvilScreenHandler var196 = var10;
                        int var197 = var196.syncId;
                        int var201 = var11;
                        byte var170 = 0;
                        SlotActionType var171 = SlotActionType.PICKUP;
                        MinecraftClient var172 = MINECRAFTCLIENT;
                        ClientPlayerEntity var208 = var172.player;
                        var184.clickSlot(var197, var201, var170, var171, var208);
                        MinecraftClient var185 = MINECRAFTCLIENT;
                        ClientPlayerInteractionManager var186 = var185.interactionManager;
                        AnvilScreenHandler var198 = var10;
                        int var199 = var198.syncId;
                        AnvilScreenHandler var202 = var10;
                        byte var205 = 0;
                        Slot var203 = var202.getSlot(var205);
                        int var204 = var203.id;
                        byte var206 = 0;
                        SlotActionType var207 = SlotActionType.PICKUP;
                        MinecraftClient var209 = MINECRAFTCLIENT;
                        ClientPlayerEntity var210 = var209.player;
                        var186.clickSlot(var199, var204, var206, var207, var210);
                        AnvilScreen var187 = var9;
                        TextFieldWidget var188 = var187.nameField;
                        String var200 = var13;
                        var188.setText(var200);
                        AnvilRename var189 = this;
                        Config var190 = var189.config9;
                        Object var191 = var190.getValue();
                        Boolean var192 = (Boolean)var191;
                        boolean var193 = var192;
                        if (!var193) {
                           break label74;
                        }
                     }

                     String var134 = a + var11 + ".";
                     this.setValue55(var134);
                  }

                  ClientPlayerInteractionManager var100 = MINECRAFTCLIENT.interactionManager;
                  int var136 = var10.syncId;
                  int var150 = var10.getSlot(2).id;
                  SlotActionType var161 = SlotActionType.PICKUP;
                  ClientPlayerEntity var167 = MINECRAFTCLIENT.player;
                  var100.clickSlot(var136, var150, 0, var161, var167);
                  ClientPlayerInteractionManager var102 = MINECRAFTCLIENT.interactionManager;
                  int var138 = var10.syncId;
                  int var151 = var11;
                  SlotActionType var162 = SlotActionType.PICKUP;
                  ClientPlayerEntity var169 = MINECRAFTCLIENT.player;
                  var102.clickSlot(var138, var151, 0, var162, var169);
                  return;
               }

               var11++;
            }
         }

         return;
      }

      AnvilScreenHandler var115 = var10;
      this.method1286(var115, 1);
   }

   private void method1286(AnvilScreenHandler var1, int var2) {
      if (MINECRAFTCLIENT.interactionManager != null) {
         for (int var9 = 3; var9 < 39; var9++) {
            int var23 = var9;
            if (var1.getSlot(var23).getStack().isEmpty()) {
               ClientPlayerInteractionManager var18 = MINECRAFTCLIENT.interactionManager;
               int var25 = var1.syncId;
               int var31 = var1.getSlot(var2).id;
               SlotActionType var7 = SlotActionType.PICKUP;
               ClientPlayerEntity var42 = MINECRAFTCLIENT.player;
               var18.clickSlot(var25, var31, 0, var7, var42);
               ClientPlayerInteractionManager var20 = MINECRAFTCLIENT.interactionManager;
               int var27 = var1.syncId;
               int var32 = var9;
               SlotActionType var40 = SlotActionType.PICKUP;
               ClientPlayerEntity var44 = MINECRAFTCLIENT.player;
               var20.clickSlot(var27, var32, 0, var40, var44);
               return;
            }
         }

         ClientPlayerInteractionManager var22 = MINECRAFTCLIENT.interactionManager;
         int var29 = var1.syncId;
         int var35 = var1.getSlot(var2).id;
         SlotActionType var41 = SlotActionType.THROW;
         ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
         var22.clickSlot(var29, var35, 0, var41, var46);
      }
   }

   private boolean method1287(ItemStack var1, String var2) {
      if (var2.trim().isEmpty()) {
         ComponentType var4 = DataComponentTypes.CUSTOM_NAME;
         boolean var13;
         if (var1.get(var4) == null) {
            var13 = true;
         } else {
            var13 = false;
         }

         return var13;
      } else {
         return var1.getName().getString().equals(var2);
      }
   }

   private static StringConfig method1288(String var0, String var1) {
      return new StringConfig(var0, var1, "hachimiclient.me");
   }
}
