package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerAttackEvent;
import net.hachimi.client.mixin.ClientPlayerInteractionManagerAccessor;
import net.hachimi.client.util.Helper103;
import net.hachimi.client.util.Helper107;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;

public class AutoTool extends Toggle {
   public static AutoTool autoToolModule;
   Config<Boolean> config1;
   private int intVal;

   public AutoTool() {
      super("AutoTool", "Automatically switches to a tool before mining", COMBATMISCEnum.PLAYER);
      Boolean var27 = false;
      BooleanConfig var18 = new BooleanConfig("SwapBack", "Swaps back to your previously held item after mining", var27);
      Config var14 = this.register(var18);
      this.config1 = var14;
      this.intVal = -1;
      autoToolModule = this;
   }

   public static AutoTool getAutoToolModule1487() {
      return autoToolModule;
   }

   public static int method1488(BlockState var0) {
      int var3 = method1489(var0);
      int var9;
      if (var3 != -1) {
         var9 = var3;
      } else {
         var9 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
      }

      return var9;
   }

   public static int method1489(BlockState var0) {
      if (MINECRAFTCLIENT.player == null) {
         return -1;
      }

      float var3 = 1.0E-45F;
      int var4 = -1;

      for (int var5 = 0; var5 < 9; var5++) {
         PlayerInventory var17 = MINECRAFTCLIENT.player.getInventory();
         int var36 = var5;
         ItemStack var6 = var17.getStack(var36);
         if (!var6.isEmpty()) {
            ItemStack var21 = var6;
            RegistryKey var37 = Enchantments.EFFICIENCY;
            int var7 = Helper103.method1935(var21, var37);
            float var8 = var6.getMiningSpeedMultiplier(var0);
            float var26 = var7;
            float var39 = var8;
            float var27 = var26 + var39;
            float var40 = var3;
            if (var27 > var40 && var8 > 1.0F) {
               float var32 = var7;
               float var42 = var8;
               var3 = var32 + var42;
               var4 = var5;
            }
         }
      }

      return var4;
   }

   @EventListener
   public void onClientPlayerInteractionManagerAttackEvent(ClientPlayerInteractionManagerAttackEvent var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player != null) {
            ClientWorld var9 = MINECRAFTCLIENT.world;
            BlockPos var16 = var1.getBlockPos406();
            int var4 = method1488(var9.getBlockState(var16));
            if (var4 != -1) {
               PlayerInventory var15 = MINECRAFTCLIENT.player.getInventory();
               int var18 = var4;
               var15.selectedSlot = var18;
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.interactionManager != null) {
         if (Helper107.method566(MINECRAFTCLIENT.player)) {
            BlockPos var4 = ((ClientPlayerInteractionManagerAccessor)(Object)MINECRAFTCLIENT.interactionManager).hookGetCurrentBreakingPos();
            if (var4 != null) {
               ClientWorld var19 = MINECRAFTCLIENT.world;
               BlockPos var3 = var4;
               int var5 = method1489(var19.getBlockState(var3));
               int var6 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
               if (var5 != -1) {
                  int var27 = var5;
                  int var44 = var6;
                  if (var27 != var44) {
                     int var45 = var6;
                     this.intVal = var45;
                     PlayerInventory var31 = MINECRAFTCLIENT.player.getInventory();
                     int var46 = var5;
                     var31.selectedSlot = var46;
                  }
               }
            } else if (this.config1.getValue() && this.intVal != -1) {
               PlayerInventory var41 = MINECRAFTCLIENT.player.getInventory();
               int var49 = this.intVal;
               var41.selectedSlot = var49;
               this.intVal = -1;
            }
         }
      }
   }

   public int method1491(BlockPos var1) {
      BlockState var7 = MINECRAFTCLIENT.world.getBlockState(var1);
      return this.method1492(var7);
   }

   public int method1492(BlockState var1) {
      return method1488(var1);
   }
}
