package net.hachimi.client.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingQueue;
import com.google.common.collect.Iterables;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;

public class OfferHelper<E> extends ForwardingQueue<E> implements Serializable {
   private final ArrayDeque<E> arrayDeque;
   final int intVal;

   public OfferHelper(int var1) {
      boolean var9;
      if (var1 >= 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      Preconditions.checkArgument(var9, "maxSize (%s) must >= 0", var1);
      ArrayDeque var11 = new ArrayDeque(var1);
      this.arrayDeque = var11;
      this.intVal = var1;
   }

   public int method1850() {
      int var3 = this.intVal;
      int var5 = this.size();
      return var3 - var5;
   }

   @NotNull
   protected ArrayDeque<E> delegate() {
      return this.arrayDeque;
   }

   @Override
   public boolean offer(E var1) {
      return this.add((E)var1);
   }

   @Override
   public boolean add(E var1) {
      Object var4 = Preconditions.checkNotNull(var1);
      if (this.intVal == 0) {
         return true;
      }

      int var9 = this.size();
      int var17 = this.intVal;
      if (var9 == var17) {
         Object var12 = this.arrayDeque.remove();
      }

      boolean var15 = this.arrayDeque.add((E)var1);
      return true;
   }

   public E method1851(E var1) {
      Object var5 = Preconditions.checkNotNull(var1);
      if (this.intVal == 0) {
         return null;
      }

      Object var4 = null;
      int var10 = this.size();
      int var18 = this.intVal;
      if (var10 == var18) {
         var4 = this.arrayDeque.remove();
      }

      this.arrayDeque.addFirst((E)var1);
      return (E)var4;
   }

   public E getObject1852() {
      return this.arrayDeque.getFirst();
   }

   public E getObject1853() {
      return this.arrayDeque.getLast();
   }

   @Override
   public boolean addAll(Collection<? extends E> var1) {
      int var6 = var1.size();
      int var8 = var6;
      int var14 = this.intVal;
      if (var8 >= var14) {
         this.clear();
         int var4 = var6;
         int var19 = this.intVal;
         int var18 = var4 - var19;
         Iterable var16 = Iterables.skip(var1, var18);
         return Iterables.addAll(this, var16);
      } else {
         return this.standardAddAll(var1);
      }
   }

   @Override
   public Object[] toArray() {
      return super.toArray();
   }
}
