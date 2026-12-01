package net.hachimi.client.util;

import net.hachimi.client.api.config.Config;
import net.minecraft.client.gui.DrawContext;

public abstract class ConfigHelper<T> extends AnimatedButtonColorHelper {
   protected final Config<T> config;
   protected final MouseClickedHelper4 moduleButton;

   public ConfigHelper(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<T> var3, float var4, float var5) {
      super(var1, var4, var5, 99.0F, 13.0F);
      this.moduleButton = var2;
      this.config = var3;
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4) {
      float var12 = this.x;
      float var13 = this.y;
      this.render(var1, var12, var13, var2, var3, var4);
   }

   public abstract void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6);

   public Config<T> getConfig() {
      return this.config;
   }
}
