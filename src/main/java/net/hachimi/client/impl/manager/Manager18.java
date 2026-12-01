package net.hachimi.client.impl.manager;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.DataTracker.Entry;
import net.minecraft.entity.data.DataTracker.SerializedEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Manager18 implements Interface30 {
   private final List<Entity> list;

   public Manager18() {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.list = var2;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof EntityTrackerUpdateS2CPacket var5) {
               MinecraftClient var16 = MINECRAFTCLIENT;
               EntityTrackerUpdateS2CPacket var4 = var5;
               var16.execute(() -> {
                  if (MINECRAFTCLIENT.world != null) {
                     ClientWorld var11 = MINECRAFTCLIENT.world;
                     int var48 = var4.id();
                     Entity var4x = var11.getEntityById(var48);
                     if (var4x instanceof PlayerEntity) {
                        for (SerializedEntry var6 : var4.trackedValues()) {
                           Entry[] var7 = var4x.getDataTracker().entries;
                           if (var6.id() >= 0) {
                              int var29 = var6.id();
                              int var50 = var7.length;
                              if (var29 < var50) {
                                 Entry[] var30 = var7;
                                 int var52 = var6.id();
                                 Entry var8 = var30[var52];
                                 if (var8 != null) {
                                    TrackedData var34 = var8.getData();
                                    TrackedData var53 = Entity.POSE;
                                    if (var34.equals(var53)) {
                                       Object var37 = var6.value();
                                       EntityPose var54 = EntityPose.SWIMMING;
                                       if (!var37.equals(var54)) {
                                          List var40 = this.list;
                                          Entity var55 = var4x;
                                          boolean var41 = var40.remove(var55);
                                       } else {
                                          List var43 = this.list;
                                          Entity var56 = var4x;
                                          if (!var43.contains(var56)) {
                                             List var46 = this.list;
                                             Entity var57 = var4x;
                                             boolean var47 = var46.add(var57);
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               });
            }
         }
      }
   }

   public boolean method576(Entity var1) {
      return this.list.contains(var1);
   }

   public Box method133(Entity var1) {
      EntityPose var3 = EntityPose.SWIMMING;
      EntityDimensions var4 = var1.getDimensions(var3);
      Vec3d var7 = var1.getPos();
      return var4.getBoxAt(var7);
   }
}
