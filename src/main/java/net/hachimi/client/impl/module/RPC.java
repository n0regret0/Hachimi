package net.hachimi.client.impl.module;

import meteordevelopment.discordipc.DiscordIPC;
import meteordevelopment.discordipc.RichPresence;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2OnInitFinishedEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.HachimiManager;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;

public class RPC extends Toggle implements Interface30 {
   private static RPC rPCModule;
   private static final long LONGVAL = 156060252846542424L;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Integer> config6;
   private final RichPresence richPresence;
   private int intVal;

   public RPC() {
      super("RPC", "Displays Hachimi as your Discord activity.", COMBATMISCEnum.CLIENT);
      Boolean var48 = false;
      BooleanConfig var27 = new BooleanConfig("Show Server", "Shows the server IP in Rich Presence", var48);
      Config var18 = this.register(var27);
      this.config1 = var18;
      Boolean var52 = true;
      BooleanConfig var28 = new BooleanConfig("ShowUID", "Show your UID in Discord Rich Presence", var52);
      Config var20 = this.register(var28);
      this.config2 = var20;
      Integer var56 = 20;
      Integer var60 = 60;
      Integer var61 = 100;
      NumberConfig var29 = new NumberConfig<>("Delay", "Delay between RPC updates (ticks)", var56, var60, var61);
      Config var22 = this.register(var29);
      this.config6 = var22;
      RichPresence var23 = new RichPresence();
      this.richPresence = var23;
      this.intVal = 0;
      rPCModule = this;
   }

   public static RPC getRPCModule831() {
      return rPCModule;
   }

   @Override
   protected void execute54() {
      Object var5 = null;
      boolean var9 = DiscordIPC.start(156060252846542424L, (Runnable)var5);
      RichPresence var11 = this.richPresence;
      long var14 = System.currentTimeMillis() / 1000L;
      var11.setStart(var14);
      this.richPresence.setLargeImage("\"release\"", "(\"release\"-null)");
   }

   @Override
   protected void onDisable() {
      DiscordIPC.stop();
   }

   @EventListener
   public void onMinecraftClient2OnInitFinishedEvent(MinecraftClient2OnInitFinishedEvent var1) {
      if (this.isFlag84()) {
         this.execute54();
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         int var10 = this.intVal;
         int var16 = var10 - 1;
         this.intVal = var16;
         if (var10 <= 0) {
            this.execute59();
            DiscordIPC.setActivity(this.richPresence);
            int var15 = this.config6.getValue();
            this.intVal = var15;
         }
      }
   }

   private void execute59() {
      String var5 = "(\"release\"-null) b1.4.5";
      if (MINECRAFTCLIENT == null) {
         this.richPresence.setDetails("Starting game...");
         RichPresence var11 = this.richPresence;
         String var46 = var5;
         var11.setState(var46);
      } else if (MINECRAFTCLIENT.currentScreen instanceof TitleScreen || MINECRAFTCLIENT.currentScreen instanceof MultiplayerScreen) {
         RPC var71 = this;
         RichPresence var72 = var71.richPresence;
         String var75 = "In Menus";
         var72.setDetails(var75);
         RPC var73 = this;
         RichPresence var74 = var73.richPresence;
         String var76 = var5;
         var74.setState(var76);
      } else if (MINECRAFTCLIENT.currentScreen instanceof SelectWorldScreen) {
         RPC var40 = this;
         RichPresence var41 = var40.richPresence;
         String var65 = "In Menus";
         var41.setDetails(var65);
         RPC var42 = this;
         RichPresence var43 = var42.richPresence;
         String var66 = var5;
         var43.setState(var66);
      } else {
         if (MINECRAFTCLIENT.isInSingleplayer()) {
            this.richPresence.setDetails("Playing Singleplayer");
         } else if (MINECRAFTCLIENT.getCurrentServerEntry() != null) {
            RichPresence var37 = this.richPresence;
            String var60;
            if (this.config1.getValue()) {
               var60 = "Playing " + MINECRAFTCLIENT.getCurrentServerEntry().address;
            } else {
               var60 = "Playing Multiplayer";
            }

            var37.setDetails(var60);
         } else {
            this.richPresence.setDetails("Idling");
         }

         if (this.config2.getValue()) {
            RichPresence var33 = this.richPresence;
            String var50 = var5;
            int var70 = this.method76();
            String var51 = var50 + "  •  UID " + var70;
            var33.setState(var51);
         } else {
            RichPresence var31 = this.richPresence;
            String var49 = var5;
            var31.setState(var49);
         }
      }
   }

   private int method76() {
      if (MINECRAFTCLIENT.getSession() == null) {
         return 0;
      }

      String var4 = MINECRAFTCLIENT.getSession().getUsername();
      String var20 = var4;
      if ("haodzzzzzzz".equalsIgnoreCase(var20)) {
         return 2;
      }

      String var22 = var4;
      if ("ChuotonTopasia".equalsIgnoreCase(var22)) {
         return 1;
      }

      HachimiManager var15 = HachimiManager.getHachimiManager547();
      String var23 = var4;
      return var15.method71(var23);
   }
}
