package net.hachimi.client.util;

public class Helper40 {
   private final int intVal;
   private float floatVal;
   private float floatVal1;
   private boolean flag;

   public Helper40(int var1, float var2, float var3, boolean var4) {
      this.intVal = var1;
      this.floatVal = var2;
      this.floatVal1 = var3;
      this.flag = var4;
   }

   public Helper40(int var1, float var2, float var3) {
      this(var1, var2, var3, false);
   }

   public int method668() {
      return this.intVal;
   }

   public void setValue669(float var1) {
      this.floatVal = var1;
   }

   public void setValue670(float var1) {
      this.floatVal1 = var1;
   }

   public float method671() {
      return this.floatVal;
   }

   public float method672() {
      return this.floatVal1;
   }

   public void setValue673(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag674() {
      return this.flag;
   }
}
