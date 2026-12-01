package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper100;
import net.hachimi.client.util.Helper103;
import net.hachimi.client.util.Helper104;
import net.hachimi.client.util.Helper112;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Hand;

public class AutoXP extends Rotation {
   private static AutoXP autoXPModule;
   private final Helper100 helper100;
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Integer> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<NormalPacketEnum6> config11;
   Config<ScreenHotbarEnum> config12;
   Config<Boolean> config13;

   public AutoXP() {
      super("AutoXP", "Automatically throws xp silently.", COMBATMISCEnum.COMBAT, 850);
      Helper100 var24 = new Helper100();
      this.helper100 = var24;
      Boolean var111 = false;
      BooleanConfig var47 = new BooleanConfig("MultiTask", "Allows you to throw xp while using items", var111);
      Config var26 = this.register(var47);
      this.config1 = var26;
      Float var115 = 1.0F;
      Float var148 = 1.0F;
      Float var161 = 10.0F;
      NONEDEFAULTEnum var10 = NONEDEFAULTEnum.DEFAULT;
      NumberConfig var48 = new NumberConfig<>("Delay", "Delay to throw xp in ticks", var115, var148, var161, var10);
      Config var28 = this.register(var48);
      this.config2 = var28;
      Integer var119 = 1;
      Integer var151 = 1;
      Integer var163 = 64;
      NumberConfig var49 = new NumberConfig<>("ShiftTicks", "The number of xp bottles to throw in one tick", var119, var151, var163);
      Config var30 = this.register(var49);
      this.config6 = var30;
      Boolean var123 = true;
      BooleanConfig var50 = new BooleanConfig("DurabilityCheck", "Check if your armor and held item durability is full then disables if it is", var123);
      Config var32 = this.register(var50);
      this.config7 = var32;
      Boolean var127 = false;
      BooleanConfig var51 = new BooleanConfig("Rotate", "Rotates the player while throwing xp", var127);
      Config var34 = this.register(var51);
      this.config8 = var34;
      Boolean var131 = true;
      BooleanConfig var52 = new BooleanConfig("ThrowAtFeet", "Throw the XP bottles at your feet", var131);
      Config var36 = this.register(var52);
      this.config9 = var36;
      Boolean var135 = true;
      BooleanConfig var53 = new BooleanConfig("MendHandItem", "Mend item in your hand", var135);
      Config var38 = this.register(var53);
      this.config10 = var38;
      NormalPacketEnum6 var138 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var157 = NormalPacketEnum6.values();
      EnumConfig var54 = new EnumConfig<>("Swing", "Swing side for throw", var138, var157);
      Config var40 = this.register(var54);
      this.config11 = var40;
      ScreenHotbarEnum var141 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var159 = ScreenHotbarEnum.values();
      EnumConfig var55 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var141, var159);
      Config var42 = this.register(var55);
      this.config12 = var42;
      Boolean var145 = false;
      BooleanConfig var56 = new BooleanConfig("AutoDisable", "Auto disable the module when mending finish or no xp bottles", var145);
      Config var44 = this.register(var56);
      this.config13 = var44;
      autoXPModule = this;
   }

   public static AutoXP getAutoXPModule1164() {
      return autoXPModule;
   }

   @Override
   public String getModuleData() {
      return String.valueOf(Helper104.method906(Items.EXPERIENCE_BOTTLE));
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config7.getValue()) {
            if (this.isFlag415()) {
               if (this.config13.getValue()) {
                  this.execute53();
               }

               return;
            }

            boolean var19 = Blink.isFlag415();
            if (var19) {
               return;
            }
         } else {
            boolean var122 = Blink.isFlag415();
            if (var122) {
               return;
            }
         }

         Helper100 var21 = this.helper100;
         Number var100 = this.config2.getValue();
         if (var21.method1912(var100)) {
            label97: {
               Helper112 var6;
               if (MINECRAFTCLIENT.player.isUsingItem()) {
                  if (!this.config1.getValue()) {
                     return;
                  }

                  Item var4 = Items.EXPERIENCE_BOTTLE;
                  AutoXP var5 = this;
                  Config var115 = var5.config12;
                  Object var116 = var115.getValue();
                  ScreenHotbarEnum var117 = (ScreenHotbarEnum)var116;
                  Helper112 var31 = new Helper112(var4, var117);
                  Helper112 var32 = var31.getHelper1121968();
                  var6 = var32;
                  Helper112 var33 = var6;
                  boolean var34 = var33.isFlag84();
                  if (!var34) {
                     break label97;
                  }
               } else {
                  Item var120 = Items.EXPERIENCE_BOTTLE;
                  AutoXP var121 = this;
                  Config var139 = var121.config12;
                  Object var140 = var139.getValue();
                  ScreenHotbarEnum var141 = (ScreenHotbarEnum)var140;
                  Helper112 var123 = new Helper112(var120, var141);
                  Helper112 var124 = var123.getHelper1121968();
                  var6 = var124;
                  Helper112 var125 = var6;
                  boolean var126 = var125.isFlag84();
                  if (!var126) {
                     break label97;
                  }
               }

               float var83;
               int var118;
               float var119;
               label74: {
                  label73: {
                     label72: {
                        if (this.config8.getValue()) {
                           float var7 = MINECRAFTCLIENT.player.getYaw();
                           float var48;
                           if (this.config9.getValue()) {
                              var48 = 90.0F;
                           } else {
                              var48 = MINECRAFTCLIENT.player.getPitch();
                           }

                           float var8 = var48;
                           float var101 = var7;
                           float var113 = var8;
                           this.method682(var101, var113);
                           if (this.isFlag87()) {
                              return;
                           }

                           if (this.config9.getValue()) {
                              if (Managers.manager8.method687() < 70.0F) {
                                 return;
                              }

                              Manager6 var127 = Managers.manager6;
                              int var128 = var127.method77();
                              var118 = var128;
                              Helper112 var129 = var6;
                              int var138 = var118;
                              var129.setValue83(var138);
                              MinecraftClient var130 = MINECRAFTCLIENT;
                              ClientPlayerEntity var131 = var130.player;
                              float var132 = var131.getYaw();
                              var119 = var132;
                              AutoXP var133 = this;
                              Config var134 = var133.config9;
                              Object var135 = var134.getValue();
                              Boolean var136 = (Boolean)var135;
                              boolean var137 = var136;
                              if (var137) {
                                 break label73;
                              }
                              break label72;
                           }
                        }

                        Manager6 var60 = Managers.manager6;
                        int var61 = var60.method77();
                        var118 = var61;
                        Helper112 var62 = var6;
                        int var103 = var118;
                        var62.setValue83(var103);
                        MinecraftClient var63 = MINECRAFTCLIENT;
                        ClientPlayerEntity var64 = var63.player;
                        float var65 = var64.getYaw();
                        var119 = var65;
                        AutoXP var66 = this;
                        Config var67 = var66.config9;
                        Object var68 = var67.getValue();
                        Boolean var69 = (Boolean)var68;
                        boolean var70 = var69;
                        if (var70) {
                           break label73;
                        }
                     }

                     var83 = MINECRAFTCLIENT.player.getPitch();
                     break label74;
                  }

                  var83 = 90.0F;
               }

               float var9 = var83;
               int var10 = 0;

               while (true) {
                  int var72 = var10;
                  int var108 = this.config6.getValue();
                  if (var72 >= var108) {
                     Helper112 var73 = var6;
                     int var109 = var118;
                     var73.setValue199(var109);
                     this.helper100.execute1919();
                     return;
                  }

                  SingleplayerManager var76 = Managers.singleplayerManager;
                  float var110 = var119;
                  float var114 = var9;
                  var76.setValue614(var2 -> {
                     Hand var4x = Hand.MAIN_HAND;
                     return new PlayerInteractItemC2SPacket(var4x, var2, var110, var114);
                  });
                  NormalPacketEnum6 var80 = this.config11.getValue();
                  Hand var112 = Hand.MAIN_HAND;
                  var80.swing(var112);
                  var10++;
               }
            }

            if (this.config13.getValue()) {
               this.execute53();
            }
         }
      }
   }

   private boolean isFlag415() {
      ItemStack var27 = Managers.manager6.getItemStack631();
      if (!this.method499(var27)) {
         if (this.config10.getValue()) {
            return false;
         }

         AutoXP var11 = this;
         MinecraftClient var28 = MINECRAFTCLIENT;
         ClientPlayerEntity var29 = var28.player;
         ItemStack var30 = var29.getOffHandStack();
         boolean var12 = var11.method499(var30);
         if (!var12) {
            return false;
         }
      } else {
         AutoXP var32 = this;
         MinecraftClient var34 = MINECRAFTCLIENT;
         ClientPlayerEntity var35 = var34.player;
         ItemStack var36 = var35.getOffHandStack();
         boolean var33 = var32.method499(var36);
         if (!var33) {
            return false;
         }
      }

      for (ItemStack var31 : MINECRAFTCLIENT.player.getArmorItems()) {
         if (!this.method499(var31)) {
            return false;
         }
      }

      return true;
   }

   private boolean method499(ItemStack var1) {
      if (var1.isEmpty()) {
         return true;
      }

      RegistryKey var3 = Enchantments.MENDING;
      if (Helper103.method1935(var1, var3) == 0) {
         return true;
      }

      int var4 = var1.getMaxDamage();
      boolean var13;
      if (var1.getDamage() != 0) {
         if (var4 == 0) {
            var13 = true;
         } else {
            var13 = false;
         }
      } else {
         var13 = true;
      }

      return var13;
   }
}
