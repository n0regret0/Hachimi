package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper127;
import net.hachimi.client.util.Helper133;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class CrawlTrap extends BlockPlacer {
   private static CrawlTrap crawlTrapModule;
   private final List<Entity> list;
   private final Helper98 helper98;
   private boolean flag;
   Config<ScreenHotbarEnum> config2;
   Config<LowestDistanceHighestDistanceEnum3> config6;
   Config<Integer> config7;
   Config<Float> config8;
   Config<Double> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> z;
   Config<Integer> y;

   public CrawlTrap() {
      super("CrawlTrap", "", COMBATMISCEnum.COMBAT);
      ArrayList var24 = new ArrayList();
      this.list = var24;
      Helper98 var25 = new Helper98();
      this.helper98 = var25;
      ScreenHotbarEnum var101 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var132 = ScreenHotbarEnum.values();
      EnumConfig var47 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var101, var132);
      Config var27 = this.register(var47);
      this.config2 = var27;
      LowestDistanceHighestDistanceEnum3 var104 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var134 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var48 = new EnumConfig<>("SortPriority", "How to filter targets within range", var104, var134);
      Config var29 = this.register(var48);
      this.config6 = var29;
      Integer var108 = 1;
      Integer var137 = 1;
      Integer var146 = 10;
      NumberConfig var49 = new NumberConfig<>("MaxTargets", "How many entities to target at once", var108, var137, var146);
      Config var31 = this.register(var49);
      this.config7 = var31;
      Float var111 = 0.0F;
      Float var139 = 5.0F;
      Float var148 = 7.0F;
      NumberConfig var50 = new NumberConfig<>("TargetRange", "", var111, var139, var148);
      Config var33 = this.register(var50);
      this.config8 = var33;
      Double var116 = 0.0;
      Double var143 = 4.5;
      Double var151 = 8.0;
      NumberConfig var51 = new NumberConfig<>("PlaceRange", "Interact block reach", var116, var143, var151);
      Config var35 = this.register(var51);
      this.config9 = var35;
      Boolean var119 = true;
      BooleanConfig var52 = new BooleanConfig("DetectMining", "", var119);
      Config var37 = this.register(var52);
      this.config10 = var37;
      Boolean var122 = true;
      BooleanConfig var53 = new BooleanConfig("Rotate", "", var122);
      Config var39 = this.register(var53);
      this.config11 = var39;
      Boolean var125 = true;
      BooleanConfig var54 = new BooleanConfig("CollideSkip", "", var125);
      Config var41 = this.register(var54);
      this.config12 = var41;
      Boolean var128 = false;
      BooleanConfig var55 = new BooleanConfig("InAirSkip", "", var128);
      Config var43 = this.register(var55);
      this.z = var43;
      Integer var131 = 0;
      Integer var145 = 100;
      Integer var153 = 2000;
      NumberConfig var56 = new NumberConfig<>("Delay", "", var131, var145, var153);
      Config var45 = this.register(var56);
      this.y = var45;
      crawlTrapModule = this;
   }

   public static CrawlTrap getCrawlTrapModule1177() {
      return crawlTrapModule;
   }

   @Override
   public void onDisable() {
      this.list.clear();
      this.flag = false;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      this.flag = false;
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.config1.getValue()) {
               if (MINECRAFTCLIENT.player.isUsingItem()) {
                  return;
               }

               boolean var45 = Blink.isFlag415();
               if (var45) {
                  return;
               }
            } else {
               boolean var290 = Blink.isFlag415();
               if (var290) {
                  return;
               }
            }

            this.list.clear();
            List var49 = this.list;
            Comparator var215 = this.config6.getValue();
            int var242 = this.config7.getValue();
            ErrorInHashHelper.method1865(var49, var1x -> {
               ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
               if (!var1x.equals(var37)) {
                  Entity var39 = MINECRAFTCLIENT.cameraEntity;
                  if (var1x.equals(var39)) {
                     return false;
                  }

                  if (var1x instanceof LivingEntity) {
                     if (((LivingEntity)var1x).isDead()) {
                        return false;
                     }

                     Entity var15x = var1x;
                     boolean var16x = var15x.isAlive();
                     if (!var16x) {
                        return false;
                     }
                  } else {
                     Entity var50 = var1x;
                     boolean var51 = var50.isAlive();
                     if (!var51) {
                        return false;
                     }
                  }

                  Vec3d var20x = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var41 = var1x.getPos();
                  double var21x = var20x.distanceTo(var41);
                  double var47 = this.config8.getValue().floatValue();
                  if (var21x > var47) {
                     return false;
                  } else if (!(var1x instanceof PlayerEntity var49x)) {
                     return false;
                  } else {
                     if (var49x.isCreative()) {
                        return false;
                     }

                     MsgManager var31x = Managers.msgManager;
                     PlayerEntity var42 = var49x;
                     boolean var33;
                     if (!var31x.method566(var42)) {
                        var33 = true;
                     } else {
                        var33 = false;
                     }

                     return var33;
                  }
               } else {
                  return false;
               }
            }, var215, var242);

            for (Entity var18 : this.list) {
               if (this.z.getValue()) {
                  if (!var18.isOnGround()) {
                     continue;
                  }

                  CrawlTrap var65 = this;
                  Helper98 var66 = var65.helper98;
                  CrawlTrap var180 = this;
                  Config var181 = var180.y;
                  Object var182 = var181.getValue();
                  Number var183 = (Number)var182;
                  boolean var67 = var66.method1912(var183);
                  if (!var67) {
                     continue;
                  }
               } else {
                  CrawlTrap var291 = this;
                  Helper98 var292 = var291.helper98;
                  CrawlTrap var296 = this;
                  Config var297 = var296.y;
                  Object var298 = var297.getValue();
                  Number var299 = (Number)var298;
                  boolean var293 = var292.method1912(var299);
                  if (!var293) {
                     continue;
                  }
               }

               BlockPos var19 = var18.getBlockPos().up();
               ClientWorld var72 = MINECRAFTCLIENT.world;
               BlockPos var184 = var19;
               BlockState var20 = var72.getBlockState(var184);
               if (!var20.isReplaceable()) {
                  if (var20.getBlock() instanceof TrapdoorBlock) {
                     BlockState var79 = var20;
                     BooleanProperty var185 = TrapdoorBlock.OPEN;
                     if (!var79.get(var185)) {
                        Direction var21 = Helper144.method932(var19);
                        if (var21 == null) {
                           return;
                        }

                        BlockPos var86 = var19;
                        Direction var186 = var21;
                        boolean var220 = this.config11.getValue();
                        boolean var87 = Helper144.method1209(var86, var186, var220);
                        this.helper98.execute1919();
                        this.flag = true;
                     }
                  }
               } else if (!var18.isCrawling()) {
                  if (this.config12.getValue()) {
                     Entity var98 = var18;
                     Box var189 = var18.getBoundingBox();
                     if (Helper138.method2146(var98, var189)) {
                        continue;
                     }
                  }

                  if (this.config10.getValue()) {
                     Manager16 var105 = Managers.manager16;
                     BlockPos var190 = var19;
                     if (var105.method696(var190)) {
                        continue;
                     }

                     BlockPos var221 = var19;
                     int var222 = var221.getX();
                     double var223 = var222;
                     BlockPos var6 = var19;
                     int var252 = var6.getY();
                     double var253 = var252;
                     double var9 = 0.8125;
                     double var255 = var253 + var9;
                     BlockPos var264 = var19;
                     int var265 = var264.getZ();
                     double var266 = var265;
                     BlockPos var11 = var19;
                     int var268 = var11.getX();
                     byte var12 = 1;
                     int var269 = var268 + var12;
                     double var270 = var269;
                     BlockPos var13 = var19;
                     int var272 = var13.getY();
                     byte var14 = 1;
                     int var273 = var272 + var14;
                     double var274 = var273;
                     BlockPos var15 = var19;
                     int var276 = var15.getZ();
                     byte var16 = 1;
                     int var277 = var276 + var16;
                     double var278 = var277;
                     Box var107 = new Box(var223, var255, var266, var270, var274, var278);
                     boolean var108 = method180(var107);
                     if (var108) {
                        continue;
                     }
                  } else {
                     BlockPos var300 = var19;
                     int var301 = var300.getX();
                     double var302 = var301;
                     BlockPos var282 = var19;
                     int var303 = var282.getY();
                     double var304 = var303;
                     double var283 = 0.8125;
                     double var305 = var304 + var283;
                     BlockPos var306 = var19;
                     int var307 = var306.getZ();
                     double var308 = var307;
                     BlockPos var284 = var19;
                     int var309 = var284.getX();
                     byte var285 = 1;
                     int var310 = var309 + var285;
                     double var311 = var310;
                     BlockPos var286 = var19;
                     int var312 = var286.getY();
                     byte var287 = 1;
                     int var313 = var312 + var287;
                     double var314 = var313;
                     BlockPos var288 = var19;
                     int var315 = var288.getZ();
                     byte var289 = 1;
                     int var316 = var315 + var289;
                     double var317 = var316;
                     Box var294 = new Box(var302, var305, var308, var311, var314, var317);
                     boolean var295 = method180(var294);
                     if (var295) {
                        continue;
                     }
                  }

                  ScreenHotbarEnum var246 = this.config2.getValue();
                  Helper112 var109 = new Helper112(var0 -> {
                     Item var2 = var0.getItem();
                     boolean var12x;
                     if (var2 instanceof BlockItem && ((BlockItem)var2).getBlock() instanceof TrapdoorBlock) {
                        var12x = true;
                     } else {
                        var12x = false;
                     }

                     return var12x;
                  }, var246);
                  Helper112 var280 = var109.getHelper1121968();
                  if (var280.isFlag84()) {
                     Vec3d var192 = var18.getEyePos();
                     Direction var22 = this.method935(var192);
                     if (var22 != null) {
                        BlockPos var116 = var19;
                        Direction var193 = var22;
                        BlockPos var23 = var116.offset(var193);
                        Vec3d var24 = var23.toCenterPos();
                        double var25 = var22.getOpposite().getVector().getZ() * 0.5;
                        double var27 = var22.getOpposite().getVector().getX() * 0.5;
                        Vec3d var136 = var24;
                        double var194 = var27;
                        double var7 = var25;
                        Vec3d var29 = var136.add(var194, 0.5, var7);
                        Vec3d var140 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var196 = var29;
                        double var141 = var140.distanceTo(var196);
                        double var234 = this.config9.getValue();
                        if (var141 <= var234) {
                           CopyOnWriteArrayList var144 = Helper144.COPYONWRITEARRAYLIST;
                           BlockPos var198 = var18.getBlockPos();
                           boolean var145 = var144.add(var198);
                           PlaceEcho var30 = PlaceEcho.getPlaceEchoModule1726();
                           if (var30 != null && var30.isFlag84()) {
                              PlaceEcho var150 = var30;
                              BlockPos var200 = var18.getBlockPos();
                              var150.setValue943(var200);
                           }

                           int var31 = Managers.manager6.method77();
                           Helper112 var153 = var280;
                           int var201 = var31;
                           var153.setValue83(var201);
                           BlockPos var154 = var23;
                           Direction var203 = var22.getOpposite();
                           Hand var236 = Hand.MAIN_HAND;
                           boolean var261 = this.config11.getValue();
                           Helper144.method2179(var154, var203, var236, true, var261);
                           if (this.config11.getValue()) {
                              float[] var32 = Helper110.method1962(var29);
                              float var163 = var32[0];
                              float var206 = var32[1];
                              Helper110.method755(var163, var206);
                           }

                           Vec3d var238 = var29;
                           Direction var251 = var22.getOpposite();
                           BlockPos var262 = var23;
                           BlockHitResult var164 = new BlockHitResult(var238, var251, var262, false);
                           BlockHitResult var281 = var164;
                           Managers.singleplayerManager.setValue614(var1x -> {
                              Hand var3 = Hand.MAIN_HAND;
                              return new PlayerInteractBlockC2SPacket(var3, var281, var1x);
                           });
                           if (this.config11.getValue()) {
                              Helper110.execute52();
                           }

                           NormalPacketEnum6 var171 = Helper144.normalPacketEnum61;
                           Hand var209 = Hand.MAIN_HAND;
                           var171.swing(var209);
                           ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).hookSetItemUseCooldown(4);
                           Helper112 var174 = var280;
                           int var211 = var31;
                           var174.setValue199(var211);
                           this.helper98.execute1919();
                           this.flag = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Direction method935(Vec3d var1) {
      double var79 = var1.getX();
      double var100 = var1.getY();
      double var119 = var1.getZ();
      Mutable var2 = new Mutable(var79, var100, var119);
      Mutable var14 = var2;
      double var15 = 1.7976931348623157E308;
      Direction var17 = null;
      Direction[] var18 = Direction.values();
      int var19 = var18.length;
      int var20 = 0;

      while (true) {
         int var35 = var20;
         int var69 = var19;
         if (var35 >= var69) {
            return var17;
         }

         Direction[] var36 = var18;
         int var70 = var20;
         Direction var21 = var36[var70];
         Direction var38 = var21;
         Direction var71 = Direction.UP;
         if (var38 != var71) {
            Direction var39 = var21;
            Direction var72 = Direction.DOWN;
            if (var39 != var72) {
               Mutable var40 = var14;
               Direction var73 = var21;
               BlockPos var22 = var40.offset(var73);
               Helper127 var42 = Helper144.helper127;
               BlockPos var74 = var22;
               Direction var82 = var21.getOpposite();
               if (var42.method1485(var74, var82)) {
                  ClientWorld var45 = MINECRAFTCLIENT.world;
                  BlockPos var75 = var22;
                  BlockState var23 = var45.getBlockState(var75);
                  label36:
                  if (!var23.isReplaceable()) {
                     BlockState var49 = var23;
                     BlockPos var76 = var22;
                     Box var24;
                     if (Helper133.method2101(var49, var76)) {
                        if (!MINECRAFTCLIENT.player.isSneaking()) {
                           break label36;
                        }

                        Direction var83 = var21;
                        int var84 = var83.getOffsetX();
                        double var85 = var84;
                        double var102 = 0.5;
                        double var87 = var85 * var102;
                        Mutable var104 = var14;
                        int var105 = var104.getX();
                        double var106 = var105;
                        double var89 = var87 + var106;
                        double var108 = 0.5;
                        double var91 = var89 + var108;
                        Mutable var110 = var14;
                        int var111 = var110.getY();
                        double var112 = var111;
                        Direction var121 = var21;
                        int var122 = var121.getOffsetZ();
                        double var123 = var122;
                        double var6 = 0.5;
                        double var125 = var123 * var6;
                        Mutable var136 = var14;
                        int var137 = var136.getZ();
                        double var138 = var137;
                        double var127 = var125 + var138;
                        double var140 = 0.5;
                        double var129 = var127 + var140;
                        Direction var142 = var21;
                        int var143 = var142.getOffsetX();
                        double var144 = var143;
                        double var8 = 0.3125;
                        double var146 = var144 * var8;
                        Mutable var159 = var14;
                        int var160 = var159.getX();
                        double var161 = var160;
                        double var148 = var146 + var161;
                        double var163 = 0.5;
                        double var150 = var148 + var163;
                        Mutable var165 = var14;
                        int var166 = var165.getY();
                        byte var10 = 1;
                        int var167 = var166 + var10;
                        double var168 = var167;
                        Direction var11 = var21;
                        int var177 = var11.getOffsetZ();
                        double var178 = var177;
                        double var12 = 0.3125;
                        double var180 = var178 * var12;
                        Mutable var193 = var14;
                        int var194 = var193.getZ();
                        double var195 = var194;
                        double var182 = var180 + var195;
                        double var197 = 0.5;
                        double var184 = var182 + var197;
                        Box var54 = new Box(var91, var112, var129, var150, var168, var184);
                        var24 = var54;
                        Vec3d var93 = var1;
                        double var94 = var93.getX();
                        double var114 = 0.27;
                        double var96 = var94 - var114;
                        Vec3d var116 = var1;
                        double var117 = var116.getY();
                        Vec3d var131 = var1;
                        double var132 = var131.getZ();
                        double var152 = 0.27;
                        double var134 = var132 - var152;
                        Vec3d var154 = var1;
                        double var155 = var154.getX();
                        double var170 = 0.27;
                        double var157 = var155 + var170;
                        Vec3d var172 = var1;
                        double var173 = var172.getY();
                        double var186 = 1.8;
                        double var175 = var173 - var186;
                        Vec3d var188 = var1;
                        double var189 = var188.getZ();
                        double var199 = 0.27;
                        double var191 = var189 + var199;
                        Box var55 = new Box(var96, var117, var134, var157, var175, var191);
                        Box var25 = var55;
                        Box var56 = var24;
                        Box var77 = var25;
                        boolean var57 = var56.intersects(var77);
                        if (!var57) {
                           break label36;
                        }
                     } else {
                        Direction var212 = var21;
                        int var213 = var212.getOffsetX();
                        double var214 = var213;
                        double var221 = 0.5;
                        double var215 = var214 * var221;
                        Mutable var222 = var14;
                        int var223 = var222.getX();
                        double var224 = var223;
                        double var216 = var215 + var224;
                        double var225 = 0.5;
                        double var217 = var216 + var225;
                        Mutable var226 = var14;
                        int var227 = var226.getY();
                        double var228 = var227;
                        Direction var232 = var21;
                        int var233 = var232.getOffsetZ();
                        double var234 = var233;
                        double var201 = 0.5;
                        double var235 = var234 * var201;
                        Mutable var241 = var14;
                        int var242 = var241.getZ();
                        double var243 = var242;
                        double var236 = var235 + var243;
                        double var244 = 0.5;
                        double var237 = var236 + var244;
                        Direction var245 = var21;
                        int var246 = var245.getOffsetX();
                        double var247 = var246;
                        double var202 = 0.3125;
                        double var248 = var247 * var202;
                        Mutable var255 = var14;
                        int var256 = var255.getX();
                        double var257 = var256;
                        double var249 = var248 + var257;
                        double var258 = 0.5;
                        double var250 = var249 + var258;
                        Mutable var259 = var14;
                        int var260 = var259.getY();
                        byte var203 = 1;
                        int var261 = var260 + var203;
                        double var262 = var261;
                        Direction var204 = var21;
                        int var267 = var204.getOffsetZ();
                        double var268 = var267;
                        double var205 = 0.3125;
                        double var269 = var268 * var205;
                        Mutable var276 = var14;
                        int var277 = var276.getZ();
                        double var278 = var277;
                        double var270 = var269 + var278;
                        double var279 = 0.5;
                        double var271 = var270 + var279;
                        Box var207 = new Box(var217, var228, var237, var250, var262, var271);
                        var24 = var207;
                        Vec3d var218 = var1;
                        double var219 = var218.getX();
                        double var229 = 0.27;
                        double var220 = var219 - var229;
                        Vec3d var230 = var1;
                        double var231 = var230.getY();
                        Vec3d var238 = var1;
                        double var239 = var238.getZ();
                        double var251 = 0.27;
                        double var240 = var239 - var251;
                        Vec3d var252 = var1;
                        double var253 = var252.getX();
                        double var263 = 0.27;
                        double var254 = var253 + var263;
                        Vec3d var264 = var1;
                        double var265 = var264.getY();
                        double var272 = 1.8;
                        double var266 = var265 - var272;
                        Vec3d var273 = var1;
                        double var274 = var273.getZ();
                        double var280 = 0.27;
                        double var275 = var274 + var280;
                        Box var208 = new Box(var220, var231, var240, var254, var266, var275);
                        Box var206 = var208;
                        Box var209 = var24;
                        Box var211 = var206;
                        boolean var210 = var209.intersects(var211);
                        if (!var210) {
                           break label36;
                        }
                     }

                     double var26 = var24.getCenter().distanceTo(var1);
                     double var62 = var26;
                     double var98 = var15;
                     if (var62 < var98) {
                        var15 = var26;
                        var17 = var21;
                     }
                  }
               }
            }
         }

         var20++;
      }
   }

   public static boolean method180(Box var0) {
      ClientWorld var7 = MINECRAFTCLIENT.world;
      Object var2 = null;

      for (Entity var6 : var7.getOtherEntities((Entity)var2, var0, var0x -> {
         boolean var3;
         if (!var0x.isSpectator()) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      })) {
         if (var6.isAlive()
            && !(var6 instanceof ItemEntity)
            && !(var6 instanceof ExperienceOrbEntity)
            && !(var6 instanceof ExperienceBottleEntity)
            && !(var6 instanceof ArrowEntity)
            && !(var6 instanceof ItemFrameEntity)) {
            Box var32 = var6.getBoundingBox();
            if (var0.intersects(var32)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isFlag764() {
      return this.flag;
   }
}
