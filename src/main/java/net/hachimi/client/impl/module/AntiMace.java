package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BlocksWebEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ClosestAngleLowestDistanceEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AntiMace extends Toggle {
   private static final double DOUBLEVAL = -0.08;
   private static final double DOUBLEVAL1 = -3.92;
   private static final double DOUBLEVAL2 = 0.99;
   private static final double DOUBLEVAL3 = 0.98;
   private static final double DOUBLEVAL4 = 1.5;
   private static final double DOUBLEVAL5 = 0.01;
   private static final double DOUBLEVAL6 = 0.1;
   private static final int INTVAL = 22;
   private static final double DOUBLEVAL7 = 9.0;
   private static final double DOUBLEVAL8 = 14.0;
   Config<BlocksWebEnum> config9;
   Config<Double> config10;
   Config<ClosestAngleLowestDistanceEnum> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<ScreenHotbarEnum> config15;
   Config<Boolean> config16;
   Config<Boolean> z;
   Config<Integer> y;
   Config<Integer> x;
   Config<Integer> w;
   Config<Boolean> v;
   Config<Boolean> u;
   Config<Boolean> t;
   Config<LinesSidesEnum> s;
   Config<Color> r;
   Config<Color> q;
   private PlayerEntity p;
   private Vec3d o;
   private final List<BlockPos> n;
   private final Map<UUID, Vec3d> m;
   private final Map<UUID, Vec3d> l;
   private final Map<UUID, Long> k;
   private final Map<UUID, Integer> j;
   private final Set<UUID> i;

   public AntiMace() {
      super("AntiMace", "Predicts mace attackers and answers with blocks or cobweb placements", COMBATMISCEnum.COMBAT);
      BlocksWebEnum var193 = BlocksWebEnum.Blocks;
      BlocksWebEnum[] var258 = BlocksWebEnum.values();
      EnumConfig var83 = new EnumConfig<>("Mode", "How to answer the predicted mace attack", var193, var258);
      Config var40 = this.register(var83);
      this.config9 = var40;
      Double var198 = 1.0;
      Double var262 = 4.5;
      Double var296 = 8.0;
      NumberConfig var84 = new NumberConfig<>("PlaceRange", "Max distance to the predicted point to activate", var198, var262, var296);
      Config var42 = this.register(var84);
      this.config10 = var42;
      ClosestAngleLowestDistanceEnum var201 = ClosestAngleLowestDistanceEnum.ClosestAngle;
      ClosestAngleLowestDistanceEnum[] var264 = ClosestAngleLowestDistanceEnum.values();
      EnumConfig var85 = new EnumConfig<>("Priority", "How to select the player to target", var201, var264);
      Config var44 = this.register(var85);
      this.config11 = var44;
      Boolean var205 = true;
      BooleanConfig var86 = new BooleanConfig("OnlyAbove", "Only target players above you", var205);
      Config var46 = this.register(var86);
      this.config12 = var46;
      Boolean var209 = true;
      BooleanConfig var87 = new BooleanConfig("RequireMace", "Require the target to be holding a mace", var209);
      Config var48 = this.register(var87);
      this.config13 = var48;
      Boolean var213 = true;
      BooleanConfig var88 = new BooleanConfig("PauseEat", "Pause while using an item", var213);
      Config var50 = this.register(var88);
      this.config14 = var50;
      ScreenHotbarEnum var216 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var269 = ScreenHotbarEnum.values();
      EnumConfig var89 = new EnumConfig<>("Swap", "Slot swap mode", var216, var269);
      Config var52 = this.register(var89);
      this.config15 = var52;
      Boolean var220 = true;
      BooleanConfig var90 = new BooleanConfig("Rotate", "Rotate toward placements", var220);
      Config var54 = this.register(var90);
      this.config16 = var54;
      Boolean var224 = true;
      BooleanConfig var91 = new BooleanConfig("Prediction", "Use forward physics simulation", var224);
      Config var56 = this.register(var91);
      this.z = var56;
      Integer var228 = 0;
      Integer var274 = 7;
      Integer var298 = 20;
      NumberConfig var92 = new NumberConfig<>("FallPredTicks", "Ticks to simulate ahead while falling", var228, var274, var298, () -> {
         boolean var10;
         if (this.z.getValue()) {
            Object var9 = this.config9.getValue();
            BlocksWebEnum var2 = BlocksWebEnum.Blocks;
            if (var9 == var2) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var58 = this.register(var92);
      this.y = var58;
      Integer var232 = 0;
      Integer var277 = 7;
      Integer var300 = 20;
      NumberConfig var93 = new NumberConfig<>("ElytraPredTicks", "Ticks to simulate ahead while elytra flying", var232, var277, var300, () -> {
         if (this.z.getValue()) {
            Object var9 = this.config9.getValue();
            BlocksWebEnum var2 = BlocksWebEnum.Blocks;
            if (var9 == var2) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var10 = false;
         return var10;
      });
      Config var60 = this.register(var93);
      this.x = var60;
      Integer var236 = 1;
      Integer var280 = 30;
      Integer var302 = 80;
      NumberConfig var94 = new NumberConfig<>("LandingPredTicks", "Max ticks to simulate cobweb landing", var236, var280, var302, () -> {
         if (this.z.getValue()) {
            Object var9 = this.config9.getValue();
            BlocksWebEnum var2 = BlocksWebEnum.Web;
            if (var9 == var2) {
               boolean var12 = true;
               return var12;
            }
         }

         boolean var11 = false;
         return var11;
      });
      Config var62 = this.register(var94);
      this.w = var62;
      Boolean var240 = true;
      BooleanConfig var95 = new BooleanConfig("WebPingSync", "Expand cobweb simulation using ping", var240, () -> {
         boolean var11;
         if (this.z.getValue()) {
            Object var9 = this.config9.getValue();
            BlocksWebEnum var2 = BlocksWebEnum.Web;
            if (var9 == var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var64 = this.register(var95);
      this.v = var64;
      Boolean var244 = true;
      BooleanConfig var96 = new BooleanConfig("WebTpsSync", "Expand cobweb simulation when below 20 TPS", var244, () -> {
         boolean var11;
         if (this.z.getValue()) {
            Object var9 = this.config9.getValue();
            BlocksWebEnum var2 = BlocksWebEnum.Web;
            if (var9 == var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var66 = this.register(var96);
      this.u = var66;
      Boolean var248 = true;
      BooleanConfig var97 = new BooleanConfig("Render", "Render predicted place position and placed blocks", var248);
      Config var68 = this.register(var97);
      this.t = var68;
      LinesSidesEnum var251 = LinesSidesEnum.Both;
      LinesSidesEnum[] var289 = LinesSidesEnum.values();
      EnumConfig var98 = new EnumConfig<>("Shape", "How shapes are rendered", var251, var289, () -> this.t.getValue());
      Config var70 = this.register(var98);
      this.s = var70;
      Color var254 = new Color(255, 140, 0, 35);
      ColorConfig var99 = new ColorConfig("PredictColor", "Predicted place point color", var254, () -> this.t.getValue());
      Config var72 = this.register(var99);
      this.r = var72;
      Color var257 = new Color(0, 200, 255, 35);
      ColorConfig var100 = new ColorConfig("PlacementColor", "Color of placed blocks", var257, () -> this.t.getValue());
      Config var74 = this.register(var100);
      this.q = var74;
      ArrayList var75 = new ArrayList();
      this.n = var75;
      ConcurrentHashMap var76 = new ConcurrentHashMap();
      this.m = var76;
      ConcurrentHashMap var77 = new ConcurrentHashMap();
      this.l = var77;
      ConcurrentHashMap var78 = new ConcurrentHashMap();
      this.k = var78;
      ConcurrentHashMap var79 = new ConcurrentHashMap();
      this.j = var79;
      HashSet var80 = new HashSet();
      this.i = var80;
   }

   @Override
   public void execute54() {
      this.execute59();
   }

   @Override
   public void onDisable() {
      this.execute59();
   }

   private void execute59() {
      Object var2 = null;
      this.p = (PlayerEntity)var2;
      Object var16 = null;
      this.o = (Vec3d)var16;
      this.n.clear();
      this.m.clear();
      this.l.clear();
      this.k.clear();
      this.j.clear();
      this.i.clear();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player != null) {
            if (var1.getPacket417() instanceof PlaySoundS2CPacket var7) {
               Object var24 = var7.getSound().value();
               SoundEvent var3 = SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH;
               if (var24 == var3) {
                  double var77 = var7.getX();
                  double var85 = var7.getY();
                  double var87 = var7.getZ();
                  Vec3d var25 = new Vec3d(var77, var85, var87);
                  Vec3d var89 = var25;

                  for (PlayerEntity var11 : MINECRAFTCLIENT.world.getPlayers()) {
                     PlayerEntity var35 = var11;
                     ClientPlayerEntity var67 = MINECRAFTCLIENT.player;
                     if (var35 != var67) {
                        PlayerEntity var36 = var11;
                        Vec3d var68 = var89;
                        if (var36.squaredDistanceTo(var68) <= 9.0) {
                           Map var41 = this.j;
                           UUID var70 = var11.getUuid();
                           Integer var82 = 22;
                           Object var42 = var41.put(var70, var82);
                        }
                     }
                  }
               }
            } else if (var1.getPacket417() instanceof EntityTrackerUpdateS2CPacket var8) {
               ClientWorld var50 = MINECRAFTCLIENT.world;
               int var72 = var8.id();
               Entity var91 = var50.getEntityById(var72);
               if (var91 instanceof FireworkRocketEntity && ((FireworkRocketEntity)var91).getOwner() instanceof PlayerEntity var93) {
                  PlayerEntity var62 = var93;
                  ClientPlayerEntity var74 = MINECRAFTCLIENT.player;
                  if (var62 != var74) {
                     Map var64 = this.j;
                     UUID var76 = var93.getUuid();
                     Integer var84 = 22;
                     Object var65 = var64.put(var76, var84);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            long var8;
            Iterator var10;
            if (this.config14.getValue()) {
               if (MINECRAFTCLIENT.player.isUsingItem()) {
                  return;
               }

               AntiMace var28 = this;
               List var29 = var28.n;
               var29.clear();
               AntiMace var30 = this;
               Set var31 = var30.i;
               var31.clear();
               MinecraftClient var32 = MINECRAFTCLIENT;
               ClientWorld var33 = var32.world;
               long var34 = var33.getTime();
               var8 = var34;
               MinecraftClient var36 = MINECRAFTCLIENT;
               ClientWorld var37 = var36.world;
               List var38 = var37.getPlayers();
               Iterator var39 = var38.iterator();
               var10 = var39;
            } else {
               AntiMace var259 = this;
               List var260 = var259.n;
               var260.clear();
               AntiMace var261 = this;
               Set var262 = var261.i;
               var262.clear();
               MinecraftClient var263 = MINECRAFTCLIENT;
               ClientWorld var264 = var263.world;
               long var265 = var264.getTime();
               var8 = var265;
               MinecraftClient var266 = MINECRAFTCLIENT;
               ClientWorld var267 = var266.world;
               List var268 = var267.getPlayers();
               Iterator var269 = var268.iterator();
               var10 = var269;
            }

            while (var10.hasNext()) {
               PlayerEntity var252 = (PlayerEntity)var10.next();
               PlayerEntity var104 = var252;
               ClientPlayerEntity var176 = MINECRAFTCLIENT.player;
               if (var104 != var176 && var252.isAlive() && !var252.isSpectator()) {
                  UUID var253 = var252.getUuid();
                  Set var112 = this.i;
                  UUID var177 = var253;
                  boolean var113 = var112.add(var177);
                  Map var115 = this.m;
                  UUID var178 = var253;
                  Vec3d var254 = (Vec3d)var115.get(var178);
                  Map<UUID, Long> var119 = this.k;
                  UUID var179 = var253;
                  Long var205 = var8 - 1L;
                  long var255 = var119.getOrDefault(var179, var205);
                  long var206 = var8;
                  long var236 = var255;
                  long var208 = var206 - var236;
                  long var257 = Math.max(1L, var208);
                  if (var254 != null) {
                     Map var130 = this.l;
                     UUID var180 = var253;
                     Vec3d var211 = var252.getPos();
                     Vec3d var228 = var254;
                     Vec3d var212 = var211.subtract(var228);
                     double var249 = var257;
                     double var231 = 1.0 / var249;
                     Vec3d var213 = var212.multiply(var231);
                     Object var131 = var130.put(var180, var213);
                  } else {
                     Map var142 = this.l;
                     UUID var184 = var253;
                     Vec3d var221 = var252.getVelocity();
                     Object var143 = var142.put(var184, var221);
                  }

                  Map var133 = this.m;
                  UUID var181 = var253;
                  Vec3d var215 = var252.getPos();
                  Object var134 = var133.put(var181, var215);
                  Map var136 = this.k;
                  UUID var182 = var253;
                  Long var218 = var8;
                  Object var137 = var136.put(var182, var218);
                  Map<UUID, Integer> var139 = this.j;
                  UUID var183 = var253;
                  Object var140 = var139.computeIfPresent(var183, (var0, var1x) -> {
                     Integer var5;
                     if (var1x > 1) {
                        var5 = var1x - 1;
                     } else {
                        var5 = null;
                     }

                     return var5;
                  });
               }
            }

            Set var44 = this.m.keySet();
            Set var144 = this.i;
            boolean var45 = var44.retainAll(var144);
            Set var48 = this.l.keySet();
            Set var146 = this.i;
            boolean var49 = var48.retainAll(var146);
            Set var52 = this.k.keySet();
            Set var148 = this.i;
            boolean var53 = var52.retainAll(var148);
            PlayerEntity var150 = this.getPlayerEntity580();
            this.p = var150;
            if (this.p == null) {
               Object var151 = null;
               this.o = (Vec3d)var151;
            } else {
               PlayerEntity var153 = this.p;
               Vec3d var251 = this.method923(var153);
               Vec3d var154 = var251;
               this.o = var154;
               if (var251 != null) {
                  Vec3d var64 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var155 = var251;
                  double var65 = var64.distanceTo(var155);
                  double var188 = this.config10.getValue();
                  if (!(var65 > var188)) {
                     BlockPos var11 = BlockPos.ofFloored(var251);
                     BlocksWebEnum var159 = this.config9.getValue();
                     Item var12 = this.method927(var159);
                     if (var12 != null) {
                        Object var75 = this.config9.getValue();
                        BlocksWebEnum var160 = BlocksWebEnum.Web;
                        List<BlockPos> var100;
                        if (var75 == var160) {
                           BlockPos var99 = var11;
                           BlockPos var174 = var11.up();
                           var100 = List.of(var99, var174);
                        } else {
                           BlockPos var76 = var11;
                           BlockPos var162 = var11.down();
                           BlockPos var193 = MINECRAFTCLIENT.player.getBlockPos().up(2);
                           var100 = List.of(var76, var162, var193);
                        }

                        for (BlockPos var15 : var100) {
                           Vec3d var86 = MINECRAFTCLIENT.player.getEyePos();
                           Vec3d var164 = var15.toCenterPos();
                           double var87 = var86.distanceTo(var164);
                           double var198 = this.config10.getValue();
                           if (!(var87 > var198)) {
                              BlockPos var200 = var15;
                              Item var222 = var12;
                              ScreenHotbarEnum var240 = this.config15.getValue();
                              Helper126 var90 = new Helper126(var200, var222, false, var240);
                              Helper126 var91 = var90;
                              double var169 = this.config10.getValue();
                              boolean var227 = this.config16.getValue();
                              double var245 = this.config10.getValue();
                              if (var91.method2071(var169, var227, true, var245)) {
                                 List var94 = this.n;
                                 BlockPos var171 = var15;
                                 boolean var95 = var94.add(var171);
                                 Object var98 = this.config9.getValue();
                                 BlocksWebEnum var172 = BlocksWebEnum.Web;
                                 if (var98 == var172) {
                                    return;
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

   private PlayerEntity getPlayerEntity580() {
      ArrayList<PlayerEntity> var1 = new ArrayList<>();
      ArrayList<PlayerEntity> var6 = var1;

      for (PlayerEntity var8 : MINECRAFTCLIENT.world.getPlayers()) {
         PlayerEntity var25 = var8;
         ClientPlayerEntity var60 = MINECRAFTCLIENT.player;
         if (var25 != var60 && var8.isAlive() && !var8.isSpectator()) {
            MsgManager var30 = Managers.msgManager;
            String var63 = var8.getName().getString();
            if (!var30.method56(var63)) {
               ClientPlayerEntity var33 = MINECRAFTCLIENT.player;
               PlayerEntity var64 = var8;
               if (!(var33.distanceTo(var64) > 14.0)) {
                  label37: {
                     if (this.config12.getValue()) {
                        double var44 = var8.getY();
                        double var71 = MINECRAFTCLIENT.player.getY() + 0.5;
                        if (var44 <= var71) {
                           continue;
                        }

                        AntiMace var47 = this;
                        Config var48 = var47.config13;
                        Object var49 = var48.getValue();
                        Boolean var50 = (Boolean)var49;
                        boolean var51 = var50;
                        if (!var51) {
                           break label37;
                        }
                     } else {
                        AntiMace var73 = this;
                        Config var74 = var73.config13;
                        Object var75 = var74.getValue();
                        Boolean var76 = (Boolean)var75;
                        boolean var77 = var76;
                        if (!var77) {
                           break label37;
                        }
                     }

                     PlayerEntity var65 = var8;
                     if (this.method566(var65)) {
                        ArrayList<PlayerEntity> var54 = var6;
                        PlayerEntity var66 = var8;
                        boolean var55 = var54.add(var66);
                     }
                     continue;
                  }

                  ArrayList<PlayerEntity> var78 = var6;
                  PlayerEntity var80 = var8;
                  boolean var79 = var78.add(var80);
               }
            }
         }
      }

      if (var6.isEmpty()) {
         return null;
      }

      var6.sort((var1x, var2) -> {
         int var29;
         switch ((ClosestAngleLowestDistanceEnum)this.config11.getValue()) {
            case ClosestAngle:
               float var17 = Helper110.method1427(var1x.getEyePos());
               float var34 = MINECRAFTCLIENT.player.getYaw();
               float var6x = MathHelper.angleBetween(var17, var34);
               float var21 = Helper110.method1427(var2.getEyePos());
               float var37 = MINECRAFTCLIENT.player.getYaw();
               float var7 = MathHelper.angleBetween(var21, var37);
               float var24 = Math.abs(var6x);
               float var39 = Math.abs(var7);
               var29 = Float.compare(var24, var39);
               break;
            case LowestDistance:
               double var27 = MINECRAFTCLIENT.player.squaredDistanceTo(var1x);
               double var43 = MINECRAFTCLIENT.player.squaredDistanceTo(var2);
               var29 = Double.compare(var27, var43);
               break;
            case LowestHealth:
               float var14 = var1x.getHealth();
               float var31 = var2.getHealth();
               var29 = Float.compare(var14, var31);
               break;
            default:
               Object var4 = null;
               Object var5 = null;
               MatchException var12 = new MatchException((String)var4, (Throwable)var5);
               throw var12;
         }

         return var29;
      });
      return (PlayerEntity)var6.get(0);
   }

   private Vec3d method923(PlayerEntity var1) {
      if (!this.z.getValue()) {
         return var1.getPos();
      }

      Map<UUID, Vec3d> var17 = this.l;
      UUID var60 = var1.getUuid();
      Vec3d var77 = var1.getVelocity();
      Vec3d var7 = var17.getOrDefault(var60, var77);
      Object var22 = this.config9.getValue();
      BlocksWebEnum var61 = BlocksWebEnum.Web;
      if (var22 == var61) {
         int var8 = this.w.getValue();
         if (this.v.getValue()) {
            int var42 = var8;
            int var85 = Math.round(Managers.singleplayerManager.method76() / 50.0F);
            int var69 = Math.min(10, var85);
            var8 = var42 + var69;
         }

         if (this.u.getValue()) {
            float var71 = Managers.manager4.method366();
            float var9 = Math.max(5.0F, var71);
            if (var9 < 20.0F) {
               float var54 = var8;
               float var86 = var9;
               float var74 = 20.0F / var86;
               var8 = Math.round(var54 * var74);
            }
         }

         Vec3d var76 = var1.getPos();
         Vec3d var87 = var7;
         int var103 = var8;
         return this.method924(var76, var87, var103, true);
      } else if (var1.isFallFlying()) {
         Map var26 = this.j;
         UUID var63 = var1.getUuid();
         Vec3d var59;
         if (var26.containsKey(var63)) {
            Vec3d var78 = var7;
            int var91 = this.x.getValue();
            var59 = this.method926(var1, var78, var91);
         } else {
            Vec3d var79 = var7;
            int var96 = this.x.getValue();
            var59 = this.method925(var1, var79, var96);
         }

         return var59;
      } else {
         Vec3d var67 = var1.getPos();
         Vec3d var80 = var7;
         int var101 = this.y.getValue();
         return this.method924(var67, var80, var101, false);
      }
   }

   private Vec3d method924(Vec3d var1, Vec3d var2, int var3, boolean var4) {
      Vec3d var13 = var1;
      Vec3d var14 = var2;
      int var15 = 0;

      while (var15 < var3) {
         double var31 = var14.x * 0.99;
         double var49 = (var14.y + -0.08) * 0.98;
         double var41 = Math.max(-3.92, var49);
         double var54 = var14.z * 0.99;
         Vec3d var19 = new Vec3d(var31, var41, var54);
         var14 = var19;
         Vec3d var20 = var13;
         Vec3d var28 = var14;
         var13 = var20.add(var28);
         if (var4) {
            double var24 = var13.y;
            double var37 = MINECRAFTCLIENT.player.getY() + 0.5;
            if (var24 <= var37) {
               return var13;
            }

            var15++;
         } else {
            var15++;
         }
      }

      return var13;
   }

   private Vec3d method925(PlayerEntity var1, Vec3d var2, int var3) {
      Vec3d var18 = var1.getPos();
      Vec3d var19 = var2;
      Vec3d var20 = var1.getRotationVector();

      for (int var21 = 0; var21 < var3; var21++) {
         double var41 = var20.x;
         double var141 = var20.z;
         double var22 = Math.hypot(var41, var141);
         double var46 = var19.x;
         double var144 = var19.z;
         double var24 = Math.hypot(var46, var144);
         double var26 = Math.cos(Math.toRadians(var1.getPitch()));
         double var58 = var26;
         double var146 = var26;
         double var28 = var58 * var146;
         double var63 = var19.y;
         double var244 = var28 * 0.75;
         double var208 = 1.0 - var244;
         double var150 = -0.08 * var208;
         double var30 = var63 + var150;
         if (var30 < 0.0 && var22 > 0.0) {
            double var75 = var30 * -0.1;
            double var158 = var28;
            double var32 = var75 * var158;
            double var79 = var30;
            double var160 = var32;
            var30 = var79 + var160;
            Vec3d var83 = var19;
            double var113 = var20.x;
            double var7 = var32;
            double var115 = var113 * var7;
            double var187 = var22;
            double var117 = var115 / var187;
            double var218 = var20.z;
            double var14 = var32;
            double var220 = var218 * var14;
            double var253 = var22;
            double var222 = var220 / var253;
            var19 = var83.add(var117, 0.0, var222);
         }

         if (var1.getPitch() < 0.0F && var22 > 0.0) {
            double var91 = var24;
            double var172 = -Math.sin(Math.toRadians(var1.getPitch()));
            double var270 = var91 * var172 * 0.04;
            double var97 = var30;
            double var178 = var270 * 3.2;
            var30 = var97 + var178;
            Vec3d var101 = var19;
            double var123 = -var20.x;
            double var191 = var270;
            double var125 = var123 * var191;
            double var193 = var22;
            double var127 = var125 / var193;
            double var227 = -var20.z;
            double var255 = var270;
            double var229 = var227 * var255;
            double var257 = var22;
            double var231 = var229 / var257;
            var19 = var101.add(var127, 0.0, var231);
         }

         if (var22 > 0.0) {
            Vec3d var106 = var19;
            double var130 = var20.x;
            double var197 = var22;
            double var132 = var130 / var197;
            double var199 = var24;
            double var134 = var132 * var199;
            double var202 = var19.x;
            double var138 = (var134 - var202) * 0.1;
            double var234 = var20.z;
            double var259 = var22;
            double var236 = var234 / var259;
            double var261 = var24;
            double var238 = var236 * var261;
            double var264 = var19.z;
            double var242 = (var238 - var264) * 0.1;
            var19 = var106.add(var138, 0.0, var242);
         }

         double var185 = var19.x * 0.99;
         double var216 = var30 * 0.98;
         double var251 = var19.z * 0.99;
         Vec3d var108 = new Vec3d(var185, var216, var251);
         var19 = var108;
         Vec3d var109 = var18;
         Vec3d var140 = var19;
         var18 = var109.add(var140);
      }

      return var18;
   }

   private Vec3d method926(PlayerEntity var1, Vec3d var2, int var3) {
      Vec3d var21 = var1.getPos();
      Vec3d var22 = var2;
      Vec3d var23 = var1.getRotationVector();

      for (int var24 = 0; var24 < var3; var24++) {
         Vec3d var31 = var22;
         double var40 = var23.x * 0.1;
         double var52 = var23.x * 1.5;
         double var73 = var22.x;
         double var56 = (var52 - var73) * 0.5;
         double var42 = var40 + var56;
         double var61 = var23.y * 0.1;
         double var82 = var23.y * 1.5;
         double var103 = var22.y;
         double var86 = (var82 - var103) * 0.5;
         double var65 = var61 + var86 + 0.01;
         double var93 = var23.z * 0.1;
         double var112 = var23.z * 1.5;
         double var119 = var22.z;
         double var116 = (var112 - var119) * 0.5;
         double var95 = var93 + var116;
         Vec3d var123 = var31.add(var42, var65, var95);
         double var47 = var123.x * 0.99;
         double var70 = var123.y * 0.98;
         double var100 = var123.z * 0.99;
         Vec3d var33 = new Vec3d(var47, var70, var100);
         var22 = var33;
         Vec3d var34 = var21;
         Vec3d var44 = var22;
         var21 = var34.add(var44);
      }

      return var21;
   }

   private boolean method566(PlayerEntity var1) {
      ItemStack var8 = var1.getMainHandStack();
      boolean var7;
      if (!this.method499(var8)) {
         ItemStack var10 = var1.getOffHandStack();
         if (this.method499(var10)) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = true;
      }

      return var7;
   }

   private boolean method499(ItemStack var1) {
      boolean var8;
      if (var1 != null) {
         if (!var1.isEmpty()) {
            Item var3 = Items.MACE;
            if (var1.isOf(var3)) {
               var8 = true;
               return var8;
            }
         }

         var8 = false;
      } else {
         var8 = false;
      }

      return var8;
   }

   private Item method927(BlocksWebEnum var1) {
      BlocksWebEnum var3 = BlocksWebEnum.Web;
      if (var1 == var3) {
         return Items.COBWEB;
      }

      Item var4 = Items.OBSIDIAN;
      ScreenHotbarEnum var19 = this.config15.getValue();
      Helper112 var7 = new Helper112(var4, var19);
      if (var7.getHelper1121968().isFlag84()) {
         return Items.OBSIDIAN;
      }

      Item var16 = Items.CRYING_OBSIDIAN;
      ScreenHotbarEnum var23 = this.config15.getValue();
      Helper112 var11 = new Helper112(var16, var23);
      return var11.getHelper1121968().isFlag84() ? Items.CRYING_OBSIDIAN : Items.COBWEB;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.t.getValue()) {
         if (var1.helper6 != null) {
            if (this.o != null) {
               BlockPos var46 = BlockPos.ofFloored(this.o);
               Box var21 = new Box(var46);
               Box var9 = var21;
               Color var10 = this.r.getValue();
               Helper6 var27 = var1.helper6;
               Box var43 = var9;
               Color var47 = var10;
               int var65 = var10.getRed();
               int var67 = var10.getGreen();
               int var68 = var10.getBlue();
               Color var4 = new Color(var65, var67, var68, 255);
               LinesSidesEnum var58 = this.s.getValue();
               var27.method121(var43, var47, var4, var58);
            }

            Color var69 = this.q.getValue();
            int var49 = var69.getRed();
            int var52 = var69.getGreen();
            int var60 = var69.getBlue();
            Color var32 = new Color(var49, var52, var60, 255);
            Color var70 = var32;

            for (BlockPos var12 : this.n) {
               Helper6 var42 = var1.helper6;
               BlockPos var53 = var12;
               Box var44 = new Box(var53);
               Color var50 = var69;
               Color var54 = var70;
               LinesSidesEnum var64 = this.s.getValue();
               var42.method121(var44, var50, var54, var64);
            }
         }
      }
   }
}
