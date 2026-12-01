package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ChatScreenFillEvent;
import net.hachimi.client.impl.event.ChatScreenKeyPressedEvent;
import net.hachimi.client.impl.event.ChatScreenOnChatFieldUpdateEvent;
import net.hachimi.client.impl.event.ChatScreenRenderEvent;
import net.hachimi.client.impl.event.ChatScreenSendMessageEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public class ChatScreenMixin extends ScreenMixin {
   @Shadow
   protected TextFieldWidget chatField;

   @Inject(method = "onChatFieldUpdate", at = @At("TAIL"))
   private void hookOnChatFieldUpdate(String var1, CallbackInfo var2) {
      ChatScreenOnChatFieldUpdateEvent var3 = new ChatScreenOnChatFieldUpdateEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   private void hookKeyPressed(int var1, int var2, int var3, CallbackInfoReturnable<Boolean> var4) {
      ChatScreenKeyPressedEvent var5 = new ChatScreenKeyPressedEvent(var1, this.chatField.getText());
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
         this.chatField.setText(var5.getString81());
      }
   }

   @Inject(method = "sendMessage", at = @At("HEAD"), cancellable = true)
   private void hookSendMessage(String var1, boolean var2, CallbackInfo var3) {
      ChatScreenSendMessageEvent var4 = new ChatScreenSendMessageEvent(var1);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/widget/TextFieldWidget;render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
         shift = Shift.BEFORE
      )
   )
   private void hookRender(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      float var6 = ((TextFieldWidgetAccessor)(Object)this.chatField).isDrawsBackground() ? this.chatField.getX() + 6 : this.chatField.getX() + 2;
      float var7 = ((TextFieldWidgetAccessor)(Object)this.chatField).isDrawsBackground()
         ? this.chatField.getY() + (this.chatField.getHeight() - 8) / 2.0F
         : this.chatField.getY();
      ChatScreenRenderEvent var8 = new ChatScreenRenderEvent(var1, var6, var7);
      EventBus.INSTANCE.dispatch(var8);
   }

   @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"))
   private void hookFill(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      ChatScreenFillEvent var7 = new ChatScreenFillEvent();
      EventBus.INSTANCE.dispatch(var7);
      float var8 = var7.isCanceled() ? 12.0F * var7.method137() : 12.0F;
      var1.fill(2, (int)(this.height - 2.0F), this.width - 2, (int)(this.height - 2.0F - var8), this.client.options.getTextBackgroundColor(-2147483648));
   }

   @Override
   protected <T extends Element & Drawable & Selectable> T addDrawableChild(T var1) {
      return null;
   }
}
