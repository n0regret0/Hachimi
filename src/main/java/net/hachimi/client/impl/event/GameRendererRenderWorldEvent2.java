package net.hachimi.client.impl.event;

import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.math.MatrixStack;

public class GameRendererRenderWorldEvent2 extends Event {
   public final MatrixStack matrixStack;
   public final float floatVal;
   public final Helper6 helper6;
   public final ClientEvent clientEvent;

   public GameRendererRenderWorldEvent2(MatrixStack var1, float var2) {
      this(var1, var2, (Helper6)null, (ClientEvent)null);
   }

   public GameRendererRenderWorldEvent2(MatrixStack var1, float var2, Helper6 var3, ClientEvent var4) {
      this.matrixStack = var1;
      this.floatVal = var2;
      this.helper6 = var3;
      this.clientEvent = var4;
   }

   public MatrixStack getMatrixStack135() {
      return this.matrixStack;
   }

   public float method137() {
      return this.floatVal;
   }

   public Helper6 getHelper6136() {
      return this.helper6;
   }

   public ClientEvent getClientEvent422() {
      return this.clientEvent;
   }
}
