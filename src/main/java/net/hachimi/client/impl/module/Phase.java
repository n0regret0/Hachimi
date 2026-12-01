package net.hachimi.client.impl.module;

import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NORMALSANDEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.BlockCollisionSpliteratorGetCollisioEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityOnPushOutOfBlocksEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager10;
import net.hachimi.client.impl.manager.Manager19;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper125;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Phase extends Rotation {
   private static Phase phaseModule;
   Config<NORMALSANDEnum> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Integer> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Float> config10;
   Config<Boolean> config11;
   Config<ScreenHotbarEnum> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Integer> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Double> x;
   Config<NormalPacketEnum6> w;
   Config<Boolean> v;
   Config<Float> u;
   Config<Float> t;
   Config<Boolean> s;

   public Phase() {
      super("Phase", "Allows player to phase through solid blocks", COMBATMISCEnum.EXPLOITS, 1000);
      NORMALSANDEnum var216 = NORMALSANDEnum.PEARL;
      NORMALSANDEnum[] var300 = NORMALSANDEnum.values();
      EnumConfig var81 = new EnumConfig<>("Mode", "The phase mode for clipping into blocks", var216, var300);
      Config var36 = this.register(var81);
      this.config1 = var36;
      Boolean var220 = false;
      BooleanConfig var82 = new BooleanConfig("GroundOnly", "Only throw pearl while on ground", var220, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var38 = this.register(var82);
      this.config2 = var38;
      Boolean var224 = false;
      BooleanConfig var83 = new BooleanConfig("WaitConfirm", "Only toggle when server confirm", var224, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var40 = this.register(var83);
      this.config6 = var40;
      Integer var228 = 70;
      Integer var309 = 85;
      Integer var363 = 90;
      NumberConfig var84 = new NumberConfig<>("Pitch", "The pitch to throw pearls", var228, var309, var363, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var42 = this.register(var84);
      this.config7 = var42;
      Boolean var232 = true;
      BooleanConfig var85 = new BooleanConfig("Correct", "Correct your throw angle", var232, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var44 = this.register(var85);
      this.config8 = var44;
      Boolean var236 = true;
      BooleanConfig var86 = new BooleanConfig("DynamicPitch", "Dynamically calc the pearl angel", var236, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2 && this.config8.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var46 = this.register(var86);
      this.config9 = var46;
      Float var240 = 0.0F;
      Float var318 = 0.3F;
      Float var365 = 1.0F;
      NumberConfig var87 = new NumberConfig<>("Factor", "Anchor distance", var240, var318, var365, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var16;
         if (var4 == var2 && this.config8.getValue() && this.config9.getValue()) {
            var16 = true;
         } else {
            var16 = false;
         }

         return var16;
      });
      Config var48 = this.register(var87);
      this.config10 = var48;
      Boolean var244 = true;
      BooleanConfig var88 = new BooleanConfig("ResistantOnly", "Only phase to blast resistant block", var244, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var16;
         if (var4 != var2 || !this.config8.getValue()) {
            var16 = false;
         } else if (this.config9.getValue()) {
            var16 = true;
         } else {
            var16 = false;
         }

         return var16;
      });
      Config var50 = this.register(var88);
      this.config11 = var50;
      ScreenHotbarEnum var247 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var323 = ScreenHotbarEnum.values();
      EnumConfig var89 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var247, var323, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var52 = this.register(var89);
      this.config12 = var52;
      Boolean var251 = true;
      BooleanConfig var90 = new BooleanConfig("Break", "Destroy obstacles in the way of the pearl phase", var251, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var54 = this.register(var90);
      this.config13 = var54;
      Boolean var255 = true;
      BooleanConfig var91 = new BooleanConfig("Scaffolding", "The obstacles to destroy", var255, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var56 = this.register(var91);
      this.config14 = var56;
      Integer var259 = 0;
      Integer var332 = 7;
      Integer var369 = 10;
      NumberConfig var92 = new NumberConfig<>("Priority", "Priority of mining", var259, var332, var369, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var15;
         if (var4 == var2 && this.config13.getValue() && this.config14.getValue()) {
            var15 = true;
         } else {
            var15 = false;
         }

         return var15;
      });
      Config var58 = this.register(var92);
      this.config15 = var58;
      Boolean var263 = true;
      BooleanConfig var93 = new BooleanConfig("Crystal", "The obstacles to destroy", var263, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var60 = this.register(var93);
      this.config16 = var60;
      Boolean var267 = true;
      BooleanConfig var94 = new BooleanConfig("ItemFrame", "The obstacles to destroy", var267, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var62 = this.register(var94);
      this.config17 = var62;
      Boolean var271 = true;
      BooleanConfig var95 = new BooleanConfig("Painting", "The obstacles to destroy", var271, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2 && this.config13.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var64 = this.register(var95);
      this.z = var64;
      Boolean var275 = true;
      BooleanConfig var96 = new BooleanConfig("Rotate", "Rotate to obstacles", var275, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2 && this.config13.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var66 = this.register(var96);
      this.y = var66;
      Double var280 = 0.0;
      Double var348 = 3.0;
      Double var372 = 6.0;
      NumberConfig var97 = new NumberConfig<>("BreakRange", "The distance of your reach", var280, var348, var372, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var11;
         if (var4 == var2 && this.config13.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var68 = this.register(var97);
      this.x = var68;
      NormalPacketEnum6 var283 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var350 = NormalPacketEnum6.values();
      EnumConfig var98 = new EnumConfig<>("Swing", "Swing side for throw pearl", var283, var350, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var70 = this.register(var98);
      this.w = var70;
      Boolean var287 = false;
      BooleanConfig var99 = new BooleanConfig("Raytrace", "Checks the landing position of the pearl", var287, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var72 = this.register(var99);
      this.v = var72;
      Float var291 = 0.001F;
      Float var356 = 0.003F;
      Float var376 = 10.0F;
      NumberConfig var100 = new NumberConfig<>("Blocks", "The blocks distance to phase clip", var291, var356, var376, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            NORMALSANDEnum var10 = NORMALSANDEnum.CLIP;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var8 = false;
         return var8;
      });
      Config var74 = this.register(var100);
      this.u = var74;
      Float var295 = 0.0F;
      Float var359 = 0.2F;
      Float var378 = 10.0F;
      NumberConfig var101 = new NumberConfig<>("Distance", "The distance to phase", var295, var359, var378, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            NORMALSANDEnum var10 = NORMALSANDEnum.CLIP;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var76 = this.register(var101);
      this.t = var76;
      Boolean var299 = true;
      BooleanConfig var102 = new BooleanConfig("AutoClip", "Automatically clips into the block", var299, () -> {
         Object var4 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            NORMALSANDEnum var10 = NORMALSANDEnum.CLIP;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var78 = this.register(var102);
      this.s = var78;
      phaseModule = this;
   }

   public static Phase getPhaseModule1272() {
      return phaseModule;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null && this.s.getValue()) {
         Object var21 = this.config1.getValue();
         NORMALSANDEnum var2 = NORMALSANDEnum.PEARL;
         if (var21 != var2) {
            Object var24 = this.config1.getValue();
            NORMALSANDEnum var47 = NORMALSANDEnum.CLIP;
            if (var24 != var47) {
               double var9 = Math.cos(Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F));
               double var11 = Math.sin(Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F));
               ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
               double var52 = MINECRAFTCLIENT.player.getX();
               double var70 = this.u.getValue().floatValue();
               double var56 = 1.0 * var70;
               double var72 = var9;
               double var58 = var56 * var72;
               double var90 = this.u.getValue().floatValue();
               double var76 = 0.0 * var90;
               double var92 = var11;
               double var78 = var76 * var92;
               double var60 = var58 + var78;
               double var54 = var52 + var60;
               double var64 = MINECRAFTCLIENT.player.getY();
               double var82 = MINECRAFTCLIENT.player.getZ();
               double var106 = this.u.getValue().floatValue();
               double var96 = 1.0 * var106;
               double var108 = var11;
               double var98 = var96 * var108;
               double var120 = this.u.getValue().floatValue();
               double var112 = 0.0 * var120;
               double var122 = var9;
               double var114 = var112 * var122;
               double var100 = var98 - var114;
               double var84 = var82 + var100;
               var46.setPosition(var54, var64, var84);
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         Object var16 = this.config1.getValue();
         NORMALSANDEnum var3 = NORMALSANDEnum.PEARL;
         if (var16 == var3) {
            Item var4 = Items.ENDER_PEARL;
            ScreenHotbarEnum var214 = this.config12.getValue();
            Helper112 var17 = new Helper112(var4, var214);
            Helper112 var7 = var17.getHelper1121968();
            if (var7.isFlag84()) {
               ItemCooldownManager var23 = MINECRAFTCLIENT.player.getItemCooldownManager();
               Item var151 = Items.ENDER_PEARL;
               if (var23.isCoolingDown(var151)) {
                  Phase var251 = this;
                  var251.execute53();
               } else {
                  if (this.config2.getValue()) {
                     if (!MINECRAFTCLIENT.player.isOnGround()) {
                        ClientWorld var35 = MINECRAFTCLIENT.world;
                        BlockPos var154 = MINECRAFTCLIENT.player.getBlockPos();
                        if (!(var35.getBlockState(var154).getBlock() instanceof LadderBlock)) {
                           return;
                        }
                     }

                     boolean var39 = Blink.isFlag415();
                     if (var39) {
                        return;
                     }
                  } else {
                     boolean var252 = Blink.isFlag415();
                     if (var252) {
                        return;
                     }
                  }

                  label115: {
                     if (this.config13.getValue()) {
                        Iterator var244;
                        label92: {
                           if (this.config14.getValue()) {
                              BlockPos var8 = Helper149.method2225(MINECRAFTCLIENT.player, true);
                              BlockPos var9 = var8.up();
                              SpeedMine var10 = SpeedMine.getSpeedMineModule1560();
                              if (var10 != null) {
                                 ClientWorld var58 = MINECRAFTCLIENT.world;
                                 BlockPos var156 = var8;
                                 if (var58.getBlockState(var156).getBlock() instanceof ScaffoldingBlock) {
                                    SpeedMine var149 = var10;
                                    BlockPos var196 = var8;
                                    int var211 = this.config15.getValue();
                                    boolean var150 = var149.method1584(var196, var211);
                                    return;
                                 }

                                 ClientWorld var63 = MINECRAFTCLIENT.world;
                                 BlockPos var157 = var9;
                                 if (var63.getBlockState(var157).getBlock() instanceof ScaffoldingBlock) {
                                    SpeedMine var67 = var10;
                                    BlockPos var158 = var9;
                                    int var201 = this.config15.getValue();
                                    boolean var68 = var67.method1584(var158, var201);
                                    return;
                                 }

                                 MinecraftClient var253 = MINECRAFTCLIENT;
                                 ClientWorld var254 = var253.world;
                                 Iterable var255 = var254.getEntities();
                                 Iterator var256 = var255.iterator();
                                 var244 = var256;
                                 break label92;
                              }
                           }

                           MinecraftClient var69 = MINECRAFTCLIENT;
                           ClientWorld var70 = var69.world;
                           Iterable var71 = var70.getEntities();
                           Iterator var72 = var71.iterator();
                           var244 = var72;
                        }

                        while (var244.hasNext()) {
                           Entity var246;
                           label108: {
                              label138: {
                                 var246 = (Entity)var244.next();
                                 if (var246 instanceof EndCrystalEntity) {
                                    if (this.config16.getValue()) {
                                       double var117 = var246.getY();
                                       double var204 = MINECRAFTCLIENT.player.getY();
                                       if (var117 < var204) {
                                          Box var121 = var246.getBoundingBox();
                                          Box var181 = MINECRAFTCLIENT.player.getBoundingBox();
                                          if (var121.intersects(var181)) {
                                             Entity var123 = var246;
                                             double var186 = this.x.getValue();
                                             boolean var240 = this.y.getValue();
                                             boolean var124 = Helper144.method1200(var123, var186, var240);
                                          }
                                       }
                                       continue;
                                    }

                                    Phase var85 = this;
                                    Config var86 = var85.config17;
                                    Object var87 = var86.getValue();
                                    Boolean var88 = (Boolean)var87;
                                    boolean var89 = var88;
                                    if (!var89) {
                                       break label138;
                                    }
                                 } else {
                                    Phase var257 = this;
                                    Config var258 = var257.config17;
                                    Object var259 = var258.getValue();
                                    Boolean var260 = (Boolean)var259;
                                    boolean var261 = var260;
                                    if (!var261) {
                                       break label138;
                                    }
                                 }

                                 if (var246 instanceof ItemFrameEntity var248) {
                                    Box var95 = var246.getBoundingBox();
                                    BlockPos var217 = MINECRAFTCLIENT.player.getBlockPos();
                                    Box var159 = new Box(var217);
                                    if (var95.intersects(var159)) {
                                       if (!var248.getHeldItemStack().isEmpty()) {
                                          Entity var100 = var246;
                                          double var164 = this.x.getValue();
                                          boolean var222 = this.y.getValue();
                                          boolean var101 = Helper144.method1200(var100, var164, var222);
                                       }

                                       Entity var102 = var246;
                                       double var170 = this.x.getValue();
                                       boolean var227 = this.y.getValue();
                                       boolean var103 = Helper144.method1200(var102, var170, var227);
                                    }
                                    continue;
                                 }

                                 Phase var104 = this;
                                 Config var105 = var104.z;
                                 Object var106 = var105.getValue();
                                 Boolean var107 = (Boolean)var106;
                                 boolean var108 = var107;
                                 if (!var108) {
                                    continue;
                                 }
                                 break label108;
                              }

                              Phase var262 = this;
                              Config var263 = var262.z;
                              Object var264 = var263.getValue();
                              Boolean var265 = (Boolean)var264;
                              boolean var266 = var265;
                              if (!var266) {
                                 continue;
                              }
                           }

                           if (var246 instanceof PaintingEntity) {
                              Box var112 = var246.getBoundingBox();
                              BlockPos var230 = MINECRAFTCLIENT.player.getBlockPos();
                              Box var172 = new Box(var230);
                              if (var112.intersects(var172)) {
                                 Entity var114 = var246;
                                 double var177 = this.x.getValue();
                                 boolean var235 = this.y.getValue();
                                 boolean var115 = Helper144.method1200(var114, var177, var235);
                                 return;
                              }
                           }
                        }

                        Manager6 var125 = Managers.manager6;
                        int var126 = var125.method77();
                        int var245 = var126;
                        Phase var127 = this;
                        float var128 = var127.method137();
                        float var247 = var128;
                        Phase var129 = this;
                        float var130 = var129.method363();
                        float var249 = var130;
                        Helper112 var131 = var7;
                        int var188 = var245;
                        var131.setValue83(var188);
                        float var132 = var247;
                        float var189 = var249;
                        Helper110.method755(var132, var189);
                        SingleplayerManager var133 = Managers.singleplayerManager;
                        float var190 = var247;
                        float var206 = var249;
                        SequencedPacketCreator var191 = var2 -> {
                           Hand var4x = Hand.MAIN_HAND;
                           return new PlayerInteractItemC2SPacket(var4x, var2, var190, var206);
                        };
                        var133.setValue614(var191);
                        Manager19 var134 = Managers.manager19;
                        byte var192 = 2;
                        float[] var193 = new float[var192];
                        byte var241 = 0;
                        float var6 = var247;
                        var193[var241] = var6;
                        byte var242 = 1;
                        float var243 = var249;
                        var193[var242] = var243;
                        var134.setValue577(var193);
                        Helper110.execute52();
                        Helper112 var135 = var7;
                        int var194 = var245;
                        var135.setValue199(var194);
                        Phase var136 = this;
                        Config var137 = var136.w;
                        Object var138 = var137.getValue();
                        NormalPacketEnum6 var139 = (NormalPacketEnum6)var138;
                        Hand var195 = Hand.MAIN_HAND;
                        var139.swing(var195);
                        Velocity var140 = Velocity.getVelocityModule1448();
                        if (var140 == null) {
                           break label115;
                        }
                     } else {
                        Manager6 var267 = Managers.manager6;
                        int var268 = var267.method77();
                        int var295 = var268;
                        Phase var269 = this;
                        float var270 = var269.method137();
                        float var296 = var270;
                        Phase var271 = this;
                        float var272 = var271.method363();
                        float var297 = var272;
                        Helper112 var273 = var7;
                        int var283 = var295;
                        var273.setValue83(var283);
                        float var274 = var296;
                        float var284 = var297;
                        Helper110.method755(var274, var284);
                        SingleplayerManager var275 = Managers.singleplayerManager;
                        float var285 = var296;
                        float var291 = var297;
                        SequencedPacketCreator var286 = var2 -> {
                           Hand var4x = Hand.MAIN_HAND;
                           return new PlayerInteractItemC2SPacket(var4x, var2, var285, var291);
                        };
                        var275.setValue614(var286);
                        Manager19 var276 = Managers.manager19;
                        byte var287 = 2;
                        float[] var288 = new float[var287];
                        byte var292 = 0;
                        float var250 = var296;
                        var288[var292] = var250;
                        byte var293 = 1;
                        float var294 = var297;
                        var288[var293] = var294;
                        var276.setValue577(var288);
                        Helper110.execute52();
                        Helper112 var277 = var7;
                        int var289 = var295;
                        var277.setValue199(var289);
                        Phase var278 = this;
                        Config var279 = var278.w;
                        Object var280 = var279.getValue();
                        NormalPacketEnum6 var281 = (NormalPacketEnum6)var280;
                        Hand var290 = Hand.MAIN_HAND;
                        var281.swing(var290);
                        Velocity var282 = Velocity.getVelocityModule1448();
                        if (var282 == null) {
                           break label115;
                        }
                     }

                     Velocity.getVelocityModule1448().n.execute1919();
                  }

                  if (!this.config6.getValue()) {
                     this.execute53();
                  }
               }
            } else {
               Phase var25 = this;
               var25.execute53();
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var16 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var16 == var3) {
         Object var19 = this.config1.getValue();
         NORMALSANDEnum var59 = NORMALSANDEnum.CLIP;
         if (var19 == var59 && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.isOnGround()) {
            if (MINECRAFTCLIENT.player.isRiding()) {
               return;
            }

            Vec3d var9 = MINECRAFTCLIENT.player.getBlockPos().toCenterPos();
            double var33 = var9.x;
            double var63 = MINECRAFTCLIENT.player.getX();
            boolean var38;
            if (var33 - var63 > 0.0) {
               var38 = true;
            } else {
               var38 = false;
            }

            boolean var10 = var38;
            double var40 = var9.z;
            double var69 = MINECRAFTCLIENT.player.getZ();
            boolean var58;
            if (var40 - var69 > 0.0) {
               var58 = true;
            } else {
               var58 = false;
            }

            boolean var11 = var58;
            double var46 = var9.x;
            double var73 = 0.20000000009497754;
            byte var90;
            if (var10) {
               var90 = -1;
            } else {
               var90 = 1;
            }

            double var84 = var90;
            double var75 = var73 * var84;
            double var12 = var46 + var75;
            double var51 = var9.z;
            double var77 = 0.2000000000949811;
            byte var87;
            if (var11) {
               var87 = -1;
            } else {
               var87 = 1;
            }

            double var88 = var87;
            double var79 = var77 * var88;
            double var14 = var51 + var79;
            ClientPlayerEntity var56 = MINECRAFTCLIENT.player;
            double var60 = var12;
            double var82 = MINECRAFTCLIENT.player.getY();
            double var7 = var14;
            var56.setPosition(var60, var82, var7);
            this.execute53();
            return;
         }
      }
   }

   @EventListener
   public void onBlockCollisionSpliteratorGetCollisioEvent(BlockCollisionSpliteratorGetCollisioEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         switch ((NORMALSANDEnum)this.config1.getValue()) {
            case NORMAL:
               VoxelShape var16 = var1.getVoxelShape431();
               VoxelShape var49 = VoxelShapes.empty();
               if (var16 != var49) {
                  double var20 = var1.getVoxelShape431().getBoundingBox().maxY;
                  double var54 = MINECRAFTCLIENT.player.getBoundingBox().minY;
                  if (var20 > var54 && MINECRAFTCLIENT.player.isSneaking()) {
                     var1.cancel();
                     VoxelShape var50 = VoxelShapes.empty();
                     var1.setValue432(var50);
                     return;
                  }
               }
               break;
            case SAND:
               var1.cancel();
               VoxelShape var3 = VoxelShapes.empty();
               var1.setValue432(var3);
               MINECRAFTCLIENT.player.noClip = true;
               break;
            case CLIMB:
               if (MINECRAFTCLIENT.player.horizontalCollision) {
                  var1.cancel();
                  VoxelShape var51 = VoxelShapes.empty();
                  var1.setValue432(var51);
               }

               if (!MINECRAFTCLIENT.player.input.sneaking) {
                  if (MINECRAFTCLIENT.player.input.jumping) {
                     double var44 = var1.getBlockPos406().getY();
                     double var58 = MINECRAFTCLIENT.player.getY();
                     if (var44 > var58) {
                        BlockCollisionSpliteratorGetCollisioEvent var47 = var1;
                        var47.cancel();
                     }
                  }
               } else {
                  BlockCollisionSpliteratorGetCollisioEvent var60 = var1;
                  var60.cancel();
               }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      switch ((NORMALSANDEnum)this.config1.getValue()) {
         case NORMAL:
            if (MINECRAFTCLIENT.player.isSneaking() && this.isFlag415()) {
               float var12 = MINECRAFTCLIENT.player.getYaw();
               ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
               Box var43 = MINECRAFTCLIENT.player.getBoundingBox();
               double var66 = this.t.getValue().floatValue();
               double var77 = Math.cos(Math.toRadians(var12 + 90.0F));
               double var68 = var66 * var77;
               double var85 = this.t.getValue().floatValue();
               double var94 = Math.sin(Math.toRadians(var12 + 90.0F));
               double var87 = var85 * var94;
               Box var44 = var43.offset(var68, 0.0, var87);
               var26.setBoundingBox(var44);
            }
            break;
         case SAND:
            Managers.manager10.setValue360(0.0);
            if (MINECRAFTCLIENT.isWindowFocused()) {
               if (MINECRAFTCLIENT.player.input.jumping) {
                  Manager10 var34 = Managers.manager10;
                  double var52 = MINECRAFTCLIENT.player.getVelocity().y + 0.3;
                  var34.setValue360(var52);
               }

               if (MINECRAFTCLIENT.player.input.sneaking) {
                  Manager10 var39 = Managers.manager10;
                  double var59 = MINECRAFTCLIENT.player.getVelocity().y - 0.3;
                  var39.setValue360(var59);
               }
            }

            MINECRAFTCLIENT.player.noClip = true;
            break;
         default:
            return;
      }
   }

   @EventListener
   public void onClientPlayerEntityOnPushOutOfBlocksEvent(ClientPlayerEntityOnPushOutOfBlocksEvent var1) {
      var1.cancel();
   }

   public boolean isFlag415() {
      Box var15 = MINECRAFTCLIENT.player.getBoundingBox();
      int var16 = MathHelper.floor(var15.minX);

      while (true) {
         int var25 = var16;
         int var47 = MathHelper.floor(var15.maxX) + 1;
         if (var25 >= var47) {
            return false;
         }

         int var17 = MathHelper.floor(var15.minY);

         while (true) {
            int var30 = var17;
            int var52 = MathHelper.floor(var15.maxY) + 1;
            if (var30 >= var52) {
               var16++;
               break;
            }

            int var18 = MathHelper.floor(var15.minZ);

            while (true) {
               int var35 = var18;
               int var57 = MathHelper.floor(var15.maxZ) + 1;
               if (var35 >= var57) {
                  var17++;
                  break;
               }

               ClientWorld var37 = MINECRAFTCLIENT.world;
               int var4 = var16;
               int var5 = var17;
               int var6 = var18;
               BlockPos var58 = new BlockPos(var4, var5, var6);
               if (var37.getBlockState(var58).blocksMovement()) {
                  Box var40 = var15;
                  double var63 = var16;
                  double var66 = var17;
                  double var68 = var18;
                  double var72 = var16 + 1.0;
                  double var77 = var17 + 1.0;
                  double var82 = var18 + 1.0;
                  Box var59 = new Box(var63, var66, var68, var72, var77, var82);
                  if (var40.intersects(var59)) {
                     return true;
                  }

                  var18++;
               } else {
                  var18++;
               }
            }
         }
      }
   }

   private Vec3d getVec3d349() {
      BlockPos var7 = MINECRAFTCLIENT.player.getBlockPos();
      Vec3d var8 = MINECRAFTCLIENT.player.getPos();
      Vec3d var9 = var7.toBottomCenterPos();
      float var10 = this.config10.getValue();
      Vec3d var11 = var9;
      double var12 = 1.7976931348623157E308;
      int[] var42 = new int[]{1, -1};
      int[] var14 = var42;
      int[] var15 = var14;
      int var16 = var15.length;
      int var17 = 0;

      while (true) {
         int var47 = var17;
         int var98 = var16;
         if (var47 >= var98) {
            return var11;
         }

         int[] var48 = var15;
         int var99 = var17;
         int var18 = var48[var99];
         int[] var19 = var14;
         int var20 = var19.length;
         int var21 = 0;

         while (true) {
            int var54 = var21;
            int var100 = var20;
            if (var54 >= var100) {
               var17++;
               break;
            }

            int[] var55 = var19;
            int var101 = var21;
            int var22 = var55[var101];
            boolean var163;
            if (!this.config11.getValue()) {
               boolean var77;
               label59: {
                  ClientWorld var63 = MINECRAFTCLIENT.world;
                  BlockPos var102 = var7;
                  int var127 = var18;
                  BlockPos var103 = var102.add(var127, 0, 0);
                  if (var63.isAir(var103)) {
                     ClientWorld var66 = MINECRAFTCLIENT.world;
                     BlockPos var104 = var7;
                     int var151 = var22;
                     BlockPos var105 = var104.add(0, 0, var151);
                     if (var66.isAir(var105)) {
                        ClientWorld var69 = MINECRAFTCLIENT.world;
                        BlockPos var106 = var7;
                        int var129 = var18;
                        int var152 = var22;
                        BlockPos var107 = var106.add(var129, 0, var152);
                        if (var69.isAir(var107)) {
                           BlockPos var108 = var7;
                           int var130 = var18;
                           BlockPos var109 = var108.add(var130, 0, 0);
                           if (!this.method438(var109)) {
                              BlockPos var110 = var7;
                              int var154 = var22;
                              BlockPos var111 = var110.add(0, 0, var154);
                              if (!this.method438(var111)) {
                                 BlockPos var112 = var7;
                                 int var132 = var18;
                                 int var155 = var22;
                                 BlockPos var113 = var112.add(var132, 0, var155);
                                 if (this.method438(var113)) {
                                    var77 = true;
                                 } else {
                                    var77 = false;
                                 }
                                 break label59;
                              }
                           }
                        }
                     }
                  }

                  var77 = true;
               }

               var163 = var77;
            } else {
               boolean var96;
               label51: {
                  BlockPos var120 = var7;
                  int var136 = var18;
                  BlockPos var121 = var120.add(var136, 0, 0);
                  if (!this.method438(var121)) {
                     BlockPos var122 = var7;
                     int var157 = var22;
                     BlockPos var123 = var122.add(0, 0, var157);
                     if (!this.method438(var123)) {
                        BlockPos var124 = var7;
                        int var138 = var18;
                        int var158 = var22;
                        BlockPos var125 = var124.add(var138, 0, var158);
                        if (this.method438(var125)) {
                           var96 = true;
                        } else {
                           var96 = false;
                        }
                        break label51;
                     }
                  }

                  var96 = true;
               }

               var163 = var96;
            }

            if (var163) {
               Vec3d var79 = var9;
               float var115 = var18;
               float var133 = var10;
               double var117 = var115 * var133;
               float var159 = var22;
               float var6 = var10;
               double var161 = var159 * var6;
               Vec3d var23 = var79.add(var117, 0.0, var161);
               Vec3d var81 = var23;
               Vec3d var119 = var8;
               double var24 = var81.distanceTo(var119);
               double var84 = var24;
               double var134 = var12;
               if (var84 < var134) {
                  var12 = var24;
                  var11 = var23;
               }
            }

            var21++;
         }
      }
   }

   private boolean method438(BlockPos var1) {
      boolean var6;
      if (!Helper125.method696(var1)) {
         if (Helper125.method603(var1)) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = true;
      }

      return var6;
   }

   private float method137() {
      if (this.config8.getValue()) {
         if (this.config9.getValue()) {
            Vec3d var3 = this.getVec3d349();
            if (var3 != null) {
               return Helper110.method1962(var3)[0];
            }

            MinecraftClient var32 = MINECRAFTCLIENT;
            ClientPlayerEntity var33 = var32.player;
            BlockPos var34 = var33.getBlockPos();
            Vec3d var35 = var34.toCenterPos();
            float[] var36 = Helper110.method1962(var35);
            byte var39 = 0;
            float var37 = var36[var39];
            float var40 = 180.0F;
            float var38 = var37 - var40;
            return MathHelper.wrapDegrees(var38);
         } else {
            MinecraftClient var22 = MINECRAFTCLIENT;
            ClientPlayerEntity var23 = var22.player;
            BlockPos var24 = var23.getBlockPos();
            Vec3d var25 = var24.toCenterPos();
            float[] var26 = Helper110.method1962(var25);
            byte var30 = 0;
            float var27 = var26[var30];
            float var31 = 180.0F;
            float var28 = var27 - var31;
            return MathHelper.wrapDegrees(var28);
         }
      } else {
         return MINECRAFTCLIENT.player.getYaw();
      }
   }

   private float method363() {
      if (this.config8.getValue()) {
         if (this.config9.getValue()) {
            Vec3d var3 = this.getVec3d349();
            if (var3 != null) {
               return Helper110.method1962(var3)[1];
            }
         }

         Phase var25 = this;
         Config var26 = var25.config7;
         Object var27 = var26.getValue();
         Integer var28 = (Integer)var27;
         int var29 = var28;
         return var29;
      } else {
         Phase var19 = this;
         Config var20 = var19.config7;
         Object var21 = var20.getValue();
         Integer var22 = (Integer)var21;
         int var23 = var22;
         return var23;
      }
   }

   public boolean isFlag764() {
      return this.v.getValue();
   }
}
