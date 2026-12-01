package net.hachimi.client.util;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.hachimi.client.impl.manager.ShaderTargetManager;
import net.hachimi.client.mixin.RenderPhase_TextureBaseAccessor;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase.TextureBase;
import net.minecraft.util.Identifier;

public class ApplyHelper implements Function<TextureBase, RenderLayer> {
   private final Map<Identifier, RenderLayer> map;
   final Function function;

   public ApplyHelper(ShaderTargetManager var1, Function var2) {
      this.function = var2;
      HashMap var7 = new HashMap();
      this.map = var7;
   }

   public RenderLayer apply(TextureBase var1) {
      Map var6 = this.map;
      Identifier var12 = ((RenderPhase_TextureBaseAccessor)(Object)var1).hookGetId().get();
      Function var14 = var2 -> (RenderLayer)this.function.apply(var1);
      return (RenderLayer)var6.computeIfAbsent(var12, var14);
   }
}
