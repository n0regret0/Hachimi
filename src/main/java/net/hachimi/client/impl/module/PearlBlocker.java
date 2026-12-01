package net.hachimi.client.impl.module;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.model.Data37;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper145;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class PearlBlocker extends BlockPlacer {
   private static PearlBlocker pearlBlockerModule;
   Config<Integer> config2;
   Config<Integer> config6;
   Config<Integer> config7;
   Config<Integer> config8;
   Config<ScreenHotbarEnum> config9;
   Config<Boolean> config10;
   Config<Double> config11;
   Config<Double> config12;
   Config<Double> config13;
   Config<Boolean> config14;
   Config<Double> config15;
   Config<Boolean> z;
   Config<Integer> y;
   Config<Boolean> x;
   Config<Boolean> w;
   private final Map<EnderPearlEntity, BlockPos> v;
   private final Helper98 u;

   public PearlBlocker() {
      super("PearlBlocker", "Block enemy's ender pearl", COMBATMISCEnum.COMBAT);
      Integer var156 = 0;
      Integer var217 = 20;
      Integer var255 = 500;
      NumberConfig var63 = new NumberConfig<>("ExtrapolationTicks", "Accounts for motion when calculating ender pearl positions", var156, var217, var255);
      Config var30 = this.register(var63);
      this.config2 = var30;
      Integer var160 = 0;
      Integer var220 = 4;
      Integer var257 = 20;
      NumberConfig var64 = new NumberConfig<>("MinExtrapolationTicks", "Min motion predict ticks", var160, var220, var257);
      Config var32 = this.register(var64);
      this.config6 = var32;
      Integer var164 = 0;
      Integer var223 = 60;
      Integer var259 = 1000;
      NumberConfig var65 = new NumberConfig<>("Delay", "Delay between placements (ms)", var164, var223, var259);
      Config var34 = this.register(var65);
      this.config7 = var34;
      Integer var168 = 1;
      Integer var226 = 1;
      Integer var261 = 8;
      NumberConfig var66 = new NumberConfig<>("BPT", "in places, number of blocks", var168, var226, var261);
      Config var36 = this.register(var66);
      this.config8 = var36;
      ScreenHotbarEnum var171 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var228 = ScreenHotbarEnum.values();
      EnumConfig var67 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var171, var228);
      Config var38 = this.register(var67);
      this.config9 = var38;
      Boolean var175 = false;
      BooleanConfig var68 = new BooleanConfig("Rotate", "Rotates to block before placing", var175);
      Config var40 = this.register(var68);
      this.config10 = var40;
      Double var180 = 0.0;
      Double var233 = 4.5;
      Double var264 = 6.0;
      NumberConfig var69 = new NumberConfig<>("PearlRange", "Valid ender pearl distance", var180, var233, var264);
      Config var42 = this.register(var69);
      this.config11 = var42;
      Double var185 = 0.0;
      Double var237 = 0.0;
      Double var267 = 6.0;
      NumberConfig var70 = new NumberConfig<>("IgnoreRange", "Ignore ender pearl distance", var185, var237, var267);
      Config var44 = this.register(var70);
      this.config12 = var44;
      Double var190 = 0.0;
      Double var241 = 4.5;
      Double var270 = 6.0;
      NumberConfig var71 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var190, var241, var270);
      Config var46 = this.register(var71);
      this.config13 = var46;
      Boolean var194 = true;
      BooleanConfig var72 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var194);
      Config var48 = this.register(var72);
      this.config14 = var48;
      Double var199 = 0.0;
      Double var246 = 3.0;
      Double var273 = 6.0;
      NumberConfig var73 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var199, var246, var273);
      Config var50 = this.register(var73);
      this.config15 = var50;
      Boolean var203 = false;
      BooleanConfig var74 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var203);
      Config var52 = this.register(var74);
      this.z = var52;
      Integer var207 = 0;
      Integer var250 = 2;
      Integer var275 = 8;
      NumberConfig var75 = new NumberConfig<>("Support", "The maximum number of blocks for helper can place", var207, var250, var275);
      Config var54 = this.register(var75);
      this.y = var54;
      Boolean var211 = true;
      BooleanConfig var76 = new BooleanConfig("Multi", "Allow multiple assignblocks", var211, () -> {
         boolean var6;
         if (this.y.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var56 = this.register(var76);
      this.x = var56;
      Boolean var215 = true;
      BooleanConfig var77 = new BooleanConfig("IgnoreFriends", "Ignore friend's ender pearl", var215);
      Config var58 = this.register(var77);
      this.w = var58;
      HashMap var59 = new HashMap();
      this.v = var59;
      Helper98 var60 = new Helper98();
      this.u = var60;
      pearlBlockerModule = this;
   }

   public static PearlBlocker getPearlBlockerModule1197() {
      return pearlBlockerModule;
   }

   public void execute60() {
      this.v.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.config1.getValue()) {
               if (this.isFlag415()) {
                  return;
               }

               PearlBlocker var36 = this;
               Helper98 var37 = var36.u;
               PearlBlocker var3 = this;
               Config var167 = var3.config7;
               Object var168 = var167.getValue();
               Number var169 = (Number)var168;
               boolean var38 = var37.method1912(var169);
               if (!var38) {
                  return;
               }
            } else {
               PearlBlocker var388 = this;
               Helper98 var389 = var388.u;
               PearlBlocker var385 = this;
               Config var406 = var385.config7;
               Object var407 = var406.getValue();
               Number var408 = (Number)var407;
               boolean var390 = var389.method1912(var408);
               if (!var390) {
                  return;
               }
            }

            boolean var42 = this.v.entrySet().removeIf(var0 -> {
               boolean var5;
               if (!var0.getKey().isAlive()) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               return var5;
            });
            int var9 = 0;
            Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
            Iterator var11 = MINECRAFTCLIENT.world.getEntities().iterator();

            label170:
            while (true) {
               Helper145 var16;
               BlockPos var17;
               Helper126 var18;
               List<Data37> var19;
               int var20;
               EnderPearlEntity var13;
               while (true) {
                  if (!var11.hasNext()) {
                     return;
                  }

                  Entity var12 = (Entity)var11.next();
                  int var56 = var9;
                  int var175 = this.config8.getValue();
                  if (var56 > var175) {
                     return;
                  }

                  if (var12 instanceof EnderPearlEntity var13_cast && var13_cast.getOwner() instanceof PlayerEntity var15) {
                     var13 = var13_cast;
                     PlayerEntity var67 = var15;
                     ClientPlayerEntity var177 = MINECRAFTCLIENT.player;
                     if (var67 != var177) {
                        if (this.w.getValue()) {
                           MsgManager var73 = Managers.msgManager;
                           PlayerEntity var178 = var15;
                           if (var73.method566(var178)) {
                              continue;
                           }

                           EnderPearlEntity var386 = var13;
                           Helper145 var391 = new Helper145(var386);
                           var16 = var391;
                           Object var392 = null;
                           var17 = (BlockPos)var392;
                           Object var393 = null;
                           var18 = (Helper126)var393;
                           List<Data37> var394 = null;
                           var19 = var394;
                           byte var395 = 0;
                           var20 = var395;
                           break;
                        }

                        EnderPearlEntity var4 = var13;
                        Helper145 var75 = new Helper145(var4);
                        var16 = var75;
                        Object var76 = null;
                        var17 = (BlockPos)var76;
                        Object var77 = null;
                        var18 = (Helper126)var77;
                        List<Data37> var78 = null;
                        var19 = var78;
                        byte var79 = 0;
                        var20 = var79;
                        break;
                     }
                  }
               }

               while (true) {
                  label144: {
                     int var80 = var20;
                     int var183 = this.config2.getValue();
                     if (var80 < var183) {
                        HitResult var21 = var16.getHitResult2190();
                        int var83 = var20;
                        int var188 = this.config6.getValue();
                        if (var83 < var188) {
                           if (var21 == null) {
                              break label144;
                           }
                        } else {
                           if (var21 == null) {
                              double var263 = var16.prevX;
                              double var339 = var16.prevY;
                              double var378 = var16.prevZ;
                              Vec3d var122 = new Vec3d(var263, var339, var378);
                              Vec3d var22 = var122;
                              Vec3d var123 = var22;
                              Vec3d var229 = var10;
                              double var124 = var123.distanceTo(var229);
                              double var269 = this.config11.getValue();
                              if (!(var124 > var269)) {
                                 Mutable var23;
                                 Helper126 var24;
                                 label135: {
                                    double var272 = var22.x;
                                    double var342 = var22.y;
                                    double var381 = var22.z;
                                    Mutable var127 = new Mutable(var272, var342, var381);
                                    var23 = var127;
                                    if (var17 != null) {
                                       Vec3d var129 = var10;
                                       Vec3d var231 = var23.toCenterPos();
                                       double var130 = var129.distanceTo(var231);
                                       Vec3d var274 = var10;
                                       Vec3d var302 = var17.toCenterPos();
                                       double var275 = var274.distanceTo(var302);
                                       if (var130 >= var275) {
                                          break label144;
                                       }

                                       Mutable var277 = var23;
                                       BlockPos var278 = var277.toImmutable();
                                       Item var303 = Items.OBSIDIAN;
                                       PearlBlocker var344 = this;
                                       Config var345 = var344.z;
                                       Object var346 = var345.getValue();
                                       Boolean var347 = (Boolean)var346;
                                       boolean var348 = var347;
                                       PearlBlocker var374 = this;
                                       Config var375 = var374.config9;
                                       Object var376 = var375.getValue();
                                       ScreenHotbarEnum var377 = (ScreenHotbarEnum)var376;
                                       Helper126 var133 = new Helper126(var278, var303, var348, var377);
                                       var24 = var133;
                                       Helper126 var134 = var24;
                                       PearlBlocker var232 = this;
                                       Config var233 = var232.config13;
                                       Object var234 = var233.getValue();
                                       Double var235 = (Double)var234;
                                       double var236 = var235;
                                       PearlBlocker var304 = this;
                                       Config var305 = var304.config14;
                                       Object var306 = var305.getValue();
                                       Boolean var307 = (Boolean)var306;
                                       boolean var308 = var307;
                                       boolean var135 = var134.method2067(var236, var308);
                                       if (var135) {
                                          break label135;
                                       }
                                    } else {
                                       Mutable var424 = var23;
                                       BlockPos var425 = var424.toImmutable();
                                       Item var431 = Items.OBSIDIAN;
                                       PearlBlocker var442 = this;
                                       Config var443 = var442.z;
                                       Object var444 = var443.getValue();
                                       Boolean var445 = (Boolean)var444;
                                       boolean var446 = var445;
                                       PearlBlocker var452 = this;
                                       Config var453 = var452.config9;
                                       Object var454 = var453.getValue();
                                       ScreenHotbarEnum var455 = (ScreenHotbarEnum)var454;
                                       Helper126 var400 = new Helper126(var425, var431, var446, var455);
                                       var24 = var400;
                                       Helper126 var401 = var24;
                                       PearlBlocker var419 = this;
                                       Config var420 = var419.config13;
                                       Object var421 = var420.getValue();
                                       Double var422 = (Double)var421;
                                       double var423 = var422;
                                       PearlBlocker var432 = this;
                                       Config var433 = var432.config14;
                                       Object var434 = var433.getValue();
                                       Boolean var435 = (Boolean)var434;
                                       boolean var436 = var435;
                                       boolean var402 = var401.method2067(var423, var436);
                                       if (var402) {
                                          break label135;
                                       }
                                    }

                                    if (var17 == null && var24.flag4 && var24.flag5) {
                                       if (!var24.flag2) {
                                          if (!var24.flag6) {
                                             break label144;
                                          }

                                          Helper126 var149 = var24;
                                          Helper112 var150 = var149.helper112;
                                          boolean var151 = var150.isFlag84();
                                          if (!var151) {
                                             break label144;
                                          }
                                       } else {
                                          Helper126 var403 = var24;
                                          Helper112 var404 = var403.helper112;
                                          boolean var405 = var404.isFlag84();
                                          if (!var405) {
                                             break label144;
                                          }
                                       }

                                       BlockPos var153 = var23.toImmutable();
                                       double var242 = this.config13.getValue();
                                       int var313 = this.y.getValue();
                                       List var25 = Helper144.method2185(var153, var242, var313);
                                       if (!var25.isEmpty() && Helper138.method711(((Data37)var25.getLast()).blockPos())) {
                                          var17 = var23.toImmutable();
                                          var18 = var24;
                                          var19 = var25;
                                       }
                                    }
                                    break label144;
                                 }

                                 var17 = var23.toImmutable();
                                 var18 = var24;
                                 var19 = null;
                              }
                              break label144;
                           }

                           Vec3d var86 = var21.getPos();
                           Vec3d var189 = var10;
                           double var87 = var86.distanceTo(var189);
                           double var248 = this.config12.getValue();
                           if (var87 <= var248) {
                              var17 = null;
                              var18 = null;
                              BlockPos var396 = var17;
                              if (var396 != null) {
                                 break;
                              }
                              continue label170;
                           }
                        }
                     }

                     BlockPos var92 = var17;
                     if (var92 != null) {
                        break;
                     }
                     continue label170;
                  }

                  var20++;
               }

               if (var18 != null) {
                  Map var95 = this.v;
                  EnderPearlEntity var190 = var13;
                  BlockPos var250 = var17;
                  Object var96 = var95.put(var190, var250);
                  this.u.execute1919();
                  if (var19 == null) {
                     Helper126 var100 = var18;
                     boolean var195 = this.config10.getValue();
                     boolean var255 = this.config14.getValue();
                     double var282 = this.config15.getValue();
                     var100.method2073(var195, var255, var282);
                     var9++;
                  } else if (!this.x.getValue()) {
                     BlockPos var259 = ((Data37)var19.getFirst()).blockPos();
                     Item var284 = Items.OBSIDIAN;
                     boolean var317 = this.z.getValue();
                     ScreenHotbarEnum var351 = this.config9.getValue();
                     Helper126 var106 = new Helper126(var259, var284, var317, var351);
                     double var200 = this.config13.getValue();
                     boolean var289 = this.config10.getValue();
                     boolean var322 = this.config14.getValue();
                     double var356 = this.config15.getValue();
                     boolean var107 = var106.method2071(var200, var289, var322, var356);
                     int var108 = ++var9;
                     int var206 = this.config8.getValue();
                     if (var108 > var206) {
                        return;
                     }

                     Helper126 var397 = var18;
                     PearlBlocker var409 = this;
                     Config var410 = var409.config13;
                     Object var411 = var410.getValue();
                     Double var412 = (Double)var411;
                     double var413 = var412;
                     PearlBlocker var426 = this;
                     Config var427 = var426.config10;
                     Object var428 = var427.getValue();
                     Boolean var429 = (Boolean)var428;
                     boolean var430 = var429;
                     PearlBlocker var437 = this;
                     Config var438 = var437.config14;
                     Object var439 = var438.getValue();
                     Boolean var440 = (Boolean)var439;
                     boolean var441 = var440;
                     PearlBlocker var447 = this;
                     Config var448 = var447.config15;
                     Object var449 = var448.getValue();
                     Double var450 = (Double)var449;
                     double var451 = var450;
                     boolean var398 = var397.method2071(var413, var430, var441, var451);
                     int var399 = ++var9;
                     PearlBlocker var414 = this;
                     Config var415 = var414.config8;
                     Object var416 = var415.getValue();
                     Integer var417 = (Integer)var416;
                     int var418 = var417;
                     if (var399 > var418) {
                        break;
                     }
                  } else {
                     for (Data37 var384 : var19) {
                        BlockPos var261 = var384.blockPos();
                        Item var295 = Items.OBSIDIAN;
                        boolean var332 = this.z.getValue();
                        ScreenHotbarEnum var367 = this.config9.getValue();
                        Helper126 var119 = new Helper126(var261, var295, var332, var367);
                        double var222 = this.config13.getValue();
                        boolean var300 = this.config10.getValue();
                        boolean var337 = this.config14.getValue();
                        double var372 = this.config15.getValue();
                        boolean var120 = var119.method2071(var222, var300, var337, var372);
                        int var121 = ++var9;
                        int var228 = this.config8.getValue();
                        if (var121 > var228) {
                           return;
                        }
                     }

                     Helper126 var109 = var18;
                     PearlBlocker var207 = this;
                     Config var208 = var207.config13;
                     Object var209 = var208.getValue();
                     Double var210 = (Double)var209;
                     double var211 = var210;
                     PearlBlocker var290 = this;
                     Config var291 = var290.config10;
                     Object var292 = var291.getValue();
                     Boolean var293 = (Boolean)var292;
                     boolean var294 = var293;
                     PearlBlocker var323 = this;
                     Config var324 = var323.config14;
                     Object var325 = var324.getValue();
                     Boolean var326 = (Boolean)var325;
                     boolean var327 = var326;
                     PearlBlocker var358 = this;
                     Config var359 = var358.config15;
                     Object var360 = var359.getValue();
                     Double var361 = (Double)var360;
                     double var362 = var361;
                     boolean var110 = var109.method2071(var211, var294, var327, var362);
                     int var111 = ++var9;
                     PearlBlocker var213 = this;
                     Config var214 = var213.config8;
                     Object var215 = var214.getValue();
                     Integer var216 = (Integer)var215;
                     int var217 = var216;
                     if (var111 > var217) {
                        break;
                     }
                  }
               }
            }
         }
      }
   }
}
