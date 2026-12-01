package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DEFAULTEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.util.math.BlockPos;

public class RenderTest extends Toggle {
   Config<Boolean> config1;
   Config<Color> config2;
   Config<Double> config6;
   Config<Integer> config7;
   Config<Float> config8;
   Config<DEFAULTEnum> config9;
   Config<String> config10;

   public RenderTest() {
      super("RenderTest", "", COMBATMISCEnum.RENDER);
      Boolean var70 = false;
      BooleanConfig var35 = new BooleanConfig("Boolean", "", var70);
      Config var21 = this.register(var35);
      this.config1 = var21;
      Integer var73 = -1;
      ColorConfig var36 = new ColorConfig("Color", "", var73);
      Config var23 = this.register(var36);
      this.config2 = var23;
      Double var77 = 0.0;
      Double var89 = 5.0;
      Double var96 = 10.0;
      NumberConfig var37 = new NumberConfig<>("Double", "", var77, var89, var96);
      Config var25 = this.register(var37);
      this.config6 = var25;
      Integer var80 = 0;
      Integer var91 = 5;
      Integer var98 = 10;
      NumberConfig var38 = new NumberConfig<>("Integer", "", var80, var91, var98);
      Config var27 = this.register(var38);
      this.config7 = var27;
      Float var83 = 0.0F;
      Float var93 = 5.0F;
      Float var100 = 10.0F;
      NumberConfig var39 = new NumberConfig<>("Float", "", var83, var93, var100);
      Config var29 = this.register(var39);
      this.config8 = var29;
      DEFAULTEnum var85 = DEFAULTEnum.DEFAULT;
      DEFAULTEnum[] var94 = DEFAULTEnum.values();
      EnumConfig var40 = new EnumConfig<>("Enum", "", var85, var94);
      Config var31 = this.register(var40);
      this.config9 = var31;
      StringConfig var41 = new StringConfig("String", "", "value");
      Config var33 = this.register(var41);
      this.config10 = var33;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.helper6 != null) {
            Color var7 = this.config2.getValue();

            for (int var8 = -20; var8 <= 20; var8++) {
               for (int var9 = -20; var9 <= 20; var9++) {
                  BlockPos var25 = MINECRAFTCLIENT.player.getBlockPos().down();
                  int var31 = var8;
                  int var5 = var9;
                  BlockPos var10 = var25.add(var31, 0, var5).withY(0);
                  Helper6 var29 = var1.helper6;
                  BlockPos var33 = var10;
                  Color var34 = var7;
                  Color var35 = var7;
                  LinesSidesEnum var6 = LinesSidesEnum.Lines;
                  var29.method118(var33, var34, var35, var6);
               }
            }
         }
      }
   }
}
