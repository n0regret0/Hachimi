package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import java.util.Comparator;
import java.util.List;
import net.hachimi.client.impl.event.PlayerListHudCollectPlayerEntriesEvent;
import net.hachimi.client.impl.event.PlayerListHudGetPlayerNameEvent;
import net.hachimi.client.impl.event.PlayerListHudRenderEvent;
import net.hachimi.client.impl.event.PlayerListHudRenderEvent2;
import net.hachimi.client.impl.event.PlayerListHudRenderEvent3;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
public abstract class PlayerListHudMixin {
   @Shadow
   @Final
   private static Comparator<PlayerListEntry> ENTRY_ORDERING;
   @Shadow
   @Final
   private MinecraftClient client;

   @Shadow
   protected abstract List<PlayerListEntry> collectPlayerEntries();

   @Shadow
   protected abstract Text applyGameModeFormatting(PlayerListEntry var1, MutableText var2);

   @Inject(method = "getPlayerName", at = @At("HEAD"), cancellable = true)
   private void hookGetPlayerName(PlayerListEntry var1, CallbackInfoReturnable<Text> var2) {
      Text var3 = var1.getDisplayName() != null
         ? this.applyGameModeFormatting(var1, var1.getDisplayName().copy())
         : this.applyGameModeFormatting(var1, Team.decorateName(var1.getScoreboardTeam(), Text.literal(var1.getProfile().getName())));
      PlayerListHudGetPlayerNameEvent var4 = new PlayerListHudGetPlayerNameEvent(var3, var1.getProfile().getId());
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var2.cancel();
         var2.setReturnValue(var4.getText391());
      }
   }

   @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/TextRenderer;getWidth(Lnet/minecraft/text/StringVisitable;)I"))
   private int hookRender(TextRenderer var1, StringVisitable var2) {
      PlayerListHudRenderEvent3 var3 = new PlayerListHudRenderEvent3(var2.getString());
      EventBus.INSTANCE.dispatch(var3);
      return var3.isCanceled() ? var1.getWidth(var2) + 12 : var1.getWidth(var2);
   }

   @Redirect(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)I"
      )
   )
   private int hookRender(DrawContext var1, TextRenderer var2, Text var3, int var4, int var5, int var6) {
      PlayerListHudRenderEvent2 var7 = new PlayerListHudRenderEvent2(var3, var1, var2, var4, var5, var6);
      EventBus.INSTANCE.dispatch(var7);
      int var8 = var7.isCanceled() ? var4 + 12 : var4;
      var1.drawTextWithShadow(var2, var3, var8, var5, var6);
      return var8;
   }

   @Inject(method = "collectPlayerEntries", at = @At("HEAD"), cancellable = true)
   private void hookCollectPlayerEntries(CallbackInfoReturnable<List<PlayerListEntry>> var1) {
      PlayerListHudCollectPlayerEntriesEvent var2 = new PlayerListHudCollectPlayerEntriesEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(this.client.player.networkHandler.getListedPlayerListEntries().stream().sorted(ENTRY_ORDERING).limit(var2.method76()).toList());
      }
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I", shift = Shift.BEFORE))
   private void hookRender(CallbackInfo var1, @Local(ordinal = 5) LocalIntRef var2, @Local(ordinal = 6) LocalIntRef var3) {
      int var5 = 1;
      int var4;
      int var6 = var4 = this.collectPlayerEntries().size();
      PlayerListHudRenderEvent var7 = new PlayerListHudRenderEvent();
      EventBus.INSTANCE.dispatch(var7);
      if (var7.isCanceled()) {
         while (var4 > var7.method76()) {
            var5++;
            var4 = (var6 + var5 - 1) / var5;
         }

         var2.set(var4);
         var3.set(var5);
      }
   }
}
