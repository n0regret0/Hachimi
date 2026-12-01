package net.hachimi.client.util;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface7;
import net.hachimi.client.api.Interface9;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.ShaderProgram;
import org.slf4j.Logger;

public abstract class Helper19 extends Helper22 implements Interface9 {
   protected Interface7[] array;
   protected int[] array1;
   protected Object object;

   public Helper19(String var1) {
      super(var1);
      Interface7[] var7 = new Interface7[0];
      this.array = var7;
      int[] var9 = new int[0];
      this.array1 = var9;
   }

   @Override
   public boolean method249(List<PostEffectPass> var1) {
      int var45 = var1.size();
      ArrayList var2 = new ArrayList(var45);
      ArrayList var4 = var2;
      int var47 = var1.size();
      IntArrayList var10 = new IntArrayList(var47);
      IntArrayList var5 = var10;
      Iterator var6 = var1.iterator();

      while (var6.hasNext()) {
         Interface7 var9 = (Interface7)((PostEffectPass)var6.next()).getProgram();
         Interface7 var29 = var9;
         String var41 = this.string;
         if (var29.method314(var41)) {
            ArrayList var31 = var4;
            Interface7 var42 = var9;
            boolean var32 = var31.add(var42);
            IntArrayList var33 = var5;
            Interface7 var52 = var9;
            int var44 = this.method250(var52);
            boolean var34 = var33.add(var44);
         }
      }

      ArrayList var35 = var4;
      Interface7[] var49 = new Interface7[0];
      Interface7[] var37 = (Interface7[])var35.toArray(var49);
      this.array = var37;
      IntArrayList var38 = var5;
      int[] var51 = new int[0];
      int[] var39 = var38.toArray(var51);
      this.array1 = var39;
      this.execute253();
      boolean var21;
      if (this.array.length > 0) {
         var21 = true;
      } else {
         var21 = false;
      }

      return var21;
   }

   private int method250(Interface7 var1) {
      List var5 = var1.getList316();
      List var9 = var1.getList315();
      String var11 = this.string;
      int var10 = var9.indexOf(var11);
      return (Integer)var5.get(var10);
   }

   @Override
   public boolean method251(ShaderProgram var1) {
      Logger var2 = LogUtils.getLogger();
      String var6 = var1.getName();
      var2.warn(var6);
      Interface7 var8 = (Interface7)var1;
      return this.method252(var8);
   }

   private boolean method252(Interface7 var1) {
      String var13 = this.string;
      if (var1.method314(var13)) {
         Interface7[] var15 = new Interface7[]{var1};
         this.array = var15;
         int[] var17 = new int[1];
         int var20 = this.method250(var1);
         var17[0] = var20;
         this.array1 = var17;
         this.execute253();
         return true;
      } else {
         return false;
      }
   }

   private void execute253() {
      Object var3 = this.object;
      if (var3 != null) {
         Object var2 = null;
         this.object = var2;
         Object var8 = var3;
         this.setValue254(var8);
      }
   }

   protected abstract void setValue254(Object var1);
}
