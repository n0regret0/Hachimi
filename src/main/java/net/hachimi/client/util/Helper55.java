package net.hachimi.client.util;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.LastSpoofedYawInterface;
import net.hachimi.client.init.Managers;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public class Helper55 implements Interface30 {
   private static final double[] ARRAY;
   private static final double[] ARRAY1;
   private static final double[] ARRAY2;
   private final Long2ObjectOpenHashMap<List<Box>> long2ObjectOpenHashMap;
   private final List<Vec3d> list;
   private ShapeContext shapeContext;
   private Box box;
   private Box box3;
   private Vec3d vec3d;
   private Vec3d vec3d4;
   private Vec3d vec3d5;
   private Vec3d vec3d6;
   private Vec3d vec3d7;
   private Vec3d vec3d8;
   private double doubleVal;
   private double doubleVal9;
   private double doubleVal10;
   private double doubleVal11;
   private double doubleVal12;
   private double doubleVal13;
   private double doubleVal14;
   private double doubleVal15;
   private double doubleVal16;
   private double doubleVal17;
   private double doubleVal18;
   private double doubleVal19;
   private double doubleVal20;
   private double doubleVal21;
   private double doubleVal22;
   private float floatVal;
   private float floatVal23;
   private float floatVal24;
   private float floatVal25;
   private float z;
   private float y;
   private boolean x;
   private boolean w;
   private boolean v;
   private boolean u;
   private boolean t;
   private boolean s;
   private boolean r;
   private int q;
   private int p;
   private float[] o;
   private Vec3d n;
   private int m;
   private int l;
   private int k;
   private boolean j;
   private int i;
   private double h;
   private boolean g;
   private boolean f;
   private int e;

   public Helper55() {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      this.long2ObjectOpenHashMap = var2;
      ArrayList var6 = new ArrayList();
      this.list = var6;
      this.p = 2147483647;
   }

   public void execute51() {
      this.j = false;
      this.x = false;
      Object var14 = null;
      this.n = (Vec3d)var14;
      this.m = 0;
      Object var16 = null;
      this.o = (float[])var16;
      this.p = 2147483647;
      this.r = false;
      this.k = 0;
      this.l = 0;
      this.list.clear();
      this.long2ObjectOpenHashMap.clear();
   }

   public boolean isFlag84() {
      boolean var5;
      if (this.x && this.j) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public float[] method1110() {
      float[] var4;
      if (this.isFlag84()) {
         var4 = this.o;
      } else {
         var4 = null;
      }

      return var4;
   }

   public int method76() {
      int var4;
      if (this.isFlag84()) {
         var4 = this.p;
      } else {
         var4 = 2147483647;
      }

      return var4;
   }

   public boolean isFlag86() {
      boolean var5;
      if (this.isFlag84()) {
         if (this.r) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   public void method1113(Entity var1, double var2, boolean var4, double var5) {
      this.w = false;
      this.v = var4;
      this.doubleVal21 = var5;
      this.method1115(var1, var2);
   }

   public void method1114(Entity var1, double var2, double var4, double var6, double var8) {
      this.w = true;
      this.v = false;
      this.doubleVal21 = 1.0 / 0.0;
      this.doubleVal18 = var4;
      this.doubleVal19 = var6;
      this.doubleVal20 = var8;
      this.method1115(var1, var2);
   }

   private void method1115(Entity var1, double var2) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            this.x = true;
            this.long2ObjectOpenHashMap.clear();
            ShapeContext var131 = ShapeContext.of(MINECRAFTCLIENT.player);
            this.shapeContext = var131;
            ClientPlayerEntity var32 = MINECRAFTCLIENT.player;
            EntityPose var132 = EntityPose.FALL_FLYING;
            EntityDimensions var16 = var32.getDimensions(var132);
            Box var135 = var16.getBoxAt(0.0, 0.0, 0.0).expand(0.1);
            this.box = var135;
            double var138 = var16.eyeHeight();
            this.doubleVal16 = var138;
            double var142 = MINECRAFTCLIENT.player.getFinalGravity();
            this.doubleVal17 = var142;
            Box var145 = var1.getBoundingBox();
            this.box3 = var145;
            double var147 = var1.getX();
            this.doubleVal10 = var147;
            double var150 = var1.getY();
            this.doubleVal11 = var150;
            double var153 = var1.getZ();
            this.doubleVal12 = var153;
            double var156 = this.doubleVal10;
            double var251 = var1.prevX;
            double var158 = var156 - var251;
            this.doubleVal13 = var158;
            double var161 = this.doubleVal12;
            double var254 = var1.prevZ;
            double var163 = var161 - var254;
            this.doubleVal14 = var163;
            double var44 = this.doubleVal13;
            double var232 = this.doubleVal13;
            double var46 = var44 * var232;
            double var235 = this.doubleVal14;
            double var274 = this.doubleVal14;
            double var237 = var235 * var274;
            double var17 = Math.sqrt(var46 + var237);
            if (var17 > 1.0) {
               double var165 = this.doubleVal13;
               double var256 = var17;
               double var167 = var165 / var256;
               this.doubleVal13 = var167;
               double var169 = this.doubleVal14;
               double var258 = var17;
               double var171 = var169 / var258;
               this.doubleVal14 = var171;
            }

            Vec3d var175 = MINECRAFTCLIENT.player.getPos();
            this.vec3d = var175;
            double var178 = this.vec3d.x;
            this.doubleVal = var178;
            double var182 = this.vec3d.z;
            this.doubleVal9 = var182;
            double var262 = MINECRAFTCLIENT.player.getX();
            double var281 = MINECRAFTCLIENT.player.prevX;
            double var264 = var262 - var281;
            double var285 = MINECRAFTCLIENT.player.getY();
            double var290 = MINECRAFTCLIENT.player.prevY;
            double var287 = var285 - var290;
            double var294 = MINECRAFTCLIENT.player.getZ();
            double var299 = MINECRAFTCLIENT.player.prevZ;
            double var296 = var294 - var299;
            Vec3d var184 = new Vec3d(var264, var287, var296);
            this.vec3d4 = var184;
            Helper55 var61 = this;
            double var227;
            if (Managers.manager5 != null) {
               float var188 = MINECRAFTCLIENT.player.fallDistance;
               float var242 = Managers.manager5.method137();
               var227 = Math.max(var188, var242);
            } else {
               var227 = MINECRAFTCLIENT.player.fallDistance;
            }

            var61.doubleVal22 = var227;
            LastSpoofedYawInterface var19 = (LastSpoofedYawInterface)MINECRAFTCLIENT.player;
            float var191 = var19.getLastSpoofedYaw();
            this.floatVal = var191;
            float var193 = var19.getLastSpoofedPitch();
            this.floatVal23 = var193;
            this.doubleVal15 = var2;
            this.i = 0;
            this.list.clear();
            boolean var126;
            if (this.j) {
               Vec3d var198 = this.n;
               int var244 = this.m;
               List var267 = this.list;
               if (this.method1125(var198, var244, var267)) {
                  var126 = true;
               } else {
                  var126 = false;
               }
            } else {
               var126 = false;
            }

            boolean var20 = var126;
            boolean var128;
            if (var20) {
               if (this.isFlag87()) {
                  var128 = true;
               } else {
                  var128 = false;
               }
            } else {
               var128 = false;
            }

            boolean var21;
            boolean var22;
            var21 = var128;
            var22 = var20;
            label98:
            if (!var21) {
               if (this.n == null) {
                  if (this.j) {
                     break label98;
                  }

                  boolean var84 = false;
                  var22 = var84;
                  Helper55 var85 = this;
                  Object var199 = null;
                  byte var245 = 1;
                  Object var268 = null;
                  boolean var86 = var85.method1125((Vec3d)var199, var245, (List<Vec3d>)var268);
                  if (!var86) {
                     break label98;
                  }
               } else {
                  boolean var301 = false;
                  var22 = var301;
                  Helper55 var302 = this;
                  Object var304 = null;
                  byte var305 = 1;
                  Object var306 = null;
                  boolean var303 = var302.method1125((Vec3d)var304, var305, (List<Vec3d>)var306);
                  if (!var303) {
                     break label98;
                  }
               }

               if (this.isFlag87()) {
                  Object var200 = null;
                  this.n = (Vec3d)var200;
                  this.m = 1;
                  var20 = true;
                  var21 = true;
                  this.j = true;
                  this.k = 0;
                  this.l = 0;
               }
            }

            boolean var23 = false;
            if (var20) {
               if (!var21) {
                  int var205 = this.l + 1;
                  this.l = var205;
                  if (var205 >= 10) {
                     var23 = true;
                  }
               }
            } else if (!this.j && this.k == 0) {
               int var222 = this.l + 1;
               this.l = var222;
               if (var222 >= 5) {
                  var23 = true;
               }
            } else {
               var23 = true;
            }

            if (var23) {
               boolean var207 = var20;
               this.setValue85(var207);
               var22 = false;
            }

            if (!var22) {
               this.list.clear();
               boolean var127;
               if (this.j) {
                  Vec3d var209 = this.n;
                  int var249 = this.m;
                  List var270 = this.list;
                  if (this.method1125(var209, var249, var270)) {
                     var127 = true;
                  } else {
                     var127 = false;
                  }
               } else {
                  var127 = false;
               }

               var22 = var127;
            }

            if (var22) {
               int var214 = this.q;
               this.m = var214;
               int var216 = this.e;
               this.p = var216;
               float[] var218 = new float[2];
               float var277 = this.z;
               var218[0] = var277;
               float var279 = this.y;
               var218[1] = var279;
               this.o = var218;
               boolean var220 = this.s;
               this.r = var220;
            } else {
               this.j = false;
               Object var211 = null;
               this.o = (float[])var211;
               this.p = 2147483647;
               this.list.clear();
            }
         }
      }
   }

   private List<Vec3d> getList522() {
      ArrayList var1 = new ArrayList(194);
      ArrayList var12 = var1;
      double[] var13 = ARRAY2;
      int var14 = var13.length;
      int var15 = 0;

      while (true) {
         int var33 = var15;
         int var75 = var14;
         if (var33 >= var75) {
            double var35 = this.doubleVal9;
            double var90 = this.doubleVal12;
            double var37 = var35 - var90;
            double var93 = this.doubleVal;
            double var114 = this.doubleVal10;
            double var95 = var93 - var114;
            double var132 = MathHelper.atan2(var37, var95);

            for (byte var134 = 0; var134 < 16; var134 += 1) {
               int var45 = (var134 + 1) / 2;
               byte var81;
               if (var134 % 2 == 1) {
                  var81 = 1;
               } else {
                  var81 = -1;
               }

               int var16 = var45 * var81;
               double var47 = var132;
               double var106 = var16 * 3.141592653589793 * 2.0 / 16.0;
               double var17 = var47 + var106;
               double[] var19 = ARRAY;
               int var20 = var19.length;
               int var21 = 0;

               while (true) {
                  int var55 = var21;
                  int var82 = var20;
                  if (var55 >= var82) {
                     break;
                  }

                  double[] var56 = var19;
                  int var83 = var21;
                  double var22 = var56[var83];
                  double[] var24 = ARRAY1;
                  int var25 = var24.length;
                  int var26 = 0;

                  while (true) {
                     int var63 = var26;
                     int var84 = var25;
                     if (var63 >= var84) {
                        var21++;
                        break;
                     }

                     double[] var64 = var24;
                     int var85 = var26;
                     double var27 = var64[var85];
                     ArrayList var67 = var12;
                     double var108 = Math.cos(var17);
                     double var6 = var22;
                     double var110 = var108 * var6;
                     double var122 = var27;
                     double var126 = Math.sin(var17);
                     double var10 = var22;
                     double var128 = var126 * var10;
                     Vec3d var86 = new Vec3d(var110, var122, var128);
                     boolean var68 = var67.add(var86);
                     var26++;
                  }
               }
            }

            return var12;
         }

         double[] var70 = var13;
         int var87 = var15;
         double var135 = var70[var87];
         ArrayList var73 = var12;
         double var124 = var135;
         Vec3d var88 = new Vec3d(0.0, var124, 0.0);
         boolean var74 = var73.add(var88);
         var15++;
      }
   }

   private List<Box> method1116(int var1, int var2, int var3) {
      long var10 = BlockPos.asLong(var1, var2, var3);
      Long2ObjectOpenHashMap var21 = this.long2ObjectOpenHashMap;
      long var46 = var10;
      List var12 = (List)var21.get(var46);
      if (var12 != null) {
         return var12;
      }

      BlockPos var26 = new BlockPos(var1, var2, var3);
      BlockPos var13 = var26;
      ClientWorld var28 = MINECRAFTCLIENT.world;
      BlockPos var48 = var13;
      BlockState var29 = var28.getBlockState(var48);
      ClientWorld var50 = MINECRAFTCLIENT.world;
      BlockPos var56 = var13;
      ShapeContext var61 = this.shapeContext;
      VoxelShape var14 = var29.getCollisionShape(var50, var56, var61);
      ArrayList var31 = new ArrayList();
      ArrayList var15 = var31;

      for (Box var17 : var14.getBoundingBoxes()) {
         ArrayList var40 = var15;
         Box var51 = var17;
         double var58 = var1;
         double var64 = var2;
         double var66 = var3;
         Box var52 = var51.offset(var58, var64, var66);
         boolean var41 = var40.add(var52);
      }

      Long2ObjectOpenHashMap var43 = this.long2ObjectOpenHashMap;
      long var53 = var10;
      ArrayList var62 = var15;
      Object var44 = var43.put(var53, var62);
      return var15;
   }

   private boolean method1017(Vec3d var1) {
      Box var14 = this.box;
      double var44 = this.doubleVal10;
      double var63 = var1.x;
      double var46 = var44 + var63;
      double var66 = this.doubleVal11;
      double var71 = var1.y;
      double var68 = var66 + var71;
      double var74 = this.doubleVal12;
      double var78 = var1.z;
      double var76 = var74 + var78;
      Box var8 = var14.offset(var46, var68, var76);
      int var9 = MathHelper.floor(var8.minX);

      while (true) {
         int var20 = var9;
         int var51 = MathHelper.ceil(var8.maxX);
         if (var20 >= var51) {
            return true;
         }

         int var10 = MathHelper.floor(var8.minZ);

         while (true) {
            int var26 = var10;
            int var55 = MathHelper.ceil(var8.maxZ);
            if (var26 >= var55) {
               var9++;
               break;
            }

            int var11 = MathHelper.floor(var8.minY) - 1;

            while (true) {
               int var32 = var11;
               int var60 = MathHelper.ceil(var8.maxY);
               if (var32 >= var60) {
                  var10++;
                  break;
               }

               int var61 = var9;
               int var4 = var11;
               int var70 = var10;

               for (Box var41 : this.method1116(var61, var4, var70)) {
                  Box var62 = var8;
                  if (var41.intersects(var62)) {
                     return false;
                  }
               }

               var11++;
            }
         }
      }
   }

   private boolean method1117(double var1, double var3, double var5) {
      int var20 = MathHelper.floor(var1);
      int var21 = MathHelper.floor(var3);
      int var22 = MathHelper.floor(var5);
      int var23 = var21 - 1;

      while (true) {
         int var35 = var23;
         int var48 = var21;
         if (var35 > var48) {
            return true;
         }

         int var49 = var20;
         int var10 = var23;
         int var11 = var22;
         Iterator var24 = this.method1116(var49, var10, var11).iterator();

         while (var24.hasNext()) {
            if (((Box)var24.next()).intersects(var1, var3, var5, var1, var3, var5)) {
               return false;
            }
         }

         var23++;
      }
   }

   private boolean method1118(Vec3d var1, Vec3d var2) {
      Vec3d var10 = var2.subtract(var1);
      int var30 = MathHelper.ceil(var10.length() / 0.25);
      int var11 = Math.max(1, var30);
      int var12 = 0;

      while (true) {
         int var18 = var12;
         int var31 = var11;
         if (var18 >= var31) {
            return true;
         }

         Vec3d var32 = var10;
         double var37 = var12;
         double var44 = var11;
         double var39 = var37 / var44;
         Vec3d var33 = var32.multiply(var39);
         Vec3d var13 = var1.add(var33);
         double var35 = var13.x;
         double var42 = var13.y;
         double var46 = var13.z;
         if (!this.method1117(var35, var42, var46)) {
            return false;
         }

         var12++;
      }
   }

   private boolean method1119(Vec3d var1) {
      Box var13 = this.box;
      double var43 = var1.x;
      double var60 = var1.y;
      double var63 = var1.z;
      Box var7 = var13.offset(var43, var60, var63);
      int var8 = MathHelper.floor(var7.minX);

      while (true) {
         int var19 = var8;
         int var48 = MathHelper.ceil(var7.maxX);
         if (var19 >= var48) {
            return true;
         }

         int var9 = MathHelper.floor(var7.minZ);

         while (true) {
            int var24 = var9;
            int var52 = MathHelper.ceil(var7.maxZ);
            if (var24 >= var52) {
               var8++;
               break;
            }

            int var10 = MathHelper.floor(var7.minY) - 1;

            while (true) {
               int var30 = var10;
               int var57 = MathHelper.ceil(var7.maxY);
               if (var30 >= var57) {
                  var9++;
                  break;
               }

               int var58 = var8;
               int var4 = var10;
               int var62 = var9;

               for (Box var39 : this.method1116(var58, var4, var62)) {
                  Box var59 = var7;
                  if (var39.intersects(var59)) {
                     return false;
                  }
               }

               var10++;
            }
         }
      }
   }

   private boolean method1120(Vec3d var1, Vec3d var2) {
      int var22 = MathHelper.ceil(var2.length() / 0.5);
      int var9 = Math.max(1, var22);
      int var10 = 1;

      while (true) {
         int var13 = var10;
         int var23 = var9;
         if (var13 > var23) {
            return true;
         }

         double var28 = var10;
         double var32 = var9;
         double var30 = var28 / var32;
         Vec3d var26 = var2.multiply(var30);
         Vec3d var25 = var1.add(var26);
         if (!this.method1119(var25)) {
            return false;
         }

         var10++;
      }
   }

   private boolean method1121(Vec3d var1, int var2) {
      double var41 = this.doubleVal16;
      Vec3d var12 = var1.add(0.0, var41, 0.0);
      Box var17 = this.box3;
      double var29 = this.doubleVal13;
      double var44 = var2;
      double var31 = var29 * var44;
      double var51 = this.doubleVal14;
      double var55 = var2;
      double var53 = var51 * var55;
      Box var13 = var17.offset(var31, 0.0, var53);
      Vec3d var19 = var12;
      Box var33 = var13;
      Vec3d var14 = method1126(var19, var33);
      Vec3d var21 = var12;
      Vec3d var34 = var14;
      double var22 = var21.squaredDistanceTo(var34);
      double var36 = this.doubleVal15;
      double var48 = this.doubleVal15;
      double var38 = var36 * var48;
      boolean var27;
      if (var22 <= var38) {
         Vec3d var35 = var12;
         Vec3d var40 = var14;
         if (this.method1118(var35, var40)) {
            var27 = true;
         } else {
            var27 = false;
         }
      } else {
         var27 = false;
      }

      return var27;
   }

   private boolean method1122(Vec3d var1, Vec3d var2, int var3) {
      for (int var13 = 0; var13 < 6; var13++) {
         Vec3d var25 = var1;
         int var7 = var13;
         int var28 = var3 + var7;
         if (this.method1121(var25, var28)) {
            return true;
         }

         Vec3d var26 = var1;
         Vec3d var29 = var2;
         if (!this.method1120(var26, var29)) {
            return false;
         }

         Vec3d var21 = var1;
         Vec3d var27 = var2;
         var1 = var21.add(var27);
         double var33 = var2.x * 0.91;
         double var36 = var2.y;
         double var42 = this.doubleVal17;
         double var40 = (var36 - var42) * 0.98;
         double var49 = var2.z * 0.91;
         Vec3d var23 = new Vec3d(var33, var40, var49);
         var2 = var23;
      }

      return false;
   }

   private void method1123(Vec3d var1, boolean var2) {
      double var26 = var1.z;
      double var52 = var1.x;
      float var34 = MathHelper.wrapDegrees((float)(MathHelper.atan2(var26, var52) * 57.29577951308232) - 90.0F);
      this.floatVal24 = var34;
      double var38 = -var1.y;
      double var57 = var1.x;
      double var72 = var1.x;
      double var59 = var57 * var72;
      double var75 = var1.z;
      double var83 = var1.z;
      double var77 = var75 * var83;
      double var63 = Math.sqrt(var59 + var77);
      float var44 = (float)(MathHelper.atan2(var38, var63) * 57.29577951308232);
      this.floatVal25 = var44;
      if (var2) {
         float var51 = this.floatVal25;
         float var46 = Math.max(0.0F, var51);
         this.floatVal25 = var46;
      }

      float var11 = this.floatVal25 * 0.017453292F;
      float var12 = this.floatVal24 * 0.017453292F;
      float var13 = MathHelper.cos(var11);
      float var68 = MathHelper.sin(var12);
      float var7 = var13;
      double var70 = var68 * var7;
      double var81 = MathHelper.sin(var11);
      float var86 = MathHelper.cos(var12);
      float var10 = var13;
      double var88 = var86 * var10;
      Vec3d var49 = new Vec3d(var70, var81, var88);
      this.vec3d7 = var49;
   }

   private Vec3d method1019(Vec3d var1) {
      float var11 = this.floatVal25 * 0.017453292F;
      double var12 = Math.cos(var11);
      double var35 = var12;
      double var4 = var12;
      double var14 = var35 * var4;
      double var41 = this.vec3d7.x;
      double var125 = this.vec3d7.x;
      double var43 = var41 * var125;
      double var129 = this.vec3d7.z;
      double var227 = this.vec3d7.z;
      double var131 = var129 * var227;
      double var16 = Math.sqrt(var43 + var131);
      double var50 = var1.x;
      double var134 = var1.x;
      double var52 = var50 * var134;
      double var137 = var1.z;
      double var230 = var1.z;
      double var139 = var137 * var230;
      double var18 = Math.sqrt(var52 + var139);
      double var20 = var1.x;
      double var62 = var1.y;
      double var142 = this.doubleVal17;
      double var276 = var14 * 0.75;
      double var234 = -1.0 + var276;
      double var144 = var142 * var234;
      double var22 = var62 + var144;
      double var24 = var1.z;
      if (var16 > 0.0) {
         if (var22 < 0.0) {
            double var77 = var22 * -0.1;
            double var152 = var14;
            double var26 = var77 * var152;
            double var81 = var20;
            double var156 = this.vec3d7.x;
            double var236 = var26;
            double var158 = var156 * var236;
            double var238 = var16;
            double var160 = var158 / var238;
            var20 = var81 + var160;
            double var85 = var22;
            double var162 = var26;
            var22 = var85 + var162;
            double var89 = var24;
            double var166 = this.vec3d7.z;
            double var240 = var26;
            double var168 = var166 * var240;
            double var242 = var16;
            double var170 = var168 / var242;
            var24 = var89 + var170;
         }

         if (var11 < 0.0F) {
            double var95 = var18;
            double var174 = MathHelper.sin(var11);
            double var286 = var95 * var174 * 0.04;
            double var101 = var20;
            double var180 = this.vec3d7.x;
            double var244 = var286;
            double var182 = var180 * var244;
            double var246 = var16;
            double var184 = var182 / var246;
            var20 = var101 - var184;
            double var105 = var22;
            double var188 = var286 * 3.2;
            var22 = var105 + var188;
            double var109 = var24;
            double var192 = this.vec3d7.z;
            double var250 = var286;
            double var194 = var192 * var250;
            double var252 = var16;
            double var196 = var194 / var252;
            var24 = var109 - var196;
         }

         double var113 = var20;
         double var200 = this.vec3d7.x;
         double var254 = var16;
         double var202 = var200 / var254;
         double var256 = var18;
         double var204 = var202 * var256;
         double var258 = var20;
         double var208 = (var204 - var258) * 0.1;
         var20 = var113 + var208;
         double var117 = var24;
         double var212 = this.vec3d7.z;
         double var262 = var16;
         double var214 = var212 / var262;
         double var264 = var18;
         double var216 = var214 * var264;
         double var266 = var24;
         double var220 = (var216 - var266) * 0.1;
         var24 = var117 + var220;
      }

      double var224 = var20 * 0.99;
      double var274 = var22 * 0.98;
      double var282 = var24 * 0.99;
      return new Vec3d(var224, var274, var282);
   }

   private void method1124(Vec3d var1, int var2) {
      Vec3d var111 = this.vec3d5;
      Vec3d var16 = var1.subtract(var111);
      if (!this.w) {
         double var288 = var16.length();
         Vec3d var109;
         if (var288 < 1.0E-4) {
            var109 = new Vec3d(0.0, -1.0, 0.0);
         } else {
            Vec3d var108 = var16;
            double var230 = var288;
            double var150 = 1.0 / var230;
            var109 = var108.multiply(var150);
         }

         Vec3d var290 = var109;
         Vec3d var21 = var290;
         if (this.v) {
            for (byte var291 = 0; var291 < 2; var291 += 1) {
               Vec3d var128 = var21;
               this.method1123(var128, false);
               Vec3d var130 = this.vec3d6;
               Vec3d var90 = this.method1019(var130);
               double var145;
               if (this.u) {
                  var145 = 1.0;
               } else {
                  var145 = 0.5;
               }

               Vec3d var24 = var90.multiply(var145);
               Vec3d var92 = var24;
               Vec3d var133 = var290;
               Vec3d var194 = var24;
               Vec3d var223 = var290;
               double var195 = var194.dotProduct(var223);
               Vec3d var134 = var133.multiply(var195);
               Vec3d var292 = var92.subtract(var134);
               double var27 = var292.length();
               double var99;
               if (this.u) {
                  var99 = 0.8;
               } else {
                  var99 = 0.85;
               }

               double var31 = var99;
               double var101 = var27;
               double var197 = var31;
               Vec3d var110;
               if (var101 >= var197) {
                  var110 = var292.multiply(-1.0);
               } else {
                  Vec3d var104 = var290;
                  double var224 = var27;
                  double var268 = var27;
                  double var226 = var224 * var268;
                  double var270 = var31;
                  double var282 = var31;
                  double var272 = var270 * var282;
                  double var228 = var226 / var272;
                  double var139 = Math.sqrt(1.0 - var228);
                  Vec3d var105 = var104.multiply(var139);
                  Vec3d var141 = var292;
                  double var246 = var31;
                  double var201 = 1.0 / var246;
                  Vec3d var142 = var141.multiply(var201);
                  var110 = var105.subtract(var142);
               }

               var21 = var110;
            }

            Helper55 var293 = this;
            Vec3d var294 = var21;
            boolean var295 = true;
            var293.method1123(var294, var295);
         } else {
            Helper55 var107 = this;
            Vec3d var147 = var21;
            boolean var203 = true;
            var107.method1123(var147, var203);
         }
      } else {
         double var17;
         double var29;
         Helper55 var75;
         boolean var152;
         double var37 = var16.x;
         double var153 = var16.x;
         double var39 = var37 * var153;
         double var156 = var16.z;
         double var234 = var16.z;
         double var158 = var156 * var234;
         var17 = Math.sqrt(var39 + var158);
         Vec3d var112 = var16;
         this.method1123(var112, true);
         double var47 = this.doubleVal10;
         double var162 = this.doubleVal13;
         double var237 = var2;
         double var164 = var162 * var237;
         double var49 = var47 + var164;
         double var168 = this.vec3d5.x;
         double var19 = var49 - var168;
         double var54 = this.doubleVal12;
         double var171 = this.doubleVal14;
         double var240 = var2;
         double var173 = var171 * var240;
         double var56 = var54 + var173;
         double var177 = this.vec3d5.z;
         double var22 = var56 - var177;
         double var60 = var19;
         double var179 = var19;
         double var62 = var60 * var179;
         double var181 = var22;
         double var242 = var22;
         double var183 = var181 * var242;
         double var25 = Math.sqrt(var62 + var183);
         double var69 = this.doubleVal18;
         double var185 = var25;
         var29 = Math.min(Math.min(var69, var185), 1.0);
         var75 = this;
         label69:
         if (var16.y < 0.0) {
            if (this.doubleVal19 > 0.0) {
               if (this.t) {
                  var152 = true;
                  break label69;
               }

               double var123 = var17;
               double var209 = -var16.y;
               double var248 = this.doubleVal19;
               double var211 = var209 / var248;
               double var250 = var29;
               double var213 = var211 * var250;
               if (var123 <= var213) {
                  var152 = true;
                  break label69;
               }
            }

            var152 = false;
         } else {
            var152 = false;
         }

         var75.t = var152;
         Helper55 var76 = this;
         Vec3d var126;
         double var232;
         if (var17 < 1.0E-4) {
            var232 = 0.0;
         } else {
            double var219 = var16.x;
            double var264 = var17;
            double var221 = var219 / var264;
            double var266 = var29;
            var232 = var221 * var266;
         }

         double var262;
         if (this.t) {
            var262 = -this.doubleVal19;
         } else {
            var262 = -this.doubleVal20;
         }

         double var280;
         if (var17 < 1.0E-4) {
            var280 = 0.0;
         } else {
            double var276 = var16.z;
            double var284 = var17;
            double var278 = var276 / var284;
            double var286 = var29;
            var280 = var278 * var286;
         }

         var126 = new Vec3d(var232, var262, var280);
         var76.vec3d8 = var126;
      }
   }

   private boolean method1125(Vec3d var1, int var2, List<Vec3d> var3) {
      double var13;
      boolean var224;
      label106: {
         Vec3d var140 = this.vec3d;
         this.vec3d5 = var140;
         Vec3d var142 = this.vec3d4;
         this.vec3d6 = var142;
         var13 = this.doubleVal22;
         this.u = false;
         this.f = false;
         this.g = false;
         float var15 = this.floatVal;
         float var16 = this.floatVal23;
         if (this.w) {
            double var148 = this.vec3d6.y;
            double var289 = -this.doubleVal20 - 0.01;
            if (var148 < var289) {
               var224 = true;
               break label106;
            }
         }

         var224 = false;
      }

      this.t = var224;
      int var139;
      if (var1 == null) {
         var139 = 1;
      } else {
         var139 = var2;
      }

      int var17 = var139;
      Vec3d var40;
      if (var1 == null) {
         double var226 = this.doubleVal10;
         double var320 = this.doubleVal11;
         double var353 = this.doubleVal12;
         var40 = new Vec3d(var226, var320, var353);
      } else {
         double var280 = this.doubleVal10;
         double var330 = var1.x;
         double var282 = var280 + var330;
         double var333 = this.doubleVal11;
         double var363 = var1.y;
         double var335 = var333 + var363;
         double var366 = this.doubleVal12;
         double var374 = var1.z;
         double var368 = var366 + var374;
         var40 = new Vec3d(var282, var335, var368);
      }

      Vec3d var18 = var40;
      Vec3d var152 = this.vec3d5;
      if (this.method1121(var152, 0)) {
         double var317 = this.doubleVal10;
         double var351 = this.doubleVal11 + 0.25;
         double var371 = this.doubleVal12;
         Vec3d var212 = new Vec3d(var317, var351, var371);
         this.method1124(var212, 0);
         this.q = 1;
         float var215 = this.floatVal24;
         this.z = var215;
         float var217 = this.floatVal25;
         this.y = var217;
         boolean var219 = this.t;
         this.s = var219;
         this.e = 0;
         double var221 = var13;
         this.h = var221;
         return true;
      }

      for (int var19 = 0; var19 < 80; var19++) {
         int var160 = this.i + 1;
         this.i = var160;
         double var50 = this.doubleVal13;
         double var231 = var19;
         double var20 = var50 * var231;
         double var55 = this.doubleVal14;
         double var234 = var19;
         double var22 = var55 * var234;
         double var237 = this.doubleVal10;
         double var322 = var20;
         double var239 = var237 + var322;
         double var325 = this.doubleVal11;
         double var356 = this.doubleVal12;
         double var11 = var22;
         double var358 = var356 + var11;
         Vec3d var59 = new Vec3d(var239, var325, var358);
         Vec3d var24 = var59;
         Helper55 var60 = this;
         boolean var223;
         if (this.v) {
            Vec3d var164 = this.vec3d5;
            Vec3d var241 = var24;
            double var165 = var164.squaredDistanceTo(var241);
            double var294 = this.doubleVal21;
            double var340 = this.doubleVal21;
            double var296 = var294 * var340;
            if (var165 > var296) {
               var223 = true;
            } else {
               var223 = false;
            }
         } else {
            var223 = false;
         }

         var60.u = var223;
         Vec3d var61 = var18;
         double var168 = var20;
         double var342 = var22;
         Vec3d var25 = var61.add(var168, 0.0, var342);
         if (var17 == 0) {
            double var66 = this.vec3d5.y;
            double var243 = var18.y;
            if (!(var66 < var243)) {
               Vec3d var70 = this.vec3d5;
               Vec3d var170 = var25;
               if (var70.squaredDistanceTo(var170) <= 9.0) {
                  byte var74 = 1;
                  var17 = var74;
               }
            } else {
               byte var378 = 1;
               var17 = var378;
            }
         }

         Helper55 var75 = this;
         Vec3d var172;
         if (var17 == 0) {
            var172 = var25;
         } else {
            var172 = var24.add(0.0, 0.25, 0.0);
         }

         int var247 = var19;
         var75.method1124(var172, var247);
         if (var19 == 0) {
            int var173 = var17;
            this.q = var173;
            float var175 = this.floatVal24;
            this.z = var175;
            float var177 = this.floatVal25;
            this.y = var177;
            boolean var179 = this.t;
            this.s = var179;
         }

         if (this.vec3d6.y > -0.5 && var13 > 1.0) {
            var13 = 1.0;
            this.g = true;
         }

         Vec3d var26 = this.vec3d5;
         Vec3d var27 = this.vec3d6;
         Helper55 var96 = this;
         Vec3d var210;
         if (this.w) {
            var210 = this.vec3d8;
         } else {
            Vec3d var253 = this.vec3d6;
            var210 = this.method1019(var253);
         }

         var96.vec3d6 = var210;
         float var376 = this.floatVal24;
         float var377 = this.floatVal25;
         Vec3d var185 = this.vec3d5;
         Vec3d var255 = this.vec3d6;
         if (!this.method1120(var185, var255)) {
            return false;
         }

         Vec3d var187 = this.vec3d5;
         Vec3d var257 = this.vec3d6;
         Vec3d var188 = var187.add(var257);
         this.vec3d5 = var188;
         if (this.vec3d6.y < 0.0) {
            double var109 = var13;
            double var262 = this.vec3d6.y;
            var13 = var109 - var262;
         }

         if (this.v && !this.u) {
            Vec3d var190 = this.vec3d6;
            Vec3d var266 = this.vec3d7.multiply(0.1);
            Vec3d var191 = var190.add(var266);
            Vec3d var269 = this.vec3d7.multiply(1.5);
            Vec3d var305 = this.vec3d6;
            Vec3d var271 = var269.subtract(var305).multiply(0.5);
            Vec3d var192 = var191.add(var271);
            this.vec3d6 = var192;
         }

         if (var3 != null) {
            Vec3d var194 = this.vec3d5;
            boolean var120 = var3.add(var194);
         }

         Vec3d var196 = this.vec3d5;
         int var273 = var19 + 1;
         if (this.method1121(var196, var273)) {
            int var198 = var19 + 1;
            this.e = var198;
            double var199 = var13;
            double var346 = this.e;
            double var311 = 0.15 * var346;
            double var201 = var199 - var311;
            this.h = var201;
            Vec3d var203 = var26;
            Vec3d var275 = var27;
            int var313 = var19;
            if (!this.method1122(var203, var275, var313)) {
               double var206 = this.h - 10.0;
               this.h = var206;
               this.f = true;
            }

            return true;
         }
      }

      this.e = 2147483647;
      double var157 = var13 - 100.0;
      this.h = var157;
      return true;
   }

   private boolean isFlag87() {
      boolean var8;
      if (!this.g && !this.f && this.e != 2147483647) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   private void setValue85(boolean var1) {
      this.l = 0;
      List var9 = this.getList522();
      boolean var10 = false;
      Vec3d var11 = null;
      int var12 = 0;
      double var13 = 0.0;
      if (var1) {
         Vec3d var88 = this.n;
         int var110 = this.m;
         Object var5 = null;
         if (this.method1125(var88, var110, (List<Vec3d>)var5)) {
            var10 = true;
            var11 = this.n;
            var12 = this.m;
            var13 = this.h + 1.0;
         }
      }

      Object var89 = null;
      Object var128 = null;
      if (this.method1125((Vec3d)var89, 1, (List<Vec3d>)var128)) {
         if (var10) {
            double var42 = this.h;
            double var114 = var13;
            if (var42 > var114) {
               boolean var45 = true;
               var10 = var45;
               Object var46 = null;
               var11 = (Vec3d)var46;
               byte var47 = 1;
               var12 = var47;
               Helper55 var48 = this;
               double var49 = var48.h;
               var13 = var49;
            }
         } else {
            boolean var156 = true;
            var10 = var156;
            Object var157 = null;
            var11 = (Vec3d)var157;
            byte var158 = 1;
            var12 = var158;
            Helper55 var159 = this;
            double var160 = var159.h;
            var13 = var160;
         }
      }

      int var15 = this.k;
      this.k = 0;
      int var16 = 0;

      while (true) {
         int var55 = var16;
         int var92 = var9.size();
         label70:
         if (var55 < var92) {
            label68: {
               if (this.i >= 3000) {
                  int var107 = var15;
                  int var125 = var16;
                  int var108 = var107 + var125;
                  int var127 = var9.size();
                  int var109 = var108 % var127;
                  this.k = var109;
               } else {
                  List var58 = var9;
                  int var94 = var15;
                  int var116 = var16;
                  int var95 = var94 + var116;
                  int var118 = var9.size();
                  int var96 = var95 % var118;
                  Vec3d var17 = (Vec3d)var58.get(var96);
                  Vec3d var97 = var17;
                  if (!this.method1017(var97)) {
                     break label68;
                  }

                  double var130 = this.doubleVal10;
                  double var135 = var17.x;
                  double var132 = var130 + var135;
                  double var138 = this.doubleVal11;
                  double var144 = var17.y;
                  double var140 = var138 + var144;
                  double var147 = this.doubleVal16;
                  double var142 = var140 + var147;
                  double var150 = this.doubleVal12;
                  double var154 = var17.z;
                  double var152 = var150 + var154;
                  Vec3d var98 = new Vec3d(var132, var142, var152);
                  Vec3d var121 = this.box3.getCenter();
                  if (!this.method1118(var98, var121)) {
                     break label68;
                  }

                  Vec3d var99 = var17;
                  Object var134 = null;
                  if (!this.method1125(var99, 0, (List<Vec3d>)var134)) {
                     break label68;
                  }

                  if (var10) {
                     double var69 = this.h;
                     double var123 = var13;
                     if (!(var69 > var123)) {
                        var16++;
                        continue;
                     }

                     boolean var72 = true;
                     var10 = var72;
                     Vec3d var73 = var17;
                     var11 = var73;
                     byte var74 = 0;
                     var12 = var74;
                     Helper55 var75 = this;
                     double var76 = var75.h;
                     var13 = var76;
                     Helper55 var78 = this;
                     boolean var79 = var78.isFlag87();
                     if (!var79) {
                        break label68;
                     }
                  } else {
                     boolean var161 = true;
                     var10 = var161;
                     Vec3d var162 = var17;
                     var11 = var162;
                     byte var163 = 0;
                     var12 = var163;
                     Helper55 var164 = this;
                     double var165 = var164.h;
                     var13 = var165;
                     Helper55 var166 = this;
                     boolean var167 = var166.isFlag87();
                     if (!var167) {
                        break label68;
                     }
                  }
               }

               Helper55 var80 = this;
               boolean var100 = var10;
               var80.j = var100;
               boolean var81 = var10;
               if (!var81) {
                  break;
               }
               break label70;
            }

            var16++;
            continue;
         } else {
            Helper55 var168 = this;
            boolean var172 = var10;
            var168.j = var172;
            boolean var169 = var10;
            if (!var169) {
               break;
            }
         }

         Vec3d var82 = var11;
         Vec3d var102 = this.n;
         if (var82 == var102) {
            int var83 = var12;
            int var104 = this.m;
            if (var83 != var104) {
               Helper55 var84 = this;
               Vec3d var105 = var11;
               var84.n = var105;
               Helper55 var85 = this;
               int var106 = var12;
               var85.m = var106;
            }
         } else {
            Helper55 var170 = this;
            Vec3d var173 = var11;
            var170.n = var173;
            Helper55 var171 = this;
            int var174 = var12;
            var171.m = var174;
         }
         break;
      }
   }

   private static Vec3d method1126(Vec3d var0, Box var1) {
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

   static {
      double[] var4 = new double[]{2.5, 4.5, 7.0, 10.0};
      ARRAY = var4;
      double[] var6 = new double[]{0.5, 2.0, 4.0};
      ARRAY1 = var6;
      double[] var8 = new double[]{5.0, 9.0};
      ARRAY2 = var8;
   }
}
