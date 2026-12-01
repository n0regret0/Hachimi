package net.hachimi.client.impl.manager;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.Interface26;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.module.AirPlace;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.PlaceEcho;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper135;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper146;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Manager14 implements Interface30 {
   private final Map<Integer, Integer> map;

   public Manager14() {
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      this.map = var2;
      EventBus.INSTANCE.subscribe(this);
   }

   public boolean method650(BlockPos var1, Block var2) {
      BlockState var4 = var2.getDefaultState();
      ClientWorld var62 = MINECRAFTCLIENT.world;
      ShapeContext var7 = ShapeContext.absent();
      VoxelShape var15 = var2.getOutlineShape(var4, var62, var1, var7);
      double var48 = var1.getX();
      double var68 = var1.getY();
      double var71 = var1.getZ();
      VoxelShape var10 = var15.offset(var48, var68, var71);
      if (!var10.isEmpty()) {
         ClientWorld var20 = MINECRAFTCLIENT.world;
         Object var50 = null;
         Box var64 = var10.getBoundingBox();

         for (Entity var12 : var20.getOtherEntities((Entity)var50, var64)) {
            if (!var12.isSpectator() && var12.isAlive()) {
               VoxelShape var33 = var10;
               VoxelShape var53 = VoxelShapes.cuboid(var12.getBoundingBox());
               BooleanBiFunction var65 = BooleanBiFunction.AND;
               if (VoxelShapes.matchesAnywhere(var33, var53, var65)) {
                  if (!(var12 instanceof ItemFrameEntity)) {
                     return false;
                  }

                  Map var38 = this.map;
                  Integer var56 = var12.getId();
                  if (var38.containsKey(var56)) {
                     Map var41 = this.map;
                     Integer var59 = var12.getId();
                     int var44 = (Integer)var41.get(var59);
                     int var61 = AntiCheat.getAntiCheatModule756().method76();
                     if (var44 > var61) {
                        return false;
                     }
                  }
               }
            }
         }

         return true;
      } else {
         return true;
      }
   }

   public boolean method651(BlockPos var1, int var2, boolean var3, boolean var4, Interface26 var5) {
      return this.method652(var1, var2, var3, var4, var5, false);
   }

   public boolean method652(BlockPos var1, int var2, boolean var3, boolean var4, Interface26 var5, boolean var6) {
      BlockState var20 = Blocks.AIR.getDefaultState();
      ClientWorld var72 = MINECRAFTCLIENT.world;
      ShapeContext var10 = ShapeContext.absent();
      VoxelShape var21 = var20.getOutlineShape(var72, var1, var10);
      double var75 = var1.getX();
      double var105 = var1.getY();
      double var111 = var1.getZ();
      VoxelShape var15 = var21.offset(var75, var105, var111);
      boolean var16 = false;
      if (var15.isEmpty()) {
         boolean var120 = var16;
         if (var120) {
            return false;
         }
      } else {
         ClientWorld var27 = MINECRAFTCLIENT.world;
         Object var77 = null;
         Box var95 = var15.getBoundingBox();
         Iterator var17 = var27.getOtherEntities((Entity)var77, var95).iterator();

         while (true) {
            if (var17.hasNext()) {
               Entity var18 = (Entity)var17.next();
               if (var18.isSpectator() || !var18.isAlive()) {
                  continue;
               }

               VoxelShape var39 = var15;
               VoxelShape var80 = VoxelShapes.cuboid(var18.getBoundingBox());
               BooleanBiFunction var96 = BooleanBiFunction.AND;
               if (!VoxelShapes.matchesAnywhere(var39, var80, var96)) {
                  continue;
               }

               if (var18 instanceof ItemFrameEntity) {
                  Map<Integer, Integer> var44 = this.map;
                  Integer var83 = var18.getId();
                  Object var45 = var44.compute(var83, (var0, var1x) -> {
                     int var7;
                     if (var1x != null) {
                        var7 = var1x + 1;
                     } else {
                        var7 = 1;
                     }

                     return var7;
                  });
                  Map<Integer, Integer> var47 = this.map;
                  Integer var86 = var18.getId();
                  Integer var99 = 0;
                  int var50 = var47.getOrDefault(var86, var99);
                  int var88 = AntiCheat.getAntiCheatModule756().method76();
                  if (var50 <= var88) {
                     continue;
                  }

                  boolean var51 = true;
                  var16 = var51;
               } else {
                  boolean var119 = true;
                  var16 = var119;
               }
            }

            boolean var52 = var16;
            if (var52) {
               return false;
            }
            break;
         }
      }

      Direction var118;
      label48: {
         Direction var117;
         label47: {
            var117 = this.method663(var1, var3);
            if (!var6) {
               if (!AirPlace.getAirPlaceModule1467().isFlag84()) {
                  Direction var121 = var117;
                  if (var121 == null) {
                     return false;
                  }
                  break label47;
               }

               if (var117 != null) {
                  Direction var60 = var117;
                  if (var60 == null) {
                     return false;
                  }
                  break label47;
               }

               BlockPos var66 = var1;
               Direction var67 = Helper144.method932(var66);
               var118 = var67;
               Direction var68 = var118;
               if (var68 != null) {
                  break label48;
               }
            } else {
               BlockPos var122 = var1;
               Direction var123 = Helper144.method932(var122);
               var118 = var123;
               Direction var124 = var118;
               if (var124 != null) {
                  break label48;
               }
            }

            var118 = Direction.DOWN;
            break label48;
         }

         Direction var91 = var117.getOpposite();
         BlockPos var92 = var1.offset(var91);
         Direction var101 = var117;
         return this.method656(var92, var101, var2, var4, false, var5);
      }

      Direction var102 = var118;
      boolean var115 = AntiCheat.getAntiCheatModule756().isFlag771();
      return this.method656(var1, var102, var2, var4, var115, var5);
   }

   public boolean method653(BlockPos var1, int var2, boolean var3, boolean var4, boolean var5, Interface26 var6) {
      return this.method654(var1, var2, var3, var4, var5, false, var6);
   }

   public boolean method654(BlockPos var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, Interface26 var7) {
      BlockState var22 = Blocks.AIR.getDefaultState();
      ClientWorld var74 = MINECRAFTCLIENT.world;
      ShapeContext var11 = ShapeContext.absent();
      VoxelShape var23 = var22.getOutlineShape(var74, var1, var11);
      double var77 = var1.getX();
      double var107 = var1.getY();
      double var113 = var1.getZ();
      VoxelShape var17 = var23.offset(var77, var107, var113);
      boolean var18 = false;
      if (var17.isEmpty()) {
         boolean var122 = var18;
         if (var122) {
            return false;
         }
      } else {
         ClientWorld var29 = MINECRAFTCLIENT.world;
         Object var79 = null;
         Box var97 = var17.getBoundingBox();
         Iterator var19 = var29.getOtherEntities((Entity)var79, var97).iterator();

         while (true) {
            if (var19.hasNext()) {
               Entity var20 = (Entity)var19.next();
               if (var20.isSpectator() || !var20.isAlive()) {
                  continue;
               }

               VoxelShape var41 = var17;
               VoxelShape var82 = VoxelShapes.cuboid(var20.getBoundingBox());
               BooleanBiFunction var98 = BooleanBiFunction.AND;
               if (!VoxelShapes.matchesAnywhere(var41, var82, var98)) {
                  continue;
               }

               if (var20 instanceof ItemFrameEntity) {
                  Map<Integer, Integer> var46 = this.map;
                  Integer var85 = var20.getId();
                  Object var47 = var46.compute(var85, (var0, var1x) -> {
                     int var6x;
                     if (var1x != null) {
                        var6x = var1x + 1;
                     } else {
                        var6x = 1;
                     }

                     return var6x;
                  });
                  Map<Integer, Integer> var49 = this.map;
                  Integer var88 = var20.getId();
                  Integer var101 = 0;
                  int var52 = var49.getOrDefault(var88, var101);
                  int var90 = AntiCheat.getAntiCheatModule756().method76();
                  if (var52 <= var90) {
                     continue;
                  }

                  boolean var53 = true;
                  var18 = var53;
               } else {
                  boolean var121 = true;
                  var18 = var121;
               }
            }

            boolean var54 = var18;
            if (var54) {
               return false;
            }
            break;
         }
      }

      Direction var120;
      label48: {
         Direction var119;
         label47: {
            var119 = this.method663(var1, var3);
            if (!var6) {
               if (!AirPlace.getAirPlaceModule1467().isFlag84()) {
                  Direction var126 = var119;
                  if (var126 == null) {
                     return false;
                  }
                  break label47;
               }

               if (var119 != null) {
                  Direction var68 = var119;
                  if (var68 == null) {
                     return false;
                  }
                  break label47;
               }

               BlockPos var62 = var1;
               Direction var63 = Helper144.method932(var62);
               var120 = var63;
               Direction var64 = var120;
               if (var64 != null) {
                  break label48;
               }
            } else {
               BlockPos var123 = var1;
               Direction var124 = Helper144.method932(var123);
               var120 = var124;
               Direction var125 = var120;
               if (var125 != null) {
                  break label48;
               }
            }

            var120 = Direction.DOWN;
            break label48;
         }

         Direction var94 = var119.getOpposite();
         BlockPos var95 = var1.offset(var94);
         Direction var104 = var119;
         return this.method655(var95, var104, var2, var4, false, var5, var7);
      }

      Direction var103 = var120;
      boolean var116 = AntiCheat.getAntiCheatModule756().isFlag771();
      return this.method656(var1, var103, var2, var4, var116, var7);
   }

   public boolean method655(BlockPos var1, Direction var2, int var3, boolean var4, boolean var5, boolean var6, Interface26 var7) {
      Vec3d var14 = Helper144.method2183(var1, var2);
      Vec3d var10 = var14;
      BlockHitResult var18 = new BlockHitResult(var10, var2, var1, false);
      return this.method657(var18, var3, var4, var5, var6, var7);
   }

   public boolean method656(BlockPos var1, Direction var2, int var3, boolean var4, boolean var5, Interface26 var6) {
      Vec3d var13 = Helper144.method2183(var1, var2);
      Vec3d var9 = var13;
      BlockHitResult var17 = new BlockHitResult(var9, var2, var1, false);
      return this.method658(var17, var3, var4, var5, var6);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public boolean method657(BlockHitResult var1, int var2, boolean var3, boolean var4, boolean var5, Interface26 var6) {
      int var45 = Managers.manager6.method77();
      boolean var43;
      if (var2 != var45) {
         var43 = true;
      } else {
         var43 = false;
      }

      boolean var12 = var43;
      if (var12) {
         Managers.manager6.setValue83(var2);
      }

      if (var4) {
         SingleplayerManager var20 = Managers.singleplayerManager;
         Action var9 = Action.SWAP_ITEM_WITH_OFFHAND;
         BlockPos var10 = BlockPos.ORIGIN;
         Direction var11 = Direction.DOWN;
         PlayerActionC2SPacket var47 = new PlayerActionC2SPacket(var9, var10, var11);
         var20.setValue612(var47);
      }

      boolean var13;
      try {
         boolean var44 = var6 != null;
         boolean var14 = var44;
         if (var14) {
            float[] var53 = Helper110.method1962(var1.getPos());
            var6.method667(true, var53);
         }

         Manager14 var27 = this;
         BlockHitResult var49 = var1;
         Hand var56 = var4 ? Hand.OFF_HAND : Hand.MAIN_HAND;
         var13 = var27.method659(var49, var56, var3, var5);
         if (var14) {
            float[] var55 = Helper110.method1962(var1.getPos());
            var6.method667(false, var55);
         }
      } finally {
         if (var4) {
            SingleplayerManager var41 = Managers.singleplayerManager;
            Action var59 = Action.SWAP_ITEM_WITH_OFFHAND;
            BlockPos var62 = BlockPos.ORIGIN;
            Direction var64 = Direction.DOWN;
            PlayerActionC2SPacket var52 = new PlayerActionC2SPacket(var59, var62, var64);
            var41.setValue612(var52);
         }
      }

      if (!var12) {
         return var13;
      }

      Managers.manager6.execute53();
      return var13;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public boolean method658(BlockHitResult var1, int var2, boolean var3, boolean var4, Interface26 var5) {
      int var44 = Managers.manager6.method77();
      boolean var16;
      if (var2 != var44) {
         var16 = true;
      } else {
         var16 = false;
      }

      boolean var11 = var16;
      if (var11) {
         Managers.manager6.setValue83(var2);
      }

      if (var4) {
         SingleplayerManager var20 = Managers.singleplayerManager;
         Action var8 = Action.SWAP_ITEM_WITH_OFFHAND;
         BlockPos var9 = BlockPos.ORIGIN;
         Direction var10 = Direction.DOWN;
         PlayerActionC2SPacket var46 = new PlayerActionC2SPacket(var8, var9, var10);
         var20.setValue612(var46);
      }

      boolean var12;
      try {
         boolean var43 = var5 != null;
         boolean var13 = var43;
         if (var13) {
            float[] var52 = Helper110.method1962(var1.getPos());
            var5.method667(true, var52);
         }

         Manager14 var27 = this;
         BlockHitResult var48 = var1;
         Hand var55 = var4 ? Hand.OFF_HAND : Hand.MAIN_HAND;
         var12 = var27.method659(var48, var55, var3, true);
         if (var13) {
            float[] var54 = Helper110.method1962(var1.getPos());
            var5.method667(false, var54);
         }
      } finally {
         if (var4) {
            SingleplayerManager var41 = Managers.singleplayerManager;
            Action var58 = Action.SWAP_ITEM_WITH_OFFHAND;
            BlockPos var61 = BlockPos.ORIGIN;
            Direction var63 = Direction.DOWN;
            PlayerActionC2SPacket var51 = new PlayerActionC2SPacket(var58, var61, var63);
            var41.setValue612(var51);
         }
      }

      if (!var11) {
         return var12;
      }

      Managers.manager6.execute53();
      return var12;
   }

   public boolean method659(BlockHitResult var1, Hand var2, boolean var3, boolean var4) {
      AntiCheat var9 = AntiCheat.getAntiCheatModule756();
      ClientWorld var17 = MINECRAFTCLIENT.world;
      BlockPos var62 = var1.getBlockPos();
      boolean var61;
      if (Helper146.method2191(var17.getBlockState(var62))) {
         if (!MINECRAFTCLIENT.player.isSneaking()) {
            var61 = true;
         } else {
            var61 = false;
         }
      } else {
         var61 = false;
      }

      boolean var28;
      if (!var61) {
         if (var9 != null) {
            if (var9.isFlag781()) {
               var28 = true;
            } else {
               var28 = false;
            }
         } else {
            var28 = false;
         }
      } else {
         var28 = true;
      }

      boolean var12 = var28;
      if (var12) {
         Managers.manager10.setValue88(true);
         Helper106.execute51();
      }

      boolean var35;
      label79: {
         label78: {
            if (var9 != null) {
               if (var9.isFlag780()) {
                  var35 = true;
                  break label79;
               }

               boolean var34 = var4;
               if (var34) {
                  break label78;
               }
            } else {
               boolean var71 = var4;
               if (var71) {
                  break label78;
               }
            }

            var35 = false;
            break label79;
         }

         var35 = true;
      }

      ActionResult var60;
      if (var35) {
         var60 = this.method661(var1, var2);
      } else {
         var60 = this.method660(var1, var2);
      }

      ActionResult var14 = var60;
      if (var14.isAccepted() && var14.shouldSwingHand()) {
         if (var9 != null) {
            var9.setValue760(var2);
         } else if (var3) {
            ClientPlayerEntity var58 = MINECRAFTCLIENT.player;
            Hand var70 = Hand.MAIN_HAND;
            var58.swingHand(var70);
         } else {
            SingleplayerManager var56 = Managers.singleplayerManager;
            Hand var8 = Hand.MAIN_HAND;
            HandSwingC2SPacket var69 = new HandSwingC2SPacket(var8);
            var56.setValue612(var69);
         }
      }

      if (var12) {
         Managers.manager10.setValue88(false);
      }

      if (var14.isAccepted()) {
         PlaceEcho var15 = PlaceEcho.getPlaceEchoModule1726();
         if (var15 != null && var15.isFlag84()) {
            PlaceEcho var52 = var15;
            BlockPos var68 = var1.getBlockPos();
            var52.setValue943(var68);
         }
      }

      return var14.isAccepted();
   }

   private ActionResult method660(BlockHitResult var1, Hand var2) {
      ClientPlayerInteractionManager var7 = MINECRAFTCLIENT.interactionManager;
      ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
      return var7.interactBlock(var9, var2, var1);
   }

   public ActionResult method661(BlockHitResult var1, Hand var2) {
      Managers.singleplayerManager.setValue614(var2x -> new PlayerInteractBlockC2SPacket(var2, var1, var2x));
      return ActionResult.SUCCESS;
   }

   public Direction method662(BlockPos var1, boolean var2) {
      Direction var6 = this.method663(var1, var2);
      Direction var9;
      if (var6 == null) {
         var9 = Direction.UP;
      } else {
         var9 = var6;
      }

      return var9;
   }

   public Direction method663(BlockPos var1, boolean var2) {
      Direction var8;
      double var9;
      Direction[] var11;
      int var12;
      int var13;
      Vec3d var78;
      if (var2) {
         Direction var7 = Helper144.method2107(var1);
         if (var7 != null) {
            return var7.getOpposite();
         }

         MinecraftClient var24 = MINECRAFTCLIENT;
         ClientPlayerEntity var25 = var24.player;
         Vec3d var26 = var25.getEyePos();
         var78 = var26;
         Object var27 = null;
         var8 = (Direction)var27;
         double var28 = 1.7976931348623157E308;
         var9 = var28;
         Direction[] var30 = Direction.values();
         var11 = var30;
         Direction[] var31 = var11;
         int var32 = var31.length;
         var12 = var32;
         byte var33 = 0;
         var13 = var33;
      } else {
         MinecraftClient var79 = MINECRAFTCLIENT;
         ClientPlayerEntity var80 = var79.player;
         Vec3d var81 = var80.getEyePos();
         var78 = var81;
         Object var82 = null;
         var8 = (Direction)var82;
         double var83 = 1.7976931348623157E308;
         var9 = var83;
         Direction[] var84 = Direction.values();
         var11 = var84;
         Direction[] var85 = var11;
         int var86 = var85.length;
         var12 = var86;
         byte var87 = 0;
         var13 = var87;
      }

      while (true) {
         int var34 = var13;
         int var4 = var12;
         if (var34 >= var4) {
            Direction var37;
            if (var8 == null) {
               var37 = null;
            } else {
               var37 = var8.getOpposite();
            }

            return var37;
         }

         Direction[] var38 = var11;
         int var68 = var13;
         Direction var14 = var38[var68];
         Direction var69 = var14;
         BlockPos var15 = var1.offset(var69);
         ClientWorld var43 = MINECRAFTCLIENT.world;
         BlockPos var70 = var15;
         BlockState var16 = var43.getBlockState(var70);
         if (!var16.isAir() && var16.getFluidState().isEmpty()) {
            Block var51 = var16.getBlock();
            Block var71 = Blocks.ANVIL;
            if (var51 != var71) {
               Block var53 = var16.getBlock();
               Block var72 = Blocks.CHIPPED_ANVIL;
               if (var53 != var72) {
                  Block var55 = var16.getBlock();
                  Block var73 = Blocks.DAMAGED_ANVIL;
                  label41:
                  if (var55 != var73) {
                     if (var2) {
                        BlockPos var57 = var15;
                        Direction var75 = var14.getOpposite();
                        if (!Helper135.method1485(var57, var75)) {
                           break label41;
                        }
                     }

                     Vec3d var59 = var78;
                     Vec3d var77 = var15.toCenterPos();
                     double var17 = var59.squaredDistanceTo(var77);
                     double var62 = var17;
                     double var5 = var9;
                     if (var62 < var5) {
                        var9 = var17;
                        var8 = var14;
                     }
                  }
               }
            }
         }

         var13++;
      }
   }

   public Direction method664(BlockPos var1, boolean var2) {
      Iterator var9;
      label27: {
         double var46 = MINECRAFTCLIENT.player.getX();
         double var61 = MINECRAFTCLIENT.player.getY();
         double var67 = MINECRAFTCLIENT.player.getStandingEyeHeight();
         double var63 = var61 + var67;
         double var71 = MINECRAFTCLIENT.player.getZ();
         Vec3d var3 = new Vec3d(var46, var63, var71);
         Vec3d var7 = var3;
         double var13 = var1.getX();
         double var49 = var7.getX();
         if (var13 == var49) {
            double var18 = var1.getY();
            double var52 = var7.getY();
            if (var18 != var52) {
               Manager14 var74 = this;
               Vec3d var78 = var7;
               BlockPos var79 = var1;
               Vec3d var80 = var79.toCenterPos();
               Set var75 = var74.method665(var78, var80);
               Set var73 = var75;
               Set var76 = var73;
               Iterator var77 = var76.iterator();
               var9 = var77;
               break label27;
            }

            double var23 = var1.getZ();
            double var55 = var7.getZ();
            if (var23 == var55) {
               return Direction.DOWN;
            }
         }

         Manager14 var27 = this;
         Vec3d var42 = var7;
         BlockPos var57 = var1;
         Vec3d var58 = var57.toCenterPos();
         Set var28 = var27.method665(var42, var58);
         Set var8 = var28;
         Set var29 = var8;
         Iterator var30 = var29.iterator();
         var9 = var30;
      }

      while (var9.hasNext()) {
         Direction var10 = (Direction)var9.next();
         if (!var2) {
            return var10;
         }

         ClientWorld var38 = MINECRAFTCLIENT.world;
         Direction var59 = var10;
         BlockPos var44 = var1.offset(var59);
         if (var38.isAir(var44)) {
            return var10;
         }
      }

      return Direction.UP;
   }

   public Set<Direction> method665(Vec3d var1, Vec3d var2) {
      double var11 = var1.x;
      double var13 = var1.y;
      double var15 = var1.z;
      double var17 = var2.x;
      double var19 = var2.y;
      double var21 = var2.z;
      return this.method666(var11, var13, var15, var17, var19, var21);
   }

   public Set<Direction> method666(double var1, double var3, double var5, double var7, double var9, double var11) {
      double var17 = var1 - var7;
      double var19 = var3 - var9;
      double var21 = var5 - var11;
      HashSet var34 = new HashSet(6);
      HashSet var23 = var34;
      if (var19 > 0.5) {
         HashSet var76 = var23;
         Direction var89 = Direction.UP;
         boolean var77 = var76.add(var89);
      } else if (var19 < -0.5) {
         HashSet var41 = var23;
         Direction var78 = Direction.DOWN;
         boolean var42 = var41.add(var78);
      } else {
         HashSet var72 = var23;
         Direction var87 = Direction.UP;
         boolean var73 = var72.add(var87);
         HashSet var74 = var23;
         Direction var88 = Direction.DOWN;
         boolean var75 = var74.add(var88);
      }

      if (var17 > 0.5) {
         HashSet var46 = var23;
         Direction var79 = Direction.EAST;
         boolean var47 = var46.add(var79);
      } else if (var17 < -0.5) {
         HashSet var70 = var23;
         Direction var86 = Direction.WEST;
         boolean var71 = var70.add(var86);
      } else {
         HashSet var66 = var23;
         Direction var84 = Direction.EAST;
         boolean var67 = var66.add(var84);
         HashSet var68 = var23;
         Direction var85 = Direction.WEST;
         boolean var69 = var68.add(var85);
      }

      if (var21 > 0.5) {
         HashSet var51 = var23;
         Direction var80 = Direction.SOUTH;
         boolean var52 = var51.add(var80);
      } else if (var21 < -0.5) {
         HashSet var61 = var23;
         Direction var83 = Direction.NORTH;
         boolean var62 = var61.add(var83);
      } else {
         HashSet var57 = var23;
         Direction var81 = Direction.SOUTH;
         boolean var58 = var57.add(var81);
         HashSet var59 = var23;
         Direction var82 = Direction.NORTH;
         boolean var60 = var59.add(var82);
      }

      return var23;
   }

   public boolean method438(BlockPos var1) {
      double var6 = var1.getY();
      double var11 = MINECRAFTCLIENT.player.getY();
      double var17 = MINECRAFTCLIENT.player.getStandingEyeHeight();
      double var13 = var11 + var17;
      boolean var9;
      if (var6 > var13) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }
}
