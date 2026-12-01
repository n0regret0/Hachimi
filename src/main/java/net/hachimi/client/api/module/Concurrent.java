package net.hachimi.client.api.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.eventbus.EventBus;

public class Concurrent extends Module {
   public Concurrent(String var1, String var2, COMBATMISCEnum var3) {
      super(var1, var2, var3);
      EventBus.INSTANCE.subscribe(this);
   }

   @Override
   public boolean isFlag84() {
      return true;
   }
}
