package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ShulkerBoxSlotCanInsertEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class ShulkerInsert extends Toggle {
   public ShulkerInsert() {
      super("ShulkerInsert", "Allows any item to be inserted into shulker boxes", COMBATMISCEnum.MISC);
   }

   @EventListener
   public void onShulkerBoxSlotCanInsertEvent(ShulkerBoxSlotCanInsertEvent var1) {
      var1.cancel();
   }
}
