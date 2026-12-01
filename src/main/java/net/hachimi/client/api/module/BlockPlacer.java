package net.hachimi.client.api.module;

import java.util.Comparator;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;

public class BlockPlacer extends Rotation {
   protected Config<Boolean> config1;

   public BlockPlacer(String var1, String var2, COMBATMISCEnum var3) {
      super(var1, var2, var3);
      Boolean var21 = false;
      BooleanConfig var15 = new BooleanConfig("Multitask", "Allows actions while using items", var21);
      Config var14 = this.register(var15);
      this.config1 = var14;
   }

   public BlockPlacer(String var1, String var2, COMBATMISCEnum var3, int var4) {
      super(var1, var2, var3, var4);
      Boolean var23 = false;
      BooleanConfig var16 = new BooleanConfig("Multitask", "Allows actions while using items", var23);
      Config var15 = this.register(var16);
      this.config1 = var15;
   }

   public PlayerEntity method751(double var1) {
      Stream<AbstractClientPlayerEntity> var10 = MINECRAFTCLIENT.world.getPlayers().stream().filter(var0 -> {
         boolean var5;
         if (!(var0 instanceof ClientPlayerEntity)) {
            if (!var0.isSpectator()) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = false;
         }

         return var5;
      }).filter(var2 -> {
         double var10x = MINECRAFTCLIENT.player.squaredDistanceTo(var2);
         double var14 = var1 * var1;
         boolean var13;
         if (var10x <= var14) {
            var13 = true;
         } else {
            var13 = false;
         }

         return var13;
      }).filter(var0 -> {
         MsgManager var1x = Managers.msgManager;
         String var6 = var0.getName().getString();
         boolean var4;
         if (!var1x.method56(var6)) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      });
      Comparator<AbstractClientPlayerEntity> var19 = Comparator.comparingDouble(var0 -> MINECRAFTCLIENT.player.squaredDistanceTo(var0));
      Optional<AbstractClientPlayerEntity> var11 = var10.min(var19);
      AbstractClientPlayerEntity var20 = null;
      return var11.orElse(var20);
   }

   public PlayerEntity method752(Predicate<AbstractClientPlayerEntity> var1, double var2) {
      Stream<AbstractClientPlayerEntity> var12 = MINECRAFTCLIENT.world.getPlayers().stream().filter(var0 -> {
         boolean var5;
         if (!(var0 instanceof ClientPlayerEntity)) {
            if (!var0.isSpectator()) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = false;
         }

         return var5;
      }).filter(var1).filter(var2x -> {
         double var10 = MINECRAFTCLIENT.player.squaredDistanceTo(var2x);
         double var14 = var2 * var2;
         boolean var13x;
         if (var10 <= var14) {
            var13x = true;
         } else {
            var13x = false;
         }

         return var13x;
      }).filter(var0 -> {
         MsgManager var1x = Managers.msgManager;
         String var6 = var0.getName().getString();
         boolean var4;
         if (!var1x.method56(var6)) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      });
      Comparator<AbstractClientPlayerEntity> var22 = Comparator.comparingDouble(var0 -> MINECRAFTCLIENT.player.squaredDistanceTo(var0));
      Optional<AbstractClientPlayerEntity> var13 = var12.min(var22);
      AbstractClientPlayerEntity var23 = null;
      return var13.orElse(var23);
   }

   public boolean isFlag415() {
      return this.method753(false);
   }

   public boolean method753(boolean var1) {
      if (var1) {
         Hand var6 = MINECRAFTCLIENT.player.getActiveHand();
         Hand var3 = Hand.MAIN_HAND;
         if (var6 != var3) {
            return false;
         }

         MinecraftClient var10 = MINECRAFTCLIENT;
         ClientPlayerEntity var11 = var10.player;
         return var11.isUsingItem();
      } else {
         MinecraftClient var7 = MINECRAFTCLIENT;
         ClientPlayerEntity var8 = var7.player;
         return var8.isUsingItem();
      }
   }
}
