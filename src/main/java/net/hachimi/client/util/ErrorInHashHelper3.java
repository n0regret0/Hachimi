package net.hachimi.client.util;

import java.util.Collections;
import java.util.Set;
import java.util.function.BiFunction;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.ALLBLASTEnum;
import net.hachimi.client.api.model.Data36;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ArmorItem.Type;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.Difficulty;
import net.minecraft.world.explosion.Explosion;
import org.apache.commons.lang3.mutable.MutableInt;

public class ErrorInHashHelper3 implements Interface30 {
   private static final String a = "Error in hash";

   public static double method2152(Entity var0, Vec3d var1, boolean var2) {
      return method2153(var0, var1, false, var2);
   }

   public static double method2153(Entity var0, Vec3d var1, boolean var2, boolean var3) {
      return method2155(var0, var1, var2, 12.0F, 0, var3);
   }

   public static double method1011(Entity var0, Vec3d var1, boolean var2, int var3, boolean var4) {
      return method2155(var0, var1, var2, 12.0F, var3, var4);
   }

   public static double method2154(Entity var0, Vec3d var1, boolean var2, int var3, boolean var4, BlockPos var5) {
      Vec3d var12 = method2160(var0, var3);
      double var13 = Math.sqrt(var0.getPos().squaredDistanceTo(var1));
      Box var33 = var0.getBoundingBox();
      Vec3d var72 = var12;
      Box var15 = var33.offset(var72);
      ALLBLASTEnum var70;
      if (var2) {
         var70 = ALLBLASTEnum.BLAST;
      } else {
         var70 = ALLBLASTEnum.NONE;
      }

      ALLBLASTEnum var16 = var70;
      Box var73 = var15;
      ALLBLASTEnum var8 = var16;
      double var17 = method2164(var1, var73, var8, var5);
      double var80 = var13 / 12.0;
      double var42 = 1.0 - var80;
      double var82 = var17;
      double var19 = var42 * var82;
      double var46 = var19;
      double var84 = var19;
      double var48 = var46 * var84;
      double var86 = var19;
      double var21 = (int)((var48 + var86) / 2.0 * 7.0 * 12.0 + 1.0);
      DamageSources var76 = MINECRAFTCLIENT.world.getDamageSources();
      Object var96 = null;
      DamageSource var77 = var76.explosion((Explosion)var96);
      double var97 = var21;
      double var99 = method2161(var0, var77, var97, var4);
      return Math.max(0.0, var99);
   }

   public static double method2155(Entity var0, Vec3d var1, boolean var2, float var3, int var4, boolean var5) {
      Set var10 = Collections.emptySet();
      return method2158(var0, var1, var2, var3, var10, var4, var5);
   }

   public static double method2156(Entity var0, Vec3d var1, boolean var2, Set<BlockPos> var3, boolean var4) {
      return method2158(var0, var1, var2, 12.0F, var3, 0, var4);
   }

   public static double method2157(Entity var0, Vec3d var1, boolean var2, Set<BlockPos> var3, int var4, boolean var5) {
      return method2158(var0, var1, var2, 12.0F, var3, var4, var5);
   }

   public static double method2158(Entity var0, Vec3d var1, boolean var2, float var3, Set<BlockPos> var4, int var5, boolean var6) {
      Vec3d var12 = method2160(var0, var5);
      double var13 = Math.sqrt(var0.getPos().squaredDistanceTo(var1));
      Box var33 = var0.getBoundingBox();
      Vec3d var72 = var12;
      Box var15 = var33.offset(var72);
      ALLBLASTEnum var70;
      if (var2) {
         var70 = ALLBLASTEnum.BLAST;
      } else {
         var70 = ALLBLASTEnum.NONE;
      }

      ALLBLASTEnum var16 = var70;
      Box var73 = var15;
      ALLBLASTEnum var9 = var16;
      double var17 = method2165(var1, var73, var9, var4);
      double var78 = var13;
      double var101 = var3;
      double var80 = var78 / var101;
      double var42 = 1.0 - var80;
      double var82 = var17;
      double var19 = var42 * var82;
      double var46 = var19;
      double var84 = var19;
      double var48 = var46 * var84;
      double var86 = var19;
      double var21 = (int)((var48 + var86) / 2.0 * 7.0 * 12.0 + 1.0);
      DamageSources var76 = MINECRAFTCLIENT.world.getDamageSources();
      Object var96 = null;
      DamageSource var77 = var76.explosion((Explosion)var96);
      double var97 = var21;
      double var99 = method2161(var0, var77, var97, var6);
      return Math.max(0.0, var99);
   }

