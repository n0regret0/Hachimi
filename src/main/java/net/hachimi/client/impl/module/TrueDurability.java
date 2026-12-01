package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ItemStackInitItemEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class TrueDurability extends Toggle {
   public TrueDurability() {
      super("TrueDurability", "Displays the true durability of unbreakable items", COMBATMISCEnum.MISC);
   }

   @EventListener
   public void onItemStackInitItemEvent(ItemStackInitItemEvent var1) {
      int var4 = var1.method76();
      if (var1.method77() < 0) {
         var4 = var1.method77();
      }

      var1.cancel();
      int var3 = var4;
      var1.setValue83(var3);
   }
}
