package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.MAINHANDOFFHANDEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntitySwingHandEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;

public class Swing extends Toggle {
   private static Swing swingModule;
   Config<MAINHANDOFFHANDEnum> config1;
   private Hand hand;
   private Hand hand2;

   public Swing() {
      super("Swing", "Modifies the swinging hand", COMBATMISCEnum.PLAYER);
      MAINHANDOFFHANDEnum var24 = MAINHANDOFFHANDEnum.MAINHAND;
      MAINHANDOFFHANDEnum[] var25 = MAINHANDOFFHANDEnum.values();
      EnumConfig var16 = new EnumConfig<>("Hand", "The player swinging hand", var24, var25);
      Config var13 = this.register(var16);
      this.config1 = var13;
      swingModule = this;
   }

   public static Swing getSwingModule1608() {
      return swingModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         Hand var10 = MINECRAFTCLIENT.player.preferredHand;
         this.hand = var10;
         Object var7 = this.config1.getValue();
         MAINHANDOFFHANDEnum var11 = MAINHANDOFFHANDEnum.PACKET;
         if (var7 != var11) {
            MAINHANDOFFHANDEnum var15 = this.config1.getValue();
            this.setValue1610(var15);
         }
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var5 = MINECRAFTCLIENT.player;
         Hand var6 = this.hand;
         var5.preferredHand = var6;
      }
   }

   @EventListener
   public void onClientPlayerEntitySwingHandEvent(ClientPlayerEntitySwingHandEvent var1) {
      MAINHANDOFFHANDEnum var6 = this.config1.getValue();
      this.setValue1610(var6);
   }

   private void setValue1610(MAINHANDOFFHANDEnum var1) {
      this.hand2 = switch (var1) {
         case MAINHAND -> Hand.MAIN_HAND;
         case OFFHAND -> Hand.OFF_HAND;
         case SWAP -> {
            label35: {
               label34: {
                  if (MINECRAFTCLIENT.player.handSwinging) {
                     int var19 = MINECRAFTCLIENT.player.handSwingTicks;
                     int var33 = this.method76() / 2;
                     if (var19 < var33) {
                        if (MINECRAFTCLIENT.player.handSwingTicks >= 0) {
                           yield this.hand2;
                        }

                        Swing var38 = this;
                        Hand var39 = var38.hand2;
                        Hand var40 = Hand.MAIN_HAND;
                        if (var39 != var40) {
                           break label35;
                        }
                        break label34;
                     }
                  }

                  Swing var24 = this;
                  Hand var25 = var24.hand2;
                  Hand var34 = Hand.MAIN_HAND;
                  if (var25 != var34) {
                     break label35;
                  }
               }

               yield Hand.OFF_HAND;
            }

            yield Hand.MAIN_HAND;
         }
         case PACKET -> {
            MINECRAFTCLIENT.player.handSwingTicks = 0;
            MINECRAFTCLIENT.player.handSwinging = false;
            yield null;
         }
         default -> {
            Object var37 = null;
            Object var6 = null;
            MatchException var31 = new MatchException((String)var37, (Throwable)var6);
            throw var31;
         }
      };
      if (this.hand2 != null) {
         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         Hand var13 = this.hand2;
         var10.preferredHand = var13;
      }
   }

   public int method76() {
      if (StatusEffectUtil.hasHaste(MINECRAFTCLIENT.player)) {
         int var20 = StatusEffectUtil.getHasteAmplifier(MINECRAFTCLIENT.player);
         int var14 = 1 + var20;
         return 6 - var14;
      }

      ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
      RegistryEntry var15 = StatusEffects.MINING_FATIGUE;
      int var13;
      if (var10.hasStatusEffect(var15)) {
         ClientPlayerEntity var22 = MINECRAFTCLIENT.player;
         RegistryEntry var4 = StatusEffects.MINING_FATIGUE;
         int var24 = var22.getStatusEffect(var4).getAmplifier();
         int var18 = (1 + var24) * 2;
         var13 = 6 + var18;
      } else {
         var13 = 6;
      }

      return var13;
   }

   public Hand getHand380() {
      return this.hand2;
   }

   public Hand getHand1611() {
      return this.hand;
   }
}
