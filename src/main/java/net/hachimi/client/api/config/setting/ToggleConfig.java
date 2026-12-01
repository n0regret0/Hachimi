package net.hachimi.client.api.config.setting;

import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.util.RegisterHelper;
import net.hachimi.eventbus.EventBus;

public class ToggleConfig extends BooleanConfig {
   public ToggleConfig(String var1, String var2, Boolean var3) {
      super(var1, var2, var3);
   }

   @Override
   public void setValue(Boolean var1) {
      super.setValue(var1);
      if (this.getContainer() instanceof Toggle var5) {
         Animation var15 = var5.getAnimation99();
         boolean var21 = var1;
         var15.setValue2027(var21);
         if (var1) {
            EventBus var19 = EventBus.INSTANCE;
            Toggle var23 = var5;
            var19.subscribe(var23);
         } else {
            EventBus var18 = EventBus.INSTANCE;
            Toggle var22 = var5;
            var18.unsubscribe(var22);
         }
      }
   }

   public void enable() {
      RegisterHelper var2 = this.getContainer();
      if (var2 instanceof Toggle) {
         ((Toggle)var2).execute52();
      }
   }

   public void disable() {
      RegisterHelper var2 = this.getContainer();
      if (var2 instanceof Toggle) {
         ((Toggle)var2).execute53();
      }
   }
}
