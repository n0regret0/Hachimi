package net.hachimi.client.impl.event;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class ClientEvent3 extends Event {
   public static void method369(LivingEntity var0, int var1, boolean var2, Operation<Void> var3) {
      if (!var2) {
         ClientEvent3 var8 = new ClientEvent3();
         ClientEvent3 var7 = var8;
         EventBus var9 = EventBus.INSTANCE;
         ClientEvent3 var15 = var7;
         boolean var10 = var9.dispatch(var15);
         if (!var7.isCanceled()) {
            Operation var26 = var3;
            byte var28 = 3;
            Object[] var29 = new Object[var28];
            byte var24 = 0;
            LivingEntity var25 = var0;
            var29[var24] = var25;
            byte var30 = 1;
            int var32 = var1;
            Integer var33 = var32;
            var29[var30] = var33;
            byte var31 = 2;
            boolean var34 = var2;
            Boolean var35 = var34;
            var29[var31] = var35;
            Object var27 = var26.call(var29);
         }
      } else {
         Operation var13 = var3;
         byte var16 = 3;
         Object[] var17 = new Object[var16];
         byte var5 = 0;
         LivingEntity var6 = var0;
         var17[var5] = var6;
         byte var18 = 1;
         int var20 = var1;
         Integer var21 = var20;
         var17[var18] = var21;
         byte var19 = 2;
         boolean var22 = var2;
         Boolean var23 = var22;
         var17[var19] = var23;
         Object var14 = var13.call(var17);
      }
   }
}
