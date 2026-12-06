package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.LeftClickInterface;
import net.hachimi.client.impl.event.MinecraftClient2DoAttackEvent;
import net.hachimi.client.impl.event.MinecraftClient2DoItemUseEvent;
import net.hachimi.client.impl.event.MinecraftClient2GetFramerateLimitEvent;
import net.hachimi.client.impl.event.MinecraftClient2HasOutlineEvent;
import net.hachimi.client.impl.event.MinecraftClient2IsUsingItemEvent;
import net.hachimi.client.impl.event.MinecraftClient2OnInitFinishedEvent;
import net.hachimi.client.impl.event.MinecraftClient2OnResolutionChangedEvent;
import net.hachimi.client.impl.event.MinecraftClient2ReloadResourcesEvent;
import net.hachimi.client.impl.event.MinecraftClient2RunEvent;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenEvent;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenHeadEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.MinecraftClient.LoadingContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.Window;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin2 implements LeftClickInterface {
   @Shadow
   public ClientWorld world;
   @Shadow
   public ClientPlayerEntity player;
   @Shadow
   @Nullable
   public ClientPlayerInteractionManager interactionManager;
   @Shadow
   protected int attackCooldown;
   @Unique
   private boolean leftClick;
   @Unique
   private boolean rightClick;
   @Unique
   private boolean doAttackCalled;
   @Unique
   private boolean doItemUseCalled;
   @Shadow
   @Final
   private Window window;
   @Unique
   private static final List<Integer> deadList = new ArrayList<>();

   @Shadow
   protected abstract void doItemUse();

   @Shadow
   protected abstract boolean doAttack();

   @Override
   public void leftClick() {
      this.leftClick = true;
   }

   @Override
   public void rightClick() {
      this.rightClick = true;
   }

   @Inject(method = "run", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;render(Z)V", shift = Shift.BEFORE))
   private void hookRun(CallbackInfo var1) {
      EventBus.INSTANCE.dispatch(new MinecraftClient2RunEvent());
   }

   @Inject(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;overlay:Lnet/minecraft/client/gui/screen/Overlay;"))
   private void hookTick(CallbackInfo var1) {
      EventBus.INSTANCE.dispatch(new MinecraftClient2TickEvent());
   }

   @Inject(
      method = "tick",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;world:Lnet/minecraft/client/world/ClientWorld;", ordinal = 5)
   )
   private void hookSyncSelectedSlotPost(CallbackInfo var1) {
      Managers.manager6.execute52();
   }

   @Inject(method = "onInitFinished", at = @At("RETURN"))
   private void hookOnInitFinished(LoadingContext var1, CallbackInfoReturnable<Runnable> var2) {
      EventBus.INSTANCE.dispatch(new MinecraftClient2OnInitFinishedEvent());
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void hookTickPre(CallbackInfo var1) {
      this.doAttackCalled = false;
      this.doItemUseCalled = false;
      if (this.player != null && this.world != null) {
         MinecraftClient2TickPreEvent var2 = new MinecraftClient2TickPreEvent();
         var2.setStage(StageEvent.EventStage.PRE);
         EventBus.INSTANCE.dispatch(var2);
      }

      if (this.interactionManager != null) {
         if (this.leftClick && !this.doAttackCalled) {
            this.doAttack();
         }

         if (this.rightClick && !this.doItemUseCalled) {
            this.doItemUse();
         }

         this.leftClick = false;
         this.rightClick = false;
      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void hookTickPost(CallbackInfo var1) {
      if (this.player != null && this.world != null) {
         MinecraftClient2TickPreEvent var2 = new MinecraftClient2TickPreEvent();
         var2.setStage(StageEvent.EventStage.POST);
         EventBus.INSTANCE.dispatch(var2);

         for (Entity var4 : this.world.getEntities()) {
            if (var4 instanceof LivingEntity var5) {
               if (var5.isDead() && !deadList.contains(var5.getId())) {
                  EventBus.INSTANCE.dispatch(new MinecraftClient2TickPostEvent(var5));
                  deadList.add(var5.getId());
               } else if (!var5.isDead()) {
                  deadList.remove(Integer.valueOf(var5.getId()));
               }
            }
         }
      }
   }

   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
   private void hookSetScreenHead(Screen var1, CallbackInfo var2) {
      MinecraftClient2SetScreenHeadEvent var3 = new MinecraftClient2SetScreenHeadEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "setScreen", at = @At("TAIL"))
   private void hookSetScreen(Screen var1, CallbackInfo var2) {
      EventBus.INSTANCE.dispatch(new MinecraftClient2SetScreenEvent(var1));
   }

   @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
   private void hookDoItemUse(CallbackInfo var1) {
      this.doItemUseCalled = true;
      MinecraftClient2DoItemUseEvent var2 = new MinecraftClient2DoItemUseEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
      }
   }

   @Inject(method = "doAttack", at = @At("HEAD"))
   private void hookDoAttack(CallbackInfoReturnable<Boolean> var1) {
      this.doAttackCalled = true;
      MinecraftClient2DoAttackEvent var2 = new MinecraftClient2DoAttackEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         this.attackCooldown = 0;
      }
   }

   @ModifyExpressionValue(
      method = "handleBlockBreaking",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z")
   )
   private boolean hookIsUsingItem(boolean var1) {
      MinecraftClient2IsUsingItemEvent var2 = new MinecraftClient2IsUsingItemEvent();
      EventBus.INSTANCE.dispatch(var2);
      return !var2.isCanceled() && var1;
   }

   @ModifyExpressionValue(
      method = "doItemUse",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;isBreakingBlock()Z")
   )
   private boolean hookIsBreakingBlock(boolean var1) {
      MinecraftClient2IsUsingItemEvent var2 = new MinecraftClient2IsUsingItemEvent();
      EventBus.INSTANCE.dispatch(var2);
      return !var2.isCanceled() && var1;
   }

   @Inject(method = "getFramerateLimit", at = @At("HEAD"), cancellable = true)
   private void hookGetFramerateLimit(CallbackInfoReturnable<Integer> var1) {
      MinecraftClient2GetFramerateLimitEvent var2 = new MinecraftClient2GetFramerateLimitEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.setReturnValue(var2.method76());
      }
   }

   @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
   private void hookHasOutline(Entity var1, CallbackInfoReturnable<Boolean> var2) {
      MinecraftClient2HasOutlineEvent var3 = new MinecraftClient2HasOutlineEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.setReturnValue(true);
      }
   }

   @Inject(method = "reloadResources(ZLnet/minecraft/client/MinecraftClient$LoadingContext;)Ljava/util/concurrent/CompletableFuture;", at = @At("RETURN"))
   private void hookReloadResources(boolean var1, LoadingContext var2, CallbackInfoReturnable<CompletableFuture<Void>> var3) {
      EventBus.INSTANCE.dispatch(new MinecraftClient2ReloadResourcesEvent());
   }

   @Inject(method = "onResolutionChanged", at = @At("TAIL"))
   private void hookOnResolutionChanged(CallbackInfo var1) {
      EventBus.INSTANCE.dispatch(new MinecraftClient2OnResolutionChangedEvent(this.window));
   }

   @Inject(method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;Z)V", at = @At("RETURN"))
   private void hookDisconnectSave(Screen var1, boolean var2, CallbackInfo var3) {
      deadList.clear();
      if (!var2) {
         Hachimi.CONFIG.execute51();
      }
   }
}
