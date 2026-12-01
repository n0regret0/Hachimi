package net.hachimi.client.impl.manager;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.KeyboardOnKeyEvent;
import net.hachimi.client.impl.event.MouseOnMouseButtonEvent;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;

public class ErrorInHashManager implements Interface30 {
   private final Set<ToJsonHelper> set;
   private static final String a = "Error in hash";

   public ErrorInHashManager() {
      HashSet var2 = new HashSet();
      this.set = var2;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      for (ToJsonHelper var5 : this.set) {
         try {
            if (var5.method76() != -1 && var5.flag) {
               var5.setValue88(false);
               if (var5.flag1) {
                  var5.execute51();
               }
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   }

   @EventListener
   public void onKeyboardOnKeyEvent(KeyboardOnKeyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!this.set.isEmpty()) {
            for (ToJsonHelper var5 : this.set) {
               if (var5.method76() < 1000 && var1.method76() != -1) {
                  int var25 = var1.method76();
                  int var42 = var5.method76();
                  if (var25 == var42) {
                     if (var1.method77() == 1 && MINECRAFTCLIENT.currentScreen == null) {
                        var5.setValue88(true);
                        var5.execute51();
                     } else if (var1.method77() == 0 && var5.flag) {
                        var5.setValue88(false);
                        if (var5.flag1) {
                           var5.execute51();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onMouseOnMouseButtonEvent(MouseOnMouseButtonEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!this.set.isEmpty()) {
            for (ToJsonHelper var5 : this.set) {
               if (var5.method76() >= 1000 && var1.method76() != -1) {
                  int var26 = var1.method76() + 1000;
                  int var44 = var5.method76();
                  if (var26 == var44) {
                     if (var1.method77() == 1 && MINECRAFTCLIENT.currentScreen == null) {
                        var5.setValue88(true);
                        var5.execute51();
                     } else if (var1.method77() == 0 && var5.flag) {
                        var5.setValue88(false);
                        if (var5.flag1) {
                           var5.execute51();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void execute51() {
   }

   public void method559(ToJsonHelper var1, int var2) {
      ToJsonHelper var5 = this.method563(var1x -> {
         String var4 = var1x.getId();
         String var6 = var1.getId();
         return var4.equals(var6);
      });
      if (var5 != null) {
         var5.setValue83(var2);
      }
   }

   public void setValue560(ToJsonHelper... var1) {
      int var5 = var1.length;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var3 = var5;
         if (var11 >= var3) {
            return;
         }

         int var15 = var6;
         ToJsonHelper var16 = var1[var15];
         this.setValue561(var16);
         var6++;
      }
   }

   public void setValue561(ToJsonHelper var1) {
      boolean var5 = this.set.add(var1);
   }

   public void setValue562(ToJsonHelper var1) {
      boolean var5 = this.set.remove(var1);
   }

   public ToJsonHelper method563(Predicate<? super ToJsonHelper> var1) {
      Optional var7 = this.set.stream().filter(var1).findFirst();
      Object var10 = null;
      return (ToJsonHelper)var7.orElse(var10);
   }

   public Collection<ToJsonHelper> getCollection564() {
      return this.set;
   }
}
