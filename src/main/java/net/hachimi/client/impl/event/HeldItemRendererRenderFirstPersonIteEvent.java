package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class HeldItemRendererRenderFirstPersonIteEvent extends Event {
   public final Hand hand;
   public final ItemStack itemStack;
   public final float floatVal;
   public final MatrixStack matrixStack;

   public HeldItemRendererRenderFirstPersonIteEvent(Hand var1, ItemStack var2, float var3, MatrixStack var4) {
      this.hand = var1;
      this.itemStack = var2;
      this.floatVal = var3;
      this.matrixStack = var4;
   }
}
