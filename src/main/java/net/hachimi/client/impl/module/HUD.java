package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.CustomBooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.MOVEHIDEEnum;
import net.hachimi.client.api.enums.OFFGRADIENTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.ChatScreenFillEvent;
import net.hachimi.client.impl.event.InGameHudRenderHeldItemTooltipEvent;
import net.hachimi.client.impl.event.InGameHudRenderStatusEffectOverlayEvent;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenEvent;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.gui.screen.HUDScreen;
import net.hachimi.client.util.Helper116;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.util.math.MathHelper;

public class HUD extends Toggle {
   private static HUD hUDModule;
   private static HUDScreen hUDScreen;
   private final Animation animation1;
   private long longVal;
   Config<Boolean> config2;
   Config<MOVEHIDEEnum> config6;
   Config<MOVEHIDEEnum> config7;
   Config<Boolean> config8;
   Config<Integer> config9;
   Config<Integer> config10;
   Config<Float> config11;
   Config<OFFGRADIENTEnum> config12;
   Config<Color> config13;
   Config<Float> config14;
   Config<Integer> config15;
   Config<Integer> config16;
   Config<Float> config17;

   public HUD() {
      super("HUD", "Displays the HUD (heads up display) screen.", COMBATMISCEnum.CLIENT);
      LINEARSINEINEnum var6 = LINEARSINEINEnum.CUBIC_OUT;
      Animation var28 = new Animation(false, 200.0F, var6);
      this.animation1 = var28;
      Boolean var183 = false;
      CustomBooleanConfig var57 = new CustomBooleanConfig(this, "Editor", "Open hud editor screen", var183, () -> true);
      Config var30 = this.register(var57);
      this.config2 = var30;
      MOVEHIDEEnum var140 = MOVEHIDEEnum.HIDE;
      MOVEHIDEEnum[] var185 = MOVEHIDEEnum.values();
      EnumConfig var58 = new EnumConfig<>("PotionHud", "Renders the Minecraft potion Hud", var140, var185);
      Config var32 = this.register(var58);
      this.config6 = var32;
      MOVEHIDEEnum var143 = MOVEHIDEEnum.HIDE;
      MOVEHIDEEnum[] var187 = MOVEHIDEEnum.values();
      EnumConfig var59 = new EnumConfig<>("ItemName", "Renders the Minecraft item name display", var143, var187);
      Config var34 = this.register(var59);
      this.config7 = var34;
      Boolean var147 = false;
      BooleanConfig var60 = new BooleanConfig("DynamicY", "Display above hotbar", var147, () -> {
         Object var4 = this.config7.getValue();
         MOVEHIDEEnum var2 = MOVEHIDEEnum.MOVE;
         boolean var6x;
         if (var4 == var2) {
            var6x = true;
         } else {
            var6x = false;
         }

         return var6x;
      });
      Config var36 = this.register(var60);
      this.config8 = var36;
      Integer var151 = -200;
      Integer var193 = 0;
      Integer var217 = 200;
      NumberConfig var61 = new NumberConfig<>("XOffset", "Item name display offset", var151, var193, var217, () -> {
         Object var4 = this.config7.getValue();
         MOVEHIDEEnum var2 = MOVEHIDEEnum.MOVE;
         boolean var6x;
         if (var4 == var2) {
            var6x = true;
         } else {
            var6x = false;
         }

         return var6x;
      });
      Config var38 = this.register(var61);
      this.config9 = var38;
      Integer var155 = -200;
      Integer var196 = 0;
      Integer var219 = 200;
      NumberConfig var62 = new NumberConfig<>("YOffset", "Item name display offset", var155, var196, var219, () -> {
         Object var4 = this.config7.getValue();
         MOVEHIDEEnum var2 = MOVEHIDEEnum.MOVE;
         boolean var6x;
         if (var4 == var2) {
            var6x = true;
         } else {
            var6x = false;
         }

         return var6x;
      });
      Config var40 = this.register(var62);
      this.config10 = var40;
      Float var158 = 1.0F;
      Float var198 = 8.0F;
      Float var221 = 20.0F;
      NumberConfig var63 = new NumberConfig<>("BlurRadius", "", var158, var198, var221);
      Config var42 = this.register(var63);
      this.config11 = var42;
      OFFGRADIENTEnum var161 = OFFGRADIENTEnum.OFF;
      OFFGRADIENTEnum[] var200 = OFFGRADIENTEnum.values();
      EnumConfig var64 = new EnumConfig<>("Rainbow", "The rendering mode for rainbow", var161, var200);
      Config var44 = this.register(var64);
      this.config12 = var44;
      Color var164 = Color.WHITE;
      ColorConfig var65 = new ColorConfig("GradientColor", "Secondary color for gradient rainbow", var164, false, false, () -> {
         Object var4 = this.config12.getValue();
         OFFGRADIENTEnum var2 = OFFGRADIENTEnum.GRADIENT;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var46 = this.register(var65);
      this.config13 = var46;
      Float var168 = 0.1F;
      Float var205 = 50.0F;
      Float var224 = 100.0F;
      NumberConfig var66 = new NumberConfig<>("Speed", "The speed for the rainbow color cycling", var168, var205, var224, () -> {
         Object var4 = this.config12.getValue();
         OFFGRADIENTEnum var2 = OFFGRADIENTEnum.OFF;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var48 = this.register(var66);
      this.config14 = var48;
      Integer var172 = 0;
      Integer var208 = 35;
      Integer var226 = 100;
      NumberConfig var67 = new NumberConfig<>("Saturation", "The saturation of rainbow colors", var172, var208, var226, () -> {
         Object var4 = this.config12.getValue();
         OFFGRADIENTEnum var2 = OFFGRADIENTEnum.OFF;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config12.getValue();
            OFFGRADIENTEnum var10 = OFFGRADIENTEnum.GRADIENT;
            if (var7 != var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var50 = this.register(var67);
      this.config15 = var50;
      Integer var176 = 0;
      Integer var211 = 100;
      Integer var228 = 100;
      NumberConfig var68 = new NumberConfig<>("Brightness", "The brightness of rainbow colors", var176, var211, var228, () -> {
         Object var4 = this.config12.getValue();
         OFFGRADIENTEnum var2 = OFFGRADIENTEnum.OFF;
         if (var4 != var2) {
            Object var7 = this.config12.getValue();
            OFFGRADIENTEnum var10 = OFFGRADIENTEnum.GRADIENT;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var52 = this.register(var68);
      this.config16 = var52;
      Float var180 = 0.1F;
      Float var214 = 10.0F;
      Float var230 = 40.0F;
      NumberConfig var69 = new NumberConfig<>("Difference", "The difference offset for rainbow colors", var180, var214, var230, () -> {
         Object var4 = this.config12.getValue();
         OFFGRADIENTEnum var2 = OFFGRADIENTEnum.OFF;
         boolean var6x;
         if (var4 != var2) {
            var6x = true;
         } else {
            var6x = false;
         }

         return var6x;
      });
      Config var54 = this.register(var69);
      this.config17 = var54;
      hUDModule = this;
      this.execute52();
   }

   public static HUD getHUDModule472() {
      return hUDModule;
   }

   public float method137() {
      return this.config11.getValue();
   }

   public void execute59() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            ClickGuiScreen.MOUSE_LEFT_CLICK = false;
            ClickGuiScreen.MOUSE_LEFT_HOLD = false;
            ClickGuiScreen.MOUSE_RIGHT_CLICK = false;
            ClickGuiScreen.MOUSE_RIGHT_HOLD = false;
            if (hUDScreen == null) {
               HUDScreen var11 = new HUDScreen(this);
               hUDScreen = var11;
            }

            MinecraftClient var12 = MINECRAFTCLIENT;
            HUDScreen var14 = hUDScreen;
            var12.setScreen(var14);
         } else {
            HUD var13 = this;
            var13.execute53();
         }
      } else {
         HUD var15 = this;
         var15.execute53();
      }
   }

   public double method138() {
      double var7 = this.animation1.method2029();
      return 14.0 * var7;
   }

   @EventListener
   public void onChatScreenFillEvent(ChatScreenFillEvent var1) {
      var1.cancel();
      float var8 = (float)this.animation1.method2029();
      var1.setValue358(var8);
   }

   @EventListener
   public void onMinecraftClient2SetScreenEvent(MinecraftClient2SetScreenEvent var1) {
      if (var1.getScreen353() == null) {
         if (this.animation1.isFlag2028()) {
            this.animation1.setValue2027(false);
            return;
         }

         MinecraftClient2SetScreenEvent var10 = var1;
         Screen var11 = var10.getScreen353();
         boolean var12 = var11 instanceof ChatScreen;
         if (!var12) {
            return;
         }
      } else {
         MinecraftClient2SetScreenEvent var13 = var1;
         Screen var14 = var13.getScreen353();
         boolean var15 = var14 instanceof ChatScreen;
         if (!var15) {
            return;
         }
      }

      this.animation1.setValue2027(true);
   }

   @EventListener
   public void onInGameHudRenderStatusEffectOverlayEvent(InGameHudRenderStatusEffectOverlayEvent var1) {
      Object var5 = this.config6.getValue();
      MOVEHIDEEnum var3 = MOVEHIDEEnum.HIDE;
      if (var5 == var3) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameHudRenderHeldItemTooltipEvent(InGameHudRenderHeldItemTooltipEvent var1) {
      Object var12 = this.config7.getValue();
      MOVEHIDEEnum var3 = MOVEHIDEEnum.KEEP;
      if (var12 != var3) {
         var1.cancel();
      }

      Object var16 = this.config7.getValue();
      MOVEHIDEEnum var57 = MOVEHIDEEnum.MOVE;
      if (var16 == var57) {
         Window var5 = MINECRAFTCLIENT.getWindow();
         int var6 = var5.getScaledWidth() / 2;
         TextRenderer var7 = MINECRAFTCLIENT.textRenderer;
         String var56;
         if (var1.getText391() != null) {
            var56 = var1.getText391().getString();
         } else {
            var56 = "";
         }

         String var8 = var56;
         int var26 = var6;
         int var61;
         if (var8.isEmpty()) {
            var61 = 90;
         } else {
            TextRenderer var78 = var7;
            String var4 = var8;
            var61 = var78.getWidth(var4) / 2;
         }

         int var27 = var26 - var61;
         int var66 = this.config9.getValue();
         int var9 = var27 + var66;
         int var32 = var5.getScaledHeight() - 9 - 59;
         int var73 = this.config10.getValue();
         int var10 = var32 - var73;
         if (this.config8.getValue()) {
            if (!MINECRAFTCLIENT.player.getInventory().armor.isEmpty()) {
               if (MINECRAFTCLIENT.player.getAbsorptionAmount() > 0.0F) {
                  var10 += -9;
               }

               var10 += -9;
            } else if (MINECRAFTCLIENT.player.getAbsorptionAmount() > 0.0F) {
               var10 += -9;
            }
         }

         int var75 = var9;
         var1.setValue83(var75);
         int var76 = var10;
         var1.setValue199(var76);
      }
   }

   public int method802(double var1) {
      return switch ((OFFGRADIENTEnum)this.config12.getValue()) {
         case OFF -> Settings.getSettingsModule836().getInteger841();
         case GRADIENT -> this.method804(var1);
         case HUE -> {
            HUD var30 = this;
            double var32 = var1;
            yield var30.method807(var32);
         }
         case STATIC -> {
            HUD var29 = this;
            double var31 = 1.0;
            yield var29.method807(var31);
         }
         case ASTOLFO -> this.method806(var1);
         case GAY -> this.method805(var1);
         case GRADIENT_HUE -> {
            HUD var18 = this;
            double var27 = var1;
            yield var18.method807(var27);
         }
         case STATIC_HUE -> {
            HUD var13 = this;
            double var23 = 1.0;
            yield var13.method807(var23);
         }
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var10 = new MatchException((String)var4, (Throwable)var5);
            throw var10;
         }
      };
   }

   public int method803(long var1) {
      double var7 = var1;
      return this.method802(var7);
   }

   public int method76() {
      return this.method802(0.0);
   }

   private int method804(double var1) {
      double var14 = System.currentTimeMillis();
      double var56 = this.config14.getValue().floatValue();
      double var16 = var14 * var56;
      double var60 = var1 * 500.0;
      double var10 = var16 + var60;
      float var12 = this.config17.getValue();
      double var25 = var10;
      float var74 = var12 / 100.0F;
      double var64 = 30000.0F / var74;
      double var29 = var25 % var64;
      float var76 = var12 / 16.6667F;
      double var68 = 30000.0F / var76;
      float var13 = (float)(var29 / var68) % 2.0F;
      if (var13 < 0.0F) {
         var13 += 2.0F;
      }

      float var48 = Math.abs(var13 - 1.0F);
      float var41 = MathHelper.clamp(1.0F - var48, 0.0F, 1.0F);
      Color var51 = Settings.getSettingsModule836().getColor368();
      Color var73 = Settings.getSettingsModule836().getColor838();
      return Helper116.method1981(var41, var51, var73).getRGB();
   }

   private int method805(double var1) {
      double var16 = System.currentTimeMillis();
      double var67 = this.config14.getValue().floatValue();
      double var18 = var16 * var67;
      double var71 = var1 * 500.0;
      double var10 = var18 + var71;
      float var12 = this.config17.getValue();
      double var27 = var10;
      float var83 = var12 / 200.0F;
      double var75 = 30000.0F / var83;
      double var31 = var27 % var75;
      float var85 = var12 / 40.0F;
      double var79 = 30000.0F / var85;
      float var13 = (float)(var31 / var79) % 1.0F;
      if (var13 > 0.5F) {
         float var59 = var13 - 0.5F;
         var13 = 0.5F - var59;
      }

      float var14 = this.config15.getValue().intValue() / 100.0F;
      float var15 = this.config16.getValue().intValue() / 100.0F;
      float var55 = var13;
      float var62 = var14;
      float var82 = var15;
      return Color.HSBtoRGB(var55, var62, var82);
   }

   private int method806(double var1) {
      double var16 = System.currentTimeMillis();
      double var70 = this.config14.getValue().floatValue();
      double var18 = var16 * var70;
      double var74 = var1 * 500.0;
      double var10 = var18 + var74;
      float var12 = this.config17.getValue();
      double var27 = var10;
      float var86 = var12 / 200.0F;
      double var78 = 30000.0F / var86;
      double var31 = var27 % var78;
      float var88 = var12 / 40.0F;
      double var82 = 30000.0F / var88;
      float var13 = (float)(var31 / var82) % 1.0F;
      if (var13 > 0.5F) {
         float var61 = var13 - 0.5F;
         var13 = 0.5F - var61;
      }

      float var93 = var13 + 0.5F;
      float var14 = this.config15.getValue().intValue() / 100.0F;
      float var15 = this.config16.getValue().intValue() / 100.0F;
      float var57 = var93;
      float var65 = var14;
      float var85 = var15;
      return Color.HSBtoRGB(var57, var65, var85);
   }

   private int method807(double var1) {
      double var16 = System.currentTimeMillis();
      double var58 = this.config14.getValue().floatValue();
      double var18 = var16 * var58;
      double var62 = var1 * 500.0;
      double var10 = var18 + var62;
      float var12 = this.config17.getValue();
      double var27 = var10;
      float var73 = var12 / 100.0F;
      double var66 = 30000.0F / var73;
      double var31 = var27 % var66;
      float var75 = var12 / 20.0F;
      double var70 = 30000.0F / var75;
      float var13 = (float)(var31 / var70);
      float var14 = this.config15.getValue().intValue() / 100.0F;
      float var15 = this.config16.getValue().intValue() / 100.0F;
      float var50 = var13;
      float var53 = var14;
      float var72 = var15;
      return Color.HSBtoRGB(var50, var53, var72);
   }

   public long method808() {
      long var4 = this.longVal;
      long var6 = var4 + 1L;
      this.longVal = var6;
      return var4;
   }

   public void execute60() {
      this.longVal = 0L;
   }

   public float method363() {
      return (float)this.animation1.method2029();
   }

   public int method77() {
      return this.config9.getValue();
   }

   public int method396() {
      return this.config10.getValue();
   }

   public boolean isFlag87() {
      return this.config8.getValue();
   }

   public int method809(String var1, StatusEffect var2) {
      return switch (var1.replace("minecraft:", "")) {
         case "speed" -> 8171462;
         case "slowness" -> 5926017;
         case "haste" -> 14270531;
         case "mining_fatigue" -> 4866583;
         case "strength" -> 9643043;
         case "instant_health" -> 16262179;
         case "instant_damage" -> 4393481;
         case "jump_boost" -> 2293580;
         case "nausea" -> 5578058;
         case "regeneration" -> 13458603;
         case "resistance" -> 10044730;
         case "fire_resistance" -> 14981690;
         case "water_breathing" -> 3035801;
         case "invisibility" -> 8356754;
         case "blindness" -> 2039587;
         case "night_vision" -> 2039713;
         case "hunger" -> 5797459;
         case "weakness" -> 4738376;
         case "poison" -> 5149489;
         case "wither" -> 3484199;
         case "health_boost" -> 16284963;
         case "absorption" -> 2445989;
         case "saturation" -> 16262179;
         case "glowing" -> 9740385;
         case "levitation" -> 13565951;
         case "luck" -> 3381504;
         case "unluck" -> 12624973;
         default -> var2.getColor();
      };
   }
}
