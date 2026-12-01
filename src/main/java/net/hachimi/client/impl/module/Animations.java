package net.hachimi.client.impl.module;

import java.util.ArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.HeldItemRendererApplyEatOrDrinkTransEvent;
import net.hachimi.client.impl.event.HeldItemRendererEquipProgressMainhanEvent;
import net.hachimi.client.impl.event.HeldItemRendererUpdateHeldItemsEvent;
import net.hachimi.client.impl.event.LimbAnimatorGetSpeedEvent;
import net.hachimi.client.impl.event.LivingEntityGetHandSwingDurationEvent;
import net.hachimi.client.impl.event.LivingEntityUpdateTrackedPositionAndEvent;
import net.hachimi.client.mixin.BundlePacketAccessor;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;

public class Animations extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Integer> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Float> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;

   public Animations() {
      super("Animations", "Allows you to modify vanilla animations", COMBATMISCEnum.RENDER);
      Boolean var98 = false;
      BooleanConfig var41 = new BooleanConfig("NoSwitchAnimation", "Removes the animation when switching items", var98);
      Config var22 = this.register(var41);
      this.config1 = var22;
      Boolean var102 = false;
      BooleanConfig var42 = new BooleanConfig("OldSwingAnimation", "Reverts to the 1.8 swinging animations", var102);
      Config var24 = this.register(var42);
      this.config2 = var24;
      Boolean var106 = false;
      BooleanConfig var43 = new BooleanConfig("SwingSpeed", "Allows you to modify your swing speed.", var106);
      Config var26 = this.register(var43);
      this.config6 = var26;
      Integer var110 = 1;
      Integer var135 = 6;
      Integer var146 = 20;
      NumberConfig var44 = new NumberConfig<>("SwingFactor", "The speed of your swing.", var110, var135, var146, () -> this.config6.getValue());
      Config var28 = this.register(var44);
      this.config7 = var28;
      Boolean var114 = true;
      BooleanConfig var45 = new BooleanConfig("SelfOnly", "Make the module only affect yourself", var114, () -> false);
      Config var30 = this.register(var45);
      this.config8 = var30;
      Boolean var118 = false;
      BooleanConfig var46 = new BooleanConfig("EatTransform", "Transforms the first person eating animation", var118);
      Config var32 = this.register(var46);
      this.config9 = var32;
      Float var122 = 0.0F;
      Float var141 = 1.0F;
      Float var148 = 1.0F;
      NumberConfig var47 = new NumberConfig<>(
         "EatTransform-Factor", "Factor for the first person eating animation", var122, var141, var148, () -> this.config9.getValue()
      );
      Config var34 = this.register(var47);
      this.config10 = var34;
      Boolean var126 = false;
      BooleanConfig var48 = new BooleanConfig("NoLimbSwing", "Allows you to cancel limb swing animations", var126);
      Config var36 = this.register(var48);
      this.config11 = var36;
      Boolean var130 = false;
      BooleanConfig var49 = new BooleanConfig("NoInterpolation", "Entities will be rendered at their server positions", var130, () -> this.config11.getValue());
      Config var38 = this.register(var49);
      this.config12 = var38;
   }

   @EventListener
   public void onHeldItemRendererUpdateHeldItemsEvent(HeldItemRendererUpdateHeldItemsEvent var1) {
      if (this.config1.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onLivingEntityGetHandSwingDurationEvent(LivingEntityGetHandSwingDurationEvent var1) {
      if (this.config6.getValue()) {
         var1.cancel();
         int var14 = this.config7.getValue();
         var1.setValue83(var14);
         boolean var19 = this.config8.getValue();
         var1.setValue85(var19);
      }
   }

   @EventListener
   public void onHeldItemRendererApplyEatOrDrinkTransEvent(HeldItemRendererApplyEatOrDrinkTransEvent var1) {
      if (this.config9.getValue()) {
         var1.cancel();
         float var13 = this.config10.getValue();
         var1.setValue358(var13);
      }
   }

   @EventListener
   public void onLimbAnimatorGetSpeedEvent(LimbAnimatorGetSpeedEvent var1) {
      if (this.config11.getValue()) {
         var1.cancel();
         var1.setValue358(0.0F);
      }
   }

   @EventListener
   public void onLivingEntityUpdateTrackedPositionAndEvent(LivingEntityUpdateTrackedPositionAndEvent var1) {
      if (this.config11.getValue() && this.config12.getValue()) {
         LivingEntity var16 = var1.getLivingEntity372();
         double var21 = var1.method138();
         double var27 = var1.method139();
         double var29 = var1.method140();
         var16.setPos(var21, var27, var29);
         LivingEntity var18 = var1.getLivingEntity372();
         float var24 = var1.method137();
         var18.setYaw(var24);
         LivingEntity var20 = var1.getLivingEntity372();
         float var26 = var1.method363();
         var20.setPitch(var26);
      }
   }

   @EventListener
   public void onHeldItemRendererEquipProgressMainhanEvent(HeldItemRendererEquipProgressMainhanEvent var1) {
      if (this.config2.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof BundleS2CPacket var4) {
            ArrayList var35 = new ArrayList();
            ArrayList var73 = var35;

            for (Packet var8 : var4.getPackets()) {
               if (var8 instanceof EntityAnimationS2CPacket var9) {
                  if (this.config2.getValue()) {
                     int var56 = var9.getEntityId();
                     int var69 = MINECRAFTCLIENT.player.getId();
                     if (var56 == var69 && (var9.getAnimationId() == 0 || var9.getAnimationId() == 3)) {
                        continue;
                     }
                  }

                  ArrayList var61 = var73;
                  Packet var71 = var8;
                  boolean var62 = var61.add(var71);
               } else {
                  ArrayList var75 = var73;
                  Packet var77 = var8;
                  boolean var76 = var75.add(var77);
               }
            }

            BundlePacketAccessor var42 = (BundlePacketAccessor)(Object)var4;
            ArrayList var66 = var73;
            var42.setIterable(var66);
         } else if (var1.getPacket417() instanceof EntityAnimationS2CPacket var5 && this.config2.getValue()) {
            int var27 = var5.getEntityId();
            int var64 = MINECRAFTCLIENT.player.getId();
            if (var27 == var64) {
               if (var5.getAnimationId() != 0) {
                  if (var5.getAnimationId() == 3) {
                     ClientConnectionChannelRead0Event var32 = var1;
                     var32.cancel();
                  }
               } else {
                  ClientConnectionChannelRead0Event var74 = var1;
                  var74.cancel();
               }
            }
         }
      }
   }
}
