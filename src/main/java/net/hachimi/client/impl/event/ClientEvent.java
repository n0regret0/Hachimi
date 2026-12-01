package net.hachimi.client.impl.event;

import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.math.MatrixStack;

public class ClientEvent extends Event {
   private static final ClientEvent CLIENTEVENT;
   private static long longVal;
   public MatrixStack matrixStack;
   public Helper6 helper6;
   public double doubleVal;
   public float floatVal;
   public double doubleVal1;
   public double doubleVal2;
   public double doubleVal3;

   public static ClientEvent method134(MatrixStack var0, Helper6 var1, float var2, double var3, double var5, double var7) {
      CLIENTEVENT.matrixStack = var0;
      CLIENTEVENT.helper6 = var1;
      long var13 = System.currentTimeMillis();
      ClientEvent var18 = CLIENTEVENT;
      long var27 = var13;
      long var11 = longVal;
      double var31 = var27 - var11;
      var18.doubleVal = var31;
      longVal = var13;
      CLIENTEVENT.floatVal = var2;
      CLIENTEVENT.doubleVal1 = var3;
      CLIENTEVENT.doubleVal2 = var5;
      CLIENTEVENT.doubleVal3 = var7;
      return CLIENTEVENT;
   }

   public MatrixStack getMatrixStack135() {
      return this.matrixStack;
   }

   public Helper6 getHelper6136() {
      return this.helper6;
   }

   public float method137() {
      return this.floatVal;
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }

   public double method140() {
      return this.doubleVal2;
   }

   public double method141() {
      return this.doubleVal3;
   }

   static {
      ClientEvent var0 = new ClientEvent();
      CLIENTEVENT = var0;
   }
}
