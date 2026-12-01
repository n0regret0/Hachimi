package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.model.Data37;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.PlaceEcho;
import net.hachimi.client.impl.module.Sprint;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Axis;

public class Helper144 implements Interface30 {
   public static final CopyOnWriteArrayList<BlockPos> COPYONWRITEARRAYLIST;
   private static final BlockState BLOCKSTATE = Blocks.OBSIDIAN.getDefaultState();
   public static boolean flag = false;
   public static Helper127 helper127 = Helper131.HELPER131;
   public static NormalPacketEnum6 normalPacketEnum6 = NormalPacketEnum6.Normal;
   public static NormalPacketEnum6 normalPacketEnum61 = NormalPacketEnum6.Normal;
   public static boolean flag2 = false;
   public static boolean flag3 = false;
   public static boolean flag4 = true;
   public static boolean flag5 = true;
   public static boolean flag6 = true;
   public static boolean flag7 = true;
   public static boolean flag8 = true;
   public static boolean flag9 = false;

   public static void execute51() {
      boolean var3 = COPYONWRITEARRAYLIST.removeIf(var0 -> {
         boolean var8;
         if (MINECRAFTCLIENT.world != null) {
            if (!MINECRAFTCLIENT.world.getBlockState(var0).isReplaceable()) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = false;
         }

         return var8;
      });
      flag = false;
      AntiCheat var2 = AntiCheat.getAntiCheatModule756();
      if (var2 != null) {
         if (var2.isFlag84()) {
            helper127 = Helper127.getHelper1272081();
            normalPacketEnum6 = var2.getNormalPacketEnum6787();
            normalPacketEnum61 = var2.getNormalPacketEnum6788();
            flag3 = var2.isFlag791();
            flag4 = var2.isFlag87();
            flag5 = var2.isFlag415();
            flag7 = var2.isFlag768();
            flag8 = var2.isFlag767();
            flag9 = var2.isFlag792();
            flag6 = var2.getBoolean814();
            flag2 = var2.isFlag765();
            flag = false;
         } else {
            Helper131 var31 = Helper131.HELPER131;
            helper127 = var31;
            NormalPacketEnum6 var32 = NormalPacketEnum6.Normal;
            normalPacketEnum6 = var32;
            NormalPacketEnum6 var33 = NormalPacketEnum6.Normal;
            normalPacketEnum61 = var33;
            boolean var34 = false;
            flag3 = var34;
            boolean var35 = false;
            flag4 = var35;
            boolean var36 = false;
            flag5 = var36;
            boolean var37 = false;
            flag7 = var37;
            boolean var38 = false;
            flag8 = var38;
            boolean var39 = false;
            flag9 = var39;
            boolean var40 = false;
            flag6 = var40;
            boolean var41 = false;
            flag2 = var41;
         }
      } else {
         Helper131 var42 = Helper131.HELPER131;
         helper127 = var42;
         NormalPacketEnum6 var43 = NormalPacketEnum6.Normal;
         normalPacketEnum6 = var43;
         NormalPacketEnum6 var44 = NormalPacketEnum6.Normal;
         normalPacketEnum61 = var44;
         boolean var45 = false;
         flag3 = var45;
         boolean var46 = false;
         flag4 = var46;
         boolean var47 = false;
         flag5 = var47;
         boolean var48 = false;
         flag7 = var48;
         boolean var49 = false;
         flag8 = var49;
         boolean var50 = false;
         flag9 = var50;
         boolean var51 = false;
         flag6 = var51;
         boolean var52 = false;
         flag2 = var52;
      }
   }

   public static void method2175(BlockPos var0, Hand var1, boolean var2) {
      Direction var8 = method2107(var0);
      if (var8 != null) {
         Direction var4 = var8;
         method2178(var0, var4, var1, true, var2);
      }
   }

