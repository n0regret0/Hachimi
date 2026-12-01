package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;

public class AspectRatio extends Toggle {
   private static AspectRatio aspectRatioModule;
   public final Config<Float> config1;

   public AspectRatio() {
      super("AspectRatio", "Overrides the projection matrix aspect ratio", COMBATMISCEnum.RENDER);
      Float var26 = 0.0F;
      Float var28 = 1.78F;
      Float var29 = 5.0F;
      NumberConfig var17 = new NumberConfig<>("Ratio", "Custom aspect ratio (width / height). 1.78 = 16:9, 1.33 = 4:3", var26, var28, var29);
      Config var14 = this.register(var17);
      this.config1 = var14;
      aspectRatioModule = this;
   }

   public static AspectRatio getAspectRatioModule1625() {
      return aspectRatioModule;
   }
}
