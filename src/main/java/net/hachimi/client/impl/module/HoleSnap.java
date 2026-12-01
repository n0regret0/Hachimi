package net.hachimi.client.impl.module;

import java.util.Comparator;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DISTANCECROSSHAIREnum;
import net.hachimi.client.api.model.Data23;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.HoleTrackerManager;
import net.hachimi.client.impl.manager.Manager12;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper109;
import net.hachimi.client.util.Helper142;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper59;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class HoleSnap extends Toggle {
   private static HoleSnap holeSnapModule;
   public final Config<DISTANCECROSSHAIREnum> config1;
   public final Config<Float> config2;
   public final Config<Float> config6;
   public final Config<Float> config7;
   public final Config<Float> config8;
   public final Config<Float> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Integer> config14;
   public final Config<Integer> config15;
   public final Config<Boolean> config16;
   public final Config<Boolean> config17;
   public final Config<Boolean> config18;
   public final Config<Boolean> config19;
   public final Config<Float> config20;
   public final Helper59 z;
   private final Interface31 y;
   private long x;
   private Data23 w;
   private boolean v;
   private boolean u;

   public HoleSnap() {
      super("HoleSnap", "Pushes you into holes as you go past them.", COMBATMISCEnum.MOVEMENT);
      DISTANCECROSSHAIREnum var178 = DISTANCECROSSHAIREnum.DISTANCE;
      DISTANCECROSSHAIREnum[] var243 = DISTANCECROSSHAIREnum.values();
      EnumConfig var73 = new EnumConfig<>("Priority", "Target hole selection priority", var178, var243);
      Config var34 = this.register(var73);
      this.config1 = var34;
      Float var182 = 1.0F;
      Float var246 = 2.0F;
      Float var280 = 6.0F;
      NumberConfig var74 = new NumberConfig<>("Height", "Max height above the hole to snap from", var182, var246, var280);
      Config var36 = this.register(var74);
      this.config2 = var36;
      Float var186 = 0.0F;
      Float var249 = 0.5F;
      Float var282 = 2.0F;
      NumberConfig var75 = new NumberConfig<>("Timeout", "Seconds to wait after being in a hole", var186, var249, var282);
      Config var38 = this.register(var75);
      this.config6 = var38;
      Float var190 = 0.1F;
      Float var252 = 1.0F;
      Float var284 = 3.0F;
      NumberConfig var76 = new NumberConfig<>("Range", "Max distance to the hole", var190, var252, var284);
      Config var40 = this.register(var76);
      this.config7 = var40;
      Float var194 = 0.5F;
      Float var255 = 1.0F;
      Float var286 = 3.0F;
      NumberConfig var77 = new NumberConfig<>("Speed", "Movement speed multiplier", var194, var255, var286, () -> {
         boolean var3;
         if (!this.getBoolean814()) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      });
      Config var42 = this.register(var77);
      this.config8 = var42;
      Float var198 = 0.0F;
      Float var258 = 0.0F;
      Float var288 = 90.0F;
      NumberConfig var78 = new NumberConfig<>("Pitch", "Minimum pitch to snap (0 = None)", var198, var258, var288);
      Config var44 = this.register(var78);
      this.config9 = var44;
      Boolean var202 = true;
      BooleanConfig var79 = new BooleanConfig("AutoDisable", "Disables once you are in a hole", var202);
      Config var46 = this.register(var79);
      this.config10 = var46;
      Boolean var206 = false;
      BooleanConfig var80 = new BooleanConfig("PauseStep", "Pauses Step right after entering a hole", var206);
      Config var48 = this.register(var80);
      this.config11 = var48;
      Boolean var210 = false;
      BooleanConfig var81 = new BooleanConfig("PauseInBlocks", "Pauses snapping when inside blocks", var210);
      Config var50 = this.register(var81);
      this.config12 = var50;
      Boolean var214 = false;
      BooleanConfig var82 = new BooleanConfig("Shift", "Uses stored ticks to snap faster", var214);
      Config var52 = this.register(var82);
      this.config13 = var52;
      Integer var218 = 1;
      Integer var265 = 2;
      Integer var290 = 6;
      NumberConfig var83 = new NumberConfig<>("Factor", "Tick shift multiplier while snapping", var218, var265, var290, () -> this.config13.getValue());
      Config var54 = this.register(var83);
      this.config14 = var54;
      Integer var222 = 1;
      Integer var268 = 3;
      Integer var292 = 16;
      NumberConfig var84 = new NumberConfig<>("Charge", "Max stored shift ticks", var222, var268, var292, () -> this.config13.getValue());
      Config var56 = this.register(var84);
      this.config15 = var56;
      Boolean var226 = false;
      BooleanConfig var85 = new BooleanConfig("Directional", "Only snaps to holes you are moving towards", var226);
      Config var58 = this.register(var85);
      this.config16 = var58;
      Boolean var230 = false;
      BooleanConfig var86 = new BooleanConfig("Soft", "Soft directional snapping", var230, () -> this.config16.getValue());
      Config var60 = this.register(var86);
      this.config17 = var60;
      Boolean var234 = false;
      BooleanConfig var87 = new BooleanConfig("Align", "Aligns to hole center while inside a hole", var234);
      Config var62 = this.register(var87);
      this.config18 = var62;
      Boolean var238 = false;
      BooleanConfig var88 = new BooleanConfig("OnlyWide", "Only aligns in double/quad holes", var238, () -> this.config18.getValue());
      Config var64 = this.register(var88);
      this.config19 = var64;
      Float var242 = 0.0F;
      Float var279 = 0.0F;
      Float var294 = 90.0F;
      NumberConfig var89 = new NumberConfig<>("AlignPitch", "Minimum pitch to align (0 = Any)", var242, var279, var294, () -> this.config18.getValue());
      Config var66 = this.register(var89);
      this.config20 = var66;
      Helper98 var67 = new Helper98();
      this.y = var67;
      this.x = 0L;
      holeSnapModule = this;
      Helper59 var70 = new Helper59(this);
      this.z = var70;
   }

   public static HoleSnap getHoleSnapModule1397() {
      return holeSnapModule;
   }

   public int method76() {
      return this.config14.getValue();
   }

   public int method77() {
      return this.config15.getValue();
   }

   public boolean isFlag87() {
      return this.config13.getValue();
   }

   @Override
   public String getModuleData() {
      String var10;
      if (this.config13.getValue()) {
         var10 = String.valueOf(this.z.intVal);
      } else {
         var10 = super.getModuleData();
      }

      return var10;
   }

   @Override
   public void execute54() {
      this.x = 0L;
      this.u = false;
   }

   @Override
   public void onDisable() {
      this.x = 0L;
      this.u = false;
      Managers.manager11.setValue743(this);
   }

   @EventListener(priority = -100)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var19 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var19 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Managers.manager11.setValue743(this);
            Data23 var87 = this.getData231398();
            this.w = var87;
            boolean var13 = Managers.holeTrackerManager.isFlag84();
            if (MINECRAFTCLIENT.player.isOnGround()) {
               boolean var31 = var13;
               boolean var89 = this.v;
               if (var31 != var89) {
                  boolean var90 = var13;
                  this.v = var90;
                  this.y.execute1919();
               }
            }

            if (!this.isFlag415()) {
               if (!this.isFlag764()) {
                  Data23 var14 = this.getData231400();
                  if (var14 == null) {
                     this.u = false;
                  } else {
                     if (this.getBoolean814()) {
                        Vec3d var73 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var97 = var14.vec3d();
                        float[] var119 = Helper109.method1953(var73, var97);
                        Manager8 var75 = Managers.manager8;
                        float var108 = var119[0];
                        float var110 = var119[1];
                        Helper40 var98 = new Helper40(99999, var108, var110);
                        var75.setValue681(var98);
                        this.u = true;
                     }

                     if (this.config13.getValue()) {
                        this.z.execute51();
                     }
                  }
               } else {
                  HoleSnap var84 = this;
                  boolean var100 = false;
                  var84.u = var100;
               }
            } else {
               HoleSnap var120 = this;
               boolean var121 = false;
               var120.u = var121;
            }

            if (MINECRAFTCLIENT.player.isTouchingWater()) {
               Box var118 = MINECRAFTCLIENT.player.getBoundingBox();
               double var15 = MINECRAFTCLIENT.player.getY();
               double var101 = var118.minX;
               double var105 = var118.minY;
               double var111 = var118.minZ;
               double var114 = var118.maxX;
               double var10 = var15;
               double var116 = var118.maxZ;
               Box var53 = new Box(var101, var105, var111, var114, var10, var116);
               Box var17 = var53.expand(0.05);
               BlockPos var18 = MINECRAFTCLIENT.player.getBlockPos().down();
               HoleTrackerManager var59 = Managers.holeTrackerManager;
               BlockPos var94 = var18;
               if (var59.method438(var94) && BlockPos.stream(var17).count() == 1L) {
                  MINECRAFTCLIENT.options.sneakKey.setPressed(true);
               }
            }
         }
      }
   }

   @EventListener
   public void onKeyboardInputTickPreEvent(KeyboardInputTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.u && !this.isFlag415() && !this.isFlag764() && this.getBoolean814()) {
               var1.getInput405().pressingForward = true;
               var1.getInput405().movementForward = 1.0F;
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         MovementType var22 = var1.getMovementType383();
         MovementType var3 = MovementType.SELF;
         if (var22 == var3) {
            if (!this.isFlag415()) {
               Data23 var92 = this.getData231398();
               this.w = var92;
               BlockPos var6 = HoleTrackerManager.getBlockPos406();
               HoleTrackerManager var27 = Managers.holeTrackerManager;
               BlockPos var93 = var6;
               if (var27.method438(var93)) {
                  if (this.config10.getValue()) {
                     if (this.w == null) {
                        HoleSnap var150 = this;
                        var150.execute53();
                        HoleSnap var151 = this;
                        boolean var160 = false;
                        var151.u = var160;
                        return;
                     }

                     if (this.w.doubleVal() < 0.01) {
                        HoleSnap var89 = this;
                        var89.execute53();
                        HoleSnap var90 = this;
                        boolean var107 = false;
                        var90.u = var107;
                        return;
                     }

                     HoleSnap var41 = this;
                     long var94 = System.currentTimeMillis();
                     var41.x = var94;
                  } else {
                     HoleSnap var129 = this;
                     long var152 = System.currentTimeMillis();
                     var129.x = var152;
                  }
               }

               if (!this.isFlag764()) {
                  if (!this.getBoolean814()) {
                     Data23 var7 = this.getData231400();
                     if (var7 == null) {
                        this.u = false;
                     } else if (this.config17.getValue()) {
                        if (!this.config16.getValue() || !(var7.doubleVal() < 0.01)) {
                           Data23 var130 = var7;
                           Vec3d var131 = var130.vec3d();
                           Vec3d var122 = var131;
                           MinecraftClient var132 = MINECRAFTCLIENT;
                           ClientPlayerEntity var133 = var132.player;
                           Vec3d var134 = var133.getPos();
                           Vec3d var123 = var134;
                           Vec3d var135 = var122;
                           Vec3d var153 = var123;
                           Vec3d var136 = var135.subtract(var153);
                           Axis var154 = Axis.Y;
                           double var161 = 0.0;
                           Vec3d var137 = var136.withAxis(var154, var161);
                           Vec3d var138 = var137.normalize();
                           Vec3d var124 = var138;
                           HoleSnap var139 = this;
                           double var140 = var139.method138();
                           double var125 = var140;
                           double var141 = var125;
                           HoleSnap var162 = this;
                           Config var163 = var162.config8;
                           Object var164 = var163.getValue();
                           Float var165 = (Float)var164;
                           float var166 = var165;
                           double var167 = var166;
                           double var142 = var141 * var167;
                           double var126 = var142;
                           double var143 = var126;
                           Data23 var168 = var7;
                           double var169 = var168.doubleVal();
                           double var144 = Math.min(var143, var169);
                           double var127 = var144;
                           Vec3d var145 = var124;
                           double var155 = var127;
                           Vec3d var146 = var145.multiply(var155);
                           Vec3d var128 = var146;
                           ClientPlayerEntityMoveEvent var147 = var1;
                           var147.cancel();
                           ClientPlayerEntityMoveEvent var148 = var1;
                           Vec3d var156 = var128;
                           double var157 = var156.x;
                           var148.setValue359(var157);
                           ClientPlayerEntityMoveEvent var149 = var1;
                           Vec3d var158 = var128;
                           double var159 = var158.z;
                           var149.setValue361(var159);
                        }
                     } else {
                        Data23 var63 = var7;
                        Vec3d var64 = var63.vec3d();
                        Vec3d var8 = var64;
                        MinecraftClient var65 = MINECRAFTCLIENT;
                        ClientPlayerEntity var66 = var65.player;
                        Vec3d var67 = var66.getPos();
                        Vec3d var9 = var67;
                        Vec3d var68 = var8;
                        Vec3d var96 = var9;
                        Vec3d var69 = var68.subtract(var96);
                        Axis var97 = Axis.Y;
                        double var110 = 0.0;
                        Vec3d var70 = var69.withAxis(var97, var110);
                        Vec3d var71 = var70.normalize();
                        Vec3d var10 = var71;
                        HoleSnap var72 = this;
                        double var73 = var72.method138();
                        double var11 = var73;
                        double var75 = var11;
                        HoleSnap var112 = this;
                        Config var113 = var112.config8;
                        Object var114 = var113.getValue();
                        Float var115 = (Float)var114;
                        float var116 = var115;
                        double var117 = var116;
                        double var77 = var75 * var117;
                        double var13 = var77;
                        double var79 = var13;
                        Data23 var119 = var7;
                        double var120 = var119.doubleVal();
                        double var81 = Math.min(var79, var120);
                        double var15 = var81;
                        Vec3d var83 = var10;
                        double var98 = var15;
                        Vec3d var84 = var83.multiply(var98);
                        Vec3d var17 = var84;
                        ClientPlayerEntityMoveEvent var85 = var1;
                        var85.cancel();
                        ClientPlayerEntityMoveEvent var86 = var1;
                        Vec3d var100 = var17;
                        double var101 = var100.x;
                        var86.setValue359(var101);
                        ClientPlayerEntityMoveEvent var87 = var1;
                        Vec3d var103 = var17;
                        double var104 = var103.z;
                        var87.setValue361(var104);
                     }
                  }
               }
            }
         }
      }
   }

   protected boolean method1118(Vec3d var1, Vec3d var2) {
      ClientWorld var11 = MINECRAFTCLIENT.world;
      ShapeType var7 = ShapeType.COLLIDER;
      FluidHandling var8 = FluidHandling.NONE;
      ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
      RaycastContext var4 = new RaycastContext(var1, var2, var7, var8, var17);
      Type var14 = var11.raycast(var4).getType();
      Type var16 = Type.MISS;
      boolean var15;
      if (var14 != var16) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   private boolean isFlag415() {
      float var3 = MINECRAFTCLIENT.player.getPitch();
      float var4 = this.config9.getValue();
      float var12 = var3;
      float var2 = var4;
      if (var12 < var2) {
         if (var4 != 0.0F) {
            return true;
         }

         Manager12 var17 = Managers.manager12;
         long var28 = 250L;
         boolean var18 = var17.method348(var28);
         if (!var18) {
            return true;
         }
      } else {
         Manager12 var30 = Managers.manager12;
         long var32 = 250L;
         boolean var31 = var30.method348(var32);
         if (!var31) {
            return true;
         }
      }

      return MINECRAFTCLIENT.player.isSpectator() ? true : MINECRAFTCLIENT.player.isFallFlying();
   }

   private Data23 getData231398() {
      if (this.config18.getValue()) {
         if (!Managers.holeTrackerManager.isFlag84()) {
            return null;
         }

         if (MINECRAFTCLIENT.player.isOnGround()) {
            if (Helper106.isFlag87()) {
               return null;
            }

            float var10 = MINECRAFTCLIENT.player.getPitch();
            float var11 = this.config20.getValue();
            float var41 = var10;
            float var2 = var11;
            Helper142 var13;
            if (var41 < var2) {
               if (var11 > 0.0F) {
                  return null;
               }

               BlockPos var46 = HoleTrackerManager.getBlockPos406();
               BlockPos var12 = var46;
               HoleSnap var47 = this;
               BlockPos var86 = var12;
               Helper142 var48 = var47.method1399(var86);
               var13 = var48;
               Helper142 var49 = var13;
               if (var49 == null) {
                  return null;
               }
            } else {
               BlockPos var121 = HoleTrackerManager.getBlockPos406();
               BlockPos var120 = var121;
               HoleSnap var122 = this;
               BlockPos var132 = var120;
               Helper142 var123 = var122.method1399(var132);
               var13 = var123;
               Helper142 var124 = var13;
               if (var124 == null) {
                  return null;
               }
            }

            Vec3d var17;
            double var18;
            double var83;
            label43: {
               label42: {
                  Box var14 = var13.getBox2169();
                  if (Math.abs(var14.getAverageSideLength() - 1.0) < 1.0E-4) {
                     if (this.config19.getValue()) {
                        return null;
                     }

                     Box var90 = var14;
                     double var91 = var90.minX;
                     Box var7 = var14;
                     double var100 = var7.maxX;
                     double var93 = var91 + var100;
                     double var102 = 0.5;
                     double var95 = var93 * var102;
                     Box var104 = var14;
                     double var105 = var104.minY;
                     Box var8 = var14;
                     double var107 = var8.minZ;
                     Box var9 = var14;
                     double var113 = var9.maxZ;
                     double var109 = var107 + var113;
                     double var115 = 0.5;
                     double var111 = var109 * var115;
                     Vec3d var69 = new Vec3d(var95, var105, var111);
                     var17 = var69;
                     MinecraftClient var70 = MINECRAFTCLIENT;
                     ClientPlayerEntity var71 = var70.player;
                     Vec3d var72 = var71.getPos();
                     Vec3d var87 = var17;
                     double var73 = var72.distanceTo(var87);
                     var18 = var73;
                     HoleSnap var75 = this;
                     boolean var76 = var75.getBoolean814();
                     if (var76) {
                        break label42;
                     }
                  } else {
                     Box var134 = var14;
                     double var135 = var134.minX;
                     Box var117 = var14;
                     double var138 = var117.maxX;
                     double var136 = var135 + var138;
                     double var139 = 0.5;
                     double var137 = var136 * var139;
                     Box var140 = var14;
                     double var141 = var140.minY;
                     Box var118 = var14;
                     double var142 = var118.minZ;
                     Box var119 = var14;
                     double var145 = var119.maxZ;
                     double var143 = var142 + var145;
                     double var146 = 0.5;
                     double var144 = var143 * var146;
                     Vec3d var125 = new Vec3d(var137, var141, var144);
                     var17 = var125;
                     MinecraftClient var126 = MINECRAFTCLIENT;
                     ClientPlayerEntity var127 = var126.player;
                     Vec3d var128 = var127.getPos();
                     Vec3d var133 = var17;
                     double var129 = var128.distanceTo(var133);
                     var18 = var129;
                     HoleSnap var130 = this;
                     boolean var131 = var130.getBoolean814();
                     if (var131) {
                        break label42;
                     }
                  }

                  var83 = 0.0;
                  break label43;
               }

               var83 = 0.1;
            }

            double var20 = var83;
            double var77 = var18;
            double var97 = var20;
            if (var77 < var97) {
               return null;
            }

            Vec3d var99 = var17;
            double var5 = var18;
            return new Data23(var99, var5);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private Helper142 method1399(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var4 = var2;

      for (Helper142 var6 : Managers.holeTrackerManager.getList522()) {
         Box var17 = var6.getBox2169();
         Box var20 = var4;
         if (var17.intersects(var20)) {
            return var6;
         }
      }

      return null;
   }

   private boolean isFlag764() {
      if (this.w != null) {
         return false;
      }

      long var4 = (long)(this.config6.getValue() * 1000.0F);
      long var15 = System.currentTimeMillis();
      long var22 = this.x;
      long var17 = var15 - var22;
      long var24 = var4;
      boolean var20;
      if (var17 < var24) {
         var20 = true;
      } else {
         var20 = false;
      }

      return var20;
   }

   public Data23 getData231400() {
      if (this.config12.getValue()) {
         if (this.isFlag765()) {
            return null;
         }

         HoleSnap var48 = this;
         Data23 var49 = var48.w;
         if (var49 != null) {
            return this.w;
         }
      } else {
         HoleSnap var331 = this;
         Data23 var332 = var331.w;
         if (var332 != null) {
            return this.w;
         }
      }

      double var15 = 9999.0;
      Helper142 var17 = null;
      Vec3d var18 = null;
      Vec3d var19 = MINECRAFTCLIENT.player.getPos().add(0.0, 0.01, 0.0);
      double var20 = MINECRAFTCLIENT.player.getHeight();
      Vec3d var63 = var19;
      double var292 = var20;
      Vec3d var22 = var63.add(0.0, var292, 0.0);

      for (Helper142 var24 : Managers.holeTrackerManager.getList522()) {
         Vec3d var317;
         double var318;
         label74: {
            Vec3d var25 = var24.getBox2169().getCenter();
            Vec3d var76 = var19;
            Vec3d var212 = var25;
            double var26 = var76.distanceTo(var212);
            if (this.config17.getValue()) {
               if (this.config16.getValue()) {
                  double var28 = var19.y;
                  double var32 = var25.y;
                  double var96 = var25.y;
                  double var230 = this.config2.getValue().floatValue();
                  double var35 = var96 + var230 - 0.5;
                  double var102 = var28;
                  double var234 = var32;
                  double var7 = var35;
                  double var38 = MathHelper.clamp(var102, var234, var7);
                  Vec3d var106 = var25;
                  Axis var213 = Axis.Y;
                  double var236 = var38;
                  var317 = var106.withAxis(var213, var236);
                  Vec3d var108 = var19;
                  Vec3d var214 = var317;
                  var318 = var108.distanceTo(var214);
                  Helper142 var111 = var24;
                  BlockPos var112 = var111.getBlockPos2168();
                  int var113 = var112.getY();
                  double var114 = var113;
                  double var320 = var114;
                  double var116 = var320;
                  Vec3d var238 = var19;
                  double var239 = var238.y;
                  double var399;
                  int var118 = (var399 = var116 - var239) == 0.0 ? 0 : (var399 < 0.0 ? -1 : 1);
                  if (var118 >= 0) {
                     continue;
                  }
                  break label74;
               }

               Vec3d var168 = var25;
               double var224 = 0.0;
               double var294 = 0.5;
               double var305 = 0.0;
               Vec3d var169 = var168.add(var224, var294, var305);
               var317 = var169;
               MinecraftClient var170 = MINECRAFTCLIENT;
               ClientPlayerEntity var171 = var170.player;
               Vec3d var172 = var171.getPos();
               Vec3d var322 = var172;
               Vec3d var173 = var317;
               double var174 = var173.x;
               Vec3d var262 = var322;
               double var263 = var262.x;
               double var176 = var174 - var263;
               double var30 = var176;
               Vec3d var178 = var317;
               double var179 = var178.z;
               Vec3d var265 = var322;
               double var266 = var265.z;
               double var181 = var179 - var266;
               double var324 = var181;
               double var183 = var30;
               double var268 = var30;
               double var185 = var183 * var268;
               double var270 = var324;
               double var301 = var324;
               double var272 = var270 * var301;
               double var187 = var185 + var272;
               double var189 = Math.sqrt(var187);
               var318 = var189;
               MinecraftClient var191 = MINECRAFTCLIENT;
               ClientPlayerEntity var192 = var191.player;
               double var193 = var192.getY();
               Vec3d var274 = var317;
               double var275 = var274.y;
               double var195 = var193 - var275;
               double var197 = Math.abs(var195);
               double var327 = var197;
               double var199 = var327;
               HoleSnap var277 = this;
               Config var278 = var277.config2;
               Object var279 = var278.getValue();
               Float var280 = (Float)var279;
               float var281 = var280;
               double var282 = var281;
               double var400;
               int var201 = (var400 = var199 - var282) == 0.0 ? 0 : (var400 < 0.0 ? -1 : 1);
               if (var201 > 0) {
                  continue;
               }
            } else {
               Vec3d var349 = var25;
               double var371 = 0.0;
               double var391 = 0.5;
               double var393 = 0.0;
               Vec3d var350 = var349.add(var371, var391, var393);
               var317 = var350;
               MinecraftClient var351 = MINECRAFTCLIENT;
               ClientPlayerEntity var352 = var351.player;
               Vec3d var353 = var352.getPos();
               Vec3d var395 = var353;
               Vec3d var354 = var317;
               double var355 = var354.x;
               Vec3d var376 = var395;
               double var377 = var376.x;
               double var356 = var355 - var377;
               double var330 = var356;
               Vec3d var357 = var317;
               double var358 = var357.z;
               Vec3d var378 = var395;
               double var379 = var378.z;
               double var359 = var358 - var379;
               double var397 = var359;
               double var360 = var330;
               double var380 = var330;
               double var361 = var360 * var380;
               double var381 = var397;
               double var392 = var397;
               double var382 = var381 * var392;
               double var362 = var361 + var382;
               double var363 = Math.sqrt(var362);
               var318 = var363;
               MinecraftClient var364 = MINECRAFTCLIENT;
               ClientPlayerEntity var365 = var364.player;
               double var366 = var365.getY();
               Vec3d var383 = var317;
               double var384 = var383.y;
               double var367 = var366 - var384;
               double var368 = Math.abs(var367);
               double var398 = var368;
               double var369 = var398;
               HoleSnap var385 = this;
               Config var386 = var385.config2;
               Object var387 = var386.getValue();
               Float var388 = (Float)var387;
               float var389 = var388;
               double var390 = var389;
               double var401;
               int var370 = (var401 = var369 - var390) == 0.0 ? 0 : (var401 < 0.0 ? -1 : 1);
               if (var370 > 0) {
                  continue;
               }
            }

            Helper142 var333 = var24;
            BlockPos var334 = var333.getBlockPos2168();
            int var335 = var334.getY();
            double var336 = var335;
            double var394 = var336;
            double var337 = var394;
            Vec3d var372 = var19;
            double var373 = var372.y;
            double var402;
            int var338 = (var402 = var337 - var373) == 0.0 ? 0 : (var402 < 0.0 ? -1 : 1);
            if (var338 >= 0) {
               continue;
            }
         }

         if (!var24.isFlag2170()) {
            if (this.config16.getValue()) {
               Vec3d var215 = var317;
               if (!this.method1017(var215) && var318 > 0.05) {
                  continue;
               }

               HoleSnap var131 = this;
               Config var132 = var131.config7;
               Object var133 = var132.getValue();
               Float var134 = (Float)var133;
               float var135 = var134;
               float var323 = var135;
               double var136 = var318;
               float var243 = var323;
               double var244 = var243;
               double var403;
               int var138 = (var403 = var136 - var244) == 0.0 ? 0 : (var403 < 0.0 ? -1 : 1);
               if (var138 > 0) {
                  continue;
               }
            } else {
               HoleSnap var339 = this;
               Config var340 = var339.config7;
               Object var341 = var340.getValue();
               Float var342 = (Float)var341;
               float var343 = var342;
               float var396 = var343;
               double var344 = var318;
               float var374 = var396;
               double var375 = var374;
               double var404;
               int var345 = (var404 = var344 - var375) == 0.0 ? 0 : (var404 < 0.0 ? -1 : 1);
               if (var345 > 0) {
                  continue;
               }
            }

            Box var34 = var24.getBox2169();
            double var247 = var34.minX;
            double var299 = var34.minY;
            double var307 = var34.minZ;
            double var309 = var34.maxX;
            double var313 = MINECRAFTCLIENT.player.getBoundingBox().maxY;
            double var315 = var34.maxZ;
            Box var141 = new Box(var247, var299, var307, var309, var313, var315);
            Box var326 = var141;
            ClientWorld var143 = MINECRAFTCLIENT.world;
            Box var216 = var326;
            if (var143.isSpaceEmpty(var216)) {
               Vec3d var145 = var317;
               Axis var217 = Axis.Y;
               double var250 = var19.y;
               Vec3d var37 = var145.withAxis(var217, var250);
               Vec3d var218 = var19;
               Vec3d var252 = var37;
               if (!this.method1118(var218, var252)) {
                  Vec3d var149 = var317;
                  Axis var219 = Axis.Y;
                  double var254 = var22.y;
                  Vec3d var329 = var149.withAxis(var219, var254);
                  Vec3d var220 = var22;
                  Vec3d var256 = var329;
                  if (!this.method1118(var220, var256)) {
                     Vec3d var153 = var317;
                     Axis var221 = Axis.Y;
                     double var258 = var22.y;
                     Vec3d var40 = var153.withAxis(var221, var258);
                     Vec3d var222 = var317;
                     Vec3d var260 = var40;
                     if (!this.method1118(var222, var260)) {
                        if (var17 != null) {
                           Comparator var162 = this.config1.getValue().getComparator1401();
                           Helper142 var223 = var24;
                           Helper142 var261 = var17;
                           if (var162.compare(var223, var261) < 0) {
                              Helper142 var164 = var24;
                              var17 = var164;
                              double var165 = var318;
                              var15 = var165;
                              Vec3d var167 = var317;
                              var18 = var167;
                           }
                        } else {
                           Helper142 var346 = var24;
                           var17 = var346;
                           double var347 = var318;
                           var15 = var347;
                           Vec3d var348 = var317;
                           var18 = var348;
                        }
                     }
                  }
               }
            }
         }
      }

      if (var17 != null) {
         double var203 = var15;
         double var289 = this.config7.getValue().floatValue();
         if (var203 > var289) {
            return null;
         }

         Vec3d var291 = var18;
         double var296 = var15;
         return new Data23(var291, var296);
      } else {
         return null;
      }
   }

   private boolean isFlag765() {
      Box var15 = MINECRAFTCLIENT.player.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4);
      double var27 = var15.minX;
      double var32 = var15.minY + 0.5;
      double var35 = var15.minZ;
      double var37 = var15.maxX;
      double var39 = var15.maxY;
      double var41 = var15.maxZ;
      Box var20 = new Box(var27, var32, var35, var37, var39, var41);
      Box var16 = var20;
      ClientWorld var22 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
      Box var29 = var16;
      boolean var24;
      if (!var22.isSpaceEmpty(var26, var29)) {
         var24 = true;
      } else {
         var24 = false;
      }

      return var24;
   }

   private boolean getBoolean814() {
      AntiCheat var2 = AntiCheat.getAntiCheatModule756();
      boolean var6;
      if (var2 != null) {
         if (var2.isFlag773()) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = false;
      }

      return var6;
   }

   private boolean method1017(Vec3d var1) {
      if (!Helper106.isFlag87()) {
         return false;
      }

      Vec3d var12 = MINECRAFTCLIENT.player.getVelocity();
      Vec3d var13 = MINECRAFTCLIENT.player.getPos();
      Vec3d var20 = var13;
      double var29 = var12.x * 10000.0;
      double var45 = var12.z * 10000.0;
      double var22 = var20.add(var29, 0.0, var45).squaredDistanceTo(var1);
      Vec3d var4 = var13;
      double var40 = var12.x * -10000.0;
      double var54 = var12.z * -10000.0;
      double var33 = var4.add(var40, 0.0, var54).squaredDistanceTo(var1);
      boolean var26;
      if (var22 < var33) {
         var26 = true;
      } else {
         var26 = false;
      }

      return var26;
   }

   private double method138() {
      double var10 = 0.2873;
      ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
      RegistryEntry var3 = StatusEffects.SPEED;
      if (var13.hasStatusEffect(var3)) {
         double var15 = var10;
         ClientPlayerEntity var41 = MINECRAFTCLIENT.player;
         RegistryEntry var9 = StatusEffects.SPEED;
         double var45 = var41.getStatusEffect(var9).getAmplifier() + 1;
         double var35 = 0.2 * var45;
         double var29 = 1.0 + var35;
         var10 = var15 * var29;
      }

      ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
      RegistryEntry var28 = StatusEffects.SLOWNESS;
      if (var20.hasStatusEffect(var28)) {
         double var22 = var10;
         ClientPlayerEntity var48 = MINECRAFTCLIENT.player;
         RegistryEntry var55 = StatusEffects.SLOWNESS;
         double var52 = var48.getStatusEffect(var55).getAmplifier() + 1;
         double var39 = 0.2 * var52;
         double var33 = 1.0 + var39;
         var10 = var22 / var33;
      }

      return var10;
   }

   public boolean isFlag767() {
      if (this.isFlag84()) {
         Interface31 var5 = this.y;
         Integer var15 = 400;
         if (!var5.method1912(var15) && Managers.holeTrackerManager.isFlag84() && this.config11.getValue()) {
            return true;
         }
      }

      return false;
   }
}
