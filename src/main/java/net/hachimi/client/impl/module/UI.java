package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AstolfoMioEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DEFAULTGRADIENTEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.NormalFlatEnum;
import net.hachimi.client.api.enums.NormalHorizontalEnum;
import net.hachimi.client.api.enums.OFFGRADIENTEnum2;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.UShaderTimeHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public class UI extends Toggle {
   public static int intVal = 5;
   public static float floatVal = 3.5F;
   public static ClickGuiScreen clickGuiScreen;
   public static float floatVal1 = 1.0F;
   public static UI uIModule;
   public static final Color COLOR;
   public static final Color COLOR2;
   private Animation animation3;
   public final Config<AstolfoMioEnum> config6;
   public final Config<Boolean> config7;
   public final Config<Float> config8;
   public final Config<Integer> config9;
   public final Config<Integer> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> config15;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<Color> x;
   public final Config<Color> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<NormalHorizontalEnum> r;
   public final Config<NormalFlatEnum> q;
   public final Config<Color> p;
   public final Config<Color> o;
   public final Config<Color> n;
   public final Config<OFFGRADIENTEnum2> m;
   public final Config<Float> l;
   public final Config<Integer> k;
   public final Config<Integer> j;
   public final Config<Float> i;
   public final Config<Boolean> h;
   public final Config<DEFAULTGRADIENTEnum> g;
   public final Config<Float> f;
   public final Config<Float> e;
   public final Config<Color> d;
   public final Config<Integer> c;
   public final Config<Float> b;
   public final Config<Integer> a;
   public final Config<Float> config16;

   public UI() {
      super("UI", "Opens the clickgui screen", COMBATMISCEnum.CLIENT, 344);
      LINEARSINEINEnum var6 = LINEARSINEINEnum.BACK_OUT;
      Animation var53 = new Animation(false, 300.0F, var6);
      this.animation3 = var53;
      AstolfoMioEnum var375 = AstolfoMioEnum.Astolfo;
      AstolfoMioEnum[] var499 = AstolfoMioEnum.values();
      EnumConfig var121 = new EnumConfig<>("Style", "Theme", var375, var499);
      Config var55 = this.register(var121);
      this.config6 = var55;
      Boolean var379 = false;
      BooleanConfig var122 = new BooleanConfig("Blur", "Adds a blur background to the panels", var379);
      Config var57 = this.register(var122);
      this.config7 = var57;
      Float var383 = 0.5F;
      Float var503 = 1.0F;
      Float var573 = 2.0F;
      NumberConfig var123 = new NumberConfig<>("Scale", "UI Scale", var383, var503, var573);
      Config var59 = this.register(var123);
      this.config8 = var59;
      Integer var387 = 0;
      Integer var506 = 4;
      Integer var575 = 6;
      NumberConfig var124 = new NumberConfig<>("ButtonHeight", "The button height", var387, var506, var575);
      Config var61 = this.register(var124);
      this.config9 = var61;
      Integer var391 = 5;
      Integer var509 = 30;
      Integer var577 = 100;
      NumberConfig var125 = new NumberConfig<>("ScrollSpeed", "The speed of GUI scrolling", var391, var509, var577);
      Config var63 = this.register(var125);
      this.config10 = var63;
      Boolean var395 = true;
      BooleanConfig var126 = new BooleanConfig("Sounds", "Click sounds", var395);
      Config var65 = this.register(var126);
      this.config11 = var65;
      Boolean var399 = true;
      BooleanConfig var127 = new BooleanConfig("Descriptions", "Shows feature descriptions", var399);
      Config var67 = this.register(var127);
      this.config12 = var67;
      Boolean var403 = true;
      BooleanConfig var128 = new BooleanConfig("Tips", "Shows tips", var403);
      Config var69 = this.register(var128);
      this.config13 = var69;
      Boolean var407 = false;
      BooleanConfig var129 = new BooleanConfig("LowerCase", "All text to lowercase", var407);
      Config var71 = this.register(var129);
      this.config14 = var71;
      Boolean var411 = false;
      BooleanConfig var130 = new BooleanConfig("Gear", "Draw the gear", var411);
      Config var73 = this.register(var130);
      this.config15 = var73;
      Boolean var415 = false;
      BooleanConfig var131 = new BooleanConfig("GrayText", "Gray text for disabled module", var415);
      Config var75 = this.register(var131);
      this.z = var75;
      Boolean var419 = false;
      BooleanConfig var132 = new BooleanConfig("LightTheme", "Black text", var419, () -> false);
      Config var77 = this.register(var132);
      this.y = var77;
      Color var422 = new Color(37, 37, 37);
      ColorConfig var133 = new ColorConfig("BackGround", "The background color", var422, true, false, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var79 = this.register(var133);
      this.x = var79;
      Color var425 = new Color(26, 26, 26);
      ColorConfig var134 = new ColorConfig("Frame", "The frame color", var425, true, false, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var81 = this.register(var134);
      this.w = var81;
      Boolean var429 = false;
      BooleanConfig var135 = new BooleanConfig("Outline", "Draw frame outline", var429, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var83 = this.register(var135);
      this.v = var83;
      Boolean var433 = false;
      BooleanConfig var136 = new BooleanConfig("Icon", "Draw module category icon", var433, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var85 = this.register(var136);
      this.u = var85;
      Boolean var437 = false;
      BooleanConfig var137 = new BooleanConfig("Interval", "Add interval", var437, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var87 = this.register(var137);
      this.t = var87;
      Boolean var441 = true;
      BooleanConfig var138 = new BooleanConfig("ModuleButton", "Draw module button", var441, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var89 = this.register(var138);
      this.s = var89;
      NormalHorizontalEnum var444 = NormalHorizontalEnum.Normal;
      NormalHorizontalEnum[] var535 = NormalHorizontalEnum.values();
      EnumConfig var139 = new EnumConfig<>("FadeButton", "Gradient", var444, var535, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var11;
         if (var4 == var2) {
            if (this.s.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var91 = this.register(var139);
      this.r = var91;
      NormalFlatEnum var447 = NormalFlatEnum.Normal;
      NormalFlatEnum[] var537 = NormalFlatEnum.values();
      EnumConfig var140 = new EnumConfig<>("FrameStyle", "Style", var447, var537, () -> {
         Object var4 = this.config6.getValue();
         AstolfoMioEnum var2 = AstolfoMioEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var93 = this.register(var140);
      this.q = var93;
      Color var450 = new Color(0, 0, 0, 50);
      ColorConfig var141 = new ColorConfig("TintStart", "Tint 1", var450, true, false);
      Config var95 = this.register(var141);
      this.p = var95;
      Color var453 = new Color(0, 0, 0, 100);
      ColorConfig var142 = new ColorConfig("TintMid", "Tint 2", var453, true, false);
      Config var97 = this.register(var142);
      this.o = var97;
      Color var456 = new Color(0, 0, 0, 255);
      ColorConfig var143 = new ColorConfig("TintEnd", "Tint 3", var456, true, true);
      Config var99 = this.register(var143);
      this.n = var99;
      OFFGRADIENTEnum2 var459 = OFFGRADIENTEnum2.OFF;
      OFFGRADIENTEnum2[] var545 = OFFGRADIENTEnum2.values();
      EnumConfig var144 = new EnumConfig<>("Rainbow", "The rendering mode for rainbow", var459, var545);
      Config var101 = this.register(var144);
      this.m = var101;
      Float var463 = 0.1F;
      Float var548 = 50.0F;
      Float var593 = 100.0F;
      NumberConfig var145 = new NumberConfig<>("Speed", "The speed for the rainbow color cycling", var463, var548, var593, () -> {
         Object var4 = this.m.getValue();
         OFFGRADIENTEnum2 var2 = OFFGRADIENTEnum2.OFF;
         boolean var6x;
         if (var4 != var2) {
            var6x = true;
         } else {
            var6x = false;
         }

         return var6x;
      });
      Config var103 = this.register(var145);
      this.l = var103;
      Integer var467 = 0;
      Integer var551 = 35;
      Integer var595 = 100;
      NumberConfig var146 = new NumberConfig<>("Saturation", "The saturation of rainbow colors", var467, var551, var595, () -> {
         Object var4 = this.m.getValue();
         OFFGRADIENTEnum2 var2 = OFFGRADIENTEnum2.OFF;
         if (var4 != var2) {
            Object var7 = this.m.getValue();
            OFFGRADIENTEnum2 var10 = OFFGRADIENTEnum2.GRADIENT;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var105 = this.register(var146);
      this.k = var105;
      Integer var471 = 0;
      Integer var554 = 100;
      Integer var597 = 100;
      NumberConfig var147 = new NumberConfig<>("Brightness", "The brightness of rainbow colors", var471, var554, var597, () -> {
         Object var4 = this.m.getValue();
         OFFGRADIENTEnum2 var2 = OFFGRADIENTEnum2.OFF;
         if (var4 != var2) {
            Object var7 = this.m.getValue();
            OFFGRADIENTEnum2 var10 = OFFGRADIENTEnum2.GRADIENT;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var107 = this.register(var147);
      this.j = var107;
      Float var475 = 0.1F;
      Float var557 = 5.0F;
      Float var599 = 40.0F;
      NumberConfig var148 = new NumberConfig<>("Difference", "The difference offset for rainbow colors", var475, var557, var599, () -> {
         Object var4 = this.m.getValue();
         OFFGRADIENTEnum2 var2 = OFFGRADIENTEnum2.OFF;
         boolean var6x;
         if (var4 != var2) {
            var6x = true;
         } else {
            var6x = false;
         }

         return var6x;
      });
      Config var109 = this.register(var148);
      this.i = var109;
      Boolean var343 = false;
      BooleanConfig var110 = new BooleanConfig("Shaders", "Fills the ClickGUI background with an animated shader", var343);
      this.h = var110;
      DEFAULTGRADIENTEnum var346 = DEFAULTGRADIENTEnum.DEFAULT;
      DEFAULTGRADIENTEnum[] var478 = DEFAULTGRADIENTEnum.values();
      EnumConfig var111 = new EnumConfig<>("ShaderMode", "Shader style for GUI background", var346, var478, () -> false);
      this.g = var111;
      Float var350 = 0.0F;
      Float var481 = 1.0F;
      Float var560 = 1.0F;
      NumberConfig var112 = new NumberConfig<>("ShaderAlpha", "Opacity of the shader fill", var350, var481, var560, () -> false);
      this.f = var112;
      Float var354 = 0.1F;
      Float var484 = 5.0F;
      Float var562 = 10.0F;
      NumberConfig var113 = new NumberConfig<>("GradientFactor", "Separation between gradient layers", var354, var484, var562, () -> false);
      this.e = var113;
      Color var357 = new Color(255, 255, 255, 255);
      ColorConfig var114 = new ColorConfig("GradientColor", "Color for the gradient", var357, true, false, () -> false);
      this.d = var114;
      Integer var361 = 1;
      Integer var489 = 10;
      Integer var566 = 10;
      NumberConfig var115 = new NumberConfig<>("FlowLayers", "Number of overlapping flow layers", var361, var489, var566, () -> false);
      this.c = var115;
      Float var365 = 0.1F;
      Float var492 = 0.6F;
      Float var568 = 1.0F;
      NumberConfig var116 = new NumberConfig<>("FlowFactor", "Strength of the flow distortion", var365, var492, var568, () -> false);
      this.b = var116;
      Integer var369 = 1;
      Integer var495 = 5;
      Integer var570 = 10;
      NumberConfig var117 = new NumberConfig<>("LiquidLayers", "Number of overlapping liquid layers", var369, var495, var570, () -> false);
      this.a = var117;
      Float var373 = 1.0F;
      Float var498 = 5.0F;
      Float var572 = 10.0F;
      NumberConfig var118 = new NumberConfig<>("LiquidFactor", "Intensity of the liquid distortion", var373, var498, var572, () -> false);
      this.config16 = var118;
      uIModule = this;
      UShaderTimeHelper.execute2002();
   }

   public static UI getUIModule845() {
      return uIModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            floatVal1 = this.config8.getValue();
            intVal = this.config9.getValue() + 1;
            float var43 = this.config9.getValue().intValue() / 2.0F;
            floatVal = 1.5F + var43;
            LINEARSINEINEnum var6 = LINEARSINEINEnum.BACK_OUT;
            Animation var44 = new Animation(false, 300.0F, var6);
            this.animation3 = var44;
            this.animation3.setValue2027(true);
            this.animation3.execute2036();
            ClickGuiScreen.MOUSE_LEFT_CLICK = false;
            ClickGuiScreen.MOUSE_LEFT_HOLD = false;
            ClickGuiScreen.MOUSE_RIGHT_CLICK = false;
            ClickGuiScreen.MOUSE_RIGHT_HOLD = false;
            if (clickGuiScreen == null) {
               ClickGuiScreen var33 = new ClickGuiScreen(this);
               clickGuiScreen = var33;
               Hachimi.CONFIG.execute60();
            }

            MinecraftClient var35 = MINECRAFTCLIENT;
            ClickGuiScreen var46 = clickGuiScreen;
            var35.setScreen(var46);
         } else {
            UI var36 = this;
            var36.execute53();
         }
      } else {
         UI var47 = this;
         var47.execute53();
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (!(MINECRAFTCLIENT.currentScreen instanceof ClickGuiScreen)) {
         this.execute53();
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (clickGuiScreen != null) {
            Hachimi.CONFIG.execute59();
         }

         MINECRAFTCLIENT.execute(() -> {
            if (MINECRAFTCLIENT.currentScreen instanceof ClickGuiScreen && MINECRAFTCLIENT.player != null) {
               MINECRAFTCLIENT.player.closeScreen();
            }
         });
      }

      this.animation3.setValue2027(false);
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var5 == var3) {
         Config var7 = var1.getConfig97();
         Config var26 = this.config8;
         if (var7 == var26) {
            floatVal1 = this.config8.getValue();
         }
      }

      StageEvent.EventStage var14 = var1.getStage();
      StageEvent.EventStage var27 = StageEvent.EventStage.POST;
      if (var14 == var27) {
         Config var16 = var1.getConfig97();
         Config var29 = this.config9;
         if (var16 == var29) {
            intVal = this.config9.getValue() + 1;
            float var37 = this.config9.getValue().intValue() / 2.0F;
            floatVal = 1.5F + var37;
         }
      }
   }

   public static Color getColor368() {
      return uIModule.p.getValue();
   }

   public static Color getColor838() {
      return uIModule.o.getValue();
   }

   public static Color getColor846() {
      return uIModule.n.getValue();
   }

   public static Color getColor847() {
      return getAstolfoMioEnum848().getColor867();
   }

   public static AstolfoMioEnum getAstolfoMioEnum848() {
      return uIModule.config6.getValue();
   }

   public static boolean isFlag87() {
      AstolfoMioEnum var0 = getAstolfoMioEnum848();
      AstolfoMioEnum var1 = AstolfoMioEnum.Custom;
      boolean var7;
      if (var0 == var1 && uIModule.y.getValue()) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   public int method76() {
      Settings var1 = Settings.getSettingsModule836();
      float var8 = this.method363();
      int var7 = (int)(100.0F * var8);
      return var1.method840(var7).getRGB();
   }

   public int method626(int var1) {
      Settings var2 = Settings.getSettingsModule836();
      float var7 = var1;
      float var10 = this.method363();
      int var9 = (int)(var7 * var10);
      return var2.method840(var9).getRGB();
   }

   public int method849(float var1) {
      Settings var2 = Settings.getSettingsModule836();
      float var7 = 100.0F * var1;
      float var11 = this.method363();
      int var9 = (int)(var7 * var11);
      return var2.method840(var9).getRGB();
   }

   public int method850(int var1, float var2) {
      Settings var3 = Settings.getSettingsModule836();
      float var9 = var1 * var2;
      float var13 = this.method363();
      int var11 = (int)(var9 * var13);
      return var3.method840(var11).getRGB();
   }

   public int method77() {
      return intVal;
   }

   public float method137() {
      return floatVal;
   }

   public int method851(int var1) {
      float var5 = this.method363();
      if (var5 == 1.0F) {
         return var1;
      }

      float var6 = var1 >> 24 & 0xFF;
      float var32 = Math.clamp(var5, 0.0F, 1.0F);
      float var24 = var6;
      float var30 = var32;
      int var26 = (int)(var24 * var30);
      int var18 = Math.max(0, var26) << 24;
      int var29 = var1 & 16777215;
      return var18 | var29;
   }

   public int method802(double var1) {
      return switch ((OFFGRADIENTEnum2)this.m.getValue()) {
         case OFF -> Settings.getSettingsModule836().getInteger841();
         case GRADIENT -> this.method804(var1);
         case HUE -> this.method807(var1);
         case STATIC -> this.method807(1.0);
         case ASTOLFO -> this.method806(var1);
         case GAY -> this.method805(var1);
         default -> {
            Object var6 = null;
            Object var7 = null;
            MatchException var18 = new MatchException((String)var6, (Throwable)var7);
            throw var18;
         }
      };
   }

   public int method852(double var1, boolean var3, boolean var4) {
      int var9 = this.method802(var1);
      if (var3) {
         UI var12 = this;
         int var18 = var9;
         short var22;
         if (var4) {
            var22 = 200;
         } else {
            var22 = 160;
         }

         int var19 = Helper116.method1984(var18, var22);
         return var12.method851(var19);
      } else if (var4) {
         int var21 = Helper116.method1984(var9, 60);
         return this.method851(var21);
      } else {
         return 0;
      }
   }

   private int method804(double var1) {
      float var15 = (float)System.currentTimeMillis();
      float var44 = this.l.getValue();
      double var17 = var15 * var44;
      double var54 = var1 * 500.0;
      double var21 = var17 + var54;
      float var72 = this.i.getValue() / 100.0F;
      double var58 = 30000.0F / var72;
      double var25 = var21 % var58;
      float var78 = this.i.getValue() / 16.6667F;
      double var62 = 30000.0F / var78;
      float var13 = (float)(var25 / var62) % 2.0F;
      if (var13 < 0.0F) {
         var13 += 2.0F;
      }

      float var50 = Math.abs(var13 - 1.0F);
      float var38 = MathHelper.clamp(1.0F - var50, 0.0F, 1.0F);
      Color var53 = Settings.getSettingsModule836().getColor368();
      Color var67 = Settings.getSettingsModule836().getColor838();
      return Helper116.method1981(var38, var53, var67).getRGB();
   }

   private int method805(double var1) {
      float var16 = (float)System.currentTimeMillis();
      float var55 = this.l.getValue();
      double var18 = var16 * var55;
      double var63 = var1 * 500.0;
      double var22 = var18 + var63;
      float var79 = this.i.getValue() / 200.0F;
      double var67 = 30000.0F / var79;
      double var26 = var22 % var67;
      float var85 = this.i.getValue() / 40.0F;
      double var71 = 30000.0F / var85;
      float var13 = (float)(var26 / var71) % 1.0F;
      if (var13 > 0.5F) {
         float var59 = var13 - 0.5F;
         var13 = 0.5F - var59;
      }

      float var14 = this.k.getValue().intValue() / 100.0F;
      float var15 = this.j.getValue().intValue() / 100.0F;
      float var50 = var13;
      float var62 = var14;
      float var74 = var15;
      return Color.HSBtoRGB(var50, var62, var74);
   }

   private int method806(double var1) {
      float var16 = (float)System.currentTimeMillis();
      float var57 = this.l.getValue();
      double var18 = var16 * var57;
      double var66 = var1 * 500.0;
      double var22 = var18 + var66;
      float var82 = this.i.getValue() / 200.0F;
      double var70 = 30000.0F / var82;
      double var26 = var22 % var70;
      float var88 = this.i.getValue() / 40.0F;
      double var74 = 30000.0F / var88;
      float var13 = (float)(var26 / var74) % 1.0F;
      if (var13 > 0.5F) {
         float var61 = var13 - 0.5F;
         var13 = 0.5F - var61;
      }

      float var93 = var13 + 0.5F;
      float var14 = this.k.getValue().intValue() / 100.0F;
      float var15 = this.j.getValue().intValue() / 100.0F;
      float var52 = var93;
      float var65 = var14;
      float var77 = var15;
      return Color.HSBtoRGB(var52, var65, var77);
   }

   private int method807(double var1) {
      float var16 = (float)System.currentTimeMillis();
      float var50 = this.l.getValue();
      double var18 = var16 * var50;
      double var54 = var1 * 500.0;
      double var22 = var18 + var54;
      float var69 = this.i.getValue() / 100.0F;
      double var58 = 30000.0F / var69;
      double var26 = var22 % var58;
      float var75 = this.i.getValue() / 20.0F;
      double var62 = 30000.0F / var75;
      float var13 = (float)(var26 / var62);
      float var14 = this.k.getValue().intValue() / 100.0F;
      float var15 = this.j.getValue().intValue() / 100.0F;
      float var45 = var13;
      float var53 = var14;
      float var64 = var15;
      return Color.HSBtoRGB(var45, var53, var64);
   }

   public static String method387(String var0) {
      String var5;
      if (uIModule != null) {
         if (uIModule.isFlag767()) {
            var5 = var0.toLowerCase();
         } else {
            var5 = var0;
         }
      } else {
         var5 = var0;
      }

      return var5;
   }

   public boolean isFlag415() {
      return this.config7.getValue();
   }

   public boolean isFlag764() {
      return this.config11.getValue();
   }

   public boolean isFlag765() {
      return this.config12.getValue();
   }

   public boolean getBoolean814() {
      return this.config13.getValue();
   }

   public boolean isFlag767() {
      return this.config14.getValue();
   }

   public boolean isFlag768() {
      return this.config15.getValue();
   }

   public boolean isFlag769() {
      return this.z.getValue();
   }

   public int method396() {
      return this.config9.getValue();
   }

   public int method397() {
      return getAstolfoMioEnum848().getColor866().getRGB();
   }

   public int method398() {
      return getAstolfoMioEnum848().getColor867().getRGB();
   }

   public float method363() {
      return (float)this.animation3.method2029();
   }

   public float method366() {
      return (float)this.animation3.method2029();
   }

   public int method853() {
      return this.config10.getValue();
   }

   public boolean isFlag770() {
      return this.h.getValue();
   }

   public DEFAULTGRADIENTEnum getDEFAULTGRADIENTEnum854() {
      return this.g.getValue();
   }

   public float method429() {
      return this.f.getValue();
   }

   public float method687() {
      return this.e.getValue() * 16.0F;
   }

   public Color getColor855() {
      return this.d.getValue();
   }

   public float method856() {
      return this.c.getValue().floatValue();
   }

   public float method857() {
      return this.b.getValue();
   }

   public float method858() {
      return this.a.getValue().floatValue();
   }

   public float method859() {
      return this.config16.getValue();
   }

   public ClickGuiScreen getClickGuiScreen860() {
      return clickGuiScreen;
   }

   static {
      Color var6 = new Color(37, 37, 37);
      COLOR = var6;
      Color var7 = new Color(26, 26, 26);
      COLOR2 = var7;
   }
}
