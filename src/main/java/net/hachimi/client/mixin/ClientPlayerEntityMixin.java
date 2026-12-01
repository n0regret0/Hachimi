package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.LastSpoofedYawInterface;
import net.hachimi.client.impl.event.ClientPlayerEntityDismountVehicleEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityGetMountJumpStrengEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityOnPushOutOfBlocksEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent2;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent3;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent4;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.ClientPlayerEntitySetCurrentHandEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySwingHandEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickMovementPostEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityOnTravelRotationEvent;
import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.client.util.Helper111;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientPlayerEntity.class, priority = 1500)
public abstract class ClientPlayerEntityMixin extends AbstractClientPlayerEntity implements Interface30, LastSpoofedYawInterface {
   @Shadow
   @Final
   public ClientPlayNetworkHandler networkHandler;
   @Shadow
   public double lastX;
   @Shadow
   public double lastBaseY;
   @Shadow
   public double lastZ;
   @Shadow
   public Input input;
   @Shadow
   @Final
   protected MinecraftClient client;
   @Shadow
   private boolean lastSneaking;
   @Shadow
   private float lastYaw;
   @Shadow
   private float lastPitch;
   @Shadow
   private boolean lastOnGround;
   @Shadow
   private int ticksSinceLastPositionPacketSent;
   @Shadow
   private boolean autoJumpEnabled;
   @Unique
   private boolean ticking;

   public ClientPlayerEntityMixin() {
      super(MinecraftClient.getInstance().world, MinecraftClient.getInstance().player.getGameProfile());
   }

   @Shadow
   protected abstract void sendSprintingPacket();

   @Shadow
   @Override
   public abstract boolean isSneaking();

   @Shadow
   protected abstract boolean isCamera();

   @Shadow
   protected abstract void autoJump(float var1, float var2);

   @Shadow
   @Override
   public abstract void tick();

   @Shadow
   protected abstract void sendMovementPackets();

