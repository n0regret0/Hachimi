package net.hachimi.client.mixin;

import com.mojang.serialization.Codec;
import java.io.File;
import net.hachimi.client.impl.event.GameOptionsSetPerspectiveEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.option.SimpleOption.ValidatingIntSliderCallbacks;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameOptions.class)
public class GameOptionsMixin {
   @Mutable
   @Shadow
   @Final
   private SimpleOption<Integer> fov;

   @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/GameOptions;load()V", shift = Shift.BEFORE))
   private void hookInit(MinecraftClient var1, File var2, CallbackInfo var3) {
      this.fov = new SimpleOption<>(
         "options.fov",
         SimpleOption.emptyTooltip(),
         (var0, var1x) -> {
            return switch (var1x) {
               case 70 -> GameOptions.getGenericValueText(var0, Text.translatable("options.fov.min"));
               case 110 -> GameOptions.getGenericValueText(var0, Text.translatable("options.fov.max"));
               default -> GameOptions.getGenericValueText(var0, var1x);
            };
         },
         new ValidatingIntSliderCallbacks(30, 180),
         Codec.DOUBLE.xmap(var0 -> (int)(var0 * 40.0 + 70.0), var0 -> (var0.intValue() - 70.0) / 40.0),
         70,
         var0 -> MinecraftClient.getInstance().worldRenderer.scheduleTerrainUpdate()
      );
   }

   @Inject(method = "setPerspective", at = @At("HEAD"))
   private void hookSetPerspective(Perspective var1, CallbackInfo var2) {
      GameOptionsSetPerspectiveEvent var3 = new GameOptionsSetPerspectiveEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
   }
}
