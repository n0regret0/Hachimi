package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.MSAASmoothEnum;
import net.hachimi.client.api.module.Toggle;
import org.lwjgl.opengl.GL11;

public class AntiAliasing extends Toggle {
   private static AntiAliasing antiAliasingModule;
   Config<MSAASmoothEnum> config1;
   Config<Integer> config2;

   public static AntiAliasing getAntiAliasingModule1624() {
      return antiAliasingModule;
   }

   public AntiAliasing() {
      super("AntiAliasing", "Enables multi-sample anti-aliasing for smoother rendering", COMBATMISCEnum.RENDER);
      MSAASmoothEnum var34 = MSAASmoothEnum.MSAA;
      MSAASmoothEnum[] var39 = MSAASmoothEnum.values();
      EnumConfig var20 = new EnumConfig<>("Mode", "Anti-aliasing mode", var34, var39);
      Config var15 = this.register(var20);
      this.config1 = var15;
      Integer var38 = 0;
      Integer var42 = 8;
      Integer var43 = 32;
      NumberConfig var21 = new NumberConfig<>("Sample", "MSAA sampling number", var38, var42, var43);
      Config var17 = this.register(var21);
      this.config2 = var17;
      antiAliasingModule = this;
   }

   public void execute59() {
      if (this.isFlag84()) {
         switch ((MSAASmoothEnum)this.config1.getValue()) {
            case MSAA:
               GL11.glEnable(32925);
               break;
            case Smooth:
               GL11.glEnable(2848);
               GL11.glEnable(2832);
               GL11.glHint(3154, 4354);
               GL11.glHint(3153, 4354);
         }
      }
   }

   public void execute60() {
      if (this.isFlag84()) {
         switch ((MSAASmoothEnum)this.config1.getValue()) {
            case MSAA:
               GL11.glDisable(32925);
               break;
            case Smooth:
               GL11.glDisable(2848);
               GL11.glDisable(2832);
         }
      }
   }

   public int method76() {
      return this.config2.getValue();
   }
}
