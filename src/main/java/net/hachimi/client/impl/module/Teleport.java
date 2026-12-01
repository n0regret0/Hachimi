package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ClickFreecamEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.PearlSetPositionEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.SetPositionVanillaEnum;
import net.hachimi.client.api.enums.ShortestAccurateEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper117;
import net.hachimi.client.util.Helper60;
import net.hachimi.client.util.Helper9;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Teleport extends Toggle {
   private static Teleport teleportModule;
   Config<ClickFreecamEnum> config1;
   Config<PearlSetPositionEnum> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<Float> config8;
   Config<ShortestAccurateEnum> config9;
   Config<ScreenHotbarEnum> config10;
   Config<NormalPacketEnum6> config11;
   Config<Float> config12;
   Config<Float> config13;
   Config<Float> config14;
   Config<ToJsonHelper> config15;
   private static final String a = "-key";

   public Teleport() {
      super("Teleport", "Teleport anyway", COMBATMISCEnum.MOVEMENT);
      ClickFreecamEnum var135 = ClickFreecamEnum.Click;
      ClickFreecamEnum[] var178 = ClickFreecamEnum.values();
      EnumConfig var61 = new EnumConfig<>("Mode", "mode", var135, var178);
      Config var30 = this.register(var61);
      this.config1 = var30;
      PearlSetPositionEnum var138 = PearlSetPositionEnum.Vanilla;
      PearlSetPositionEnum[] var180 = PearlSetPositionEnum.values();
      EnumConfig var62 = new EnumConfig<>("Type", "Teleport type", var138, var180);
      Config var32 = this.register(var62);
      this.config2 = var32;
      Float var142 = 0.0F;
      Float var183 = 40.0F;
      Float var206 = 200.0F;
      NONEDEFAULTEnum var10 = NONEDEFAULTEnum.DEFAULT;
      NumberConfig var63 = new NumberConfig<>("Range", "The range to air place", var142, var183, var206, var10);
      Config var34 = this.register(var63);
      this.config6 = var34;
      Boolean var146 = false;
      BooleanConfig var64 = new BooleanConfig("Fluids", "Teleport against fluids", var146);
      Config var36 = this.register(var64);
      this.config7 = var36;
      Float var150 = 5.0F;
      Float var187 = 70.0F;
      Float var208 = 90.0F;
      NumberConfig var65 = new NumberConfig<>("Accuracy", "Parabolic accuracy", var150, var187, var208, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var38 = this.register(var65);
      this.config8 = var38;
      ShortestAccurateEnum var153 = ShortestAccurateEnum.Shortest;
      ShortestAccurateEnum[] var189 = ShortestAccurateEnum.values();
      EnumConfig var66 = new EnumConfig<>("Priority", "Priority throwing angle of pearls", var153, var189, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var40 = this.register(var66);
      this.config9 = var40;
      ScreenHotbarEnum var156 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var191 = ScreenHotbarEnum.values();
      EnumConfig var67 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var156, var191, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var42 = this.register(var67);
      this.config10 = var42;
      NormalPacketEnum6 var159 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var193 = NormalPacketEnum6.values();
      EnumConfig var68 = new EnumConfig<>("Swing", "Swing side for throw pearl", var159, var193, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var44 = this.register(var68);
      this.config11 = var44;
      Float var163 = 0.0F;
      Float var196 = 5.0F;
      Float var216 = 20.0F;
      NumberConfig var69 = new NumberConfig<>("YawExtend", "Yaw extendw", var163, var196, var216, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var46 = this.register(var69);
      this.config12 = var46;
      Float var167 = -90.0F;
      Float var199 = -90.0F;
      Float var218 = 90.0F;
      NumberConfig var70 = new NumberConfig<>("MinPitch", "Min pitch", var167, var199, var218, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var48 = this.register(var70);
      this.config13 = var48;
      Float var171 = -90.0F;
      Float var202 = 90.0F;
      Float var220 = 90.0F;
      NumberConfig var71 = new NumberConfig<>("MaxPitch", "Max pitch", var171, var202, var220, () -> {
         Object var4 = this.config2.getValue();
         PearlSetPositionEnum var2 = PearlSetPositionEnum.Pearl;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var50 = this.register(var71);
      this.config14 = var50;
      ToJsonHelper var177 = method1191(this.getId() + a, this::execute59);
      MacroConfig var72 = new MacroConfig("Key", "key", var177);
      Config var52 = this.register(var72);
      this.config15 = var52;
      teleportModule = this;
      this.config15.setVisible(() -> {
         Object var4 = this.config1.getValue();
         ClickFreecamEnum var2 = ClickFreecamEnum.Click;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var27 = Managers.errorInHashManager;
         ToJsonHelper var58 = this.config15.getValue();
         var27.setValue561(var58);
      }
   }

   public static Teleport getTeleportModule1442() {
      return teleportModule;
   }

   public void execute59() {
      if (MINECRAFTCLIENT.player != null) {
         Object var12 = this.config1.getValue();
         ClickFreecamEnum var2 = ClickFreecamEnum.Click;
         if (var12 == var2 && this.isFlag84()) {
            ClientPlayerEntity var16 = MINECRAFTCLIENT.player;
            double var34 = this.config6.getValue().floatValue();
            boolean var43 = this.config7.getValue();
            HitResult var6 = var16.raycast(var34, 1.0F, var43);
            if (var6 instanceof BlockHitResult) {
               BlockPos var8 = ((BlockHitResult)var6).getBlockPos();
               ClientWorld var25 = MINECRAFTCLIENT.world;
               BlockPos var36 = var8;
               if (var25.getBlockState(var36).isAir()) {
                  return;
               }

               BlockPos var37 = var8;
               Direction var3 = Direction.UP;
               Vec3d var39 = var37.offset(var3).toBottomCenterPos();
               this.setValue362(var39);
            }
         }
      }
   }

   public void setValue362(Vec3d var1) {
      switch ((PearlSetPositionEnum)this.config2.getValue()) {
         case Pearl:
            Item var4 = Items.ENDER_PEARL;
            ScreenHotbarEnum var565 = this.config10.getValue();
            Helper112 var71 = new Helper112(var4, var565);
            Helper112 var18 = var71.getHelper1121968();
            if (!var18.isFlag84()) {
               return;
            }

            float var19 = 0.0F / 0.0F;
            float var20 = 0.0F;
            double var21 = 9.999999827968E12;
            float var23 = Helper110.method1427(var1);
            float var24 = 0.0F;

            while (true) {
               float var82 = var24;
               float var373 = this.config12.getValue();
               if (!(var82 <= var373)) {
                  if (!Float.isNaN(var19)) {
                     int var636 = Managers.manager6.method77();
                     float var88 = var19;
                     float var374 = var20;
                     Helper110.method755(var88, var374);
                     Helper112 var89 = var18;
                     int var375 = var636;
                     var89.setValue83(var375);
                     float var25 = var19;
                     float var26 = var20;
                     SingleplayerManager var92 = Managers.singleplayerManager;
                     float var376 = var25;
                     float var423 = var26;
                     var92.setValue614(var2 -> method1443(var376, var423, var2));
                     NormalPacketEnum6 var96 = this.config11.getValue();
                     Hand var378 = Hand.MAIN_HAND;
                     var96.swing(var378);
                     Helper112 var97 = var18;
                     int var379 = var636;
                     var97.setValue199(var379);
                     Helper110.execute52();
                  }

                  return;
               }

               float[] var99 = new float[]{1.0F, -1.0F};
               float[] var637 = var99;
               int var638 = var637.length;
               int var27 = 0;

               while (true) {
                  int var103 = var27;
                  int var380 = var638;
                  if (var103 >= var380) {
                     var24++;
                     break;
                  }

                  float[] var106 = var637;
                  int var382 = var27;
                  float var28 = var106[var382];
                  float var108 = var23;
                  float var383 = var24;
                  float var426 = var28;
                  float var384 = var383 * var426;
                  float var29 = MathHelper.wrapDegrees(var108 + var384);
                  float var30;
                  if (!Float.isNaN(var19)) {
                     float var113 = var19;
                     float var385 = var23;
                     float var115 = Math.abs(var113 - var385);
                     float var386 = var29;
                     float var427 = var19;
                     float var388 = Math.abs(var386 - var427);
                     if (var115 < var388) {
                        var27++;
                        continue;
                     }

                     Teleport var117 = this;
                     Config var118 = var117.config13;
                     Object var119 = var118.getValue();
                     Float var120 = (Float)var119;
                     float var121 = var120;
                     var30 = var121;
                  } else {
                     Teleport var662 = this;
                     Config var663 = var662.config13;
                     Object var664 = var663.getValue();
                     Float var665 = (Float)var664;
                     float var666 = var665;
                     var30 = var666;
                  }

                  while (true) {
                     float var122 = var30;
                     float var393 = this.config14.getValue();
                     if (!(var122 <= var393)) {
                        var27++;
                        break;
                     }

                     float var31 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                     double var129 = MINECRAFTCLIENT.player.prevX;
                     double var430 = MINECRAFTCLIENT.player.getX();
                     double var578 = var31;
                     double var32 = Helper9.method130(var129, var430, var578);
                     double var135 = MINECRAFTCLIENT.player.prevY;
                     double var434 = MINECRAFTCLIENT.player.getY();
                     double var581 = var31;
                     double var34 = Helper9.method130(var135, var434, var581);
                     double var141 = MINECRAFTCLIENT.player.prevZ;
                     double var438 = MINECRAFTCLIENT.player.getZ();
                     double var584 = var31;
                     double var36 = Helper9.method130(var141, var438, var584);
                     EntityPose var38 = MINECRAFTCLIENT.player.getPose();
                     double var148 = var34;
                     ClientPlayerEntity var441 = MINECRAFTCLIENT.player;
                     EntityPose var568 = var38;
                     double var443 = var441.getEyeHeight(var568);
                     double var641 = var148 + var443 - 0.1000000014901161;
                     double var154 = var32;
                     double var452 = MathHelper.cos(var29 / 180.0F * 3.1415927F) * 0.16F;
                     double var639 = var154 - var452;
                     double var158 = var36;
                     double var459 = MathHelper.sin(var29 / 180.0F * 3.1415927F) * 0.16F;
                     double var643 = var158 - var459;
                     float var165 = MathHelper.sin(var29 / 180.0F * 3.1415927F);
                     float var400 = MathHelper.cos(var30 / 180.0F * 3.1415927F);
                     double var39 = var165 * var400 * 0.4F;
                     double var41 = MathHelper.sin(var30 / 180.0F * 3.1415927F) * 0.4F;
                     float var180 = MathHelper.cos(var29 / 180.0F * 3.1415927F);
                     float var410 = MathHelper.cos(var30 / 180.0F * 3.1415927F);
                     double var43 = var180 * var410 * 0.4F;
                     double var185 = var39;
                     double var465 = var39;
                     double var187 = var185 * var465;
                     double var467 = var41;
                     double var586 = var41;
                     double var469 = var467 * var586;
                     double var189 = var187 + var469;
                     double var471 = var43;
                     double var588 = var43;
                     double var473 = var471 * var588;
                     float var45 = MathHelper.sqrt((float)(var189 + var473));
                     double var195 = var39;
                     double var476 = var45;
                     double var645 = var195 / var476 * 1.5;
                     double var201 = var41;
                     double var481 = var45;
                     double var649 = var201 / var481 * 1.5;
                     double var207 = var43;
                     double var486 = var45;
                     double var653 = var207 / var486 * 1.5;
                     if (!MINECRAFTCLIENT.player.isOnGround()) {
                        double var216 = var649;
                        double var493 = MINECRAFTCLIENT.player.getVelocity().getY();
                        var649 = var216 + var493;
                     }

                     double var220 = var645;
                     double var498 = MINECRAFTCLIENT.player.getVelocity().getX();
                     double var647 = var220 + var498;
                     double var224 = var653;
                     double var503 = MINECRAFTCLIENT.player.getVelocity().getZ();
                     double var655 = var224 + var503;

                     label145:
                     while (true) {
                        double var505 = var639;
                        double var590 = var641;
                        double var8 = var643;
                        Vec3d var228 = new Vec3d(var505, var590, var8);
                        Vec3d var46 = var228;
                        double var229 = var639;
                        double var507 = var647;
                        var639 = var229 + var507;
                        double var233 = var641;
                        double var509 = var649;
                        var641 = var233 + var509;
                        double var237 = var643;
                        double var511 = var655;
                        var643 = var237 + var511;
                        double var241 = var639;
                        double var513 = var641;
                        double var592 = var643;
                        BlockPos var47 = BlockPos.ofFloored(var241, var513, var592);
                        ClientWorld var245 = MINECRAFTCLIENT.world;
                        BlockPos var412 = var47;
                        Block var247 = var245.getBlockState(var412).getBlock();
                        Block var413 = Blocks.WATER;
                        double var651;
                        if (var247 != var413) {
                           var647 *= 0.99;
                           var651 = var649 * 0.99;
                           var655 *= 0.99;
                        } else {
                           var647 *= 0.8;
                           var651 = var649 * 0.8;
                           var655 *= 0.8;
                        }

                        var649 = var651 - 0.029999999329447746;
                        double var525 = var639 - 0.25;
                        double var598 = var641 - 0.25;
                        double var618 = var643 - 0.25;
                        double var626 = var639 + 0.25;
                        double var630 = var641 + 0.25;
                        double var634 = var643 + 0.25;
                        Box var264 = new Box(var525, var598, var618, var626, var630, var634);
                        Box var48 = var264;
                        ClientWorld var266 = MINECRAFTCLIENT.world;
                        Object var414 = null;
                        Box var527 = var48;
                        Iterator var49 = var266.getOtherEntities((Entity)var414, var527).iterator();
                        boolean var50 = false;

                        label142: {
                           double var58;
                           double var60;
                           double var321;
                           label141: {
                              label140: {
                                 label139: {
                                    label168: {
                                       BlockHitResult var53;
                                       label137: {
                                          while (true) {
                                             if (var49.hasNext()) {
                                                Entity var51 = (Entity)var49.next();
                                                Entity var275 = var51;
                                                ClientPlayerEntity var416 = MINECRAFTCLIENT.player;
                                                if (var275 == var416 || !var51.canHit()) {
                                                   continue;
                                                }

                                                var50 = true;
                                                double var528 = var639;
                                                double var600 = var641;
                                                double var620 = var643;
                                                Vec3d var279 = new Vec3d(var528, var600, var620);
                                                Vec3d var657 = var279;
                                                Vec3d var530 = var46;
                                                Vec3d var575 = var657;
                                                ShapeType var602 = ShapeType.COLLIDER;
                                                FluidHandling var7 = FluidHandling.NONE;
                                                MinecraftClient var622 = MINECRAFTCLIENT;
                                                ClientPlayerEntity var623 = var622.player;
                                                RaycastContext var280 = new RaycastContext(var530, var575, var602, var7, var623);
                                                RaycastContext var52 = var280;
                                                MinecraftClient var281 = MINECRAFTCLIENT;
                                                ClientWorld var282 = var281.world;
                                                RaycastContext var417 = var52;
                                                BlockHitResult var283 = var282.raycast(var417);
                                                var53 = var283;
                                                boolean var284 = var50;
                                                if (var284) {
                                                   break;
                                                }
                                             } else {
                                                double var699 = var639;
                                                double var713 = var641;
                                                double var716 = var643;
                                                Vec3d var667 = new Vec3d(var699, var713, var716);
                                                Vec3d var719 = var667;
                                                Vec3d var700 = var46;
                                                Vec3d var712 = var719;
                                                ShapeType var714 = ShapeType.COLLIDER;
                                                FluidHandling var658 = FluidHandling.NONE;
                                                MinecraftClient var717 = MINECRAFTCLIENT;
                                                ClientPlayerEntity var718 = var717.player;
                                                RaycastContext var668 = new RaycastContext(var700, var712, var714, var658, var718);
                                                RaycastContext var659 = var668;
                                                MinecraftClient var669 = MINECRAFTCLIENT;
                                                ClientWorld var670 = var669.world;
                                                RaycastContext var697 = var659;
                                                BlockHitResult var671 = var670.raycast(var697);
                                                var53 = var671;
                                                boolean var672 = var50;
                                                if (var672) {
                                                   break;
                                                }
                                             }

                                             if (var53 == null) {
                                                continue label145;
                                             }

                                             Type var287 = var53.getType();
                                             Type var418 = Type.BLOCK;
                                             if (var287 != var418) {
                                                continue label145;
                                             }

                                             boolean var288 = var50;
                                             if (!var288) {
                                                break label168;
                                             }
                                             break label137;
                                          }

                                          boolean var673 = var50;
                                          if (!var673) {
                                             break label168;
                                          }
                                       }

                                       if (var53 == null) {
                                          break label142;
                                       }

                                       Type var291 = var53.getType();
                                       Type var419 = Type.BLOCK;
                                       if (var291 != var419) {
                                          break label142;
                                       }

                                       Vec3d var292 = var46;
                                       double var293 = var292.x;
                                       Vec3d var531 = var1;
                                       double var532 = var531.x;
                                       double var295 = var293 - var532;
                                       double var54 = var295;
                                       Vec3d var297 = var46;
                                       double var298 = var297.z;
                                       Vec3d var534 = var1;
                                       double var535 = var534.z;
                                       double var300 = var298 - var535;
                                       double var56 = var300;
                                       double var302 = var54;
                                       double var537 = var54;
                                       double var304 = var302 * var537;
                                       double var539 = var56;
                                       double var603 = var56;
                                       double var541 = var539 * var603;
                                       double var306 = var304 + var541;
                                       double var308 = Math.sqrt(var306);
                                       var58 = var308;
                                       Vec3d var310 = var46;
                                       double var311 = var310.y;
                                       Vec3d var543 = var1;
                                       double var544 = var543.y;
                                       double var313 = var311 - var544;
                                       double var315 = Math.abs(var313);
                                       var60 = var315;
                                       Vec3d var317 = var46;
                                       double var318 = var317.y;
                                       Vec3d var546 = var1;
                                       double var547 = var546.y;
                                       double var720;
                                       int var320 = (var720 = var318 - var547) == 0.0 ? 0 : (var720 < 0.0 ? -1 : 1);
                                       if (var320 > 0) {
                                          break label140;
                                       }
                                       break label139;
                                    }

                                    Vec3d var674 = var46;
                                    double var675 = var674.x;
                                    Vec3d var701 = var1;
                                    double var702 = var701.x;
                                    double var676 = var675 - var702;
                                    double var660 = var676;
                                    Vec3d var677 = var46;
                                    double var678 = var677.z;
                                    Vec3d var703 = var1;
                                    double var704 = var703.z;
                                    double var679 = var678 - var704;
                                    double var661 = var679;
                                    double var680 = var660;
                                    double var705 = var660;
                                    double var681 = var680 * var705;
                                    double var706 = var661;
                                    double var715 = var661;
                                    double var707 = var706 * var715;
                                    double var682 = var681 + var707;
                                    double var683 = Math.sqrt(var682);
                                    var58 = var683;
                                    Vec3d var684 = var46;
                                    double var685 = var684.y;
                                    Vec3d var708 = var1;
                                    double var709 = var708.y;
                                    double var686 = var685 - var709;
                                    double var687 = Math.abs(var686);
                                    var60 = var687;
                                    Vec3d var688 = var46;
                                    double var689 = var688.y;
                                    Vec3d var710 = var1;
                                    double var711 = var710.y;
                                    double var721;
                                    int var690 = (var721 = var689 - var711) == 0.0 ? 0 : (var721 < 0.0 ? -1 : 1);
                                    if (var690 > 0) {
                                       break label140;
                                    }
                                 }

                                 var321 = 0.5;
                                 break label141;
                              }

                              var321 = 2.0;
                           }

                           double var62 = var321;
                           double var323 = var60;
                           double var549 = var62;
                           if (var323 <= var549) {
                              double var326 = var58;
                              float var611 = (this.config8.getValue() - 1.0F) / 100.0F;
                              float var577 = 1.0F - var611;
                              double var553 = 5.0F * var577;
                              if (var326 <= var553) {
                                 switch ((ShortestAccurateEnum)this.config9.getValue()) {
                                    case Shortest:
                                       if (!Float.isNaN(var19)) {
                                          float var336 = var30;
                                          float var420 = var20;
                                          if (var336 > var420) {
                                             float var338 = var29;
                                             var19 = var338;
                                             float var339 = var30;
                                             var20 = var339;
                                          }
                                       } else {
                                          float var691 = var29;
                                          var19 = var691;
                                          float var692 = var30;
                                          var20 = var692;
                                       }
                                       break;
                                    case Accurate:
                                       double var348 = var58;
                                       double var555 = var21;
                                       if (var348 < var555) {
                                          var19 = var29;
                                          var20 = var30;
                                          var21 = var58;
                                       }
                                       break;
                                    case Longest:
                                       if (!Float.isNaN(var19)) {
                                          float var344 = var30;
                                          float var422 = var20;
                                          if (var344 < var422) {
                                             float var346 = var29;
                                             var19 = var346;
                                             float var347 = var30;
                                             var20 = var347;
                                          }
                                       } else {
                                          float var695 = var29;
                                          var19 = var695;
                                          float var696 = var30;
                                          var20 = var696;
                                       }
                                 }

                                 float var693 = var30;
                                 float var698 = 2.0F;
                                 float var694 = var693 + var698;
                                 var30 = var694;
                                 break;
                              }
                           }
                        }

                        float var340 = var30;
                        float var421 = 2.0F;
                        float var341 = var340 + var421;
                        var30 = var341;
                        break;
                     }
                  }
               }
            }
         case SetPosition:
            SetPositionVanillaEnum var3 = SetPositionVanillaEnum.SetPosition;
            Helper60.method1444(var1, var3);
            break;
         case Vanilla:
            SetPositionVanillaEnum var367 = SetPositionVanillaEnum.Vanilla;
            Helper60.method1444(var1, var367);
            break;
         case Path:
            SetPositionVanillaEnum var368 = SetPositionVanillaEnum.Path;
            Helper60.method1444(var1, var368);
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
         double var38 = this.config6.getValue().floatValue();
         boolean var50 = this.config7.getValue();
         HitResult var7 = var15.raycast(var38, 1.0F, var50);
         if (var7 instanceof BlockHitResult) {
            BlockPos var9 = ((BlockHitResult)var7).getBlockPos();
            ClientWorld var24 = MINECRAFTCLIENT.world;
            BlockPos var40 = var9;
            if (var24.getBlockState(var40).isAir()) {
               return;
            }

            Color var10 = Settings.getSettingsModule836().method840(30);
            Color var11 = Settings.getSettingsModule836().method840(145);
            LinesSidesEnum var12 = LinesSidesEnum.Both;
            MatrixStack var33 = var1.getMatrixStack135();
            BlockPos var45 = var9;
            Box var43 = new Box(var45);
            Color var44 = var10;
            Color var46 = var11;
            boolean var52 = var12.isFlag2023();
            boolean var53 = var12.isFlag2024();
            Helper117.method157(var33, var43, var44, var46, var52, var53);
         }
      }
   }

   static Packet<ServerPlayPacketListener> method1443(float var0, float var1, int var2) {
      Hand var4 = Hand.MAIN_HAND;
      return new PlayerInteractItemC2SPacket(var4, var2, var0, var1);
   }

   private static ToJsonHelper method1191(String var0, Runnable var1) {
      return new ToJsonHelper(var0, 76, var1);
   }
}
