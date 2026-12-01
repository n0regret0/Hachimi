package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoSpear extends BlockPlacer {
   private static AutoSpear autoSpearModule;
   private final List<PlayerEntity> list;
   private final Helper98 helper98;
   Config<LowestDistanceHighestDistanceEnum3> config2;
   Config<Double> config6;
   Config<Double> config7;
   Config<Double> config8;
   Config<Float> config9;
   Config<Integer> config10;
   Config<Boolean> config11;
   Config<Float> config12;
   Config<Float> config13;
   Config<Boolean> z;
   private Vec3d y;
   private Vec3d x;

   public static AutoSpear getAutoSpearModule1137() {
      return autoSpearModule;
   }

   public AutoSpear() {
      super("AutoSpear", "Follow your enemy", COMBATMISCEnum.COMBAT, 4000);
      ArrayList var25 = new ArrayList();
      this.list = var25;
      Helper98 var26 = new Helper98();
      this.helper98 = var26;
      LowestDistanceHighestDistanceEnum3 var112 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var152 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var49 = new EnumConfig<>("SortPriority", "How to filter targets within range", var112, var152);
      Config var28 = this.register(var49);
      this.config2 = var28;
      Double var117 = 0.0;
      Double var156 = 40.0;
      Double var179 = 300.0;
      NumberConfig var50 = new NumberConfig<>("Range", "The maximum range the entity can be to attack it", var117, var156, var179);
      Config var30 = this.register(var50);
      this.config6 = var30;
      Double var122 = 0.0;
      Double var160 = 2.0;
      Double var182 = 10.0;
      NumberConfig var51 = new NumberConfig<>("PredictTicks", "Lead target ticks ahead", var122, var160, var182);
      Config var32 = this.register(var51);
      this.config7 = var32;
      Double var127 = 0.0;
      Double var164 = 5.0;
      Double var185 = 10.0;
      NumberConfig var52 = new NumberConfig<>("SpearRange", "Spear range", var127, var164, var185);
      Config var34 = this.register(var52);
      this.config8 = var34;
      Float var131 = 0.0F;
      Float var167 = 30.0F;
      Float var187 = 90.0F;
      NumberConfig var53 = new NumberConfig<>("MinPitch", "Min pitch", var131, var167, var187);
      Config var36 = this.register(var53);
      this.config9 = var36;
      Integer var135 = 0;
      Integer var170 = 400;
      Integer var189 = 2000;
      NumberConfig var54 = new NumberConfig<>("PullTime", "Pull time", var135, var170, var189);
      Config var38 = this.register(var54);
      this.config10 = var38;
      Boolean var139 = false;
      BooleanConfig var55 = new BooleanConfig("AntiSpear", "I dont know is this useful", var139);
      Config var40 = this.register(var55);
      this.config11 = var40;
      Float var143 = -10.0F;
      Float var174 = 2.0F;
      Float var191 = 20.0F;
      NumberConfig var56 = new NumberConfig<>("MinHeight", "Min height to avoid", var143, var174, var191);
      Config var42 = this.register(var56);
      this.config12 = var42;
      Float var147 = 0.0F;
      Float var177 = 60.0F;
      Float var193 = 90.0F;
      NumberConfig var57 = new NumberConfig<>("AvoidPitch", "Avoid pitch", var147, var177, var193);
      Config var44 = this.register(var57);
      this.config13 = var44;
      Boolean var151 = false;
      BooleanConfig var58 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var151);
      Config var46 = this.register(var58);
      this.z = var46;
      autoSpearModule = this;
   }

   @Override
   public int method76() {
      return 114514;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            this.list.clear();
            List var49 = this.list;
            Comparator var248 = this.config2.getValue();
            ErrorInHashHelper.method1861(var49, var1x -> {
               ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
               if (var1x.equals(var40)) {
                  return false;
               } else {
                  Entity var42x = MINECRAFTCLIENT.cameraEntity;
                  if (var1x.equals(var42x)) {
                     return false;
                  } else if (!(var1x instanceof PlayerEntity var5)) {
                     return false;
                  } else {
                     if (var5.isDead() || !var5.isAlive()) {
                        return false;
                     }

                     if (var5.isCreative()) {
                        return false;
                     }

                     Vec3d var22x = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var44 = var5.getPos();
                     double var23x = var22x.distanceTo(var44);
                     double var50 = this.config6.getValue();
                     if (var23x > var50) {
                        return false;
                     }

                     if (this.z.getValue()) {
                        if (Helper149.method2227(var5)) {
                           return false;
                        }

                        MsgManager var34x = Managers.msgManager;
                        PlayerEntity var45 = var5;
                        Text var46 = var45.getName();
                        boolean var35x = var34x.method567(var46);
                        if (!var35x) {
                           return true;
                        }
                     } else {
                        MsgManager var52 = Managers.msgManager;
                        PlayerEntity var54 = var5;
                        Text var55 = var54.getName();
                        boolean var53 = var52.method567(var55);
                        if (!var53) {
                           return true;
                        }
                     }

                     return false;
                  }
               }
            }, var248, 1);
            if (!this.list.isEmpty()) {
               for (PlayerEntity var11 : this.list) {
                  label118: {
                     float var12;
                     Vec3d var14;
                     Vec3d var15;
                     label119: {
                        label108: {
                           var12 = this.config9.getValue();
                           double var250 = var11.getX();
                           double var321 = var11.prevX;
                           double var252 = var250 - var321;
                           double var327 = this.config7.getValue();
                           double var254 = var252 * var327;
                           double var330 = var11.getY();
                           double var361 = var11.prevY;
                           double var332 = var330 - var361;
                           double var367 = this.config7.getValue();
                           double var334 = var332 * var367;
                           double var370 = var11.getZ();
                           double var397 = var11.prevZ;
                           double var372 = var370 - var397;
                           double var403 = this.config7.getValue();
                           double var374 = var372 * var403;
                           Vec3d var66 = new Vec3d(var254, var334, var374);
                           Vec3d var13 = var66;
                           Vec3d var68 = var11.getEyePos();
                           Vec3d var211 = var13;
                           var14 = var68.add(var211);
                           Vec3d var71 = var11.getPos();
                           Vec3d var212 = var13;
                           var15 = var71.add(var212);
                           Helper98 var74 = this.helper98;
                           Number var216 = this.config10.getValue();
                           if (var74.method1912(var216)) {
                              if (this.config11.getValue()) {
                                 double var83 = MINECRAFTCLIENT.player.getY();
                                 double var257 = var15.getY();
                                 double var341 = this.config12.getValue().floatValue();
                                 double var259 = var257 + var341;
                                 if (var83 < var259) {
                                    Object var217 = null;
                                    this.x = (Vec3d)var217;
                                    this.helper98.execute1919();
                                    var12 = this.config13.getValue();
                                 } else {
                                    AutoSpear var194 = this;
                                    Object var238 = null;
                                    var194.x = (Vec3d)var238;
                                    AutoSpear var195 = this;
                                    Vec3d var239 = var14;
                                    MinecraftClient var301 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var302 = var301.player;
                                    Vec3d var303 = var302.getEyePos();
                                    boolean var196 = var195.method1118(var239, var303);
                                    if (!var196) {
                                       break label108;
                                    }
                                 }
                              } else {
                                 AutoSpear var415 = this;
                                 Object var419 = null;
                                 var415.x = (Vec3d)var419;
                                 AutoSpear var416 = this;
                                 Vec3d var420 = var14;
                                 MinecraftClient var421 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var422 = var421.player;
                                 Vec3d var423 = var422.getEyePos();
                                 boolean var417 = var416.method1118(var420, var423);
                                 if (!var417) {
                                    break label108;
                                 }
                              }
                           }

                           AutoSpear var94 = this;
                           Vec3d var95 = var94.x;
                           if (var95 != null) {
                              break label118;
                           }
                           break label119;
                        }

                        Vec3d var240 = var14;
                        this.y = var240;
                        if (this.y != null) {
                           float[] var410 = Helper110.method1962(this.y);
                           float var242 = var410[0];
                           float var306 = var410[1];
                           this.method682(var242, var306);
                           Vec3d var204 = var14;
                           Vec3d var245 = MINECRAFTCLIENT.player.getEyePos();
                           double var205 = var204.distanceTo(var245);
                           double var311 = this.config8.getValue();
                           if (!(var205 <= var311)) {
                              return;
                           }

                           this.helper98.execute1919();
                           break;
                        }

                        AutoSpear var412 = this;
                        Vec3d var413 = var412.x;
                        if (var413 != null) {
                           break label118;
                        }
                     }

                     float var16 = Helper110.method1962(var14)[0] - 180.0F;
                     Object var17 = null;
                     float[] var102 = new float[]{-1.0F, 1.0F};
                     float[] var18 = var102;
                     int var19 = var18.length;
                     int var20 = 0;

                     label95:
                     while (true) {
                        int var106 = var20;
                        int var220 = var19;
                        if (var106 >= var220) {
                           AutoSpear var414 = this;
                           Object var418 = var17;
                           var414.x = (Vec3d)var418;
                           break;
                        }

                        float[] var107 = var18;
                        int var221 = var20;
                        float var21 = var107[var221];

                        label92:
                        for (float var22 = var12; var22 <= 90.0F; var22 += 5.0F) {
                           float var23 = 0.0F;

                           while (true) {
                              float[] var114 = new float[]{1.0F, -1.0F};
                              float[] var24 = var114;
                              int var25 = var24.length;
                              int var26 = 0;

                              while (true) {
                                 int var118 = var26;
                                 int var223 = var25;
                                 if (var118 >= var223) {
                                    var23 += 5.0F;
                                    if (!(var23 <= 180.0F)) {
                                       continue label92;
                                    }
                                    break;
                                 }

                                 float[] var119 = var24;
                                 int var224 = var26;
                                 float var27 = var119[var224];
                                 float var121 = var16;
                                 float var225 = var23;
                                 float var265 = var27;
                                 float var226 = var225 * var265;
                                 float var28 = var121 + var226;
                                 float var123 = var22;
                                 float var227 = var21;
                                 float var29 = var123 * var227;
                                 double var30 = Math.toRadians(var28);
                                 double var32 = Math.toRadians(var29);
                                 double var139 = -Math.sin(var30);
                                 double var268 = Math.cos(var32);
                                 float var34 = (float)(var139 * var268);
                                 float var35 = (float)(-Math.sin(var32));
                                 double var155 = -Math.cos(var30);
                                 double var272 = Math.cos(var32);
                                 float var36 = (float)(var155 * var272);
                                 double var161 = var14.x;
                                 double var276 = var34 * 15.0F;
                                 double var37 = var161 + var276;
                                 double var166 = var14.z;
                                 double var280 = var36 * 15.0F;
                                 double var39 = var166 + var280;
                                 double var284 = var37 + 0.3;
                                 double var346 = var14.y;
                                 double var378 = var35 * 15.0F;
                                 double var350 = var346 + var378 + 1.0;
                                 double var384 = var39 + 0.3;
                                 Vec3d var170 = new Vec3d(var284, var350, var384);
                                 Vec3d var41 = var170;
                                 double var288 = var37 - 0.3;
                                 double var355 = var15.y;
                                 double var388 = var35 * 15.0F;
                                 double var359 = var355 + var388 + 1.0;
                                 double var394 = var39 - 0.3;
                                 Vec3d var171 = new Vec3d(var288, var359, var394);
                                 Vec3d var42 = var171;
                                 Vec3d var228 = var41;
                                 Vec3d var292 = MINECRAFTCLIENT.player.getEyePos();
                                 if (!this.method1118(var228, var292)) {
                                    Vec3d var229 = var42;
                                    Vec3d var295 = MINECRAFTCLIENT.player.getPos();
                                    if (this.method1118(var229, var295)) {
                                       var26++;
                                       continue;
                                    }

                                    Vec3d var230 = var41;
                                    Vec3d var296 = var14;
                                    if (!this.method1118(var230, var296)) {
                                       Vec3d var231 = var42;
                                       Vec3d var297 = var15;
                                       if (!this.method1118(var231, var297)) {
                                          var17 = var41;
                                          AutoSpear var181 = this;
                                          Vec3d var232 = (Vec3d)var17;
                                          var181.x = var232;
                                          break label95;
                                       }
                                    }
                                 }

                                 var26++;
                              }
                           }
                        }

                        var20++;
                     }
                  }

                  if (this.x != null) {
                     float[] var409 = Helper110.method1962(this.x);
                     float var234 = var409[0];
                     float var300 = var409[1];
                     this.method682(var234, var300);
                     break;
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientEvent(ClientEvent var1) {
      if (this.y != null) {
         Helper6 var21 = var1.helper6;
         double var32 = this.y.x - 0.25;
         double var49 = this.y.y - 0.25;
         double var66 = this.y.z - 0.25;
         double var82 = this.y.x + 0.25;
         double var96 = this.y.y + 0.25;
         double var110 = this.y.z + 0.25;
         Box var3 = new Box(var32, var49, var66, var82, var96, var110);
         Color var27 = new Color(255, 0, 0, 150);
         Color var34 = Color.RED;
         LinesSidesEnum var42 = LinesSidesEnum.Sides;
         var21.method121(var3, var27, var34, var42);
      }

      if (this.x != null) {
         Helper6 var25 = var1.helper6;
         double var39 = this.x.x - 0.25;
         double var58 = this.x.y - 0.25;
         double var75 = this.x.z - 0.25;
         double var90 = this.x.x + 0.25;
         double var104 = this.x.y + 0.25;
         double var118 = this.x.z + 0.25;
         Box var26 = new Box(var39, var58, var75, var90, var104, var118);
         Color var28 = new Color(0, 255, 0, 150);
         Color var41 = Color.RED;
         LinesSidesEnum var44 = LinesSidesEnum.Sides;
         var25.method121(var26, var28, var41, var44);
      }
   }

   public boolean method1118(Vec3d var1, Vec3d var2) {
      ClientWorld var10 = MINECRAFTCLIENT.world;
      ShapeType var7 = ShapeType.COLLIDER;
      FluidHandling var8 = FluidHandling.NONE;
      ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
      RaycastContext var4 = new RaycastContext(var1, var2, var7, var8, var15);
      Type var12 = var10.raycast(var4).getType();
      Type var14 = Type.BLOCK;
      boolean var13;
      if (var12 == var14) {
         var13 = true;
      } else {
         var13 = false;
      }

      return var13;
   }

   public static boolean isFlag764() {
      boolean var6;
      if (autoSpearModule != null && autoSpearModule.isFlag84() && !autoSpearModule.list.isEmpty()) {
         var6 = true;
      } else {
         var6 = false;
      }

      return var6;
   }

   public Vec3d getVec3d349() {
      return this.y;
   }

   public Vec3d getVec3d374() {
      return this.x;
   }
}
