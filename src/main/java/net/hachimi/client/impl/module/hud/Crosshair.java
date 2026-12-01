package net.hachimi.client.impl.module.hud;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.LEFTMIDDLEEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.TOPMIDDLEEnum;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.InGameHudRenderCrosshairEvent;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.world.GameMode;

public class Crosshair extends Hud {
   private final Animation animation1;
   Config<Float> config13;
   Config<Float> config14;
   Config<Integer> config15;
   Config<Boolean> config16;
   Config<Boolean> z;
   Config<Float> y;
   Config<Float> x;
   Config<Color> w;

   public Crosshair() {
      super("Crosshair", "Custom crosshairs");
      LINEARSINEINEnum var6 = LINEARSINEINEnum.LINEAR;
      Animation var29 = new Animation(false, 100.0F, var6);
      this.animation1 = var29;
      Float var107 = 0.0F;
      Float var136 = 1.0F;
      Float var152 = 2.5F;
      NumberConfig var54 = new NumberConfig<>("Length", "The crosshair length", var107, var136, var152);
      Config var31 = this.register(var54);
      this.config13 = var31;
      Float var111 = 0.1F;
      Float var139 = 0.5F;
      Float var154 = 2.0F;
      NumberConfig var55 = new NumberConfig<>("Thickness", "The crosshair thickness", var111, var139, var154);
      Config var33 = this.register(var55);
      this.config14 = var33;
      Integer var115 = 0;
      Integer var142 = 2;
      Integer var156 = 5;
      NumberConfig var56 = new NumberConfig<>("Gap", "The gap between the lines", var115, var142, var156);
      Config var35 = this.register(var56);
      this.config15 = var35;
      Boolean var119 = false;
      BooleanConfig var57 = new BooleanConfig("Dynamic", "Indicates when the player is moving", var119);
      Config var37 = this.register(var57);
      this.config16 = var37;
      Boolean var123 = true;
      BooleanConfig var58 = new BooleanConfig("Outline", "Outlines the crosshair", var123);
      Config var39 = this.register(var58);
      this.z = var39;
      Float var127 = 0.1F;
      Float var147 = 0.3F;
      Float var158 = 0.5F;
      NumberConfig var59 = new NumberConfig<>("OutlineThickness", "The width of the outline", var127, var147, var158, () -> this.z.getValue());
      Config var41 = this.register(var59);
      this.y = var41;
      Float var131 = 0.1F;
      Float var150 = 1.0F;
      Float var160 = 1.0F;
      NumberConfig var60 = new NumberConfig<>("Opacity", "The crosshair opacity", var131, var150, var160);
      Config var43 = this.register(var60);
      this.x = var43;
      Color var134 = Color.WHITE;
      ColorConfig var61 = new ColorConfig("Color", "The crosshair color", var134);
      Config var45 = this.register(var61);
      this.w = var45;
      Config var21 = this.config1;
      Float var47 = 0.0F;
      var21.setValue(var47);
      Config var23 = this.config2;
      Float var49 = 0.0F;
      var23.setValue(var49);
      Config var25 = this.config6;
      LEFTMIDDLEEnum var50 = LEFTMIDDLEEnum.MIDDLE;
      var25.setValue(var50);
      Config var27 = this.config7;
      TOPMIDDLEEnum var51 = TOPMIDDLEEnum.MIDDLE;
      var27.setValue(var51);
   }

   @EventListener
   public void onInGameHudRenderCrosshairEvent(InGameHudRenderCrosshairEvent var1) {
      var1.cancel();
   }

   @Override
   public float method366() {
      return 6.0F;
   }

   @Override
   public float method429() {
      return 6.0F;
   }

   @Override
   public void execute59() {
   }

