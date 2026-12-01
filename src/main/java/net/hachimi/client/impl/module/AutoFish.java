package net.hachimi.client.impl.module;

import net.hachimi.client.api.LeftClickInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class AutoFish extends Toggle {
   Config<Boolean> config1;
   Config<Integer> config2;
   Config<Float> config6;
   private boolean flag;
   private int intVal;
   private int intVal7;

   public AutoFish() {
      super("AutoFish", "Automatically casts and reels fishing rods", COMBATMISCEnum.PLAYER);
      Boolean var43 = true;
      BooleanConfig var22 = new BooleanConfig("OpenInventory", "Allows you to fish while in the inventory", var43);
      Config var15 = this.register(var22);
      this.config1 = var15;
      Integer var47 = 10;
      Integer var54 = 15;
      Integer var58 = 25;
      NumberConfig var23 = new NumberConfig<>("CastingDelay", "The delay between fishing rod casts", var47, var54, var58);
      Config var17 = this.register(var23);
      this.config2 = var17;
      Float var51 = 0.0F;
      Float var57 = 2.0F;
      Float var60 = 5.0F;
      NumberConfig var24 = new NumberConfig<>("MaxSoundDist", "The maximum distance from the splash sound", var51, var57, var60);
      Config var19 = this.register(var24);
      this.config6 = var19;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof PlaySoundS2CPacket var7) {
            Object var20 = var7.getSound().value();
            SoundEvent var3 = SoundEvents.ENTITY_FISHING_BOBBER_SPLASH;
            if (var20 == var3) {
               Item var24 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
               Item var39 = Items.FISHING_ROD;
               if (var24 == var39) {
                  FishingBobberEntity var57 = MINECRAFTCLIENT.player.fishHook;
                  if (var57 == null) {
                     return;
                  }

                  PlayerEntity var30 = var57.getPlayerOwner();
                  ClientPlayerEntity var41 = MINECRAFTCLIENT.player;
                  if (var30 != var41) {
                     return;
                  }

                  FishingBobberEntity var31 = var57;
                  double var43 = var7.getX();
                  double var53 = var7.getY();
                  double var55 = var7.getZ();
                  double var34 = var31.squaredDistanceTo(var43, var53, var55);
                  double var51 = this.config6.getValue().floatValue();
                  if (var34 <= var51) {
                     this.flag = true;
                     this.intVal = 4;
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var6 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var6 == var3) {
         label54: {
            label61: {
               if (MINECRAFTCLIENT.currentScreen != null && !(MINECRAFTCLIENT.currentScreen instanceof ChatScreen)) {
                  if (!this.config1.getValue()) {
                     break label61;
                  }

                  MinecraftClient var52 = MINECRAFTCLIENT;
                  ClientPlayerEntity var53 = var52.player;
                  ItemStack var54 = var53.getMainHandStack();
                  Item var55 = var54.getItem();
                  Item var60 = Items.FISHING_ROD;
                  if (var55 != var60) {
                     return;
                  }
               } else {
                  MinecraftClient var17 = MINECRAFTCLIENT;
                  ClientPlayerEntity var18 = var17.player;
                  ItemStack var19 = var18.getMainHandStack();
                  Item var20 = var19.getItem();
                  Item var41 = Items.FISHING_ROD;
                  if (var20 != var41) {
                     return;
                  }
               }

               label47: {
                  FishingBobberEntity var5 = MINECRAFTCLIENT.player.fishHook;
                  if (var5 != null) {
                     if (var5.getHookedEntity() == null) {
                        AutoFish var29 = this;
                        boolean var30 = var29.flag;
                        if (!var30) {
                           break label61;
                        }
                        break label47;
                     }

                     AutoFish var27 = this;
                     int var28 = var27.intVal7;
                     if (var28 <= 0) {
                        break label54;
                     }
                  } else {
                     AutoFish var56 = this;
                     int var57 = var56.intVal7;
                     if (var57 <= 0) {
                        break label54;
                     }
                  }

                  AutoFish var58 = this;
                  boolean var59 = var58.flag;
                  if (!var59) {
                     break label61;
                  }
               }

               if (this.intVal <= 0) {
                  ((LeftClickInterface)MINECRAFTCLIENT).rightClick();
                  this.flag = false;
                  return;
               }

               int var43 = this.intVal - 1;
               this.intVal = var43;
            }

            int var45 = this.intVal7 - 1;
            this.intVal7 = var45;
            return;
         }

         ((LeftClickInterface)MINECRAFTCLIENT).rightClick();
         int var51 = this.config2.getValue();
         this.intVal7 = var51;
      }
   }
}
