package net.hachimi.client.util;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import net.minecraft.client.gui.ScreenRect;

public class ScissorStackUnderflowHelper {
   private final Deque<ScreenRect> stack;

   public ScissorStackUnderflowHelper() {
      ArrayDeque var2 = new ArrayDeque();
      this.stack = var2;
   }

   public ScreenRect push(ScreenRect var1) {
      ScreenRect var4 = this.stack.peekLast();
      if (var4 != null) {
         ScreenRect var3 = var4;
         ScreenRect var11 = var1.intersection(var3);
         ScreenRect var20 = ScreenRect.empty();
         ScreenRect var5 = Objects.requireNonNullElse(var11, var20);
         Deque var15 = this.stack;
         ScreenRect var21 = var5;
         var15.addLast(var21);
         return var5;
      } else {
         this.stack.addLast(var1);
         return var1;
      }
   }

   public ScreenRect pop() {
      if (this.stack.isEmpty()) {
         IllegalStateException var14 = new IllegalStateException("Scissor stack underflow");
         throw var14;
      } else {
         Object var9 = this.stack.removeLast();
         return this.stack.peekLast();
      }
   }
}