   public static double method2159(Vec3d var0, Entity var1, Vec3d var2, boolean var3, boolean var4) {
      Box var13 = var1.getBoundingBox();
      Box var25 = var13;
      double var63 = var0.getX();
      double var98 = var13.minX;
      double var65 = var63 - var98;
      double var101 = var0.getY();
      double var107 = var13.minY;
      double var103 = var101 - var107;
      double var110 = var0.getZ();
      double var114 = var13.minZ;
      double var112 = var110 - var114;
      Box var14 = var25.offset(var65, var103, var112);
      ALLBLASTEnum var62;
      if (var3) {
         var62 = ALLBLASTEnum.BLAST;
      } else {
         var62 = ALLBLASTEnum.NONE;
      }

      ALLBLASTEnum var15 = var62;
      Box var67 = var14;
      ALLBLASTEnum var7 = var15;
      double var16 = method2163(var2, var67, var7);
      double var77 = Math.sqrt(var0.squaredDistanceTo(var2)) / 12.0;
      double var34 = 1.0 - var77;
      double var79 = var16;
      double var18 = var34 * var79;
      double var38 = var18;
      double var81 = var18;
      double var40 = var38 * var81;
      double var83 = var18;
      double var20 = (int)((var40 + var83) / 2.0 * 7.0 * 12.0 + 1.0);
      DamageSources var70 = MINECRAFTCLIENT.world.getDamageSources();
      Object var93 = null;
      DamageSource var71 = var70.explosion((Explosion)var93);
      double var94 = var20;
      double var96 = method2161(var1, var71, var94, var4);
      return Math.max(0.0, var96);
   }

   private static Vec3d method2160(Entity var0, int var1) {
      if (var1 == 0) {
         return Vec3d.ZERO;
      }

      double var9 = var0.getX();
      double var15 = var0.prevX;
      double var11 = var9 - var15;
      double var18 = var1;
      double var13 = var11 * var18;
      double var21 = var0.getY();
      double var29 = var0.prevY;
      double var23 = var21 - var29;
      double var32 = var1;
      double var27 = var23 * var32 * 0.3;
      double var37 = var0.getZ();
      double var43 = var0.prevZ;
      double var39 = var37 - var43;
      double var46 = var1;
      double var41 = var39 * var46;
      return new Vec3d(var13, var27, var41);
   }

