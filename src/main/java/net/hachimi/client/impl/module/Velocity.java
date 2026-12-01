package net.hachimi.client.impl.module;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.PlayerVelocityXInterface;
import net.hachimi.client.api.VelocityXInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.enums.NORMALGRIMEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientEvent7;
import net.hachimi.client.impl.event.ClientPlayerEntityOnPushOutOfBlocksEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityGetVelocityMultiplierEvent;
import net.hachimi.client.impl.event.EntityPushAwayFromEvent;
import net.hachimi.client.impl.event.EntitySetVelocityEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.PlayerEntityIsPushedByFluidsEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.Manager9;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.BundlePacketAccessor;
import net.hachimi.client.mixin.ClientWorldAccessor;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.Direction.AxisDirection;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockCollisionSpliterator;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;

public class Velocity extends Rotation {
   private static final int[] ARRAY;
   private static final double[] ARRAY1;
   private static final double DOUBLEVAL = 0.001;
   private static final DecimalFormat DECIMALFORMAT;
   private static Velocity velocityModule;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Config<NORMALGRIMEnum> config7;
   public final Config<Float> config8;
   public final Config<Float> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Integer> config14;
   public final Config<Integer> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Boolean> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<Boolean> r;
   private boolean q;
   private boolean p;
   public final Interface31 o;
   public final Interface31 n;

