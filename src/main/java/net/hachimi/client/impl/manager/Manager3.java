package net.hachimi.client.impl.manager;

import net.hachimi.client.impl.event.GameRendererRenderWorld2Event;
import net.hachimi.client.impl.event.MinecraftClient2OnInitFinishedEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiclientHelper2;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.Event;

public class Manager3 {
   public Manager3() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onMinecraftClient2OnInitFinishedEvent(MinecraftClient2OnInitFinishedEvent var1) {
      HachimiclientHelper2.execute1789();
   }

   @EventListener
   public void onGameRendererRenderWorld2Event(GameRendererRenderWorld2Event var1) {
      Managers.shaderTargetManager.execute51();
   }

   public void setValue517(Event var1) {
      boolean var4 = EventBus.INSTANCE.dispatch(var1);
   }
}
