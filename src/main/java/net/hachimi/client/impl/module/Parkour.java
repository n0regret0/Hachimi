package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Box;

public class Parkour extends Toggle {
   private boolean flag;

   public Parkour() {
      super("Parkour", "Automatically jumps at the edge of blocks", COMBATMISCEnum.MOVEMENT);
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      if (this.flag) {
         this.flag = false;
         MINECRAFTCLIENT.options.jumpKey.setPressed(false);
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player.isOnGround() && !MINECRAFTCLIENT.player.isSneaking()) {
         ClientWorld var16 = MINECRAFTCLIENT.world;
         Box var31 = MINECRAFTCLIENT.player.getBoundingBox().offset(0.0, -0.5, 0.0).expand(-0.001, 0.0, -0.001);
         if (var16.isSpaceEmpty(var31)) {
            MINECRAFTCLIENT.options.jumpKey.setPressed(true);
            this.flag = true;
            return;
         }
      }

      if (this.flag) {
         this.flag = false;
         MINECRAFTCLIENT.options.jumpKey.setPressed(false);
      }
   }
}
