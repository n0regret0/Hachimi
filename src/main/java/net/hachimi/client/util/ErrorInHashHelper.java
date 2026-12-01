package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum2;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameMode;

public class ErrorInHashHelper implements Interface30 {
   private static final List<Entity> LIST;
   private static final String a = "Error in hash";

   public static <T extends Entity> void method1861(List<T> var0, Predicate<T> var1, Comparator<? super T> var2, int var3) {
      var0.clear();
      if (MINECRAFTCLIENT.world != null) {
         for (Entity var8 : MINECRAFTCLIENT.world.getEntities()) {
            if (var8 != null) {
               try {
                  Entity var9 = var8;
                  T var35 = (T)var9;
                  if (var1.test(var35)) {
                     boolean var31 = var0.add(var35);
                  }
               } catch (ClassCastException var39) {
               }
            }
         }

         var0.sort(var2);
         if (var0.size() > var3) {
            int var37 = var0.size();
            var0.subList(var3, var37).clear();
         }
      }
   }

   public static Entity method1862(Predicate<Entity> var0, LowestDistanceHighestDistanceEnum2 var1) {
      method1861(LIST, var0, var1, 1);
      Entity var10;
      if (LIST.isEmpty()) {
         var10 = null;
      } else {
         var10 = LIST.get(0);
      }

      return var10;
   }

   public static Entity method1863(Predicate<Entity> var0, Comparator<Entity> var1) {
      method1861(LIST, var0, var1, 1);
      Entity var10;
      if (LIST.isEmpty()) {
         var10 = null;
      } else {
         var10 = LIST.get(0);
      }

      return var10;
   }

   public static Predicate<Entity> method1864(double var0) {
      return var2 -> {
         if (var2 instanceof PlayerEntity var7) {
            if (MINECRAFTCLIENT.player == null) {
               return false;
            }

            ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
            if (var2 == var40) {
               return false;
            }

            Entity var42 = MINECRAFTCLIENT.cameraEntity;
            if (var2 == var42) {
               return false;
            }

            if (!var7.isDead()) {
               if (!var7.isAlive()) {
                  return false;
               }

               if (var7.isSpectator()) {
                  return false;
               }

               if (var7.isCreative()) {
                  return false;
               }

               MsgManager var25 = Managers.msgManager;
               String var45 = var7.getName().getString();
               if (var25.method56(var45)) {
                  return false;
               }

               boolean var33;
               if (MINECRAFTCLIENT.player.distanceTo(var2) <= var0) {
                  var33 = true;
               } else {
                  var33 = false;
               }

               return var33;
            } else {
               return false;
            }
         } else {
            return false;
         }
      };
   }

   public static <T extends Entity> void method1865(List<T> var0, Predicate<T> var1, Comparator<? super T> var2, int var3) {
      method1861(var0, var1, var2, var3);
   }

   public static GameMode method1866(PlayerEntity var0) {
      if (MINECRAFTCLIENT.getNetworkHandler() != null) {
         if (var0 == null) {
            return null;
         }

         ClientPlayNetworkHandler var7 = MINECRAFTCLIENT.getNetworkHandler();
         UUID var13 = var0.getUuid();
         PlayerListEntry var3 = var7.getPlayerListEntry(var13);
         GameMode var11;
         if (var3 != null) {
            var11 = var3.getGameMode();
         } else {
            var11 = null;
         }

         return var11;
      } else {
         return null;
      }
   }

   static {
      ArrayList var1 = new ArrayList();
      LIST = var1;
   }
}
