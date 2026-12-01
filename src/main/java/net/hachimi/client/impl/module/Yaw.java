package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.EntityChangeLookDirectionEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.util.math.MathHelper;

public class Yaw extends Toggle {
   Config<Boolean> config1;

   public Yaw() {
      super("Yaw", "Locks player yaw to a cardinal axis", COMBATMISCEnum.MOVEMENT);
      Boolean var24 = false;
      BooleanConfig var15 = new BooleanConfig("Lock", "Locks the yaw in cardinal direction", var24);
      Config var12 = this.register(var15);
      this.config1 = var12;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var7 == var3) {
         float var4 = Math.round(MINECRAFTCLIENT.player.getYaw() / 45.0F) * 45.0F;
         Entity var5 = MINECRAFTCLIENT.player.getVehicle();
         if (var5 != null) {
            Entity var23 = var5;
            float var33 = var4;
            var23.setYaw(var33);
            if (var5 instanceof LlamaEntity var28) {
               float var34 = var4;
               var28.setHeadYaw(var34);
            }

            return;
         }

         ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
         float var31 = var4;
         var20.setYaw(var31);
         ClientPlayerEntity var22 = MINECRAFTCLIENT.player;
         float var32 = var4;
         var22.setHeadYaw(var32);
      }
   }

   @EventListener
   public void onEntityChangeLookDirectionEvent(EntityChangeLookDirectionEvent var1) {
      if (this.config1.getValue()) {
         var1.cancel();
         float var6 = (float)var1.method139() * 0.15F;
         ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
         float var21 = MINECRAFTCLIENT.player.getPitch();
         float var4 = var6;
         float var23 = MathHelper.clamp(var21 + var4, -90.0F, 90.0F);
         var18.setPitch(var23);
      }
   }
}
