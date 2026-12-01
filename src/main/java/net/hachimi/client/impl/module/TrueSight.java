package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.LivingEntityRendererRedirectRenderIsEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.entity.player.PlayerEntity;

public class TrueSight extends Toggle {
   Config<Boolean> config1;

   public TrueSight() {
      super("TrueSight", "Allows you to see invisible entities", COMBATMISCEnum.RENDER);
      Boolean var24 = true;
      BooleanConfig var15 = new BooleanConfig("OnlyPlayers", "Only reveal invisible players", var24);
      Config var12 = this.register(var15);
      this.config1 = var12;
   }

   @EventListener
   public void onLivingEntityRendererRedirectRenderIsEvent(LivingEntityRendererRedirectRenderIsEvent var1) {
      if (var1.getLivingEntity372().isInvisible()) {
         if (this.config1.getValue()) {
            if (var1.getLivingEntity372() instanceof PlayerEntity) {
               LivingEntityRendererRedirectRenderIsEvent var13 = var1;
               var13.cancel();
            }
         } else {
            LivingEntityRendererRedirectRenderIsEvent var14 = var1;
            var14.cancel();
         }
      }
   }
}
