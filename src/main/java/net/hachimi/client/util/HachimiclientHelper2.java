package net.hachimi.client.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import net.hachimi.client.Hachimi;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;

public class HachimiclientHelper2 {
   public static final Helper26 HELPER26;
   public static final String STRING = "";
   public static String string = "assets/hachimiclient/font/verdana.ttf";
   public static CloseHelper closeHelper;
   public static CloseHelper closeHelper1;
   public static CloseHelper closeHelper2;
   public static float floatVal = 11.0F;
   private static boolean flag;

   public static void execute1789() {
      if (!flag) {
         Hachimi.CONFIG.execute62();
         execute1790();
         Hachimi.info("Loaded fonts!");
         flag = true;
      }
   }

   public static void execute1790() {
      try {
         Identifier var6 = Identifier.of("hachimiclient", "font/verdana.ttf");
         ResourceManager var14 = MinecraftClient.getInstance().getResourceManager();
         Identifier var40 = var6;
         InputStream var7 = var14.getResource(var40).get().getInputStream();
         CloseHelper var19;
         InputStream var49;
         if (string.startsWith("assets")) {
            var49 = var7;
         } else {
            String var67 = string;
            var49 = new FileInputStream(var67);
         }

         float var61 = floatVal;
         var19 = new CloseHelper(var49, var61);
         closeHelper = var19;
         ResourceManager var21 = MinecraftClient.getInstance().getResourceManager();
         Identifier var41 = var6;
         InputStream var8 = var21.getResource(var41).get().getInputStream();
         CloseHelper var26;
         InputStream var58;
         if (string.startsWith("assets")) {
            var58 = var8;
         } else {
            String var69 = string;
            var58 = new FileInputStream(var69);
         }

         var26 = new CloseHelper(var58, 9.0F);
         closeHelper1 = var26;
         Identifier var9 = Identifier.of("hachimiclient", "font/icon.ttf");
         ResourceManager var31 = MinecraftClient.getInstance().getResourceManager();
         Identifier var45 = var9;
         Optional var10 = var31.getResource(var45);
         if (var10.isPresent()) {
            InputStream var57 = ((Resource)var10.get()).getInputStream();
            CloseHelper var35 = new CloseHelper(var57, 9.0F);
            closeHelper2 = var35;
         } else {
            closeHelper2 = closeHelper1;
         }
      } catch (IOException var72) {
      }
   }

   public static void execute1791() {
      if (closeHelper != null) {
         closeHelper.close();
      }

      if (closeHelper1 != null) {
         closeHelper1.close();
      }

      if (closeHelper2 != null) {
         CloseHelper var6 = closeHelper2;
         CloseHelper var1 = closeHelper1;
         if (var6 != var1) {
            closeHelper2.close();
         }
      }
   }

   public static void setValue1792(float var0) {
      floatVal = var0;

      try {
         if (string.startsWith("assets")) {
            Identifier var6 = Identifier.of("hachimiclient", "font/verdana.ttf");
            ResourceManager var14 = MinecraftClient.getInstance().getResourceManager();
            Identifier var26 = var6;
            InputStream var7 = var14.getResource(var26).get().getInputStream();
            InputStream var29 = var7;
            float var32 = floatVal;
            CloseHelper var19 = new CloseHelper(var29, var32);
            closeHelper = var19;
         } else {
            String var5 = string;
            FileInputStream var30 = new FileInputStream(var5);
            float var33 = floatVal;
            CloseHelper var21 = new CloseHelper(var30, var33);
            closeHelper = var21;
         }
      } catch (IOException var35) {
      }
   }

   public static boolean isFlag1793() {
      return flag;
   }

   static {
      Helper26 var7 = new Helper26();
      HELPER26 = var7;
   }
}