   @Override
   public void setValue869(DrawContext var1) {
      if (MINECRAFTCLIENT.options.getPerspective().isFirstPerson()) {
         GameMode var31 = MINECRAFTCLIENT.interactionManager.getCurrentGameMode();
         GameMode var3 = GameMode.SPECTATOR;
         if (var31 != var3) {
            float var14 = this.method137() + 3.0F;
            float var15 = this.method363() + 3.0F;
            float var16 = this.config13.getValue() * 10.0F / 2.0F;
            float var17 = this.y.getValue();
            float var18 = var17 * 2.0F;
            float var19 = var17 * 3.0F;
            boolean var122;
            if (Helper106.isFlag86() || MINECRAFTCLIENT.player.isSneaking() || MINECRAFTCLIENT.player.isClimbing()) {
               var122 = true;
            } else if (!MINECRAFTCLIENT.player.isOnGround()) {
               var122 = true;
            } else {
               var122 = false;
            }

            boolean var20 = var122;
            double var21 = this.config15.getValue().intValue();
            if (this.config16.getValue()) {
               Animation var77 = this.animation1;
               boolean var129 = var20;
               var77.setValue2027(var129);
               double var78 = var21;
               double var243 = this.animation1.method2029();
               double var176 = 2.0 * var243;
               var21 = var78 + var176;
            }

            float var23 = this.config14.getValue();
            float var24 = this.x.getValue();
            if (this.z.getValue()) {
               int var98 = Color.BLACK.getRGB();
               float var130 = var24;
               int var25 = Helper116.method1983(var98, var130);
               MatrixStack var101 = var1.getMatrices();
               float var131 = var14;
               float var178 = var16;
               double var133 = var131 - var178;
               double var6 = var21;
               double var135 = var133 - var6;
               double var187 = var18;
               double var137 = var135 - var187;
               float var189 = var15;
               float var245 = var23;
               float var190 = var189 - var245;
               float var246 = var17;
               double var192 = var190 - var246;
               float var9 = var16;
               float var10 = var19;
               double var254 = var9 + var10;
               float var305 = var23 * 2.0F;
               float var336 = var18;
               double var307 = var305 + var336;
               int var13 = var25;
               Helper12.method181(var101, var137, var192, var254, var307, var13);
               MatrixStack var103 = var1.getMatrices();
               double var140 = var14;
               double var194 = var21;
               double var142 = var140 + var194;
               double var197 = var18;
               double var144 = var142 - var197;
               float var199 = var15;
               float var247 = var23;
               float var200 = var199 - var247;
               float var248 = var17;
               double var202 = var200 - var248;
               float var256 = var16;
               float var298 = var19;
               double var258 = var256 + var298;
               float var310 = var23 * 2.0F;
               float var338 = var18;
               double var312 = var310 + var338;
               int var343 = var25;
               Helper12.method181(var103, var144, var202, var258, var312, var343);
               MatrixStack var105 = var1.getMatrices();
               float var146 = var14;
               float var179 = var23;
               float var147 = var146 - var179;
               float var180 = var17;
               double var149 = var147 - var180;
               float var204 = var15;
               float var249 = var16;
               double var206 = var204 - var249;
               double var260 = var21;
               double var208 = var206 - var260;
               double var263 = var17;
               double var210 = var208 - var263;
               float var266 = var23 * 2.0F;
               float var300 = var18;
               double var268 = var266 + var300;
               float var314 = var16;
               float var339 = var19;
               double var316 = var314 + var339;
               int var344 = var25;
               Helper12.method181(var105, var149, var210, var268, var316, var344);
               MatrixStack var107 = var1.getMatrices();
               float var151 = var14;
               float var181 = var23;
               float var152 = var151 - var181;
               float var182 = var17;
               double var154 = var152 - var182;
               double var213 = var15;
               double var270 = var21;
               double var215 = var213 + var270;
               double var273 = var17;
               double var217 = var215 - var273;
               float var276 = var23 * 2.0F;
               float var302 = var18;
               double var278 = var276 + var302;
               float var318 = var16;
               float var340 = var19;
               double var320 = var318 + var340;
               int var345 = var25;
               Helper12.method181(var107, var154, var217, var278, var320, var345);
            }

            int var112 = this.w.getValue().getRGB();
            float var156 = var24;
            int var350 = Helper116.method1983(var112, var156);
            MatrixStack var115 = var1.getMatrices();
            float var157 = var14;
            float var183 = var16;
            double var159 = var157 - var183;
            double var219 = var21;
            double var161 = var159 - var219;
            float var221 = var15;
            float var250 = var23;
            double var223 = var221 - var250;
            double var281 = var16;
            double var324 = var23 * 2.0F;
            int var346 = var350;
            Helper12.method181(var115, var161, var223, var281, var324, var346);
            MatrixStack var117 = var1.getMatrices();
            double var164 = var14;
            double var225 = var21;
            double var166 = var164 + var225;
            float var227 = var15;
            float var251 = var23;
            double var229 = var227 - var251;
            double var284 = var16;
            double var328 = var23 * 2.0F;
            int var347 = var350;
            Helper12.method181(var117, var166, var229, var284, var328, var347);
            MatrixStack var119 = var1.getMatrices();
            float var168 = var14;
            float var184 = var23;
            double var170 = var168 - var184;
            float var231 = var15;
            float var252 = var16;
            double var233 = var231 - var252;
            double var286 = var21;
            double var235 = var233 - var286;
            double var290 = var23 * 2.0F;
            double var331 = var16;
            int var348 = var350;
            Helper12.method181(var119, var170, var235, var290, var331, var348);
            MatrixStack var121 = var1.getMatrices();
            float var172 = var14;
            float var185 = var23;
            double var174 = var172 - var185;
            double var238 = var15;
            double var292 = var21;
            double var240 = var238 + var292;
            double var296 = var23 * 2.0F;
            double var334 = var16;
            int var349 = var350;
            Helper12.method181(var121, var174, var240, var296, var334, var349);
         }
      }
   }
}
