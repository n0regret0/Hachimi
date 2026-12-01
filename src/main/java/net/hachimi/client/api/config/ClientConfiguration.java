package net.hachimi.client.api.config;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.config.file.ClickguiConfigFile;
import net.hachimi.client.api.config.file.ClientConfigFile;
import net.hachimi.client.api.config.file.ClientConfigFile2;
import net.hachimi.client.api.config.file.ClientConfigFile3;
import net.hachimi.client.api.config.file.FontsConfigFile;
import net.hachimi.client.api.config.file.MacrosConfigFile;
import net.hachimi.client.api.config.file.WaypointsConfigFile;
import net.hachimi.client.api.enums.FRIENDEnum;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.impl.manager.Manager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;

public class ClientConfiguration implements Interface30 {
   private final Set<ConfigFile> set;
   private Path path;
   private ClientConfigFile clientConfigFile;
   private MacrosConfigFile macrosConfigFile;
   private final ClickguiConfigFile clickguiConfigFile;
   private final FontsConfigFile fontsConfigFile;
   private final ExecutorService executorService;

   public ClientConfiguration() {
      HashSet var2 = new HashSet();
      this.set = var2;
      ExecutorService var167 = Executors.newSingleThreadExecutor();
      this.executorService = var167;
      Path var7 = MINECRAFTCLIENT.runDirectory.toPath();

      label119: {
         label120: {
            try {
               try {
                  String var254 = System.getProperty("user.home");
                  File var20 = new File(var254);
                  Path var169 = var20.toPath();
                  this.path = var169;
                  break label120;
               } catch (Exception var327) {
                  Hachimi.error("Could not access home dir, defaulting to running dir");
                  var327.printStackTrace();
                  Path var205 = var7;
                  this.path = var205;
               }
            } catch (Throwable var328) {
               label83: {
                  if (this.path != null) {
                     Path var133 = this.path;
                     LinkOption[] var230 = new LinkOption[0];
                     if (Files.exists(var133, var230) && Files.isWritable(this.path)) {
                        break label83;
                     }
                  }

                  Path var231 = var7;
                  this.path = var231;
               }

               Path var235 = MINECRAFTCLIENT.runDirectory.toPath().resolve("hachimi");
               this.path = var235;
               Path var141 = this.path;
               LinkOption[] var237 = new LinkOption[0];
               if (!Files.exists(var141, var237)) {
                  try {
                     Path var144 = this.path;
                     FileAttribute[] var239 = new FileAttribute[0];
                     Path var145 = Files.createDirectory(var144, var239);
                  } catch (IOException var322) {
                     Hachimi.error("Could not create client dir");
                     var322.printStackTrace();
                  }
               }

               Path var320 = this.path.resolve("Configs");
               Path var13 = this.path.resolve("Macros");
               Path var156 = var320;
               LinkOption[] var246 = new LinkOption[0];
               if (!Files.exists(var156, var246)) {
                  try {
                     Path var158 = var320;
                     FileAttribute[] var248 = new FileAttribute[0];
                     Path var159 = Files.createDirectory(var158, var248);
                     Path var160 = var13;
                     FileAttribute[] var250 = new FileAttribute[0];
                     Path var161 = Files.createDirectory(var160, var250);
                  } catch (IOException var321) {
                     Hachimi.error("Could not create config/macro dir");
                     var321.printStackTrace();
                  }
               }

               throw var328;
            }

            label101: {
               if (this.path != null) {
                  Path var96 = this.path;
                  LinkOption[] var207 = new LinkOption[0];
                  if (Files.exists(var96, var207) && Files.isWritable(this.path)) {
                     break label101;
                  }
               }

               Path var208 = var7;
               this.path = var208;
            }

            Path var212 = MINECRAFTCLIENT.runDirectory.toPath().resolve("hachimi");
            this.path = var212;
            Path var104 = this.path;
            LinkOption[] var214 = new LinkOption[0];
            if (!Files.exists(var104, var214)) {
               try {
                  Path var107 = this.path;
                  FileAttribute[] var216 = new FileAttribute[0];
                  Path var108 = Files.createDirectory(var107, var216);
               } catch (IOException var326) {
                  Hachimi.error("Could not create client dir");
                  var326.printStackTrace();
               }
            }

            Path var313 = this.path.resolve("Configs");
            Path var316 = this.path.resolve("Macros");
            Path var119 = var313;
            LinkOption[] var223 = new LinkOption[0];
            if (!Files.exists(var119, var223)) {
               try {
                  Path var121 = var313;
                  FileAttribute[] var225 = new FileAttribute[0];
                  Path var122 = Files.createDirectory(var121, var225);
                  Path var123 = var316;
                  FileAttribute[] var227 = new FileAttribute[0];
                  Path var124 = Files.createDirectory(var123, var227);
               } catch (IOException var325) {
                  Hachimi.error("Could not create config/macro dir");
                  var325.printStackTrace();
               }
            }
            break label119;
         }

         label107: {
            if (this.path != null) {
               Path var25 = this.path;
               LinkOption[] var171 = new LinkOption[0];
               if (Files.exists(var25, var171) && Files.isWritable(this.path)) {
                  break label107;
               }
            }

            Path var172 = var7;
            this.path = var172;
         }

         Path var176 = MINECRAFTCLIENT.runDirectory.toPath().resolve("hachimi");
         this.path = var176;
         Path var33 = this.path;
         LinkOption[] var178 = new LinkOption[0];
         if (!Files.exists(var33, var178)) {
            try {
               Path var36 = this.path;
               FileAttribute[] var180 = new FileAttribute[0];
               Path var37 = Files.createDirectory(var36, var180);
            } catch (IOException var324) {
               Hachimi.error("Could not create client dir");
               var324.printStackTrace();
            }
         }

         Path var307 = this.path.resolve("Configs");
         Path var9 = this.path.resolve("Macros");
         Path var44 = var307;
         LinkOption[] var186 = new LinkOption[0];
         if (!Files.exists(var44, var186)) {
            try {
               Path var46 = var307;
               FileAttribute[] var188 = new FileAttribute[0];
               Path var47 = Files.createDirectory(var46, var188);
               Path var48 = var9;
               FileAttribute[] var190 = new FileAttribute[0];
               Path var49 = Files.createDirectory(var48, var190);
            } catch (IOException var323) {
               Hachimi.error("Could not create config/macro dir");
               var323.printStackTrace();
            }
         }
      }

      Manager var50 = Managers.manager;
      Path var193 = this.path.resolve("Kits");
      var50.setValue548(var193);
      Set var52 = this.set;
      Path var281 = this.path;
      MacrosConfigFile var194 = new MacrosConfigFile(var281);
      boolean var53 = var52.add(var194);

      for (Module var314 : Managers.manager2.getList530()) {
         Set var63 = this.set;
         Path var284 = this.path.resolve("Modules");
         Module var303 = var314;
         ClientConfigFile2 var195 = new ClientConfigFile2(var284, var303);
         boolean var64 = var63.add(var195);
      }

      Set var66 = this.set;
      Path var286 = this.path;
      WaypointsConfigFile var196 = new WaypointsConfigFile(var286);
      boolean var67 = var66.add(var196);
      FRIENDEnum[] var309 = FRIENDEnum.values();
      int var315 = var309.length;
      int var10 = 0;

      while (true) {
         int var72 = var10;
         int var197 = var315;
         if (var72 >= var197) {
            Path var288 = this.path;
            ClickguiConfigFile var198 = new ClickguiConfigFile(var288);
            this.clickguiConfigFile = var198;
            Path var290 = this.path;
            FontsConfigFile var199 = new FontsConfigFile(var290);
            this.fontsConfigFile = var199;
            return;
         }

         FRIENDEnum[] var75 = var309;
         int var200 = var10;
         FRIENDEnum var11 = var75[var200];
         Set var78 = this.set;
         Path var292 = this.path;
         FRIENDEnum var304 = var11;
         ClientConfigFile3 var201 = new ClientConfigFile3(var292, var304);
         boolean var79 = var78.add(var201);
         var10++;
      }
   }

