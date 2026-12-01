package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.SOLIDDOLPHINEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockCollisionSpliteratorGetCollisioEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.PlayerEntityJumpPreEvent;
import net.hachimi.client.impl.manager.Manager10;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.KeyBindingAccessor;
import net.hachimi.client.mixin.PlayerMoveC2SPacketAccessor;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Jesus extends Toggle {
   Config<SOLIDDOLPHINEnum> config1;
   Config<Boolean> config2;
   private int intVal;
   private boolean flag;
   private double doubleVal;

   public Jesus() {
      super("Jesus", "Allow player to walk on water", COMBATMISCEnum.MOVEMENT);
      SOLIDDOLPHINEnum var34 = SOLIDDOLPHINEnum.SOLID;
      SOLIDDOLPHINEnum[] var39 = SOLIDDOLPHINEnum.values();
      EnumConfig var20 = new EnumConfig<>("Mode", "The mode for walking on water", var34, var39);
      Config var14 = this.register(var20);
      this.config1 = var14;
      Boolean var38 = false;
      BooleanConfig var21 = new BooleanConfig("Strict", "NCP Updated bypass for floating offsets", var38, () -> {
         Object var4 = this.config1.getValue();
         SOLIDDOLPHINEnum var2 = SOLIDDOLPHINEnum.SOLID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var16 = this.register(var21);
      this.config2 = var16;
      this.intVal = 1000;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void onDisable() {
      this.doubleVal = 0.0;
      this.intVal = 1000;
      KeyBinding.setKeyPressed(((KeyBindingAccessor)(Object)MINECRAFTCLIENT.options.jumpKey).getBoundKey(), false);
   }

   @EventListener
   public void onBlockCollisionSpliteratorGetCollisioEvent(BlockCollisionSpliteratorGetCollisioEvent var1) {
      BlockState var16 = var1.getBlockState377();
      if (!Flight.getFlightModule1387().isFlag84()
         && !PacketFly.getInstance().isFlag84()
         && !MINECRAFTCLIENT.player.isSpectator()
         && !MINECRAFTCLIENT.player.isOnFire()) {
         if (!var16.getFluidState().isEmpty()) {
            Object var33 = this.config1.getValue();
            SOLIDDOLPHINEnum var3 = SOLIDDOLPHINEnum.DOLPHIN;
            if (var33 != var3 && var16.getFluidState().isStill()) {
               label56: {
                  label39: {
                     Block var38 = var16.getBlock();
                     Block var54 = Blocks.WATER;
                     if (var38 != var54) {
                        Fluid var41 = var16.getFluidState().getFluid();
                        FlowableFluid var55 = Fluids.WATER;
                        if (var41 != var55) {
                           Block var43 = var16.getBlock();
                           Block var56 = Blocks.LAVA;
                           if (var43 != var56) {
                              return;
                           }

                           BlockCollisionSpliteratorGetCollisioEvent var70 = var1;
                           var70.cancel();
                           BlockCollisionSpliteratorGetCollisioEvent var71 = var1;
                           double var64 = 0.0;
                           double var65 = 0.0;
                           double var66 = 0.0;
                           double var67 = 1.0;
                           double var68 = 0.99;
                           double var69 = 1.0;
                           Box var75 = new Box(var64, var65, var66, var67, var68, var69);
                           VoxelShape var76 = VoxelShapes.cuboid(var75);
                           var71.setValue432(var76);
                           MinecraftClient var72 = MINECRAFTCLIENT;
                           ClientPlayerEntity var73 = var72.player;
                           Entity var74 = var73.getVehicle();
                           if (var74 != null) {
                              break label56;
                           }
                           break label39;
                        }
                     }

                     BlockCollisionSpliteratorGetCollisioEvent var44 = var1;
                     var44.cancel();
                     BlockCollisionSpliteratorGetCollisioEvent var45 = var1;
                     double var4 = 0.0;
                     double var6 = 0.0;
                     double var8 = 0.0;
                     double var10 = 1.0;
                     double var12 = 0.99;
                     double var14 = 1.0;
                     Box var57 = new Box(var4, var6, var8, var10, var12, var14);
                     VoxelShape var58 = VoxelShapes.cuboid(var57);
                     var45.setValue432(var58);
                     MinecraftClient var46 = MINECRAFTCLIENT;
                     ClientPlayerEntity var47 = var46.player;
                     Entity var48 = var47.getVehicle();
                     if (var48 != null) {
                        break label56;
                     }
                  }

                  Object var52 = this.config1.getValue();
                  SOLIDDOLPHINEnum var61 = SOLIDDOLPHINEnum.TRAMPOLINE;
                  if (var52 == var61) {
                     Box var62 = new Box(0.0, 0.0, 0.0, 1.0, 0.96, 1.0);
                     VoxelShape var63 = VoxelShapes.cuboid(var62);
                     var1.setValue432(var63);
                  }

                  return;
               }

               Box var59 = new Box(0.0, 0.0, 0.0, 1.0, 0.949999988079071, 1.0);
               VoxelShape var60 = VoxelShapes.cuboid(var59);
               var1.setValue432(var60);
            }
         }
      }
   }

   @EventListener
   public void onPlayerEntityJumpPreEvent(PlayerEntityJumpPreEvent var1) {
      if (!this.isFlag87() && this.isFlag415()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3) {
         if (Flight.getFlightModule1387().isFlag84()) {
            return;
         }

         if (PacketFly.getInstance().isFlag84()) {
            return;
         }

         Object var12 = this.config1.getValue();
         SOLIDDOLPHINEnum var59 = SOLIDDOLPHINEnum.SOLID;
         if (var12 == var59) {
            if (!this.isFlag87() && !(MINECRAFTCLIENT.player.fallDistance > 3.0F) && MINECRAFTCLIENT.player.isSneaking()) {
               MinecraftClient var72 = MINECRAFTCLIENT;
               GameOptions var73 = var72.options;
               KeyBinding var74 = var73.sneakKey;
               boolean var75 = var74.isPressed();
               if (var75) {
                  return;
               }
            } else {
               MinecraftClient var22 = MINECRAFTCLIENT;
               GameOptions var23 = var22.options;
               KeyBinding var24 = var23.sneakKey;
               boolean var25 = var24.isPressed();
               if (var25) {
                  return;
               }
            }

            if (!MINECRAFTCLIENT.options.jumpKey.isPressed()) {
               if (this.isFlag87()) {
                  this.intVal = 0;
                  Managers.manager10.setValue360(0.11);
                  return;
               }

               if (this.intVal == 0) {
                  Managers.manager10.setValue360(0.3);
               } else if (this.intVal == 1) {
                  Managers.manager10.setValue360(0.0);
               }

               int var68 = this.intVal + 1;
               this.intVal = var68;
            }
         } else {
            Object var43 = this.config1.getValue();
            SOLIDDOLPHINEnum var71 = SOLIDDOLPHINEnum.DOLPHIN;
            if (var43 == var71 && this.isFlag87() && !MINECRAFTCLIENT.options.sneakKey.isPressed() && !MINECRAFTCLIENT.options.jumpKey.isPressed()) {
               KeyBinding.setKeyPressed(((KeyBindingAccessor)(Object)MINECRAFTCLIENT.options.jumpKey).getBoundKey(), true);
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      if (!Flight.getFlightModule1387().isFlag84()) {
         if (!PacketFly.getInstance().isFlag84()) {
            StageEvent.EventStage var13 = var1.getStage();
            StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
            if (var13 == var3) {
               Object var16 = this.config1.getValue();
               SOLIDDOLPHINEnum var70 = SOLIDDOLPHINEnum.TRAMPOLINE;
               if (var16 == var70) {
                  Box var73 = MINECRAFTCLIENT.player.getBoundingBox();
                  boolean var69;
                  if (this.method1403(var73) != null) {
                     var69 = true;
                  } else {
                     var69 = false;
                  }

                  if (var69 && !MINECRAFTCLIENT.player.isSneaking()) {
                     MINECRAFTCLIENT.player.setOnGround(false);
                  }

                  ClientWorld var26 = MINECRAFTCLIENT.world;
                  int var113 = (int)Math.floor(MINECRAFTCLIENT.player.getX());
                  int var125 = (int)Math.floor(MINECRAFTCLIENT.player.getY());
                  int var131 = (int)Math.floor(MINECRAFTCLIENT.player.getZ());
                  BlockPos var75 = new BlockPos(var113, var125, var131);
                  Block var8 = var26.getBlockState(var75).getBlock();
                  if (this.flag && !MINECRAFTCLIENT.player.getAbilities().flying && !MINECRAFTCLIENT.player.isTouchingWater()) {
                     if (MINECRAFTCLIENT.player.getVelocity().y < -0.3 || MINECRAFTCLIENT.player.isOnGround()) {
                        Jesus var132 = this;
                        boolean var133 = false;
                        var132.flag = var133;
                        return;
                     }

                     if (MINECRAFTCLIENT.player.isHoldingOntoLadder()) {
                        Jesus var68 = this;
                        boolean var101 = false;
                        var68.flag = var101;
                        return;
                     }

                     Manager10 var50 = Managers.manager10;
                     double var83 = MINECRAFTCLIENT.player.getVelocity().y / 0.9800000190734863 + 0.08;
                     var50.setValue360(var83);
                     Manager10 var51 = Managers.manager10;
                     double var90 = MINECRAFTCLIENT.player.getVelocity().y - 0.03120000000005;
                     var51.setValue360(var90);
                  }

                  if (this.isFlag87()) {
                     Managers.manager10.setValue360(0.1);
                     this.flag = false;
                     return;
                  }

                  if (!this.isFlag87() && var8 instanceof FluidBlock && MINECRAFTCLIENT.player.getVelocity().y < 0.2) {
                     Manager10 var66 = Managers.manager10;
                     double var102;
                     if (this.config2.getValue()) {
                        var102 = 0.184;
                     } else {
                        var102 = 0.5;
                     }

                     var66.setValue360(var102);
                     this.flag = true;
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (!var1.isFlag84()
         && MINECRAFTCLIENT.player != null
         && MINECRAFTCLIENT.getNetworkHandler() != null
         && MINECRAFTCLIENT.player.age > 20
         && !Flight.getFlightModule1387().isFlag84()) {
         if (!PacketFly.getInstance().isFlag84()) {
            if (var1.getPacket417() instanceof PlayerMoveC2SPacket var6 && var6.changesPosition()) {
               Object var30 = this.config1.getValue();
               SOLIDDOLPHINEnum var61 = SOLIDDOLPHINEnum.SOLID;
               if (var30 == var61 && !this.isFlag87() && this.isFlag415() && MINECRAFTCLIENT.player.fallDistance <= 3.0F) {
                  PlayerMoveC2SPacket var39 = var6;
                  double var65 = MINECRAFTCLIENT.player.getY();
                  double var89 = var39.getY(var65);
                  if (!this.config2.getValue()) {
                     Jesus var47 = this;
                     double var81;
                     if (MINECRAFTCLIENT.player.age % 2 == 0) {
                        var81 = 0.0;
                     } else {
                        var81 = 0.05;
                     }

                     var47.doubleVal = var81;
                  }

                  PlayerMoveC2SPacketAccessor var49 = (PlayerMoveC2SPacketAccessor)(Object)var6;
                  double var71 = var89;
                  double var85 = this.doubleVal;
                  double var73 = var71 - var85;
                  var49.hookSetY(var73);
                  if (this.config2.getValue()) {
                     double var77 = this.doubleVal + 0.12;
                     this.doubleVal = var77;
                     if (this.doubleVal > 0.4) {
                        this.doubleVal = 0.2;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean isFlag87() {
      boolean var7;
      if (!MINECRAFTCLIENT.player.isTouchingWater()) {
         if (MINECRAFTCLIENT.player.isInLava()) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = true;
      }

      return var7;
   }

   public BlockState method1403(Box var1) {
      int var11 = MathHelper.floor(var1.minY - 0.2);
      return this.method1404(var11);
   }

   public BlockState method1404(int var1) {
      int var7 = MathHelper.floor(MINECRAFTCLIENT.player.getBoundingBox().minX);

      while (true) {
         int var15 = var7;
         int var38 = MathHelper.ceil(MINECRAFTCLIENT.player.getBoundingBox().maxX);
         if (var15 >= var38) {
            return null;
         }

         int var8 = MathHelper.floor(MINECRAFTCLIENT.player.getBoundingBox().minZ);

         while (true) {
            int var22 = var8;
            int var44 = MathHelper.ceil(MINECRAFTCLIENT.player.getBoundingBox().maxZ);
            if (var22 >= var44) {
               var7++;
               break;
            }

            ClientWorld var24 = MINECRAFTCLIENT.world;
            int var4 = var7;
            int var6 = var8;
            BlockPos var45 = new BlockPos(var4, var1, var6);
            BlockState var9 = var24.getBlockState(var45);
            if (var9.getBlock() instanceof FluidBlock) {
               if (var9.getFluidState().isStill()) {
                  return var9;
               }

               var8++;
            } else {
               var8++;
            }
         }
      }
   }

   public boolean isFlag415() {
      if (MINECRAFTCLIENT.player.fallDistance >= 3.0F) {
         return false;
      }

      Box var25;
      if (MINECRAFTCLIENT.player.getVehicle() != null) {
         var25 = MINECRAFTCLIENT.player.getVehicle().getBoundingBox().contract(0.0, 0.0, 0.0).offset(0.0, -0.05000000074505806, 0.0);
      } else {
         var25 = MINECRAFTCLIENT.player.getBoundingBox().contract(0.0, 0.0, 0.0).offset(0.0, -0.05000000074505806, 0.0);
      }

      Box var8 = var25;
      boolean var9 = false;
      int var10 = (int)var8.minY;
      int var11 = MathHelper.floor(var8.minX);

      while (true) {
         int var35 = var11;
         int var69 = MathHelper.floor(var8.maxX + 1.0);
         if (var35 >= var69) {
            return var9;
         }

         int var12 = MathHelper.floor(var8.minZ);

         while (true) {
            int var40 = var12;
            int var75 = MathHelper.floor(var8.maxZ + 1.0);
            if (var40 >= var75) {
               var11++;
               break;
            }

            ClientWorld var42 = MINECRAFTCLIENT.world;
            int var88 = var11;
            int var5 = var10;
            int var95 = var12;
            BlockPos var76 = new BlockPos(var88, var5, var95);
            BlockState var13 = var42.getBlockState(var76);
            Block var45 = var13.getBlock();
            Block var77 = Blocks.AIR;
            if (var45 != var77) {
               if (var13.getBlock() instanceof FluidBlock) {
                  if (var13.getFluidState().isStill()) {
                     return false;
                  }

                  boolean var53 = true;
                  var9 = var53;
               } else {
                  boolean var96 = true;
                  var9 = var96;
               }
            }

            var12++;
         }
      }
   }
}
