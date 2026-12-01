package net.hachimi.client.api.model;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Predicate;
import net.minecraft.network.packet.Packet;

public record Data9(String string, int intVal, int intVal1, Predicate<Packet<?>> predicate, Deque<Long> deque) {
   public static Data9 method829(String var0, int var1, int var2, Predicate<Packet<?>> var3) {
      ArrayDeque var9 = new ArrayDeque();
      return new Data9(var0, var1, var2, var3, var9);
   }

   public int method830(long var1) {
      Data9 var3 = this;
      Deque var7 = var3.deque;
      boolean var8 = var7.isEmpty();
      if (!var8) {
         do {
            long var25 = this.deque.peekFirst();
            if (var1 - var25 <= 1000L) {
               break;
            }

            Object var21 = this.deque.pollFirst();
            var3 = this;
            var7 = var3.deque;
            var8 = var7.isEmpty();
         } while (!var8);
      }

      return this.deque.size();
   }
}
