package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.Block;

@Cancelable
public class BlockGetSlipperinessEvent extends Event {
   private final Block block;
   private float floatVal;

   public BlockGetSlipperinessEvent(Block var1, float var2) {
      this.block = var1;
      this.floatVal = var2;
   }

   public Block getBlock357() {
      return this.block;
   }

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }
}
