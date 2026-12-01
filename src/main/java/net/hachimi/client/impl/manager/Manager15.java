package net.hachimi.client.impl.manager;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.util.Helper41;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.util.math.BlockPos;

public class Manager15 implements Interface30 {
   private final List<Helper41> list;

   public Manager15() {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.list = var2;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      if (MINECRAFTCLIENT.player == null) {
         Manager15 var10 = this;
         List var11 = var10.list;
         var11.clear();
      } else if (MINECRAFTCLIENT.world == null) {
         Manager15 var8 = this;
         List var9 = var8.list;
         var9.clear();
      } else {
         Iterator var3 = this.list.iterator();

         while (var3.hasNext()) {
            ((Helper41)var3.next()).execute700();
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof BlockBreakingProgressS2CPacket var7) {
               int var32 = var7.getEntityId();
               if (this.method695(var32) >= 2L) {
                  Stream var25 = this.list.stream().filter(var1x -> {
                     int var4 = var1x.method704();
                     int var6 = var7.getEntityId();
                     boolean var5;
                     if (var4 == var6) {
                        var5 = true;
                     } else {
                        var5 = false;
                     }

                     return var5;
                  });
                  Comparator var36 = Comparator.comparingLong(Helper41::method705);
                  Optional var26 = var25.min(var36);
                  List var38 = this.list;
                  Object var41 = Objects.requireNonNull(var38);
                  var26.ifPresent(var38::remove);
               }

               int var43 = var7.getEntityId();
               BlockPos var44 = var7.getPos();
               Helper41 var27 = new Helper41(var43, var44);
               Helper41 var45 = var27;
               var45.execute701();
               List var30 = this.list;
               Helper41 var40 = var45;
               boolean var31 = var30.add(var40);
            }
         }
      }
   }

   public long method695(int var1) {
      return this.list.stream().filter(var1x -> {
         boolean var5;
         if (var1x.method704() == var1) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }).count();
   }

   public boolean method438(BlockPos var1) {
      return this.list.getFirst().getBlockPos702().equals(var1);
   }

   public boolean method603(BlockPos var1) {
      return this.list.stream().anyMatch(var1x -> var1x.getBlockPos702().equals(var1));
   }

   public boolean method696(BlockPos var1) {
      return this.method603(var1);
   }

   public long method697(BlockPos var1) {
      long var5 = System.currentTimeMillis();
      return this.list.stream().filter(var1x -> var1x.getBlockPos702().equals(var1)).mapToLong(var2 -> {
         long var8 = var2.method705();
         return var5 - var8;
      }).max().orElse(0L);
   }

   public boolean method698(BlockPos var1, float var2) {
      return this.list.stream().anyMatch(var2x -> {
         boolean var10;
         if (var2x.getBlockPos702().equals(var1) && var2x.method703() >= var2) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
   }

   public Set<BlockPos> method699(float var1) {
      Stream<BlockPos> var8 = this.list.stream().filter(var2 -> {
         BlockPos var7 = var2.getBlockPos702();
         return this.method698(var7, var1);
      }).map(Helper41::getBlockPos702);
      Collector<BlockPos, ?, Set<BlockPos>> var13 = Collectors.toSet();
      return var8.collect(var13);
   }
}
