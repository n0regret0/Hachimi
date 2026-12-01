package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Concurrent;
import net.hachimi.client.impl.event.TextVisitFactoryVisitFormatted1Event2;
import net.hachimi.eventbus.annotation.EventListener;

public class Socials extends Concurrent {
   private static Socials socialsModule;
   Config<Boolean> config;
   Config<Boolean> config1;
   Config<Color> config2;

   public Socials() {
      super("Socials", "The client socials system", COMBATMISCEnum.CLIENT);
      Boolean var45 = true;
      BooleanConfig var24 = new BooleanConfig("Friends", "Allows friend system to function", var45);
      Config var17 = this.register(var24);
      this.config = var17;
      Boolean var49 = false;
      BooleanConfig var25 = new BooleanConfig("AddNotify", "Notifies players when you add them as a friend", var49, () -> this.config.getValue());
      Config var19 = this.register(var25);
      this.config1 = var19;
      Color var52 = new Color(-10027009);
      ColorConfig var26 = new ColorConfig("FriendsColor", "The color for friends in the client", var52, false, false, () -> this.config.getValue());
      Config var21 = this.register(var26);
      this.config2 = var21;
      socialsModule = this;
   }

   public static Socials getSocialsModule843() {
      return socialsModule;
   }

   @EventListener
   public void onTextVisitFactoryVisitFormatted1Event2(TextVisitFactoryVisitFormatted1Event2 var1) {
      int var4 = this.method76();
      var1.setValue83(var4);
   }

   public boolean isFlag86() {
      return this.config.getValue();
   }

   public boolean isFlag87() {
      return this.config1.getValue();
   }

   public Color getColor368() {
      return this.config2.getValue();
   }

   public int method76() {
      return this.getColor368().getRGB();
   }
}
