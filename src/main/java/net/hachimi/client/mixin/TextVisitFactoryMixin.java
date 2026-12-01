package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.TextVisitFactoryVisitFormatted1Event;
import net.hachimi.client.impl.event.TextVisitFactoryVisitFormatted1Event2;
import net.hachimi.client.impl.event.TextVisitFactoryVisitFormattedEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.text.CharacterVisitor;
import net.minecraft.text.Style;
import net.minecraft.text.TextVisitFactory;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TextVisitFactory.class)
public abstract class TextVisitFactoryMixin implements Interface30 {
   @Shadow
   private static boolean visitRegularCharacter(Style var0, CharacterVisitor var1, int var2, char var3) {
      return false;
   }

   @ModifyArg(
      method = "visitFormatted(Ljava/lang/String;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
         ordinal = 0
      ),
      index = 0
   )
   private static String hookVisitFormatted(String var0) {
      if (var0 == null) {
         return "";
      } else if (MINECRAFTCLIENT != null && MINECRAFTCLIENT.player != null) {
         TextVisitFactoryVisitFormattedEvent var1 = new TextVisitFactoryVisitFormattedEvent(var0);
         EventBus.INSTANCE.dispatch(var1);
         return var1.isCanceled() ? var1.getString81() : var0;
      } else {
         return var0;
      }
   }

   @Inject(
      method = "visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void hookVisitFormatted$1(String var0, int var1, Style var2, Style var3, CharacterVisitor var4, CallbackInfoReturnable<Boolean> var5) {
      if (var0 == null) {
         var5.setReturnValue(true);
      } else {
         var5.cancel();
         int var6 = var0.length();
         Style var7 = var2;

         for (int var8 = var1; var8 < var6; var8++) {
            char var9 = var0.charAt(var8);
            if (var9 == 167) {
               if (var8 + 1 >= var6) {
                  break;
               }

               char var10 = var0.charAt(var8 + 1);
               if (var10 == 's') {
                  TextVisitFactoryVisitFormatted1Event var11 = new TextVisitFactoryVisitFormatted1Event();
                  EventBus.INSTANCE.dispatch(var11);
                  var7 = var7.withColor(var11.method76());
               } else if (var10 == 'g') {
                  TextVisitFactoryVisitFormatted1Event2 var13 = new TextVisitFactoryVisitFormatted1Event2();
                  EventBus.INSTANCE.dispatch(var13);
                  var7 = var7.withColor(var13.method76());
               } else {
                  Formatting var14 = Formatting.byCode(var10);
                  if (var14 != null) {
                     var7 = var14 == Formatting.RESET ? var3 : var7.withExclusiveFormatting(var14);
                  }
               }

               var8++;
            } else if (Character.isHighSurrogate(var9)) {
               if (var8 + 1 >= var6) {
                  if (!var4.accept(var8, var7, 65533)) {
                     var5.setReturnValue(false);
                     return;
                  }
                  break;
               }

               char var12 = var0.charAt(var8 + 1);
               if (Character.isLowSurrogate(var12)) {
                  if (!var4.accept(var8, var7, Character.toCodePoint(var9, var12))) {
                     var5.setReturnValue(false);
                     return;
                  }

                  var8++;
               } else if (!var4.accept(var8, var7, 65533)) {
                  var5.setReturnValue(false);
                  return;
               }
            } else if (!visitRegularCharacter(var7, var4, var8, var9)) {
               var5.setReturnValue(false);
               return;
            }
         }

         var5.setReturnValue(true);
      }
   }
}
