package net.hachimi.client.mixin;

import java.util.List;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DebugHud.class)
public abstract class DebugHudMixin {
   @Shadow
   protected abstract List<String> getLeftText();

   @Redirect(method = "drawLeftText", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/DebugHud;getLeftText()Ljava/util/List;"))
   private List<String> redirectRightTextEarly(DebugHud var1) {
      List var2 = this.getLeftText();
      String var3 = String.format(
         "%s %s (%s%s%s)", "Hachimi", "1.4.5", "\"release\"", !"\"release\"".equals("dev") ? "-1.4.5" : "", !"null".equals("null") ? "-null" : ""
      );
      var2.add(1, var3);
      return var2;
   }
}
