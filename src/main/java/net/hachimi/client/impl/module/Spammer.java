package net.hachimi.client.impl.module;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper90;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.command.CommandSource;

public class Spammer extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   private final List<String> list;
   private int intVal;
   private final Interface31 interface31;

   public Spammer() {
      super("Spammer", "Spams messages in the chat", COMBATMISCEnum.MISC);
      Float var47 = 0.0F;
      Float var57 = 1.5F;
      Float var60 = 10.0F;
      NumberConfig var26 = new NumberConfig<>("Delay", "The chat message delay", var47, var57, var60);
      Config var17 = this.register(var26);
      this.config1 = var17;
      Boolean var51 = false;
      BooleanConfig var27 = new BooleanConfig("Random", "Randomizes the spammed messages", var51);
      Config var19 = this.register(var27);
      this.config2 = var19;
      Boolean var55 = false;
      BooleanConfig var28 = new BooleanConfig("AntiKick", "Adds a random suffix to end of messages to prevent kicks", var55);
      Config var21 = this.register(var28);
      this.config6 = var21;
      ArrayList var22 = new ArrayList();
      this.list = var22;
      Helper98 var23 = new Helper98();
      this.interface31 = var23;
   }

   @Override
   public void execute54() {
      this.execute59();
      this.intVal = 0;
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.execute54();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3) {
         Interface31 var7 = this.interface31;
         Float var18 = this.config1.getValue() * 1000.0F;
         if (var7.method1912(var18)) {
            String var20 = this.getString89();
            this.setValue913(var20);
            this.interface31.execute1919();
         }
      }
   }

   // $VF: Removed empty exception range
   private void execute59() {
      File var5 = Hachimi.CONFIG.getPath66().resolve("spammer.txt").toFile();
      if (!var5.exists()) {
         this.setValue57("The spammer.txt file does not exist! Please create one to enable this module");
         this.execute53();
      } else {
         this.list.clear();

         try {
            String var21 = var5.getAbsolutePath();
            String[] var47 = new String[0];
            Path var22 = Path.of(var21, var47);
            Charset var48 = StandardCharsets.UTF_8;
            Iterator var6 = Files.readAllLines(var22, var48).iterator();

            while (var6.hasNext()) {
               String[] var9 = ((String)var6.next()).split(",");
               int var10 = var9.length;
               int var11 = 0;

               while (var11 < var10) {
                  String var12 = var9[var11];
                  List var40 = this.list;
                  String var54 = var12.trim();
                  boolean var41 = var40.add(var54);
                  var11++;
               }
            }
         } catch (IOException var63) {
         }
      }
   }

   private String getString89() {
      String var4 = "Hachimi victory!";
      if (this.list.isEmpty()) {
         return var4;
      }

      if (this.config2.getValue()) {
         List var34 = this.list;
         Random var57 = RANDOM;
         int var64 = this.list.size();
         int var58 = var57.nextInt(var64);
         String var65 = (String)var34.get(var58);
         if (var65 != null) {
            if (this.config6.getValue()) {
               String var43 = var65;
               String var60 = Helper90.method1290(2);
               var65 = var43 + " " + var60;
            }

            return var65;
         } else {
            return var4;
         }
      } else {
         List var16 = this.list;
         int var48 = this.intVal;
         String var5 = (String)var16.get(var48);
         int var50 = this.intVal + 1;
         this.intVal = var50;
         int var21 = this.intVal;
         int var53 = this.list.size();
         if (var21 >= var53) {
            this.intVal = 0;
         }

         if (var5 != null) {
            if (this.config6.getValue()) {
               String var29 = var5;
               String var56 = Helper90.method1290(2);
               var5 = var29 + " " + var56;
            }

            return var5;
         } else {
            return var4;
         }
      }
   }

   private void setValue913(String var1) {
      if (var1.charAt(0) == '/') {
         String var41 = var1.substring(1);
         ClientPlayNetworkHandler var13 = MINECRAFTCLIENT.player.networkHandler;
         String var32 = var41;
         boolean var14 = var13.sendCommand(var32);
      } else {
         String var34 = Managers.errorInHashManager2.getString81();
         if (var1.startsWith(var34)) {
            String var6 = var1.substring(1);
            MINECRAFTCLIENT.inGameHud.getChatHud().addToMessageHistory(var1);

            try {
               CommandDispatcher var23 = Managers.errorInHashManager2.getCommandDispatcher404();
               CommandDispatcher var38 = Managers.errorInHashManager2.getCommandDispatcher404();
               String var4 = var6;
               CommandSource var40 = Managers.errorInHashManager2.getCommandSource401();
               ParseResults var39 = var38.parse(var4, var40);
               int var24 = var23.execute(var39);
            } catch (Exception var42) {
            }
         } else {
            if (MINECRAFTCLIENT.isInSingleplayer()) {
               HachimiHelper2.setValue57(var1);
            } else {
               HachimiHelper2.setValue913(var1);
            }
         }
      }
   }
}
