package net.hachimi.client.impl.module;

import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AllWhitelistEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.CrawlingMiningEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockCollisionSpliterator;

public class AntiCrawl extends Toggle {
   private static AntiCrawl antiCrawlModule;
   public final Config<AllWhitelistEnum> config1;
   public final Config<List<Block>> config2;
   public final Config<List<Block>> config6;
   public final Config<CrawlingMiningEnum> config7;
   public final Config<Integer> config8;
   private boolean flag;

   public AntiCrawl() {
      super("AntiCrawl", "Auto mine target blocks", COMBATMISCEnum.COMBAT);
      AllWhitelistEnum var62 = AllWhitelistEnum.All;
      AllWhitelistEnum[] var78 = AllWhitelistEnum.values();
      EnumConfig var30 = new EnumConfig<>("Selection", "How to use the blocks setting", var62, var78);
      Config var19 = this.register(var30);
      this.config1 = var19;
      Block[] var66 = new Block[4];
      Block var10 = Blocks.OBSIDIAN;
      var66[0] = var10;
      Block var92 = Blocks.ENDER_CHEST;
      var66[1] = var92;
      Block var93 = Blocks.CRYING_OBSIDIAN;
      var66[2] = var93;
      Block var94 = Blocks.NETHERITE_BLOCK;
      var66[3] = var94;
      BlockListConfig var31 = new BlockListConfig("Whitelist", "Valid block whitelist", var66);
      Config var21 = this.register(var31);
      this.config2 = var21;
      Block[] var70 = new Block[1];
      Block var95 = Blocks.FIRE;
      var70[0] = var95;
      BlockListConfig var32 = new BlockListConfig("Blacklist", "Valid block blacklist", var70);
      Config var23 = this.register(var32);
      this.config6 = var23;
      CrawlingMiningEnum var73 = CrawlingMiningEnum.Crawling;
      CrawlingMiningEnum[] var82 = CrawlingMiningEnum.values();
      EnumConfig var33 = new EnumConfig<>("While", "Mining in some case", var73, var82);
      Config var25 = this.register(var33);
      this.config7 = var25;
      Integer var77 = 0;
      Integer var85 = 10;
      Integer var91 = 10;
      NumberConfig var34 = new NumberConfig<>("Priority", "Priority of anti crawl mining", var77, var85, var91);
      Config var27 = this.register(var34);
      this.config8 = var27;
      antiCrawlModule = this;
   }