   private static double method2161(Entity var0, DamageSource var1, double var2, boolean var4) {
      if (var1.isScaledWithDifficulty()) {
         Difficulty var12 = MINECRAFTCLIENT.world.getDifficulty();
         Difficulty var20 = var12;
         Difficulty var6 = Difficulty.EASY;
         if (var20 == var6) {
            double var70 = var2 / 2.0 + 1.0;
            double var95 = var2;
            var2 = Math.min(var70, var95);
         } else {
            Difficulty var21 = var12;
            Difficulty var74 = Difficulty.HARD;
            if (var21 == var74) {
               var2 *= 1.5;
            }
         }
      }

      if (var0 instanceof LivingEntity var107) {
         float var13;
         float var108;
         try {
            LivingEntity var30 = var107;
            RegistryEntry var75 = EntityAttributes.GENERIC_ARMOR_TOUGHNESS;
            var13 = (float)var30.getAttributeValue(var75);
            var108 = var107.getArmor();
         } catch (Exception var110) {
            var108 = 20.0F;
            var13 = 12.0F;
         }

         LivingEntity var40 = var107;
         float var78 = (float)var2;
         float var9 = var108;
         float var10 = var13;
         double var105 = DamageUtil.getDamageLeft(var40, var78, var1, var9, var10);
         LivingEntity var44 = var107;
         RegistryEntry var79 = StatusEffects.RESISTANCE;
         StatusEffectInstance var109 = var44.getStatusEffect(var79);
         if (var109 != null) {
            double var47 = var105;
            float var103 = (var109.getAmplifier() + 1) * 0.2F;
            float var98 = 1.0F - var103;
            double var85 = Math.max(0.0F, var98);
            var105 = var47 * var85;
         }

         float var15 = method2162(var107.getArmorItems(), var4);
         float var58 = (float)Math.max(var105, 0.0);
         float var81 = var15;
         var2 = DamageUtil.getInflictedDamage(var58, var81);
      }

      return Math.max(var2, 0.0);
   }

   private static float method2162(Iterable<ItemStack> var0, boolean var1) {
      MutableInt var2 = new MutableInt();
      MutableInt var4 = var2;
      MutableInt var3 = var4;
      var0.forEach(var2x -> {
         if (var1) {
            Item var8 = var2x.getItem();
            byte var23;
            if (var8 instanceof ArmorItem) {
               Type var21 = ((ArmorItem)var8).getType();
               Type var28 = Type.LEGGINGS;
               if (var21 == var28) {
                  var23 = 8;
               } else {
                  var23 = 4;
               }
            } else {
               var23 = 4;
            }

            byte var29 = var23;
            var3.add(var29);
         } else {
            RegistryKey var4x = Enchantments.BLAST_PROTECTION;
            int var6 = Helper103.method1935(var2x, var4x);
            RegistryKey var24 = Enchantments.PROTECTION;
            int var7 = Helper103.method1935(var2x, var24);
            int var26 = var6 * 2;
            int var30 = var7;
            int var27 = var26 + var30;
            var3.add(var27);
         }
      });
      return var4.intValue();
   }

   private static float method2163(Vec3d var0, Box var1, ALLBLASTEnum var2) {
      return method2166(var0, var1, (var1x, var2x) -> {
         ALLBLASTEnum var4 = ALLBLASTEnum.ALL;
         if (var2 == var4) {
            return null;
         }

         BlockState var7 = MINECRAFTCLIENT.world.getBlockState(var2x);
         ALLBLASTEnum var24 = ALLBLASTEnum.BLAST;
         if (var2 == var24) {
            if (var7.getBlock().getBlastResistance() < 600.0F) {
               return null;
            }

            BlockState var35 = var7;
            MinecraftClient var38 = MINECRAFTCLIENT;
            ClientWorld var39 = var38.world;
            BlockPos var32 = var2x;
            VoxelShape var36 = var35.getCollisionShape(var39, var32);
            VoxelShape var34 = var36;
            VoxelShape var37 = var34;
            Data36 var40 = var1x;
            Vec3d var41 = var40.vec3d();
            Data36 var42 = var1x;
            Vec3d var43 = var42.vec3d1();
            BlockPos var33 = var2x;
            return var37.raycast(var41, var43, var33);
         } else {
            BlockState var19 = var7;
            MinecraftClient var26 = MINECRAFTCLIENT;
            ClientWorld var27 = var26.world;
            BlockPos var5 = var2x;
            VoxelShape var20 = var19.getCollisionShape(var27, var5);
            VoxelShape var8 = var20;
            VoxelShape var21 = var8;
            Data36 var28 = var1x;
            Vec3d var29 = var28.vec3d();
            Data36 var30 = var1x;
            Vec3d var31 = var30.vec3d1();
            BlockPos var6 = var2x;
            return var21.raycast(var29, var31, var6);
         }
      });
   }

