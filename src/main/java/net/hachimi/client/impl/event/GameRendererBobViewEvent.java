package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.math.MatrixStack;

@Cancelable
public class GameRendererBobViewEvent extends Event {
   private final MatrixStack matrixStack;
   private final float floatVal;
   private float floatVal1;

   public GameRendererBobViewEvent(MatrixStack var1, float var2) {
      this.matrixStack = var1;
      this.floatVal = var2;
   }

   public float method137() {
      return this.floatVal1;
   }

   public void setValue358(float var1) {
      this.floatVal1 = var1;
   }

   public MatrixStack getMatrixStack135() {
      return this.matrixStack;
   }

   public float method363() {
      return this.floatVal;
   }
}
