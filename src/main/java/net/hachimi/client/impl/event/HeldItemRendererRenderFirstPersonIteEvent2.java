package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

@Cancelable
public class HeldItemRendererRenderFirstPersonIteEvent2 extends HeldItemRendererRenderFirstPersonIteEvent {
   public HeldItemRendererRenderFirstPersonIteEvent2(Hand var1, ItemStack var2, float var3, MatrixStack var4) {
      super(var1, var2, var3, var4);
   }
}
