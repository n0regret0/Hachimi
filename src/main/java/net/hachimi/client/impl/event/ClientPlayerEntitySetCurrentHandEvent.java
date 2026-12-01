package net.hachimi.client.impl.event;

import net.hachimi.client.api.Interface30;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class ClientPlayerEntitySetCurrentHandEvent extends Event implements Interface30 {
   private final Hand hand;

   public ClientPlayerEntitySetCurrentHandEvent(Hand var1) {
      this.hand = var1;
   }

   public Hand getHand380() {
      return this.hand;
   }

   public ItemStack getItemStack370() {
      ClientPlayerEntity var3 = MINECRAFTCLIENT.player;
      Hand var5 = this.hand;
      return var3.getStackInHand(var5);
   }
}
