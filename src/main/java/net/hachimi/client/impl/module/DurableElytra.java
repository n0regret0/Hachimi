package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;

public class DurableElytra extends Toggle {
   private static DurableElytra durableElytraModule;
   Config<Float> config1;
   private long longVal;
   private boolean flag;

   public static DurableElytra getDurableElytraModule1263() {
      return durableElytraModule;
   }

   public DurableElytra() {
      super("DurableElytra", "Prevents elytra durability loss while gliding via packet swap", COMBATMISCEnum.EXPLOITS);
      Float var31 = 0.0F;
      Float var33 = 3.0F;
      Float var34 = 20.0F;
      NumberConfig var22 = new NumberConfig<>("Delay", "Ticks between durability-reset swaps", var31, var33, var34);
      Config var16 = this.register(var22);
      this.config1 = var16;
      this.longVal = 0L;
      this.flag = false;
      durableElytraModule = this;
   }

   public boolean isFlag87() {
      boolean var5;
      if (this.isFlag84()) {
         if (this.flag) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         boolean var60;
         if (!MINECRAFTCLIENT.player.isOnGround()) {
            ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
            EquipmentSlot var3 = EquipmentSlot.CHEST;
            ItemStack var18 = var17.getEquippedStack(var3);
            Item var61 = Items.ELYTRA;
            if (var18.isOf(var61)
               && !MINECRAFTCLIENT.player.hasVehicle()
               && !MINECRAFTCLIENT.player.isClimbing()
               && !MINECRAFTCLIENT.player.isTouchingWater()
               && MINECRAFTCLIENT.player.isFallFlying()) {
               var60 = true;
            } else {
               var60 = false;
            }
         } else {
            var60 = false;
         }

         boolean var62 = var60;
         this.flag = var62;
         if (this.flag) {
            long var9 = (long)(this.config1.getValue() * 50.0F);
            long var43 = System.currentTimeMillis();
            long var69 = this.longVal;
            long var45 = var43 - var69;
            long var71 = var9;
            if (var45 >= var71) {
               int var11 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
               ClientPlayerInteractionManager var53 = MINECRAFTCLIENT.interactionManager;
               int var64 = var11;
               SlotActionType var6 = SlotActionType.SWAP;
               ClientPlayerEntity var80 = MINECRAFTCLIENT.player;
               var53.clickSlot(var64, 6, 7, var6, var80);
               ClientPlayerInteractionManager var55 = MINECRAFTCLIENT.interactionManager;
               int var65 = var11;
               SlotActionType var78 = SlotActionType.SWAP;
               ClientPlayerEntity var82 = MINECRAFTCLIENT.player;
               var55.clickSlot(var65, 6, 7, var78, var82);
               MINECRAFTCLIENT.player.startFallFlying();
               SingleplayerManager var58 = Managers.singleplayerManager;
               ClientPlayerEntity var77 = MINECRAFTCLIENT.player;
               Mode var79 = Mode.START_FALL_FLYING;
               ClientCommandC2SPacket var66 = new ClientCommandC2SPacket(var77, var79);
               var58.setValue612(var66);
               long var67 = System.currentTimeMillis();
               this.longVal = var67;
            }
         }
      }
   }
}
