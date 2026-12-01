package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.CustomBooleanConfig2;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.manager.Manager2;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.MouseClickedHelper3;

public class Scripts extends Module {
   public static final List<Unknown> LIST;
   public static final Map<Unknown, Object> MAP;
   Config<Boolean> config;

   public Scripts() {
      super("Scripts", "Manage your scripts", COMBATMISCEnum.CLIENT);
      Boolean var25 = false;
      CustomBooleanConfig2 var16 = new CustomBooleanConfig2(this, "Reload", "Reload scripts from directory", var25);
      Config var13 = this.register(var16);
      this.config = var13;
   }

   public static void execute51() {
      execute53();
      execute52();
   }

   public static void execute52() {
      if (net.hachimi.client.Hachimi.CONFIG == null) {
         return;
      }
      java.io.File dir = net.hachimi.client.Hachimi.CONFIG.getPath66().resolve("Scripts").toFile();
      if (!dir.exists()) {
         dir.mkdirs();
      }
      if (!dir.exists() || !dir.isDirectory()) {
         return;
      }
      java.io.File[] files = dir.listFiles(java.io.File::isFile);
      if (files == null) {
         return;
      }
      try {
         for (java.io.File file : files) {
            if (!file.getName().endsWith(".script")) {
               continue;
            }
            try {
               String content = java.nio.file.Files.readString(file.toPath());
               String onEnableBody = method835(content, "func onEnable {");
               String onDisableBody = method835(content, "func onDisable {");
               String[] onEnableLines = onEnableBody != null ? onEnableBody.split("\n") : new String[0];
               String[] onDisableLines = onDisableBody != null ? onDisableBody.split("\n") : new String[0];
               String fileName = file.getName();
               String scriptName = fileName.substring(0, fileName.lastIndexOf(46));
               Unknown module = new Unknown(scriptName, COMBATMISCEnum.CLIENT, onEnableLines, onDisableLines);
               if (Managers.manager2 != null) {
                  Managers.manager2.setValue531(module);
               }
               MouseClickedHelper3 frame = getMouseClickedHelper3834();
               if (frame != null) {
                  frame.getModuleButtons().add(new net.hachimi.client.util.MouseClickedHelper4(module, frame, 0.0F, 0.0F));
               }
               LIST.add(module);
            } catch (Exception e) {
               net.hachimi.client.Hachimi.error("Failed load script " + file.getName() + "!");
               if (MINECRAFTCLIENT.player != null) {
                  net.hachimi.client.util.HachimiHelper2.setValue1848("Failed load script " + file.getName() + "!");
               }
            }
         }
      } catch (Exception e) {
         net.hachimi.client.Hachimi.error("Failed load scripts!");
         if (MINECRAFTCLIENT.player != null) {
            net.hachimi.client.util.HachimiHelper2.setValue1848("Failed load scripts!");
         }
      }
   }

   public static void execute53() {
      for (Unknown var3 : LIST) {
         if (Managers.manager2 != null) {
            Manager2 var12 = Managers.manager2;
            Unknown var1 = var3;
            var12.setValue532(var1);
         }

         MouseClickedHelper3 var4 = getMouseClickedHelper3834();
         if (var4 != null) {
            boolean var17 = var4.getModuleButtons().removeIf(var1x -> {
               boolean var5;
               if (var1x.getModule() == var3) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               return var5;
            });
         }
      }

      LIST.clear();
      MAP.clear();
   }

   private static MouseClickedHelper3 getMouseClickedHelper3834() {
      UI var2 = UI.getUIModule845();
      if (var2 == null) {
         return null;
      }

      ClickGuiScreen var3 = var2.getClickGuiScreen860();
      if (var3 == null) {
         return null;
      }

      for (MouseClickedHelper3 var5 : var3.getFrames()) {
         COMBATMISCEnum var21 = var5.getCategory();
         COMBATMISCEnum var1 = COMBATMISCEnum.CLIENT;
         if (var21 == var1) {
            return var5;
         }
      }

      return null;
   }

   public static String method835(String var0, String var1) {
      int var6 = var0.indexOf(var1);
      if (var6 == -1) {
         return null;
      }

      int var11 = var6;
      int var21 = var1.length();
      int var28 = var11 + var21;
      int var26 = var28;
      int var7 = var0.indexOf("}", var26);
      String var18;
      if (var7 == -1) {
         var18 = null;
      } else {
         int var25 = var28;
         int var27 = var7;
         var18 = var0.substring(var25, var27).trim();
      }

      return var18;
   }

   static {
      ArrayList var7 = new ArrayList();
      LIST = var7;
      HashMap var8 = new HashMap();
      MAP = var8;
   }
}