   public static AntiCrawl getAntiCrawlModule921() {
      return antiCrawlModule;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.flag = false;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         StageEvent.EventStage var15 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
         if (var15 == var3) {
            this.flag = false;
            SpeedMine var5 = SpeedMine.getSpeedMineModule1560();
            if (var5 != null) {
               for (BlockPos var7 : Helper149.getList522()) {
                  Iterator var126;
                  label100: {
                     label122: {
                        label126: {
                           Iterator var8;
                           label97: {
                              label96: {
                                 if (SpeedMine.method603(var7)) {
                                    ClientPlayerEntity var29 = MINECRAFTCLIENT.player;
                                    BlockPos var4 = var7;
                                    Box var93 = new Box(var4);
                                    if (method922(var29, var93)) {
                                       return;
                                    }

                                    AntiCrawl var31 = this;
                                    Config var32 = var31.config7;
                                    Object var33 = var32.getValue();
                                    CrawlingMiningEnum var94 = CrawlingMiningEnum.Always;
                                    if (var33 == var94) {
                                       break label96;
                                    }
                                 } else {
                                    AntiCrawl var129 = this;
                                    Config var130 = var129.config7;
                                    Object var131 = var130.getValue();
                                    CrawlingMiningEnum var139 = CrawlingMiningEnum.Always;
                                    if (var131 == var139) {
                                       break label96;
                                    }
                                 }

                                 if (!MINECRAFTCLIENT.player.isCrawling()) {
                                    Object var39 = this.config7.getValue();
                                    CrawlingMiningEnum var95 = CrawlingMiningEnum.Smart;
                                    if (var39 != var95) {
                                       AntiCrawl var57 = this;
                                       Config var58 = var57.config7;
                                       Object var59 = var58.getValue();
                                       CrawlingMiningEnum var100 = CrawlingMiningEnum.Always;
                                       if (var59 == var100) {
                                          break label122;
                                       }
                                       break label126;
                                    }

                                    List var40 = Helper149.getList2103();
                                    Iterator var41 = var40.iterator();
                                    var8 = var41;
                                    break label97;
                                 }
                              }

                              List var132 = Helper149.getList2103();
                              Iterator var133 = var132.iterator();
                              var8 = var133;
                           }

                           while (var8.hasNext()) {
                              BlockPos var9 = (BlockPos)var8.next();
                              BlockPos var96 = var9;
                              if (this.method438(var96)) {
                                 BlockPos var10 = var9.down();
                                 ClientWorld var52 = MINECRAFTCLIENT.world;
                                 BlockPos var97 = var10;
                                 if (var52.isAir(var97)) {
                                    SpeedMine var54 = var5;
                                    BlockPos var98 = var9;
                                    int var114 = this.config8.getValue();
                                    if (var54.method1563(var98, var114)) {
                                       this.flag = true;
                                       return;
                                    }
                                 }
                              }
                           }

                           AntiCrawl var134 = this;
                           Config var135 = var134.config7;
                           Object var136 = var135.getValue();
                           CrawlingMiningEnum var140 = CrawlingMiningEnum.Always;
                           if (var136 == var140) {
                              break label122;
                           }
                        }

                        if (!MINECRAFTCLIENT.player.isCrawling()) {
                           Object var65 = this.config7.getValue();
                           CrawlingMiningEnum var101 = CrawlingMiningEnum.Mining;
                           if (var65 == var101) {
                              for (BlockPos var127 : Helper149.getList2103()) {
                                 BlockPos var102 = var127;
                                 if (this.method438(var102)) {
                                    Manager16 var75 = Managers.manager16;
                                    BlockPos var104 = var127.down();
                                    if (var75.method708(var104)) {
                                       SpeedMine var77 = var5;
                                       BlockPos var105 = var127;
                                       int var119 = this.config8.getValue();
                                       if (var77.method1563(var105, var119)) {
                                          this.flag = true;
                                          return;
                                       }
                                    }
                                 }
                              }
                           }
                           continue;
                        }

                        List var80 = Helper149.getList2103();
                        Iterator var81 = var80.iterator();
                        var126 = var81;
                        break label100;
                     }

                     List var137 = Helper149.getList2103();
                     Iterator var138 = var137.iterator();
                     var126 = var138;
                  }

                  while (var126.hasNext()) {
                     BlockPos var128 = (BlockPos)var126.next();
                     BlockPos var107 = var128;
                     if (this.method438(var107)) {
                        SpeedMine var89 = var5;
                        BlockPos var108 = var128;
                        int var124 = this.config8.getValue();
                        if (var89.method1563(var108, var124)) {
                           this.flag = true;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean method438(BlockPos var1) {
      ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
      Box var3 = new Box(var1);
      if (!method922(var6, var3)) {
         return false;
      }

      Block var5 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
      if (var5 instanceof AirBlock) {
         return false;
      }

      if (!var5.getDefaultState().getFluidState().isEmpty()) {
         return false;
      }

      Object var22 = this.config1.getValue();
      AllWhitelistEnum var40 = AllWhitelistEnum.Blacklist;
      if (var22 == var40) {
         List var26 = this.config6.getValue();
         Block var41 = var5;
         boolean var38;
         if (!var26.contains(var41)) {
            var38 = true;
         } else {
            var38 = false;
         }

         return var38;
      } else {
         Object var30 = this.config1.getValue();
         AllWhitelistEnum var42 = AllWhitelistEnum.Whitelist;
         boolean var36;
         if (var30 == var42) {
            List var34 = this.config2.getValue();
            Block var43 = var5;
            if (var34.contains(var43)) {
               var36 = true;
            } else {
               var36 = false;
            }
         } else {
            var36 = true;
         }

         return var36;
      }
   }

   private static boolean method922(Entity var0, Box var1) {
      if (MINECRAFTCLIENT.world == null) {
         return false;
      }

      ClientWorld var20 = MINECRAFTCLIENT.world;
      BlockCollisionSpliterator var11 = new BlockCollisionSpliterator<>(var20, var0, var1, false, (var0x, var1x) -> var1x);
      BlockCollisionSpliterator var8 = var11;

      while (var8.hasNext()) {
         if (!((VoxelShape)var8.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public boolean isFlag87() {
      return this.flag;
   }
}
