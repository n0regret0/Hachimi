package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.VanillaNCPEnum;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.PlaceEcho;
import net.hachimi.client.init.Managers;
import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.WorldChunk;

public class Helper135 implements Interface30 {
   public static final CopyOnWriteArrayList<BlockPos> COPYONWRITEARRAYLIST;
   public static final List<BlockPos> LIST;
   private static final double DOUBLEVAL = 0.4;
   private static final double DOUBLEVAL1 = 1.62;
   private static final double DOUBLEVAL2 = 2.0E-4;
   public static final List<Block> LIST3;

   public static boolean method1485(BlockPos var0, Direction var1) {
      AntiCheat var6 = AntiCheat.getAntiCheatModule756();
      VanillaNCPEnum var16;
      if (var6 != null) {
         var16 = var6.getVanillaNCPEnum761();
      } else {
         var16 = VanillaNCPEnum.Grim;
      }

      VanillaNCPEnum var7 = var16;
      int[] var9 = Helper136.ARRAY;
      int var17 = var7.ordinal();

      return switch (var9[var17]) {
         case 1 -> true;
         case 2 -> method2105(var0, var1);
         case 3 -> method2104(var0, var1);
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var13 = new MatchException((String)var4, (Throwable)var5);
            throw var13;
         }
      };
   }

   public static boolean method2082(BlockPos var0, Direction var1) {
      return method1485(var0, var1);
   }

   private static boolean method2104(BlockPos var0, Direction var1) {
      Box var12 = method2128(var0);
      double var54 = MINECRAFTCLIENT.player.getX();
      double var78 = MINECRAFTCLIENT.player.getY() + 0.4;
      double var82 = MINECRAFTCLIENT.player.getZ();
      double var85 = MINECRAFTCLIENT.player.getX();
      double var90 = MINECRAFTCLIENT.player.getY() + 1.62;
      double var94 = MINECRAFTCLIENT.player.getZ();
      Box var15 = new Box(var54, var78, var82, var85, var90, var94);
      Box var13 = var15.expand(2.0E-4);
      Box var17 = var13;
      Box var50 = var12;
      if (method2086(var17, var50)) {
         return true;
      }

      int[] var19 = Helper136.ARRAY1;
      int var52 = var1.ordinal();
      switch (var19[var52]) {
         case 1:
            double var40 = var13.minZ;
            double var70 = var12.minZ;
            boolean var26;
            if (var40 > var70) {
               var26 = false;
            } else {
               var26 = true;
            }

            return var26;
         case 2:
            double var36 = var13.maxZ;
            double var67 = var12.maxZ;
            if (var36 < var67) {
               return false;
            }
            break;
         case 3:
            double var23 = var13.maxX;
            double var58 = var12.maxX;
            if (var23 < var58) {
               return false;
            }
            break;
         case 4:
            double var44 = var13.minX;
            double var73 = var12.minX;
            if (var44 > var73) {
               return false;
            }
            break;
         case 5:
            double var32 = var13.maxY;
            double var64 = var12.maxY;
            if (var32 < var64) {
               return false;
            }
            break;
         case 6:
            double var28 = var13.minY;
            double var61 = var12.minY;
            if (var28 > var61) {
               return false;
            }
            break;
         default:
            Object var56 = null;
            Object var4 = null;
            MatchException var21 = new MatchException((String)var56, (Throwable)var4);
            throw var21;
      }

      return true;
   }

   private static boolean method2105(BlockPos var0, Direction var1) {
      ClientWorld var11 = MINECRAFTCLIENT.world;
      BlockPos var29 = var0.offset(var1);
      BlockState var12 = var11.getBlockState(var29);
      ClientWorld var31 = MINECRAFTCLIENT.world;
      BlockPos var52 = var0.offset(var1);
      if (var12.isFullCube(var31, var52)) {
         return false;
      }

      Vec3d var8 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var9 = var0.toCenterPos();
      ArrayList var20 = new ArrayList();
      ArrayList var10 = var20;
      ArrayList var21 = var10;
      double var33 = var8.x;
      double var54 = var9.x;
      double var35 = var33 - var54;
      Direction var56 = Direction.WEST;
      Direction var6 = Direction.EAST;
      List var37 = method2106(var35, var56, var6, false);
      boolean var22 = var21.addAll(var37);
      ArrayList var23 = var10;
      double var39 = var8.y;
      double var58 = var9.y;
      double var41 = var39 - var58;
      Direction var60 = Direction.DOWN;
      Direction var65 = Direction.UP;
      List var43 = method2106(var41, var60, var65, true);
      boolean var24 = var23.addAll(var43);
      ArrayList var25 = var10;
      double var45 = var8.z;
      double var62 = var9.z;
      double var47 = var45 - var62;
      Direction var64 = Direction.NORTH;
      Direction var66 = Direction.SOUTH;
      List var49 = method2106(var47, var64, var66, false);
      boolean var26 = var25.addAll(var49);
      return var10.contains(var1);
   }

   private static List<Direction> method2106(double var0, Direction var2, Direction var3, boolean var4) {
      ArrayList var5 = new ArrayList();
      ArrayList var8 = var5;
      if (var4) {
         if (var0 < -0.5) {
            boolean var14 = var8.add(var2);
         }

         if (var0 > 0.5) {
            boolean var19 = var8.add(var3);
         }
      } else {
         if (var0 < -0.5) {
            boolean var25 = var8.add(var2);
         }

         if (var0 > 0.5) {
            boolean var30 = var8.add(var3);
         }
      }

      return var8;
   }

   public static Direction method931(BlockPos var0) {
      Direction var4 = null;
      double var5 = 1.7976931348623157E308;
      Direction[] var7 = Direction.values();
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         int var19 = var9;
         int var2 = var8;
         if (var19 >= var2) {
            return var4;
         }

         Direction[] var21 = var7;
         int var36 = var9;
         Direction var10 = var21[var36];
         Direction var37 = var10;
         if (method2082(var0, var37)) {
            Vec3d var27 = MINECRAFTCLIENT.player.getEyePos();
            Direction var3 = var10;
            Vec3d var40 = var0.offset(var3).toCenterPos();
            double var11 = var27.squaredDistanceTo(var40);
            double var30 = var11;
            double var41 = var5;
            if (var30 < var41) {
               var5 = var11;
               var4 = var10;
            }
         }

         var9++;
      }
   }

   public static Direction method932(BlockPos var0) {
      Direction var4 = null;
      double var5 = 1.7976931348623157E308;
      Direction[] var7 = Direction.values();
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         int var19 = var9;
         int var2 = var8;
         if (var19 >= var2) {
            if (var4 != null) {
               return var4;
            }

            double var78 = 1.7976931348623157E308;
            Direction var77 = Direction.UP;
            Direction[] var80 = Direction.values();
            int var81 = var80.length;
            int var82 = 0;

            while (true) {
               int var29 = var82;
               int var61 = var81;
               if (var29 >= var61) {
                  return var77;
               }

               Direction[] var30 = var80;
               int var62 = var82;
               Direction var10 = var30[var62];
               Direction var63 = var10;
               if (method2082(var0, var63)) {
                  Vec3d var36 = MINECRAFTCLIENT.player.getEyePos();
                  Direction var3 = var10;
                  Vec3d var66 = var0.offset(var3).toCenterPos();
                  double var11 = var36.squaredDistanceTo(var66);
                  double var39 = var11;
                  double var72 = var78;
                  if (var39 < var72) {
                     var78 = var11;
                     var77 = var10;
                  }
               }

               var82++;
            }
         }

         Direction[] var46 = var7;
         int var67 = var9;
         Direction var83 = var46[var67];
         Direction var68 = var83;
         if (method2125(var0, var68)) {
            Vec3d var52 = MINECRAFTCLIENT.player.getEyePos();
            Direction var74 = var83;
            Vec3d var71 = var0.offset(var74).toCenterPos();
            double var84 = var52.squaredDistanceTo(var71);
            double var55 = var84;
            double var75 = var5;
            if (var55 < var75) {
               var5 = var84;
               var4 = var83;
            }
         }

         var9++;
      }
   }

   public static Direction method2107(BlockPos var0) {
      Predicate var4 = (Predicate)null;
      return method2108(var0, var4);
   }

   public static Direction method2108(BlockPos var0, Predicate<Direction> var1) {
      return method2109(var0, var1, false);
   }

   public static Direction method2109(BlockPos var0, Predicate<Direction> var1, boolean var2) {
      if (var0 == null) {
         return null;
      }

      double var12 = 1.7976931348623157E308;
      Direction var14 = null;
      Direction[] var15 = Direction.values();
      int var16 = var15.length;
      int var17 = 0;

      while (true) {
         int var30 = var17;
         int var4 = var16;
         if (var30 >= var4) {
            return var14;
         }

         label34: {
            Direction[] var32 = var15;
            int var58 = var17;
            Direction var18 = var32[var58];
            BlockPos var19;
            if (var1 != null) {
               Direction var59 = var18;
               if (!var1.test(var59)) {
                  break label34;
               }

               BlockPos var37 = var0;
               Direction var60 = var18;
               BlockPos var38 = var37.offset(var60);
               var19 = var38;
               BlockPos var39 = var19;
               boolean var61 = var2;
               boolean var40 = method709(var39, var61);
               if (!var40) {
                  break label34;
               }
            } else {
               BlockPos var87 = var0;
               Direction var91 = var18;
               BlockPos var88 = var87.offset(var91);
               var19 = var88;
               BlockPos var89 = var19;
               boolean var92 = var2;
               boolean var90 = method709(var89, var92);
               if (!var90) {
                  break label34;
               }
            }

            ClientWorld var42 = MINECRAFTCLIENT.world;
            BlockPos var62 = var19;
            if (!var42.getBlockState(var62).isReplaceable()) {
               BlockPos var45 = var19;
               Direction var64 = var18.getOpposite();
               if (method2082(var45, var64)) {
                  Vec3d var49 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var66 = var0.toCenterPos();
                  double var71 = var18.getOffsetX() * 0.5;
                  double var79 = var18.getOffsetY() * 0.5;
                  double var85 = var18.getOffsetZ() * 0.5;
                  Vec3d var67 = var66.add(var71, var79, var85);
                  double var20 = var49.squaredDistanceTo(var67);
                  double var52 = var20;
                  double var73 = var12;
                  if (var52 < var73) {
                     var12 = var20;
                     var14 = var18;
                  }
               }
            }
         }

         var17++;
      }
   }

   public static List<Direction> method2110(BlockPos var0, Predicate<Direction> var1) {
      return method2111(var0, var1, false);
   }

   public static List<Direction> method2111(BlockPos var0, Predicate<Direction> var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = var3;
      if (var0 == null) {
         return var4;
      }

      Direction[] var5 = Direction.values();
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         int var16 = var7;
         int var37 = var6;
         if (var16 >= var37) {
            return var4;
         }

         label31: {
            Direction[] var17 = var5;
            int var38 = var7;
            Direction var8 = var17[var38];
            BlockPos var9;
            BlockState var10;
            if (var1 != null) {
               Direction var39 = var8;
               if (!var1.test(var39)) {
                  break label31;
               }

               BlockPos var22 = var0;
               Direction var40 = var8;
               BlockPos var23 = var22.offset(var40);
               var9 = var23;
               MinecraftClient var24 = MINECRAFTCLIENT;
               ClientWorld var25 = var24.world;
               BlockPos var41 = var9;
               BlockState var26 = var25.getBlockState(var41);
               var10 = var26;
               BlockPos var27 = var9;
               boolean var42 = var2;
               boolean var28 = method709(var27, var42);
               if (!var28) {
                  break label31;
               }
            } else {
               BlockPos var46 = var0;
               Direction var53 = var8;
               BlockPos var47 = var46.offset(var53);
               var9 = var47;
               MinecraftClient var48 = MINECRAFTCLIENT;
               ClientWorld var49 = var48.world;
               BlockPos var54 = var9;
               BlockState var50 = var49.getBlockState(var54);
               var10 = var50;
               BlockPos var51 = var9;
               boolean var55 = var2;
               boolean var52 = method709(var51, var55);
               if (!var52) {
                  break label31;
               }
            }

            if (!var10.isReplaceable()) {
               BlockPos var31 = var9;
               Direction var44 = var8.getOpposite();
               if (method2082(var31, var44)) {
                  ArrayList var33 = var4;
                  Direction var45 = var8;
                  boolean var34 = var33.add(var45);
               }
            }
         }

         var7++;
      }
   }

   public static Direction method2112(BlockPos var0, double var1) {
      if (var0 == null) {
         return null;
      }

      double var12 = 1.7976931348623157E308;
      Direction var14 = null;
      Direction[] var15 = Direction.values();
      int var16 = var15.length;
      int var17 = 0;

      while (true) {
         int var30 = var17;
         int var4 = var16;
         if (var30 >= var4) {
            return var14;
         }

         Direction[] var31 = var15;
         int var60 = var17;
         Direction var18 = var31[var60];
         Direction var61 = var18;
         BlockPos var19 = var0.offset(var61);
         if (method709(var19, false)) {
            ClientWorld var38 = MINECRAFTCLIENT.world;
            BlockPos var63 = var19;
            if (!var38.getBlockState(var63).isReplaceable()) {
               BlockPos var41 = var19;
               Direction var65 = var18.getOpposite();
               if (method1485(var41, var65)) {
                  Vec3d var45 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var67 = var0.toCenterPos();
                  double var72 = var18.getOffsetX() * 0.5;
                  double var82 = var18.getOffsetY() * 0.5;
                  double var88 = var18.getOffsetZ() * 0.5;
                  Vec3d var68 = var67.add(var72, var82, var88);
                  double var20 = var45.squaredDistanceTo(var68);
                  if (!(Math.sqrt(var20) > var1)) {
                     double var53 = var20;
                     double var76 = var12;
                     if (var53 < var76) {
                        var12 = var20;
                        var14 = var18;
                     }
                  }
               }
            }
         }

         var17++;
      }
   }

   private static Direction method2113(BlockPos var0, Predicate<Direction> var1, double var2) {
      if (var0 == null) {
         return null;
      }

      double var13 = 1.7976931348623157E308;
      Direction var15 = null;
      Direction[] var16 = Direction.values();
      int var17 = var16.length;
      int var18 = 0;

      while (true) {
         int var31 = var18;
         int var5 = var17;
         if (var31 >= var5) {
            return var15;
         }

         label36: {
            Direction[] var32 = var16;
            int var64 = var18;
            Direction var19 = var32[var64];
            BlockPos var20;
            if (var1 != null) {
               Direction var65 = var19;
               if (!var1.test(var65)) {
                  break label36;
               }

               BlockPos var37 = var0;
               Direction var66 = var19;
               BlockPos var38 = var37.offset(var66);
               var20 = var38;
               BlockPos var39 = var20;
               boolean var67 = false;
               boolean var40 = method709(var39, var67);
               if (!var40) {
                  break label36;
               }
            } else {
               BlockPos var95 = var0;
               Direction var99 = var19;
               BlockPos var96 = var95.offset(var99);
               var20 = var96;
               BlockPos var97 = var20;
               boolean var100 = false;
               boolean var98 = method709(var97, var100);
               if (!var98) {
                  break label36;
               }
            }

            ClientWorld var42 = MINECRAFTCLIENT.world;
            BlockPos var68 = var20;
            if (!var42.getBlockState(var68).isReplaceable()) {
               BlockPos var45 = var20;
               Direction var70 = var19.getOpposite();
               if (method1485(var45, var70)) {
                  Vec3d var49 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var72 = var0.toCenterPos();
                  double var77 = var19.getOffsetX() * 0.5;
                  double var87 = var19.getOffsetY() * 0.5;
                  double var93 = var19.getOffsetZ() * 0.5;
                  Vec3d var73 = var72.add(var77, var87, var93);
                  double var21 = var49.squaredDistanceTo(var73);
                  if (!(Math.sqrt(var21) > var2)) {
                     double var57 = var21;
                     double var81 = var13;
                     if (var57 < var81) {
                        var13 = var21;
                        var15 = var19;
                     }
                  }
               }
            }
         }

         var18++;
      }
   }

   public static boolean method438(BlockPos var0) {
      return method709(var0, false);
   }

   public static boolean method709(BlockPos var0, boolean var1) {
      BlockState var4 = MINECRAFTCLIENT.world.getBlockState(var0);
      Block var5 = var4.getBlock();
      List var11 = LIST3;
      Block var24 = var5;
      boolean var23;
      if (!var11.contains(var24)) {
         if (var5 instanceof BedBlock) {
            var23 = true;
         } else {
            var23 = false;
         }
      } else {
         var23 = true;
      }

      boolean var6 = var23;
      boolean var22;
      if (var4.isSolid()) {
         if (!var6 || MINECRAFTCLIENT.player.isSneaking()) {
            var22 = true;
         } else if (var1) {
            var22 = true;
         } else {
            var22 = false;
         }
      } else {
         var22 = false;
      }

      return var22;
   }

   public static boolean method1212(Block var0) {
      boolean var29;
      if (var0 instanceof CraftingTableBlock
         || var0 instanceof AnvilBlock
         || var0 instanceof LoomBlock
         || var0 instanceof CartographyTableBlock
         || var0 instanceof GrindstoneBlock
         || var0 instanceof StonecutterBlock
         || var0 instanceof ButtonBlock
         || var0 instanceof AbstractPressurePlateBlock
         || var0 instanceof BlockWithEntity
         || var0 instanceof BedBlock
         || var0 instanceof FenceGateBlock
         || var0 instanceof DoorBlock
         || var0 instanceof NoteBlock) {
         var29 = true;
      } else if (var0 instanceof TrapdoorBlock) {
         var29 = true;
      } else {
         var29 = false;
      }

      return var29;
   }

   public static boolean method603(BlockPos var0) {
      return var0.getY() >= 320 ? false : MINECRAFTCLIENT.world.getBlockState(var0).isReplaceable();
   }

   public static boolean method696(BlockPos var0) {
      Object var2 = null;
      return method2114(var0, (Predicate<Direction>)var2);
   }

   public static boolean method2114(BlockPos var0, Predicate<Direction> var1) {
      if (method2108(var0, var1) == null) {
         return false;
      }

      if (!method603(var0)) {
         return false;
      }

      boolean var9;
      if (!method2117(var0, false)) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public static boolean method710(BlockPos var0, double var1) {
      Object var4 = null;
      if (method2113(var0, (Predicate<Direction>)var4, var1) == null) {
         return false;
      }

      if (!method603(var0)) {
         return false;
      }

      boolean var13;
      if (!method2117(var0, false)) {
         var13 = true;
      } else {
         var13 = false;
      }

      return var13;
   }

   public static boolean method2115(BlockPos var0, double var1, boolean var3) {
      Object var5 = null;
      if (method2113(var0, (Predicate<Direction>)var5, var1) == null) {
         return false;
      }

      if (!method603(var0)) {
         return false;
      }

      boolean var15;
      if (!method2117(var0, var3)) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   public static boolean method2116(BlockPos var0, boolean var1) {
      if (!method603(var0)) {
         return false;
      }

      boolean var8;
      if (!method2117(var0, var1)) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public static boolean method708(BlockPos var0) {
      if (!MINECRAFTCLIENT.world.isAir(var0)) {
         return false;
      }

      BlockPos var3 = var0.down();
      ClientWorld var11 = MINECRAFTCLIENT.world;
      BlockPos var32 = var3;
      Block var4 = var11.getBlockState(var32).getBlock();
      Block var14 = var4;
      Block var33 = Blocks.OBSIDIAN;
      if (var14 != var33) {
         Block var15 = var4;
         Block var34 = Blocks.BEDROCK;
         if (var15 != var34) {
            return false;
         }

         BlockPos var17 = var3;
         Direction var18 = method931(var17);
         if (var18 == null) {
            return false;
         }
      } else {
         BlockPos var36 = var3;
         Direction var37 = method931(var36);
         if (var37 == null) {
            return false;
         }
      }

      BlockPos var5 = var0.up();
      ClientWorld var22 = MINECRAFTCLIENT.world;
      BlockPos var35 = var5;
      if (!var22.isAir(var35)) {
         return false;
      }

      boolean var29;
      if (!method2118(var0, false)) {
         if (!method2118(var5, false)) {
            var29 = true;
         } else {
            var29 = false;
         }
      } else {
         var29 = false;
      }

      return var29;
   }

   public static boolean method711(BlockPos var0) {
      Box var1 = new Box(var0);

      for (EndCrystalEntity var4 : method2079(var1)) {
         if (var4.isAlive() && var4.getBlockPos().equals(var0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean method2117(BlockPos var0, boolean var1) {
      Box var2 = new Box(var0);

      for (Entity var5 : method1202(var2)) {
         if (var5.isAlive()
            && !(var5 instanceof ItemEntity)
            && !(var5 instanceof ExperienceOrbEntity)
            && !(var5 instanceof ExperienceBottleEntity)
            && !(var5 instanceof ArrowEntity)) {
            if (!var1) {
               return true;
            }

            if (!(var5 instanceof EndCrystalEntity)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean method1479(BlockPos var0, boolean var1, boolean var2) {
      Box var3 = new Box(var0);
      Iterator var5 = method1202(var3).iterator();

      while (true) {
         if (!var5.hasNext()) {
            return false;
         }

         Entity var6 = (Entity)var5.next();
         if (var6.isAlive()
            && !(var6 instanceof ItemEntity)
            && !(var6 instanceof ExperienceOrbEntity)
            && !(var6 instanceof ExperienceBottleEntity)
            && !(var6 instanceof ArrowEntity)) {
            if (var1) {
               if (var6 instanceof EndCrystalEntity) {
                  continue;
               }

               boolean var27 = var2;
               if (!var27) {
                  break;
               }
            } else {
               boolean var31 = var2;
               if (!var31) {
                  break;
               }
            }

            if (!(var6 instanceof PlayerEntity)) {
               return true;
            }
         }
      }

      return true;
   }

   public static boolean method2118(BlockPos var0, boolean var1) {
      Box var2 = new Box(var0);

      for (Entity var5 : method1202(var2)) {
         if (var5.isAlive()) {
            if (!var1) {
               return true;
            }

            if (!(var5 instanceof EndCrystalEntity)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean method2119(BlockPos var0, boolean var1, boolean var2) {
      Box var3 = new Box(var0);
      Iterator var5 = method1202(var3).iterator();

      while (true) {
         if (!var5.hasNext()) {
            return true;
         }

         Entity var6 = (Entity)var5.next();
         if (var6.isAlive()) {
            if (var2) {
               if (var6 instanceof ItemEntity) {
                  continue;
               }

               boolean var20 = var1;
               if (!var20) {
                  break;
               }
            } else {
               boolean var24 = var1;
               if (!var24) {
                  break;
               }
            }

            if (!(var6 instanceof EndCrystalEntity)) {
               return false;
            }
         }
      }

      return false;
   }

   public static boolean method1580(BlockPos var0) {
      Box var1 = new Box(var0);
      Iterator var3 = method1202(var1).iterator();

      while (var3.hasNext()) {
         if ((Entity)var3.next() instanceof PlayerEntity) {
            return true;
         }
      }

      return false;
   }

   public static boolean method1582(BlockPos var0) {
      Box var1 = new Box(var0);
      Iterator var3 = method2079(var1).iterator();

      while (var3.hasNext()) {
         if (((EndCrystalEntity)var3.next()).isAlive()) {
            return true;
         }
      }

      return false;
   }

   public static boolean method1583(BlockPos var0) {
      Box var1 = new Box(var0);

      for (EndCrystalEntity var4 : method2079(var1)) {
         if (var4.isAlive() && var4.getBlockPos().equals(var0)) {
            return true;
         }
      }

      return false;
   }

   public static List<Entity> method1202(Box var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = var1;

      for (Entity var4 : MINECRAFTCLIENT.world.getEntities()) {
         if (var4 != null && var4.getBoundingBox().intersects(var0)) {
            ArrayList var18 = var2;
            Entity var22 = var4;
            boolean var19 = var18.add(var22);
         }
      }

      return var2;
   }

   public static List<EndCrystalEntity> method2079(Box var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = var1;

      for (Entity var4 : MINECRAFTCLIENT.world.getEntities()) {
         if (var4 instanceof EndCrystalEntity var5 && var5.getBoundingBox().intersects(var0)) {
            ArrayList var22 = var2;
            EndCrystalEntity var26 = var5;
            boolean var23 = var22.add(var26);
         }
      }

      return var2;
   }

   public static List<BlockPos> method1858(double var0) {
      Vec3d var7 = MINECRAFTCLIENT.player.getEyePos();
      return method1035(var0, var7);
   }

   public static List<BlockPos> method1035(double var0, Vec3d var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var8 = var3;
      double var9 = var2.x - var0;

      while (true) {
         double var21 = var9;
         double var71 = var2.x + var0;
         if (!(var21 < var71)) {
            return var8;
         }

         double var11 = var2.z - var0;

         while (true) {
            double var30 = var11;
            double var78 = var2.z + var0;
            if (!(var30 < var78)) {
               var9++;
               break;
            }

            double var13 = var2.y - var0;

            while (true) {
               double var38 = var13;
               double var85 = var2.y + var0;
               if (!(var38 < var85)) {
                  var11++;
                  break;
               }

               double var41 = var9;
               double var87 = var13;
               double var101 = var11;
               BlockPos var15 = BlockPos.ofFloored(var41, var87, var101);
               if (var15.toCenterPos().distanceTo(var2) <= var0) {
                  ArrayList var49 = var8;
                  BlockPos var66 = var15;
                  if (!var49.contains(var66)) {
                     ArrayList var51 = var8;
                     BlockPos var67 = var15;
                     boolean var52 = var51.add(var67);
                  }
               }

               var13++;
            }
         }
      }
   }

   public static void method2120(BlockPos var0, Direction var1, boolean var2) {
      BlockPos var6 = var0.offset(var1);
      Direction var8 = var1.getOpposite();
      method2121(var6, var8, var2);
   }

   public static void method2121(BlockPos var0, Direction var1, boolean var2) {
      double var45 = var0.getX() + 0.5;
      double var59 = var1.getOffsetX() * 0.5;
      double var47 = var45 + var59;
      double var65 = var0.getY() + 0.5;
      double var76 = var1.getOffsetY() * 0.5;
      double var67 = var65 + var76;
      double var82 = var0.getZ() + 0.5;
      double var92 = var1.getOffsetZ() * 0.5;
      double var84 = var82 + var92;
      Vec3d var3 = new Vec3d(var47, var67, var84);
      Vec3d var15 = var3;
      if (var2) {
         Vec3d var21 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var34 = var15;
         float[] var16 = Helper109.method1953(var21, var34);
         Manager8 var23 = Managers.manager8;
         float var36 = var16[0];
         float var51 = var16[1];
         var23.method683(var36, var51);
      }

      Vec3d var52 = var15;
      BlockHitResult var24 = new BlockHitResult(var52, var1, var0, false);
      BlockHitResult var94 = var24;
      Managers.singleplayerManager.setValue614(var1x -> {
         Hand var3x = Hand.MAIN_HAND;
         return new PlayerInteractBlockC2SPacket(var3x, var94, var1x);
      });
      SingleplayerManager var26 = Managers.singleplayerManager;
      Hand var54 = Hand.MAIN_HAND;
      HandSwingC2SPacket var39 = new HandSwingC2SPacket(var54);
      var26.setValue612(var39);
      boolean var28 = COPYONWRITEARRAYLIST.add(var0);
      PlaceEcho var17 = PlaceEcho.getPlaceEchoModule1726();
      if (var17 != null && var17.isFlag84()) {
         var17.setValue943(var0);
      }
   }

   public static boolean method2122(BlockPos var0, boolean var1) {
      Object var3 = null;
      return method2123(var0, (Predicate<Direction>)var3, var1);
   }

   public static boolean method2123(BlockPos var0, Predicate<Direction> var1, boolean var2) {
      Direction var6 = method2108(var0, var1);
      if (var6 == null) {
         return false;
      }

      Direction var12 = var6;
      method2120(var0, var12, var2);
      return true;
   }

   public static void method2124(BlockPos var0, Direction var1, Direction var2, boolean var3) {
      double var19 = 0.5;
      Direction var6 = Direction.UP;
      if (var2 == var6) {
         var19 += 0.1;
      }

      Direction var51 = Direction.DOWN;
      if (var2 == var51) {
         var19 -= 0.1;
      }

      double var66 = var0.getX() + 0.5;
      double var80 = var1.getOffsetX() * 0.5;
      double var68 = var66 + var80;
      double var84 = var0.getY();
      double var91 = var19;
      double var86 = var84 + var91;
      double var97 = var1.getOffsetY() * 0.5;
      double var88 = var86 + var97;
      double var103 = var0.getZ() + 0.5;
      double var113 = var1.getOffsetZ() * 0.5;
      double var105 = var103 + var113;
      Vec3d var34 = new Vec3d(var68, var88, var105);
      Vec3d var21 = var34;
      if (var3) {
         Vec3d var38 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var52 = var21;
         float[] var22 = Helper109.method1953(var38, var52);
         Manager8 var40 = Managers.manager8;
         float var54 = var22[0];
         float var72 = var22[1];
         var40.method683(var54, var72);
      }

      Vec3d var73 = var21;
      BlockHitResult var41 = new BlockHitResult(var73, var1, var0, false);
      BlockHitResult var115 = var41;
      Managers.singleplayerManager.setValue614(var1x -> {
         Hand var3x = Hand.MAIN_HAND;
         return new PlayerInteractBlockC2SPacket(var3x, var115, var1x);
      });
      SingleplayerManager var43 = Managers.singleplayerManager;
      Hand var75 = Hand.MAIN_HAND;
      HandSwingC2SPacket var57 = new HandSwingC2SPacket(var75);
      var43.setValue612(var57);
      boolean var45 = COPYONWRITEARRAYLIST.add(var0);
      PlaceEcho var23 = PlaceEcho.getPlaceEchoModule1726();
      if (var23 != null && var23.isFlag84()) {
         var23.setValue943(var0);
      }
   }

   public static boolean method2125(BlockPos var0, Direction var1) {
      Vec3d var14 = var0.toCenterPos();
      double var26 = var1.getOffsetX() * 0.5;
      double var34 = var1.getOffsetY() * 0.5;
      double var43 = var1.getOffsetZ() * 0.5;
      Vec3d var12 = var14.add(var26, var34, var43);
      ClientWorld var17 = MINECRAFTCLIENT.world;
      Vec3d var38 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var6 = var12;
      ShapeType var45 = ShapeType.COLLIDER;
      FluidHandling var9 = FluidHandling.NONE;
      ClientPlayerEntity var47 = MINECRAFTCLIENT.player;
      RaycastContext var28 = new RaycastContext(var38, var6, var45, var9, var47);
      BlockHitResult var13 = var17.raycast(var28);
      boolean var22;
      if (var13 != null) {
         Type var21 = var13.getType();
         Type var29 = Type.MISS;
         if (var21 == var29) {
            var22 = true;
         } else {
            var22 = false;
         }
      } else {
         var22 = true;
      }

      return var22;
   }

   public static Block method2126(BlockPos var0) {
      return MINECRAFTCLIENT.world.getBlockState(var0).getBlock();
   }

   public static boolean method1532(Block var0) {
      boolean var6;
      if (!LIST3.contains(var0)) {
         if (var0 instanceof BedBlock) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = true;
      }

      return var6;
   }

   public static Vec3d method2127(Entity var0) {
      Vec3d var4 = MINECRAFTCLIENT.player.getEyePos();
      Box var6 = var0.getBoundingBox();
      return method1126(var4, var6);
   }

   public static Vec3d method1126(Vec3d var0, Box var1) {
      double var8 = var0.x;
      double var12 = var1.minX;
      double var19 = var1.maxX;
      double var10 = MathHelper.clamp(var8, var12, var19);
      double var15 = var0.y;
      double var22 = var1.minY;
      double var29 = var1.maxY;
      double var17 = MathHelper.clamp(var15, var22, var29);
      double var25 = var0.z;
      double var32 = var1.minZ;
      double var34 = var1.maxZ;
      double var27 = MathHelper.clamp(var25, var32, var34);
      return new Vec3d(var10, var17, var27);
   }

   private static Box method2128(BlockPos var0) {
      Box var1 = new Box(var0);
      Box var15 = var1;
      BlockState var32 = MINECRAFTCLIENT.world.getBlockState(var0);
      ClientWorld var76 = MINECRAFTCLIENT.world;
      VoxelShape var33 = var32.getCollisionShape(var76, var0);
      double var79 = var0.getX();
      double var103 = var0.getY();
      double var106 = var0.getZ();

      for (Box var17 : var33.offset(var79, var103, var106).getBoundingBoxes()) {
         double var43 = var17.minX;
         double var83 = var15.minX;
         double var18 = Math.max(var43, var83);
         double var48 = var17.minY;
         double var86 = var15.minY;
         double var20 = Math.max(var48, var86);
         double var53 = var17.minZ;
         double var89 = var15.minZ;
         double var22 = Math.max(var53, var89);
         double var58 = var17.maxX;
         double var92 = var15.maxX;
         double var24 = Math.min(var58, var92);
         double var63 = var17.maxY;
         double var95 = var15.maxY;
         double var26 = Math.min(var63, var95);
         double var68 = var17.maxZ;
         double var98 = var15.maxZ;
         double var28 = Math.min(var68, var98);
         double var100 = var18;
         double var4 = var20;
         double var7 = var22;
         double var9 = var24;
         double var11 = var26;
         double var13 = var28;
         Box var72 = new Box(var100, var4, var7, var9, var11, var13);
         var15 = var72;
      }

      return var15;
   }

   private static boolean method2086(Box var0, Box var1) {
      double var7 = var1.maxX - 1.0E-7;
      double var42 = var0.minX;
      boolean var40;
      if (var7 > var42) {
         double var13 = var1.minX + 1.0E-7;
         double var47 = var0.maxX;
         if (var13 < var47) {
            double var19 = var1.maxY - 1.0E-7;
            double var52 = var0.minY;
            if (var19 > var52) {
               double var25 = var1.minY + 1.0E-7;
               double var57 = var0.maxY;
               if (var25 < var57) {
                  double var31 = var1.maxZ - 1.0E-7;
                  double var62 = var0.minZ;
                  if (var31 > var62) {
                     double var37 = var1.minZ + 1.0E-7;
                     double var67 = var0.maxZ;
                     if (var37 < var67) {
                        var40 = true;
                        return var40;
                     }
                  }
               }
            }
         }

         var40 = false;
      } else {
         var40 = false;
      }

      return var40;
   }

   public static void setValue943(BlockPos var0) {
      Predicate var11 = (Predicate)null;
      Direction var4 = method2108(var0, var11);
      if (var4 != null) {
         boolean var8 = COPYONWRITEARRAYLIST.add(var0);
         Direction var13 = var4;
         BlockPos var10 = var0.offset(var13);
         Direction var15 = var4.getOpposite();
         Hand var3 = Hand.MAIN_HAND;
         method2129(var10, var15, var3);
      }
   }

   public static void method2129(BlockPos var0, Direction var1, Hand var2) {
      double var26 = var0.getX() + 0.5;
      double var37 = var1.getOffsetX() * 0.5;
      double var28 = var26 + var37;
      double var43 = var0.getY() + 0.5;
      double var54 = var1.getOffsetY() * 0.5;
      double var45 = var43 + var54;
      double var60 = var0.getZ() + 0.5;
      double var70 = var1.getOffsetZ() * 0.5;
      double var62 = var60 + var70;
      Vec3d var3 = new Vec3d(var28, var45, var62);
      Vec3d var15 = var3;
      Vec3d var30 = var15;
      BlockHitResult var17 = new BlockHitResult(var30, var1, var0, false);
      BlockHitResult var16 = var17;
      SingleplayerManager var18 = Managers.singleplayerManager;
      BlockHitResult var31 = var16;
      var18.setValue614(var2x -> new PlayerInteractBlockC2SPacket(var2, var31, var2x));
      SingleplayerManager var19 = Managers.singleplayerManager;
      HandSwingC2SPacket var22 = new HandSwingC2SPacket(var2);
      var19.setValue612(var22);
   }

   public static Direction method2130(BlockPos var0) {
      return method931(var0);
   }

   public static BlockPos method2131(Block var0, float var1) {
      for (BlockPos var5 : method1858(var1)) {
         ClientWorld var17 = MINECRAFTCLIENT.world;
         BlockPos var3 = var5;
         if (var17.getBlockState(var3).getBlock() == var0) {
            return var5;
         }
      }

      return null;
   }

   public static ArrayList<BlockEntity> getArrayList2132() {
      Stream<BlockEntity> var2 = getStream2133().flatMap(var0 -> var0.getBlockEntities().values().stream());
      Collector<BlockEntity, ?, ArrayList<BlockEntity>> var6 = Collectors.toCollection(ArrayList::new);
      return var2.collect(var6);
   }

   public static Stream<WorldChunk> getStream2133() {
      int var27 = MINECRAFTCLIENT.options.getClampedViewDistance();
      int var5 = Math.max(2, var27) + 3;
      int var6 = var5 * 2 + 1;
      ChunkPos var7 = MINECRAFTCLIENT.player.getChunkPos();
      int var41 = var7.x;
      int var3 = var5;
      int var42 = var41 - var3;
      int var48 = var7.z;
      int var4 = var5;
      int var49 = var48 - var4;
      ChunkPos var18 = new ChunkPos(var42, var49);
      ChunkPos var8 = var18;
      int var44 = var7.x;
      int var50 = var5;
      int var45 = var44 + var50;
      int var52 = var7.z;
      int var57 = var5;
      int var53 = var52 + var57;
      ChunkPos var19 = new ChunkPos(var45, var53);
      ChunkPos var9 = var19;
      ChunkPos var20 = var8;
      ChunkPos var31 = var9;
      ChunkPos var46 = var8;
      Stream<ChunkPos> var21 = Stream.iterate(var20, var2 -> {
         int var7x = var2.x + 1;
         int var8x = var2.z;
         int var13 = var7x;
         int var18x = var31.x;
         if (var13 > var18x) {
            var7x = var46.x;
            var8x++;
         }

         int var5x = var7x;
         int var6x = var8x;
         return new ChunkPos(var5x, var6x);
      });
      long var34 = var6;
      long var55 = var6;
      long var36 = var34 * var55;
      return var21.limit(var36).filter(var0 -> {
         ClientWorld var4x = MINECRAFTCLIENT.world;
         int var6x = var0.x;
         int var7x = var0.z;
         return var4x.isChunkLoaded(var6x, var7x);
      }).map(var0 -> {
         ClientWorld var4x = MINECRAFTCLIENT.world;
         int var6x = var0.x;
         int var7x = var0.z;
         return var4x.getChunk(var6x, var7x);
      }).filter(Objects::nonNull);
   }

   public static double method1667(double var0, double var2) {
      double var9 = MINECRAFTCLIENT.player.getX() - var0;
      double var11 = MINECRAFTCLIENT.player.getZ() - var2;
      double var24 = var9;
      double var34 = var9;
      double var26 = var24 * var34;
      double var36 = var11;
      double var7 = var11;
      double var38 = var36 * var7;
      return Math.sqrt(var26 + var38);
   }

   static {
      CopyOnWriteArrayList var0 = new CopyOnWriteArrayList();
      COPYONWRITEARRAYLIST = var0;
      LIST = COPYONWRITEARRAYLIST;
      Block[] var5 = new Block[30];
      Block var2 = Blocks.ENDER_CHEST;
      var5[0] = var2;
      Block var36 = Blocks.CHEST;
      var5[1] = var36;
      Block var37 = Blocks.TRAPPED_CHEST;
      var5[2] = var37;
      Block var38 = Blocks.CRAFTING_TABLE;
      var5[3] = var38;
      Block var39 = Blocks.ANVIL;
      var5[4] = var39;
      Block var40 = Blocks.BREWING_STAND;
      var5[5] = var40;
      Block var41 = Blocks.HOPPER;
      var5[6] = var41;
      Block var42 = Blocks.DROPPER;
      var5[7] = var42;
      Block var43 = Blocks.DISPENSER;
      var5[8] = var43;
      Block var44 = Blocks.ENCHANTING_TABLE;
      var5[9] = var44;
      Block var45 = Blocks.BIRCH_TRAPDOOR;
      var5[10] = var45;
      Block var46 = Blocks.BAMBOO_TRAPDOOR;
      var5[11] = var46;
      Block var47 = Blocks.DARK_OAK_TRAPDOOR;
      var5[12] = var47;
      Block var48 = Blocks.CHERRY_TRAPDOOR;
      var5[13] = var48;
      Block var49 = Blocks.ACACIA_TRAPDOOR;
      var5[14] = var49;
      Block var50 = Blocks.WHITE_SHULKER_BOX;
      var5[15] = var50;
      Block var51 = Blocks.ORANGE_SHULKER_BOX;
      var5[16] = var51;
      Block var52 = Blocks.MAGENTA_SHULKER_BOX;
      var5[17] = var52;
      Block var53 = Blocks.LIGHT_BLUE_SHULKER_BOX;
      var5[18] = var53;
      Block var54 = Blocks.YELLOW_SHULKER_BOX;
      var5[19] = var54;
      Block var55 = Blocks.LIME_SHULKER_BOX;
      var5[20] = var55;
      Block var56 = Blocks.PINK_SHULKER_BOX;
      var5[21] = var56;
      Block var57 = Blocks.GRAY_SHULKER_BOX;
      var5[22] = var57;
      Block var58 = Blocks.CYAN_SHULKER_BOX;
      var5[23] = var58;
      Block var59 = Blocks.PURPLE_SHULKER_BOX;
      var5[24] = var59;
      Block var60 = Blocks.BLUE_SHULKER_BOX;
      var5[25] = var60;
      Block var61 = Blocks.BROWN_SHULKER_BOX;
      var5[26] = var61;
      Block var62 = Blocks.GREEN_SHULKER_BOX;
      var5[27] = var62;
      Block var63 = Blocks.RED_SHULKER_BOX;
      var5[28] = var63;
      Block var64 = Blocks.BLACK_SHULKER_BOX;
      var5[29] = var64;
      LIST3 = Arrays.asList(var5);
   }
}
