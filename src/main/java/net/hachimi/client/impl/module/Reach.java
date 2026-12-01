package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererUpdateTargetedEntity2Event;
import net.hachimi.client.impl.event.PlayerEntityGetBlockInteractionRangeEvent;
import net.hachimi.client.impl.event.PlayerEntityGetEntityInteractionRangEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class Reach extends Toggle {
   Config<Float> config1;
   Config<Float> config2;
   Config<Boolean> config6;

   public Reach() {
      super("Reach", "Extends player reach", COMBATMISCEnum.PLAYER);
      Float var43 = 4.0F;
      Float var53 = 4.5F;
      Float var58 = 6.0F;
      NumberConfig var22 = new NumberConfig<>("BlockReach", "The extended block reach distance", var43, var53, var58);
      Config var15 = this.register(var22);
      this.config1 = var15;
      Float var47 = 2.5F;
      Float var56 = 3.0F;
      Float var60 = 6.0F;
      NumberConfig var23 = new NumberConfig<>("EntityReach", "The extended entity reach distance", var47, var56, var60);
      Config var17 = this.register(var23);
      this.config2 = var17;
      Boolean var51 = false;
      BooleanConfig var24 = new BooleanConfig("NoHitbox", "Ignores hitboxes allowing player to interact through entities", var51);
      Config var19 = this.register(var24);
      this.config6 = var19;
   }

   @Override
   public String getModuleData() {
      return Float.toString(this.config2.getValue());
   }

   @EventListener
   public void onPlayerEntityGetEntityInteractionRangEvent(PlayerEntityGetEntityInteractionRangEvent var1) {
      var1.cancel();
      double var9 = this.config2.getValue().floatValue();
      var1.setValue359(var9);
   }

   @EventListener
   public void onPlayerEntityGetBlockInteractionRangeEvent(PlayerEntityGetBlockInteractionRangeEvent var1) {
      var1.cancel();
      double var9 = this.config1.getValue().floatValue();
      var1.setValue359(var9);
   }

   @EventListener
   public void onGameRendererUpdateTargetedEntity2Event(GameRendererUpdateTargetedEntity2Event var1) {
      boolean var7 = this.config6.getValue();
      var1.setCanceled(var7);
   }
}