   private static float method2164(Vec3d var0, Box var1, ALLBLASTEnum var2, BlockPos var3) {
      return method2166(var0, var1, (var2x, var3x) -> {
         ALLBLASTEnum var5 = ALLBLASTEnum.ALL;
         if (var2 == var5) {
            return null;
         }

         BlockState var8 = MINECRAFTCLIENT.world.getBlockState(var3x);
         if (var3 != null && var3.equals(var3x)) {
            var8 = Blocks.OBSIDIAN.getDefaultState();
         }

         ALLBLASTEnum var31 = ALLBLASTEnum.BLAST;
         if (var2 == var31) {
            if (var8.getBlock().getBlastResistance() < 600.0F) {
               return null;
            }

            BlockState var42 = var8;
            MinecraftClient var45 = MINECRAFTCLIENT;
            ClientWorld var46 = var45.world;
            BlockPos var39 = var3x;
            VoxelShape var43 = var42.getCollisionShape(var46, var39);
            VoxelShape var41 = var43;
            VoxelShape var44 = var41;
            Data36 var47 = var2x;
            Vec3d var48 = var47.vec3d();
            Data36 var49 = var2x;
            Vec3d var50 = var49.vec3d1();
            BlockPos var40 = var3x;
            return var44.raycast(var48, var50, var40);
         } else {
            BlockState var25 = var8;
            MinecraftClient var33 = MINECRAFTCLIENT;
            ClientWorld var34 = var33.world;
            BlockPos var6 = var3x;
            VoxelShape var26 = var25.getCollisionShape(var34, var6);
            VoxelShape var9 = var26;
            VoxelShape var27 = var9;
            Data36 var35 = var2x;
            Vec3d var36 = var35.vec3d();
            Data36 var37 = var2x;
            Vec3d var38 = var37.vec3d1();
            BlockPos var7 = var3x;
            return var27.raycast(var36, var38, var7);
         }
      });
   }

   private static float method2165(Vec3d var0, Box var1, ALLBLASTEnum var2, Set<BlockPos> var3) {
      return method2166(var0, var1, (var2x, var3x) -> {
         ALLBLASTEnum var5 = ALLBLASTEnum.ALL;
         if (var2 == var5) {
            return null;
         }

         BlockState var8;
         label30: {
            if (var3 != null) {
               if (var3.contains(var3x)) {
                  return null;
               }

               MinecraftClient var13 = MINECRAFTCLIENT;
               ClientWorld var14 = var13.world;
               BlockPos var28 = var3x;
               BlockState var15 = var14.getBlockState(var28);
               var8 = var15;
               ALLBLASTEnum var16 = var2;
               ALLBLASTEnum var29 = ALLBLASTEnum.BLAST;
               if (var16 != var29) {
                  break label30;
               }
            } else {
               MinecraftClient var40 = MINECRAFTCLIENT;
               ClientWorld var41 = var40.world;
               BlockPos var47 = var3x;
               BlockState var42 = var41.getBlockState(var47);
               var8 = var42;
               ALLBLASTEnum var43 = var2;
               ALLBLASTEnum var48 = ALLBLASTEnum.BLAST;
               if (var43 != var48) {
                  break label30;
               }
            }

            if (var8.getBlock().getBlastResistance() < 600.0F) {
               return null;
            }

            BlockState var22 = var8;
            MinecraftClient var31 = MINECRAFTCLIENT;
            ClientWorld var32 = var31.world;
            BlockPos var6 = var3x;
            VoxelShape var23 = var22.getCollisionShape(var32, var6);
            VoxelShape var9 = var23;
            VoxelShape var24 = var9;
            Data36 var33 = var2x;
            Vec3d var34 = var33.vec3d();
            Data36 var35 = var2x;
            Vec3d var36 = var35.vec3d1();
            BlockPos var7 = var3x;
            return var24.raycast(var34, var36, var7);
         }

         BlockState var44 = var8;
         MinecraftClient var49 = MINECRAFTCLIENT;
         ClientWorld var50 = var49.world;
         BlockPos var37 = var3x;
         VoxelShape var45 = var44.getCollisionShape(var50, var37);
         VoxelShape var39 = var45;
         VoxelShape var46 = var39;
         Data36 var51 = var2x;
         Vec3d var52 = var51.vec3d();
         Data36 var53 = var2x;
         Vec3d var54 = var53.vec3d1();
         BlockPos var38 = var3x;
         return var46.raycast(var52, var54, var38);
      });
   }

