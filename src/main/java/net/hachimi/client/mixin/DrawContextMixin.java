package net.hachimi.client.mixin;

import net.hachimi.client.impl.module.Tooltips;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public class DrawContextMixin {
   @Inject(method = "drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V", at = @At("TAIL"))
   public void onDrawItem(TextRenderer var1, ItemStack var2, int var3, int var4, String var5, CallbackInfo var6) {
      Tooltips.getTooltipsModule1347().method1348((DrawContext)(Object)this, var2, var3, var4);
   }
}
