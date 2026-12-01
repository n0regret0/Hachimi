package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface23;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ChatHudLineVisibleInitEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Visible.class)
public class ChatHudLine_VisibleMixin implements Interface23, Interface30 {
   @Unique
   private int id;

   @Inject(method = "<init>", at = @At("RETURN"))
   private void hookInit(int var1, OrderedText var2, MessageIndicator var3, boolean var4, CallbackInfo var5) {
      ChatHudLineVisibleInitEvent var6 = new ChatHudLineVisibleInitEvent((Visible)(Object)this, -MINECRAFTCLIENT.textRenderer.getWidth(var2));
      EventBus.INSTANCE.dispatch(var6);
   }

   @Override
   public int getId() {
      return this.id;
   }

   @Override
   public void setId(int var1) {
      this.id = var1;
   }
}
