package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.PlayerListHudCollectPlayerEntriesEvent;
import net.hachimi.client.impl.event.PlayerListHudGetPlayerNameEvent;
import net.hachimi.client.impl.event.PlayerListHudRenderEvent;
import net.hachimi.client.impl.event.PlayerListHudRenderEvent2;
import net.hachimi.client.impl.event.PlayerListHudRenderEvent3;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.text.Text;

public class ExtraTab extends Toggle {
   Config<Integer> config1;
   Config<Integer> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;

   public ExtraTab() {
      super("ExtraTab", "Expands the tab list size to allow for more players", COMBATMISCEnum.MISC);
      Integer var52 = 80;
      Integer var66 = 200;
      Integer var72 = 1000;
      NumberConfig var25 = new NumberConfig<>("Size", "The number of players to show", var52, var66, var72);
      Config var16 = this.register(var25);
      this.config1 = var16;
      Integer var56 = 1;
      Integer var69 = 20;
      Integer var74 = 100;
      NumberConfig var26 = new NumberConfig<>("Columns", "The number columns to show.", var56, var69, var74);
      Config var18 = this.register(var26);
      this.config2 = var18;
      Boolean var60 = false;
      BooleanConfig var27 = new BooleanConfig("Self", "Highlights yourself in the tab list.", var60);
      Config var20 = this.register(var27);
      this.config6 = var20;
      Boolean var64 = true;
      BooleanConfig var28 = new BooleanConfig("Friends", "Highlights friends in the tab list.", var64);
      Config var22 = this.register(var28);
      this.config7 = var22;
   }

   @EventListener
   public void onPlayerListHudGetPlayerNameEvent(PlayerListHudGetPlayerNameEvent var1) {
      String[] var6 = var1.getText391().getString().split(" ");
      if (this.config6.getValue()) {
         String[] var7 = var6;
         int var8 = var7.length;
         int var9 = 0;

         while (true) {
            int var24 = var9;
            int var54 = var8;
            if (var24 >= var54) {
               ExtraTab var25 = this;
               Config var26 = var25.config7;
               Object var27 = var26.getValue();
               Boolean var28 = (Boolean)var27;
               boolean var29 = var28;
               if (!var29) {
                  return;
               }
               break;
            }

            String[] var45 = var7;
            int var64 = var9;
            String var65 = var45[var64];
            String var49 = this.method387(var65);
            String var68 = MINECRAFTCLIENT.getGameProfile().getName();
            if (var49.equals(var68)) {
               var1.cancel();
               Text var73 = Text.of("§s" + var1.getText391().getString());
               var1.setValue390(var73);
               return;
            }

            var9++;
         }
      } else {
         ExtraTab var77 = this;
         Config var78 = var77.config7;
         Object var79 = var78.getValue();
         Boolean var80 = (Boolean)var79;
         boolean var81 = var80;
         if (!var81) {
            return;
         }
      }

      if (Socials.getSocialsModule843().isFlag86()) {
         String[] var74 = var6;
         int var75 = var74.length;
         int var76 = 0;

         while (true) {
            int var36 = var76;
            int var55 = var75;
            if (var36 >= var55) {
               return;
            }

            String[] var37 = var74;
            int var56 = var76;
            String var57 = var37[var56];
            String var11 = this.method387(var57);
            MsgManager var41 = Managers.msgManager;
            String var58 = var11;
            if (var41.method56(var58)) {
               var1.cancel();
               Text var63 = Text.of("§g" + var1.getText391().getString());
               var1.setValue390(var63);
               break;
            }

            var76++;
         }
      }
   }

   @EventListener
   public void onPlayerListHudRenderEvent3(PlayerListHudRenderEvent3 var1) {
      String[] var7 = var1.getString81().split(" ");
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         int var18 = var9;
         int var24 = var8;
         if (var18 >= var24) {
            return;
         }

         String[] var19 = var7;
         int var25 = var9;
         String var26 = var19[var25];
         String var11 = this.method387(var26);
         var9++;
      }
   }

   @EventListener
   public void onPlayerListHudRenderEvent2(PlayerListHudRenderEvent2 var1) {
      String[] var7 = var1.getText391().getString().split(" ");
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         int var19 = var9;
         int var25 = var8;
         if (var19 >= var25) {
            return;
         }

         String[] var20 = var7;
         int var26 = var9;
         String var27 = var20[var26];
         String var11 = this.method387(var27);
         var9++;
      }
   }

   @EventListener
   public void onPlayerListHudCollectPlayerEntriesEvent(PlayerListHudCollectPlayerEntriesEvent var1) {
      var1.cancel();
      int var8 = this.config1.getValue();
      var1.setValue83(var8);
   }

   @EventListener
   public void onPlayerListHudRenderEvent(PlayerListHudRenderEvent var1) {
      var1.cancel();
      int var8 = this.config2.getValue();
      var1.setValue83(var8);
   }

   private String method387(String var1) {
      StringBuilder var2 = new StringBuilder();
      StringBuilder var3 = var2;
      boolean var4 = false;
      char[] var5 = var1.toCharArray();
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         int var15 = var7;
         int var26 = var6;
         if (var15 >= var26) {
            return var3.toString();
         }

         char[] var16 = var5;
         int var27 = var7;
         char var8 = var16[var27];
         if (var8 == 167) {
            var4 = true;
         } else if (var4) {
            var4 = false;
         } else {
            StringBuilder var21 = var3;
            char var29 = var8;
            StringBuilder var22 = var21.append(var29);
         }

         var7++;
      }
   }
}
