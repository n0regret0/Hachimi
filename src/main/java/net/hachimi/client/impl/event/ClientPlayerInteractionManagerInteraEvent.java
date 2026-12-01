package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

@Cancelable
public class ClientPlayerInteractionManagerInteraEvent extends Event {
   private final ClientPlayerEntity clientPlayerEntity;
   private final Hand hand;
   private final BlockHitResult blockHitResult;

   public ClientPlayerInteractionManagerInteraEvent(ClientPlayerEntity var1, Hand var2, BlockHitResult var3) {
      this.clientPlayerEntity = var1;
      this.hand = var2;
      this.blockHitResult = var3;
   }

   public ClientPlayerEntity getClientPlayerEntity410() {
      return this.clientPlayerEntity;
   }

   public Hand getHand380() {
      return this.hand;
   }

   public BlockHitResult getBlockHitResult411() {
      return this.blockHitResult;
   }
}