   public void execute51() {
      for (ConfigFile var3 : this.set) {
         try {
            var3.save();
         } catch (Throwable var4) {
            var4.printStackTrace();
         }
      }
   }

   public void execute52() {
      for (ConfigFile var3 : this.set) {
         if (var3 instanceof ClientConfigFile2) {
            var3.save();
         }
      }
   }

   public void execute53() {
      Future var4 = this.executorService.submit(() -> {
         Iterator var2 = this.set.iterator();

         while (var2.hasNext()) {
            ((ConfigFile)var2.next()).load();
         }
      });
   }

   public void execute54() {
      Future var4 = this.executorService.submit(() -> {
         for (ConfigFile var3 : this.set) {
            if (var3 instanceof ClientConfigFile2) {
               var3.load();
            }
         }
      });
   }

   public void setValue55(String var1) {
      Path var11 = this.path.resolve("Configs");
      ClientConfigFile var3 = new ClientConfigFile(var11, var1);
      this.clientConfigFile = var3;
      this.clientConfigFile.save();
   }

   public boolean method56(String var1) {
      Path var7 = this.path.resolve("Configs");
      Path var29 = var7;
      ClientConfigFile var22 = new ClientConfigFile(var29, var1);
      this.clientConfigFile = var22;
      Path var11 = var7;
      String var24 = var1 + ".json";
      Path var12 = var11.resolve(var24);
      LinkOption[] var26 = new LinkOption[0];
      if (!Files.exists(var12, var26)) {
         HachimiHelper2.setValue1848("Could not find config file: " + var1);
         return false;
      } else {
         Future var16 = this.executorService.submit(() -> this.clientConfigFile.load());
         return true;
      }
   }

   public void setValue57(String var1) {
      Path var11 = this.path.resolve("Macros");
      MacrosConfigFile var3 = new MacrosConfigFile(var11, var1);
      this.macrosConfigFile = var3;
      this.macrosConfigFile.save();
   }

   public boolean method58(String var1) {
      Path var7 = this.path.resolve("Macros");
      Path var26 = var7;
      MacrosConfigFile var21 = new MacrosConfigFile(var26, var1);
      this.macrosConfigFile = var21;
      Path var11 = var7;
      String var23 = var1 + ".json";
      Path var12 = var11.resolve(var23);
      LinkOption[] var25 = new LinkOption[0];
      if (!Files.exists(var12, var25)) {
         HachimiHelper2.setValue1848("Could not find config file: " + var1);
         return false;
      } else {
         this.macrosConfigFile.load();
         return true;
      }
   }

   public void execute59() {
      this.clickguiConfigFile.save();
   }

   public void execute60() {
      this.clickguiConfigFile.load();
   }

   public void execute61() {
      this.fontsConfigFile.save();
   }

   public void execute62() {
      this.fontsConfigFile.load();
   }

   public Set<ConfigFile> getSet63() {
      return this.set;
   }

   public void setValue64(ConfigFile var1) {
      boolean var5 = this.set.add(var1);
   }

   public void setValue65(ConfigFile var1) {
      boolean var5 = this.set.remove(var1);
   }

   public Path getPath66() {
      return this.path;
   }
}
