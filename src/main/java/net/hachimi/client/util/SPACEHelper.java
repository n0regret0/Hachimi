package net.hachimi.client.util;

import org.lwjgl.glfw.GLFW;

public class SPACEHelper {
   public static String method1841(int var0, int var1) {
      return switch (var0) {
         case 32 -> "SPACE";
         case 257 -> "ENTER";
         case 258 -> "TAB";
         case 259 -> "BACKSPACE";
         case 260 -> "INSERT";
         case 261 -> "DELETE";
         case 262 -> "RIGHT";
         case 263 -> "LEFT";
         case 264 -> "DOWN";
         case 265 -> "UP";
         case 266 -> "PAGE_UP";
         case 267 -> "PAGE_DOWN";
         case 268 -> "HOME";
         case 269 -> "END";
         case 280 -> "CAPS_LOCK";
         case 340 -> "LSHIFT";
         case 341 -> "LCONTROL";
         case 342 -> "LALT";
         case 344 -> "RSHIFT";
         case 345 -> "RCONTROL";
         case 346 -> "RALT";
         case 1000 -> "MOUSE0";
         case 1001 -> "MOUSE1";
         case 1002 -> "MOUSE2";
         case 1003 -> "MOUSE3";
         case 1004 -> "MOUSE4";
         case 1005 -> "MOUSE5";
         case 1006 -> "MOUSE6";
         case 1007 -> "MOUSE7";
         default -> GLFW.glfwGetKeyName(var0, var1);
      };
   }

   public static String method1842(int var0) {
      int var6;
      if (var0 < 1000) {
         var6 = GLFW.glfwGetKeyScancode(var0);
      } else {
         var6 = 0;
      }

      return method1841(var0, var6);
   }

   public static int method1843(String var0) {
      if (var0.equalsIgnoreCase("NONE")) {
         return -1;
      }

      for (int var5 = 32; var5 < 97; var5++) {
         int var32 = var5;
         int var39 = GLFW.glfwGetKeyScancode(var5);
         String var33 = method1841(var32, var39);
         if (var0.equalsIgnoreCase(var33)) {
            return var5;
         }
      }

      for (int var40 = 256; var40 < 349; var40++) {
         int var27 = var40;
         int var35 = GLFW.glfwGetKeyScancode(var40);
         String var28 = method1841(var27, var35);
         if (var0.equalsIgnoreCase(var28)) {
            return var40;
         }
      }

      for (int var41 = 1000; var41 < 1010; var41++) {
         int var30 = var41;
         int var37 = GLFW.glfwGetKeyScancode(var41);
         String var31 = method1841(var30, var37);
         if (var0.equalsIgnoreCase(var31)) {
            return var41;
         }
      }

      return -1;
   }
}
