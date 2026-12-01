package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.TextVisitFactoryVisitFormattedEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class NameProtect extends Toggle {
   Config<String> config1;

   public NameProtect() {
      super("NameProtect", "Hides the player name in chat and tablist", COMBATMISCEnum.MISC);
      StringConfig var16 = new StringConfig("Placeholder", "The placeholder name for the player", "Player");
      Config var13 = this.register(var16);
      this.config1 = var13;
   }

   @EventListener
   public void onTextVisitFactoryVisitFormattedEvent(TextVisitFactoryVisitFormattedEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         String var6 = MINECRAFTCLIENT.getSession().getUsername();
         String var7 = var1.getString81();
         String var14 = var7;
         String var3 = var6;
         if (var14.contains(var3)) {
            var1.cancel();
            String var18 = var7;
            String var4 = var6;
            CharSequence var22 = this.config1.getValue();
            String var19 = var18.replace(var4, var22);
            var1.setValue55(var19);
         }
      }
   }
}
