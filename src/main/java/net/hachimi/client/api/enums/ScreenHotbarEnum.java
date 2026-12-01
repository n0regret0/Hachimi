package net.hachimi.client.api.enums;


import net.hachimi.client.impl.module.AntiCheat;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.init.Managers;

public enum ScreenHotbarEnum implements Interface30 {
   Screen {
      @Override
      public boolean swapTo(int var1, int var2) {
         ClientPlayerInteractionManager var9 = MINECRAFTCLIENT.interactionManager;
         int var13 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
         SlotActionType var7 = SlotActionType.SWAP;
         ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
         var9.clickSlot(var13, var1, var2, var7, var14);
         return true;
      }

      @Override
      public void swapBack(int var1, int var2) {
         ClientPlayerInteractionManager var9 = MINECRAFTCLIENT.interactionManager;
         int var12 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
         SlotActionType var7 = SlotActionType.SWAP;
         ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
         var9.clickSlot(var12, var1, var2, var7, var13);
      }
   },
   Hotbar {
      @Override
      public boolean swapTo(int var1, int var2) {
         Managers.manager6.setValue83(var1);
         return true;
      }

      @Override
      public void swapBack(int var1, int var2) {
         Managers.manager6.setValue83(var2);
      }
   },
   Pick {
      @Override
      public boolean swapTo(int var1, int var2) {
         if (var1 < 9) {
            Managers.manager6.setValue83(var1);
         } else if (AntiCheat.getAntiCheatModule756() != null && AntiCheat.getAntiCheatModule756().isFlag86()) {
            ClientPlayNetworkHandler var13 = MINECRAFTCLIENT.getNetworkHandler();
            PickFromInventoryC2SPacket var16 = new PickFromInventoryC2SPacket(var1);
            var13.sendPacket(var16);
         } else {
            ScreenHotbarEnum.swapInventorySlot(var1, var2);
         }

         return true;
      }

      @Override
      public void swapBack(int var1, int var2) {
         if (var1 < 9) {
            Managers.manager6.setValue83(var2);
         } else if (AntiCheat.getAntiCheatModule756() != null && AntiCheat.getAntiCheatModule756().isFlag86()) {
            ClientPlayNetworkHandler var11 = MINECRAFTCLIENT.getNetworkHandler();
            PickFromInventoryC2SPacket var14 = new PickFromInventoryC2SPacket(var1);
            var11.sendPacket(var14);
         } else {
            ScreenHotbarEnum.swapInventorySlot(var1, var2);
         }
      }
   };
   private static void swapInventorySlot(int var0, int var1) {
      Managers.manager6.method203(var0, var1);
   }

   public abstract boolean swapTo(int var1, int var2);

   public abstract void swapBack(int var1, int var2);
}
