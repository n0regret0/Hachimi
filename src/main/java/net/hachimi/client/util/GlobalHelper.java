package net.hachimi.client.util;

import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import net.hachimi.client.api.model.Data9;
import net.hachimi.client.init.Managers;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;

public class GlobalHelper {
   private final Lock lock;
   private final Data9 data9;
   private final Data9 data91;
   private final List<Data9> list;

   public GlobalHelper() {
      ReentrantLock var2 = new ReentrantLock();
      this.lock = var2;
      Data9 var11 = Data9.method829(
         "Global",
         280,
         320,
         var0 -> {
            boolean var11x;
            if (var0 instanceof PlayerInteractEntityC2SPacket
               || var0 instanceof PlayerInteractItemC2SPacket
               || var0 instanceof PlayerInteractBlockC2SPacket
               || var0 instanceof PlayerActionC2SPacket) {
               var11x = true;
            } else if (var0 instanceof CommonPongC2SPacket) {
               var11x = true;
            } else {
               var11x = false;
            }

            return var11x;
         }
      );
      this.data9 = var11;
      Data9 var14 = Data9.method829("Interacts", 90, 100, var0 -> {
         boolean var5;
         if (!(var0 instanceof PlayerInteractEntityC2SPacket)) {
            if (var0 instanceof PlayerActionC2SPacket) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = true;
         }

         return var5;
      });
      this.data91 = var14;
      Data9 var16 = this.data9;
      Data9 var23 = this.data91;
      List var17 = List.of(var16, var23);
      this.list = var17;
   }

   public Data9 getData9820() {
      return this.data9;
   }

   public Data9 getData9821() {
      return this.data91;
   }

   public int method822(Data9 var1) {
      this.lock.lock();

      int var5;
      try {
         long var3 = System.currentTimeMillis();
         var5 = var1.method830(var3);
      } catch (Throwable var7) {
         this.lock.unlock();
         throw var7;
      }

      this.lock.unlock();
      return var5;
   }

   public boolean method823(Data9 var1) {
      int var4 = this.method822(var1);
      int var7 = var1.intVal();
      boolean var5;
      if (var4 >= var7) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public boolean method824(Packet<?> var1) {
      if (var1 instanceof PlayerMoveC2SPacket || var1 instanceof KeepAliveC2SPacket || var1 instanceof TeleportConfirmC2SPacket) {
         return false;
      }

      if (var1 instanceof CloseHandledScreenC2SPacket) {
         return false;
      }

      if (Managers.manager8 != null) {
         if (Managers.manager8.isFlag87()) {
            return false;
         }

         GlobalHelper var24 = this;
         Lock var25 = var24.lock;
         var25.lock();
      } else {
         GlobalHelper var99 = this;
         Lock var100 = var99.lock;
         var100.lock();
      }

      boolean var90;
      label107: {
         long var7;
         Iterator var9;
         label96: {
            label95: {
               try {
                  var7 = System.currentTimeMillis();
                  if (!(var1 instanceof HandSwingC2SPacket)) {
                     break label95;
                  }

                  Data9 var31 = this.data91;
                  long var3 = var7;
                  int var32 = var31.method830(var3);
                  int var78 = this.data91.intVal();
                  if (var32 >= var78) {
                     var90 = true;
                     break label107;
                  }
               } catch (Throwable var98) {
                  this.lock.unlock();
                  throw var98;
               }

               try {
                  GlobalHelper var33 = this;
                  List var34 = var33.list;
                  Iterator var35 = var34.iterator();
                  var9 = var35;
                  break label96;
               } catch (Throwable var95) {
                  this.lock.unlock();
                  throw var95;
               }
            }

            try {
               GlobalHelper var101 = this;
               List var102 = var101.list;
               Iterator var103 = var102.iterator();
               var9 = var103;
            } catch (Throwable var94) {
               this.lock.unlock();
               throw var94;
            }
         }

         boolean var11;
         while (true) {
            try {
               if (var9.hasNext()) {
                  Data9 var10 = (Data9)var9.next();
                  if (!var10.predicate().test(var1)) {
                     continue;
                  }

                  Data9 var44 = var10;
                  long var80 = var7;
                  int var45 = var44.method830(var80);
                  Data9 var5 = var10;
                  int var83 = this.method825(var5, var1);
                  if (var45 >= var83) {
                     var11 = true;
                     break;
                  }
                  continue;
               }
            } catch (Throwable var97) {
               this.lock.unlock();
               throw var97;
            }

            Iterator var88;
            try {
               var88 = this.list.iterator();
            } catch (Throwable var93) {
               this.lock.unlock();
               throw var93;
            }

            while (true) {
               try {
                  if (!var88.hasNext()) {
                     break;
                  }

                  Data9 var91 = (Data9)var88.next();
                  if (var91.predicate().test(var1)) {
                     Deque var66 = var91.deque();
                     Long var87 = var7;
                     var66.addLast(var87);
                  }
               } catch (Throwable var96) {
                  this.lock.unlock();
                  throw var96;
               }
            }

            boolean var89;
            try {
               var89 = false;
            } catch (Throwable var92) {
               this.lock.unlock();
               throw var92;
            }

            this.lock.unlock();
            return var89;
         }

         this.lock.unlock();
         return var11;
      }

      this.lock.unlock();
      return var90;
   }

   private int method825(Data9 var1, Packet<?> var2) {
      int var8;
      if (this.method826(var2)) {
         var8 = var1.intVal1();
      } else {
         var8 = var1.intVal();
      }

      return var8;
   }

   private boolean method826(Packet<?> var1) {
      if (var1 instanceof PlayerActionC2SPacket) {
         Action var5 = ((PlayerActionC2SPacket)var1).getAction();
         Action var11 = var5;
         Action var3 = Action.ABORT_DESTROY_BLOCK;
         if (var11 != var3) {
            Action var12 = var5;
            Action var17 = Action.START_DESTROY_BLOCK;
            if (var12 != var17) {
               Action var13 = var5;
               Action var18 = Action.SWAP_ITEM_WITH_OFFHAND;
               if (var13 == var18) {
                  return true;
               }

               Packet var19 = var1;
               return var19 instanceof CommonPongC2SPacket;
            }
         }

         return true;
      } else {
         Packet var14 = var1;
         return var14 instanceof CommonPongC2SPacket;
      }
   }
}
