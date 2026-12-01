package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.CobwebBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.GameMode;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Helper149 implements Interface30 {
   public static BlockPos method2209(PlayerEntity var0, boolean var1) {
      BlockPos var6;
      if (var1) {
         var6 = var0.getBlockPos();
      } else {
         int var12 = (int)Math.floor(var0.getX());
         int var17 = (int)Math.round(var0.getY());
         int var22 = (int)Math.floor(var0.getZ());
         var6 = new Mutable(var12, var17, var22);
      }

      return var6;
   }

   public static List<BlockPos> getList522() {
      return method599(MINECRAFTCLIENT.player.getPos());
   }

   public static List<BlockPos> method599(Vec3d var0) {
      double var17 = var0.getX() - 0.3;
      double var20 = var0.getY();
      double var24 = var0.getZ() - 0.3;
      double var29 = var0.getX() + 0.3;
      double var34 = var0.getY() + 0.4;
      double var39 = var0.getZ() + 0.3;
      Box var1 = new Box(var17, var20, var24, var29, var34, var39);
      return Helper137.method2079(var1);
   }

   public static List<BlockPos> getList2103() {
      double var18 = MINECRAFTCLIENT.player.getX() - 0.3;
      double var24 = MINECRAFTCLIENT.player.getY() + 1.5;
      double var30 = MINECRAFTCLIENT.player.getZ() - 0.3;
      double var36 = MINECRAFTCLIENT.player.getX() + 0.3;
      double var42 = MINECRAFTCLIENT.player.getY() + 1.5;
      double var48 = MINECRAFTCLIENT.player.getZ() + 0.3;
      Box var0 = new Box(var18, var24, var30, var36, var42, var48);
      return Helper137.method2079(var0);
   }

   public static boolean method2210(PlayerEntity var0, BlockPos var1, boolean var2, boolean var3) {
      Box var16 = var0.getBoundingBox();
      Box var5 = new Box(var1);
      if (var16.intersects(var5)) {
         return false;
      }

      Direction[] var20;
      if (var3) {
         var20 = Helper137.ARRAY;
      } else {
         var20 = Helper137.ARRAY3;
      }

      Direction[] var8 = var20;
      if (var8 == null) {
         return false;
      }

      BlockPos var9 = method2209(var0, false);
      Direction[] var10 = var8;
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         int var28 = var12;
         int var43 = var11;
         if (var28 >= var43) {
            return false;
         }

         Direction[] var30 = var10;
         int var44 = var12;
         Direction var45 = var30[var44];
         BlockPos var14 = var1.offset(var45);
         if (!var2) {
            int var36 = var1.getY();
            int var48 = var9.up().getY();
            if (var36 == var48) {
               var12++;
               continue;
            }

            PlayerEntity var37 = var0;
            Box var38 = var37.getBoundingBox();
            BlockPos var50 = var14;
            Box var49 = new Box(var50);
            boolean var39 = var38.intersects(var49);
            if (var39) {
               break;
            }
         } else {
            PlayerEntity var51 = var0;
            Box var52 = var51.getBoundingBox();
            BlockPos var55 = var14;
            Box var54 = new Box(var55);
            boolean var53 = var52.intersects(var54);
            if (var53) {
               break;
            }
         }

         var12++;
      }

      return true;
   }

   public static float method137() {
      float var3 = MINECRAFTCLIENT.player.getHealth();
      float var6 = MINECRAFTCLIENT.player.getAbsorptionAmount();
      return var3 + var6;
   }

   public static int method1945(float var0, float var1) {
      EntityType var7 = MINECRAFTCLIENT.player.getType();
      TagKey var3 = EntityTypeTags.FALL_DAMAGE_IMMUNE;
      if (var7.isIn(var3)) {
         return 0;
      }

      ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
      RegistryEntry var23 = StatusEffects.JUMP_BOOST;
      StatusEffectInstance var4 = var10.getStatusEffect(var23);
      float var21;
      if (var4 == null) {
         var21 = 0.0F;
      } else {
         var21 = var4.getAmplifier() + 1;
      }

      float var5 = var21;
      float var14 = var0 - 3.0F;
      float var25 = var5;
      return MathHelper.ceil((var14 - var25) * var1);
   }

   public static boolean method1195(Item var0) {
      ItemStack var3 = MINECRAFTCLIENT.player.getMainHandStack();
      ItemStack var4;
      if (!var3.isEmpty()) {
         if (var3.getItem() == var0) {
            return true;
         }

         MinecraftClient var12 = MINECRAFTCLIENT;
         ClientPlayerEntity var13 = var12.player;
         ItemStack var14 = var13.getOffHandStack();
         var4 = var14;
         ItemStack var15 = var4;
         boolean var16 = var15.isEmpty();
         if (var16) {
            return false;
         }
      } else {
         MinecraftClient var20 = MINECRAFTCLIENT;
         ClientPlayerEntity var21 = var20.player;
         ItemStack var22 = var21.getOffHandStack();
         var4 = var22;
         ItemStack var23 = var4;
         boolean var24 = var23.isEmpty();
         if (var24) {
            return false;
         }
      }

      return var4.getItem() == var0;
   }

   public static boolean isFlag84() {
      KeyBinding[] var2 = MINECRAFTCLIENT.options.hotbarKeys;
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         int var11 = var4;
         int var1 = var3;
         if (var11 >= var1) {
            return false;
         }

         KeyBinding[] var12 = var2;
         int var18 = var4;
         if (var12[var18].isPressed()) {
            return true;
         }

         var4++;
      }
   }

   public static boolean method1028(double var0) {
      for (BlockPos var6 : Helper137.method1202(MINECRAFTCLIENT.player.getBoundingBox().expand(var0))) {
         ClientWorld var18 = MINECRAFTCLIENT.world;
         BlockPos var24 = var6;
         if (var18.getBlockState(var24).getBlock() instanceof CobwebBlock) {
            return true;
         }
      }

      return false;
   }

   public static List<BlockPos> method1202(Box var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = var1;

      for (BlockPos var4 : Helper137.method1202(var0)) {
         ClientWorld var15 = MINECRAFTCLIENT.world;
         BlockPos var21 = var4;
         if (var15.getBlockState(var21).getBlock() instanceof CobwebBlock) {
            ArrayList var19 = var2;
            BlockPos var22 = var4;
            boolean var20 = var19.add(var22);
         }
      }

      return var2;
   }

   public static void execute51() {
      execute52();
   }

   public static void execute52() {
      double var10 = MathHelper.floor(MINECRAFTCLIENT.player.getX()) + 0.5;
      double var12 = MathHelper.floor(MINECRAFTCLIENT.player.getZ()) + 0.5;
      ClientPlayerEntity var32 = MINECRAFTCLIENT.player;
      double var1 = var10;
      double var40 = MINECRAFTCLIENT.player.getY();
      double var6 = var12;
      var32.setPosition(var1, var40, var6);
      ClientPlayNetworkHandler var35 = MINECRAFTCLIENT.player.networkHandler;
      double var44 = MINECRAFTCLIENT.player.getX();
      double var48 = MINECRAFTCLIENT.player.getY();
      double var51 = MINECRAFTCLIENT.player.getZ();
      boolean var54 = MINECRAFTCLIENT.player.isOnGround();
      PositionAndOnGround var36 = new PositionAndOnGround(var44, var48, var51, var54);
      var35.sendPacket(var36);
   }

   public static boolean method1017(Vec3d var0) {
      ClientWorld var9 = MINECRAFTCLIENT.world;
      Vec3d var17 = MINECRAFTCLIENT.player.getEyePos();
      ShapeType var5 = ShapeType.COLLIDER;
      FluidHandling var6 = FluidHandling.NONE;
      ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
      RaycastContext var2 = new RaycastContext(var17, var0, var5, var6, var18);
      BlockHitResult var8 = var9.raycast(var2);
      boolean var14;
      if (var8 != null) {
         Type var13 = var8.getType();
         Type var15 = Type.MISS;
         if (var13 == var15) {
            var14 = true;
         } else {
            var14 = false;
         }
      } else {
         var14 = true;
      }

      return var14;
   }

   public static boolean method576(Entity var0) {
      double var31 = MINECRAFTCLIENT.player.getX();
      double var43 = MINECRAFTCLIENT.player.getY();
      double var60 = MINECRAFTCLIENT.player.getStandingEyeHeight();
      double var45 = var43 + var60;
      double var64 = MINECRAFTCLIENT.player.getZ();
      Vec3d var1 = new Vec3d(var31, var45, var64);
      Vec3d var7 = var1;
      double var34 = var0.getX();
      double var48 = var0.getY();
      double var67 = var0.getZ();
      Vec3d var12 = new Vec3d(var34, var48, var67);
      Vec3d var8 = var12;
      double var37 = var0.getX();
      double var51 = var0.getY();
      double var71 = var0.getStandingEyeHeight();
      double var53 = var51 + var71;
      double var74 = var0.getZ();
      Vec3d var13 = new Vec3d(var37, var53, var74);
      Vec3d var9 = var13;
      Vec3d var39 = var7;
      Vec3d var3 = var8;
      ShapeType var55 = ShapeType.COLLIDER;
      FluidHandling var5 = FluidHandling.NONE;
      ClientPlayerEntity var77 = MINECRAFTCLIENT.player;
      RaycastContext var14 = new RaycastContext(var39, var3, var55, var5, var77);
      RaycastContext var10 = var14;
      ClientWorld var16 = MINECRAFTCLIENT.world;
      RaycastContext var26 = var10;
      Type var18 = var16.raycast(var26).getType();
      Type var27 = Type.MISS;
      if (var18 != var27) {
         Vec3d var40 = var7;
         Vec3d var41 = var9;
         ShapeType var56 = ShapeType.COLLIDER;
         FluidHandling var57 = FluidHandling.NONE;
         ClientPlayerEntity var79 = MINECRAFTCLIENT.player;
         RaycastContext var19 = new RaycastContext(var40, var41, var56, var57, var79);
         RaycastContext var11 = var19;
         ClientWorld var21 = MINECRAFTCLIENT.world;
         RaycastContext var28 = var11;
         Type var23 = var21.raycast(var28).getType();
         Type var29 = Type.MISS;
         return var23 == var29;
      } else {
         return true;
      }
   }

   public static double method2211(double var0, double var2, double var4, double var6) {
      return Math.sqrt(method2213(var0, 0.0, var2, var4, 0.0, var6));
   }

   public static double method648(Entity var0) {
      double var4 = var0.getX();
      double var8 = var0.getY();
      double var10 = var0.getZ();
      return method130(var4, var8, var10);
   }

   public static double method706(BlockPos var0) {
      double var5 = var0.getX();
      double var10 = var0.getY();
      double var13 = var0.getZ();
      return method130(var5, var10, var13);
   }

   public static double method2212(Vec3d var0) {
      double var4 = var0.getX();
      double var8 = var0.getY();
      double var10 = var0.getZ();
      return method130(var4, var8, var10);
   }

   public static double method130(double var0, double var2, double var4) {
      return Math.sqrt(method131(var0, var2, var4));
   }

   public static double method649(Entity var0) {
      double var4 = var0.getX();
      double var8 = var0.getY();
      double var10 = var0.getZ();
      return method131(var4, var8, var10);
   }

   public static double method1132(BlockPos var0) {
      double var5 = var0.getX();
      double var10 = var0.getY();
      double var13 = var0.getZ();
      return method131(var5, var10, var13);
   }

   public static double method131(double var0, double var2, double var4) {
      double var16 = MINECRAFTCLIENT.player.getX();
      double var21 = MINECRAFTCLIENT.player.getY();
      double var24 = MINECRAFTCLIENT.player.getZ();
      return method2213(var16, var21, var24, var0, var2, var4);
   }

   public static double method2213(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var18 = var0 - var6;
      double var20 = var2 - var8;
      double var22 = var4 - var10;
      double var34 = var18;
      double var46 = var18;
      double var36 = var34 * var46;
      double var48 = var20;
      double var16 = var20;
      double var50 = var48 * var16;
      double var38 = var36 + var50;
      double var52 = var22;
      double var56 = var22;
      double var54 = var52 * var56;
      return var38 + var54;
   }

   public static boolean method1859(Entity var0, double var1) {
      double var6 = var0.getX();
      double var12 = var0.getY();
      double var18 = var0.getZ();
      double var8 = method131(var6, var12, var18);
      double var16 = var1 * var1;
      boolean var11;
      if (var8 <= var16) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   public static boolean method2214(Vec3d var0, double var1) {
      double var6 = var0.getX();
      double var12 = var0.getY();
      double var18 = var0.getZ();
      double var8 = method131(var6, var12, var18);
      double var16 = var1 * var1;
      boolean var11;
      if (var8 <= var16) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   public static boolean method710(BlockPos var0, double var1) {
      double var7 = var0.getX();
      double var14 = var0.getY();
      double var21 = var0.getZ();
      double var9 = method131(var7, var14, var21);
      double var18 = var1 * var1;
      boolean var12;
      if (var9 <= var18) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   public static boolean method2215(double var0, double var2, double var4, double var6) {
      double var14 = method131(var0, var2, var4);
      double var20 = var6 * var6;
      boolean var17;
      if (var14 <= var20) {
         var17 = true;
      } else {
         var17 = false;
      }

      return var17;
   }

   public static double method2216(double var0, double var2, double var4) {
      return Math.sqrt(method2218(var0, var2, var4));
   }

   public static double method2217(Entity var0) {
      EntityPose var5 = var0.getPose();
      double var8 = var0.getX();
      double var12 = var0.getY();
      EntityPose var4 = var5;
      double var17 = var0.getEyeHeight(var4);
      double var14 = var12 + var17;
      double var20 = var0.getZ();
      return method2216(var8, var14, var20);
   }

   public static double method2218(double var0, double var2, double var4) {
      Vec3d var15 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
      double var20 = var15.x;
      double var24 = var15.y;
      double var26 = var15.z;
      return method2213(var20, var24, var26, var0, var2, var4);
   }

   public static double method2219(Entity var0) {
      EntityPose var5 = var0.getPose();
      double var8 = var0.getX();
      double var12 = var0.getY();
      EntityPose var4 = var5;
      double var17 = var0.getEyeHeight(var4);
      double var14 = var12 + var17;
      double var20 = var0.getZ();
      return method2218(var8, var14, var20);
   }

   public static boolean method1860(Entity var0, double var1) {
      double var6 = var0.getX();
      double var12 = var0.getY();
      double var18 = var0.getZ();
      double var8 = method2218(var6, var12, var18);
      double var16 = var1 * var1;
      boolean var11;
      if (var8 <= var16) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   public static boolean method2220(Vec3d var0, double var1) {
      double var6 = var0.getX();
      double var12 = var0.getY();
      double var18 = var0.getZ();
      double var8 = method2218(var6, var12, var18);
      double var16 = var1 * var1;
      boolean var11;
      if (var8 <= var16) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   public static boolean method2221(BlockPos var0, double var1) {
      double var7 = var0.getX();
      double var14 = var0.getY();
      double var21 = var0.getZ();
      double var9 = method2218(var7, var14, var21);
      double var18 = var1 * var1;
      boolean var12;
      if (var9 <= var18) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   public static boolean method2222(double var0, double var2, double var4, double var6) {
      double var14 = method2218(var0, var2, var4);
      double var20 = var6 * var6;
      boolean var17;
      if (var14 <= var20) {
         var17 = true;
      } else {
         var17 = false;
      }

      return var17;
   }

   public static boolean method936(Entity var0) {
      double var4 = var0.getX();
      double var7 = var0.getY();
      double var9 = var0.getZ();
      return method1117(var4, var7, var9);
   }

   public static boolean method1119(Vec3d var0) {
      double var4 = var0.getX();
      double var7 = var0.getY();
      double var9 = var0.getZ();
      return method1117(var4, var7, var9);
   }

   public static boolean method438(BlockPos var0) {
      double var5 = var0.getX();
      double var9 = var0.getY();
      double var12 = var0.getZ();
      return method1117(var5, var9, var12);
   }

   public static boolean method1117(double var0, double var2, double var4) {
      double var15 = MINECRAFTCLIENT.player.getBlockInteractionRange();
      double var22 = MINECRAFTCLIENT.player.getX();
      double var29 = MINECRAFTCLIENT.player.getEyeY();
      double var36 = MINECRAFTCLIENT.player.getZ();
      double var24 = method2213(var22, var29, var36, var0, var2, var4);
      double var31 = var15;
      double var38 = var15;
      double var33 = var31 * var38;
      boolean var27;
      if (var24 <= var33) {
         var27 = true;
      } else {
         var27 = false;
      }

      return var27;
   }

   public static GameMode getGameMode2223() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.getNetworkHandler() == null) {
            return null;
         }

         ClientPlayNetworkHandler var7 = MINECRAFTCLIENT.getNetworkHandler();
         UUID var14 = MINECRAFTCLIENT.player.getUuid();
         PlayerListEntry var2 = var7.getPlayerListEntry(var14);
         GameMode var11;
         if (var2 == null) {
            var11 = null;
         } else {
            var11 = var2.getGameMode();
         }

         return var11;
      } else {
         return null;
      }
   }

   public static float method363() {
      float var3 = MINECRAFTCLIENT.player.getHealth();
      float var6 = MINECRAFTCLIENT.player.getAbsorptionAmount();
      return var3 + var6;
   }

   public static boolean isFlag86() {
      boolean var6;
      if (MINECRAFTCLIENT.player.isAlive()) {
         if (!MINECRAFTCLIENT.player.isDead()) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = false;
      }

      return var6;
   }

   public static int method76() {
      if (MINECRAFTCLIENT.getNetworkHandler() != null) {
         if (MINECRAFTCLIENT.player == null) {
            return 0;
         }

         ClientPlayNetworkHandler var7 = MINECRAFTCLIENT.getNetworkHandler();
         UUID var14 = MINECRAFTCLIENT.player.getUuid();
         PlayerListEntry var2 = var7.getPlayerListEntry(var14);
         int var11;
         if (var2 == null) {
            var11 = 0;
         } else {
            var11 = var2.getLatency();
         }

         return var11;
      } else {
         return 0;
      }
   }

   public static boolean method917(LivingEntity var0) {
      for (ItemStack var3 : var0.getArmorItems()) {
         if (var3 != null && !var3.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public static boolean method2224(double var0) {
      return method1028(var0);
   }

   public static BlockPos method2225(PlayerEntity var0, boolean var1) {
      return method2209(var0, var1);
   }

   public static boolean method937(Entity var0) {
      return method576(var0);
   }

   public static double method2226(double var0, double var2, double var4) {
      return method2216(var0, var2, var4);
   }

   public static boolean method2227(LivingEntity var0) {
      return method917(var0);
   }
}