   public Velocity() {
      super("Velocity", "Reduces the amount of player knockback velocity", COMBATMISCEnum.MOVEMENT, 60);
      Boolean var196 = true;
      BooleanConfig var78 = new BooleanConfig("Knockback", "Removes player knockback velocity", var196);
      Config var36 = this.register(var78);
      this.config2 = var36;
      Boolean var200 = true;
      BooleanConfig var79 = new BooleanConfig("Explosion", "Removes player explosion velocity", var200);
      Config var38 = this.register(var79);
      this.config6 = var38;
      NORMALGRIMEnum var203 = NORMALGRIMEnum.NORMAL;
      NORMALGRIMEnum[] var270 = NORMALGRIMEnum.values();
      EnumConfig var80 = new EnumConfig<>("Mode", "The mode for velocity", var203, var270);
      Config var40 = this.register(var80);
      this.config7 = var40;
      Float var207 = 0.0F;
      Float var273 = 0.0F;
      Float var309 = 100.0F;
      NONEDEFAULTEnum var10 = NONEDEFAULTEnum.PERCENT;
      NumberConfig var81 = new NumberConfig<>("Horizontal", "How much horizontal knock-back to take", var207, var273, var309, var10, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.NORMAL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var42 = this.register(var81);
      this.config8 = var42;
      Float var211 = 0.0F;
      Float var276 = 0.0F;
      Float var311 = 100.0F;
      NONEDEFAULTEnum var316 = NONEDEFAULTEnum.PERCENT;
      NumberConfig var82 = new NumberConfig<>("Vertical", "How much vertical knock-back to take", var211, var276, var311, var316, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.NORMAL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var44 = this.register(var82);
      this.config9 = var44;
      Boolean var215 = false;
      BooleanConfig var83 = new BooleanConfig("ResetVelocity", "Reset velocity when get knockback velocity", var215, () -> {
         label27: {
            if (this.config8.getValue() == 0.0F) {
               if (this.config9.getValue() == 0.0F) {
                  boolean var18 = true;
                  return var18;
               }

               Velocity var14 = this;
               Config var15 = var14.config7;
               Object var16 = var15.getValue();
               NORMALGRIMEnum var20 = NORMALGRIMEnum.GRIM;
               if (var16 == var20) {
                  break label27;
               }
            } else {
               Velocity var21 = this;
               Config var22 = var21.config7;
               Object var23 = var22.getValue();
               NORMALGRIMEnum var24 = NORMALGRIMEnum.GRIM;
               if (var23 == var24) {
                  break label27;
               }
            }

            boolean var25 = false;
            return var25;
         }

         boolean var26 = true;
         return var26;
      });
      Config var46 = this.register(var83);
      this.config10 = var46;
      Boolean var219 = true;
      BooleanConfig var84 = new BooleanConfig("Static", "Works when you static", var219, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.GRIM;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var48 = this.register(var84);
      this.config11 = var48;
      Boolean var223 = false;
      BooleanConfig var85 = new BooleanConfig("GrimPacket", "Magic", var223, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.GRIM;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var50 = this.register(var85);
      this.config12 = var50;
      Boolean var227 = false;
      BooleanConfig var86 = new BooleanConfig("AllowLag", "Allow use the lag back to prevents velocity", var227, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.GRIM;
         boolean var11;
         if (var4 == var2 && this.config12.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var52 = this.register(var86);
      this.config13 = var52;
      Integer var231 = 0;
      Integer var291 = 50;
      Integer var313 = 200;
      NumberConfig var87 = new NumberConfig<>("LagPause", "How long does velocity pause during lag", var231, var291, var313, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.GRIM;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var54 = this.register(var87);
      this.config14 = var54;
      Integer var235 = 0;
      Integer var294 = 100;
      Integer var315 = 500;
      NumberConfig var88 = new NumberConfig<>("PearlPass", "How long does velocity work during phase", var235, var294, var315, () -> {
         Object var4 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.GRIM;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var56 = this.register(var88);
      this.z = var56;
      Boolean var239 = false;
      BooleanConfig var89 = new BooleanConfig("OnlyPhased", "Only prevents velocity in walls", var239);
      Config var58 = this.register(var89);
      this.y = var58;
      Boolean var243 = false;
      BooleanConfig var90 = new BooleanConfig("GroundOnly", "Only applies velocity in walls while on ground", var243, () -> this.y.getValue());
      Config var60 = this.register(var90);
      this.x = var60;
      Boolean var247 = false;
      BooleanConfig var91 = new BooleanConfig("Trapped", "Applies velocity while player head is trapped", var247, () -> this.y.getValue());
      Config var62 = this.register(var91);
      this.w = var62;
      Boolean var251 = false;
      BooleanConfig var92 = new BooleanConfig("NoRotation", "Fix your head", var251, () -> this.y.getValue());
      Config var64 = this.register(var92);
      this.v = var64;
      Boolean var255 = true;
      BooleanConfig var93 = new BooleanConfig("NoPush-Entities", "Prevents being pushed away from entities", var255);
      Config var66 = this.register(var93);
      this.u = var66;
      Boolean var259 = true;
      BooleanConfig var94 = new BooleanConfig("NoPush-Blocks", "Prevents being pushed out of blocks", var259);
      Config var68 = this.register(var94);
      this.t = var68;
      Boolean var263 = true;
      BooleanConfig var95 = new BooleanConfig("NoPush-Liquids", "Prevents being pushed by flowing liquids", var263);
      Config var70 = this.register(var95);
      this.s = var70;
      Boolean var267 = true;
      BooleanConfig var96 = new BooleanConfig("NoPush-Fishhook", "Prevents being pulled by fishing rod hooks", var267);
      Config var72 = this.register(var96);
      this.r = var72;
      Helper98 var73 = new Helper98();
      this.o = var73;
      Interface31 var75 = this.o;
      this.n = var75;
      velocityModule = this;
   }

   public static Velocity getVelocityModule1448() {
      return velocityModule;
   }

   public static boolean isFlag415() {
      boolean var6;
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var4 = MINECRAFTCLIENT.player;
         Box var8 = MINECRAFTCLIENT.player.getBoundingBox();
         if (method922(var4, var8)) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = false;
      }

      return var6;
   }

   public static boolean method922(Entity var0, Box var1) {
      BlockCollisionSpliterator var6 = method1459(MINECRAFTCLIENT.world, var0, var1, Velocity::method1458);

      while (var6.hasNext()) {
         if (!((VoxelShape)var6.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getModuleData() {
      Object var8 = this.config7.getValue();
      NORMALGRIMEnum var2 = NORMALGRIMEnum.NORMAL;
      if (var8 == var2) {
         Object[] var19 = new Object[2];
         DecimalFormat var5 = DECIMALFORMAT;
         Object var25 = this.config8.getValue();
         String var21 = var5.format(var25);
         var19[0] = var21;
         DecimalFormat var22 = DECIMALFORMAT;
         Object var28 = this.config9.getValue();
         String var23 = var22.format(var28);
         var19[1] = var23;
         return String.format("H:%s%%, V:%s%%", var19);
      } else {
         return this.config7.getValue().name();
      }
   }

   @Override
   public void onDisable() {
      if (this.q) {
         Object var14 = this.config7.getValue();
         NORMALGRIMEnum var2 = NORMALGRIMEnum.GRIM;
         if (var14 == var2 && MINECRAFTCLIENT.player != null) {
            SingleplayerManager var17 = Managers.singleplayerManager;
            double var30 = MINECRAFTCLIENT.player.getX();
            double var34 = MINECRAFTCLIENT.player.getY();
            double var41 = MINECRAFTCLIENT.player.getZ();
            float var44 = MINECRAFTCLIENT.player.lastYaw;
            float var46 = MINECRAFTCLIENT.player.lastPitch;
            boolean var48 = MINECRAFTCLIENT.player.isOnGround();
            Full var26 = new Full(var30, var34, var41, var44, var46, var48);
            var17.setValue612(var26);
            BlockPos var10 = this.getBlockPos406();
            if (var10 != null && MINECRAFTCLIENT.getNetworkHandler() != null) {
               ClientPlayNetworkHandler var24 = MINECRAFTCLIENT.getNetworkHandler();
               Action var32 = Action.STOP_DESTROY_BLOCK;
               BlockPos var4 = var10;
               Direction var39 = MINECRAFTCLIENT.player.getHorizontalFacing().getOpposite();
               PlayerActionC2SPacket var27 = new PlayerActionC2SPacket(var32, var4, var39);
               var24.sendPacket(var27);
            }
         }

         this.q = false;
      }
   }

   public boolean method1449(ExplosionS2CPacket var1) {
      if (!this.config6.getValue()) {
         return false;
      }

      label94: {
         label82: {
            label88: {
               label80: {
                  if (var1.getPlayerVelocityX() == 0.0F && var1.getPlayerVelocityZ() == 0.0F) {
                     if (var1.getPlayerVelocityY() == 0.0F) {
                        return false;
                     }

                     if (var1.getPlayerVelocityY() < 0.0F) {
                        if (MINECRAFTCLIENT.player.isOnGround()) {
                           return false;
                        }

                        Velocity var117 = this;
                        Config var118 = var117.y;
                        Object var119 = var118.getValue();
                        Boolean var120 = (Boolean)var119;
                        boolean var121 = var120;
                        if (!var121) {
                           break label88;
                        }
                        break label80;
                     }
                  }

                  Velocity var28 = this;
                  Config var29 = var28.y;
                  Object var30 = var29.getValue();
                  Boolean var31 = (Boolean)var30;
                  boolean var32 = var31;
                  if (!var32) {
                     break label88;
                  }
               }

               if (!isFlag415()) {
                  return false;
               }

               Velocity var35 = this;
               Config var36 = var35.config7;
               Object var37 = var36.getValue();
               NORMALGRIMEnum var77 = NORMALGRIMEnum.GRIM;
               if (var37 != var77) {
                  break label94;
               }
               break label82;
            }

            Velocity var122 = this;
            Config var123 = var122.config7;
            Object var124 = var123.getValue();
            NORMALGRIMEnum var132 = NORMALGRIMEnum.GRIM;
            if (var124 != var132) {
               break label94;
            }
         }

         int var93 = this.config14.getValue();
         if (!this.method686(var93)) {
            return false;
         }

         if (!isFlag415() && this.getBlockPos406() == null) {
            if (!this.config11.getValue()) {
               return false;
            }

            if (!getBoolean814()) {
               return false;
            }

            Velocity var130 = this;
            boolean var131 = var130.p;
            if (var131) {
               return true;
            }
         } else {
            Velocity var68 = this;
            boolean var69 = var68.p;
            if (var69) {
               return true;
            }
         }

         this.q = true;
         return true;
      }

      if (this.config8.getValue() == 0.0F) {
         if (this.config9.getValue() == 0.0F) {
            return true;
         }

         ExplosionS2CPacket var125 = var1;
         PlayerVelocityXInterface var126 = (PlayerVelocityXInterface)var125;
         PlayerVelocityXInterface var116 = var126;
         PlayerVelocityXInterface var127 = var116;
         ExplosionS2CPacket var133 = var1;
         float var134 = var133.getPlayerVelocityX();
         Velocity var114 = this;
         Config var142 = var114.config8;
         Object var143 = var142.getValue();
         Float var144 = (Float)var143;
         float var145 = var144;
         float var115 = 100.0F;
         float var146 = var145 / var115;
         float var135 = var134 * var146;
         var127.setPlayerVelocityX(var135);
         PlayerVelocityXInterface var128 = var116;
         ExplosionS2CPacket var136 = var1;
         float var137 = var136.getPlayerVelocityY();
         Velocity var147 = this;
         Config var148 = var147.config9;
         Object var149 = var148.getValue();
         Float var150 = (Float)var149;
         float var151 = var150;
         float var159 = 100.0F;
         float var152 = var151 / var159;
         float var138 = var137 * var152;
         var128.setPlayerVelocityY(var138);
         PlayerVelocityXInterface var129 = var116;
         ExplosionS2CPacket var139 = var1;
         float var140 = var139.getPlayerVelocityZ();
         Velocity var153 = this;
         Config var154 = var153.config8;
         Object var155 = var154.getValue();
         Float var156 = (Float)var155;
         float var157 = var156;
         float var160 = 100.0F;
         float var158 = var157 / var160;
         float var141 = var140 * var158;
         var129.setPlayerVelocityZ(var141);
         return false;
      } else {
         ExplosionS2CPacket var51 = var1;
         PlayerVelocityXInterface var52 = (PlayerVelocityXInterface)var51;
         PlayerVelocityXInterface var6 = var52;
         PlayerVelocityXInterface var53 = var6;
         ExplosionS2CPacket var80 = var1;
         float var81 = var80.getPlayerVelocityX();
         Velocity var4 = this;
         Config var95 = var4.config8;
         Object var96 = var95.getValue();
         Float var97 = (Float)var96;
         float var98 = var97;
         float var5 = 100.0F;
         float var99 = var98 / var5;
         float var82 = var81 * var99;
         var53.setPlayerVelocityX(var82);
         PlayerVelocityXInterface var54 = var6;
         ExplosionS2CPacket var83 = var1;
         float var84 = var83.getPlayerVelocityY();
         Velocity var100 = this;
         Config var101 = var100.config9;
         Object var102 = var101.getValue();
         Float var103 = (Float)var102;
         float var104 = var103;
         float var112 = 100.0F;
         float var105 = var104 / var112;
         float var85 = var84 * var105;
         var54.setPlayerVelocityY(var85);
         PlayerVelocityXInterface var55 = var6;
         ExplosionS2CPacket var86 = var1;
         float var87 = var86.getPlayerVelocityZ();
         Velocity var106 = this;
         Config var107 = var106.config8;
         Object var108 = var107.getValue();
         Float var109 = (Float)var108;
         float var110 = var109;
         float var113 = 100.0F;
         float var111 = var110 / var113;
         float var88 = var87 * var111;
         var55.setPlayerVelocityZ(var88);
         return false;
      }
   }

   public boolean method1450(EntityVelocityUpdateS2CPacket var1) {
      if (!this.config2.getValue()) {
         return false;
      }

      int var14 = var1.getEntityId();
      int var130 = MINECRAFTCLIENT.player.getId();
      if (var14 != var130) {
         return false;
      }

      label167: {
         label129: {
            label142: {
               label127: {
                  if (var1.getVelocityX() == 0.0 && var1.getVelocityZ() == 0.0) {
                     if (var1.getVelocityY() == 0.0) {
                        Velocity var203 = this;
                        Config var204 = var203.config10;
                        Object var205 = var204.getValue();
                        Boolean var206 = (Boolean)var205;
                        boolean var207 = var206;
                        if (!var207) {
                           return true;
                        }

                        return false;
                     }

                     if (var1.getVelocityY() < 0.0) {
                        if (MINECRAFTCLIENT.player.isOnGround()) {
                           Velocity var34 = this;
                           Config var35 = var34.config10;
                           Object var36 = var35.getValue();
                           Boolean var37 = (Boolean)var36;
                           boolean var38 = var37;
                           if (!var38) {
                              return true;
                           }

                           return false;
                        }

                        Velocity var208 = this;
                        Config var209 = var208.y;
                        Object var210 = var209.getValue();
                        Boolean var211 = (Boolean)var210;
                        boolean var212 = var211;
                        if (!var212) {
                           break label142;
                        }
                        break label127;
                     }
                  }

                  Velocity var39 = this;
                  Config var40 = var39.y;
                  Object var41 = var40.getValue();
                  Boolean var42 = (Boolean)var41;
                  boolean var43 = var42;
                  if (!var43) {
                     break label142;
                  }
               }

               label110: {
                  if (!isFlag415()) {
                     if (!this.w.getValue()) {
                        return false;
                     }

                     if (!this.isFlag764()) {
                        return false;
                     }

                     Velocity var53 = this;
                     Config var54 = var53.x;
                     Object var55 = var54.getValue();
                     Boolean var56 = (Boolean)var55;
                     boolean var57 = var56;
                     if (!var57) {
                        break label110;
                     }
                  } else {
                     Velocity var213 = this;
                     Config var214 = var213.x;
                     Object var215 = var214.getValue();
                     Boolean var216 = (Boolean)var215;
                     boolean var217 = var216;
                     if (!var217) {
                        break label110;
                     }
                  }

                  if (!MINECRAFTCLIENT.player.isOnGround()) {
                     return false;
                  }
               }

               Velocity var62 = this;
               Config var63 = var62.config7;
               Object var64 = var63.getValue();
               NORMALGRIMEnum var131 = NORMALGRIMEnum.GRIM;
               if (var64 != var131) {
                  break label167;
               }
               break label129;
            }

            Velocity var218 = this;
            Config var219 = var218.config7;
            Object var220 = var219.getValue();
            NORMALGRIMEnum var229 = NORMALGRIMEnum.GRIM;
            if (var220 != var229) {
               break label167;
            }
         }

         label92: {
            label91: {
               label90: {
                  int var159 = this.config14.getValue();
                  if (!this.method686(var159)) {
                     Interface31 var98 = this.o;
                     Number var163 = this.z.getValue();
                     if (var98.method1912(var163)) {
                        return false;
                     }

                     boolean var100 = isFlag415();
                     if (var100) {
                        break label90;
                     }
                  } else {
                     boolean var226 = isFlag415();
                     if (var226) {
                        break label90;
                     }
                  }

                  if (this.getBlockPos406() == null) {
                     if (!this.config11.getValue()) {
                        return false;
                     }

                     if (!getBoolean814()) {
                        return false;
                     }

                     Velocity var110 = this;
                     boolean var111 = var110.p;
                     if (var111) {
                        break label92;
                     }
                     break label91;
                  }
               }

               Velocity var227 = this;
               boolean var228 = var227.p;
               if (var228) {
                  break label92;
               }
            }

            this.q = true;
         }

         if (this.config10.getValue()) {
            VelocityXInterface var200 = (VelocityXInterface)var1;
            var200.setVelocityX(0);
            var200.setVelocityY(0);
            var200.setVelocityZ(0);
            return false;
         }

         return true;
      }

      if (this.config8.getValue() != 0.0F) {
         EntityVelocityUpdateS2CPacket var89 = var1;
         VelocityXInterface var90 = (VelocityXInterface)var89;
         VelocityXInterface var199 = var90;
         VelocityXInterface var91 = var199;
         EntityVelocityUpdateS2CPacket var137 = var1;
         double var138 = var137.getVelocityX();
         Velocity var6 = this;
         Config var174 = var6.config8;
         Object var175 = var174.getValue();
         Float var176 = (Float)var175;
         float var177 = var176;
         float var7 = 100.0F;
         float var178 = var177 / var7;
         double var179 = var178;
         double var140 = var138 * var179;
         int var142 = (int)var140;
         var91.setVelocityX(var142);
         VelocityXInterface var92 = var199;
         EntityVelocityUpdateS2CPacket var143 = var1;
         double var144 = var143.getVelocityY();
         Velocity var181 = this;
         Config var182 = var181.config9;
         Object var183 = var182.getValue();
         Float var184 = (Float)var183;
         float var185 = var184;
         float var197 = 100.0F;
         float var186 = var185 / var197;
         double var187 = var186;
         double var146 = var144 * var187;
         int var148 = (int)var146;
         var92.setVelocityY(var148);
         VelocityXInterface var93 = var199;
         EntityVelocityUpdateS2CPacket var149 = var1;
         double var150 = var149.getVelocityZ();
         Velocity var189 = this;
         Config var190 = var189.config8;
         Object var191 = var190.getValue();
         Float var192 = (Float)var191;
         float var193 = var192;
         float var198 = 100.0F;
         float var194 = var193 / var198;
         double var195 = var194;
         double var152 = var150 * var195;
         int var154 = (int)var152;
         var93.setVelocityZ(var154);
         return false;
      }

      if (this.config9.getValue() != 0.0F) {
         EntityVelocityUpdateS2CPacket var221 = var1;
         VelocityXInterface var222 = (VelocityXInterface)var221;
         VelocityXInterface var264 = var222;
         VelocityXInterface var223 = var264;
         EntityVelocityUpdateS2CPacket var230 = var1;
         double var231 = var230.getVelocityX();
         Velocity var201 = this;
         Config var242 = var201.config8;
         Object var243 = var242.getValue();
         Float var244 = (Float)var243;
         float var245 = var244;
         float var202 = 100.0F;
         float var246 = var245 / var202;
         double var247 = var246;
         double var232 = var231 * var247;
         int var233 = (int)var232;
         var223.setVelocityX(var233);
         VelocityXInterface var224 = var264;
         EntityVelocityUpdateS2CPacket var234 = var1;
         double var235 = var234.getVelocityY();
         Velocity var248 = this;
         Config var249 = var248.config9;
         Object var250 = var249.getValue();
         Float var251 = (Float)var250;
         float var252 = var251;
         float var262 = 100.0F;
         float var253 = var252 / var262;
         double var254 = var253;
         double var236 = var235 * var254;
         int var237 = (int)var236;
         var224.setVelocityY(var237);
         VelocityXInterface var225 = var264;
         EntityVelocityUpdateS2CPacket var238 = var1;
         double var239 = var238.getVelocityZ();
         Velocity var255 = this;
         Config var256 = var255.config8;
         Object var257 = var256.getValue();
         Float var258 = (Float)var257;
         float var259 = var258;
         float var263 = 100.0F;
         float var260 = var259 / var263;
         double var261 = var260;
         double var240 = var239 * var261;
         int var241 = (int)var240;
         var225.setVelocityZ(var241);
         return false;
      }

      if (!this.config10.getValue()) {
         return true;
      }

      VelocityXInterface var8 = (VelocityXInterface)var1;
      var8.setVelocityX(0);
      var8.setVelocityY(0);
      var8.setVelocityZ(0);
      return false;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Packet var4 = var1.getPacket417();
            if (var4 instanceof EntityVelocityUpdateS2CPacket var3) {
               if (this.method1450(var3)) {
                  var1.cancel();
               }
            } else if (var4 instanceof ExplosionS2CPacket var6) {
               ExplosionS2CPacket var95 = var6;
               if (this.method1449(var95)) {
                  MINECRAFTCLIENT.executeSync(() -> setValue1256(var6));
                  var1.cancel();
               }
            } else {
               if (var4 instanceof EntityStatusS2CPacket var7) {
                  if (var7.getStatus() == 31 && this.r.getValue()) {
                     EntityStatusS2CPacket var39 = var7;
                     ClientWorld var86 = MINECRAFTCLIENT.world;
                     Entity var9 = var39.getEntity(var86);
                     if (var9 instanceof FishingBobberEntity) {
                        Entity var46 = ((FishingBobberEntity)var9).getHookedEntity();
                        ClientPlayerEntity var88 = MINECRAFTCLIENT.player;
                        if (var46 == var88) {
                           var1.cancel();
                           return;
                        }
                     }

                     return;
                  }

                  Packet var48 = var4;
                  boolean var49 = var48 instanceof BundleS2CPacket;
                  if (!var49) {
                     return;
                  }
               } else {
                  Packet var100 = var4;
                  boolean var101 = var100 instanceof BundleS2CPacket;
                  if (!var101) {
                     return;
                  }
               }

               BundleS2CPacket var8 = (BundleS2CPacket)var4;
               ArrayList var52 = new ArrayList();
               ArrayList var98 = var52;

               for (Packet var11 : var8.getPackets()) {
                  if (var11 instanceof EntityVelocityUpdateS2CPacket var93) {
                     if (this.method1450(var93)) {
                        continue;
                     }
                  } else {
                     if (!(var11 instanceof ExplosionS2CPacket var13)) {
                        ArrayList var102 = var98;
                        Packet var104 = var11;
                        boolean var103 = var102.add(var104);
                        continue;
                     }

                     ExplosionS2CPacket var89 = var13;
                     if (this.method1449(var89)) {
                        MINECRAFTCLIENT.executeSync(() -> setValue1256(var13));
                        continue;
                     }
                  }

                  ArrayList var70 = var98;
                  Packet var92 = var11;
                  boolean var71 = var70.add(var92);
               }

               BundlePacketAccessor var77 = (BundlePacketAccessor)(Object)var8;
               ArrayList var94 = var98;
               var77.setIterable(var94);
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.y.getValue() && this.v.getValue() && isFlag415()) {
               Manager8 var26 = Managers.manager8;
               float var56 = MINECRAFTCLIENT.player.lastYaw;
               Helper40 var3 = new Helper40(999, var56, 89.0F);
               var26.setValue681(var3);
            }

            if (this.q) {
               Object var31 = this.config7.getValue();
               NORMALGRIMEnum var46 = NORMALGRIMEnum.GRIM;
               if (var31 == var46 && this.config12.getValue()) {
                  SingleplayerManager var37 = Managers.singleplayerManager;
                  double var52 = MINECRAFTCLIENT.player.getX();
                  double var60 = MINECRAFTCLIENT.player.getY();
                  double var67 = MINECRAFTCLIENT.player.getZ();
                  float var70 = MINECRAFTCLIENT.player.lastYaw;
                  float var72 = MINECRAFTCLIENT.player.lastPitch;
                  boolean var74 = MINECRAFTCLIENT.player.isOnGround();
                  Full var47 = new Full(var52, var60, var67, var70, var72, var74);
                  var37.setValue612(var47);
                  BlockPos var11 = this.getBlockPos406();
                  if (var11 != null && MINECRAFTCLIENT.getNetworkHandler() != null) {
                     ClientPlayNetworkHandler var44 = MINECRAFTCLIENT.getNetworkHandler();
                     Action var54 = Action.STOP_DESTROY_BLOCK;
                     BlockPos var57 = var11;
                     Direction var65 = MINECRAFTCLIENT.player.getHorizontalFacing().getOpposite();
                     PlayerActionC2SPacket var48 = new PlayerActionC2SPacket(var54, var57, var65);
                     var44.sendPacket(var48);
                  }
               }

               this.q = false;
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         StageEvent.EventStage var16 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var16 == var3) {
            this.p = false;
            double var10 = MINECRAFTCLIENT.player.getWidth() * 0.35;
            double var32 = MINECRAFTCLIENT.player.getX();
            double var6 = var10;
            double var34 = var32 - var6;
            double var56 = MINECRAFTCLIENT.player.getZ();
            double var8 = var10;
            double var58 = var56 + var8;
            this.method642(var34, var58);
            double var38 = MINECRAFTCLIENT.player.getX();
            double var60 = var10;
            double var40 = var38 - var60;
            double var64 = MINECRAFTCLIENT.player.getZ();
            double var84 = var10;
            double var66 = var64 - var84;
            this.method642(var40, var66);
            double var44 = MINECRAFTCLIENT.player.getX();
            double var68 = var10;
            double var46 = var44 + var68;
            double var72 = MINECRAFTCLIENT.player.getZ();
            double var86 = var10;
            double var74 = var72 - var86;
            this.method642(var46, var74);
            double var50 = MINECRAFTCLIENT.player.getX();
            double var76 = var10;
            double var52 = var50 + var76;
            double var80 = MINECRAFTCLIENT.player.getZ();
            double var88 = var10;
            double var82 = var80 + var88;
            this.method642(var52, var82);
         }
      }
   }

   @EventListener
   public void onEntityPushAwayFromEvent(EntityPushAwayFromEvent var1) {
      if (this.u.getValue()) {
         Entity var9 = var1.getEntity350();
         ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
         if (var9.equals(var12)) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onEntitySetVelocityEvent(EntitySetVelocityEvent var1) {
      if (this.u.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onClientPlayerEntityOnPushOutOfBlocksEvent(ClientPlayerEntityOnPushOutOfBlocksEvent var1) {
      if (this.t.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onClientEvent7(ClientEvent7 var1) {
      if (this.t.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onPlayerEntityIsPushedByFluidsEvent(PlayerEntityIsPushedByFluidsEvent var1) {
      if (this.s.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onEntityGetVelocityMultiplierEvent(EntityGetVelocityMultiplierEvent var1) {
      if (this.s.getValue()) {
         var1.cancel();
      }
   }

   private boolean method686(int var1) {
      long var7 = var1 * 50L;
      boolean var18;
      if (Managers.manager9 != null && Managers.manager9.method348(0L)) {
         Manager9 var16 = Managers.manager9;
         long var19 = var7;
         if (var16.method348(var19)) {
            var18 = true;
         } else {
            var18 = false;
         }
      } else {
         var18 = true;
      }

      return var18;
   }

   private BlockPos getBlockPos406() {
      if (!this.config12.getValue()) {
         return null;
      }

      Box var10 = MINECRAFTCLIENT.player.getBoundingBox().expand(0.001);
      Mutable var33 = new Mutable();
      Mutable var11 = var33;
      byte var64;
      if (this.config13.getValue()) {
         var64 = -1;
      } else {
         var64 = 0;
      }

      byte var12 = var64;
      double[] var13 = ARRAY1;
      int var14 = var13.length;
      int var15 = 0;

      while (true) {
         int var43 = var15;
         int var66 = var14;
         if (var43 >= var66) {
            return null;
         }

         double[] var45 = var13;
         int var67 = var15;
         double var16 = var45[var67];
         double[] var18 = ARRAY1;
         int var19 = var18.length;
         int var20 = 0;

         while (true) {
            int var52 = var20;
            int var68 = var19;
            if (var52 >= var68) {
               var15++;
               break;
            }

            double[] var53 = var18;
            int var69 = var20;
            double var21 = var53[var69];
            Mutable var56 = var11;
            double var72 = MINECRAFTCLIENT.player.getX();
            double var5 = var16;
            double var74 = var72 + var5;
            double var80 = MINECRAFTCLIENT.player.getY();
            double var84 = MINECRAFTCLIENT.player.getZ();
            double var8 = var21;
            double var86 = var84 + var8;
            Mutable var57 = var56.set(var74, var80, var86);

            for (int var23 = var12; var23 <= 2; var23++) {
               Mutable var77 = var11;
               int var4 = var23;
               Box var82 = var10;
               BlockPos var24 = this.method1454(var77, var4, var82);
               if (var24 != null) {
                  return var24;
               }
            }

            var20++;
         }
      }
   }

   private BlockPos method1454(BlockPos var1, int var2, Box var3) {
      Mutable var4 = new Mutable();
      Mutable var8 = var4;
      int[] var9 = ARRAY;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         int var21 = var11;
         int var38 = var10;
         if (var21 >= var38) {
            return null;
         }

         int[] var22 = var9;
         int var39 = var11;
         int var12 = var22[var39];
         int[] var13 = ARRAY;
         int var14 = var13.length;
         int var15 = 0;

         while (true) {
            int var28 = var15;
            int var40 = var14;
            if (var28 >= var40) {
               var11++;
               break;
            }

            int[] var29 = var13;
            int var41 = var15;
            int var16 = var29[var41];
            Mutable var31 = var8;
            int var43 = var1.getX();
            int var5 = var12;
            int var44 = var43 + var5;
            int var48 = var1.getY() + var2;
            int var51 = var1.getZ();
            int var7 = var16;
            int var52 = var51 + var7;
            Mutable var32 = var31.set(var44, var48, var52);
            Mutable var45 = var8;
            if (this.method1455(var45, var3)) {
               return var8.toImmutable();
            }

            var15++;
         }
      }
   }

   private boolean method1455(BlockPos var1, Box var2) {
      if (!MINECRAFTCLIENT.world.isAir(var1)) {
         Box var9 = new Box(var1);
         if (var9.intersects(var2)) {
            BlockState var14 = MINECRAFTCLIENT.world.getBlockState(var1);
            ClientWorld var23 = MINECRAFTCLIENT.world;
            if (var14.isFullCube(var23, var1) && !Manager16.method438(var1)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean isFlag764() {
      BlockPos var4 = MINECRAFTCLIENT.player.getBlockPos();
      byte var22;
      if (MINECRAFTCLIENT.player.isCrawling()) {
         var22 = 1;
      } else {
         var22 = 2;
      }

      byte var5 = var22;
      ClientWorld var13 = MINECRAFTCLIENT.world;
      BlockPos var2 = var4;
      byte var3 = var5;
      BlockPos var23 = var2.up(var3);
      if (var13.getBlockState(var23).isReplaceable()) {
         return false;
      }

      ClientPlayerEntity var25 = MINECRAFTCLIENT.player;
      return this.method1456(var25).stream().noneMatch(Velocity::method603);
   }

   public List<BlockPos> method1456(PlayerEntity var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = var2;
      List<BlockPos> var4 = this.method1457(var1);

      for (BlockPos var6 : var4) {
         Direction[] var7 = Direction.values();
         int var8 = var7.length;
         int var9 = 0;

         while (true) {
            int var25 = var9;
            int var41 = var8;
            if (var25 >= var41) {
               break;
            }

            Direction[] var26 = var7;
            int var42 = var9;
            Direction var10 = var26[var42];
            if (var10.getAxis().isHorizontal()) {
               BlockPos var31 = var6;
               Direction var43 = var10;
               BlockPos var11 = var31.offset(var43);
               ArrayList var33 = var3;
               BlockPos var44 = var11;
               if (!var33.contains(var44)) {
                  List var35 = var4;
                  BlockPos var45 = var11;
                  if (!var35.contains(var45)) {
                     ArrayList var37 = var3;
                     BlockPos var46 = var11;
                     boolean var38 = var37.add(var46);
                  }
               }
            }

            var9++;
         }
      }

      return var3;
   }

   public List<BlockPos> method1457(PlayerEntity var1) {
      BlockPos var6 = Helper149.method2209(var1, false);
      Box var9 = var1.getBoundingBox();
      BlockPos var5 = var6;
      List var10 = Helper137.method2138(var9, var5);
      return new ArrayList<>(var10);
   }

   private void method642(double var1, double var3) {
      double var83 = MINECRAFTCLIENT.player.getY();
      BlockPos var14 = BlockPos.ofFloored(var1, var83, var3);
      BlockPos var7 = var14;
      if (this.method438(var7)) {
         double var87 = var14.getX();
         double var15 = var1 - var87;
         double var91 = var14.getZ();
         double var17 = var3 - var91;
         Direction[] var43 = new Direction[4];
         Direction var9 = Direction.WEST;
         var43[0] = var9;
         Direction var102 = Direction.EAST;
         var43[1] = var102;
         Direction var103 = Direction.NORTH;
         var43[2] = var103;
         Direction var104 = Direction.SOUTH;
         var43[3] = var104;
         Direction[] var19 = var43;
         double var20 = 1.7976931348623157E308;
         Direction var22 = null;
         Direction[] var23 = var19;
         int var24 = var23.length;
         int var25 = 0;

         while (true) {
            int var51 = var25;
            int var74 = var24;
            if (var51 >= var74) {
               if (var22 != null) {
                  this.p = true;
               }
               break;
            }

            Direction[] var52 = var23;
            int var75 = var25;
            Direction var26 = var52[var75];
            Axis var55 = var26.getAxis();
            double var76 = var15;
            double var12 = var17;
            double var27 = var55.choose(var76, 0.0, var12);
            AxisDirection var59 = var26.getDirection();
            AxisDirection var78 = AxisDirection.POSITIVE;
            double var70;
            if (var59 == var78) {
               double var100 = var27;
               var70 = 1.0 - var100;
            } else {
               var70 = var27;
            }

            double var29 = var70;
            double var60 = var29;
            double var97 = var20;
            if (var60 < var97) {
               BlockPos var79 = var14;
               Direction var99 = var26;
               BlockPos var80 = var79.offset(var99);
               if (!this.method438(var80)) {
                  var20 = var29;
                  var22 = var26;
               }
            }

            var25++;
         }
      }
   }

   private boolean method438(BlockPos var1) {
      Box var12 = MINECRAFTCLIENT.player.getBoundingBox();
      double var27 = var1.getX();
      double var30 = var12.minY;
      double var33 = var1.getZ();
      double var38 = var1.getX() + 1.0;
      double var41 = var12.maxY;
      double var46 = var1.getZ() + 1.0;
      Box var16 = new Box(var27, var30, var33, var38, var41, var46);
      Box var13 = var16.contract(1.0E-7);
      World var20 = MINECRAFTCLIENT.player.getWorld();
      ClientPlayerEntity var25 = MINECRAFTCLIENT.player;
      Box var29 = var13;
      return var20.canCollide(var25, var29);
   }

   public static boolean isFlag765() {
      return isFlag415();
   }

   public static boolean getBoolean814() {
      if (MINECRAFTCLIENT.player.getVelocity().getX() == 0.0) {
         if (!MINECRAFTCLIENT.player.isOnGround()) {
            return false;
         }

         if (MINECRAFTCLIENT.player.getVelocity().getZ() == 0.0) {
            return true;
         }
      }

      return false;
   }

   static boolean method603(BlockPos var0) {
      BlockPos var11;
      if (MINECRAFTCLIENT.player.isCrawling()) {
         var11 = var0;
      } else {
         var11 = var0.up();
      }

      BlockPos var3 = var11;
      ClientWorld var8 = MINECRAFTCLIENT.world;
      BlockPos var2 = var3;
      return var8.getBlockState(var2).isReplaceable();
   }

   static void setValue1256(ExplosionS2CPacket var0) {
      if (MINECRAFTCLIENT.world != null) {
         float var30 = MINECRAFTCLIENT.world.random.nextFloat();
         float var39 = MINECRAFTCLIENT.world.random.nextFloat();
         float var32 = (var30 - var39) * 0.2F;
         float var13 = (1.0F + var32) * 0.7F;
         long var14 = MINECRAFTCLIENT.world.random.nextLong();
         ClientWorldAccessor var27 = (ClientWorldAccessor)(Object)MINECRAFTCLIENT.world;
         double var35 = var0.getX();
         double var41 = var0.getY();
         double var43 = var0.getZ();
         SoundEvent var46 = SoundEvents.ENTITY_GENERIC_EXPLODE.value();
         SoundCategory var7 = SoundCategory.BLOCKS;
         float var9 = var13;
         long var11 = var14;
         var27.hookPlaySound(var35, var41, var43, var46, var7, 4.0F, var9, false, var11);
      }
   }

   static VoxelShape method1458(Mutable var0, VoxelShape var1) {
      return var1;
   }

   private static BlockCollisionSpliterator<VoxelShape> method1459(CollisionView var0, Entity var1, Box var2, BiFunction<Mutable, VoxelShape, VoxelShape> var3) {
      return new BlockCollisionSpliterator<>(var0, var1, var2, false, var3);
   }

   static {
      int[] var4 = new int[]{1, 0, -1};
      ARRAY = var4;
      double[] var6 = new double[]{0.3, -0.3};
      ARRAY1 = var6;
      DecimalFormat var7 = new DecimalFormat("0.#");
      DECIMALFORMAT = var7;
   }
}
