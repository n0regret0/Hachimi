package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Iterator;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientEvent;
import net.hachimi.client.impl.event.GameRendererBobViewEvent;
import net.hachimi.client.impl.event.GameRendererGetFovEvent;
import net.hachimi.client.impl.event.GameRendererInitEvent;
import net.hachimi.client.impl.event.GameRendererInitProgramsEvent;
import net.hachimi.client.impl.event.GameRendererLerpNauseaEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorld2Event;
import net.hachimi.client.impl.event.GameRendererRenderWorld3Event;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent3;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent4;
import net.hachimi.client.impl.event.GameRendererShouldRenderBlockOutlineEvent;
import net.hachimi.client.impl.event.GameRendererShowFloatingItemEvent;
import net.hachimi.client.impl.event.GameRendererTickEvent;
import net.hachimi.client.impl.event.GameRendererTiltViewWhenHurtEvent;
import net.hachimi.client.impl.event.GameRendererUpdateTargetedEntity1Event;
import net.hachimi.client.impl.event.GameRendererUpdateTargetedEntity2Event;
import net.hachimi.client.impl.event.PlayerEntityGetBlockInteractionRangeEvent;
import net.hachimi.client.impl.event.PlayerEntityGetEntityInteractionRangEvent;
import net.hachimi.client.impl.module.AspectRatio;
import net.hachimi.client.impl.module.GhostHand;
import net.hachimi.client.impl.module.SpeedMine;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper23;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin implements Interface30 {
   @Shadow
   @Final
   MinecraftClient client;
   @Shadow
   private float lastFovMultiplier;
   @Shadow
   private float fovMultiplier;
   @Shadow
   private float zoom;
   @Shadow
   private float zoomX;
   @Shadow
   private float zoomY;
   @Shadow
   private float viewDistance;
   @Shadow
   @Final
   private Camera camera;
   @Unique
   private Helper6 boxRenderer;
   @Unique
   private MatrixStack bobMatrixStack;

   @Shadow
   private static HitResult ensureTargetInRange(HitResult var0, Vec3d var1, double var2) {
      return null;
   }

   @Shadow
   protected abstract void tiltViewWhenHurt(MatrixStack var1, float var2);

   @Shadow
   protected abstract void bobView(MatrixStack var1, float var2);

   @Inject(method = "<init>", at = @At("RETURN"))
   private void hookInit(MinecraftClient var1, HeldItemRenderer var2, ResourceManager var3, BufferBuilderStorage var4, CallbackInfo var5) {
      GameRendererInitEvent var6 = new GameRendererInitEvent();
      EventBus.INSTANCE.dispatch(var6);
   }

   @Inject(
      method = "renderWorld",
      at = @At(value = "INVOKE_STRING", target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V", args = "ldc=hand"),
      locals = LocalCapture.CAPTURE_FAILEXCEPTION
   )
   private void hookRenderWorld(
      RenderTickCounter var1, CallbackInfo var2, @Local(ordinal = 1) Matrix4f var3, @Local(ordinal = 1) float var4, @Local MatrixStack var5
   ) {
      if (MINECRAFTCLIENT.world != null && MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.getProfiler().push("Hachimi_render");
         if (this.boxRenderer == null) {
            this.boxRenderer = new Helper6();
         }

         if (this.bobMatrixStack == null) {
            this.bobMatrixStack = new MatrixStack();
         }

         this.bobMatrixStack.push();
         this.tiltViewWhenHurt(this.bobMatrixStack, this.camera.getLastTickDelta());
         if (this.client.options.getBobView().getValue()) {
            this.bobView(this.bobMatrixStack, this.camera.getLastTickDelta());
         }

         Matrix4f var6 = new Matrix4f(this.bobMatrixStack.peek().getPositionMatrix()).invert();
         this.bobMatrixStack.pop();
         MatrixStack var7 = new MatrixStack();
         var7.multiplyPositionMatrix(var6);
         var7.multiplyPositionMatrix(var3);
         ClientEvent var8 = ClientEvent.method134(var7, this.boxRenderer, var4, this.camera.getPos().x, this.camera.getPos().y, this.camera.getPos().z);
         RenderSystem.getModelViewStack().pushMatrix();
         RenderSystem.applyModelViewMatrix();
         GameRendererRenderWorldEvent var9 = new GameRendererRenderWorldEvent(var7, var4);
         EventBus.INSTANCE.dispatch(var9);
         this.boxRenderer.execute51();
         Helper10.execute142();
         GameRendererRenderWorldEvent2 var10 = new GameRendererRenderWorldEvent2(var7, var4, this.boxRenderer, var8);
         EventBus.INSTANCE.dispatch(var10);
         GameRendererRenderWorldEvent3 var11 = new GameRendererRenderWorldEvent3(var7, var4, this.boxRenderer, var8);
         EventBus.INSTANCE.dispatch(var11);
         EventBus.INSTANCE.dispatch(var8);
         this.boxRenderer.setValue100(var7);
         Helper10.execute143();
         EventBus.INSTANCE.dispatch(new GameRendererRenderWorldEvent4(var7, var4));
         RenderSystem.getModelViewStack().popMatrix();
         RenderSystem.applyModelViewMatrix();
         this.client.getProfiler().pop();
      }
   }

   @Inject(
      method = "renderWorld",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/GameRenderer;renderHand(Lnet/minecraft/client/render/Camera;FLorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      ),
      locals = LocalCapture.CAPTURE_FAILEXCEPTION
   )
   public void hookRenderWorld$2(
      RenderTickCounter var1, CallbackInfo var2, @Local(ordinal = 1) Matrix4f var3, @Local(ordinal = 1) float var4, @Local MatrixStack var5
   ) {
      GameRendererRenderWorld2Event var6 = new GameRendererRenderWorld2Event(var5, var4);
      EventBus.INSTANCE.dispatch(var6);
   }

   @Inject(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/LightmapTextureManager;update(F)V"))
   private void hookRenderWorld$3(RenderTickCounter var1, CallbackInfo var2) {
      GameRendererRenderWorld3Event var3 = new GameRendererRenderWorld3Event(var1.getTickDelta(true));
      EventBus.INSTANCE.dispatch(var3);
   }

   @WrapOperation(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F"))
   private float hookLerpNausea(float var1, float var2, float var3, Operation<Float> var4) {
      GameRendererLerpNauseaEvent var5 = new GameRendererLerpNauseaEvent();
      EventBus.INSTANCE.dispatch(var5);
      return var5.isCanceled() ? 0.0F : (Float)var4.call(var1, var2, var3);
   }

   @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/LightmapTextureManager;tick()V"))
   private void hookTick(CallbackInfo var1) {
      GameRendererTickEvent var2 = new GameRendererTickEvent();
      EventBus.INSTANCE.dispatch(var2);
   }

   @Inject(
      method = "updateCrosshairTarget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiler/Profiler;push(Ljava/lang/String;)V", shift = Shift.AFTER)
   )
   private void hookUpdateTargetedEntity$1(float var1, CallbackInfo var2) {
      GameRendererUpdateTargetedEntity1Event var3 = new GameRendererUpdateTargetedEntity1Event(var1, this.client.getCameraEntity());
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
   private void hookTiltViewWhenHurt(MatrixStack var1, float var2, CallbackInfo var3) {
      GameRendererTiltViewWhenHurtEvent var4 = new GameRendererTiltViewWhenHurtEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(method = "showFloatingItem", at = @At("HEAD"), cancellable = true)
   private void hookShowFloatingItem(ItemStack var1, CallbackInfo var2) {
      GameRendererShowFloatingItemEvent var3 = new GameRendererShowFloatingItemEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderNausea", at = @At("HEAD"), cancellable = true)
   private void hookRenderNausea(DrawContext var1, float var2, CallbackInfo var3) {
      GameRendererLerpNauseaEvent var4 = new GameRendererLerpNauseaEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(method = "shouldRenderBlockOutline", at = @At("HEAD"), cancellable = true)
   private void hookShouldRenderBlockOutline(CallbackInfoReturnable<Boolean> var1) {
      GameRendererShouldRenderBlockOutlineEvent var2 = new GameRendererShouldRenderBlockOutlineEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.setReturnValue(false);
         var1.cancel();
      }
   }

   @Inject(
      method = "updateCrosshairTarget",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/GameRenderer;findCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;"
      ),
      cancellable = true
   )
   private void hookUpdateTargetedEntity$2(float var1, CallbackInfo var2) {
      GameRendererUpdateTargetedEntity2Event var3 = new GameRendererUpdateTargetedEntity2Event();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled() && this.client.crosshairTarget != null && this.client.crosshairTarget.getType() == Type.BLOCK) {
         this.client.getProfiler().pop();
         var2.cancel();
      }
   }

   @Redirect(
      method = "updateCrosshairTarget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getEntityInteractionRange()D")
   )
   private double updateTargetedEntityModifySquaredMaxReach(ClientPlayerEntity var1) {
      PlayerEntityGetEntityInteractionRangEvent var2 = new PlayerEntityGetEntityInteractionRangEvent();
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? var2.method138() : var1.getEntityInteractionRange();
   }

   @Redirect(
      method = "updateCrosshairTarget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getBlockInteractionRange()D")
   )
   private double updateTargetedEntityModifySquaredMaxReach$1(ClientPlayerEntity var1) {
      PlayerEntityGetBlockInteractionRangeEvent var2 = new PlayerEntityGetBlockInteractionRangeEvent();
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? var2.method138() : var1.getBlockInteractionRange();
   }

   @Inject(method = "bobView", at = @At("HEAD"), cancellable = true)
   private void hookBobView(MatrixStack var1, float var2, CallbackInfo var3) {
      GameRendererBobViewEvent var4 = new GameRendererBobViewEvent(var1, var2);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
         var1.translate(0.0F, var4.method137(), 0.0F);
      }
   }

   @Inject(method = "getFov", at = @At("HEAD"), cancellable = true)
   private void hookGetFov(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Double> var4) {
      GameRendererGetFovEvent var5 = new GameRendererGetFovEvent();
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
         var4.setReturnValue(var5.method138() * MathHelper.lerp(var2, this.lastFovMultiplier, this.fovMultiplier));
      }
   }

   @Inject(
      method = "loadPrograms",
      at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 0),
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void initPrograms(ResourceFactory var1, CallbackInfo var2) {
      GameRendererInitProgramsEvent var3 = new GameRendererInitProgramsEvent();
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "getBasicProjectionMatrix", at = @At("TAIL"), cancellable = true)
   private void hookGetBasicProjectionMatrix(double var1, CallbackInfoReturnable<Matrix4f> var3) {
      AspectRatio var4 = AspectRatio.getAspectRatioModule1625();
      if (var4 != null && var4.isFlag84()) {
         MatrixStack var5 = new MatrixStack();
         var5.peek().getPositionMatrix().identity();
         if (this.zoom != 1.0F) {
            var5.translate(this.zoomX, -this.zoomY, 0.0F);
            var5.scale(this.zoom, this.zoom, 1.0F);
         }

         var5.peek()
            .getPositionMatrix()
            .mul(new Matrix4f().setPerspective((float)(var1 * 0.01745329238474369), var4.config1.getValue(), 0.05F, this.viewDistance * 4.0F));
         var3.setReturnValue(var5.peek().getPositionMatrix());
      }
   }

   @Inject(method = "loadPrograms", at = @At("RETURN"))
   private void loadSatinPrograms(ResourceFactory var1, CallbackInfo var2) {
      Helper23.HELPER23.setValue288(var1);
   }

   @Inject(method = "findCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;", at = @At("HEAD"), cancellable = true)
   public void findCrosshairTarget(Entity var1, double var2, double var4, float var6, CallbackInfoReturnable<HitResult> var7) {
      boolean var8 = GhostHand.getGhostHandModule1514() != null && GhostHand.getGhostHandModule1514().isFlag84();
      boolean var9 = SpeedMine.getSpeedMineModule1560() != null
         && SpeedMine.getSpeedMineModule1560().isFlag765()
         && !SpeedMine.LIST.isEmpty();
      if (var8 || var9) {
         double var10 = Math.max(var2, var4);
         double var12 = MathHelper.square(var10);
         Vec3d var14 = var1.getCameraPosVec(var6);
         HitResult var15 = raycastGhostHand(var1, var10, var6);
         double var16 = var15.getPos().squaredDistanceTo(var14);
         if (var15.getType() != Type.MISS) {
            var12 = var16;
            var10 = Math.sqrt(var16);
         }

         Vec3d var18 = var1.getRotationVec(var6);
         Vec3d var19 = var14.add(var18.x * var10, var18.y * var10, var18.z * var10);
         Box var20 = var1.getBoundingBox().stretch(var18.multiply(var10)).expand(1.0, 1.0, 1.0);
         EntityHitResult var21 = ProjectileUtil.raycast(var1, var14, var19, var20, var0 -> !var0.isSpectator() && var0.canHit(), var12);
         var7.setReturnValue(
            var21 != null && var21.getPos().squaredDistanceTo(var14) < var16
               ? ensureTargetInRange(var21, var14, var4)
               : ensureTargetInRange(var15, var14, var2)
         );
      }
   }

   @Unique
   private static HitResult raycastGhostHand(Entity var0, double var1, float var3) {
      Vec3d var4 = var0.getCameraPosVec(var3);
      Vec3d var5 = var0.getRotationVec(var3);
      Vec3d var6 = var4.add(var5.x * var1, var5.y * var1, var5.z * var1);
      return raycastBlocks(var0.getWorld(), new RaycastContext(var4, var6, ShapeType.OUTLINE, FluidHandling.NONE, var0));
   }

   @Unique
   private static BlockHitResult raycastBlocks(BlockView var0, RaycastContext var1) {
      return traverseBlocks(
         var1.getStart(),
         var1.getEnd(),
         var1,
         (var1x, var2) -> {
            BlockState var3 = var0.getBlockState(var2);
            if (GhostHand.getGhostHandModule1514() != null
               && GhostHand.getGhostHandModule1514().isFlag84()
               && GhostHand.getGhostHandModule1514().method1212(var3.getBlock())) {
               return null;
            }

            if (SpeedMine.getSpeedMineModule1560() != null && SpeedMine.getSpeedMineModule1560().isFlag765() && SpeedMine.LIST.contains(var2)
               )
             {
               return null;
            }

            FluidState var4 = var0.getFluidState(var2);
            Vec3d var5 = var1x.getStart();
            Vec3d var6 = var1x.getEnd();
            VoxelShape var7 = var1x.getBlockShape(var3, var0, var2);
            BlockHitResult var8 = raycastBlockShape(var0, var5, var6, var2, var7, var3);
            BlockHitResult var10 = raycastVoxelShape(var1x.getFluidShape(var4, var0, var2), var5, var6, var2);
            double var11 = var8 == null ? 1.7976931348623157E308 : var1x.getStart().squaredDistanceTo(var8.getPos());
            double var13 = var10 == null ? 1.7976931348623157E308 : var1x.getStart().squaredDistanceTo(var10.getPos());
            return var11 <= var13 ? var8 : var10;
         },
         var0x -> {
            Vec3d var1x = var0x.getStart().subtract(var0x.getEnd());
            return BlockHitResult.createMissed(var0x.getEnd(), Direction.getFacing(var1x.x, var1x.y, var1x.z), BlockPos.ofFloored(var0x.getEnd()));
         }
      );
   }

   @Unique
   private static BlockHitResult raycastBlockShape(BlockView var0, Vec3d var1, Vec3d var2, BlockPos var3, VoxelShape var4, BlockState var5) {
      BlockHitResult var6 = raycastVoxelShape(var4, var1, var2, var3);
      if (var6 != null) {
         BlockHitResult var7 = raycastVoxelShape(var5.getRaycastShape(var0, var3), var1, var2, var3);
         if (var7 != null && var7.getPos().subtract(var1).lengthSquared() < var6.getPos().subtract(var1).lengthSquared()) {
            return var6.withSide(var7.getSide());
         }
      }

      return var6;
   }

   @Unique
   private static BlockHitResult raycastVoxelShape(VoxelShape var0, Vec3d var1, Vec3d var2, BlockPos var3) {
      if (var0.isEmpty()) {
         return null;
      } else {
         return var2.subtract(var1).lengthSquared() < 1.0E-7 ? null : raycastBoxes(var0.getBoundingBoxes(), var1, var2, var3);
      }
   }

   @Unique
   private static BlockHitResult raycastBoxes(Iterable<Box> var0, Vec3d var1, Vec3d var2, BlockPos var3) {
      double[] var4 = new double[]{1.0};
      Direction var5 = null;
      double var6 = var2.x - var1.x;
      double var8 = var2.y - var1.y;
      double var10 = var2.z - var1.z;
      Iterator var12 = var0.iterator();

      while (var12.hasNext()) {
         var5 = traceCollisionSide(((Box)var12.next()).offset(var3), var1, var4, var5, var6, var8, var10);
      }

      if (var5 == null) {
         return null;
      }

      double var14 = var4[0];
      return new BlockHitResult(var1.add(var14 * var6, var14 * var8, var14 * var10), var5, var3, false);
   }

   @Unique
   @Nullable
   private static Direction traceCollisionSide(Box var0, Vec3d var1, double[] var2, @Nullable Direction var3, double var4, double var6, double var8) {
      return traceCollisionSide(var0.minX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ, var1, var2, var3, var4, var6, var8);
   }

   @Unique
   @Nullable
   private static Direction traceCollisionSide(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      Vec3d var12,
      double[] var13,
      @Nullable Direction var14,
      double var15,
      double var17,
      double var19
   ) {
      if (var15 > 1.0E-7) {
         var14 = tracePlaneSide(var13, var14, var15, var17, var19, var0, var2, var8, var4, var10, Direction.WEST, var12.x, var12.y, var12.z);
      } else if (var15 < -1.0E-7) {
         var14 = tracePlaneSide(var13, var14, var15, var17, var19, var6, var2, var8, var4, var10, Direction.EAST, var12.x, var12.y, var12.z);
      }

      if (var17 > 1.0E-7) {
         var14 = tracePlaneSide(var13, var14, var17, var19, var15, var2, var4, var10, var0, var6, Direction.DOWN, var12.y, var12.z, var12.x);
      } else if (var17 < -1.0E-7) {
         var14 = tracePlaneSide(var13, var14, var17, var19, var15, var8, var4, var10, var0, var6, Direction.UP, var12.y, var12.z, var12.x);
      }

      if (var19 > 1.0E-7) {
         var14 = tracePlaneSide(var13, var14, var19, var15, var17, var4, var0, var6, var2, var8, Direction.NORTH, var12.z, var12.x, var12.y);
      } else if (var19 < -1.0E-7) {
         var14 = tracePlaneSide(var13, var14, var19, var15, var17, var10, var0, var6, var2, var8, Direction.SOUTH, var12.z, var12.x, var12.y);
      }

      return var14;
   }

   @Unique
   @Nullable
   private static Direction tracePlaneSide(
      double[] var0,
      @Nullable Direction var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      Direction var18,
      double var19,
      double var21,
      double var23
   ) {
      double var25 = (var8 - var19) / var2;
      double var27 = var21 + var25 * var4;
      double var29 = var23 + var25 * var6;
      if (0.0 < var25 && var25 < var0[0] && var10 - 1.0E-7 < var27 && var27 < var12 + 1.0E-7 && var14 - 1.0E-7 < var29 && var29 < var16 + 1.0E-7) {
         var0[0] = var25;
         return var18;
      } else {
         return var1;
      }
   }

   @Unique
   private static <T, C> T traverseBlocks(Vec3d var0, Vec3d var1, C var2, BiFunction<C, BlockPos, T> var3, Function<C, T> var4) {
      if (var0.equals(var1)) {
         return (T)var4.apply(var2);
      }

      double var5 = MathHelper.lerp(-1.0E-7, var1.x, var0.x);
      double var7 = MathHelper.lerp(-1.0E-7, var1.y, var0.y);
      double var9 = MathHelper.lerp(-1.0E-7, var1.z, var0.z);
      double var11 = MathHelper.lerp(-1.0E-7, var0.x, var1.x);
      double var13 = MathHelper.lerp(-1.0E-7, var0.y, var1.y);
      double var15 = MathHelper.lerp(-1.0E-7, var0.z, var1.z);
      int var17 = MathHelper.floor(var11);
      int var18 = MathHelper.floor(var13);
      int var19 = MathHelper.floor(var15);
      Mutable var20 = new Mutable(var17, var18, var19);
      Object var21 = var3.apply(var2, var20);
      if (var21 != null) {
         return (T)var21;
      }

      double var22 = var5 - var11;
      double var24 = var7 - var13;
      double var26 = var9 - var15;
      int var28 = MathHelper.sign(var22);
      int var29 = MathHelper.sign(var24);
      int var30 = MathHelper.sign(var26);
      double var31 = var28 == 0 ? 1.7976931348623157E308 : var28 / var22;
      double var33 = var29 == 0 ? 1.7976931348623157E308 : var29 / var24;
      double var35 = var30 == 0 ? 1.7976931348623157E308 : var30 / var26;
      double var37 = var31 * (var28 > 0 ? 1.0 - MathHelper.fractionalPart(var11) : MathHelper.fractionalPart(var11));
      double var39 = var33 * (var29 > 0 ? 1.0 - MathHelper.fractionalPart(var13) : MathHelper.fractionalPart(var13));
      double var41 = var35 * (var30 > 0 ? 1.0 - MathHelper.fractionalPart(var15) : MathHelper.fractionalPart(var15));

      while (var37 <= 1.0 || var39 <= 1.0 || var41 <= 1.0) {
         if (var37 < var39) {
            if (var37 < var41) {
               var17 += var28;
               var37 += var31;
            } else {
               var19 += var30;
               var41 += var35;
            }
         } else if (var39 < var41) {
            var18 += var29;
            var39 += var33;
         } else {
            var19 += var30;
            var41 += var35;
         }

         Object var43 = var3.apply(var2, var20.set(var17, var18, var19));
         if (var43 != null) {
            return (T)var43;
         }
      }

      return (T)var4.apply(var2);
   }
}
