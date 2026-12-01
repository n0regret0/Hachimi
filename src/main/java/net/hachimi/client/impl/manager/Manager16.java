package net.hachimi.client.impl.manager;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.SpeedMine;
import net.hachimi.client.util.Helper114;
import net.hachimi.client.util.Helper42;
import net.hachimi.client.util.Helper43;
import net.hachimi.client.util.Helper44;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Manager16 implements Interface30 {
   public static Manager16 manager16;
   public static double doubleVal = 1.0;
   public final ConcurrentHashMap<Integer, Helper42> concurrentHashMap;
   public final ConcurrentHashMap<Integer, Helper42> concurrentHashMap1;

   public Manager16() {
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      this.concurrentHashMap = var2;
      ConcurrentHashMap var7 = new ConcurrentHashMap();
      this.concurrentHashMap1 = var7;
      manager16 = this;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.concurrentHashMap.clear();
      this.concurrentHashMap1.clear();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var10 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var10 != var3) {
         if (AntiCheat.getAntiCheatModule756() != null) {
            doubleVal = AntiCheat.getAntiCheatModule756().method139();
         }

         if (MINECRAFTCLIENT.player != null) {
            if (MINECRAFTCLIENT.world != null) {
               for (int var128 : this.concurrentHashMap1.keySet()) {
                  ConcurrentHashMap var64 = this.concurrentHashMap1;
                  Integer var111 = var128;
                  Helper42 var9 = (Helper42)var64.get(var111);
                  if (var9 != null && var9.getEntity713() != null) {
                     ClientWorld var71 = MINECRAFTCLIENT.world;
                     BlockPos var113 = var9.blockPos;
                     if (!var71.isAir(var113)) {
                        Helper44 var74 = var9.helper44;
                        long var119 = (long)(var9.doubleVal + 400.0);
                        if (var74.method722(var119)) {
                           Manager16 var129 = this;
                           ConcurrentHashMap var130 = var129.concurrentHashMap1;
                           int var132 = var128;
                           Integer var133 = var132;
                           Object var131 = var130.remove(var133);
                        }
                        continue;
                     }
                  }

                  Manager16 var76 = this;
                  ConcurrentHashMap var77 = var76.concurrentHashMap1;
                  int var121 = var128;
                  Integer var122 = var121;
                  Object var78 = var77.remove(var122);
               }

               for (Helper42 var8 : this.concurrentHashMap.values()) {
                  Helper42 var34 = var8;
                  double var83 = Math.max(Helper114.method1971(var8.blockPos, false), 50.0);
                  var34.doubleVal = var83;
                  if (method438(var8.blockPos)) {
                     var8.helper43.setValue716(0L);
                     var8.flag1 = false;
                     var8.flag = true;
                  } else {
                     ClientWorld var43 = MINECRAFTCLIENT.world;
                     BlockPos var90 = var8.blockPos;
                     if (var43.isAir(var90)) {
                        var8.helper43.setValue716(0L);
                        var8.flag1 = true;
                        var8.flag = false;
                     } else {
                        if (!var8.flag1) {
                           Helper44 var48 = var8.helper44;
                           long var96 = (long)(var8.doubleVal + 400.0);
                           if (var48.method722(var96)) {
                              var8.helper43.setValue716(0L);
                              var8.flag = true;
                              continue;
                           }
                        }

                        Helper43 var54 = var8.helper43;
                        long var104 = (long)var8.doubleVal;
                        var54.setValue716(var104);
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof BlockBreakingProgressS2CPacket var8) {
               if (var8.getPos() != null) {
                  BlockPos var112 = var8.getPos();
                  int var10 = var8.getEntityId();
                  int var11 = var8.getProgress();
                  BlockPos var3 = var112;
                  int var4 = var10;
                  Helper42 var32 = new Helper42(var3, var4, false);
                  Helper42 var12 = var32;
                  PlayerEntity var13 = var12.getPlayerEntity712();
                  if (var13 != null) {
                     Vec3d var37 = var13.getEyePos();
                     Vec3d var84 = var112.toCenterPos();
                     if (!(var37.squaredDistanceTo(var84) > 49.0)) {
                        label69: {
                           label85: {
                              Helper42 var114;
                              if (var11 != 255) {
                                 if (var11 != 0) {
                                    ConcurrentHashMap var44 = this.concurrentHashMap1;
                                    Integer var87 = var10;
                                    Helper42 var14 = (Helper42)var44.get(var87);
                                    if (var14 != null) {
                                       Helper42 var53 = var14;
                                       BlockPos var90 = var112;
                                       var53.blockPos = var90;
                                    } else if (!method438(var112)) {
                                       ConcurrentHashMap var51 = this.concurrentHashMap1;
                                       Integer var89 = var10;
                                       BlockPos var108 = var112;
                                       int var6 = var10;
                                       Helper42 var105 = new Helper42(var108, var6, true);
                                       Object var52 = var51.put(var89, var105);
                                    }

                                    return;
                                 }

                                 ConcurrentHashMap var55 = this.concurrentHashMap1;
                                 Integer var92 = var10;
                                 Helper42 var113 = (Helper42)var55.get(var92);
                                 if (var113 != null) {
                                    BlockPos var60 = var113.blockPos;
                                    BlockPos var93 = var112;
                                    if (var60.equals(var93)) {
                                       return;
                                    }
                                 }

                                 Manager16 var62 = this;
                                 ConcurrentHashMap var63 = var62.concurrentHashMap;
                                 int var94 = var10;
                                 Integer var95 = var94;
                                 Object var64 = var63.get(var95);
                                 Helper42 var65 = (Helper42)var64;
                                 var114 = var65;
                                 Helper42 var66 = var114;
                                 if (var66 == null) {
                                    break label85;
                                 }
                              } else {
                                 Manager16 var115 = this;
                                 ConcurrentHashMap var116 = var115.concurrentHashMap;
                                 int var126 = var10;
                                 Integer var127 = var126;
                                 Object var117 = var116.get(var127);
                                 Helper42 var118 = (Helper42)var117;
                                 var114 = var118;
                                 Helper42 var119 = var114;
                                 if (var119 == null) {
                                    break label85;
                                 }
                              }

                              if (!var114.flag) {
                                 BlockPos var70 = var114.blockPos;
                                 BlockPos var96 = var112;
                                 if (var70.equals(var96)) {
                                    return;
                                 }
                              }

                              Manager16 var72 = this;
                              ConcurrentHashMap var73 = var72.concurrentHashMap;
                              int var97 = var10;
                              Integer var98 = var97;
                              Helper42 var106 = var12;
                              Object var74 = var73.put(var98, var106);
                              Manager16 var75 = this;
                              ConcurrentHashMap var76 = var75.concurrentHashMap1;
                              int var99 = var10;
                              Integer var100 = var99;
                              boolean var77 = var76.containsKey(var100);
                              if (var77) {
                                 return;
                              }
                              break label69;
                           }

                           Manager16 var120 = this;
                           ConcurrentHashMap var121 = var120.concurrentHashMap;
                           int var128 = var10;
                           Integer var129 = var128;
                           Helper42 var132 = var12;
                           Object var122 = var121.put(var129, var132);
                           Manager16 var123 = this;
                           ConcurrentHashMap var124 = var123.concurrentHashMap1;
                           int var130 = var10;
                           Integer var131 = var130;
                           boolean var125 = var124.containsKey(var131);
                           if (var125) {
                              return;
                           }
                        }

                        if (!method438(var112)) {
                           ConcurrentHashMap var81 = this.concurrentHashMap1;
                           Integer var102 = var10;
                           BlockPos var109 = var112;
                           int var110 = var10;
                           Helper42 var107 = new Helper42(var109, var110, true);
                           Object var82 = var81.put(var102, var107);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static double method706(BlockPos var0) {
      return Helper114.method1971(var0, false);
   }

   public static boolean method438(BlockPos var0) {
      if (MINECRAFTCLIENT.world == null) {
         return false;
      }

      BlockState var8 = MINECRAFTCLIENT.world.getBlockState(var0);
      ClientWorld var13 = MINECRAFTCLIENT.world;
      boolean var11;
      if (var8.getHardness(var13, var0) < 0.0F) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   public boolean method603(BlockPos var1) {
      for (Helper42 var7 : this.concurrentHashMap.values()) {
         if (var7.getEntity713() != null && !var7.flag) {
            Vec3d var23 = var7.getEntity713().getEyePos();
            Vec3d var40 = var1.toCenterPos();
            if (!(var23.distanceTo(var40) > 7.0) && var7.blockPos.equals(var1)) {
               double var34 = var7.helper44.method720();
               double var43 = var7.doubleVal;
               if (var34 / var43 > 0.6000000238418579) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public Helper42 method707(BlockPos var1) {
      for (Helper42 var7 : this.concurrentHashMap.values()) {
         if (var7.getEntity713() != null && !var7.flag) {
            Vec3d var22 = var7.getEntity713().getEyePos();
            Vec3d var31 = var1.toCenterPos();
            if (!(var22.distanceTo(var31) > 7.0) && var7.blockPos.equals(var1)) {
               return var7;
            }
         }
      }

      return null;
   }

   public boolean method696(BlockPos var1) {
      boolean var7;
      if (!this.method708(var1)) {
         if (this.method711(var1)) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = true;
      }

      return var7;
   }

   public boolean method708(BlockPos var1) {
      return this.method709(var1, false);
   }

   public boolean method709(BlockPos var1, boolean var2) {
      Iterator var7;
      if (var2) {
         if (this.method711(var1)) {
            return true;
         }

         Manager16 var12 = this;
         ConcurrentHashMap var13 = var12.concurrentHashMap;
         Collection var14 = var13.values();
         Iterator var15 = var14.iterator();
         var7 = var15;
      } else {
         Manager16 var38 = this;
         ConcurrentHashMap var39 = var38.concurrentHashMap;
         Collection var40 = var39.values();
         Iterator var41 = var40.iterator();
         var7 = var41;
      }

      while (var7.hasNext()) {
         Helper42 var8 = (Helper42)var7.next();
         if (var8.getEntity713() != null && !var8.flag) {
            Vec3d var28 = var8.getEntity713().getEyePos();
            Vec3d var37 = var1.toCenterPos();
            if (!(var28.distanceTo(var37) > 7.0) && var8.blockPos.equals(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean method710(BlockPos var1, double var2) {
      SpeedMine var8 = SpeedMine.getSpeedMineModule1560();
      boolean var20;
      if (this.method711(var1) && var8 != null && var8.getHelper681575() != null) {
         if (var8.getHelper681575().method1591() > var2) {
            var20 = true;
         } else {
            var20 = false;
         }
      } else {
         var20 = false;
      }

      return var20;
   }

   public boolean method711(BlockPos var1) {
      SpeedMine var4 = SpeedMine.getSpeedMineModule1560();
      boolean var10;
      if (var4 != null && var4.isFlag84() && var4.method708(var1)) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }
}
