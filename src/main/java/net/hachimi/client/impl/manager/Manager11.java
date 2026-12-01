package net.hachimi.client.impl.manager;

import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.init.Managers;

public class Manager11 {
   private final ConcurrentHashMap<Module, Boolean> concurrentHashMap;

   public Manager11() {
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      this.concurrentHashMap = var2;
   }

   public void setValue743(Module var1) {
      Object var6 = this.concurrentHashMap.compute(var1, (var0, var1x) -> {
         if (Boolean.FALSE.equals(var1x)) {
            Managers.manager4.setValue358(1.0F);
         }

         return true;
      });
   }

   public void method744(Module var1, float var2) {
      ConcurrentHashMap var6 = this.concurrentHashMap;
      Boolean var10 = false;
      Object var7 = var6.put(var1, var10);
      Managers.manager4.setValue358(var2);
   }
}
