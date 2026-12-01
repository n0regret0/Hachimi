package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.block.CobwebBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.GameMode;

public class Helper107 implements Interface30 {
   public static boolean method566(PlayerEntity var0) {
      boolean var10;
      if (MINECRAFTCLIENT.interactionManager != null) {
         GameMode var6 = MINECRAFTCLIENT.interactionManager.getCurrentGameMode();
         GameMode var2 = GameMode.SURVIVAL;
         if (var6 != var2) {
            GameMode var9 = MINECRAFTCLIENT.interactionManager.getCurrentGameMode();
            GameMode var11 = GameMode.ADVENTURE;
            if (var9 == var11) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = true;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public static boolean method1143(PlayerEntity var0) {
      if (var0.isUsingItem()) {
         return true;
      }

      boolean var14;
      if (MINECRAFTCLIENT.options.useKey.isPressed()) {
         if (!method499(var0.getMainHandStack())) {
            if (method499(var0.getOffHandStack())) {
               var14 = true;
            } else {
               var14 = false;
            }
         } else {
            var14 = true;
         }
      } else {
         var14 = false;
      }

      return var14;
   }

   private static boolean method499(ItemStack var0) {
      boolean var8;
      if (!var0.isEmpty()) {
         ComponentMap var6 = var0.getItem().getComponents();
         ComponentType var2 = DataComponentTypes.FOOD;
         if (var6.contains(var2)) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public static float method137() {
      float var3 = MINECRAFTCLIENT.player.getHealth();
      float var6 = MINECRAFTCLIENT.player.getAbsorptionAmount();
      return var3 + var6;
   }

   public static int method1945(float var0, float var1) {
      EntityType var7 = MINECRAFTCLIENT.player.getType();
      TagKey var3 = EntityTypeTags.FALL_DAMAGE_IMMUNE;
      if (var7.isIn(var3)) {
         return 0;
      }

      ClientPlayerEntity var11 = MINECRAFTCLIENT.player;
      RegistryEntry var23 = StatusEffects.JUMP_BOOST;
      StatusEffectInstance var4 = var11.getStatusEffect(var23);
      float var22;
      if (var4 == null) {
         var22 = 0.0F;
      } else {
         var22 = var4.getAmplifier() + 1;
      }

      float var5 = var22;
      float var18 = var0 - 3.0F;
      float var26 = var5;
      return MathHelper.ceil((var18 - var26) * var1);
   }

   public static boolean method1195(Item var0) {
      ItemStack var3 = MINECRAFTCLIENT.player.getMainHandStack();
      ItemStack var20;
      if (!var3.isEmpty()) {
         if (var3.getItem() == var0) {
            return true;
         }

         MinecraftClient var11 = MINECRAFTCLIENT;
         ClientPlayerEntity var12 = var11.player;
         ItemStack var13 = var12.getOffHandStack();
         var20 = var13;
         ItemStack var14 = var20;
         boolean var15 = var14.isEmpty();
         if (var15) {
            return false;
         }
      } else {
         MinecraftClient var21 = MINECRAFTCLIENT;
         ClientPlayerEntity var22 = var21.player;
         ItemStack var23 = var22.getOffHandStack();
         var20 = var23;
         ItemStack var24 = var20;
         boolean var25 = var24.isEmpty();
         if (var25) {
            return false;
         }
      }

      boolean var18;
      if (var20.getItem() == var0) {
         var18 = true;
      } else {
         var18 = false;
      }

      return var18;
   }

   public static boolean isFlag84() {
      KeyBinding[] var2 = MINECRAFTCLIENT.options.hotbarKeys;
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         int var11 = var4;
         int var1 = var3;
         if (var11 >= var1) {
            return false;
         }

         KeyBinding[] var13 = var2;
         int var18 = var4;
         if (var13[var18].isPressed()) {
            return true;
         }

         var4++;
      }
   }

   public static boolean method1028(double var0) {
      for (BlockPos var6 : Helper97.method1911(MINECRAFTCLIENT.player.getBoundingBox().expand(var0))) {
         ClientWorld var19 = MINECRAFTCLIENT.world;
         BlockPos var26 = var6;
         if (var19.getBlockState(var26).getBlock() instanceof CobwebBlock) {
            return true;
         }
      }

      return false;
   }
}
