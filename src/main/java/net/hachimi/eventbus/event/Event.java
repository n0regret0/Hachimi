package net.hachimi.eventbus.event;

import net.hachimi.eventbus.annotation.Cancelable;

public class Event {
   private final boolean cancelable = this.getClass().isAnnotationPresent(Cancelable.class);
   private boolean canceled;

   public boolean isCancelable() {
      return this.cancelable;
   }

   public boolean isCanceled() {
      return this.canceled;
   }

   public boolean isCancelled() {
      return this.canceled;
   }

   public void setCanceled(boolean var1) {
      if (this.isCancelable()) {
         this.canceled = var1;
      } else {
         throw new IllegalStateException("Cannot set event canceled");
      }
   }

   public void cancel() {
      this.setCanceled(true);
   }
}
