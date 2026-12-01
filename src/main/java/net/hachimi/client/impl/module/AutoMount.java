package net.hachimi.client.impl.module;

import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.SkeletonHorseEntity;
import net.minecraft.entity.passive.DonkeyEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.passive.MuleEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class AutoMount extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;

   public AutoMount() {
      super("AutoMount", "Mounts nearby entities", COMBATMISCEnum.PLAYER);
      Float var70 = 0.1F;
      Float var92 = 4.0F;
      Float var98 = 6.0F;
      NumberConfig var31 = new NumberConfig<>("Range", "The range to mount entities", var70, var92, var98);
      Config var18 = this.register(var31);
      this.config1 = var18;
      Boolean var74 = false;
      BooleanConfig var32 = new BooleanConfig("ForceMount", "Forces the mounting without packets", var74);
      Config var20 = this.register(var32);
      this.config2 = var20;
      Boolean var78 = true;
      BooleanConfig var33 = new BooleanConfig("Horse", "Mounts horses", var78);
      Config var22 = this.register(var33);
      this.config6 = var22;
      Boolean var82 = true;
      BooleanConfig var34 = new BooleanConfig("Donkey", "Mounts donkeys", var82);
      Config var24 = this.register(var34);
      this.config7 = var24;
      Boolean var86 = true;
      BooleanConfig var35 = new BooleanConfig("Mule", "Mounts mules", var86);
      Config var26 = this.register(var35);
      this.config8 = var26;
      Boolean var90 = false;
      BooleanConfig var36 = new BooleanConfig("Llama", "Mounts llamas", var90);
      Config var28 = this.register(var36);
      this.config9 = var28;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (!MINECRAFTCLIENT.player.isRiding()) {
         for (Entity var7 : MINECRAFTCLIENT.world.getEntities()) {
            Vec3d var23 = MINECRAFTCLIENT.player.getEyePos();
            Vec3d var34 = var7.getPos();
            double var26 = var23.distanceTo(var34);
            double var42 = this.config1.getValue().floatValue();
            if (!(var26 > var42)) {
               Entity var35 = var7;
               if (this.method576(var35)) {
                  ClientPlayerInteractionManager var32 = MINECRAFTCLIENT.interactionManager;
                  ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
                  Entity var44 = var7;
                  Hand var5 = Hand.MAIN_HAND;
                  ActionResult var33 = var32.interactEntity(var37, var44, var5);
                  return;
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof EntityInterface var4 && this.config2.getValue()) {
         INTERACTATTACKEnum var17 = var4.getType();
         INTERACTATTACKEnum var3 = INTERACTATTACKEnum.INTERACT_AT;
         if (var17 == var3) {
            Entity var22 = var4.getEntity();
            if (this.method576(var22)) {
               var1.cancel();
            }
         }
      }
   }

   private boolean method576(Entity var1) {
      label87: {
         label58: {
            label66: {
               if (this.config6.getValue()) {
                  if (var1 instanceof HorseEntity) {
                     if (!((HorseEntity)var1).isBaby()) {
                        return true;
                     }

                     Entity var15 = var1;
                     boolean var16 = var15 instanceof SkeletonHorseEntity;
                     if (var16) {
                        return true;
                     }
                  } else {
                     Entity var43 = var1;
                     boolean var44 = var43 instanceof SkeletonHorseEntity;
                     if (var44) {
                        return true;
                     }
                  }

                  AutoMount var17 = this;
                  Config var18 = var17.config7;
                  Object var19 = var18.getValue();
                  Boolean var20 = (Boolean)var19;
                  boolean var21 = var20;
                  if (!var21) {
                     break label66;
                  }
               } else {
                  AutoMount var45 = this;
                  Config var46 = var45.config7;
                  Object var47 = var46.getValue();
                  Boolean var48 = (Boolean)var47;
                  boolean var49 = var48;
                  if (!var49) {
                     break label66;
                  }
               }

               if (var1 instanceof DonkeyEntity) {
                  return true;
               }

               AutoMount var24 = this;
               Config var25 = var24.config8;
               Object var26 = var25.getValue();
               Boolean var27 = (Boolean)var26;
               boolean var28 = var27;
               if (!var28) {
                  break label87;
               }
               break label58;
            }

            AutoMount var50 = this;
            Config var51 = var50.config8;
            Object var52 = var51.getValue();
            Boolean var53 = (Boolean)var52;
            boolean var54 = var53;
            if (!var54) {
               break label87;
            }
         }

         if (var1 instanceof MuleEntity) {
            return true;
         }

         AutoMount var31 = this;
         Config var32 = var31.config9;
         Object var33 = var32.getValue();
         Boolean var34 = (Boolean)var33;
         boolean var35 = var34;
         if (!var35) {
            return false;
         }

         return var1 instanceof LlamaEntity && !((LlamaEntity)var1).isBaby();
      }

      AutoMount var55 = this;
      Config var56 = var55.config9;
      Object var57 = var56.getValue();
      Boolean var58 = (Boolean)var57;
      boolean var59 = var58;
      return !var59 ? false : var1 instanceof LlamaEntity && !((LlamaEntity)var1).isBaby();
   }
}