   public static void method2176(BlockPos var0, Hand var1, boolean var2, boolean var3, boolean var4) {
      Direction var10 = method2107(var0);
      if (var10 != null) {
         Direction var6 = var10;
         method2178(var0, var6, var1, var2, var3);
      } else if (var4) {
         Direction var11 = method932(var0);
         if (var11 != null) {
            Direction var20 = var11;
            method2177(var0, var20, var1, var2, var3);
         }
      }
   }

   public static void method2177(BlockPos var0, Direction var1, Hand var2, boolean var3, boolean var4) {
      Hand var6 = Hand.MAIN_HAND;
      if (var2 == var6 && flag3) {
         Hand var29 = Hand.OFF_HAND;
         SingleplayerManager var12 = Managers.singleplayerManager;
         Action var7 = Action.SWAP_ITEM_WITH_OFFHAND;
         BlockPos var8 = BlockPos.ORIGIN;
         Direction var9 = Direction.DOWN;
         PlayerActionC2SPacket var16 = new PlayerActionC2SPacket(var7, var8, var9);
         var12.setValue612(var16);
         Hand var20 = var29;
         method2179(var0, var1, var20, var3, var4);
         SingleplayerManager var14 = Managers.singleplayerManager;
         Action var23 = Action.SWAP_ITEM_WITH_OFFHAND;
         BlockPos var26 = BlockPos.ORIGIN;
         Direction var28 = Direction.DOWN;
         PlayerActionC2SPacket var18 = new PlayerActionC2SPacket(var23, var26, var28);
         var14.setValue612(var18);
      } else {
         method2179(var0, var1, var2, var3, var4);
      }
   }

   public static void method2178(BlockPos var0, Direction var1, Hand var2, boolean var3, boolean var4) {
      BlockPos var9 = var0.offset(var1);
      boolean var25;
      if (flag4) {
         ClientWorld var14 = MINECRAFTCLIENT.world;
         BlockPos var26 = var9;
         BlockState var15 = var14.getBlockState(var26);
         BlockPos var27 = var9;
         if (Helper133.method2101(var15, var27) && !MINECRAFTCLIENT.player.isSneaking()) {
            var25 = true;
         } else {
            var25 = false;
         }
      } else {
         var25 = false;
      }

      if (var25) {
         SingleplayerManager var21 = Managers.singleplayerManager;
         ClientPlayerEntity var36 = MINECRAFTCLIENT.player;
         Mode var8 = Mode.PRESS_SHIFT_KEY;
         ClientCommandC2SPacket var28 = new ClientCommandC2SPacket(var36, var8);
         var21.setValue612(var28);
         BlockPos var22 = var9;
         Direction var30 = var1.getOpposite();
         method2179(var22, var30, var2, var3, var4);
         SingleplayerManager var23 = Managers.singleplayerManager;
         ClientPlayerEntity var39 = MINECRAFTCLIENT.player;
         Mode var42 = Mode.RELEASE_SHIFT_KEY;
         ClientCommandC2SPacket var31 = new ClientCommandC2SPacket(var39, var42);
         var23.setValue612(var31);
      } else {
         BlockPos var24 = var9;
         Direction var33 = var1.getOpposite();
         method2179(var24, var33, var2, var3, var4);
      }
   }

   public static boolean method709(BlockPos var0, boolean var1) {
      Direction var5 = method932(var0);
      if (var5 == null) {
         return false;
      }

      Direction var3 = var5;
      return method1209(var0, var3, var1);
   }

   public static boolean method1209(BlockPos var0, Direction var1, boolean var2) {
      Hand var5 = Hand.MAIN_HAND;
      boolean var6 = flag9;
      method2179(var0, var1, var5, var6, var2);
      return true;
   }

