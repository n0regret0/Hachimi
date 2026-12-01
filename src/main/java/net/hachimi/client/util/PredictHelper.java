package net.hachimi.client.util;

import net.hachimi.client.impl.module.AutoCrystal;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

public class PredictHelper implements SequencedPacketCreator {
   final Hand hand;
   final BlockHitResult blockHitResult;

   public PredictHelper(AutoCrystal var1, Hand var2, BlockHitResult var3) {
      this.hand = var2;
      this.blockHitResult = var3;
   }

   @Override
   public Packet predict(int var1) {
      Hand var5 = this.hand;
      BlockHitResult var7 = this.blockHitResult;
      return AutoCrystal.method1038(var5, var7, var1);
   }
}
