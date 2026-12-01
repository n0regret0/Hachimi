package net.hachimi.client.util;

import net.hachimi.client.api.AddMessageInterface;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.impl.module.hud.Notification;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.MessageIndicator.Icon;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class HachimiHelper2 implements Interface30 {
   public static final String STRING = "";

   public static String getString81() {
      return "§s[Hachimi] §r";
   }

   public static void setValue55(String var0) {
      method546(var0, 0);
   }

   public static void method546(String var0, int var1) {
      if (MINECRAFTCLIENT != null) {
         MINECRAFTCLIENT.executeSync(() -> {
            Notification var10 = Notification.getNotificationModule911();
            if (var10 != null) {
               var10.method546(var0, var1);
            }

            if (var10 != null) {
               if (!var10.isFlag764()) {
                  return;
               }

               MinecraftClient var18 = MINECRAFTCLIENT;
               InGameHud var19 = var18.inGameHud;
               if (var19 == null) {
                  return;
               }
            } else {
               MinecraftClient var37 = MINECRAFTCLIENT;
               InGameHud var38 = var37.inGameHud;
               if (var38 == null) {
                  return;
               }
            }

            if (MINECRAFTCLIENT.inGameHud.getChatHud() != null) {
               String var11 = getString81() + var0;
               int var35 = Settings.getSettingsModule836().getInteger841();
               Object var5 = null;
               MutableText var6 = Text.empty();
               MessageIndicator var25 = new MessageIndicator(var35, (Icon)var5, var6, "Hachimi");
               MessageIndicator var12 = var25;
               AddMessageInterface var29 = (AddMessageInterface)MINECRAFTCLIENT.inGameHud.getChatHud();
               Text var32 = Text.of(var11);
               MessageIndicator var36 = var12;
               var29.addMessage(var32, var36, var1);
            }
         });
      }
   }

   public static void method93(String var0, Object... var1) {
      setValue55(String.format(var0, var1));
   }

   public static void setValue57(String var0) {
      method1845(var0, 0);
   }

   public static void method1845(String var0, int var1) {
      if (MINECRAFTCLIENT != null) {
         MINECRAFTCLIENT.executeSync(() -> {
            Notification var10 = Notification.getNotificationModule911();
            if (var10 != null) {
               var10.method546(var0, var1);
            }

            if (var10 != null) {
               if (!var10.isFlag764()) {
                  return;
               }

               MinecraftClient var17 = MINECRAFTCLIENT;
               InGameHud var18 = var17.inGameHud;
               if (var18 == null) {
                  return;
               }
            } else {
               MinecraftClient var33 = MINECRAFTCLIENT;
               InGameHud var34 = var33.inGameHud;
               if (var34 == null) {
                  return;
               }
            }

            if (MINECRAFTCLIENT.inGameHud.getChatHud() != null) {
               int var31 = Settings.getSettingsModule836().getInteger841();
               Object var5 = null;
               MutableText var6 = Text.empty();
               MessageIndicator var22 = new MessageIndicator(var31, (Icon)var5, var6, "Hachimi");
               MessageIndicator var11 = var22;
               AddMessageInterface var26 = (AddMessageInterface)MINECRAFTCLIENT.inGameHud.getChatHud();
               Text var28 = Text.of(var0);
               MessageIndicator var32 = var11;
               var26.addMessage(var28, var32, var1);
            }
         });
      }
   }

   public static void method94(String var0, Object... var1) {
      setValue57(String.format(var0, var1));
   }

   public static void setValue913(String var0) {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.player.networkHandler.sendChatMessage(var0);
      }
   }

   public static void setValue1315(String var0) {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.player.networkHandler.sendChatCommand(var0);
      }
   }

   public static void method1846(PlayerEntity var0, String var1) {
      if (MINECRAFTCLIENT.player != null) {
         String var5 = "/msg " + var0.getName().getString() + " ";
         ClientPlayNetworkHandler var13 = MINECRAFTCLIENT.player.networkHandler;
         String var14 = var5 + var1;
         var13.sendChatMessage(var14);
      }
   }

   public static void method1847(PlayerEntity var0, String var1, Object... var2) {
      String var6 = String.format(var1, var2);
      method1846(var0, var6);
   }

   public static void setValue1848(String var0) {
      setValue55(Formatting.RED + var0);
   }

   public static void method1107(String var0, Object... var1) {
      method93(Formatting.RED + var0, var1);
   }
}
