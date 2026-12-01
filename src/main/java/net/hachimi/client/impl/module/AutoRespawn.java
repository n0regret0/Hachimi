package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.screen.DeathScreen;

public class AutoRespawn extends Toggle {
   Config<Boolean> config1;
   Config<String> config2;
   private boolean flag;

   public AutoRespawn() {
      super("AutoRespawn", "Respawns automatically after a death", COMBATMISCEnum.PLAYER);
      Boolean var33 = false;
      BooleanConfig var18 = new BooleanConfig("DeathMessage", "Send a message in chat after respawning", var33);
      Config var13 = this.register(var18);
      this.config1 = var13;
      StringConfig var19 = new StringConfig("Message", "Message to send in chat after respawn", "", () -> this.config1.getValue());
      Config var15 = this.register(var19);
      this.config2 = var15;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3 && this.flag && MINECRAFTCLIENT.player.isDead()) {
         MINECRAFTCLIENT.player.requestRespawn();
         this.flag = false;
         if (this.config1.getValue()) {
            String var4 = this.config2.getValue().trim();
            if (!var4.isEmpty()) {
               HachimiHelper2.setValue913(var4);
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2SetScreenEvent(MinecraftClient2SetScreenEvent var1) {
      if (var1.getScreen353() instanceof DeathScreen) {
         this.flag = true;
      }
   }
}
