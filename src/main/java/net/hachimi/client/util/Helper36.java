package net.hachimi.client.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import net.hachimi.client.impl.manager.ErrorInHashManager3;
import net.minecraft.util.math.BlockPos;

public class Helper36 implements Callable<Set<EqualsHelper>> {
   private final List<BlockPos> list;
   final ErrorInHashManager3 errorInHashManager3;

   public Helper36(ErrorInHashManager3 var1, List var2) {
      this.errorInHashManager3 = var1;
      this.list = var2;
   }

   public Set<EqualsHelper> call() throws Exception {
      HashSet var1 = new HashSet();
      HashSet var2 = var1;

      for (BlockPos var4 : this.list) {
         ErrorInHashManager3 var15 = this.errorInHashManager3;
         BlockPos var21 = var4;
         EqualsHelper var5 = var15.method600(var21);
         if (var5 != null) {
            HashSet var18 = var2;
            EqualsHelper var22 = var5;
            boolean var19 = var18.add(var22);
         }
      }

      return var2;
   }
}