   public static void method2179(BlockPos var0, Direction var1, Hand var2, boolean var3, boolean var4) {
      Vec3d var14;
      label47: {
         AntiCheat var13 = AntiCheat.getAntiCheatModule756();
         if (var13 != null) {
            if (var13.isFlag790()) {
               return;
            }

            BlockPos var22 = var0;
            Direction var6 = var1;
            Vec3d var23 = method2183(var22, var6);
            var14 = var23;
            boolean var24 = var4;
            if (!var24) {
               break label47;
            }
         } else {
            BlockPos var98 = var0;
            Direction var97 = var1;
            Vec3d var99 = method2183(var98, var97);
            var14 = var99;
            boolean var100 = var4;
            if (!var100) {
               break label47;
            }
         }

         float[] var15 = Helper110.method1962(var14);
         float var28 = var15[0];
         float var65 = var15[1];
         Helper110.method755(var28, var65);
      }

      Vec3d var79 = var14;
      BlockHitResult var29 = new BlockHitResult(var79, var1, var0, false);
      BlockHitResult var95 = var29;
      if (var3) {
         SingleplayerManager var31 = Managers.singleplayerManager;
         BlockHitResult var80 = var95;
         var31.setValue614(var2x -> new PlayerInteractBlockC2SPacket(var2, var80, var2x));
         if (flag2) {
            Hand var68 = Hand.MAIN_HAND;
            ItemStack var59;
            if (var2 == var68) {
               var59 = Managers.manager6.getItemStack631();
            } else {
               var59 = MINECRAFTCLIENT.player.getStackInHand(var2);
            }

            Item var16 = var59.getItem();
            if (var16 instanceof BlockItem) {
               BlockSoundGroup var18 = ((BlockItem)var16).getBlock().getDefaultState().getSoundGroup();
               ClientWorld var46 = MINECRAFTCLIENT.world;
               ClientPlayerEntity var71 = MINECRAFTCLIENT.player;
               SoundEvent var84 = var18.getPlaceSound();
               SoundCategory var86 = SoundCategory.BLOCKS;
               float var90 = (var18.getVolume() + 1.0F) / 2.0F;
               float var94 = var18.getPitch() * 0.8F;
               var46.playSound(var71, var0, var84, var86, var90, var94);
            }
         }
      } else {
         ClientPlayerInteractionManager var61 = MINECRAFTCLIENT.interactionManager;
         ClientPlayerEntity var78 = MINECRAFTCLIENT.player;
         BlockHitResult var85 = var95;
         ActionResult var62 = var61.interactBlock(var78, var2, var85);
      }

      if (var4) {
         Helper110.execute52();
      }

      normalPacketEnum61.swing(var2);
      ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).hookSetItemUseCooldown(4);
      CopyOnWriteArrayList var51 = COPYONWRITEARRAYLIST;
      BlockPos var75 = var0.toImmutable();
      boolean var52 = var51.add(var75);
      PlaceEcho var96 = PlaceEcho.getPlaceEchoModule1726();
      if (var96 != null && var96.isFlag84()) {
         var96.setValue943(var0);
      }
   }

   public static Vec3d method1022(BlockPos var0, Direction var1) {
      return method2183(var0, var1);
   }

   public static Direction method931(BlockPos var0) {
      return method932(var0);
   }

   public static Direction method2112(BlockPos var0, double var1) {
      return method2180(var0, var1);
   }

   public static boolean method2116(BlockPos var0, boolean var1) {
      return method709(var0, var1);
   }

   public static Direction method932(BlockPos var0) {
      return helper127.method931(var0);
   }

   public static Direction method2180(BlockPos var0, double var1) {
      Direction var7 = method932(var0);
      if (var7 == null) {
         return null;
      }

      Direction var4 = var7;
      Vec3d var8 = method2183(var0, var4);
      Vec3d var16 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var21 = var8;
      Direction var20;
      if (var16.distanceTo(var21) <= var1) {
         var20 = var7;
      } else {
         var20 = null;
      }

      return var20;
   }

   public static Direction method2181(BlockPos var0, double var1) {
      if (!method438(var0)) {
         return null;
      }

      if (flag7) {
         double var10 = var1;
         Direction var13 = null;
         Direction[] var14 = Direction.values();
         int var15 = var14.length;
         int var16 = 0;

         while (true) {
            int var32 = var16;
            int var4 = var15;
            if (var32 >= var4) {
               return var13;
            }

            Direction[] var34 = var14;
            int var85 = var16;
            Direction var17 = var34[var85];
            Direction var86 = var17;
            BlockPos var18 = var0.offset(var86);
            ClientWorld var39 = MINECRAFTCLIENT.world;
            BlockPos var87 = var18;
            BlockState var41 = var39.getBlockState(var87);
            BlockPos var88 = var18;
            if (!method2189(var41, var88)) {
               Helper127 var43 = helper127;
               BlockPos var89 = var18;
               Direction var102 = var17.getOpposite();
               ClientWorld var109 = MINECRAFTCLIENT.world;
               ClientPlayerEntity var112 = MINECRAFTCLIENT.player;
               BlockState var116 = Blocks.AIR.getDefaultState();
               if (var43.method2085(var89, var102, var109, var112, var0, var116)) {
                  BlockPos var45 = var18;
                  Direction var91 = var17.getOpposite();
                  Vec3d var20 = method2183(var45, var91);
                  Vec3d var49 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var92 = var20;
                  double var21 = var49.distanceTo(var92);
                  double var52 = var21;
                  double var103 = var10;
                  if (var52 <= var103) {
                     var10 = var21;
                     var13 = var17;
                  }
               }
            }

            var16++;
         }
      } else {
         Direction[] var119 = Direction.values();
         int var12 = var119.length;
         int var120 = 0;

         while (true) {
            int var62 = var120;
            int var93 = var12;
            if (var62 >= var93) {
               return null;
            }

            Direction[] var64 = var119;
            int var94 = var120;
            Direction var121 = var64[var94];
            Direction var95 = var121;
            BlockPos var122 = var0.offset(var95);
            ClientWorld var69 = MINECRAFTCLIENT.world;
            BlockPos var96 = var122;
            BlockState var71 = var69.getBlockState(var96);
            BlockPos var97 = var122;
            if (!method2189(var71, var97)) {
               Helper127 var73 = helper127;
               BlockPos var98 = var122;
               Direction var106 = var121.getOpposite();
               ClientWorld var111 = MINECRAFTCLIENT.world;
               ClientPlayerEntity var114 = MINECRAFTCLIENT.player;
               BlockState var118 = Blocks.AIR.getDefaultState();
               if (var73.method2085(var98, var106, var111, var114, var0, var118)) {
                  BlockPos var75 = var122;
                  Direction var100 = var121.getOpposite();
                  Vec3d var124 = method2183(var75, var100);
                  Vec3d var79 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var101 = var124;
                  if (var79.distanceTo(var101) <= var1) {
                     return var121;
                  }

                  var120++;
                  continue;
               }
            }

            var120++;
         }
      }
   }

   public static Direction method2182(BlockPos var0, double var1) {
      if (!method438(var0)) {
         return null;
      }

      if (flag7) {
         double var10 = var1;
         Direction var13 = null;
         Direction[] var14 = Direction.values();
         int var15 = var14.length;
         int var16 = 0;

         while (true) {
            int var32 = var16;
            int var4 = var15;
            if (var32 >= var4) {
               return var13;
            }

            Direction var17;
            BlockPos var18;
            boolean var164;
            label77: {
               boolean var53;
               label76: {
                  label108: {
                     Direction[] var34 = var14;
                     int var109 = var16;
                     var17 = var34[var109];
                     Direction var110 = var17;
                     var18 = var0.offset(var110);
                     ClientWorld var39 = MINECRAFTCLIENT.world;
                     BlockPos var111 = var18;
                     BlockState var19 = var39.getBlockState(var111);
                     if (flag6) {
                        CopyOnWriteArrayList var42 = COPYONWRITEARRAYLIST;
                        BlockPos var112 = var18;
                        if (var42.contains(var112)) {
                           Helper127 var68 = helper127;
                           BlockPos var118 = var18;
                           Direction var134 = var17.getOpposite();
                           ClientWorld var143 = MINECRAFTCLIENT.world;
                           ClientPlayerEntity var150 = MINECRAFTCLIENT.player;
                           BlockPos var8 = var18;
                           BlockState var9 = BLOCKSTATE;
                           var164 = var68.method2085(var118, var134, var143, var150, var8, var9);
                           break label77;
                        }

                        BlockState var44 = var19;
                        BlockPos var113 = var18;
                        boolean var45 = Helper133.method2101(var44, var113);
                        if (var45) {
                           break label108;
                        }
                     } else {
                        BlockState var165 = var19;
                        BlockPos var169 = var18;
                        boolean var166 = Helper133.method2101(var165, var169);
                        if (var166) {
                           break label108;
                        }
                     }

                     if (var19.isReplaceable()) {
                        var53 = false;
                        break label76;
                     }

                     if (var19.getFluidState().isEmpty()) {
                        Helper127 var51 = helper127;
                        BlockPos var114 = var18;
                        Direction var130 = var17.getOpposite();
                        ClientWorld var141 = MINECRAFTCLIENT.world;
                        ClientPlayerEntity var148 = MINECRAFTCLIENT.player;
                        if (var51.method2084(var114, var130, var141, var148)) {
                           var53 = true;
                           break label76;
                        }
                     }
                  }

                  var53 = false;
               }

               var164 = var53;
            }

            if (var164) {
               BlockPos var55 = var18;
               Direction var116 = var17.getOpposite();
               Vec3d var20 = method2183(var55, var116);
               Vec3d var59 = MINECRAFTCLIENT.player.getEyePos();
               Vec3d var117 = var20;
               double var21 = var59.distanceTo(var117);
               double var62 = var21;
               double var131 = var10;
               if (var62 <= var131) {
                  var10 = var21;
                  var13 = var17;
               }
            }

            var16++;
         }
      } else {
         Direction[] var157 = Direction.values();
         int var12 = var157.length;
         byte var158 = 0;

         while (true) {
            byte var74 = var158;
            int var119 = var12;
            if (var74 >= var119) {
               return null;
            }

            Direction var159;
            BlockPos var160;
            boolean var162;
            label101: {
               boolean var106;
               label100: {
                  label110: {
                     Direction[] var75 = var157;
                     byte var120 = var158;
                     var159 = var75[var120];
                     Direction var121 = var159;
                     var160 = var0.offset(var121);
                     ClientWorld var80 = MINECRAFTCLIENT.world;
                     BlockPos var122 = var160;
                     BlockState var161 = var80.getBlockState(var122);
                     if (flag6) {
                        CopyOnWriteArrayList var83 = COPYONWRITEARRAYLIST;
                        BlockPos var123 = var160;
                        if (var83.contains(var123)) {
                           Helper127 var85 = helper127;
                           BlockPos var124 = var160;
                           Direction var136 = var159.getOpposite();
                           ClientWorld var145 = MINECRAFTCLIENT.world;
                           ClientPlayerEntity var152 = MINECRAFTCLIENT.player;
                           BlockPos var155 = var160;
                           BlockState var156 = BLOCKSTATE;
                           var162 = var85.method2085(var124, var136, var145, var152, var155, var156);
                           break label101;
                        }

                        BlockState var97 = var161;
                        BlockPos var128 = var160;
                        boolean var98 = Helper133.method2101(var97, var128);
                        if (var98) {
                           break label110;
                        }
                     } else {
                        BlockState var167 = var161;
                        BlockPos var170 = var160;
                        boolean var168 = Helper133.method2101(var167, var170);
                        if (var168) {
                           break label110;
                        }
                     }

                     if (!var161.isReplaceable() && var161.getFluidState().isEmpty()) {
                        Helper127 var104 = helper127;
                        BlockPos var129 = var160;
                        Direction var140 = var159.getOpposite();
                        ClientWorld var147 = MINECRAFTCLIENT.world;
                        ClientPlayerEntity var154 = MINECRAFTCLIENT.player;
                        if (var104.method2084(var129, var140, var147, var154)) {
                           var106 = true;
                           break label100;
                        }
                     }

                     var106 = false;
                     break label100;
                  }

                  var106 = false;
               }

               var162 = var106;
            }

            if (!var162) {
               var158 += 1;
            } else {
               BlockPos var88 = var160;
               Direction var126 = var159.getOpposite();
               Vec3d var163 = method2183(var88, var126);
               Vec3d var92 = MINECRAFTCLIENT.player.getEyePos();
               Vec3d var127 = var163;
               if (var92.distanceTo(var127) <= var1) {
                  return var159;
               }

               var158 += 1;
            }
         }
      }
   }

   public static Direction method2107(BlockPos var0) {
      return method2182(var0, 1.7976931348623157E308);
   }

   public static boolean method2101(BlockState var0, BlockPos var1) {
      if (!flag4) {
         if (!Helper133.method2101(var0, var1)) {
            return false;
         }

         if (!MINECRAFTCLIENT.player.isSneaking()) {
            return true;
         }
      }

      return false;
   }

   public static Vec3d method2183(BlockPos var0, Direction var1) {
      if (flag8) {
         Vec3d var11 = MINECRAFTCLIENT.player.getEyePos();
         Box var14 = method2184(var0, var1);
         return Helper137.method1126(var11, var14);
      } else {
         return var0.toCenterPos().offset(var1, 0.5);
      }
   }

   public static Box method2184(BlockPos var0, Direction var1) {
      Vec3d var17 = var0.toCenterPos();
      Vec3i var18 = var1.getVector();
      double var19 = var18.getX();
      double var21 = var18.getY();
      double var23 = var18.getZ();
      Axis var25 = var1.getAxis();
      Axis var50 = var25;
      Axis var3 = Axis.X;
      double var59;
      if (var50 == var3) {
         var59 = 0.0;
      } else {
         var59 = 0.5;
      }

      double var26 = var59;
      Axis var51 = var25;
      Axis var61 = Axis.Y;
      double var52;
      if (var51 == var61) {
         var52 = 0.0;
      } else {
         var52 = 0.5;
      }

      double var28 = var52;
      Axis var54 = var25;
      Axis var62 = Axis.Z;
      double var55;
      if (var54 == var62) {
         var55 = 0.0;
      } else {
         var55 = 0.5;
      }

      double var30 = var55;
      double var63 = var17.x;
      double var72 = var19 / 2.0;
      double var65 = var63 + var72;
      double var75 = var17.y;
      double var88 = var21 / 2.0;
      double var77 = var75 + var88;
      double var91 = var17.z;
      double var104 = var23 / 2.0;
      double var93 = var91 + var104;
      Vec3d var57 = new Vec3d(var65, var77, var93);
      Vec3d var32 = var57;
      double var68 = var32.x;
      double var79 = var26;
      double var70 = var68 - var79;
      double var82 = var32.y;
      double var95 = var28;
      double var84 = var82 - var95;
      double var98 = var32.z;
      double var106 = var30;
      double var100 = var98 - var106;
      double var109 = var32.x;
      double var113 = var26;
      double var111 = var109 + var113;
      double var116 = var32.y;
      double var13 = var28;
      double var118 = var116 + var13;
      double var121 = var32.z;
      double var15 = var30;
      double var123 = var121 + var15;
      return new Box(var70, var84, var100, var111, var118, var123);
   }

   public static boolean method1200(Entity var0, double var1, boolean var3) {
      AntiCheat var8 = AntiCheat.getAntiCheatModule756();
      Vec3d var9;
      if (var8 != null) {
         if (var8.isFlag790()) {
            return false;
         }

         Entity var15 = var0;
         Box var16 = var15.getBoundingBox();
         Vec3d var17 = Helper137.method1020(var16);
         var9 = var17;
         MinecraftClient var18 = MINECRAFTCLIENT;
         ClientPlayerEntity var19 = var18.player;
         Vec3d var20 = var19.getEyePos();
         Vec3d var5 = var9;
         double var21 = var20.distanceTo(var5);
         double var6 = var1;
         double var67;
         int var23 = (var67 = var21 - var6) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
         if (var23 > 0) {
            return false;
         }
      } else {
         Entity var59 = var0;
         Box var60 = var59.getBoundingBox();
         Vec3d var61 = Helper137.method1020(var60);
         var9 = var61;
         MinecraftClient var62 = MINECRAFTCLIENT;
         ClientPlayerEntity var63 = var62.player;
         Vec3d var64 = var63.getEyePos();
         Vec3d var57 = var9;
         double var65 = var64.distanceTo(var57);
         double var58 = var1;
         double var68;
         int var66 = (var68 = var65 - var58) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
         if (var66 > 0) {
            return false;
         }
      }

      if (var3) {
         float[] var10 = Helper110.method1962(var9);
         float var28 = var10[0];
         float var47 = var10[1];
         Helper110.method755(var28, var47);
      }

      if (flag5) {
         SingleplayerManager var30 = Managers.singleplayerManager;
         boolean var56 = MINECRAFTCLIENT.player.isSneaking();
         PlayerInteractEntityC2SPacket var49 = PlayerInteractEntityC2SPacket.attack(var0, var56);
         var30.setValue612(var49);
         MINECRAFTCLIENT.player.resetLastAttackedTicks();
      } else {
         ClientPlayerInteractionManager var43 = MINECRAFTCLIENT.interactionManager;
         ClientPlayerEntity var52 = MINECRAFTCLIENT.player;
         var43.attackEntity(var52, var0);
      }

      Sprint.flag = true;
      NormalPacketEnum6 var34 = normalPacketEnum6;
      Hand var50 = Hand.MAIN_HAND;
      var34.swing(var50);
      if (var3) {
         Helper110.execute52();
      }

      MINECRAFTCLIENT.player.resetLastAttackedTicks();
      Helper126.execute51();
      if (var0 instanceof EndCrystalEntity) {
         flag = true;
      }

      return true;
   }

   public static boolean method1485(BlockPos var0, Direction var1) {
      BlockPos var9 = var0.offset(var1);
      Helper127 var11 = helper127;
      BlockPos var13 = var9;
      Direction var14 = var1.getOpposite();
      ClientWorld var15 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var16 = MINECRAFTCLIENT.player;
      BlockPos var7 = var9;
      BlockState var8 = BLOCKSTATE;
      return var11.method2085(var13, var14, var15, var16, var7, var8);
   }

   public static List<Data37> method2185(BlockPos var0, double var1, int var3) {
      Object var8 = null;
      List var9 = method2186(var0, var1, var3, (List<Data37>)var8);
      Collections.reverse(var9);
      return var9;
   }

   public static List<Data37> method2186(BlockPos var0, double var1, int var3, List<Data37> var4) {
      if (var3 <= 0) {
         return List.of();
      }

      if (var4 == null) {
         ArrayList var24 = new ArrayList();
         var4 = var24;
      }

      BlockPos var11 = method2187(var0, var1);
      if (var11 != null) {
         List var100 = var4;
         ArrayList var77 = new ArrayList(var100);
         ArrayList var111 = var77;
         ArrayList var78 = var111;
         BlockPos var105 = var11;
         Data37 var97 = new Data37(var105, false);
         boolean var79 = var78.add(var97);
         return var111;
      }

      if (var3 <= 1) {
         return List.of();
      }

      for (int var12 = var3 - 1; var12 < var3; var12++) {
         Direction[] var13 = Direction.values();
         int var14 = var13.length;
         int var15 = 0;

         label68:
         while (true) {
            int var36 = var15;
            int var86 = var14;
            if (var36 >= var86) {
               break;
            }

            Direction[] var37 = var13;
            int var87 = var15;
            Direction var16 = var37[var87];
            List var6 = var4;
            ArrayList var39 = new ArrayList(var6);
            ArrayList var17 = var39;
            Direction var88 = var16;
            BlockPos var18 = var0.offset(var88);
            boolean var19 = false;
            Iterator var20 = var17.iterator();

            while (true) {
               if (var20.hasNext()) {
                  BlockPos var51 = ((Data37)var20.next()).blockPos();
                  BlockPos var89 = var18;
                  if (!var51.equals(var89)) {
                     continue;
                  }

                  var19 = true;
                  boolean var54 = var19;
                  if (var54) {
                     break;
                  }
               } else {
                  boolean var114 = var19;
                  if (var114) {
                     break;
                  }
               }

               if (Helper138.method696(var18)) {
                  Helper127 var57 = helper127;
                  BlockPos var90 = var18;
                  Direction var99 = var16.getOpposite();
                  ClientWorld var101 = MINECRAFTCLIENT.world;
                  ClientPlayerEntity var106 = MINECRAFTCLIENT.player;
                  BlockPos var9 = var18;
                  BlockState var10 = BLOCKSTATE;
                  if (var57.method2085(var90, var99, var101, var106, var9, var10)) {
                     if (method2182(var18, var1) != null) {
                        ArrayList var61 = var17;
                        BlockPos var102 = var18;
                        Data37 var93 = new Data37(var102, false);
                        boolean var62 = var61.add(var93);
                        return var17;
                     }

                     ArrayList var64 = var17;
                     BlockPos var103 = var18;
                     Data37 var94 = new Data37(var103, true);
                     boolean var65 = var64.add(var94);
                     BlockPos var66 = var18;
                     int var104 = var12;
                     ArrayList var109 = var17;
                     List var112 = method2186(var66, var1, var104, var109);
                     if (!var112.isEmpty() && !((Data37)var112.getLast()).flag()) {
                        return var112;
                     }
                  }
               }

               var15++;
               continue label68;
            }

            var15++;
         }
      }

      return List.of();
   }

   public static BlockPos method2187(BlockPos var0, double var1) {
      Direction[] var10 = Direction.values();
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         int var18 = var12;
         int var4 = var11;
         if (var18 >= var4) {
            return null;
         }

         Direction[] var20 = var10;
         int var31 = var12;
         Direction var13 = var20[var31];
         Direction var32 = var13;
         BlockPos var14 = var0.offset(var32);
         if (!Helper138.method696(var14)) {
            var12++;
         } else {
            Helper127 var26 = helper127;
            BlockPos var33 = var14;
            Direction var36 = var13.getOpposite();
            ClientWorld var37 = MINECRAFTCLIENT.world;
            ClientPlayerEntity var38 = MINECRAFTCLIENT.player;
            BlockPos var8 = var14;
            BlockState var9 = BLOCKSTATE;
            if (var26.method2085(var33, var36, var37, var38, var8, var9) && method2182(var14, var1) != null) {
               return var14;
            }

            var12++;
         }
      }
   }

   public static PlayerInteractBlockC2SPacket method2188(Hand var0, BlockHitResult var1, int var2) {
      return new PlayerInteractBlockC2SPacket(var0, var1, var2);
   }

   private static boolean method438(BlockPos var0) {
      if (MINECRAFTCLIENT.world != null) {
         int var5 = var0.getY();
         int var10 = MINECRAFTCLIENT.world.getBottomY();
         if (var5 >= var10) {
            int var7 = var0.getY();
            int var13 = MINECRAFTCLIENT.world.getTopY();
            boolean var8;
            if (var7 < var13) {
               var8 = true;
            } else {
               var8 = false;
            }

            return var8;
         }
      }

      return false;
   }

   private static boolean method2189(BlockState var0, BlockPos var1) {
      boolean var10;
      if (Helper133.method2101(var0, var1) || var0.isReplaceable()) {
         var10 = true;
      } else if (!var0.getFluidState().isEmpty()) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }

   static {
      CopyOnWriteArrayList var0 = new CopyOnWriteArrayList();
      COPYONWRITEARRAYLIST = var0;
   }
}
