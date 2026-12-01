package net.hachimi.client.impl.module;

import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Predicate;
import net.hachimi.client.api.WasShotInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.CLOSESTANGLEDISTANCEEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.CONTROLVANILLAEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper55;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class AutoMace extends BlockPlacer {
   private static AutoMace autoMaceModule;
   private static final int INTVAL = 0;
   private static final int INTVAL1 = 1;
   public final Config<CLOSESTANGLEDISTANCEEnum> config2;
   public final Config<Float> config6;
   public final Config<Float> config7;
   public final Config<Float> config8;
   public final Config<Float> config9;
   public final Config<Float> config10;
   public final Config<Float> config11;
   public final Config<Float> config12;
   public final Config<Boolean> config13;
   public final Config<Float> z;
   public final Config<Float> y;
   public final Config<Boolean> x;
   public final Config<Boolean> w;
   public final Config<Boolean> v;
   public final Config<ScreenHotbarEnum> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<Boolean> r;
   private final Helper55 q;
   private final Helper98 p;
   private final Helper98 o;
   private final Helper98 n;
   private final Helper98 m;
   private final Helper98 l;
   private float k;
   private int j;
   private boolean i;
   private boolean h;
   private Entity g;

   public static AutoMace getAutoMaceModule1109() {
      return autoMaceModule;
   }

   public AutoMace() {
      super("AutoMace", "Dive at your enemy with an elytra and smash them with a mace", COMBATMISCEnum.COMBAT, 2000);
      Helper55 var38 = new Helper55();
      this.q = var38;
      Helper98 var39 = new Helper98();
      this.p = var39;
      Helper98 var40 = new Helper98();
      this.o = var40;
      Helper98 var41 = new Helper98();
      this.n = var41;
      Helper98 var42 = new Helper98();
      this.m = var42;
      Helper98 var43 = new Helper98();
      this.l = var43;
      this.j = 0;
      this.i = false;
      autoMaceModule = this;
      CLOSESTANGLEDISTANCEEnum var195 = CLOSESTANGLEDISTANCEEnum.CLOSEST_ANGLE;
      CLOSESTANGLEDISTANCEEnum[] var263 = CLOSESTANGLEDISTANCEEnum.values();
      EnumConfig var84 = new EnumConfig<>("SortPriority", "How to filter targets within range", var195, var263);
      Config var47 = this.register(var84);
      this.config2 = var47;
      Float var199 = 0.0F;
      Float var266 = 100.0F;
      Float var300 = 300.0F;
      NumberConfig var85 = new NumberConfig<>("Range", "The maximum distance a target can be from you", var199, var266, var300);
      Config var49 = this.register(var85);
      this.config6 = var49;
      Float var203 = 0.0F;
      Float var269 = 2.0F;
      Float var302 = 10.0F;
      NumberConfig var86 = new NumberConfig<>("PredictTicks", "Lead target ticks ahead", var203, var269, var302);
      Config var51 = this.register(var86);
      this.config7 = var51;
      Float var207 = 3.0F;
      Float var272 = 25.0F;
      Float var304 = 100.0F;
      NumberConfig var87 = new NumberConfig<>("DiveHeight", "How far above the target to climb before diving", var207, var272, var304);
      Config var53 = this.register(var87);
      this.config8 = var53;
      Float var211 = 10.0F;
      Float var275 = 45.0F;
      Float var306 = 80.0F;
      NumberConfig var88 = new NumberConfig<>("ClimbPitch", "Upward pitch used while climbing", var211, var275, var306);
      Config var55 = this.register(var88);
      this.config9 = var55;
      Float var215 = 1.0F;
      Float var278 = 3.0F;
      Float var308 = 6.0F;
      NumberConfig var89 = new NumberConfig<>("AttackRange", "Distance to the target's hitbox to strike", var215, var278, var308);
      Config var57 = this.register(var89);
      this.config10 = var57;
      Float var219 = 0.0F;
      Float var281 = 2.0F;
      Float var310 = 30.0F;
      NumberConfig var90 = new NumberConfig<>("MinFall", "Fall distance needed before striking (smash bonus needs > 1.5)", var219, var281, var310);
      Config var59 = this.register(var90);
      this.config11 = var59;
      Float var223 = 0.0F;
      Float var284 = 800.0F;
      Float var312 = 3000.0F;
      NumberConfig var91 = new NumberConfig<>("AttackDelay", "Milliseconds between strikes", var223, var284, var312);
      Config var61 = this.register(var91);
      this.config12 = var61;
      Boolean var227 = true;
      BooleanConfig var92 = new BooleanConfig("AutoRocket", "Fire firework rockets while climbing", var227);
      Config var63 = this.register(var92);
      this.config13 = var63;
      Float var231 = 0.0F;
      Float var288 = 700.0F;
      Float var314 = 3000.0F;
      NumberConfig var93 = new NumberConfig<>("RocketDelay", "Minimum milliseconds between rockets", var231, var288, var314);
      Config var65 = this.register(var93);
      this.z = var65;
      Float var235 = 0.0F;
      Float var291 = 1.2F;
      Float var316 = 4.0F;
      NumberConfig var94 = new NumberConfig<>("MinSpeed", "Fire a rocket when your speed drops below this", var235, var291, var316);
      Config var67 = this.register(var94);
      this.y = var67;
      Boolean var239 = true;
      BooleanConfig var95 = new BooleanConfig("KeepMacing", "Keep attacking after every hit (off = stop after one hit until toggle)", var239);
      Config var69 = this.register(var95);
      this.x = var69;
      Boolean var243 = false;
      BooleanConfig var96 = new BooleanConfig("AutoEquip", "Equip your elytra when a target is locked", var243);
      Config var71 = this.register(var96);
      this.w = var71;
      Boolean var247 = false;
      BooleanConfig var97 = new BooleanConfig("AutoGlide", "Jump and start gliding when a target is locked", var247);
      Config var73 = this.register(var97);
      this.v = var73;
      ScreenHotbarEnum var250 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var296 = ScreenHotbarEnum.values();
      EnumConfig var98 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var250, var296);
      Config var75 = this.register(var98);
      this.u = var75;
      Boolean var254 = false;
      BooleanConfig var99 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var254);
      Config var77 = this.register(var99);
      this.t = var77;
      Boolean var258 = false;
      BooleanConfig var100 = new BooleanConfig("Friend", "Also target your friends", var258);
      Config var79 = this.register(var100);
      this.s = var79;
      Boolean var262 = true;
      BooleanConfig var101 = new BooleanConfig("Smart", "Use physics trajectory planner (StrikePlanner)", var262);
      Config var81 = this.register(var101);
      this.r = var81;
   }

   @Override
   protected void execute54() {
      this.j = 0;
      this.i = false;
   }

   @Override
   protected void onDisable() {
      this.j = 0;
      this.i = false;
      this.q.execute51();
      Object var8 = null;
      this.g = (Entity)var8;
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      Object var3 = null;
      this.g = (Entity)var3;
      this.q.execute51();
   }

   @EventListener(priority = 100)
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.i) {
               double var186 = MINECRAFTCLIENT.player.prevY;
               double var272 = MINECRAFTCLIENT.player.getY();
               float var192 = (float)Math.abs(var186 - var272);
               this.k = var192;
               if (isFlag769()) {
                  this.l.execute1919();
               }

               this.execute61();
               if (this.g == null) {
                  this.j = 0;
               } else {
                  Vec3d var14;
                  Vec3d var15;
                  Vec3d var16;
                  label90: {
                     double var17;
                     label89: {
                        double var11 = this.config7.getValue().floatValue();
                        double var234 = this.g.getX();
                        double var284 = this.g.prevX;
                        double var236 = var234 - var284;
                        double var286 = var11;
                        double var238 = var236 * var286;
                        double var290 = this.g.getY();
                        double var306 = this.g.prevY;
                        double var292 = var290 - var306;
                        double var308 = var11;
                        double var294 = var292 * var308;
                        double var312 = this.g.getZ();
                        double var320 = this.g.prevZ;
                        double var314 = var312 - var320;
                        double var322 = var11;
                        double var316 = var314 * var322;
                        Vec3d var48 = new Vec3d(var238, var294, var316);
                        Vec3d var13 = var48;
                        Vec3d var51 = this.g.getPos();
                        Vec3d var193 = var13;
                        var14 = var51.add(var193);
                        Vec3d var53 = var14;
                        double var279 = this.g.getHeight() * 0.5;
                        var15 = var53.add(0.0, var279, 0.0);
                        var16 = MINECRAFTCLIENT.player.getPos();
                        double var19;
                        if (!MINECRAFTCLIENT.player.isFallFlying()) {
                           if (!isFlag769()) {
                              this.j = 0;
                              Vec3d var231 = var14;
                              this.setValue362(var231);
                              return;
                           }

                           Vec3d var62 = var16;
                           double var63 = var62.y;
                           Vec3d var240 = var14;
                           double var241 = var240.y;
                           double var65 = var63 - var241;
                           var17 = var65;
                           AutoMace var67 = this;
                           Config var68 = var67.config8;
                           Object var69 = var68.getValue();
                           Float var70 = (Float)var69;
                           float var71 = var70;
                           double var72 = var71;
                           var19 = var72;
                           AutoMace var74 = this;
                           int var75 = var74.j;
                           if (var75 != 0) {
                              break label89;
                           }
                        } else {
                           Vec3d var326 = var16;
                           double var327 = var326.y;
                           Vec3d var339 = var14;
                           double var340 = var339.y;
                           double var328 = var327 - var340;
                           var17 = var328;
                           AutoMace var329 = this;
                           Config var330 = var329.config8;
                           Object var331 = var330.getValue();
                           Float var332 = (Float)var331;
                           float var333 = var332;
                           double var334 = var333;
                           var19 = var334;
                           AutoMace var335 = this;
                           int var336 = var335.j;
                           if (var336 != 0) {
                              break label89;
                           }
                        }

                        double var76 = var17;
                        double var243 = var19;
                        if (var76 >= var243) {
                           this.j = 1;
                           break label90;
                        }
                     }

                     if (this.j == 1) {
                        if (!(var17 < -2.0)) {
                           if (MINECRAFTCLIENT.player.isOnGround()) {
                              AutoMace var181 = this;
                              byte var229 = 0;
                              var181.j = var229;
                           }
                        } else {
                           AutoMace var337 = this;
                           byte var338 = 0;
                           var337.j = var338;
                        }
                     }
                  }

                  if (this.j == 0) {
                     double var129 = var14.x;
                     double var253 = var16.x;
                     double var324 = var129 - var253;
                     double var134 = var14.z;
                     double var256 = var16.z;
                     double var138 = var134 - var256;
                     double var258 = var324;
                     float var25 = (float)(Math.toDegrees(Math.atan2(var138, var258)) - 90.0);
                     float var26 = this.config9.getValue();
                     Manager8 var152 = Managers.manager8;
                     float var298 = var25;
                     float var304 = var26;
                     Helper40 var220 = new Helper40(2000, var298, var304);
                     var152.setValue681(var220);
                     if (this.config13.getValue()) {
                        double var163 = MINECRAFTCLIENT.player.getVelocity().horizontalLength();
                        double var267 = this.y.getValue().floatValue();
                        if (var163 < var267) {
                           Helper98 var167 = this.p;
                           Long var227 = this.z.getValue().longValue();
                           if (var167.method1912(var227) && this.isFlag764()) {
                              this.p.execute1919();
                           }
                        }
                     }
                  } else {
                     Vec3d var84 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var197 = var15;
                     float[] var21 = Helper110.method1954(var84, var197);
                     if (this.r.getValue()) {
                        Entity var199 = this.g;
                        this.setValue983(var199);
                        if (this.q.isFlag84()) {
                           float[] var22 = this.q.method1110();
                           if (var22 != null) {
                              var21 = var22;
                           }
                        }
                     }

                     Manager8 var100 = Managers.manager8;
                     float var297 = var21[0];
                     float var303 = var21[1];
                     Helper40 var200 = new Helper40(2000, var297, var303);
                     var100.setValue681(var200);
                     Vec3d var103 = MINECRAFTCLIENT.player.getEyePos();
                     Box var203 = this.g.getBoundingBox();
                     double var106 = method1111(var103, var203);
                     double var250 = this.config10.getValue().floatValue();
                     if (var106 <= var250) {
                        float var111 = MINECRAFTCLIENT.player.fallDistance;
                        float var208 = this.config11.getValue();
                        if (var111 > var208) {
                           Helper98 var114 = this.o;
                           Long var215 = this.config12.getValue().longValue();
                           if (var114.method1912(var215)) {
                              Entity var217 = this.g;
                              if (this.method576(var217)) {
                                 this.o.execute1919();
                                 this.j = 0;
                                 if (!this.x.getValue()) {
                                    this.i = true;
                                    this.execute53();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void setValue362(Vec3d var1) {
      if (MINECRAFTCLIENT.player != null) {
         boolean var8 = this.w.getValue();
         boolean var9 = this.v.getValue();
         if (!var8) {
            if (!var9) {
               return;
            }

            MinecraftClient var32 = MINECRAFTCLIENT;
            ClientPlayerEntity var33 = var32.player;
            boolean var34 = var33.isTouchingWater();
            if (var34) {
               return;
            }
         } else {
            MinecraftClient var129 = MINECRAFTCLIENT;
            ClientPlayerEntity var130 = var129.player;
            boolean var131 = var130.isTouchingWater();
            if (var131) {
               return;
            }
         }

         if (!MINECRAFTCLIENT.player.isInLava()) {
            ClientPlayerEntity var39 = MINECRAFTCLIENT.player;
            EquipmentSlot var3 = EquipmentSlot.CHEST;
            ItemStack var10 = var39.getEquippedStack(var3);
            ItemStack var41 = var10;
            Item var102 = Items.ELYTRA;
            boolean var45;
            if (var41.isOf(var102)) {
               int var44 = var10.getDamage();
               int var105 = var10.getMaxDamage() - 1;
               if (var44 < var105) {
                  var45 = true;
               } else {
                  var45 = false;
               }
            } else {
               var45 = false;
            }

            if (!var45) {
               if (var8) {
                  Helper98 var49 = this.n;
                  Long var108 = 500L;
                  if (var49.method1912(var108)) {
                     this.n.execute1919();
                     this.execute60();
                  }
               }
            } else if (var9) {
               Vec3d var12 = MINECRAFTCLIENT.player.getPos();
               double var59 = var1.x;
               double var115 = var12.x;
               double var13 = var59 - var115;
               double var64 = var1.z;
               double var118 = var12.z;
               double var68 = var64 - var118;
               double var120 = var13;
               float var17 = (float)(Math.toDegrees(Math.atan2(var68, var120)) - 90.0);
               float var18 = this.config9.getValue();
               Manager8 var82 = Managers.manager8;
               float var6 = var17;
               float var7 = var18;
               Helper40 var109 = new Helper40(2000, var6, var7);
               var82.setValue681(var109);
               if (MINECRAFTCLIENT.player.isOnGround()) {
                  MINECRAFTCLIENT.player.jump();
               } else if (MINECRAFTCLIENT.player.getVelocity().y < 0.0) {
                  Helper98 var93 = this.m;
                  Long var112 = 200L;
                  if (var93.method1912(var112)) {
                     this.m.execute1919();
                     SingleplayerManager var97 = Managers.singleplayerManager;
                     ClientPlayerEntity var127 = MINECRAFTCLIENT.player;
                     Mode var128 = Mode.START_FALL_FLYING;
                     ClientCommandC2SPacket var113 = new ClientCommandC2SPacket(var127, var128);
                     var97.setValue612(var113);
                     MINECRAFTCLIENT.player.startFallFlying();
                  }
               }
            }
         }
      }
   }

   private void execute60() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            int var7 = -1;
            int var8 = 0;

            while (true) {
               if (var8 < 36) {
                  PlayerInventory var18 = MINECRAFTCLIENT.player.getInventory();
                  int var39 = var8;
                  ItemStack var9 = var18.getStack(var39);
                  ItemStack var20 = var9;
                  Item var40 = Items.ELYTRA;
                  if (!var20.isOf(var40)) {
                     var8++;
                     continue;
                  }

                  int var23 = var9.getDamage();
                  int var43 = var9.getMaxDamage() - 1;
                  if (var23 >= var43) {
                     var8++;
                     continue;
                  }

                  var7 = var8;
                  int var25 = var7;
                  byte var44 = -1;
                  if (var25 == var44) {
                     break;
                  }
               } else {
                  int var68 = var7;
                  byte var69 = -1;
                  if (var68 == var69) {
                     break;
                  }
               }

               int var67 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
               if (var7 < 9) {
                  ClientPlayerInteractionManager var32 = MINECRAFTCLIENT.interactionManager;
                  int var46 = var67;
                  int var4 = var7;
                  SlotActionType var5 = SlotActionType.SWAP;
                  ClientPlayerEntity var60 = MINECRAFTCLIENT.player;
                  var32.clickSlot(var46, 6, var4, var5, var60);
               } else {
                  ClientPlayerInteractionManager var34 = MINECRAFTCLIENT.interactionManager;
                  int var47 = var67;
                  int var51 = var7;
                  SlotActionType var57 = SlotActionType.SWAP;
                  ClientPlayerEntity var62 = MINECRAFTCLIENT.player;
                  var34.clickSlot(var47, var51, 8, var57, var62);
                  ClientPlayerInteractionManager var36 = MINECRAFTCLIENT.interactionManager;
                  int var48 = var67;
                  SlotActionType var58 = SlotActionType.SWAP;
                  ClientPlayerEntity var64 = MINECRAFTCLIENT.player;
                  var36.clickSlot(var48, 6, 8, var58, var64);
                  ClientPlayerInteractionManager var38 = MINECRAFTCLIENT.interactionManager;
                  int var49 = var67;
                  int var53 = var7;
                  SlotActionType var59 = SlotActionType.SWAP;
                  ClientPlayerEntity var66 = MINECRAFTCLIENT.player;
                  var38.clickSlot(var49, var53, 8, var59, var66);
               }

               return;
            }
         }
      }
   }

   private boolean method576(Entity var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager == null) {
            return false;
         }

         ItemStack var13 = MINECRAFTCLIENT.player.getMainHandStack();
         Item var3 = Items.MACE;
         boolean var5 = var13.isOf(var3);
         int var6 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         if (!var5) {
            int var7 = method747(var0 -> {
               Item var2 = Items.MACE;
               return var0.isOf(var2);
            });
            if (var7 == -1) {
               int var45 = method1112(var0 -> {
                  Item var2 = Items.MACE;
                  return var0.isOf(var2);
               });
               if (var45 == -1) {
                  return false;
               }

               int var34 = var45;
               int var44 = var6;
               method203(var34, var44);
            } else {
               Manager6 var23 = Managers.manager6;
               int var38 = var7;
               var23.setValue624(var38);
            }
         }

         ClientPlayerInteractionManager var25 = MINECRAFTCLIENT.interactionManager;
         ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
         var25.attackEntity(var40, var1);
         ClientPlayerEntity var27 = MINECRAFTCLIENT.player;
         Hand var41 = Hand.MAIN_HAND;
         var27.swingHand(var41);
         if (!var5) {
            Manager6 var29 = Managers.manager6;
            int var42 = var6;
            var29.setValue624(var42);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean isFlag764() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager == null) {
            return false;
         }

         int var4 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         int var5 = method747(var0 -> {
            Item var2 = Items.FIREWORK_ROCKET;
            return var0.isOf(var2);
         });
         if (var5 == -1) {
            var5 = method1112(var0 -> {
               Item var2 = Items.FIREWORK_ROCKET;
               return var0.isOf(var2);
            });
         }

         if (var5 == -1) {
            return false;
         }

         int var19 = var5;
         int var30 = var4;
         method203(var19, var30);
         ClientPlayerInteractionManager var21 = MINECRAFTCLIENT.interactionManager;
         ClientPlayerEntity var32 = MINECRAFTCLIENT.player;
         Hand var3 = Hand.MAIN_HAND;
         ActionResult var22 = var21.interactItem(var32, var3);
         ClientPlayerEntity var24 = MINECRAFTCLIENT.player;
         Hand var33 = Hand.MAIN_HAND;
         var24.swingHand(var33);
         int var25 = var5;
         int var34 = var4;
         method633(var25, var34);
         return true;
      } else {
         return false;
      }
   }

   private boolean method936(Entity var1) {
      ClientPlayerEntity var49 = MINECRAFTCLIENT.player;
      if (var1 == var49) {
         return false;
      } else {
         Entity var51 = MINECRAFTCLIENT.cameraEntity;
         if (var1 == var51) {
            return false;
         } else if (!(var1 instanceof PlayerEntity var5)) {
            return false;
         } else {
            if (!var5.isAlive() || var5.isDead() || var5.isCreative()) {
               return false;
            }

            if (var5.isSpectator()) {
               return false;
            }

            if (MINECRAFTCLIENT.player == null) {
               return false;
            }

            Vec3d var23 = MINECRAFTCLIENT.player.getEyePos();
            Vec3d var53 = var5.getPos();
            double var24 = var23.distanceTo(var53);
            double var61 = this.config6.getValue().floatValue();
            if (var24 > var61) {
               return false;
            }

            if (this.t.getValue()) {
               if (!method917(var5)) {
                  return false;
               }

               AutoMace var36 = this;
               Config var37 = var36.s;
               Object var38 = var37.getValue();
               Boolean var39 = (Boolean)var38;
               boolean var40 = var39;
               if (var40) {
                  return true;
               }
            } else {
               AutoMace var63 = this;
               Config var64 = var63.s;
               Object var65 = var64.getValue();
               Boolean var66 = (Boolean)var65;
               boolean var67 = var66;
               if (var67) {
                  return true;
               }
            }

            MsgManager var41 = Managers.msgManager;
            String var56 = var5.getName().getString();
            return !var41.method56(var56);
         }
      }
   }

   private void execute61() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            AutoMace var38 = this;
            Object var39 = null;
            var38.g = (Entity)var39;
         } else {
            Comparator var4 = this.config2.getValue().comparator;
            Entity var5 = null;

            for (Entity var7 : MINECRAFTCLIENT.world.getEntities()) {
               Entity var34 = var7;
               if (this.method936(var34)) {
                  if (var5 != null) {
                     Comparator var30 = var4;
                     Entity var35 = var7;
                     Entity var3 = var5;
                     if (var30.compare(var35, var3) < 0) {
                        Entity var32 = var7;
                        var5 = var32;
                     }
                  } else {
                     Entity var37 = var7;
                     var5 = var37;
                  }
               }
            }

            Entity var2 = var5;
            this.g = var2;
         }
      } else {
         AutoMace var33 = this;
         Object var36 = null;
         var33.g = (Entity)var36;
      }
   }

   private void setValue983(Entity var1) {
      ElytraFly var11;
      boolean var27;
      label55: {
         label54: {
            if (!isFlag769()) {
               if (!isFlag768()) {
                  this.q.execute51();
                  return;
               }

               ElytraFly var20 = ElytraFly.getElytraFlyModule1374();
               var11 = var20;
               ElytraFly var21 = var11;
               if (var21 == null) {
                  break label54;
               }
            } else {
               ElytraFly var74 = ElytraFly.getElytraFlyModule1374();
               var11 = var74;
               ElytraFly var75 = var11;
               if (var75 == null) {
                  break label54;
               }
            }

            if (var11.isFlag84()) {
               Object var26 = var11.config2.getValue();
               CONTROLVANILLAEnum var3 = CONTROLVANILLAEnum.CONTROL;
               if (var26 == var3) {
                  var27 = true;
               } else {
                  var27 = false;
               }
               break label55;
            }
         }

         var27 = false;
      }

      double var13;
      double var47;
      label44: {
         label58: {
            boolean var12 = var27;
            var13 = this.config10.getValue().floatValue();
            if (var12) {
               if (var11 != null) {
                  Helper55 var50 = this.q;
                  double var55 = var13;
                  double var66 = var11.config6.getValue().floatValue();
                  double var69 = var11.method137();
                  double var72 = var11.method363();
                  var50.method1114(var1, var55, var66, var69, var72);
                  return;
               }

               boolean var37 = isFlag770();
               if (!var37) {
                  break label58;
               }
            } else {
               boolean var76 = isFlag770();
               if (!var76) {
                  break label58;
               }
            }

            Entity var40;
            if (var1.hasVehicle()) {
               var40 = var1.getVehicle();
            } else {
               var40 = var1;
            }

            if (method648(var40) <= 60.0) {
               var47 = 10.0;
            } else {
               var47 = 0.0;
            }
            break label44;
         }

         var47 = 1.0 / 0.0;
      }

      double var15 = var47;
      Helper55 var45 = this.q;
      double var53 = var13;
      boolean var60 = this.config13.getValue();
      double var7 = var15;
      var45.method1113(var1, var53, var60, var7);
   }

   public boolean isFlag765() {
      if (this.g != null) {
         if (!this.h) {
            return false;
         }

         Helper98 var8 = this.l;
         Long var11 = 100L;
         if (!var8.method1912(var11)) {
            return true;
         }
      }

      return false;
   }

   public boolean getBoolean814() {
      boolean var6;
      if (this.g != null) {
         if (this.j == 1) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = false;
      }

      return var6;
   }

   public float[] method1110() {
      if (MINECRAFTCLIENT.player == null) {
         return new float[]{0.0F, 0.0F};
      }

      if (this.g == null) {
         float[] var37 = new float[2];
         float var55 = MINECRAFTCLIENT.player.getYaw();
         var37[0] = var55;
         float var58 = MINECRAFTCLIENT.player.getPitch();
         var37[1] = var58;
         return var37;
      }

      Vec3d var15 = this.g.getPos();
      double var51 = this.g.getHeight() * 0.5;
      Vec3d var6 = var15.add(0.0, var51, 0.0);
      if (this.j == 1) {
         if (this.r.getValue() && this.q.isFlag84()) {
            float[] var7 = this.q.method1110();
            if (var7 != null) {
               return var7;
            }
         }

         MinecraftClient var59 = MINECRAFTCLIENT;
         ClientPlayerEntity var60 = var59.player;
         Vec3d var61 = var60.getEyePos();
         Vec3d var62 = var6;
         return Helper110.method1954(var61, var62);
      } else {
         MinecraftClient var32 = MINECRAFTCLIENT;
         ClientPlayerEntity var33 = var32.player;
         Vec3d var34 = var33.getEyePos();
         Vec3d var41 = var6;
         return Helper110.method1954(var34, var41);
      }
   }

   public boolean isFlag767() {
      if (!this.isFlag84() || !this.h || this.g == null) {
         return false;
      }

      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      Entity var13 = this.g;
      ClientPlayerEntity var29 = MINECRAFTCLIENT.player;
      if (var13.distanceTo(var29) > 10.0F) {
         return false;
      }

      Entity var28;
      if (this.g.hasVehicle()) {
         var28 = this.g.getVehicle();
      } else {
         var28 = this.g;
      }

      boolean var27;
      if (method648(var28) <= 60.0) {
         var27 = true;
      } else {
         var27 = false;
      }

      return var27;
   }

   @Override
   public String getModuleData() {
      if (this.g instanceof PlayerEntity && MINECRAFTCLIENT.player != null) {
         Object[] var16 = new Object[2];
         String var20 = this.g.getName().getString();
         var16[0] = var20;
         ClientPlayerEntity var22 = MINECRAFTCLIENT.player;
         Entity var25 = this.g;
         Float var24 = var22.distanceTo(var25);
         var16[1] = var24;
         return "%s %.1fm".formatted(var16);
      } else {
         return null;
      }
   }

   private static boolean isFlag768() {
      boolean var7;
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var4 = MINECRAFTCLIENT.player;
         EquipmentSlot var1 = EquipmentSlot.CHEST;
         ItemStack var5 = var4.getEquippedStack(var1);
         Item var8 = Items.ELYTRA;
         if (var5.isOf(var8)) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = false;
      }

      return var7;
   }

   private static boolean isFlag769() {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      label35: {
         FakeFly var2;
         label30: {
            ElytraFly var1 = ElytraFly.getElytraFlyModule1374();
            if (var1 != null) {
               if (!var1.isFlag84()) {
                  FakeFly var21 = FakeFly.getFakeFlyModule1383();
                  var2 = var21;
                  FakeFly var22 = var2;
                  if (var22 == null) {
                     break label35;
                  }
                  break label30;
               }

               if (var1.isFlag415()) {
                  return true;
               }
            }

            FakeFly var11 = FakeFly.getFakeFlyModule1383();
            var2 = var11;
            FakeFly var12 = var2;
            if (var12 == null) {
               break label35;
            }
         }

         if (!var2.isFlag84()) {
            MinecraftClient var18 = MINECRAFTCLIENT;
            ClientPlayerEntity var19 = var18.player;
            return var19.isFallFlying();
         }

         if (var2.isFlag87()) {
            return true;
         }
      }

      MinecraftClient var23 = MINECRAFTCLIENT;
      ClientPlayerEntity var24 = var23.player;
      return var24.isFallFlying();
   }

   private static boolean isFlag770() {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player == null) {
            return false;
         }

         for (Entity var3 : MINECRAFTCLIENT.world.getEntities()) {
            if (var3 instanceof FireworkRocketEntity var4 && ((WasShotInterface)var4).wasShot()) {
               Entity var27 = ((WasShotInterface)var4).getOwner();
               ClientPlayerEntity var30 = MINECRAFTCLIENT.player;
               if (var27 == var30) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean method917(LivingEntity var0) {
      Iterator var2 = var0.getArmorItems().iterator();

      while (var2.hasNext()) {
         if (!((ItemStack)var2.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private static double method1111(Vec3d var0, Box var1) {
      double var12 = var1.minX;
      double var42 = var0.x;
      double var14 = var12 - var42;
      double var72 = var0.x;
      double var90 = var1.maxX;
      double var74 = var72 - var90;
      double var46 = Math.max(0.0, var74);
      double var6 = Math.max(var14, var46);
      double var19 = var1.minY;
      double var49 = var0.y;
      double var21 = var19 - var49;
      double var77 = var0.y;
      double var93 = var1.maxY;
      double var79 = var77 - var93;
      double var53 = Math.max(0.0, var79);
      double var8 = Math.max(var21, var53);
      double var26 = var1.minZ;
      double var56 = var0.z;
      double var28 = var26 - var56;
      double var82 = var0.z;
      double var96 = var1.maxZ;
      double var84 = var82 - var96;
      double var60 = Math.max(0.0, var84);
      double var10 = Math.max(var28, var60);
      double var32 = var6;
      double var62 = var6;
      double var34 = var32 * var62;
      double var64 = var8;
      double var86 = var8;
      double var66 = var64 * var86;
      double var36 = var34 + var66;
      double var68 = var10;
      double var88 = var10;
      double var70 = var68 * var88;
      return Math.sqrt(var36 + var70);
   }

   private static double method648(Entity var0) {
      if (var0 == null) {
         return 0.0;
      }

      double var7 = var0.getX();
      double var17 = var0.prevX;
      double var9 = var7 - var17;
      double var20 = var0.getZ();
      double var28 = var0.prevZ;
      double var22 = var20 - var28;
      return Math.hypot(var9, var22) * 20.0 * 3.6;
   }

   private static int method747(Predicate<ItemStack> var0) {
      if (MINECRAFTCLIENT.player == null) {
         return -1;
      }

      for (int var4 = 0; var4 < 9; var4++) {
         PlayerInventory var15 = MINECRAFTCLIENT.player.getInventory();
         int var3 = var4;
         ItemStack var16 = var15.getStack(var3);
         if (var0.test(var16)) {
            return var4;
         }
      }

      return -1;
   }

   private static int method1112(Predicate<ItemStack> var0) {
      if (MINECRAFTCLIENT.player == null) {
         return -1;
      }

      for (int var4 = 9; var4 < 36; var4++) {
         PlayerInventory var15 = MINECRAFTCLIENT.player.getInventory();
         int var3 = var4;
         ItemStack var16 = var15.getStack(var3);
         if (var0.test(var16)) {
            return var4;
         }
      }

      return -1;
   }

   private static void method203(int var0, int var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            int var8 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
            ClientPlayerInteractionManager var17 = MINECRAFTCLIENT.interactionManager;
            int var3 = var8;
            SlotActionType var6 = SlotActionType.SWAP;
            ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
            var17.clickSlot(var3, var0, var1, var6, var18);
         }
      }
   }

   private static void method633(int var0, int var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            int var8 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
            ClientPlayerInteractionManager var17 = MINECRAFTCLIENT.interactionManager;
            int var3 = var8;
            SlotActionType var6 = SlotActionType.SWAP;
            ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
            var17.clickSlot(var3, var0, var1, var6, var18);
         }
      }
   }
}
