package net.hachimi.client.mixin;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.concurrent.CompletableFuture;
import net.hachimi.client.impl.event.ChatInputSuggestorRefreshEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.command.CommandSource;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(ChatInputSuggestor.class)
public abstract class ChatInputSuggestorMixin {
   @Shadow
   private ParseResults<CommandSource> parse;
   @Shadow
   @Final
   private TextFieldWidget textField;
   @Shadow
   private boolean completingSuggestions;
   @Shadow
   @Nullable
   private SuggestionWindow/* @Nullable */ window;
   @Shadow
   @Nullable
   private CompletableFuture<Suggestions> pendingSuggestions;

   @Shadow
   protected abstract void showCommandSuggestions();

   @Inject(
      method = "refresh",
      at = @At(value = "INVOKE", target = "Lcom/mojang/brigadier/StringReader;canRead()Z", remap = false),
      cancellable = true,
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void hookRefresh(CallbackInfo var1, String var2, StringReader var3) {
      ChatInputSuggestorRefreshEvent var4 = new ChatInputSuggestorRefreshEvent();
      EventBus.INSTANCE.dispatch(var4);
      String prefix = var4.getString81();
      if (prefix != null && !prefix.isEmpty() && var3.getString().startsWith(prefix, var3.getCursor())) {
         var3.setCursor(var3.getCursor() + prefix.length());
         if (this.parse == null) {
            this.parse = var4.getCommandDispatcher404().parse(var3, var4.getCommandSource401());
         }

         int var5 = this.textField.getCursor();
         if (var5 >= 1 && (this.window == null || !this.completingSuggestions)) {
            this.pendingSuggestions = var4.getCommandDispatcher404().getCompletionSuggestions(this.parse, var5);
            this.pendingSuggestions.thenRun(() -> {
               if (this.pendingSuggestions != null && this.pendingSuggestions.isDone()) {
                  this.showCommandSuggestions();
               }
            });
         }

         var1.cancel();
      }
   }
}