   @ModifyExpressionValue(
      method = "hasCollidedSoftly(Lnet/minecraft/util/math/Vec3d;)Z",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw()F")
   )
   public float hasCollidedSoftly$getYaw(float var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntityOnTravelRotationEvent var2 = new EntityOnTravelRotationEvent(this.getYaw(), this.getPitch());
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            return var2.method137();
         }
      }

      return var1;
   }

   @Inject(method = "sendMovementPackets", at = @At("HEAD"), cancellable = true)
   private void hookSendMovementPackets(CallbackInfo var1) {
      ClientPlayerEntitySendMovementPacketEvent5 var2 = new ClientPlayerEntitySendMovementPacketEvent5();
      var2.setStage(StageEvent.EventStage.PRE);
      EventBus.INSTANCE.dispatch(var2);
      ClientPlayerEntitySendMovementPacketEvent4 var3 = new ClientPlayerEntitySendMovementPacketEvent4(
         MINECRAFTCLIENT.player.getX(),
         MINECRAFTCLIENT.player.getY(),
         MINECRAFTCLIENT.player.getZ(),
         MINECRAFTCLIENT.player.getYaw(),
         MINECRAFTCLIENT.player.getPitch(),
         MINECRAFTCLIENT.player.isOnGround()
      );
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var1.cancel();
      } else {
         EntityEvent var4 = new EntityEvent(var3.method138(), var3.method139(), var3.method140(), var3.method137(), var3.method363(), var3.isFlag84());
         EventBus.INSTANCE.dispatch(var4);
         double var5 = var4.method138();
         double var7 = var4.method139();
         double var9 = var4.method140();
         float var11 = var4.method137();
         float var12 = var4.method363();
         boolean var13 = var4.isFlag84();
         ClientPlayerEntitySendMovementPacketEvent var14 = new ClientPlayerEntitySendMovementPacketEvent();
         EventBus.INSTANCE.dispatch(var14);
         if (var14.isCanceled()) {
            var11 += 3.6E7F;
         }

         if (var4.isCanceled() || var14.isCanceled()) {
            var1.cancel();
            this.sendSprintingPacket();
            boolean var15 = this.isSneaking();
            if (var15 != this.lastSneaking) {
               this.networkHandler.sendPacket(new ClientCommandC2SPacket(this, var15 ? Mode.PRESS_SHIFT_KEY : Mode.RELEASE_SHIFT_KEY));
               this.lastSneaking = var15;
            }

            if (this.isCamera()) {
               double var16 = var5 - this.lastX;
               double var18 = var7 - this.lastBaseY;
               double var20 = var9 - this.lastZ;
               double var22 = var11 - this.lastYaw;
               double var24 = var12 - this.lastPitch;
               this.ticksSinceLastPositionPacketSent++;
               boolean var26 = MathHelper.squaredMagnitude(var16, var18, var20) > MathHelper.square(2.0E-4)
                  || this.ticksSinceLastPositionPacketSent >= 20
                  || var4.isFlag415();
               boolean var27 = var22 != 0.0 || var24 != 0.0 || var4.isFlag87();
               if (this.hasVehicle()) {
                  Vec3d var28 = this.getVelocity();
                  this.networkHandler.sendPacket(new Full(var28.x, -999.0, var28.z, this.getYaw(), this.getPitch(), var13));
                  var26 = false;
               } else if (var26 && var27) {
                  ClientPlayerEntitySendMovementPacketEvent2 var30 = new ClientPlayerEntitySendMovementPacketEvent2(var5, var7, var9, var11, var12, var13);
                  EventBus.INSTANCE.dispatch(var30);
                  if (!var30.isCanceled()) {
                     this.networkHandler
                        .sendPacket(new Full(var30.method138(), var30.method139(), var30.method140(), var30.method137(), var30.method363(), var30.isFlag84()));
                  }
               } else if (var26) {
                  ClientPlayerEntitySendMovementPacketEvent2 var29 = new ClientPlayerEntitySendMovementPacketEvent2(var5, var7, var9, var11, var12, var13);
                  EventBus.INSTANCE.dispatch(var29);
                  if (!var29.isCanceled()) {
                     this.networkHandler.sendPacket(new PositionAndOnGround(var29.method138(), var29.method139(), var29.method140(), var29.isFlag84()));
                  }
               } else if (var27) {
                  this.networkHandler.sendPacket(new LookAndOnGround(var11, var12, var13));
               } else if (this.lastOnGround != this.isOnGround()) {
                  this.networkHandler.sendPacket(new OnGroundOnly(var13));
               }

               if (var26) {
                  this.lastX = var5;
                  this.lastBaseY = var7;
                  this.lastZ = var9;
                  this.ticksSinceLastPositionPacketSent = 0;
               }

               if (var27) {
                  this.lastYaw = var11;
                  this.lastPitch = var12;
               }

               this.lastOnGround = var13;
               this.autoJumpEnabled = this.client.options.getAutoJump().getValue();
            }

            EventBus.INSTANCE.dispatch(new ClientPlayerEntitySendMovementPacketEvent3(var5, var7, var9, var11, var12, var13));
            var2.setStage(StageEvent.EventStage.POST);
            EventBus.INSTANCE.dispatch(var2);
         }

         Helper111.flag6 = false;
      }
   }

   @Inject(method = "sendMovementPackets", at = @At("TAIL"))
   private void hookSendMovementPacketsPost(CallbackInfo var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntitySendMovementPacketEvent5 var2 = new ClientPlayerEntitySendMovementPacketEvent5();
         var2.setStage(StageEvent.EventStage.POST);
         EventBus.INSTANCE.dispatch(var2);
         EventBus.INSTANCE
            .dispatch(
               new ClientPlayerEntitySendMovementPacketEvent3(
                  MINECRAFTCLIENT.player.getX(),
                  MINECRAFTCLIENT.player.getY(),
                  MINECRAFTCLIENT.player.getZ(),
                  MINECRAFTCLIENT.player.getYaw(),
                  MINECRAFTCLIENT.player.getPitch(),
                  MINECRAFTCLIENT.player.isOnGround()
               )
            );
      }
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V", shift = Shift.BEFORE, ordinal = 0)
   )
   private void hookTickPre(CallbackInfo var1) {
      EventBus.INSTANCE.dispatch(new ClientPlayerEntityTickPreEvent());
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;sendMovementPackets()V", ordinal = 0, shift = Shift.AFTER)
   )
   private void hookTick(CallbackInfo var1) {
      if (!this.ticking) {
         ClientPlayerEntityTickEvent var2 = new ClientPlayerEntityTickEvent();
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            for (int var3 = 0; var3 < var2.method76(); var3++) {
               this.ticking = true;
               this.tick();
               this.ticking = false;
               this.sendMovementPackets();
            }
         }
      }
   }

   @Inject(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/input/Input;tick(ZF)V", shift = Shift.AFTER))
   private void hookTickMovementPost(CallbackInfo var1) {
      EventBus.INSTANCE.dispatch(new ClientPlayerEntityTickMovementPostEvent(this.input));
   }

   @Inject(method = "move", at = @At("HEAD"), cancellable = true)
   private void hookMove(MovementType var1, Vec3d var2, CallbackInfo var3) {
      ClientPlayerEntityMoveEvent var4 = new ClientPlayerEntityMoveEvent(var1, var2);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
         double var5 = this.getX();
         double var7 = this.getZ();
         super.move(var1, var4.getVec3d349());
         this.autoJump((float)(this.getX() - var5), (float)(this.getZ() - var7));
      }
   }

   @Inject(method = "pushOutOfBlocks", at = @At("HEAD"), cancellable = true)
   private void onPushOutOfBlocks(double var1, double var3, CallbackInfo var5) {
      ClientPlayerEntityOnPushOutOfBlocksEvent var6 = new ClientPlayerEntityOnPushOutOfBlocksEvent();
      EventBus.INSTANCE.dispatch(var6);
      if (var6.isCanceled()) {
         var5.cancel();
      }
   }

   @Inject(method = "setCurrentHand", at = @At("HEAD"))
   private void hookSetCurrentHand(Hand var1, CallbackInfo var2) {
      EventBus.INSTANCE.dispatch(new ClientPlayerEntitySetCurrentHandEvent(var1));
   }

   @Inject(method = "getMountJumpStrength", at = @At("HEAD"), cancellable = true)
   private void hookGetMountJumpStrength(CallbackInfoReturnable<Float> var1) {
      ClientPlayerEntityGetMountJumpStrengEvent var2 = new ClientPlayerEntityGetMountJumpStrengEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.setReturnValue(var2.method137());
      }
   }

   @Inject(method = "swingHand", at = @At("RETURN"))
   private void hookSwingHand(Hand var1, CallbackInfo var2) {
      EventBus.INSTANCE.dispatch(new ClientPlayerEntitySwingHandEvent(var1));
   }

   @Inject(method = "dismountVehicle", at = @At("HEAD"), cancellable = true)
   private void hookDismountVehicle(CallbackInfo var1) {
      ClientPlayerEntityDismountVehicleEvent var2 = new ClientPlayerEntityDismountVehicleEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
      }
   }

   @Override
   public float getLastSpoofedYaw() {
      return this.lastYaw;
   }

   @Override
   public float getLastSpoofedPitch() {
      return this.lastPitch;
   }
}
