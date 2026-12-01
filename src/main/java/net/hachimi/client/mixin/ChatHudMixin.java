package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.hachimi.client.api.AddMessageInterface;
import net.hachimi.client.api.Interface22;
import net.hachimi.client.api.Interface23;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ChatHudAddMessageEvent;
import net.hachimi.client.impl.event.ChatHudAddMessageEvent2;
import net.hachimi.client.impl.event.ChatHudAddMessageEvent3;
import net.hachimi.client.impl.event.ChatHudClearEvent;
import net.hachimi.client.impl.event.ChatHudDrawTextWithShadowHookEvent;
import net.hachimi.client.impl.event.ChatHudDrawTextWithShadowHookEvent2;
import net.hachimi.client.impl.event.ChatHudRenderEvent;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper84;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.util.ChatMessages;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public abstract class ChatHudMixin implements AddMessageInterface, Interface30 {
   @Shadow
   @Final
   private List<ChatHudLine> messages;
   @Shadow
   @Final
   private List<Visible> visibleMessages;
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   private boolean hasUnreadNewMessages;
   @Shadow
   private int scrolledLines;
   @Unique
   private Visible current = null;
   @Unique
   private int currentId;

   @Shadow
   public abstract double getChatScale();

   @Shadow
   public abstract int getWidth();

   @Shadow
   public abstract void scroll(int var1);

   @Shadow
   public abstract boolean isChatFocused();

   @Shadow
   public abstract void addMessage(Text var1, @Nullable MessageSignatureData var2, @Nullable MessageIndicator var3);

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;addedTime()I"))
   private void hookTimeAdded(DrawContext var1, int var2, int var3, int var4, boolean var5, CallbackInfo var6, @Local(ordinal = 13) int var7) {
      try {
         this.current = this.visibleMessages.get(var7);
      } catch (Exception var9) {
      }
   }

   @Redirect(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)I"
      )
   )
   private int drawTextWithShadowHook(DrawContext var1, TextRenderer var2, OrderedText var3, int var4, int var5, int var6) {
      ChatHudDrawTextWithShadowHookEvent2 var7 = new ChatHudDrawTextWithShadowHookEvent2(this.current);
      EventBus.INSTANCE.dispatch(var7);
      ChatHudDrawTextWithShadowHookEvent var8 = new ChatHudDrawTextWithShadowHookEvent();
      EventBus.INSTANCE.dispatch(var8);
      if (var7.isCanceled()) {
         if (var7.isFlag84()) {
            if (var8.isCanceled()) {
               Helper12.method195(var1, Helper84.method1840(var3), (int)var7.method138(), var5, var6);
               return Helper12.method71(Helper84.method1840(var3));
            } else {
               return var1.drawTextWithShadow(var2, var3, (int)var7.method138(), var5, var6);
            }
         } else {
            float var9 = (float)MathHelper.clamp(var7.method138(), 0.0, 1.0);
            float var10 = var6 >> 24 & 0xFF;
            var9 = Math.max(0.0F, Math.min(1.0F, var9));
            int var11 = Math.max(10, (int)(var10 * var9));
            int var12 = var9 == 1.0F ? var6 : var11 << 24 | var6 & 16777215;
            if (var8.isCanceled()) {
               Helper12.method195(var1, Helper84.method1840(var3), 0.0F, var5, var12);
               return Helper12.method71(Helper84.method1840(var3));
            } else {
               return var1.drawTextWithShadow(var2, var3, 0, var5, var12);
            }
         }
      } else if (var8.isCanceled()) {
         Helper12.method195(var1, Helper84.method1840(var3), 0.0F, var5, var6);
         return Helper12.method71(Helper84.method1840(var3));
      } else {
         return var1.drawTextWithShadow(var2, var3, 0, var5, var6);
      }
   }

   @ModifyExpressionValue(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;indicator()Lnet/minecraft/client/gui/hud/MessageIndicator;")
   )
   private MessageIndicator hookRender(MessageIndicator var1) {
      ChatHudRenderEvent var2 = new ChatHudRenderEvent();
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? null : var1;
   }

   @Inject(
      method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hookAddMessage(Text var1, MessageSignatureData var2, MessageIndicator var3, CallbackInfo var4) {
      var4.cancel();

      try {
         this.visibleMessages.removeIf(var1x -> ((Interface23)(Object)var1x).getId() == this.currentId && this.currentId != 0);

         for (int var5 = this.messages.size() - 1; var5 > -1; var5--) {
            if (((Interface22)(Object)this.messages.get(var5)).getId() == this.currentId && this.currentId != 0) {
               this.messages.remove(var5);
            }
         }

         ChatHudAddMessageEvent2 var15 = new ChatHudAddMessageEvent2(var1);
         EventBus.INSTANCE.dispatch(var15);
         int var6 = MathHelper.floor(this.getWidth() / this.getChatScale());
         if (var3 != null && var3.icon() != null) {
            var6 -= var3.icon().width + 4 + 2;
         }

         List var7 = ChatMessages.breakRenderedChatMessageLines(var15.isCanceled() ? var15.getText391() : var1, var6, this.client.textRenderer);
         boolean var8 = this.isChatFocused();

         for (int var9 = 0; var9 < var7.size(); var9++) {
            OrderedText var10 = (OrderedText)var7.get(var9);
            if (var8 && this.scrolledLines > 0) {
               this.hasUnreadNewMessages = true;
               this.scroll(1);
            }

            ChatHudAddMessageEvent3 var11 = new ChatHudAddMessageEvent3(var10);
            EventBus.INSTANCE.dispatch(var11);
            boolean var12 = var9 == var7.size() - 1;
            Visible var13 = new Visible(MINECRAFTCLIENT.inGameHud.getTicks(), var11.isCanceled() ? var11.getOrderedText393() : var10, var3, var12);
            ((Interface23)(Object)var13).setId(this.currentId);
            this.visibleMessages.add(0, var13);
         }

         ChatHudAddMessageEvent var16 = new ChatHudAddMessageEvent();
         EventBus.INSTANCE.dispatch(var16);
         boolean var17 = var16.isCanceled();
         if (!var17) {
            while (this.visibleMessages.size() > 100) {
               this.visibleMessages.remove(this.visibleMessages.size() - 1);
            }
         }
      } catch (Exception var14) {
      }
   }

   @Inject(method = "clear", at = @At("HEAD"), cancellable = true)
   private void hookClear(boolean var1, CallbackInfo var2) {
      ChatHudClearEvent var3 = new ChatHudClearEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Override
   public void addMessage(Text var1, MessageIndicator var2, int var3) {
      this.currentId = var3;
      this.addMessage(var1, null, var2);
      this.currentId = 0;
   }
}
