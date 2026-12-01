package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;

public class AutoReconnect extends Toggle {
   Config<Integer> config1;

   public AutoReconnect() {
      super("AutoReconnect", "Automatically reconnects to a server immediately after disconnecting", COMBATMISCEnum.MISC);
      Integer var25 = 0;
      Integer var27 = 5;
      Integer var28 = 100;
      NumberConfig var16 = new NumberConfig<>("Delay", "The delay between reconnects to a server", var25, var27, var28);
      Config var13 = this.register(var16);
      this.config1 = var13;
   }

   public int method76() {
      return this.config1.getValue();
   }
}
