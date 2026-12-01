package net.hachimi.client.impl.module;

import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.AbstractHorseEntityIsSaddledEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityGetMountJumpStrengEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.MobEntityIsAiDisabledEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.LlamaEntity;

public class EntityControl extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;

   public EntityControl() {
      super("EntityControl", "Allows you to steer entities without a saddle", COMBATMISCEnum.MOVEMENT);
      Float var34 = 0.1F;
      Float var40 = 0.7F;
      Float var42 = 2.0F;
      NumberConfig var19 = new NumberConfig<>("JumpStrength", "The fixed jump strength of the mounted entity", var34, var40, var42);
      Config var14 = this.register(var19);
      this.config1 = var14;
      Boolean var38 = false;
      BooleanConfig var20 = new BooleanConfig("NoPigAI", "Prevents the pig movement when controlling pigs", var38);
      Config var16 = this.register(var20);
      this.config2 = var16;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      Entity var4 = MINECRAFTCLIENT.player.getVehicle();
      if (var4 != null) {
         Entity var9 = var4;
         float var16 = MINECRAFTCLIENT.player.getYaw();
         var9.setYaw(var16);
         if (var4 instanceof LlamaEntity var14) {
            float var19 = MINECRAFTCLIENT.player.getYaw();
            var14.headYaw = var19;
         }
      }
   }

   @EventListener
   public void onAbstractHorseEntityIsSaddledEvent(AbstractHorseEntityIsSaddledEvent var1) {
      var1.cancel();
   }

   @EventListener
   public void onClientPlayerEntityGetMountJumpStrengEvent(ClientPlayerEntityGetMountJumpStrengEvent var1) {
      var1.cancel();
      float var8 = this.config1.getValue();
      var1.setValue358(var8);
   }

   @EventListener
   public void onMobEntityIsAiDisabledEvent(MobEntityIsAiDisabledEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config2.getValue()) {
            List var12 = var1.getPigEntity382().getPassengerList();
            ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
            if (var12.contains(var15)) {
               var1.cancel();
            }
         }
      }
   }
}
