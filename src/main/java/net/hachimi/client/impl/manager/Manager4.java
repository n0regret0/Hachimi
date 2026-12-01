package net.hachimi.client.impl.manager;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.CURRENTAVERAGEEnum;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.RenderTickCounterDynamicBeginRenderTEvent;
import net.hachimi.client.util.AddFirstHelper;
import net.hachimi.client.util.Helper45;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;

public class Manager4 implements Interface30 {
   private final Deque<Float> deque;
   private long longVal;
   private float floatVal;

   public Manager4() {
      AddFirstHelper var2 = new AddFirstHelper(20);
      this.deque = var2;
      this.floatVal = 1.0F;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.deque.clear();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof WorldTimeUpdateS2CPacket) {
               long var3 = System.currentTimeMillis();
               long var25 = this.longVal;
               float var20 = (float)(var3 - var25);
               float var6 = 20000.0F / var20;
               Deque var16 = this.deque;
               Float var22 = var6;
               var16.addFirst(var22);
               long var23 = System.currentTimeMillis();
               this.longVal = var23;
            }
         }
      }
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method137() {
      return this.floatVal;
   }

   public void setValue364(float var1) {
      this.setValue358(var1);
   }

   @EventListener
   public void onRenderTickCounterDynamicBeginRenderTEvent(RenderTickCounterDynamicBeginRenderTEvent var1) {
      if (this.floatVal != 1.0F) {
         var1.cancel();
         float var9 = this.floatVal;
         var1.setValue358(var9);
      }
   }

   public Queue<Float> getQueue740() {
      return this.deque;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public float method363() {
      float var4 = 0.0F;

      label35: {
         ArrayList var5;
         Iterator var6;
         try {
            var5 = Lists.newArrayList(this.deque);
            if (var5.isEmpty()) {
               break label35;
            }

            var6 = var5.iterator();
         } catch (NullPointerException var35) {
            break label35;
         }

         while (true) {
            try {
               if (!var6.hasNext()) {
                  break;
               }

               float var7 = (Float)var6.next();
               float var26 = var4;
               float var32 = var7;
               var4 = var26 + var32;
            } catch (NullPointerException var36) {
               break label35;
            }
         }

         try {
            float var17 = var4;
            float var30 = Math.max(var5.size(), 1.0F);
            var4 = var17 / var30;
         } catch (NullPointerException var34) {
         }
      }

      float var31 = var4;
      return Math.min(100.0F, var31);
   }

   public float method366() {
      try {
         if (!this.deque.isEmpty()) {
            float var13 = this.deque.getFirst();
            return Math.min(100.0F, var13);
         }
      } catch (NoSuchElementException var14) {
      }

      return 20.0F;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public float method429() {
      float var3 = 20.0F;

      Iterator var4;
      try {
         var4 = this.deque.iterator();
      } catch (NullPointerException var21) {
         return var3;
      }

      while (true) {
         try {
            if (!var4.hasNext()) {
               break;
            }

            float var5 = (Float)var4.next();
            float var16 = var5;
            float var2 = var3;
            if (var16 < var2) {
               var3 = var5;
            }
         } catch (NullPointerException var22) {
            break;
         }
      }

      return var3;
   }

   public boolean isFlag84() {
      boolean var5;
      if (this.deque.size() >= 20) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public float method741(CURRENTAVERAGEEnum var1) {
      int[] var2 = Helper45.ARRAY;
      int var12 = var1.ordinal();

      return switch (var2[var12]) {
         case 1 -> this.method363();
         case 2 -> this.method366();
         case 3 -> this.method429();
         case 4 -> 20.0F;
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var10 = new MatchException((String)var4, (Throwable)var5);
            throw var10;
         }
      };
   }

   public float method742(CURRENTAVERAGEEnum var1) {
      float var4 = this.method741(var1);
      float var9;
      if (var4 > 0.0F) {
         float var11 = var4;
         var9 = 20.0F / var11;
      } else {
         var9 = 1.0F;
      }

      return var9;
   }
}
