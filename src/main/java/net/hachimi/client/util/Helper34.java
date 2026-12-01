package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.DrawContext;

public class Helper34 {
   private final List<HachimiclientHelper> list;
   private final Random random;
   private int intVal;
   private final int intVal1;
   private int intVal2;
   private int intVal3;

   public Helper34() {
      ArrayList var2 = new ArrayList();
      this.list = var2;
      Random var7 = new Random();
      this.random = var7;
      this.intVal = 0;
      this.intVal1 = 2;
   }

   public void method511(int var1, int var2, float var3) {
      this.intVal2 = var1;
      this.intVal3 = var2;
      Iterator var7 = this.list.iterator();

      while (var7.hasNext()) {
         HachimiclientHelper var8 = (HachimiclientHelper)var7.next();
         HachimiclientHelper var18 = var8;
         int var37 = this.intVal3;
         var18.method507(var3, var37);
         if (var8.isFlag509()) {
            HachimiclientHelper var21 = var8;
            int var32 = this.intVal2;
            int var39 = this.intVal3;
            if (var21.method510(var32, var39)) {
               Iterator var23 = var7;
               var23.remove();
            }
         } else {
            Iterator var40 = var7;
            var40.remove();
         }
      }

      int var34 = this.intVal + 1;
      this.intVal = var34;
      if (this.intVal >= 2) {
         this.intVal = 0;
         this.execute512();
      }
   }

   private void execute512() {
      float var9 = this.random.nextFloat();
      float var15 = this.intVal2;
      float var7 = var9 * var15;
      List var12 = this.list;
      float var3 = var7;
      Random var17 = this.random;
      int var18 = this.intVal3;
      HachimiclientHelper var16 = new HachimiclientHelper(var3, -10.0F, var17, var18);
      boolean var13 = var12.add(var16);
   }

   public void setValue513(DrawContext var1) {
      Iterator var4 = this.list.iterator();

      while (var4.hasNext()) {
         ((HachimiclientHelper)var4.next()).setValue508(var1);
      }
   }

   public void execute514() {
      this.list.clear();
   }
}
