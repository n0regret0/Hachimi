package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;

public class Helper24 extends Framebuffer {
   public Helper24(int var1, int var2) {
      super(false);
      RenderSystem.assertOnRenderThreadOrInit();
      this.resize(Math.max(1, var1), Math.max(1, var2), true);
      this.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
   }
}
