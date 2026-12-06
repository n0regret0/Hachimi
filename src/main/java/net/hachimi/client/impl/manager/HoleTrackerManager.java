package net.hachimi.client.impl.manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.SAFEUNSAFEEnum;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.Helper142;
import net.hachimi.client.util.Helper37;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.RailBlock;
import net.minecraft.block.TorchBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class HoleTrackerManager implements Interface30 {
   private final ExecutorService executorService;
   private volatile List<Helper142> list;
   private volatile boolean flag;
   private Future<?> future;

   public HoleTrackerManager() {
      ExecutorService var8 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1 = new Thread(var0, "HoleTracker");
         Thread var6 = var1;
         var6.setDaemon(true);
         return var6;
      });
      this.executorService = var8;
      ArrayList var9 = new ArrayList();
      this.list = var9;
      EventBus.INSTANCE.subscribe(this);
      ExecutorService var12 = this.executorService;
      Helper37 var14 = new Helper37(this);
      Future var13 = var12.submit(var14);
      this.future = var13;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var6 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var6 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.future.isDone()) {
               if (this.future.isCancelled()) {
                  HoleTrackerManager var17 = this;
                  HoleTrackerManager var19 = this;
                  ExecutorService var20 = var19.executorService;
                  HoleTrackerManager var5 = this;
                  Helper37 var4 = new Helper37(var5);
                  Future var21 = var20.submit(var4);
                  var17.future = var21;
               }
            } else {
               HoleTrackerManager var27 = this;
               HoleTrackerManager var28 = this;
               ExecutorService var29 = var28.executorService;
               HoleTrackerManager var26 = this;
               Helper37 var25 = new Helper37(var26);
               Future var30 = var29.submit(var25);
               var27.future = var30;
            }

            BlockPos var24 = getBlockPos406();
            boolean var23 = this.method438(var24);
            this.flag = var23;
         }
      }
   }

   public static BlockPos getBlockPos406() {
      double var4 = MINECRAFTCLIENT.player.getX();
      double var12 = Math.round(MINECRAFTCLIENT.player.getY());
      double var15 = MINECRAFTCLIENT.player.getZ();
      return BlockPos.ofFloored(var4, var12, var15);
   }

   public boolean method438(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var4 = var2;
      Iterator var5 = this.list.iterator();

      while (var5.hasNext()) {
         Box var16 = ((Helper142)var5.next()).getBox2169();
         Box var20 = var4;
         if (var16.intersects(var20)) {
            return true;
         }
      }

      return false;
   }

   public static Helper142 method602(BlockPos var0, Direction var1) {
      ClientWorld world = MINECRAFTCLIENT.world;
      if (world == null) {
         return null;
      }
      if (!method603(var0) && method603(var0.down())) {
         if (method603(var0.up())) {
            return null;
         }

         BlockPos var89 = var0.down();
         Block var28 = world.getBlockState(var89).getBlock();
         Block var90 = Blocks.END_PORTAL;
         if (var28 == var90) {
            return null;
         }

         boolean var8 = method603(var0.up(2));
         SAFEUNSAFEEnum var9 = SAFEUNSAFEEnum.SAFE;
         Direction var10 = null;
         Direction[] var11 = Direction.values();
         int var12 = var11.length;
         int var13 = 0;

         while (true) {
            int var39 = var13;
            int var92 = var12;
            if (var39 >= var92) {
               Box var88;
               if (var10 == null) {
                  var88 = new Box(var0);
               } else {
                  Box var86 = new Box(var0);
                  double var110 = var10.getOffsetX();
                  double var119 = var10.getOffsetZ();
                  var88 = var86.stretch(var110, 0.0, var119);
               }

               Box var121 = var88;
               SAFEUNSAFEEnum var112 = var9;
               BlockPos var114 = var0.toImmutable();
               Box var6 = var121;
               boolean var7 = var8;
               return new Helper142(var112, var114, var6, var7);
            }

            Direction[] var40 = var11;
            int var93 = var13;
            Direction var14 = var40[var93];
            Direction var95 = var14.getOpposite();
            if (var1 != var95) {
               Direction var43 = var14;
               Direction var96 = Direction.UP;
               if (var43 != var96) {
                  Direction var97 = var14;
                  BlockPos var15 = var0.offset(var97);
                  Block var16 = world.getBlockState(var15).getBlock();
                  if (method603(var15)) {
                     Block var52 = var16;
                     Block var99 = Blocks.RESPAWN_ANCHOR;
                     if (var52 == var99) {
                        return null;
                     }

                     if (var16.getBlastResistance() < 600.0F) {
                        if (var16.getBlastResistance() >= 0.0F) {
                           return null;
                        }

                        Block var59 = var16;
                        float var60 = var59.getHardness();
                        float var102 = 0.0F;
                        float var126;
                        int var61 = (var126 = var60 - var102) == 0.0F ? 0 : (var126 < 0.0F ? -1 : 1);
                        if (var61 == 0) {
                           return null;
                        }
                     } else {
                        Block var122 = var16;
                        float var123 = var122.getHardness();
                        float var125 = 0.0F;
                        float var127;
                        int var124 = (var127 = var123 - var125) == 0.0F ? 0 : (var127 < 0.0F ? -1 : 1);
                        if (var124 == 0) {
                           return null;
                        }
                     }

                     if (var16.getBlastResistance() >= 600.0F && var16.getHardness() >= 0.0F) {
                        var9 = SAFEUNSAFEEnum.UNSAFE;
                     }
                  } else {
                     if (var10 != null || var1 != null) {
                        return null;
                     }

                     Direction var105 = var14;
                     BlockPos var74 = var0.offset(var105);
                     Direction var106 = var14;
                     Helper142 var75 = method602(var74, var106);
                     Helper142 var17 = var75;
                     if (var75 == null) {
                        return null;
                     }

                     if (!var17.isFlag2170()) {
                        var8 = false;
                     }

                     SAFEUNSAFEEnum var79 = var9;
                     SAFEUNSAFEEnum var107 = SAFEUNSAFEEnum.SAFE;
                     if (var79 == var107) {
                        var9 = var17.getSAFEUNSAFEEnum2167();
                     }

                     var10 = var14;
                  }
               }
            }

            var13++;
         }
      } else {
         return null;
      }
   }

   public static boolean method603(BlockPos var0) {
      ClientWorld world = MINECRAFTCLIENT.world;
      if (world == null) {
         return false;
      }
      BlockState var3 = world.getBlockState(var0);
      Block var4 = var3.getBlock();
      if (!var3.isAir()) {
         Block var11 = var4;
         Block var21 = Blocks.FIRE;
         if (var11 != var21) {
            Block var12 = var4;
            Block var22 = Blocks.SOUL_FIRE;
            if (var12 != var22 && !(var4 instanceof ButtonBlock) && !(var4 instanceof TorchBlock) && !(var4 instanceof RailBlock)) {
               Block var19 = var4;
               Block var23 = Blocks.LIGHT;
               boolean var20;
               if (var19 != var23) {
                  var20 = true;
               } else {
                  var20 = false;
               }

               return var20;
            }
         }
      }

      return false;
   }

   public List<Helper142> getList522() {
      return this.list;
   }

   public void setValue604(List<Helper142> var1) {
      this.list = var1;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
