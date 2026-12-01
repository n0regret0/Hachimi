package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.math.MatrixStack;

@Cancelable
public class GameRendererRenderWorldEvent extends Event {
   private final MatrixStack matrixStack;
   private final float floatVal;

   public GameRendererRenderWorldEvent(MatrixStack var1, float var2) {
      this.matrixStack = var1;
      this.floatVal = var2;
   }

   public MatrixStack getMatrixStack135() {
      return this.matrixStack;
   }

   public float method137() {
      return this.floatVal;
   }
}
