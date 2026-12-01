package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.math.MatrixStack;

public class ClientEvent9 extends Event {
   public final MatrixStack matrixStack;

   public ClientEvent9(MatrixStack var1) {
      this.matrixStack = var1;
   }
}
