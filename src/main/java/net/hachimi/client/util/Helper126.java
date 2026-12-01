package net.hachimi.client.util;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.impl.module.AirPlace;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.PlaceEcho;
import net.hachimi.client.init.Managers;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Helper126 implements Interface30 {
   public static final Helper98 HELPER98;
   public boolean flag;
   public BlockPos blockPos;
   public Item item;
   public List<Block> list;
   public Predicate<ItemStack> predicate;
   public boolean flag1;
   public ScreenHotbarEnum screenHotbarEnum;
   public boolean flag2;
   public BlockItem blockItem;
   public Helper112 helper112;
   public Direction direction;
   public Direction direction3;
   public boolean flag4;
   public boolean flag5;
   public boolean flag6;
   public boolean flag7;

   public static boolean isFlag84() {
      AntiCheat var3 = AntiCheat.getAntiCheatModule756();
      float var7;
      if (var3 != null) {
         var7 = var3.method137();
      } else {
         var7 = 0.0F;
      }

      float var4 = var7;
      Helper98 var8 = HELPER98;
      Float var11 = var4 * 50.0F;
      return var8.method1912(var11);
   }

   public static void execute51() {
      HELPER98.execute1919();
   }

   public static int method76() {
      int var2 = Managers.manager6.method77();
      int var10;
      if (var2 != -1) {
         var10 = var2;
      } else if (MINECRAFTCLIENT.player != null) {
         var10 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
      } else {
         var10 = 0;
      }

      return var10;
   }

   public Helper126(BlockPos var1, Item var2, boolean var3, ScreenHotbarEnum var4) {
      boolean var6 = Helper144.flag9;
      this.flag = var6;
      this.blockPos = var1;
      this.item = var2;
      this.flag1 = var3;
      this.screenHotbarEnum = var4;
   }

   public Helper126(BlockPos var1, List<Block> var2, boolean var3, ScreenHotbarEnum var4) {
      boolean var6 = Helper144.flag9;
      this.flag = var6;
      this.blockPos = var1;
      this.list = var2;
      this.flag1 = var3;
      this.screenHotbarEnum = var4;
   }

   public Helper126(BlockPos var1, Predicate<ItemStack> var2, boolean var3, ScreenHotbarEnum var4) {
      boolean var6 = Helper144.flag9;
      this.flag = var6;
      this.blockPos = var1;
      this.predicate = var2;
      this.flag1 = var3;
      this.screenHotbarEnum = var4;
   }

   public boolean isFlag86() {
      boolean var16;
      if (this.flag4) {
         label32:
         if (this.flag5) {
            if (!this.flag2) {
               if (!this.flag6) {
                  break label32;
               }

               Helper126 var9 = this;
               Helper112 var10 = var9.helper112;
               boolean var11 = var10.isFlag84();
               if (!var11) {
                  break label32;
               }
            } else {
               Helper126 var17 = this;
               Helper112 var18 = var17.helper112;
               boolean var19 = var18.isFlag84();
               if (!var19) {
                  break label32;
               }
            }

            if (this.direction3 != null) {
               return true;
            }

            if (this.direction != null) {
               return true;
            }
         }

         var16 = false;
      } else {
         var16 = false;
      }

      return var16;
   }

   public boolean isFlag87() {
      return this.isFlag86();
   }

   public boolean method2067(double var1, boolean var3) {
      boolean var156;
      if (var3) {
         if (isFlag84()) {
            var156 = true;
         } else {
            var156 = false;
         }
      } else {
         var156 = false;
      }

      this.flag2 = var156;
      BlockPos var105 = this.blockPos;
      Object var7 = null;
      boolean var106 = Helper138.method2145(var105, false, (Block)var7);
      this.flag4 = var106;
      Direction var109 = Helper144.method2182(this.blockPos, var1);
      this.direction3 = var109;
      boolean var20;
      if (AirPlace.getAirPlaceModule1467() != null && AirPlace.getAirPlaceModule1467().isFlag84()) {
         var20 = true;
      } else {
         var20 = false;
      }

      boolean var10 = var20;
      Helper126 var21 = this;
      Direction var155;
      if (!this.flag1) {
         if (!var10) {
            var155 = null;
         } else {
            Helper126 var153 = this;
            BlockPos var154 = var153.blockPos;
            double var168 = var1;
            var155 = Helper144.method2180(var154, var168);
         }
      } else {
         Helper126 var235 = this;
         BlockPos var236 = var235.blockPos;
         double var239 = var1;
         var155 = Helper144.method2180(var236, var239);
      }

      var21.direction = var155;
      if (this.predicate != null) {
         Predicate var186 = this.predicate;
         ScreenHotbarEnum var201 = this.screenHotbarEnum;
         Helper112 var144 = new Helper112(var186, var201);
         Helper112 var145 = var144.getHelper1121968();
         this.helper112 = var145;
         if (this.helper112.itemStack != null && this.helper112.itemStack.getItem() instanceof BlockItem var152) {
            this.blockItem = var152;
         } else {
            BlockItem var147 = (BlockItem)Items.OBSIDIAN;
            this.blockItem = var147;
         }

         BlockState var214 = this.blockItem.getBlock().getDefaultState();
         BlockState var166 = var214;
         BlockPos var188 = this.blockPos;
         ShapeContext var202 = ShapeContext.absent();
         boolean var149 = this.method2077(var166, var188, var202, false);
         this.flag5 = var149;
         BlockState var167 = var214;
         BlockPos var190 = this.blockPos;
         ShapeContext var203 = ShapeContext.absent();
         boolean var151 = this.method2077(var167, var190, var203, true);
         this.flag6 = var151;
      } else if (this.list != null) {
         Iterator var11 = this.list.iterator();

         while (var11.hasNext()) {
            Item var13 = ((Block)var11.next()).asItem();
            Item var170 = var13;
            ScreenHotbarEnum var191 = this.screenHotbarEnum;
            Helper112 var113 = new Helper112(var170, var191);
            Helper112 var114 = var113.getHelper1121968();
            this.helper112 = var114;
            if (this.helper112.isFlag84()) {
               Helper126 var40 = this;
               var40.blockItem = var13 instanceof BlockItem var130 ? var130 : (BlockItem)Items.OBSIDIAN;
               BlockState var218 = this.blockItem.getBlock().getDefaultState();
               BlockState var160 = var218;
               BlockPos var172 = this.blockPos;
               ShapeContext var192 = ShapeContext.absent();
               boolean var120 = this.method2077(var160, var172, var192, false);
               this.flag5 = var120;
               BlockState var161 = var218;
               BlockPos var174 = this.blockPos;
               ShapeContext var193 = ShapeContext.absent();
               boolean var122 = this.method2077(var161, var174, var193, true);
               this.flag6 = var122;
               break;
            }
         }

         if (this.helper112 != null) {
            if (!this.helper112.isFlag84()) {
               Helper126 var52 = this;
               Item var123 = Items.OBSIDIAN;
               BlockItem var124 = (BlockItem)var123;
               var52.blockItem = var124;
               Helper126 var53 = this;
               BlockItem var54 = var53.blockItem;
               Block var55 = var54.getBlock();
               BlockState var56 = var55.getDefaultState();
               BlockState var211 = var56;
               Helper126 var57 = this;
               Helper126 var125 = this;
               BlockState var162 = var211;
               Helper126 var175 = this;
               BlockPos var176 = var175.blockPos;
               ShapeContext var194 = ShapeContext.absent();
               boolean var205 = false;
               boolean var126 = var125.method2077(var162, var176, var194, var205);
               var57.flag5 = var126;
               Helper126 var58 = this;
               Helper126 var127 = this;
               BlockState var163 = var211;
               Helper126 var177 = this;
               BlockPos var178 = var177.blockPos;
               ShapeContext var195 = ShapeContext.absent();
               boolean var206 = true;
               boolean var128 = var127.method2077(var163, var178, var195, var206);
               var58.flag6 = var128;
            }
         } else {
            Helper126 var219 = this;
            Item var229 = Items.OBSIDIAN;
            BlockItem var230 = (BlockItem)var229;
            var219.blockItem = var230;
            Helper126 var220 = this;
            BlockItem var221 = var220.blockItem;
            Block var222 = var221.getBlock();
            BlockState var223 = var222.getDefaultState();
            BlockState var248 = var223;
            Helper126 var224 = this;
            Helper126 var231 = this;
            BlockState var237 = var248;
            Helper126 var240 = this;
            BlockPos var241 = var240.blockPos;
            ShapeContext var244 = ShapeContext.absent();
            boolean var246 = false;
            boolean var232 = var231.method2077(var237, var241, var244, var246);
            var224.flag5 = var232;
            Helper126 var225 = this;
            Helper126 var233 = this;
            BlockState var238 = var248;
            Helper126 var242 = this;
            BlockPos var243 = var242.blockPos;
            ShapeContext var245 = ShapeContext.absent();
            boolean var247 = true;
            boolean var234 = var233.method2077(var238, var243, var245, var247);
            var225.flag6 = var234;
         }
      } else {
         Item var180 = this.item;
         ScreenHotbarEnum var197 = this.screenHotbarEnum;
         Helper112 var131 = new Helper112(var180, var197);
         Helper112 var132 = var131.getHelper1121968();
         this.helper112 = var132;
         Helper126 var76 = this;
         var76.blockItem = this.item instanceof BlockItem var157 ? var157 : (BlockItem)Items.OBSIDIAN;
         BlockState var213 = this.blockItem.getBlock().getDefaultState();
         BlockState var164 = var213;
         BlockPos var182 = this.blockPos;
         ShapeContext var198 = ShapeContext.absent();
         boolean var140 = this.method2077(var164, var182, var198, false);
         this.flag5 = var140;
         BlockState var165 = var213;
         BlockPos var184 = this.blockPos;
         ShapeContext var199 = ShapeContext.absent();
         boolean var142 = this.method2077(var165, var184, var199, true);
         this.flag6 = var142;
      }

      if (this.flag4) {
         if (!this.flag5) {
            return false;
         }

         if (!this.flag2) {
            if (!this.flag6) {
               return false;
            }

            Helper126 var67 = this;
            Helper112 var68 = var67.helper112;
            boolean var69 = var68.isFlag84();
            if (!var69) {
               return false;
            }
         } else {
            Helper126 var226 = this;
            Helper112 var227 = var226.helper112;
            boolean var228 = var227.isFlag84();
            if (!var228) {
               return false;
            }
         }

         if (this.direction3 != null) {
            return true;
         }

         if (this.direction != null) {
            return true;
         }
      }

      return false;
   }

   public boolean method2068(double var1, boolean var3) {
      return this.method2067(var1, var3);
   }

   public boolean method2069(double var1, boolean var3) {
      boolean var134;
      if (var3) {
         if (isFlag84()) {
            var134 = true;
         } else {
            var134 = false;
         }
      } else {
         var134 = false;
      }

      this.flag2 = var134;
      this.flag4 = true;
      Direction var89 = Helper144.method2181(this.blockPos, var1);
      this.direction3 = var89;
      boolean var21;
      if (AirPlace.getAirPlaceModule1467() != null && AirPlace.getAirPlaceModule1467().isFlag84()) {
         var21 = true;
      } else {
         var21 = false;
      }

      boolean var11 = var21;
      Helper126 var22 = this;
      Direction var132;
      if (!this.flag1) {
         if (!var11) {
            var132 = null;
         } else {
            Helper126 var130 = this;
            BlockPos var131 = var130.blockPos;
            double var145 = var1;
            var132 = Helper144.method2180(var131, var145);
         }
      } else {
         Helper126 var200 = this;
         BlockPos var201 = var200.blockPos;
         double var206 = var1;
         var132 = Helper144.method2180(var201, var206);
      }

      var22.direction = var132;
      if (this.predicate != null) {
         Predicate var162 = this.predicate;
         ScreenHotbarEnum var177 = this.screenHotbarEnum;
         Helper112 var117 = new Helper112(var162, var177);
         Helper112 var118 = var117.getHelper1121968();
         this.helper112 = var118;
         Helper126 var78 = this;
         var78.blockItem = this.item instanceof BlockItem var133 ? var133 : (BlockItem)Items.OBSIDIAN;
         BlockState var189 = this.blockItem.getBlock().getDefaultState();
         BlockState var143 = var189;
         BlockPos var164 = this.blockPos;
         ShapeContext var178 = ShapeContext.absent();
         boolean var126 = this.method2077(var143, var164, var178, false);
         this.flag5 = var126;
         BlockState var144 = var189;
         BlockPos var166 = this.blockPos;
         ShapeContext var179 = ShapeContext.absent();
         boolean var128 = this.method2077(var144, var166, var179, true);
         this.flag6 = var128;
      } else if (this.list == null) {
         Item var156 = this.item;
         ScreenHotbarEnum var173 = this.screenHotbarEnum;
         Helper112 var109 = new Helper112(var156, var173);
         Helper112 var110 = var109.getHelper1121968();
         this.helper112 = var110;
         BlockItem var112 = (BlockItem)Items.OBSIDIAN;
         this.blockItem = var112;
         BlockState var187 = this.blockItem.getBlock().getDefaultState();
         BlockState var141 = var187;
         BlockPos var158 = this.blockPos;
         ShapeContext var174 = ShapeContext.absent();
         boolean var114 = this.method2077(var141, var158, var174, false);
         this.flag5 = var114;
         BlockState var142 = var187;
         BlockPos var160 = this.blockPos;
         ShapeContext var175 = ShapeContext.absent();
         boolean var116 = this.method2077(var142, var160, var175, true);
         this.flag6 = var116;
      } else {
         Iterator var12 = this.list.iterator();

         while (var12.hasNext()) {
            Item var14 = ((Block)var12.next()).asItem();
            Item var8 = var14;
            ScreenHotbarEnum var167 = this.screenHotbarEnum;
            Helper112 var93 = new Helper112(var8, var167);
            Helper112 var94 = var93.getHelper1121968();
            this.helper112 = var94;
            if (this.helper112.isFlag84()) {
               Helper126 var41 = this;
               var41.blockItem = var14 instanceof BlockItem var108 ? var108 : (BlockItem)Items.OBSIDIAN;
               BlockState var15 = this.blockItem.getBlock().getDefaultState();
               BlockState var135 = var15;
               BlockPos var148 = this.blockPos;
               ShapeContext var168 = ShapeContext.absent();
               boolean var99 = this.method2077(var135, var148, var168, false);
               this.flag5 = var99;
               BlockState var136 = var15;
               BlockPos var150 = this.blockPos;
               ShapeContext var169 = ShapeContext.absent();
               boolean var101 = this.method2077(var136, var150, var169, true);
               this.flag6 = var101;
               break;
            }
         }

         if (this.helper112 != null) {
            if (!this.helper112.isFlag84()) {
               Helper126 var53 = this;
               Helper126 var102 = this;
               Block var137 = Blocks.OBSIDIAN;
               BlockState var138 = var137.getDefaultState();
               Helper126 var151 = this;
               BlockPos var152 = var151.blockPos;
               ShapeContext var170 = ShapeContext.absent();
               boolean var181 = false;
               boolean var103 = var102.method2077(var138, var152, var170, var181);
               var53.flag5 = var103;
               Helper126 var54 = this;
               Helper126 var104 = this;
               Block var139 = Blocks.OBSIDIAN;
               BlockState var140 = var139.getDefaultState();
               Helper126 var153 = this;
               BlockPos var154 = var153.blockPos;
               ShapeContext var171 = ShapeContext.absent();
               boolean var182 = true;
               boolean var105 = var104.method2077(var140, var154, var171, var182);
               var54.flag6 = var105;
            }
         } else {
            Helper126 var191 = this;
            Helper126 var196 = this;
            Block var202 = Blocks.OBSIDIAN;
            BlockState var203 = var202.getDefaultState();
            Helper126 var207 = this;
            BlockPos var208 = var207.blockPos;
            ShapeContext var211 = ShapeContext.absent();
            boolean var213 = false;
            boolean var197 = var196.method2077(var203, var208, var211, var213);
            var191.flag5 = var197;
            Helper126 var192 = this;
            Helper126 var198 = this;
            Block var204 = Blocks.OBSIDIAN;
            BlockState var205 = var204.getDefaultState();
            Helper126 var209 = this;
            BlockPos var210 = var209.blockPos;
            ShapeContext var212 = ShapeContext.absent();
            boolean var214 = true;
            boolean var199 = var198.method2077(var205, var210, var212, var214);
            var192.flag6 = var199;
         }
      }

      if (this.flag5) {
         if (!this.flag2) {
            if (!this.flag6) {
               return false;
            }

            Helper126 var61 = this;
            Helper112 var62 = var61.helper112;
            boolean var63 = var62.isFlag84();
            if (!var63) {
               return false;
            }
         } else {
            Helper126 var193 = this;
            Helper112 var194 = var193.helper112;
            boolean var195 = var194.isFlag84();
            if (!var195) {
               return false;
            }
         }

         if (this.direction3 != null) {
            return true;
         }

         if (this.direction != null) {
            return true;
         }
      }

      return false;
   }

   public boolean method2070(double var1, boolean var3) {
      return this.method2069(var1, var3);
   }

   public boolean method2071(double var1, boolean var3, boolean var4, double var5) {
      if (!this.method2067(var1, var4)) {
         return false;
      }

      int var86;
      label33: {
         label32: {
            if (!this.flag6) {
               BlockState var25 = this.blockItem.getBlock().getDefaultState();
               ClientWorld var50 = MINECRAFTCLIENT.world;
               BlockPos var61 = this.blockPos;
               ShapeContext var70 = ShapeContext.absent();
               VoxelShape var51 = var25.getCollisionShape(var50, var61, var70);
               double var65 = this.blockPos.getX();
               double var78 = this.blockPos.getY();
               double var84 = this.blockPos.getZ();
               VoxelShape var52 = var51.offset(var65, var78, var84);
               Entity var16 = this.method2078(var52, true);
               if (var16 != null) {
                  if (!var4) {
                     return false;
                  }

                  if (!Helper144.method1200(var16, var5, var3)) {
                     return false;
                  }
               }

               int var34 = method76();
               var86 = var34;
               Helper126 var35 = this;
               Helper112 var36 = var35.helper112;
               int var55 = var86;
               var36.setValue83(var55);
               Helper126 var37 = this;
               Direction var38 = var37.direction3;
               if (var38 != null) {
                  break label32;
               }
            } else {
               int var87 = method76();
               var86 = var87;
               Helper126 var88 = this;
               Helper112 var89 = var88.helper112;
               int var92 = var86;
               var89.setValue83(var92);
               Helper126 var90 = this;
               Direction var91 = var90.direction3;
               if (var91 != null) {
                  break label32;
               }
            }

            if (this.direction != null) {
               BlockPos var42 = this.blockPos;
               Direction var57 = this.direction;
               Hand var68 = Hand.MAIN_HAND;
               boolean var73 = this.flag;
               Helper144.method2177(var42, var57, var68, var73, var3);
            }
            break label33;
         }

         BlockPos var48 = this.blockPos;
         Direction var60 = this.direction3;
         Hand var69 = Hand.MAIN_HAND;
         boolean var75 = this.flag;
         Helper144.method2178(var48, var60, var69, var75, var3);
      }

      Helper112 var44 = this.helper112;
      int var58 = var86;
      var44.setValue199(var58);
      this.execute52();
      return true;
   }

   public boolean method2072(double var1, boolean var3, boolean var4, double var5) {
      return this.method2071(var1, var3, var4, var5);
   }

   public void method2073(boolean var1, boolean var2, double var3) {
      if (this.direction3 == null) {
         if (this.direction == null) {
            return;
         }

         Helper126 var17 = this;
         Helper112 var18 = var17.helper112;
         if (var18 == null) {
            return;
         }
      } else {
         Helper126 var86 = this;
         Helper112 var87 = var86.helper112;
         if (var87 == null) {
            return;
         }
      }

      if (this.helper112.isFlag84()) {
         int var85;
         label40: {
            label39: {
               if (!this.flag6) {
                  BlockState var28 = this.blockItem.getBlock().getDefaultState();
                  ClientWorld var50 = MINECRAFTCLIENT.world;
                  BlockPos var61 = this.blockPos;
                  ShapeContext var8 = ShapeContext.absent();
                  VoxelShape var51 = var28.getCollisionShape(var50, var61, var8);
                  double var65 = this.blockPos.getX();
                  double var77 = this.blockPos.getY();
                  double var83 = this.blockPos.getZ();
                  VoxelShape var52 = var51.offset(var65, var77, var83);
                  Entity var13 = this.method2078(var52, true);
                  if (var13 != null) {
                     if (!var2) {
                        return;
                     }

                     if (!Helper144.method1200(var13, var3, var1)) {
                        return;
                     }
                  }

                  int var36 = method76();
                  var85 = var36;
                  Helper126 var37 = this;
                  Helper112 var38 = var37.helper112;
                  int var55 = var85;
                  var38.setValue83(var55);
                  Helper126 var39 = this;
                  Direction var40 = var39.direction3;
                  if (var40 != null) {
                     break label39;
                  }
               } else {
                  int var88 = method76();
                  var85 = var88;
                  Helper126 var89 = this;
                  Helper112 var90 = var89.helper112;
                  int var93 = var85;
                  var90.setValue83(var93);
                  Helper126 var91 = this;
                  Direction var92 = var91.direction3;
                  if (var92 != null) {
                     break label39;
                  }
               }

               if (this.direction != null) {
                  BlockPos var44 = this.blockPos;
                  Direction var57 = this.direction;
                  Hand var68 = Hand.MAIN_HAND;
                  boolean var72 = this.flag;
                  Helper144.method2177(var44, var57, var68, var72, var1);
               }
               break label40;
            }

            BlockPos var49 = this.blockPos;
            Direction var60 = this.direction3;
            Hand var69 = Hand.MAIN_HAND;
            boolean var74 = this.flag;
            Helper144.method2178(var49, var60, var69, var74, var1);
         }

         Helper112 var46 = this.helper112;
         int var58 = var85;
         var46.setValue199(var58);
         this.execute52();
      }
   }

   public void method2074(boolean var1, boolean var2, double var3) {
      this.method2073(var1, var2, var3);
   }

   public boolean method2075(double var1, boolean var3, boolean var4, double var5) {
      if (!this.method2069(var1, var4)) {
         return false;
      }

      int var86;
      label36: {
         label35: {
            label34: {
               if (!this.flag6) {
                  BlockState var25 = this.blockItem.getBlock().getDefaultState();
                  ClientWorld var50 = MINECRAFTCLIENT.world;
                  BlockPos var61 = this.blockPos;
                  ShapeContext var70 = ShapeContext.absent();
                  VoxelShape var51 = var25.getCollisionShape(var50, var61, var70);
                  double var65 = this.blockPos.getX();
                  double var78 = this.blockPos.getY();
                  double var84 = this.blockPos.getZ();
                  VoxelShape var52 = var51.offset(var65, var78, var84);
                  Entity var16 = this.method2078(var52, true);
                  if (var16 != null) {
                     if (!var4) {
                        return false;
                     }

                     if (!Helper144.method1200(var16, var5, var3)) {
                        return false;
                     }

                     int var87 = method76();
                     var86 = var87;
                     Helper126 var88 = this;
                     Helper112 var89 = var88.helper112;
                     int var92 = var86;
                     var89.setValue83(var92);
                     Helper126 var90 = this;
                     Direction var91 = var90.direction3;
                     if (var91 != null) {
                        break label35;
                     }
                     break label34;
                  }
               }

               int var34 = method76();
               var86 = var34;
               Helper126 var35 = this;
               Helper112 var36 = var35.helper112;
               int var55 = var86;
               var36.setValue83(var55);
               Helper126 var37 = this;
               Direction var38 = var37.direction3;
               if (var38 != null) {
                  break label35;
               }
            }

            if (this.direction != null) {
               BlockPos var42 = this.blockPos;
               Direction var57 = this.direction;
               Hand var68 = Hand.MAIN_HAND;
               boolean var73 = this.flag;
               Helper144.method2177(var42, var57, var68, var73, var3);
            }
            break label36;
         }

         BlockPos var48 = this.blockPos;
         Direction var60 = this.direction3;
         Hand var69 = Hand.MAIN_HAND;
         boolean var75 = this.flag;
         Helper144.method2178(var48, var60, var69, var75, var3);
      }

      Helper112 var44 = this.helper112;
      int var58 = var86;
      var44.setValue199(var58);
      this.execute52();
      return true;
   }

   public boolean method2076(double var1, boolean var3, boolean var4, double var5) {
      return this.method2075(var1, var3, var4, var5);
   }

   public void execute52() {
      BlockState var6 = this.blockItem.getBlock().getDefaultState();
      BlockPos var17 = this.blockPos;
      if (!Helper144.method2101(var6, var17)) {
         CopyOnWriteArrayList var8 = Helper144.COPYONWRITEARRAYLIST;
         BlockPos var19 = this.blockPos;
         boolean var9 = var8.add(var19);
      }

      if (!this.flag7) {
         PlaceEcho var3 = PlaceEcho.getPlaceEchoModule1726();
         if (var3 != null && var3.isFlag84()) {
            PlaceEcho var16 = var3;
            BlockPos var21 = this.blockPos;
            var16.setValue943(var21);
         }
      }
   }

   public boolean method2077(BlockState var1, BlockPos var2, ShapeContext var3, boolean var4) {
      ClientWorld var19 = MINECRAFTCLIENT.world;
      VoxelShape var11 = var1.getCollisionShape(var19, var2, var3);
      if (!var11.isEmpty()) {
         VoxelShape var20 = var11;
         double var24 = var2.getX();
         double var29 = this.blockPos.getY();
         double var33 = this.blockPos.getZ();
         VoxelShape var21 = var20.offset(var24, var29, var33);
         return this.method2078(var21, var4) == null;
      } else {
         return true;
      }
   }

   public Entity method2078(VoxelShape var1, boolean var2) {
      if (var1.isEmpty()) {
         return null;
      }

      List<Entity> var29;
      if (var2) {
         Box var30 = var1.getBoundingBox();
         var29 = this.method2079(var30);
      } else {
         Box var35 = var1.getBoundingBox();
         var29 = this.method1202(var35);
      }

      for (Entity var8 : var29) {
         if (!var8.isRemoved() && var8.intersectionChecked) {
            VoxelShape var33 = VoxelShapes.cuboid(var8.getBoundingBox());
            BooleanBiFunction var5 = BooleanBiFunction.AND;
            if (VoxelShapes.matchesAnywhere(var1, var33, var5)) {
               return var8;
            }
         }
      }

      return null;
   }

   public List<Entity> method1202(Box var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Object var3 = null;
      return var6.getOtherEntities((Entity)var3, var1, Helper126::method936);
   }

   public List<Entity> method2079(Box var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Object var3 = null;
      return var6.getOtherEntities((Entity)var3, var1, Helper126::method576);
   }

   public static boolean method576(Entity var0) {
      return var0 instanceof EndCrystalEntity;
   }

   public static boolean method936(Entity var0) {
      boolean var5;
      if (!var0.isSpectator()) {
         if (!(var0 instanceof EndCrystalEntity)) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   static {
      Helper98 var0 = new Helper98();
      HELPER98 = var0;
   }
}
