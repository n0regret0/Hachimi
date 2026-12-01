package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper12;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;

public class ArmorAlert extends Toggle {
   private static ArmorAlert armorAlertModule;
   Config<Integer> config1;
   Config<Boolean> config2;
   Config<Integer> config6;
   Config<Color> config7;
   private boolean[] array;
   private int intVal;

   public ArmorAlert() {
      super("ArmorAlert", "", COMBATMISCEnum.COMBAT);
      Integer var62 = 1;
      Integer var75 = 20;
      Integer var83 = 100;
      NumberConfig var29 = new NumberConfig<>("Percent", "yes.", var62, var75, var83);
      Config var19 = this.register(var29);
      this.config1 = var19;
      Boolean var66 = true;
      BooleanConfig var30 = new BooleanConfig("HUD", "Render warning on your screen", var66);
      Config var21 = this.register(var30);
      this.config2 = var21;
      Integer var70 = -200;
      Integer var79 = 0;
      Integer var85 = 200;
      NumberConfig var31 = new NumberConfig<>("Offset", "Indicator offset", var70, var79, var85, () -> this.config2.getValue());
      Config var23 = this.register(var31);
      this.config6 = var23;
      Color var73 = Color.RED;
      ColorConfig var32 = new ColorConfig("Color", "Indicator color", var73, () -> this.config2.getValue());
      Config var25 = this.register(var32);
      this.config7 = var25;
      boolean[] var27 = new boolean[]{false, false, false, false};
      this.array = var27;
      armorAlertModule = this;
   }

   public static ArmorAlert getArmorAlertModule980() {
      return armorAlertModule;
   }

   @Override
   protected void execute54() {
      boolean[] var5 = new boolean[]{false, false, false, false};
      this.array = var5;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         int var5 = -1;
         int var6 = 2147483647;

         for (ItemStack var8 : MINECRAFTCLIENT.player.getInventory().armor) {
            if (++var5 >= 4) {
               return;
            }

            if (!var8.isEmpty()) {
               if (var8.getItem() instanceof ArmorItem var9) {
                  ItemStack var53 = var8;
                  int var71 = this.method969(var53);
                  int var37 = var71;
                  int var58 = this.config1.getValue();
                  if (var37 < var58) {
                     int var38 = var71;
                     int var59 = var6;
                     if (var38 < var59) {
                        var6 = var71;
                        int var60 = var71;
                        this.intVal = var60;
                     }

                     boolean[] var42 = this.array;
                     int var61 = var5;
                     if (!var42[var61]) {
                        String var46 = var9.getSlotType().getName();
                        int var62 = var71;
                        String var47 = "§4Your " + var46 + " is at " + var62 + "%!";
                        int var64 = this.hashCode();
                        int var68 = var5;
                        int var65 = var64 + var68;
                        HachimiHelper2.method546(var47, var65);
                        boolean[] var49 = this.array;
                        int var66 = var5;
                        var49[var66] = true;
                     }
                  } else {
                     boolean[] var51 = this.array;
                     int var67 = var5;
                     var51[var67] = false;
                  }
               } else {
                  ArmorAlert var31 = this;
                  boolean[] var32 = var31.array;
                  int var52 = var5;
                  boolean var4 = false;
                  var32[var52] = var4;
               }
            } else {
               ArmorAlert var73 = this;
               boolean[] var74 = var73.array;
               int var75 = var5;
               boolean var72 = false;
               var74[var75] = var72;
            }
         }
      }
   }

   @EventListener
   public void onInGameHudRenderEvent(InGameHudRenderEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config2.getValue()) {
            boolean[] var7 = this.array;
            int var8 = var7.length;
            int var9 = 0;

            while (true) {
               int var23 = var9;
               int var3 = var8;
               if (var23 >= var3) {
                  return;
               }

               boolean[] var24 = var7;
               int var32 = var9;
               if (var24[var32]) {
                  String var11 = "Low durability (" + this.intVal + "%)";
                  DrawContext var31 = var1.getDrawContext386();
                  String var33 = var11;
                  float var37 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0F;
                  float var42 = Helper12.method71(var11) / 2.0F;
                  float var38 = var37 - var42;
                  float var47 = MINECRAFTCLIENT.getWindow().getScaledHeight() / 2.0F;
                  float var52 = Helper12.method76();
                  float var48 = var47 + var52;
                  float var58 = this.config6.getValue().intValue();
                  float var49 = var48 - var58;
                  int var63 = this.config7.getValue().getRGB();
                  Helper12.method195(var31, var33, var38, var49, var63);
                  return;
               }

               var9++;
            }
         }
      }
   }

   private int method969(ItemStack var1) {
      int var7 = var1.getMaxDamage();
      int var16 = var1.getDamage();
      double var9 = var7 - var16;
      double var22 = var1.getMaxDamage();
      double var17 = Math.max(0.1, var22);
      return (int)(var9 / var17 * 100.0);
   }
}
