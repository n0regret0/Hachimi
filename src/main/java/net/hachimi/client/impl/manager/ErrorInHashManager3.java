package net.hachimi.client.impl.manager;

import io.netty.util.internal.ConcurrentSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.OBSIDIANOBSIDIANBEDROCKEnum;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.module.HoleESP;
import net.hachimi.client.util.EqualsHelper;
import net.hachimi.client.util.Helper125;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper36;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class ErrorInHashManager3 implements Interface30 {
   private final ExecutorService executorService;
   private Future<Set<EqualsHelper>> future;
   private Set<EqualsHelper> set;
   private static final String a = "Error in hash";

   public ErrorInHashManager3() {
      ExecutorService var6 = Executors.newFixedThreadPool(1);
      this.executorService = var6;
      ConcurrentSet var7 = new ConcurrentSet();
      this.set = var7;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var8 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var8 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (HoleESP.getHoleESPModule1655() != null && HoleESP.getHoleESPModule1655().isFlag84()) {
               Vec3d var24 = MINECRAFTCLIENT.player.getPos();
               List var22 = this.method599(var24);
               Helper36 var16 = new Helper36(this, var22);
               Helper36 var7 = var16;
               ExecutorService var19 = this.executorService;
               Helper36 var21 = var7;
               Future var20 = var19.submit(var21);
               this.future = var20;
            }
         }
      }
   }

   public List<BlockPos> method599(Vec3d var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var11 = var2;
      double var67 = HoleESP.getHoleESPModule1655().method138();
      double var12 = Math.ceil(Math.max(5.0, var67));
      double var14 = -var12;

      while (true) {
         double var32 = var14;
         double var69 = var12;
         if (!(var32 <= var69)) {
            return var11;
         }

         double var16 = -var12;

         while (true) {
            double var40 = var16;
            double var71 = var12;
            if (!(var40 <= var71)) {
               var14++;
               break;
            }

            double var18 = -var12;

            while (true) {
               double var51 = var18;
               double var75 = var12;
               if (!(var51 <= var75)) {
                  var16++;
                  break;
               }

               double var80 = var1.getX();
               double var5 = var14;
               int var84 = (int)(var80 + var5);
               double var88 = var1.getY();
               double var7 = var16;
               int var92 = (int)(var88 + var7);
               double var94 = var1.getZ();
               double var9 = var18;
               int var98 = (int)(var94 + var9);
               Vec3i var58 = new Vec3i(var84, var92, var98);
               Vec3i var20 = var58;
               Vec3i var85 = var20;
               BlockPos var59 = new BlockPos(var85);
               BlockPos var21 = var59;
               ArrayList var60 = var11;
               BlockPos var66 = var21;
               boolean var61 = var60.add(var66);
               var18++;
            }
         }
      }
   }

   public EqualsHelper method600(BlockPos var1) {
      int var24 = var1.getY();
      int var153 = MINECRAFTCLIENT.world.getBottomY();
      int var10;
      int var11;
      if (var24 == var153) {
         if (!Helper125.method603(var1)) {
            OBSIDIANOBSIDIANBEDROCKEnum var5 = OBSIDIANOBSIDIANBEDROCKEnum.VOID;
            BlockPos[] var257 = new BlockPos[0];
            return new EqualsHelper(var1, var5, var257);
         }

         byte var28 = 0;
         var10 = var28;
         byte var29 = 0;
         var11 = var29;
         BlockPos var30 = var1;
         boolean var31 = Helper134.method438(var30);
         if (!var31) {
            return null;
         }
      } else {
         byte var356 = 0;
         var10 = var356;
         byte var357 = 0;
         var11 = var357;
         BlockPos var358 = var1;
         boolean var359 = Helper134.method438(var358);
         if (!var359) {
            return null;
         }
      }

      BlockPos var12 = var1.add(-1, 0, 0);
      BlockPos var13 = var1.add(0, 0, -1);
      if (Helper125.method696(var12)) {
         var10++;
      } else if (Helper125.method603(var12)) {
         var11++;
      }

      if (Helper125.method696(var13)) {
         var10++;
      } else if (Helper125.method603(var13)) {
         var11++;
      }

      int var44 = var10;
      int var156 = var11;
      if (var44 + var156 < 2) {
         return null;
      }

      BlockPos var14;
      BlockPos var15;
      label237: {
         label236: {
            label235: {
               label248: {
                  label233: {
                     boolean var17;
                     label249: {
                        var14 = var1.add(0, 0, 1);
                        var15 = var1.add(1, 0, 0);
                        ClientWorld var52 = MINECRAFTCLIENT.world;
                        BlockPos var160 = var14;
                        boolean var16 = var52.isAir(var160);
                        ClientWorld var55 = MINECRAFTCLIENT.world;
                        BlockPos var161 = var15;
                        var17 = var55.isAir(var161);
                        if (var16) {
                           if (var17) {
                              BlockPos var344 = var1.add(1, 0, 1);
                              ClientWorld var126 = MINECRAFTCLIENT.world;
                              BlockPos var181 = var344;
                              if (!var126.isAir(var181)) {
                                 return null;
                              }

                              BlockPos[] var129 = new BlockPos[6];
                              BlockPos var242 = var1.add(-1, 0, 1);
                              var129[0] = var242;
                              BlockPos var244 = var1.add(0, 0, 2);
                              var129[1] = var244;
                              BlockPos var246 = var1.add(1, 0, 2);
                              var129[2] = var246;
                              BlockPos var248 = var1.add(2, 0, 1);
                              var129[3] = var248;
                              BlockPos var250 = var1.add(2, 0, 0);
                              var129[4] = var250;
                              BlockPos var252 = var1.add(1, 0, -1);
                              var129[5] = var252;
                              BlockPos[] var348 = var129;
                              BlockPos[] var350 = var348;
                              int var353 = var350.length;
                              byte var355 = 0;

                              while (true) {
                                 byte var134 = var355;
                                 int var182 = var353;
                                 if (var134 >= var182) {
                                    EqualsHelper var146;
                                    BlockPos var211;
                                    OBSIDIANOBSIDIANBEDROCKEnum var254;
                                    label165: {
                                       label164: {
                                          label163: {
                                             if (var10 != 8) {
                                                if (var11 == 8) {
                                                   var211 = var1;
                                                   int var367 = var10;
                                                   byte var371 = 8;
                                                   if (var367 == var371) {
                                                      break label164;
                                                   }
                                                   break label163;
                                                }

                                                int var143 = var10;
                                                int var186 = var11;
                                                if (var143 + var186 != 8) {
                                                   return null;
                                                }
                                             }

                                             var211 = var1;
                                             int var253 = var10;
                                             byte var284 = 8;
                                             if (var253 == var284) {
                                                break label164;
                                             }
                                          }

                                          if (var11 == 8) {
                                             var254 = OBSIDIANOBSIDIANBEDROCKEnum.BEDROCK;
                                          } else {
                                             var254 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK;
                                          }
                                          break label165;
                                       }

                                       var254 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN;
                                    }

                                    BlockPos[] var286 = new BlockPos[5];
                                    BlockPos var338 = var12;
                                    var286[0] = var338;
                                    BlockPos var339 = var13;
                                    var286[1] = var339;
                                    BlockPos var340 = var14;
                                    var286[2] = var340;
                                    BlockPos var341 = var15;
                                    var286[3] = var341;
                                    BlockPos var342 = var344;
                                    var286[4] = var342;
                                    var146 = new EqualsHelper(var211, var254, var286);
                                    EqualsHelper var351 = var146;
                                    EqualsHelper var147 = var351;
                                    BlockPos[] var188 = var348;
                                    boolean var148 = var147.method595(var188);
                                    return var351;
                                 }

                                 BlockPos[] var135 = var350;
                                 byte var183 = var355;
                                 BlockPos var23 = var135[var183];
                                 if (Helper125.method696(var23)) {
                                    var10++;
                                 } else if (Helper125.method603(var23)) {
                                    var11++;
                                 }

                                 var355 += 1;
                              }
                           }

                           boolean var59 = var16;
                           if (!var59) {
                              break label249;
                           }
                        } else {
                           boolean var360 = var16;
                           if (!var360) {
                              break label249;
                           }
                        }

                        if (Helper134.method438(var14)) {
                           BlockPos[] var63 = new BlockPos[4];
                           BlockPos var217 = var1.add(-1, 0, 1);
                           var63[0] = var217;
                           BlockPos var219 = var1.add(0, 0, 2);
                           var63[1] = var219;
                           BlockPos var221 = var1.add(1, 0, 1);
                           var63[2] = var221;
                           BlockPos var223 = var1.add(1, 0, 0);
                           var63[3] = var223;
                           BlockPos[] var18 = var63;
                           BlockPos[] var19 = var18;
                           int var20 = var19.length;
                           int var21 = 0;

                           while (true) {
                              int var68 = var21;
                              int var162 = var20;
                              if (var68 >= var162) {
                                 EqualsHelper var74;
                                 BlockPos var197;
                                 OBSIDIANOBSIDIANBEDROCKEnum var226;
                                 label181: {
                                    label180: {
                                       if (var10 != 6) {
                                          if (var11 != 6) {
                                             int var71 = var10;
                                             int var165 = var11;
                                             if (var71 + var165 != 6) {
                                                return null;
                                             }
                                          }

                                          var197 = var1;
                                          int var224 = var10;
                                          byte var262 = 6;
                                          if (var224 == var262) {
                                             break label180;
                                          }
                                       } else {
                                          var197 = var1;
                                          int var364 = var10;
                                          byte var368 = 6;
                                          if (var364 == var368) {
                                             break label180;
                                          }
                                       }

                                       if (var11 == 6) {
                                          var226 = OBSIDIANOBSIDIANBEDROCKEnum.BEDROCK;
                                       } else {
                                          var226 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK;
                                       }
                                       break label181;
                                    }

                                    var226 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN;
                                 }

                                 BlockPos[] var265 = new BlockPos[3];
                                 BlockPos var9 = var12;
                                 var265[0] = var9;
                                 BlockPos var329 = var13;
                                 var265[1] = var329;
                                 BlockPos var330 = var14;
                                 var265[2] = var330;
                                 var74 = new EqualsHelper(var197, var226, var265);
                                 EqualsHelper var345 = var74;
                                 EqualsHelper var75 = var345;
                                 BlockPos[] var167 = var18;
                                 boolean var76 = var75.method595(var167);
                                 return var345;
                              }

                              BlockPos[] var78 = var19;
                              int var168 = var21;
                              BlockPos var22 = var78[var168];
                              if (Helper125.method696(var22)) {
                                 var10++;
                              } else if (Helper125.method603(var22)) {
                                 var11++;
                              }

                              var21++;
                           }
                        }

                        boolean var84 = var17;
                        if (!var84) {
                           break label248;
                        }
                        break label233;
                     }

                     boolean var361 = var17;
                     if (!var361) {
                        break label248;
                     }
                  }

                  if (Helper134.method438(var15)) {
                     BlockPos[] var88 = new BlockPos[4];
                     BlockPos var228 = var1.add(0, 0, 1);
                     var88[0] = var228;
                     BlockPos var230 = var1.add(1, 0, 1);
                     var88[1] = var230;
                     BlockPos var232 = var1.add(2, 0, 0);
                     var88[2] = var232;
                     BlockPos var234 = var1.add(1, 0, -1);
                     var88[3] = var234;
                     BlockPos[] var343 = var88;
                     BlockPos[] var346 = var343;
                     int var349 = var346.length;
                     byte var352 = 0;

                     while (true) {
                        byte var93 = var352;
                        int var169 = var349;
                        if (var93 >= var169) {
                           EqualsHelper var105;
                           BlockPos var202;
                           OBSIDIANOBSIDIANBEDROCKEnum var256;
                           label197: {
                              label196: {
                                 if (var10 != 6) {
                                    if (var11 != 6) {
                                       int var102 = var10;
                                       int var173 = var11;
                                       if (var102 + var173 != 6) {
                                          return null;
                                       }
                                    }

                                    var202 = var1;
                                    int var235 = var10;
                                    byte var270 = 6;
                                    if (var235 == var270) {
                                       break label196;
                                    }
                                 } else {
                                    var202 = var1;
                                    int var365 = var10;
                                    byte var369 = 6;
                                    if (var365 == var369) {
                                       break label196;
                                    }
                                 }

                                 if (var11 == 6) {
                                    var256 = OBSIDIANOBSIDIANBEDROCKEnum.BEDROCK;
                                 } else {
                                    var256 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK;
                                 }
                                 break label197;
                              }

                              var256 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN;
                           }

                           BlockPos[] var273 = new BlockPos[3];
                           BlockPos var331 = var12;
                           var273[0] = var331;
                           BlockPos var332 = var13;
                           var273[1] = var332;
                           BlockPos var333 = var15;
                           var273[2] = var333;
                           var105 = new EqualsHelper(var202, var256, var273);
                           EqualsHelper var347 = var105;
                           EqualsHelper var106 = var347;
                           BlockPos[] var175 = var343;
                           boolean var107 = var106.method595(var175);
                           return var347;
                        }

                        BlockPos[] var94 = var346;
                        byte var170 = var352;
                        BlockPos var354 = var94[var170];
                        if (Helper125.method696(var354)) {
                           var10++;
                        } else if (Helper125.method603(var354)) {
                           var11++;
                        }

                        var352 += 1;
                     }
                  }

                  BlockPos var109 = var14;
                  boolean var110 = Helper125.method696(var109);
                  if (var110) {
                     break label236;
                  }
                  break label235;
               }

               BlockPos var362 = var14;
               boolean var363 = Helper125.method696(var362);
               if (var363) {
                  break label236;
               }
            }

            if (Helper125.method603(var14)) {
               var11++;
            }
            break label237;
         }

         var10++;
      }

      if (Helper125.method696(var15)) {
         var10++;
      } else if (Helper125.method603(var15)) {
         var11++;
      }

      EqualsHelper var118;
      BlockPos var203;
      OBSIDIANOBSIDIANBEDROCKEnum var239;
      label213: {
         label212: {
            if (var10 != 4) {
               if (var11 != 4) {
                  int var115 = var10;
                  int var178 = var11;
                  if (var115 + var178 != 4) {
                     return null;
                  }
               }

               var203 = var1;
               int var237 = var10;
               byte var274 = 4;
               if (var237 == var274) {
                  break label212;
               }
            } else {
               var203 = var1;
               int var366 = var10;
               byte var370 = 4;
               if (var366 == var370) {
                  break label212;
               }
            }

            if (var11 == 4) {
               var239 = OBSIDIANOBSIDIANBEDROCKEnum.BEDROCK;
            } else {
               var239 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK;
            }
            break label213;
         }

         var239 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN;
      }

      BlockPos[] var276 = new BlockPos[4];
      BlockPos var334 = var12;
      var276[0] = var334;
      BlockPos var335 = var13;
      var276[1] = var335;
      BlockPos var336 = var14;
      var276[2] = var336;
      BlockPos var337 = var15;
      var276[3] = var337;
      var118 = new EqualsHelper(var203, var239, var276);
      return var118;
   }

   public Set<EqualsHelper> getSet63() {
      if (this.future != null) {
         try {
            Set var11 = this.future.get();
            this.set = var11;
         } catch (Exception var12) {
         }
      }

      return this.set;
   }
}
