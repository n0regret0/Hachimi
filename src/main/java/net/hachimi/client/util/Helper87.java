package net.hachimi.client.util;

import java.util.List;
import net.hachimi.client.mixin.LivingEntityAccessor;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.particle.EntityEffectParticleEffect;
import net.minecraft.particle.ParticleEffect;

public class Helper87 {
   private static final int INTVAL = 2;

   private Helper87() {
   }

   public static boolean method1870(LivingEntity var0, int var1) {
      List var4 = method1871(var0);
      int var5 = 0;

      while (true) {
         int var10 = var5;
         int var22 = var4.size();
         if (var10 >= var22) {
            return false;
         }

         List var12 = var4;
         int var23 = var5;
         Object var6 = var12.get(var23);
         if (var6 instanceof EntityEffectParticleEffect) {
            if (method1872(method1873((EntityEffectParticleEffect)var6), var1)) {
               return true;
            }

            var5++;
         } else {
            var5++;
         }
      }
   }

   private static List<ParticleEffect> method1871(LivingEntity var0) {
      DataTracker var3 = var0.getDataTracker();
      TrackedData<List<ParticleEffect>> var2 = LivingEntityAccessor.hachimi$getDataEffectParticles();
      return var3.get(var2);
   }

   private static boolean method1872(int var0, int var1) {
      int var4 = method1874(var0);
      int var16 = method1874(var1);
      if (Math.abs(var4 - var16) <= 2) {
         int var8 = method1875(var0);
         int var19 = method1875(var1);
         if (Math.abs(var8 - var19) > 2) {
            return false;
         }

         int var12 = method1876(var0);
         int var22 = method1876(var1);
         if (Math.abs(var12 - var22) <= 2) {
            return true;
         }
      }

      return false;
   }

   private static int method1873(EntityEffectParticleEffect var0) {
      int var8 = (Math.round(var0.getRed() * 255.0F) & 0xFF) << 16;
      int var18 = (Math.round(var0.getGreen() * 255.0F) & 0xFF) << 8;
      int var9 = var8 | var18;
      int var23 = Math.round(var0.getBlue() * 255.0F) & 0xFF;
      return var9 | var23;
   }

   private static int method1874(int var0) {
      return var0 >> 16 & 0xFF;
   }

   private static int method1875(int var0) {
      return var0 >> 8 & 0xFF;
   }

   private static int method1876(int var0) {
      return var0 & 0xFF;
   }
}
