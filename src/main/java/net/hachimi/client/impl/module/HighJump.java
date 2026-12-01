package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.IDLEOPENINGEnum;
import net.hachimi.client.api.enums.JUMPSHULKEREnum;
import net.hachimi.client.api.enums.NormalDynamicEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class HighJump extends Toggle {
   Config<JUMPSHULKEREnum> config1;
   private static final float FLOATVAL = 0.42F;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<NormalDynamicEnum> config7;
   Config<Float> config8;
   Config<Integer> config9;
   Config<Integer> config10;
   Config<Integer> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Integer> config14;
   Config<Float> config15;
   Config<Float> config16;
   Config<Integer> config17;
   Config<Float> config18;
   private IDLEOPENINGEnum iDLEOPENINGEnum;
   private BlockPos blockPos;
   private int z;
   private int y;
   private int x;
   private int w;
   private double v;
   private int u;

   public HighJump() {
      super("HighJump", "Makes you jump higher, or fly using shulker lid cycling.", COMBATMISCEnum.MOVEMENT);
      JUMPSHULKEREnum var168 = JUMPSHULKEREnum.JUMP;
      JUMPSHULKEREnum[] var224 = JUMPSHULKEREnum.values();
      EnumConfig var76 = new EnumConfig<>("Mode", "JUMP = jump strength override  |  SHULKER = shulker lid cycling fly", var168, var224);
      Config var36 = this.register(var76);
      this.config1 = var36;
      Float var172 = 0.0F;
      Float var227 = 1.0F;
      Float var266 = 5.0F;
      NumberConfig var77 = new NumberConfig<>("Strength", "Jump strength multiplier", var172, var227, var266, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.JUMP;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var38 = this.register(var77);
      this.config2 = var38;
      Boolean var176 = true;
      BooleanConfig var78 = new BooleanConfig("InMovement", "Apply jump strength only while moving", var176, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.JUMP;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var40 = this.register(var78);
      this.config6 = var40;
      NormalDynamicEnum var179 = NormalDynamicEnum.Normal;
      NormalDynamicEnum[] var232 = NormalDynamicEnum.values();
      EnumConfig var79 = new EnumConfig<>("FlyMode", "Normal = fixed speed  |  Dynamic = exponential ramp", var179, var232, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var42 = this.register(var79);
      this.config7 = var42;
      Float var183 = 0.1F;
      Float var235 = 0.5F;
      Float var270 = 2.0F;
      NumberConfig var80 = new NumberConfig<>("Speed", "Fly speed in blocks/tick", var183, var235, var270, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         if (var4 == var2) {
            Object var7 = this.config7.getValue();
            NormalDynamicEnum var10 = NormalDynamicEnum.Normal;
            if (var7 == var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var44 = this.register(var80);
      this.config8 = var44;
      Integer var187 = 10;
      Integer var238 = 40;
      Integer var272 = 80;
      NumberConfig var81 = new NumberConfig<>("AntiKick", "Ticks between anti-kick drops", var187, var238, var272, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var46 = this.register(var81);
      this.config9 = var46;
      Integer var191 = 2;
      Integer var241 = 6;
      Integer var274 = 12;
      NumberConfig var82 = new NumberConfig<>("OpenTicks", "Ticks to hold shulker lid open before closing", var191, var241, var274, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var48 = this.register(var82);
      this.config10 = var48;
      Integer var195 = 8;
      Integer var244 = 13;
      Integer var276 = 20;
      NumberConfig var83 = new NumberConfig<>("CloseTicks", "Ticks to wait before reopening shulker lid", var195, var244, var276, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var50 = this.register(var83);
      this.config11 = var50;
      Boolean var199 = false;
      BooleanConfig var84 = new BooleanConfig("LockY", "Hold altitude when not pressing Jump or Sneak", var199, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var52 = this.register(var84);
      this.config12 = var52;
      Boolean var203 = false;
      BooleanConfig var85 = new BooleanConfig("AutoFlyUp", "Automatically fly upwards once player is above StartY", var203, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var54 = this.register(var85);
      this.config13 = var54;
      Integer var207 = 0;
      Integer var253 = 365;
      Integer var278 = 500;
      NumberConfig var86 = new NumberConfig<>("AutoFlyUp-StartY", "Y height above which AutoFlyUp activates", var207, var253, var278, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var10;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var56 = this.register(var86);
      this.config14 = var56;
      Float var211 = 0.1F;
      Float var256 = 0.42F;
      Float var280 = 1.5F;
      NumberConfig var87 = new NumberConfig<>("DynBase", "Starting speed for Dynamic mode", var211, var256, var280, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         if (var4 == var2) {
            Object var7 = this.config7.getValue();
            NormalDynamicEnum var10 = NormalDynamicEnum.Dynamic;
            if (var7 == var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var58 = this.register(var87);
      this.config15 = var58;
      Float var215 = 1.01F;
      Float var259 = 1.42F;
      Float var282 = 3.0F;
      NumberConfig var88 = new NumberConfig<>("DynMultiplier", "Speed multiplied by this value every interval", var215, var259, var282, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var9;
         if (var4 == var2) {
            Object var7 = this.config7.getValue();
            NormalDynamicEnum var10 = NormalDynamicEnum.Dynamic;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var60 = this.register(var88);
      this.config16 = var60;
      Integer var219 = 4;
      Integer var262 = 12;
      Integer var284 = 40;
      NumberConfig var89 = new NumberConfig<>("DynJumpTime", "Jump cadence in ticks — interval = JumpTime / 2 / Multiplier", var219, var262, var284, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var8;
         if (var4 == var2) {
            Object var7 = this.config7.getValue();
            NormalDynamicEnum var10 = NormalDynamicEnum.Dynamic;
            if (var7 == var10) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = false;
         }

         return var8;
      });
      Config var62 = this.register(var89);
      this.config17 = var62;
      Float var223 = 0.0F;
      Float var265 = 0.0F;
      Float var286 = 50.0F;
      NumberConfig var90 = new NumberConfig<>("DynCap", "Maximum speed cap (0 = uncapped)", var223, var265, var286, () -> {
         Object var4 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         boolean var9;
         if (var4 == var2) {
            Object var7 = this.config7.getValue();
            NormalDynamicEnum var10 = NormalDynamicEnum.Dynamic;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var64 = this.register(var90);
      this.config18 = var64;
      IDLEOPENINGEnum var65 = IDLEOPENINGEnum.IDLE;
      this.iDLEOPENINGEnum = var65;
      Object var66 = null;
      this.blockPos = (BlockPos)var66;
      this.z = 0;
      this.y = -1;
      this.x = -1;
      this.w = 0;
      this.v = 0.0;
      this.u = 0;
   }

   @Override
   public void execute54() {
      this.execute59();
   }

   @Override
   public void onDisable() {
      Object var4 = this.config1.getValue();
      JUMPSHULKEREnum var2 = JUMPSHULKEREnum.JUMP;
      if (var4 == var2) {
         if (MINECRAFTCLIENT.player != null) {
            this.execute61();
         }
      } else {
         if (MINECRAFTCLIENT.player != null) {
            MINECRAFTCLIENT.player.setNoGravity(false);
            ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
            Vec3d var20 = Vec3d.ZERO;
            var13.setVelocity(var20);
         }

         IDLEOPENINGEnum var15 = this.iDLEOPENINGEnum;
         IDLEOPENINGEnum var21 = IDLEOPENINGEnum.IDLE;
         if (var15 != var21) {
            this.execute949();
            this.execute973();
         }

         this.execute59();
      }
   }

   private void execute59() {
      IDLEOPENINGEnum var2 = IDLEOPENINGEnum.IDLE;
      this.iDLEOPENINGEnum = var2;
      Object var10 = null;
      this.blockPos = (BlockPos)var10;
      this.z = 0;
      this.y = -1;
      this.x = -1;
      this.w = 0;
      this.v = 0.0;
      this.u = 0;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            Object var9 = this.config1.getValue();
            JUMPSHULKEREnum var12 = JUMPSHULKEREnum.JUMP;
            if (var9 == var12) {
               this.execute60();
            } else {
               this.execute62();
            }
         }
      }
   }

   private void execute60() {
      if (!this.config6.getValue()) {
         if (Helper106.isFlag87()) {
            this.execute61();
         } else {
            HighJump var9 = this;
            HighJump var2 = this;
            Config var10 = var2.config2;
            Object var11 = var10.getValue();
            Float var12 = (Float)var11;
            float var13 = var12;
            var9.setValue358(var13);
         }
      } else {
         HighJump var15 = this;
         HighJump var14 = this;
         Config var16 = var14.config2;
         Object var17 = var16.getValue();
         Float var18 = (Float)var17;
         float var19 = var18;
         var15.setValue358(var19);
      }
   }

   private void execute61() {
      this.setValue358(0.42F);
   }

   private void setValue358(float var1) {
      ClientPlayerEntity var5 = MINECRAFTCLIENT.player;
      RegistryEntry var3 = EntityAttributes.GENERIC_JUMP_STRENGTH;
      EntityAttributeInstance var4 = var5.getAttributeInstance(var3);
      if (var4 != null) {
         EntityAttributeInstance var8 = var4;
         double var10 = var1;
         var8.setBaseValue(var10);
      }
   }

   private void execute62() {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            IDLEOPENINGEnum var31 = this.iDLEOPENINGEnum;
            IDLEOPENINGEnum var2 = IDLEOPENINGEnum.IDLE;
            if (var31 == var2) {
               BlockPos var199 = this.getBlockPos406();
               this.blockPos = var199;
               if (this.blockPos != null) {
                  this.execute967();
                  this.execute948();
                  IDLEOPENINGEnum var200 = IDLEOPENINGEnum.OPENING;
                  this.iDLEOPENINGEnum = var200;
                  this.z = 0;
               }
            } else {
               int var203 = this.z + 1;
               this.z = var203;
               IDLEOPENINGEnum var41 = this.iDLEOPENINGEnum;
               IDLEOPENINGEnum var204 = IDLEOPENINGEnum.OPENING;
               if (var41 == var204) {
                  int var43 = this.z;
                  int var209 = this.config10.getValue();
                  if (var43 >= var209) {
                     this.execute949();
                     IDLEOPENINGEnum var210 = IDLEOPENINGEnum.CLOSING;
                     this.iDLEOPENINGEnum = var210;
                     this.z = 0;
                  }
               } else {
                  IDLEOPENINGEnum var192 = this.iDLEOPENINGEnum;
                  IDLEOPENINGEnum var224 = IDLEOPENINGEnum.CLOSING;
                  if (var192 == var224) {
                     int var194 = this.z;
                     int var229 = this.config11.getValue();
                     if (var194 >= var229) {
                        this.execute948();
                        IDLEOPENINGEnum var230 = IDLEOPENINGEnum.OPENING;
                        this.iDLEOPENINGEnum = var230;
                        this.z = 0;
                     }
                  }
               }

               double var10;
               double var12;
               double var14;
               double var16;
               label92: {
                  label91: {
                     MINECRAFTCLIENT.player.fallDistance = 0.0F;
                     MINECRAFTCLIENT.player.setNoGravity(true);
                     var10 = 0.0;
                     var12 = 0.0;
                     var14 = 0.0;
                     var16 = this.method138();
                     if (this.config13.getValue()) {
                        double var67 = MINECRAFTCLIENT.player.getY();
                        double var237 = this.config14.getValue().intValue();
                        if (var67 >= var237) {
                           var12 = var16;
                           break label92;
                        }

                        MinecraftClient var177 = MINECRAFTCLIENT;
                        GameOptions var178 = var177.options;
                        KeyBinding var179 = var178.jumpKey;
                        boolean var180 = var179.isPressed();
                        if (var180) {
                           break label91;
                        }
                     } else {
                        MinecraftClient var316 = MINECRAFTCLIENT;
                        GameOptions var317 = var316.options;
                        KeyBinding var318 = var317.jumpKey;
                        boolean var319 = var318.isPressed();
                        if (var319) {
                           break label91;
                        }
                     }

                     if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
                        var12 = -var16;
                     }
                     break label92;
                  }

                  var12 = var16;
               }

               float var18 = MINECRAFTCLIENT.player.getYaw();
               double var19 = 0.0;
               double var21 = 0.0;
               if (MINECRAFTCLIENT.options.forwardKey.isPressed()) {
                  var19++;
               }

               if (MINECRAFTCLIENT.options.backKey.isPressed()) {
                  var19--;
               }

               if (MINECRAFTCLIENT.options.leftKey.isPressed()) {
                  var21++;
               }

               if (MINECRAFTCLIENT.options.rightKey.isPressed()) {
                  var21--;
               }

               if (var19 == 0.0) {
                  if (var21 != 0.0) {
                     float var117 = var18;
                     double var118 = var117;
                     double var120 = Math.toRadians(var118);
                     double var23 = var120;
                     double var122 = var19;
                     double var251 = var19;
                     double var124 = var122 * var251;
                     double var253 = var21;
                     double var6 = var21;
                     double var255 = var253 * var6;
                     double var126 = var124 + var255;
                     double var128 = Math.sqrt(var126);
                     double var25 = var128;
                     double var130 = var19;
                     double var257 = var25;
                     double var132 = var130 / var257;
                     double var290 = var132;
                     double var134 = var21;
                     double var259 = var25;
                     double var136 = var134 / var259;
                     double var292 = var136;
                     double var138 = var292;
                     double var261 = var23;
                     double var263 = Math.cos(var261);
                     double var140 = var138 * var263;
                     double var265 = var290;
                     double var282 = var23;
                     double var284 = Math.sin(var282);
                     double var267 = var265 * var284;
                     double var142 = var140 - var267;
                     double var269 = var16;
                     double var144 = var142 * var269;
                     var10 = var144;
                     double var146 = var290;
                     double var271 = var23;
                     double var273 = Math.cos(var271);
                     double var148 = var146 * var273;
                     double var275 = var292;
                     double var286 = var23;
                     double var288 = Math.sin(var286);
                     double var277 = var275 * var288;
                     double var150 = var148 + var277;
                     double var279 = var16;
                     double var152 = var150 * var279;
                     var14 = var152;
                  }
               } else {
                  float var297 = var18;
                  double var298 = var297;
                  double var299 = Math.toRadians(var298);
                  double var295 = var299;
                  double var300 = var19;
                  double var320 = var19;
                  double var301 = var300 * var320;
                  double var321 = var21;
                  double var294 = var21;
                  double var322 = var321 * var294;
                  double var302 = var301 + var322;
                  double var303 = Math.sqrt(var302);
                  double var296 = var303;
                  double var304 = var19;
                  double var323 = var296;
                  double var305 = var304 / var323;
                  double var339 = var305;
                  double var306 = var21;
                  double var324 = var296;
                  double var307 = var306 / var324;
                  double var340 = var307;
                  double var308 = var340;
                  double var325 = var295;
                  double var326 = Math.cos(var325);
                  double var309 = var308 * var326;
                  double var327 = var339;
                  double var335 = var295;
                  double var336 = Math.sin(var335);
                  double var328 = var327 * var336;
                  double var310 = var309 - var328;
                  double var329 = var16;
                  double var311 = var310 * var329;
                  var10 = var311;
                  double var312 = var339;
                  double var330 = var295;
                  double var331 = Math.cos(var330);
                  double var313 = var312 * var331;
                  double var332 = var340;
                  double var337 = var295;
                  double var338 = Math.sin(var337);
                  double var333 = var332 * var338;
                  double var314 = var313 + var333;
                  double var334 = var16;
                  double var315 = var314 * var334;
                  var14 = var315;
               }

               if (this.config12.getValue() && !MINECRAFTCLIENT.options.jumpKey.isPressed() && !MINECRAFTCLIENT.options.sneakKey.isPressed()) {
                  var12 = 0.0;
               }

               int var215 = this.w + 1;
               this.w = var215;
               int var171 = this.w;
               int var220 = this.config9.getValue();
               if (var171 >= var220) {
                  var12 = -0.04;
                  this.w = 0;
               }

               ClientPlayerEntity var176 = MINECRAFTCLIENT.player;
               double var222 = var10;
               double var4 = var12;
               double var8 = var14;
               var176.setVelocity(var222, var4, var8);
            }
         }
      }
   }

   private double method138() {
      Object var12 = this.config7.getValue();
      NormalDynamicEnum var2 = NormalDynamicEnum.Normal;
      if (var12 == var2) {
         return this.config8.getValue().floatValue();
      }

      int var58 = this.u + 1;
      this.u = var58;
      double var6 = this.config16.getValue().floatValue();
      double var66 = this.config17.getValue().intValue() / 2.0;
      double var102 = var6;
      int var70 = (int)(var66 / var102);
      int var8 = Math.max(1, var70);
      int var24 = this.u;
      int var71 = var8;
      if (var24 >= var71) {
         this.u = 0;
         HighJump var26 = this;
         double var80;
         if (this.v == 0.0) {
            var80 = this.config15.getValue().floatValue();
         } else {
            double var78 = this.v;
            double var106 = var6;
            var80 = var78 * var106;
         }

         var26.v = var80;
         double var9 = this.config18.getValue().floatValue();
         if (var9 > 0.0) {
            double var38 = this.v;
            double var98 = var9;
            if (var38 > var98) {
               double var82 = var9;
               this.v = var82;
            }
         }
      }

      if (this.v == 0.0) {
         double var89 = this.config15.getValue().floatValue();
         this.v = var89;
      }

      return this.v;
   }

   private void execute948() {
      if (this.blockPos != null) {
         if (MINECRAFTCLIENT.player != null) {
            Vec3d var10 = Vec3d.ofCenter(this.blockPos).add(0.0, 0.5, 0.0);
            Vec3d var4 = var10;
            Direction var23 = Direction.UP;
            BlockPos var24 = this.blockPos;
            BlockHitResult var19 = new BlockHitResult(var4, var23, var24, false);
            BlockHitResult var11 = var19;
            Managers.singleplayerManager.setValue614(var1 -> {
               Hand var3 = Hand.MAIN_HAND;
               return new PlayerInteractBlockC2SPacket(var3, var11, var1);
            });
         }
      }
   }

   private void execute949() {
      if (this.x >= 0) {
         SingleplayerManager var5 = Managers.singleplayerManager;
         int var8 = this.x;
         CloseHandledScreenC2SPacket var2 = new CloseHandledScreenC2SPacket(var8);
         var5.setValue612(var2);
         this.x = -1;
      }
   }

   private void execute967() {
      if (MINECRAFTCLIENT.player != null) {
         int var28 = Managers.manager6.method77();
         this.y = var28;

         for (int var3 = 0; var3 < 9; var3++) {
            PlayerInventory var24 = MINECRAFTCLIENT.player.getInventory();
            int var34 = var3;
            if (var24.getStack(var34).isEmpty()) {
               int var35 = var3;
               this.setValue199(var35);
               return;
            }
         }

         int var36 = 0;

         while (var36 < 9) {
            PlayerInventory var13 = MINECRAFTCLIENT.player.getInventory();
            int var31 = var36;
            ItemStack var4 = var13.getStack(var31);
            if (!var4.isEmpty()) {
               if (!(var4.getItem() instanceof BlockItem)) {
                  int var32 = var36;
                  this.setValue199(var32);
                  return;
               }

               var36++;
            } else {
               var36++;
            }
         }

         this.y = -1;
      }
   }

   private void setValue199(int var1) {
      Managers.manager6.setValue624(var1);
   }

   private void execute973() {
      if (this.y >= 0) {
         int var6 = this.y;
         this.setValue199(var6);
         this.y = -1;
      }
   }

   private BlockPos getBlockPos406() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return null;
         }

         BlockPos var5 = MINECRAFTCLIENT.player.getBlockPos();

         for (byte var6 = 0; var6 >= -2; var6 += -1) {
            BlockPos var17 = var5;
            byte var3 = var6;
            BlockPos var7 = var17.add(0, var3, 0);
            ClientWorld var20 = MINECRAFTCLIENT.world;
            BlockPos var29 = var7;
            if (var20.getBlockState(var29).getBlock() instanceof ShulkerBoxBlock) {
               return var7;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Object var7 = this.config1.getValue();
      JUMPSHULKEREnum var3 = JUMPSHULKEREnum.SHULKER;
      if (var7 == var3) {
         IDLEOPENINGEnum var9 = this.iDLEOPENINGEnum;
         IDLEOPENINGEnum var30 = IDLEOPENINGEnum.IDLE;
         if (var9 != var30) {
            if (MINECRAFTCLIENT.player == null) {
               return;
            }

            Packet var5 = var1.getPacket417();
            if (var5 instanceof OpenScreenS2CPacket) {
               int var32 = ((OpenScreenS2CPacket)var5).getSyncId();
               this.x = var32;
               var1.cancel();
            } else if (var1.getPacket417() instanceof InventoryS2CPacket || var1.getPacket417() instanceof ScreenHandlerSlotUpdateS2CPacket) {
               ClientConnectionChannelRead0Event var33 = var1;
               var33.cancel();
            } else if (var1.getPacket417() instanceof CloseScreenS2CPacket) {
               ClientConnectionChannelRead0Event var29 = var1;
               var29.cancel();
            }

            return;
         }
      }
   }

   @Override
   public String getModuleData() {
      label17: {
         Object var7 = this.config1.getValue();
         JUMPSHULKEREnum var2 = JUMPSHULKEREnum.SHULKER;
         if (var7 == var2) {
            Object var10 = this.config7.getValue();
            NormalDynamicEnum var21 = NormalDynamicEnum.Dynamic;
            if (var10 == var21) {
               Object[] var28 = new Object[1];
               Double var36 = this.v;
               var28[0] = var36;
               return String.format("%.2f b/t", var28);
            }

            HighJump var11 = this;
            Config var12 = var11.config1;
            Object var13 = var12.getValue();
            JUMPSHULKEREnum var22 = JUMPSHULKEREnum.JUMP;
            if (var13 == var22) {
               break label17;
            }
         } else {
            HighJump var37 = this;
            Config var38 = var37.config1;
            Object var39 = var38.getValue();
            JUMPSHULKEREnum var40 = JUMPSHULKEREnum.JUMP;
            if (var39 == var40) {
               break label17;
            }
         }

         return null;
      }

      Object[] var25 = new Object[1];
      Object var32 = this.config2.getValue();
      var25[0] = var32;
      return String.format("%.1fx", var25);
   }
}
