package net.hachimi.client.mixin;

import net.hachimi.client.impl.gui.screen.CustomTitleScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MessageScreen.class)
public abstract class MessageScreenMixin extends Screen {
   protected MessageScreenMixin(Text var1) {
      super(var1);
   }

   @Inject(method = "renderBackground(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"))
   public void hookBackground(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      CustomTitleScreen.method204(var2, var3, this.width, this.height);
   }
}
