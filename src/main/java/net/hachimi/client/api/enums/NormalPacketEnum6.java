package net.hachimi.client.api.enums;


import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.hachimi.client.api.Interface30;
import net.minecraft.util.Hand;

public enum NormalPacketEnum6 implements Interface30 {
   Normal {
      @Override
      public void swing(Hand var1) {
         if (MINECRAFTCLIENT.player != null) {
            MINECRAFTCLIENT.player.swingHand(var1);
         }
      }
   },
   Packet {
      @Override
      public void swing(Hand var1) {
         SingleplayerManager var2 = Managers.singleplayerManager;
         HandSwingC2SPacket var3 = new HandSwingC2SPacket(var1);
         var2.setValue612(var3);
      }
   },
   Render {
      @Override
      public void swing(Hand var1) {
         if (MINECRAFTCLIENT.player != null) {
            MINECRAFTCLIENT.player.swingHand(var1, false);
         }
      }
   },
   None {
      @Override
      public void swing(Hand var1) {
      }
   };
   public abstract void swing(Hand var1);

   public void swingMain() {
      Hand var2 = Hand.MAIN_HAND;
      this.swing(var2);
   }

   public void swingOff() {
      Hand var2 = Hand.OFF_HAND;
      this.swing(var2);
   }
}
