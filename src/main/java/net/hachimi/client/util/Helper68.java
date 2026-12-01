package net.hachimi.client.util;

import java.util.List;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.enums.DisablerNewDisablerEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.impl.event.ClientEvent22;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.AutoAnchor;
import net.hachimi.client.impl.module.Blink;
import net.hachimi.client.impl.module.MainHand;
import net.hachimi.client.impl.module.SpeedMine;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LadderBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class Helper68 {
   public BlockPos blockPos;
   public float floatVal;
   public float floatVal1;
   public float floatVal2;
   public boolean flag;
   public boolean flag3;
   public ItemStack itemStack;
   public int intVal;
   public int intVal4 = -1;
   public int intVal5;
   public BlockState blockState;
   public int intVal6;
   public int intVal7;
   public int intVal8;
   public boolean flag9;
   public double doubleVal;
   final SpeedMine speedMineModule;

   public float method1591() {
      return this.floatVal2;
   }

   public Helper68(SpeedMine var1, BlockPos var2, int var3, float var4) {
      this.speedMineModule = var1;
      this.blockPos = var2;
      this.intVal = var3;
      this.floatVal = var4;
   }

   public void execute1592() {
      if (Blink.isFlag87()) {
         if (this.flag3) {
            this.execute1594();
         }
      } else {
         label140: {
            label127: {
               label126: {
                  label125: {
                     label124: {
                        label123: {
                           label122: {
                              label133: {
                                 label120: {
                                    label137: {
                                       if (this.speedMineModule.config16.getValue() && !Interface30.MINECRAFTCLIENT.player.isOnGround()) {
                                          ClientWorld var4 = Interface30.MINECRAFTCLIENT.world;
                                          BlockPos var5 = Interface30.MINECRAFTCLIENT.player.getBlockPos();
                                          ClientWorld var20 = var4;
                                          BlockPos var2 = var5;
                                          if (!(var20.getBlockState(var2).getBlock() instanceof LadderBlock)) {
                                             break label124;
                                          }

                                          Helper68 var113 = this;
                                          SpeedMine var114 = var113.speedMineModule;
                                          Config var115 = var114.config17;
                                          Object var116 = var115.getValue();
                                          Boolean var117 = (Boolean)var116;
                                          boolean var118 = var117;
                                          if (!var118) {
                                             break label137;
                                          }
                                       } else {
                                          Helper68 var39 = this;
                                          SpeedMine var40 = var39.speedMineModule;
                                          Config var41 = var40.config17;
                                          Object var42 = var41.getValue();
                                          Boolean var43 = (Boolean)var42;
                                          boolean var44 = var43;
                                          if (!var44) {
                                             break label137;
                                          }
                                       }

                                       if (Interface30.MINECRAFTCLIENT.player.isFallFlying()) {
                                          break label124;
                                       }

                                       Helper68 var48 = this;
                                       SpeedMine var49 = var48.speedMineModule;
                                       Config var50 = var49.config18;
                                       Object var51 = var50.getValue();
                                       Boolean var52 = (Boolean)var51;
                                       boolean var53 = var52;
                                       if (!var53) {
                                          break label133;
                                       }
                                       break label120;
                                    }

                                    Helper68 var119 = this;
                                    SpeedMine var120 = var119.speedMineModule;
                                    Config var121 = var120.config18;
                                    Object var122 = var121.getValue();
                                    Boolean var123 = (Boolean)var122;
                                    boolean var124 = var123;
                                    if (!var124) {
                                       break label133;
                                    }
                                 }

                                 if (Interface30.MINECRAFTCLIENT.player.isInFluid()) {
                                    break label124;
                                 }

                                 Helper68 var57 = this;
                                 SpeedMine var58 = var57.speedMineModule;
                                 Config var59 = var58.x;
                                 Object var60 = var59.getValue();
                                 Boolean var61 = (Boolean)var60;
                                 boolean var62 = var61;
                                 if (var62) {
                                    break label123;
                                 }
                                 break label122;
                              }

                              Helper68 var125 = this;
                              SpeedMine var126 = var125.speedMineModule;
                              Config var127 = var126.x;
                              Object var128 = var127.getValue();
                              Boolean var129 = (Boolean)var128;
                              boolean var130 = var129;
                              if (var130) {
                                 break label123;
                              }
                           }

                           if (!this.speedMineModule.getBoolean814()) {
                              Helper68 var66 = this;
                              SpeedMine var67 = var66.speedMineModule;
                              boolean var68 = var67.flag4;
                              if (!var68) {
                                 break label140;
                              }
                              break label125;
                           }
                           break label124;
                        }

                        Helper68 var131 = this;
                        SpeedMine var132 = var131.speedMineModule;
                        boolean var133 = var132.flag4;
                        if (!var133) {
                           break label140;
                        }
                        break label125;
                     }

                     Helper68 var111 = this;
                     boolean var112 = var111.flag3;
                     if (var112) {
                        break label127;
                     }
                     break label126;
                  }

                  Helper68 var24 = this;
                  boolean var25 = var24.flag3;
                  if (var25) {
                     break label127;
                  }
               }

               if (!this.speedMineModule.isFlag764() && !this.speedMineModule.config15.getValue()) {
                  this.execute1593();
               }
            }

            if (this.flag3) {
               this.execute1594();
            }

            return;
         }

         if (!this.flag3 && !this.speedMineModule.isFlag764()) {
            this.execute1593();
         }

         if (this.flag3) {
            this.execute1594();
         }

         if (this.floatVal2 >= 1.0F && !SpeedMine.method603(this.blockPos)) {
            ClientWorld var85 = Interface30.MINECRAFTCLIENT.world;
            BlockPos var105 = this.blockPos;
            if (!var85.isAir(var105)) {
               AutoAnchor var109 = AutoAnchor.getAutoAnchorModule995();
               BlockPos var99;
               if (var109 != null) {
                  if (var109.data13 != null) {
                     var99 = var109.data13.w();
                  } else {
                     var99 = null;
                  }
               } else {
                  var99 = null;
               }

               BlockPos var110 = var99;
               if (var110 != null) {
                  BlockPos var95 = this.blockPos;
                  BlockPos var106 = var110;
                  if (!var95.equals(var106)) {
                     Helper68 var97 = this;
                     var97.execute1595();
                  }
               } else {
                  Helper68 var134 = this;
                  var134.execute1595();
               }
            }
         }

         int var108 = this.intVal8 + 1;
         this.intVal8 = var108;
         return;
      }
   }

   public void execute1593() {
      ClientWorld var104 = Interface30.MINECRAFTCLIENT.world;
      BlockPos var134 = this.blockPos;
      BlockState var105 = var104.getBlockState(var134);
      this.blockState = var105;
      BlockPos var15 = this.blockPos;
      double var111 = this.speedMineModule.r.getValue();
      Direction var8 = Helper144.method2180(var15, var111);
      if (var8 != null) {
         if (this.blockState.isAir()) {
            if (!this.speedMineModule.a.getValue()) {
               return;
            }

            this.flag9 = true;
         }

         if (!SpeedMine.method940(this.blockState)) {
            label59: {
               AntiCheat var9 = AntiCheat.getAntiCheatModule756();
               if (var9 != null) {
                  if (var9.isFlag790()) {
                     return;
                  }

                  Helper68 var35 = this;
                  SpeedMine var36 = var35.speedMineModule;
                  Config var37 = var36.c;
                  Object var38 = var37.getValue();
                  Boolean var39 = (Boolean)var38;
                  boolean var40 = var39;
                  if (!var40) {
                     break label59;
                  }
               } else {
                  Helper68 var148 = this;
                  SpeedMine var149 = var148.speedMineModule;
                  Config var150 = var149.c;
                  Object var151 = var150.getValue();
                  Boolean var152 = (Boolean)var151;
                  boolean var153 = var152;
                  if (!var153) {
                     break label59;
                  }
               }

               BlockPos var42 = this.blockPos;
               Direction var114 = var8;
               Helper110.method1961(var42, var114);
            }

            Object var46 = this.speedMineModule.config11.getValue();
            DisablerNewDisablerEnum var115 = DisablerNewDisablerEnum.Disabler;
            if (var46 == var115) {
               Direction var10 = var8;
               SingleplayerManager var48 = Managers.singleplayerManager;
               Direction var135 = var10;
               var48.setValue614(var2 -> this.method1607(var135, var2));
            }

            ScreenHotbarEnum var143 = this.speedMineModule.l.getValue();
            int var11 = Helper126.method76();
            Direction var12 = var8;
            SingleplayerManager var56 = Managers.singleplayerManager;
            Direction var136 = var12;
            var56.setValue614(var2 -> this.method1606(var136, var2));
            Object var60 = this.speedMineModule.config11.getValue();
            DisablerNewDisablerEnum var120 = DisablerNewDisablerEnum.NewDisabler;
            if (var60 == var120) {
               Managers.singleplayerManager.setValue614(var0 -> {
                  Action var2 = Action.START_DESTROY_BLOCK;
                  BlockPos var3 = SpeedMine.method1538();
                  Direction var4x = Direction.UP;
                  return new PlayerActionC2SPacket(var2, var3, var4x, var0);
               });
            }

            if (this.speedMineModule.f.getValue()) {
               Direction var13 = var8;
               SingleplayerManager var69 = Managers.singleplayerManager;
               Direction var137 = var13;
               var69.setValue614(var2 -> this.method1604(var137, var2));
               if (this.speedMineModule.helper68 != null) {
                  if (this.speedMineModule.helper68.flag) {
                     Helper68 var77 = this;
                     SpeedMine var78 = var77.speedMineModule;
                     Helper68 var4 = this;
                     SpeedMine var140 = var4.speedMineModule;
                     Helper68 var5 = this;
                     BlockPos var141 = var5.blockPos;
                     Helper68 var6 = this;
                     int var142 = var6.intVal;
                     float var7 = 1.0F;
                     Helper68 var124 = new Helper68(var140, var141, var142, var7);
                     var78.helper68 = var124;
                     Helper68 var79 = this;
                     SpeedMine var80 = var79.speedMineModule;
                     Helper68 var81 = var80.helper68;
                     boolean var125 = true;
                     var81.flag3 = var125;
                  }
               } else {
                  Helper68 var154 = this;
                  SpeedMine var155 = var154.speedMineModule;
                  Helper68 var144 = this;
                  SpeedMine var161 = var144.speedMineModule;
                  Helper68 var145 = this;
                  BlockPos var162 = var145.blockPos;
                  Helper68 var146 = this;
                  int var163 = var146.intVal;
                  float var147 = 1.0F;
                  Helper68 var159 = new Helper68(var161, var162, var163, var147);
                  var155.helper68 = var159;
                  Helper68 var156 = this;
                  SpeedMine var157 = var156.speedMineModule;
                  Helper68 var158 = var157.helper68;
                  boolean var160 = true;
                  var158.flag3 = var160;
               }
            }

            if (this.speedMineModule.config11.getValue().isFlag1588() && this.intVal4 != -1) {
               ScreenHotbarEnum var90 = var143;
               int var128 = this.intVal4;
               int var138 = var11;
               boolean var91 = var90.swapTo(var128, var138);
               NormalPacketEnum6 var96 = this.speedMineModule.q.getValue();
               Hand var129 = Hand.MAIN_HAND;
               var96.swing(var129);
               ScreenHotbarEnum var97 = var143;
               int var131 = this.intVal4;
               int var139 = var11;
               var97.swapBack(var131, var139);
            } else {
               NormalPacketEnum6 var103 = this.speedMineModule.q.getValue();
               Hand var133 = Hand.MAIN_HAND;
               var103.swing(var133);
            }

            this.flag3 = true;
         }
      }
   }

   public void execute1594() {
      int var97 = this.intVal6 + 1;
      this.intVal6 = var97;
      float var99 = this.floatVal2;
      this.floatVal1 = var99;
      Object var100 = null;
      this.itemStack = (ItemStack)var100;
      ClientWorld var102 = Interface30.MINECRAFTCLIENT.world;
      BlockPos var154 = this.blockPos;
      BlockState var103 = var102.getBlockState(var154);
      this.blockState = var103;
      if (this.blockState.isAir()) {
         this.intVal7 = 0;
         if (!this.flag9) {
            if (!this.speedMineModule.h.getValue()) {
               this.flag3 = false;
               this.floatVal2 = 0.0F;
               this.floatVal1 = 0.0F;
               this.intVal6 = 0;
            }

            this.flag = true;
         }
      }

      int[] var32 = Helper67.ARRAY;
      int var115 = this.speedMineModule.l.getValue().ordinal();
      switch (var32[var115]) {
         case 1:
            BlockState var156 = this.blockState;
            int var117 = this.method1600(var156);
            this.intVal4 = var117;
            break;
         case 2:
            BlockState var175 = this.blockState;
            int var152 = this.method1598(var175);
            this.intVal4 = var152;
            break;
         case 3:
            BlockState var173 = this.blockState;
            int var150 = this.method1599(var173);
            this.intVal4 = var150;
      }

      int var121 = Interface30.MINECRAFTCLIENT.player.currentScreenHandler.syncId;
      this.intVal5 = var121;
      if (this.itemStack == null) {
         ItemStack var124 = this.speedMineModule.getItemStack370();
         this.itemStack = var124;
      }

      if (this.flag3 && !this.blockState.isAir() && !SpeedMine.method940(this.blockState)) {
         ClientPlayerEntity var48 = Interface30.MINECRAFTCLIENT.player;
         ItemStack var126 = this.itemStack;
         BlockState var158 = this.blockState;
         boolean var187;
         if (!Interface30.MINECRAFTCLIENT.player.isOnGround()) {
            if (!this.speedMineModule.config9.getValue()) {
               var187 = true;
            } else {
               var187 = false;
            }
         } else {
            var187 = true;
         }

         boolean var199;
         if (Interface30.MINECRAFTCLIENT.player.isFallFlying()) {
            if (this.speedMineModule.config10.getValue()) {
               var199 = true;
            } else {
               var199 = false;
            }
         } else {
            var199 = false;
         }

         boolean var201 = Interface30.MINECRAFTCLIENT.player.isSubmergedInWater();
         float var49 = SpeedMine.method1570(var48, var126, var158, var187, var199, var201);
         float var128 = this.floatVal;
         float var8 = var49 / var128;
         float var129 = this.floatVal2;
         float var159 = var8;
         float var130 = var129 + var159;
         this.floatVal2 = var130;
         float var161 = this.floatVal2;
         float var132 = Math.min(1.0F, var161);
         this.floatVal2 = var132;
         double var54 = this.doubleVal;
         ClientPlayerEntity var163 = Interface30.MINECRAFTCLIENT.player;
         ItemStack var185 = this.itemStack;
         BlockState var197 = this.blockState;
         boolean var204 = Interface30.MINECRAFTCLIENT.player.isOnGround();
         boolean var207 = Interface30.MINECRAFTCLIENT.player.isFallFlying();
         boolean var209 = Interface30.MINECRAFTCLIENT.player.isSubmergedInWater();
         double var165 = SpeedMine.method1570(var163, var185, var197, var204, var207, var209);
         double var9 = Math.max(var54, var165);
         double var58 = var9;
         double var168 = this.doubleVal;
         if (var58 > var168) {
            double var133 = var9;
            this.doubleVal = var133;
            if (this.speedMineModule.config11.getValue().isFlag1588()) {
               NormalPacketEnum6 var72 = this.speedMineModule.q.getValue();
               Hand var135 = Hand.MAIN_HAND;
               var72.swing(var135);
            }
         }

         if (this.flag && this.speedMineModule.h.getValue()) {
            this.floatVal2 = 1.0F;
            this.flag9 = false;
         } else {
            ClientPlayerEntity var84 = Interface30.MINECRAFTCLIENT.player;
            ItemStack var139 = this.itemStack;
            BlockState var171 = this.blockState;
            float var85 = SpeedMine.method1570(var84, var139, var171, true, false, false);
            float var141 = this.floatVal;
            float var86 = var85 / var141;
            float var144 = this.intVal6;
            float var11 = var86 * var144;
            float var88 = var11;
            float var146 = this.floatVal2;
            if (!(var88 < var146)) {
               if (this.flag9) {
                  Helper68 var92 = this;
                  float var147 = var11;
                  var92.floatVal2 = var147;
                  Helper68 var93 = this;
                  boolean var148 = false;
                  var93.flag9 = var148;
               }
            } else {
               Helper68 var210 = this;
               float var212 = var11;
               var210.floatVal2 = var212;
               Helper68 var211 = this;
               boolean var213 = false;
               var211.flag9 = var213;
            }
         }
      }
   }

   public void execute1595() {
      SpeedMine var18 = this.speedMineModule;
      ClientWorld var236 = Interface30.MINECRAFTCLIENT.world;
      BlockPos var309 = this.blockPos;
      Block var238 = var236.getBlockState(var309).getBlock();
      if (var18.method1212(var238)) {
         Direction var345;
         label116: {
            label104:
            if (this.speedMineModule.config11.getValue().isFlag1588()) {
               if (this.flag) {
                  if (this.speedMineModule.h.getValue()) {
                     break label104;
                  }

                  double var34 = 1.0;
                  Helper68 var310 = this;
                  double var311 = var310.doubleVal;
                  double var36 = var34 / var311;
                  double var38 = Math.ceil(var36);
                  double var313 = 50.0;
                  double var40 = var38 * var313;
                  double var7 = var40;
                  long var42 = System.currentTimeMillis();
                  Helper68 var315 = this;
                  SpeedMine var316 = var315.speedMineModule;
                  long var317 = var316.longVal3;
                  long var44 = var42 - var317;
                  double var46 = var44;
                  double var10 = var46;
                  double var48 = var7;
                  double var319 = var10;
                  double var50 = var48 - var319;
                  double var321 = 25.0;
                  double var419;
                  int var52 = (var419 = var50 - var321) == 0.0 ? 0 : (var419 < 0.0 ? -1 : 1);
                  if (var52 >= 0) {
                     return;
                  }
               } else {
                  double var359 = 1.0;
                  Helper68 var406 = this;
                  double var407 = var406.doubleVal;
                  double var360 = var359 / var407;
                  double var361 = Math.ceil(var360);
                  double var408 = 50.0;
                  double var362 = var361 * var408;
                  double var355 = var362;
                  long var363 = System.currentTimeMillis();
                  Helper68 var409 = this;
                  SpeedMine var410 = var409.speedMineModule;
                  long var411 = var410.longVal3;
                  long var364 = var363 - var411;
                  double var365 = var364;
                  double var356 = var365;
                  double var366 = var355;
                  double var412 = var356;
                  double var367 = var366 - var412;
                  double var413 = 25.0;
                  double var420;
                  int var368 = (var420 = var367 - var413) == 0.0 ? 0 : (var420 < 0.0 ? -1 : 1);
                  if (var368 >= 0) {
                     return;
                  }
               }

               Helper68 var369 = this;
               BlockPos var370 = var369.blockPos;
               Helper68 var390 = this;
               SpeedMine var391 = var390.speedMineModule;
               Config var392 = var391.r;
               Object var393 = var392.getValue();
               Double var394 = (Double)var393;
               double var395 = var394;
               Direction var371 = Helper144.method2180(var370, var395);
               var345 = var371;
               Direction var372 = var345;
               if (var372 == null) {
                  return;
               }
               break label116;
            }

            Helper68 var53 = this;
            BlockPos var54 = var53.blockPos;
            Helper68 var239 = this;
            SpeedMine var240 = var239.speedMineModule;
            Config var241 = var240.r;
            Object var242 = var241.getValue();
            Double var243 = (Double)var242;
            double var244 = var243;
            Direction var55 = Helper144.method2180(var54, var244);
            var345 = var55;
            Direction var56 = var345;
            if (var56 == null) {
               return;
            }
         }

         BlockPos var324 = this.blockPos;
         Direction var4 = var345;
         ClientEvent22 var57 = new ClientEvent22(var324, var4);
         ClientEvent22 var9 = var57;
         ClientEvent22 var58 = var9;
         StageEvent.EventStage var246 = StageEvent.EventStage.PRE;
         var58.setStage(var246);
         EventBus var59 = EventBus.INSTANCE;
         ClientEvent22 var247 = var9;
         boolean var60 = var59.dispatch(var247);
         if (!var9.isCanceled()) {
            int var346 = this.intVal4;
            if (var346 == -1) {
               if (this.speedMineModule.b.getValue()) {
                  BlockPos var73 = this.blockPos;
                  Direction var249 = var345;
                  Helper110.method1961(var73, var249);
               }

               int var251 = this.intVal7 + 1;
               this.intVal7 = var251;
               Direction var12 = var345;
               SingleplayerManager var76 = Managers.singleplayerManager;
               Direction var326 = var12;
               var76.setValue614(var2 -> this.method1603(var326, var2));
               NormalPacketEnum6 var81 = this.speedMineModule.q.getValue();
               Hand var254 = Hand.MAIN_HAND;
               var81.swing(var254);
               SpeedMine var83 = this.speedMineModule;
               BlockPos var256 = this.blockPos;
               var83.setValue974(var256);
               BlockPos var328 = this.blockPos;
               Direction var341 = var345;
               ClientEvent22 var84 = new ClientEvent22(var328, var341);
               ClientEvent22 var13 = var84;
               ClientEvent22 var85 = var13;
               StageEvent.EventStage var257 = StageEvent.EventStage.POST;
               var85.setStage(var257);
               EventBus var86 = EventBus.INSTANCE;
               ClientEvent22 var258 = var13;
               boolean var87 = var86.dispatch(var258);
            } else {
               int var270 = var346;
               if (!this.method1597(var270)) {
                  if (this.speedMineModule.runnable != null) {
                     this.speedMineModule.flag = true;
                     this.speedMineModule.runnable.run();
                     this.speedMineModule.flag = false;
                  }

                  ScreenHotbarEnum var347 = this.speedMineModule.l.getValue();
                  int var349 = Helper126.method76();
                  if (!this.speedMineModule.k.getValue()) {
                     this.intVal8 = 0;
                     ScreenHotbarEnum var128 = var347;
                     int var274 = var346;
                     int var329 = var349;
                     boolean var129 = var128.swapTo(var274, var329);
                     if (this.speedMineModule.b.getValue()) {
                        BlockPos var137 = this.blockPos;
                        Direction var275 = var345;
                        Helper110.method1961(var137, var275);
                     }

                     int var277 = this.intVal7 + 1;
                     this.intVal7 = var277;
                     Direction var14 = var345;
                     SingleplayerManager var140 = Managers.singleplayerManager;
                     Direction var331 = var14;
                     var140.setValue614(var2 -> this.method1603(var331, var2));
                     ScreenHotbarEnum var141 = var347;
                     int var280 = var346;
                     int var332 = var349;
                     var141.swapBack(var280, var332);
                     NormalPacketEnum6 var146 = this.speedMineModule.q.getValue();
                     Hand var281 = Hand.MAIN_HAND;
                     var146.swing(var281);
                     SpeedMine.HELPER98.execute1919();
                     List var148 = SpeedMine.LIST;
                     BlockPos var283 = this.blockPos;
                     boolean var149 = var148.add(var283);
                     SpeedMine var151 = this.speedMineModule;
                     BlockPos var285 = this.blockPos;
                     var151.setValue974(var285);
                     BlockPos var334 = this.blockPos;
                     Direction var342 = var345;
                     ClientEvent22 var152 = new ClientEvent22(var334, var342);
                     ClientEvent22 var15 = var152;
                     ClientEvent22 var153 = var15;
                     StageEvent.EventStage var286 = StageEvent.EventStage.POST;
                     var153.setStage(var286);
                     EventBus var154 = EventBus.INSTANCE;
                     ClientEvent22 var287 = var15;
                     boolean var155 = var154.dispatch(var287);
                  } else if (!this.speedMineModule.j.getValue()) {
                     if (MainHand.getMainHandModule1189() != null) {
                        if (!MainHand.getMainHandModule1189().isFlag87()) {
                           ScreenHotbarEnum var165 = var347;
                           int var288 = var346;
                           int var335 = var349;
                           boolean var166 = var165.swapTo(var288, var335);
                           Helper68 var167 = this;
                           int var168 = var167.intVal5;
                           int var351 = var168;
                           Helper68 var169 = this;
                           byte var289 = 0;
                           var169.intVal8 = var289;
                           int var170 = var349;
                           int var352 = var170;
                           int var171 = var346;
                           int var16 = var171;
                           ScreenHotbarEnum var172 = var347;
                           ScreenHotbarEnum var17 = var172;
                           Helper68 var173 = this;
                           SpeedMine var174 = var173.speedMineModule;
                           Helper68 var290 = this;
                           int var336 = var351;
                           ScreenHotbarEnum var343 = var17;
                           int var5 = var16;
                           int var6 = var352;
                           Runnable var291 = () -> this.method1602(var336, var343, var5, var6);
                           var174.runnable = var291;
                           Helper68 var175 = this;
                           SpeedMine var176 = var175.speedMineModule;
                           boolean var292 = false;
                           var176.flag1 = var292;
                        }
                     } else {
                        ScreenHotbarEnum var378 = var347;
                        int var401 = var346;
                        int var414 = var349;
                        boolean var379 = var378.swapTo(var401, var414);
                        Helper68 var380 = this;
                        int var381 = var380.intVal5;
                        int var417 = var381;
                        Helper68 var382 = this;
                        byte var402 = 0;
                        var382.intVal8 = var402;
                        int var383 = var349;
                        int var418 = var383;
                        int var384 = var346;
                        int var357 = var384;
                        ScreenHotbarEnum var385 = var347;
                        ScreenHotbarEnum var358 = var385;
                        Helper68 var386 = this;
                        SpeedMine var387 = var386.speedMineModule;
                        Helper68 var403 = this;
                        int var415 = var417;
                        ScreenHotbarEnum var416 = var358;
                        int var353 = var357;
                        int var354 = var418;
                        Runnable var404 = () -> this.method1602(var415, var416, var353, var354);
                        var387.runnable = var404;
                        Helper68 var388 = this;
                        SpeedMine var389 = var388.speedMineModule;
                        boolean var405 = false;
                        var389.flag1 = var405;
                     }
                  }
               } else {
                  this.intVal8 = 0;
                  if (this.speedMineModule.b.getValue()) {
                     BlockPos var185 = this.blockPos;
                     Direction var294 = var345;
                     Helper110.method1961(var185, var294);
                  }

                  int var296 = this.intVal7 + 1;
                  this.intVal7 = var296;
                  if (this.speedMineModule.config11.getValue().isFlag1588()) {
                     NormalPacketEnum6 var197 = this.speedMineModule.q.getValue();
                     Hand var297 = Hand.MAIN_HAND;
                     var197.swing(var297);
                  }

                  Direction var348 = var345;
                  SingleplayerManager var199 = Managers.singleplayerManager;
                  Direction var338 = var348;
                  var199.setValue614(var2 -> this.method1603(var338, var2));
                  NormalPacketEnum6 var204 = this.speedMineModule.q.getValue();
                  Hand var300 = Hand.MAIN_HAND;
                  var204.swing(var300);
                  SpeedMine.HELPER98.execute1919();
                  List var206 = SpeedMine.LIST;
                  BlockPos var302 = this.blockPos;
                  boolean var207 = var206.add(var302);
                  if (!this.speedMineModule.flag1 && this.speedMineModule.runnable != null) {
                     this.speedMineModule.runnable.run();
                  }

                  SpeedMine var218 = this.speedMineModule;
                  BlockPos var304 = this.blockPos;
                  var218.setValue974(var304);
                  BlockPos var340 = this.blockPos;
                  Direction var344 = var345;
                  ClientEvent22 var219 = new ClientEvent22(var340, var344);
                  ClientEvent22 var350 = var219;
                  ClientEvent22 var220 = var350;
                  StageEvent.EventStage var305 = StageEvent.EventStage.POST;
                  var220.setStage(var305);
                  EventBus var221 = EventBus.INSTANCE;
                  ClientEvent22 var306 = var350;
                  boolean var222 = var221.dispatch(var306);
               }
            }

            int var89 = this.intVal7;
            int var264 = this.speedMineModule.g.getValue();
            if (var89 > var264) {
               if (this.speedMineModule.h.getValue()) {
                  if (!this.flag) {
                     Helper68 var98 = this;
                     boolean var265 = false;
                     var98.flag3 = var265;
                     Helper68 var99 = this;
                     byte var266 = 0;
                     var99.intVal6 = var266;
                     Helper68 var100 = this;
                     byte var267 = 0;
                     var100.intVal7 = var267;
                     Helper68 var101 = this;
                     float var268 = 0.0F;
                     var101.floatVal2 = var268;
                     Helper68 var102 = this;
                     float var269 = 0.0F;
                     var102.floatVal1 = var269;
                  }
               } else {
                  Helper68 var373 = this;
                  boolean var396 = false;
                  var373.flag3 = var396;
                  Helper68 var374 = this;
                  byte var397 = 0;
                  var374.intVal6 = var397;
                  Helper68 var375 = this;
                  byte var398 = 0;
                  var375.intVal7 = var398;
                  Helper68 var376 = this;
                  float var399 = 0.0F;
                  var376.floatVal2 = var399;
                  Helper68 var377 = this;
                  float var400 = 0.0F;
                  var377.floatVal1 = var400;
               }
            }
         } else if (!this.speedMineModule.flag1 && this.speedMineModule.runnable != null) {
            this.speedMineModule.flag = true;
            this.speedMineModule.runnable.run();
            this.speedMineModule.flag = false;
         }
      }
   }

   public boolean isFlag1596() {
      if (this.flag) {
         return true;
      }

      label99:
      if (this.floatVal2 >= 1.0F) {
         if (this.intVal4 != -1) {
            int var111 = this.intVal4;
            if (!this.method1597(var111)) {
               if (this.speedMineModule.d.getValue()) {
                  if (this.speedMineModule.runnable != null) {
                     Helper68 var148 = this;
                     byte var189 = 0;
                     var148.intVal7 = var189;
                     return false;
                  }

                  label89: {
                     label116: {
                        label87: {
                           label117: {
                              if (this.speedMineModule.config16.getValue()) {
                                 if (!Interface30.MINECRAFTCLIENT.player.isOnGround()) {
                                    ClientWorld var7 = Interface30.MINECRAFTCLIENT.world;
                                    BlockPos var8 = Interface30.MINECRAFTCLIENT.player.getBlockPos();
                                    ClientWorld var48 = var7;
                                    BlockPos var113 = var8;
                                    if (!(var48.getBlockState(var113).getBlock() instanceof LadderBlock)) {
                                       return false;
                                    }
                                 }

                                 Helper68 var53 = this;
                                 SpeedMine var54 = var53.speedMineModule;
                                 Config var55 = var54.config17;
                                 Object var56 = var55.getValue();
                                 Boolean var57 = (Boolean)var56;
                                 boolean var58 = var57;
                                 if (!var58) {
                                    break label117;
                                 }
                              } else {
                                 Helper68 var149 = this;
                                 SpeedMine var150 = var149.speedMineModule;
                                 Config var151 = var150.config17;
                                 Object var152 = var151.getValue();
                                 Boolean var153 = (Boolean)var152;
                                 boolean var154 = var153;
                                 if (!var154) {
                                    break label117;
                                 }
                              }

                              if (Interface30.MINECRAFTCLIENT.player.isFallFlying()) {
                                 return false;
                              }

                              Helper68 var62 = this;
                              SpeedMine var63 = var62.speedMineModule;
                              Config var64 = var63.config18;
                              Object var65 = var64.getValue();
                              Boolean var66 = (Boolean)var65;
                              boolean var67 = var66;
                              if (!var67) {
                                 break label116;
                              }
                              break label87;
                           }

                           Helper68 var155 = this;
                           SpeedMine var156 = var155.speedMineModule;
                           Config var157 = var156.config18;
                           Object var158 = var157.getValue();
                           Boolean var159 = (Boolean)var158;
                           boolean var160 = var159;
                           if (!var160) {
                              break label116;
                           }
                        }

                        if (Interface30.MINECRAFTCLIENT.player.isInFluid()) {
                           return false;
                        }

                        MinecraftClient var71 = Interface30.MINECRAFTCLIENT;
                        ClientPlayerEntity var72 = var71.player;
                        boolean var73 = var72.isUsingItem();
                        if (var73) {
                           return false;
                        }
                        break label89;
                     }

                     MinecraftClient var161 = Interface30.MINECRAFTCLIENT;
                     ClientPlayerEntity var162 = var161.player;
                     boolean var163 = var162.isUsingItem();
                     if (var163) {
                        return false;
                     }
                  }

                  if (!Blink.isFlag87() && !this.speedMineModule.flag4) {
                     if (MainHand.getMainHandModule1189() != null) {
                        if (MainHand.getMainHandModule1189().isFlag87()) {
                           return false;
                        }

                        Helper68 var81 = this;
                        SpeedMine var82 = var81.speedMineModule;
                        Config var83 = var82.l;
                        Object var84 = var83.getValue();
                        ScreenHotbarEnum var85 = (ScreenHotbarEnum)var84;
                        ScreenHotbarEnum var137 = var85;
                        int var86 = Helper126.method76();
                        int var138 = var86;
                        Helper68 var87 = this;
                        int var88 = var87.intVal4;
                        int var9 = var88;
                        ScreenHotbarEnum var89 = var137;
                        int var114 = var9;
                        int var3 = var138;
                        boolean var90 = var89.swapTo(var114, var3);
                        Helper68 var91 = this;
                        int var92 = var91.intVal5;
                        int var10 = var92;
                        int var93 = var138;
                        int var11 = var93;
                        int var94 = var9;
                        int var12 = var94;
                        ScreenHotbarEnum var95 = var137;
                        ScreenHotbarEnum var13 = var95;
                        Helper68 var96 = this;
                        SpeedMine var97 = var96.speedMineModule;
                        Helper68 var115 = this;
                        int var134 = var10;
                        ScreenHotbarEnum var4 = var13;
                        int var5 = var12;
                        int var6 = var11;
                        Runnable var116 = () -> this.method1601(var134, var4, var5, var6);
                        var97.runnable = var116;
                        Helper68 var98 = this;
                        SpeedMine var99 = var98.speedMineModule;
                        boolean var117 = true;
                        var99.flag1 = var117;
                        Helper68 var100 = this;
                        int var118 = var100.intVal7;
                        byte var135 = 1;
                        int var119 = var118 + var135;
                        var100.intVal7 = var119;
                        Helper68 var101 = this;
                        int var102 = var101.intVal7;
                        Helper68 var120 = this;
                        SpeedMine var121 = var120.speedMineModule;
                        Config var122 = var121.e;
                        Object var123 = var122.getValue();
                        Integer var124 = (Integer)var123;
                        int var125 = var124;
                        if (var102 > var125) {
                           return true;
                        }
                     } else {
                        Helper68 var164 = this;
                        SpeedMine var165 = var164.speedMineModule;
                        Config var166 = var165.l;
                        Object var167 = var166.getValue();
                        ScreenHotbarEnum var168 = (ScreenHotbarEnum)var167;
                        ScreenHotbarEnum var213 = var168;
                        int var169 = Helper126.method76();
                        int var214 = var169;
                        Helper68 var170 = this;
                        int var171 = var170.intVal4;
                        int var143 = var171;
                        ScreenHotbarEnum var172 = var213;
                        int var190 = var143;
                        int var139 = var214;
                        boolean var173 = var172.swapTo(var190, var139);
                        Helper68 var174 = this;
                        int var175 = var174.intVal5;
                        int var144 = var175;
                        int var176 = var214;
                        int var145 = var176;
                        int var177 = var143;
                        int var146 = var177;
                        ScreenHotbarEnum var178 = var213;
                        ScreenHotbarEnum var147 = var178;
                        Helper68 var179 = this;
                        SpeedMine var180 = var179.speedMineModule;
                        Helper68 var191 = this;
                        int var210 = var144;
                        ScreenHotbarEnum var140 = var147;
                        int var141 = var146;
                        int var142 = var145;
                        Runnable var192 = () -> this.method1601(var210, var140, var141, var142);
                        var180.runnable = var192;
                        Helper68 var181 = this;
                        SpeedMine var182 = var181.speedMineModule;
                        boolean var193 = true;
                        var182.flag1 = var193;
                        Helper68 var183 = this;
                        int var194 = var183.intVal7;
                        byte var211 = 1;
                        int var195 = var194 + var211;
                        var183.intVal7 = var195;
                        Helper68 var184 = this;
                        int var185 = var184.intVal7;
                        Helper68 var196 = this;
                        SpeedMine var197 = var196.speedMineModule;
                        Config var198 = var197.e;
                        Object var199 = var198.getValue();
                        Integer var200 = (Integer)var199;
                        int var201 = var200;
                        if (var185 > var201) {
                           return true;
                        }
                     }

                     return false;
                  }

                  return false;
               }
               break label99;
            }

            Helper68 var105 = this;
            int var126 = var105.intVal7;
            byte var136 = 1;
            int var127 = var126 + var136;
            var105.intVal7 = var127;
            Helper68 var106 = this;
            int var107 = var106.intVal7;
            Helper68 var128 = this;
            SpeedMine var129 = var128.speedMineModule;
            Config var130 = var129.e;
            Object var131 = var130.getValue();
            Integer var132 = (Integer)var131;
            int var133 = var132;
            if (var107 > var133) {
               return true;
            }
         } else {
            Helper68 var186 = this;
            int var202 = var186.intVal7;
            byte var212 = 1;
            int var203 = var202 + var212;
            var186.intVal7 = var203;
            Helper68 var187 = this;
            int var188 = var187.intVal7;
            Helper68 var204 = this;
            SpeedMine var205 = var204.speedMineModule;
            Config var206 = var205.e;
            Object var207 = var206.getValue();
            Integer var208 = (Integer)var207;
            int var209 = var208;
            if (var188 > var209) {
               return true;
            }
         }

         return false;
      }

      Helper68 var32 = this;
      byte var112 = 0;
      var32.intVal7 = var112;
      return false;
   }

   private boolean method1597(int var1) {
      if (var1 != -1) {
         if (this.itemStack == null) {
            return true;
         }

         ItemStack var4 = this.speedMineModule.getItemStack370();
         ScreenHotbarEnum var5 = this.speedMineModule.l.getValue();
         ScreenHotbarEnum var17 = var5;
         ScreenHotbarEnum var26 = ScreenHotbarEnum.Hotbar;
         if (var17 != var26) {
            ScreenHotbarEnum var18 = var5;
            ScreenHotbarEnum var27 = ScreenHotbarEnum.Pick;
            if (var18 != var27) {
               ItemStack var34 = var4;
               Helper68 var36 = this;
               ItemStack var37 = var36.itemStack;
               return ItemStack.areItemsEqual(var34, var37);
            }

            if (var1 >= 9) {
               ItemStack var20 = var4;
               Helper68 var29 = this;
               ItemStack var30 = var29.itemStack;
               return ItemStack.areItemsEqual(var20, var30);
            }

            int var22 = Helper126.method76();
            int var31 = var1;
            if (var22 != var31) {
               return false;
            }
         } else {
            int var35 = Helper126.method76();
            int var38 = var1;
            if (var35 != var38) {
               return false;
            }
         }

         ItemStack var23 = var4;
         ItemStack var33 = this.itemStack;
         boolean var25;
         if (ItemStack.areItemsEqual(var23, var33)) {
            var25 = true;
         } else {
            var25 = false;
         }

         return var25;
      } else {
         return true;
      }
   }

   public int method1598(BlockState var1) {
      int var4 = -1;
      float var5 = 1.0F;
      PlayerInventory var6 = Interface30.MINECRAFTCLIENT.player.getInventory();

      for (int var7 = 0; var7 < 9; var7++) {
         PlayerInventory var16 = var6;
         int var26 = var7;
         ItemStack var8 = var16.getStack(var26);
         ItemStack var27 = var8;
         float var9 = SpeedMine.method1571(var1, var27);
         float var20 = var9;
         float var28 = var5;
         if (var20 > var28) {
            ItemStack var29 = var8;
            this.itemStack = var29;
            var5 = var9;
            var4 = var7;
         }
      }

      return var4;
   }

   public int method1599(BlockState var1) {
      int var4 = -1;
      float var5 = 1.0F;

      for (Slot var7 : Interface30.MINECRAFTCLIENT.player.currentScreenHandler.slots) {
         ItemStack var8 = var7.getStack();
         ItemStack var3 = var8;
         float var9 = SpeedMine.method1571(var1, var3);
         float var25 = var9;
         float var32 = var5;
         if (var25 > var32) {
            ItemStack var33 = var8;
            this.itemStack = var33;
            var5 = var9;
            var4 = var7.id;
         }
      }

      return var4;
   }

   public int method1600(BlockState var1) {
      int var4 = -1;
      float var5 = 1.0F;
      PlayerInventory var6 = Interface30.MINECRAFTCLIENT.player.getInventory();

      for (int var7 = 0; var7 < 36; var7++) {
         PlayerInventory var17 = var6;
         int var26 = var7;
         ItemStack var8 = var17.getStack(var26);
         ItemStack var27 = var8;
         float var9 = SpeedMine.method1571(var1, var27);
         float var21 = var9;
         float var28 = var5;
         if (var21 > var28) {
            ItemStack var29 = var8;
            this.itemStack = var29;
            var5 = var9;
            var4 = var7;
         }
      }

      return var4;
   }

   void method1601(int var1, ScreenHotbarEnum var2, int var3, int var4) {
      label41: {
         if (!Blink.isFlag87() && !this.speedMineModule.flag && !this.flag) {
            if (MainHand.getMainHandModule1189() == null || !MainHand.getMainHandModule1189().isFlag87()) {
               return;
            }

            Helper68 var32 = this;
            SpeedMine var33 = var32.speedMineModule;
            Config var34 = var33.l;
            Object var35 = var34.getValue();
            ScreenHotbarEnum var30 = ScreenHotbarEnum.Screen;
            if (var35 != var30) {
               break label41;
            }
         } else {
            Helper68 var16 = this;
            SpeedMine var17 = var16.speedMineModule;
            Config var18 = var17.l;
            Object var19 = var18.getValue();
            ScreenHotbarEnum var6 = ScreenHotbarEnum.Screen;
            if (var19 != var6) {
               break label41;
            }
         }

         int var27 = Interface30.MINECRAFTCLIENT.player.currentScreenHandler.syncId;
         if (var1 == var27) {
            ScreenHotbarEnum var21 = var2;
            int var28 = var3;
            int var7 = var4;
            var21.swapBack(var28, var7);
            Helper68 var22 = this;
            SpeedMine var23 = var22.speedMineModule;
            Object var29 = null;
            var23.runnable = (Runnable)var29;
         }

         return;
      }

      ScreenHotbarEnum var36 = var2;
      int var39 = var3;
      int var31 = var4;
      var36.swapBack(var39, var31);
      Helper68 var37 = this;
      SpeedMine var38 = var37.speedMineModule;
      Object var40 = null;
      var38.runnable = (Runnable)var40;
   }

   void method1602(int var1, ScreenHotbarEnum var2, int var3, int var4) {
      label69: {
         label58: {
            label65: {
               label55:
               if (this.speedMineModule.helper682 != null && !Blink.isFlag87()) {
                  if (MainHand.getMainHandModule1189() != null) {
                     if (MainHand.getMainHandModule1189().isFlag87()) {
                        break label55;
                     }

                     Helper68 var14 = this;
                     SpeedMine var15 = var14.speedMineModule;
                     boolean var16 = var15.flag4;
                     if (var16) {
                        break label65;
                     }
                  } else {
                     Helper68 var61 = this;
                     SpeedMine var62 = var61.speedMineModule;
                     boolean var63 = var62.flag4;
                     if (var63) {
                        break label65;
                     }
                  }

                  ClientWorld var18 = Interface30.MINECRAFTCLIENT.world;
                  BlockPos var39 = this.blockPos;
                  if (var18.isAir(var39)) {
                     int var21 = this.intVal8;
                     int var45 = this.speedMineModule.i.getValue();
                     if (var21 >= var45) {
                        break label55;
                     }

                     Helper68 var22 = this;
                     BlockPos var23 = var22.blockPos;
                     boolean var24 = SpeedMine.method603(var23);
                     if (var24) {
                        break label55;
                     }
                  } else {
                     Helper68 var64 = this;
                     BlockPos var65 = var64.blockPos;
                     boolean var66 = SpeedMine.method603(var65);
                     if (var66) {
                        break label55;
                     }
                  }

                  if (!this.speedMineModule.flag) {
                     BlockPos var29 = this.blockPos;
                     double var51 = this.speedMineModule.r.getValue();
                     if (Helper144.method2180(var29, var51) != null) {
                        return;
                     }
                  }
               }

               Helper68 var31 = this;
               SpeedMine var32 = var31.speedMineModule;
               Config var33 = var32.l;
               Object var34 = var33.getValue();
               ScreenHotbarEnum var53 = ScreenHotbarEnum.Screen;
               if (var34 != var53) {
                  break label69;
               }
               break label58;
            }

            Helper68 var67 = this;
            SpeedMine var68 = var67.speedMineModule;
            Config var69 = var68.l;
            Object var70 = var69.getValue();
            ScreenHotbarEnum var74 = ScreenHotbarEnum.Screen;
            if (var70 != var74) {
               break label69;
            }
         }

         int var57 = Interface30.MINECRAFTCLIENT.player.currentScreenHandler.syncId;
         if (var1 == var57) {
            ScreenHotbarEnum var36 = var2;
            int var58 = var3;
            int var7 = var4;
            var36.swapBack(var58, var7);
            Helper68 var37 = this;
            SpeedMine var38 = var37.speedMineModule;
            Object var59 = null;
            var38.runnable = (Runnable)var59;
         }

         return;
      }

      ScreenHotbarEnum var71 = var2;
      int var75 = var3;
      int var60 = var4;
      var71.swapBack(var75, var60);
      Helper68 var72 = this;
      SpeedMine var73 = var72.speedMineModule;
      Object var76 = null;
      var73.runnable = (Runnable)var76;
   }

   Packet<ServerPlayPacketListener> method1603(Direction var1, int var2) {
      if (this.speedMineModule.config12.getValue().isFlag1585()) {
         ClientPlayerInteractionManager var15 = Interface30.MINECRAFTCLIENT.interactionManager;
         BlockPos var27 = this.blockPos;
         boolean var16 = var15.breakBlock(var27);
      }

      if (this.speedMineModule.config12.getValue().isFlag1586()) {
         ClientWorld var24 = Interface30.MINECRAFTCLIENT.world;
         BlockPos var29 = this.blockPos;
         boolean var25 = var24.removeBlock(var29, false);
      }

      Action var30 = Action.STOP_DESTROY_BLOCK;
      BlockPos var31 = this.blockPos;
      return new PlayerActionC2SPacket(var30, var31, var1, var2);
   }

   Packet<ServerPlayPacketListener> method1604(Direction var1, int var2) {
      Action var4 = Action.STOP_DESTROY_BLOCK;
      BlockPos var8 = this.blockPos;
      return new PlayerActionC2SPacket(var4, var8, var1, var2);
   }

   Packet<ServerPlayPacketListener> method1606(Direction var1, int var2) {
      Action var4 = Action.START_DESTROY_BLOCK;
      BlockPos var8 = this.blockPos;
      return new PlayerActionC2SPacket(var4, var8, var1, var2);
   }

   Packet<ServerPlayPacketListener> method1607(Direction var1, int var2) {
      Action var4 = Action.STOP_DESTROY_BLOCK;
      BlockPos var8 = this.blockPos;
      return new PlayerActionC2SPacket(var4, var8, var1, var2);
   }
}
