package net.hachimi.client.util;

import java.util.List;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.ShaderProgram;

public abstract class Helper22 {
   protected final String string;

   public Helper22(String var1) {
      this.string = var1;
   }

   public abstract boolean method249(List<PostEffectPass> var1);

   public abstract boolean method251(ShaderProgram var1);

   public String getString281() {
      return this.string;
   }
}
