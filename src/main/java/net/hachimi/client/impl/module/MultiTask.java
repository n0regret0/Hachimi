package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2IsUsingItemEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class MultiTask extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;

   public MultiTask() {
      super("MultiTask", "Allows you to mine and use items simultaneously", COMBATMISCEnum.PLAYER);
      Boolean var33 = true;
      BooleanConfig var18 = new BooleanConfig("Break", "Allows you break when using", var33);
      Config var13 = this.register(var18);
      this.config1 = var13;
      Boolean var37 = false;
      BooleanConfig var19 = new BooleanConfig("Attack", "Allows you attack when using", var37);
      Config var15 = this.register(var19);
      this.config2 = var15;
   }

   @EventListener
   public void onMinecraftClient2IsUsingItemEvent(MinecraftClient2IsUsingItemEvent var1) {
      if (this.config1.getValue()) {
         var1.cancel();
      }
   }

   public boolean isFlag87() {
      return this.config1.getValue();
   }

   public boolean isFlag415() {
      return this.config2.getValue();
   }
}
