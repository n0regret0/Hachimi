package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.FadeShrinkEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper78;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.util.math.BlockPos;

public class PlaceEcho extends Toggle {
   public static final Map<BlockPos, Helper78> MAP;
   private static PlaceEcho placeEchoModule;
   public Config<LINEARSINEINEnum> config1;
   public Config<FadeShrinkEnum> config2;
   public Config<Integer> config6;
   public Config<Boolean> config7;
   public Config<Integer> config8;
   public Config<LinesSidesEnum> config9;
   public Config<Color> config10;
   public Config<Color> config11;
   public Config<Color> config12;
   public Config<Color> config13;
   public Config<Boolean> config14;
   public Config<Float> config15;

   public PlaceEcho() {
      super("PlaceEcho", "Render for your placement", COMBATMISCEnum.RENDER);
      LINEARSINEINEnum var125 = LINEARSINEINEnum.LINEAR;
      LINEARSINEINEnum[] var162 = LINEARSINEINEnum.values();
      EnumConfig var53 = new EnumConfig<>("Easing", "Easing", var125, var162);
      Config var28 = this.register(var53);
      this.config1 = var28;
      FadeShrinkEnum var128 = FadeShrinkEnum.Fade;
      FadeShrinkEnum[] var164 = FadeShrinkEnum.values();
      EnumConfig var54 = new EnumConfig<>("Mode", "Echo mode", var128, var164);
      Config var30 = this.register(var54);
      this.config2 = var30;
      Integer var132 = 0;
      Integer var167 = 250;
      Integer var182 = 3000;
      NumberConfig var55 = new NumberConfig<>("Fade-Time", "Time to fade", var132, var167, var182);
      Config var32 = this.register(var55);
      this.config6 = var32;
      Boolean var136 = false;
      BooleanConfig var56 = new BooleanConfig("NoFail", "Do not wait for server response", var136);
      Config var34 = this.register(var56);
      this.config7 = var34;
      Integer var140 = 0;
      Integer var171 = 500;
      Integer var184 = 3000;
      NumberConfig var57 = new NumberConfig<>("TimeOut", "Waiting time for server response", var140, var171, var184, () -> {
         boolean var7;
         if (!this.config7.getValue()) {
            var7 = true;
         } else {
            var7 = false;
         }

         return var7;
      });
      Config var36 = this.register(var57);
      this.config8 = var36;
      LinesSidesEnum var143 = LinesSidesEnum.Both;
      LinesSidesEnum[] var173 = LinesSidesEnum.values();
      EnumConfig var58 = new EnumConfig<>("BoxMode", "Box rendering mode", var143, var173);
      Config var38 = this.register(var58);
      this.config9 = var38;
      Color var146 = new Color(255, 255, 255, 255);
      ColorConfig var59 = new ColorConfig("Line", "Outline color", var146);
      Config var40 = this.register(var59);
      this.config10 = var40;
      Color var149 = new Color(255, 255, 255, 100);
      ColorConfig var60 = new ColorConfig("Side", "Fill color", var149);
      Config var42 = this.register(var60);
      this.config11 = var42;
      Color var152 = new Color(160, 0, 0, 100);
      ColorConfig var61 = new ColorConfig("BlockedLine", "Outline color of waiting for server response", var152, true, false);
      Config var44 = this.register(var61);
      this.config12 = var44;
      Color var155 = new Color(160, 0, 0, 100);
      ColorConfig var62 = new ColorConfig("BlockedSide", "Fill color of waiting for server response", var155, true, false);
      Config var46 = this.register(var62);
      this.config13 = var46;
      Boolean var158 = false;
      BooleanConfig var63 = new BooleanConfig("PostEffect", "", var158);
      Config var48 = this.register(var63);
      this.config14 = var48;
      Float var161 = 1.0F;
      Float var181 = 8.0F;
      Float var192 = 20.0F;
      NumberConfig var64 = new NumberConfig<>("BlurRadius", "", var161, var181, var192, () -> this.config14.getValue());
      Config var50 = this.register(var64);
      this.config15 = var50;
      placeEchoModule = this;
   }

   public static PlaceEcho getPlaceEchoModule1726() {
      return placeEchoModule;
   }

   public void setValue943(BlockPos var1) {
      if (this.isFlag84()) {
         Map var8 = MAP;
         Helper78 var4 = new Helper78(this, var1);
         Object var9 = var8.put(var1, var4);
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.helper6 != null) {
            if (!MAP.isEmpty()) {
               boolean var11 = MAP.values().removeIf(var1x -> {
                  Helper6 var5 = var1.helper6;
                  return var1x.method1727(var5);
               });
            }
         }
      }
   }

   static {
      ConcurrentHashMap var0 = new ConcurrentHashMap();
      MAP = var0;
   }
}
