package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.HandledScreenMouseDraggedEvent;
import net.hachimi.client.impl.event.HandledScreenRenderHookEvent;
import net.hachimi.client.impl.module.Tooltips;
import net.hachimi.client.util.ItemsHelper;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.BookScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.BookScreen.Contents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin extends Screen implements Interface30 {
   @Unique
   private static final ItemStack[] SHULKER_ITEMS = new ItemStack[27];
   @Shadow
   @Nullable
   protected Slot focusedSlot;
   @Shadow
   private boolean doubleClicking;

   protected HandledScreenMixin(Text var1) {
      super(var1);
   }

   @Shadow
   @Nullable
   protected abstract Slot getSlotAt(double var1, double var3);

   @Shadow
   protected abstract void onMouseClick(Slot var1, int var2, int var3, SlotActionType var4);

   @Inject(method = "mouseClicked(DDI)Z", at = @At("HEAD"), cancellable = true)
   private void mouseClicked(double var1, double var3, int var5, CallbackInfoReturnable<Boolean> var6) {
      if (Tooltips.getTooltipsModule1347().isFlag84()
         && Tooltips.getTooltipsModule1347().isFlag764()
         && var5 == 2
         && this.focusedSlot != null
         && !this.focusedSlot.getStack().isEmpty()
         && this.client.player.currentScreenHandler.getCursorStack().isEmpty()) {
         ItemStack var7 = this.focusedSlot.getStack();
         if (!ItemsHelper.method499(var7)) {
            Item var8 = var7.getItem();
            if (!(var8 instanceof BlockItem) || !(((BlockItem)var8).getBlock() instanceof ShulkerBoxBlock)) {
               if (var7.get(DataComponentTypes.WRITTEN_BOOK_CONTENT) != null || var7.get(DataComponentTypes.WRITABLE_BOOK_CONTENT) != null) {
                  this.close();
                  MINECRAFTCLIENT.setScreen(new BookScreen(Contents.create(var7)));
                  var6.setReturnValue(true);
               }

               return;
            }
         }

         var6.setReturnValue(ItemsHelper.method498(this.focusedSlot.getStack(), SHULKER_ITEMS));
      }
   }

   @Inject(method = "mouseDragged(DDIDD)Z", at = @At("TAIL"))
   private void hookMouseDragged(double var1, double var3, int var5, double var6, double var8, CallbackInfoReturnable<Boolean> var10) {
      HandledScreenMouseDraggedEvent var11 = new HandledScreenMouseDraggedEvent();
      EventBus.INSTANCE.dispatch(var11);
      if (var5 == 0 && !this.doubleClicking && var11.isCanceled()) {
         Slot var12 = this.getSlotAt(var1, var3);
         if (var12 != null && var12.hasStack() && hasShiftDown()) {
            this.onMouseClick(var12, var12.id, var5, SlotActionType.QUICK_MOVE);
         }
      }
   }

   @Inject(method = "tick()V", at = @At("HEAD"))
   private void tick(CallbackInfo var1) {
      if (Tooltips.getTooltipsModule1347().isFlag87()) {
         Tooltips.getTooltipsModule1347().execute59();
      }
   }

   @Inject(method = "drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("HEAD"), cancellable = true)
   private void renderHook(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      if (Tooltips.getTooltipsModule1347().isFlag87()) {
         Tooltips.getTooltipsModule1347().method1350(var1, var2, var3);
      }

      if (this.focusedSlot != null) {
         HandledScreenRenderHookEvent var5 = new HandledScreenRenderHookEvent(var1, this.focusedSlot.getStack(), var2, var3);
         EventBus.INSTANCE.dispatch(var5);
         if (var5.isCanceled()) {
            var4.cancel();
         }
      }
   }

   @Inject(method = "mouseClicked(DDI)Z", at = @At("HEAD"))
   private void mouseClickedHook(double var1, double var3, int var5, CallbackInfoReturnable<Boolean> var6) {
      if (Tooltips.getTooltipsModule1347().isFlag87()) {
         Tooltips.getTooltipsModule1347().method1352(var1, var3, var5);
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (Tooltips.getTooltipsModule1347().isFlag87()) {
         Tooltips.getTooltipsModule1347().method1353(this.focusedSlot, var7);
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }
}