   private static float method2166(Vec3d var0, Box var1, BiFunction<Data36, BlockPos, BlockHitResult> var2) {
      double var125 = var1.maxX;
      double var206 = var1.minX;
      double var131 = (var125 - var206) * 2.0 + 1.0;
      double var11 = 1.0 / var131;
      double var134 = var1.maxY;
      double var213 = var1.minY;
      double var140 = (var134 - var213) * 2.0 + 1.0;
      double var13 = 1.0 / var140;
      double var143 = var1.maxZ;
      double var220 = var1.minZ;
      double var149 = (var143 - var220) * 2.0 + 1.0;
      double var15 = 1.0 / var149;
      double var226 = var11;
      double var155 = Math.floor(1.0 / var226);
      double var228 = var11;
      double var157 = var155 * var228;
      double var17 = (1.0 - var157) / 2.0;
      double var230 = var15;
      double var165 = Math.floor(1.0 / var230);
      double var232 = var15;
      double var167 = var165 * var232;
      double var19 = (1.0 - var167) / 2.0;
      if (!(var11 < 0.0) && !(var13 < 0.0)) {
         if (var15 < 0.0) {
            return 0.0F;
         }

         int var21 = 0;
         int var22 = 0;
         double var23 = 0.0;

         while (var23 <= 1.0) {
            double var25 = 0.0;

            while (var25 <= 1.0) {
               double var27 = 0.0;

               while (var27 <= 1.0) {
                  double var89 = var23;
                  double var186 = var1.minX;
                  double var235 = var1.maxX;
                  double var91 = MathHelper.lerp(var89, var186, var235);
                  double var188 = var17;
                  double var29 = var91 + var188;
                  double var95 = var25;
                  double var191 = var1.minY;
                  double var238 = var1.maxY;
                  double var31 = MathHelper.lerp(var95, var191, var238);
                  double var99 = var27;
                  double var194 = var1.minZ;
                  double var241 = var1.maxZ;
                  double var101 = MathHelper.lerp(var99, var194, var241);
                  double var196 = var19;
                  double var33 = var101 + var196;
                  double var243 = var29;
                  double var7 = var31;
                  double var9 = var33;
                  Vec3d var198 = new Vec3d(var243, var7, var9);
                  Data36 var105 = new Data36(var198, var0);
                  Data36 var35 = var105;
                  Vec3d var107 = var35.vec3d();
                  Vec3d var122 = var35.vec3d1();
                  Data36 var199 = var35;
                  if (BlockView.raycast(var107, var122, var199, var2, var0x -> null) == null) {
                     var22++;
                  }

                  var21++;
                  double var109 = var27;
                  double var200 = var15;
                  var27 = var109 + var200;
               }

               double var113 = var25;
               double var202 = var13;
               var25 = var113 + var202;
            }

            double var80 = var23;
            double var181 = var11;
            var23 = var80 + var181;
         }

         float var118;
         if (var21 == 0) {
            var118 = 0.0F;
         } else {
            float var120 = var22;
            float var124 = var21;
            var118 = var120 / var124;
         }

         return var118;
      } else {
         return 0.0F;
      }
   }
}
