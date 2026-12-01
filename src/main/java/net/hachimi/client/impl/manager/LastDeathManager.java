package net.hachimi.client.impl.manager;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.util.Helper25;
import net.hachimi.client.util.ToJsonHelper2;

public class LastDeathManager {
   private final List<ToJsonHelper2> list;

   public LastDeathManager() {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.list = var2;
   }

   public void setValue724(ToJsonHelper2 var1) {
      boolean var5 = this.list.add(var1);
   }

   public void setValue725(ToJsonHelper2... var1) {
      int var5 = var1.length;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var3 = var5;
         if (var11 >= var3) {
            return;
         }

         int var15 = var6;
         ToJsonHelper2 var16 = var1[var15];
         this.setValue724(var16);
         var6++;
      }
   }

   public boolean method726(ToJsonHelper2 var1) {
      return this.list.remove(var1);
   }

   public boolean isFlag727() {
      return this.list.removeIf(var0 -> var0.getName().contains("Last Death"));
   }

   public boolean method728(String var1) {
      return this.list.removeIf(var1x -> var1x.getName().contains(var1));
   }

   public boolean method729(String var1) {
      return this.list.removeIf(var1x -> var1x.getName().equalsIgnoreCase(var1));
   }

   public boolean method730(String var1) {
      return this.list.stream().anyMatch(var1x -> var1x.getName().contains(var1));
   }

   public void execute731() {
      boolean var4 = this.list.removeIf(var0 -> {
         boolean var3;
         if (!(var0 instanceof Helper25)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      });
   }

   public List<ToJsonHelper2> getList732() {
      return this.list;
   }

   public List<String> getList733() {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = var1;

      for (ToJsonHelper2 var4 : this.getList732()) {
         ArrayList var13 = var2;
         String var17 = var4.getString81();
         boolean var14 = var13.add(var17);
      }

      return var2;
   }
}
