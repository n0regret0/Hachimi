package net.hachimi.client.impl.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface5;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.impl.manager.ShaderTargetManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper30;
import net.hachimi.client.util.Helper31;
import net.hachimi.client.util.Helper32;
import net.hachimi.client.util.Helper34;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.resource.language.LanguageManager;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class HachimiScreen extends Screen {
   public static final int INTVAL = -1;
   private static final Identifier[] ARRAY;
   private static final int[][] ARRAY1;
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/gui/button_main_normal.png");
   private static final Identifier IDENTIFIER2 = Identifier.of("hachimiclient", "textures/gui/button_main_hovered.png");
   private static final Identifier IDENTIFIER3 = Identifier.of("hachimiclient", "textures/gui/icon_language_normal.png");
   private static final Identifier IDENTIFIER4 = Identifier.of("hachimiclient", "textures/gui/icon_language_hovered.png");
   private static final Identifier IDENTIFIER5 = Identifier.of("hachimiclient", "textures/gui/icon_accessibility_normal.png");
   private static final Identifier IDENTIFIER6 = Identifier.of("hachimiclient", "textures/gui/icon_accessibility_hovered.png");
   private static final Identifier IDENTIFIER7 = Identifier.of("hachimiclient", "textures/gui/icon_switch_menu.png");
   private static final long LONGVAL = System.currentTimeMillis();
   private double doubleVal = 0.0;
   private double doubleVal8 = 0.0;
   private double doubleVal9 = 0.5;
   private double doubleVal10 = 0.5;
   private static final float FLOATVAL = 0.8F;
   private float floatVal = 0.0F;
   private long longVal = 0L;
   private boolean flag = false;
   private final List<Helper30> list;
   private final Helper34 helper34;
   private static final String a = "Error in hash";

   public HachimiScreen() {
      super(Text.literal("Hachimi"));
      ArrayList var28 = new ArrayList();
      this.list = var28;
      Helper34 var29 = new Helper34();
      this.helper34 = var29;
   }

   @Override
   protected void init() {
      this.list.clear();
      this.floatVal = 0.0F;
      this.flag = false;
      long var14 = System.currentTimeMillis();
      this.longVal = var14;
      this.helper34.execute514();
      if (Helper32.isFlag491()) {
         this.execute474();
      } else {
         this.execute475();
         this.execute477();
      }
   }

   private void execute474() {
      Builder var10 = ButtonWidget.builder(Text.translatable("menu.hachimi.return_to_custom"), var1 -> {
         Helper32.setValue492(false);
         MinecraftClient var6 = this.client;
         TitleScreen var3 = new TitleScreen(true);
         var6.setScreen(var3);
      });
      int var18 = this.width / 2 - 100;
      int var23 = this.height - 65;
      ButtonWidget var12 = var10.dimensions(var18, var23, 200, 20).build();
      Element var7 = this.addDrawableChild(var12);
   }

   private void execute475() {
      byte var10 = 80;
      byte var11 = 20;
      byte var12 = 24;
      byte var13 = 10;
      short var14 = 150;
      byte var15 = 115;
      List var22 = this.list;
      Helper30 var39 = this.method476(10, 150, 80, 20, "menu.singleplayer", var1 -> {
         MinecraftClient var5 = this.client;
         SelectWorldScreen var3 = new SelectWorldScreen(this);
         var5.setScreen(var3);
      });
      boolean var23 = var22.add(var39);
      List var25 = this.list;
      Helper30 var41 = this.method476(10, 174, 80, 20, "menu.multiplayer", var1 -> {
         MinecraftClient var5 = this.client;
         MultiplayerScreen var3 = new MultiplayerScreen(this);
         var5.setScreen(var3);
      });
      boolean var26 = var25.add(var41);
      List var28 = this.list;
      Helper30 var43 = this.method476(10, 198, 80, 20, "menu.account_manager", var1 -> {
         MinecraftClient var5 = this.client;
         AccountSelectorScreen var3 = new AccountSelectorScreen(this);
         var5.setScreen(var3);
      });
      boolean var29 = var28.add(var43);
      List var31 = this.list;
      Helper30 var45 = this.method476(10, 222, 80, 20, "menu.options", var1 -> {
         MinecraftClient var6 = this.client;
         GameOptions var8 = this.client.options;
         OptionsScreen var3 = new OptionsScreen(this, var8);
         var6.setScreen(var3);
      });
      boolean var32 = var31.add(var45);
      List var34 = this.list;
      Helper30 var47 = this.method476(10, 246, 80, 20, "menu.quit", var1 -> this.client.scheduleStop());
      boolean var35 = var34.add(var47);
      List var37 = this.list;
      Helper30 var49 = this.method476(10, 270, 115, 20, "menu.hachimi.change_background", var0 -> Helper32.setValue494(ARRAY.length + 1));
      boolean var38 = var37.add(var49);
   }

   private Helper30 method476(int var1, int var2, int var3, int var4, String var5, PressAction var6) {
      Identifier var12 = IDENTIFIER;
      Identifier var13 = IDENTIFIER2;
      MutableText var16 = Text.translatable(var5);
      return new Helper30(var1, var2, var3, var4, var12, var13, var16, var6);
   }

   private void execute477() {
      byte var12 = 20;
      byte var13 = 10;
      byte var14 = 40;
      byte var15 = 5;
      int var16 = this.height - 40 - 20;
      int var17 = this.width - 20 - 10;
      int var18 = var17 - 20 - 5;
      int var19 = var18 - 20 - 5;
      int var3 = var19;
      int var4 = var16;
      Identifier var7 = IDENTIFIER3;
      Identifier var8 = IDENTIFIER4;
      MutableText var66 = Text.translatable("menu.language");
      Helper31 var50 = new Helper31(var3, var4, 20, 20, var7, var8, var66, var1 -> {
         MinecraftClient var7x = this.client;
         GameOptions var9 = this.client.options;
         LanguageManager var11 = this.client.getLanguageManager();
         LanguageOptionsScreen var3x = new LanguageOptionsScreen(this, var9, var11);
         var7x.setScreen(var3x);
      });
      Element var38 = this.addDrawableChild(var50);
      int var53 = var18;
      int var55 = var16;
      Identifier var61 = IDENTIFIER5;
      Identifier var63 = IDENTIFIER6;
      MutableText var69 = Text.translatable("menu.accessibility");
      Helper31 var51 = new Helper31(var53, var55, 20, 20, var61, var63, var69, var1 -> {
         MinecraftClient var6 = this.client;
         GameOptions var8x = this.client.options;
         AccessibilityOptionsScreen var3x = new AccessibilityOptionsScreen(this, var8x);
         var6.setScreen(var3x);
      });
      Element var40 = this.addDrawableChild(var51);
      int var54 = var17;
      int var56 = var16;
      Identifier var62 = IDENTIFIER7;
      Identifier var64 = IDENTIFIER7;
      MutableText var72 = Text.translatable("menu.hachimi.switch_to_vanilla");
      Helper31 var52 = new Helper31(var54, var56, 20, 20, var62, var64, var72, var1 -> {
         Helper32.setValue492(true);
         MinecraftClient var6 = this.client;
         TitleScreen var3x = new TitleScreen(true);
         var6.setScreen(var3x);
      });
      Element var42 = this.addDrawableChild(var52);
   }

   @Override
   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      double var39 = var2;
      this.doubleVal = var39;
      double var42 = var3;
      this.doubleVal8 = var42;
      this.method486(var2, var3);
      if (Helper32.method493() == -1) {
         this.setValue478(var1);
      } else {
         this.method480(var1, var2, var3);
         Helper34 var36 = this.helper34;
         int var54 = this.width;
         int var61 = this.height;
         var36.method511(var54, var61, var4);
         this.helper34.setValue513(var1);
      }

      if (Helper32.isFlag491()) {
         super.render(var1, var2, var3, var4);
         this.setValue481(var1);
      } else {
         super.render(var1, var2, var3, var4);
         this.execute484();
         this.execute485();
         Iterator var11 = this.list.iterator();

         while (var11.hasNext()) {
            ((Helper30)var11.next()).render(var1, var2, var3, var4);
         }

         this.setValue481(var1);
      }
   }

   private void setValue478(DrawContext var1) {
      ShaderTargetManager var9 = Managers.shaderTargetManager;
      if (var9 == null) {
         this.setValue479(var1);
      } else {
         var9.execute51();
         Interface6 var10 = var9.interface68;
         if (var10 != null) {
            if (var10.getPostEffectProcessor259() == null) {
               HachimiScreen var107 = this;
               DrawContext var108 = var1;
               var107.setValue479(var108);
            } else {
               long var21 = System.currentTimeMillis();
               long var4 = LONGVAL;
               float var11 = (float)(var21 - var4) / 1000.0F;

               try {
                  Interface6 var27 = var10;
                  float var65 = var11;
                  var27.method263("time", var65);
                  Interface6 var28 = var10;
                  float var71 = this.client.getFramebuffer().textureWidth;
                  float var88 = this.client.getFramebuffer().textureHeight;
                  var28.method264("resolution", var71, var88);
                  Interface6 var29 = var10;
                  float var76 = (float)this.doubleVal9;
                  double var102 = this.doubleVal10;
                  float var94 = (float)(1.0 - var102);
                  var29.method264("mouse", var76, var94);
               } catch (Exception var106) {
               }

               Interface6 var31 = var10;
               float var54 = this.client.getRenderTickCounter().getLastFrameDuration();
               var31.setValue260(var54);
               RenderSystem.enableBlend();
               RenderSystem.defaultBlendFunc();
               RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
               Interface5 var105 = var10.method261("swap");
               if (var105 != null && var105.getFramebuffer241() != null) {
                  Framebuffer var13 = var105.getFramebuffer241();
                  Interface5 var40 = var105;
                  int var59 = var13.textureWidth;
                  int var80 = var13.textureHeight;
                  var40.method244(var59, var80, false);
               }

               RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
               int var100 = this.width;
               int var101 = this.height;
               var1.fill(0, 0, var100, var101, 1426063360);
            }
         } else {
            HachimiScreen var43 = this;
            DrawContext var62 = var1;
            var43.setValue479(var62);
         }
      }
   }

   private void setValue479(DrawContext var1) {
      int var8 = this.width;
      int var9 = this.height;
      var1.fill(0, 0, var8, var9, -16250872);
   }

   private void method480(DrawContext var1, int var2, int var3) {
      int var4 = Helper32.method493();
      int var68 = ARRAY.length;
      int var16 = Math.floorMod(var4, var68);
      int[][] var28 = ARRAY1;
      int var69 = var16;
      int var17 = var28[var69][0];
      int[][] var31 = ARRAY1;
      int var71 = var16;
      int var18 = var31[var71][1];
      int var21 = (int)(this.width * 1.1F);
      int var22 = (int)(this.height * 1.1F);
      float var47 = var2;
      float var78 = this.width / 2.0F;
      float var23 = (var47 - var78) / 60.0F;
      float var51 = var3;
      float var83 = this.height / 2.0F;
      float var24 = (var51 - var83) / 60.0F;
      int var55 = this.width;
      int var85 = var21;
      int var57 = (var55 - var85) / 2;
      int var88 = (int)var23;
      int var25 = var57 + var88;
      int var60 = this.height;
      int var89 = var22;
      int var62 = (var60 - var89) / 2;
      int var92 = (int)var24;
      int var26 = var62 + var92;
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      Identifier[] var94 = ARRAY;
      int var100 = var16;
      Identifier var95 = var94[var100];
      int var101 = var25;
      int var104 = var26;
      int var8 = var21;
      int var9 = var22;
      int var12 = var17;
      int var13 = var18;
      int var14 = var17;
      int var15 = var18;
      var1.drawTexture(var95, var101, var104, var8, var9, 0.0F, 0.0F, var12, var13, var14, var15);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      int var107 = this.width;
      int var109 = this.height;
      var1.fill(0, 0, var107, var109, 1426063360);
   }

   private void setValue481(DrawContext var1) {
      int var13 = this.height;
      int var18 = 10 * 2;
      int var11 = var13 - var18;
      int var30 = var11;
      int[] var34 = new int[]{-10567169, -13065985, -9741313};
      this.method482(var1, "Hachimi", 0, var30, var34);
      TextRenderer var22 = this.client.textRenderer;
      int var33 = var11 + 10;
      int var17 = var1.drawText(var22, "Version 1.4.5", 0, var33, -5592406, false);
   }

   private void method482(DrawContext var1, String var2, int var3, int var4, int[] var5) {
      int var13 = var3;
      int var14 = 0;

      while (true) {
         int var21 = var14;
         int var42 = var2.length();
         if (var21 >= var42) {
            return;
         }

         float var41;
         if (var2.length() == 1) {
            var41 = 0.0F;
         } else {
            float var40 = var14;
            float var67 = var2.length() - 1;
            var41 = var40 / var67;
         }

         float var15 = var41;
         float var24 = var15;
         float var47 = var5.length - 1;
         int var16 = (int)(var24 * var47);
         float var27 = var15;
         float var51 = var5.length - 1;
         float var28 = var27 * var51;
         float var53 = var16;
         float var17 = var28 - var53;
         int var69 = var16;
         int var77 = var5.length - 1;
         int var70 = Math.min(var69, var77);
         int var55 = var5[var70];
         int var79 = var16 + 1;
         int var86 = var5.length - 1;
         int var80 = Math.min(var79, var86);
         int var72 = var5[var80];
         float var81 = var17;
         int var18 = this.method483(var55, var72, var81);
         int var56 = var14;
         String var19 = String.valueOf(var2.charAt(var56));
         TextRenderer var59 = this.client.textRenderer;
         String var73 = var19;
         int var82 = var13;
         int var88 = var18;
         int var36 = var1.drawText(var59, var73, var82, var4, var88, false);
         int var37 = var13;
         TextRenderer var62 = this.client.textRenderer;
         String var74 = var19;
         int var63 = var62.getWidth(var74);
         var13 = var37 + var63;
         var14++;
      }
   }

   private int method483(int var1, int var2, float var3) {
      int var8 = var1 >> 16 & 0xFF;
      int var9 = var1 >> 8 & 0xFF;
      int var10 = var1 & 0xFF;
      int var11 = var2 >> 16 & 0xFF;
      int var12 = var2 >> 8 & 0xFF;
      int var13 = var2 & 0xFF;
      float var43 = var8;
      int var6 = var11;
      int var7 = var8;
      float var58 = (var6 - var7) * var3;
      int var46 = (int)(var43 + var58) << 16;
      int var30 = 0xFF000000 | var46;
      float var48 = var9;
      int var60 = var12;
      int var70 = var9;
      float var63 = (var60 - var70) * var3;
      int var51 = (int)(var48 + var63) << 8;
      int var31 = var30 | var51;
      float var53 = var10;
      int var65 = var13;
      int var72 = var10;
      float var68 = (var65 - var72) * var3;
      int var55 = (int)(var53 + var68);
      return var31 | var55;
   }

   private void execute484() {
      long var7 = System.currentTimeMillis();
      if (!this.flag) {
         long var30 = var7;
         this.longVal = var30;
         this.flag = true;
      } else {
         long var12 = var7;
         long var33 = this.longVal;
         float var9 = (float)(var12 - var33) / 1000.0F;
         long var25 = var7;
         this.longVal = var25;
         if (this.floatVal < 1.0F) {
            float var36 = this.floatVal;
            float var38 = var9 / 0.8F;
            float var37 = var36 + var38;
            float var29 = Math.min(1.0F, var37);
            this.floatVal = var29;
         }
      }
   }

   private void execute485() {
      int var5 = 0;

      while (true) {
         int var10 = var5;
         int var31 = this.list.size();
         if (var10 >= var31) {
            return;
         }

         List var12 = this.list;
         int var32 = var5;
         Helper30 var6 = (Helper30)var12.get(var32);
         float var7 = var5 * 0.1F;
         float var35 = Math.min(var7, 0.9F);
         float var8 = 1.0F - var35;
         float var45 = this.floatVal;
         float var4 = var7;
         float var46 = var45 - var4;
         float var37 = Math.max(0.0F, var46);
         float var47 = var8;
         float var38 = var37 / var47;
         float var9 = Math.min(1.0F, var38);
         Helper30 var22 = var6;
         float var48 = var9;
         float var40 = this.method488(var48);
         var22.setValue489(var40);
         if (var9 > 0.05F) {
            List var26 = this.children();
            Helper30 var42 = var6;
            if (!var26.contains(var42)) {
               Helper30 var43 = var6;
               Element var29 = this.addDrawableChild(var43);
            }
         }

         var5++;
      }
   }

   private void method486(int var1, int var2) {
      if (var1 == 0) {
         if (var2 != 0) {
            int var82 = var1;
            double var83 = var82;
            HachimiScreen var76 = this;
            int var102 = var76.width;
            double var103 = var102;
            double var84 = var83 / var103;
            double var79 = var84;
            int var85 = var2;
            double var86 = var85;
            HachimiScreen var104 = this;
            int var105 = var104.height;
            double var106 = var105;
            double var87 = var86 / var106;
            double var80 = var87;
            double var88 = 0.01;
            double var81 = var88;
            HachimiScreen var89 = this;
            HachimiScreen var75 = this;
            double var93 = var75.doubleVal9;
            double var77 = var79;
            double var78 = var81;
            double var94 = method487(var93, var77, var78);
            var89.doubleVal9 = var94;
            HachimiScreen var90 = this;
            HachimiScreen var95 = this;
            double var96 = var95.doubleVal10;
            double var107 = var80;
            double var112 = var81;
            double var97 = method487(var96, var107, var112);
            var90.doubleVal10 = var97;
            HachimiScreen var91 = this;
            double var98 = 0.0;
            double var108 = 1.0;
            HachimiScreen var113 = this;
            double var114 = var113.doubleVal9;
            double var109 = Math.min(var108, var114);
            double var99 = Math.max(var98, var109);
            var91.doubleVal9 = var99;
            HachimiScreen var92 = this;
            double var100 = 0.0;
            double var110 = 1.0;
            HachimiScreen var115 = this;
            double var116 = var115.doubleVal10;
            double var111 = Math.min(var110, var116);
            double var101 = Math.max(var100, var111);
            var92.doubleVal10 = var101;
         }
      } else {
         int var17 = var1;
         double var18 = var17;
         HachimiScreen var5 = this;
         int var50 = var5.width;
         double var51 = var50;
         double var20 = var18 / var51;
         double var10 = var20;
         int var22 = var2;
         double var23 = var22;
         HachimiScreen var53 = this;
         int var54 = var53.height;
         double var55 = var54;
         double var25 = var23 / var55;
         double var12 = var25;
         double var27 = 0.01;
         double var14 = var27;
         HachimiScreen var29 = this;
         HachimiScreen var4 = this;
         double var33 = var4.doubleVal9;
         double var6 = var10;
         double var8 = var14;
         double var35 = method487(var33, var6, var8);
         var29.doubleVal9 = var35;
         HachimiScreen var30 = this;
         HachimiScreen var37 = this;
         double var38 = var37.doubleVal10;
         double var57 = var12;
         double var67 = var14;
         double var40 = method487(var38, var57, var67);
         var30.doubleVal10 = var40;
         HachimiScreen var31 = this;
         double var42 = 0.0;
         double var59 = 1.0;
         HachimiScreen var69 = this;
         double var70 = var69.doubleVal9;
         double var61 = Math.min(var59, var70);
         double var44 = Math.max(var42, var61);
         var31.doubleVal9 = var44;
         HachimiScreen var32 = this;
         double var46 = 0.0;
         double var63 = 1.0;
         HachimiScreen var72 = this;
         double var73 = var72.doubleVal10;
         double var65 = Math.min(var63, var73);
         double var48 = Math.max(var46, var65);
         var32.doubleVal10 = var48;
      }
   }

   private static double method487(double var0, double var2, double var4) {
      if (var4 >= 1.0) {
         return var2;
      }

      if (var4 == 0.0) {
         return var0;
      }

      double var30 = (var2 - var0) * var4;
      return var0 + var30;
   }

   private float method488(float var1) {
      double var14 = Math.pow(1.0F - var1, 3.0);
      return (float)(1.0 - var14);
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }

   static {
      Identifier[] var7 = new Identifier[5];
      Identifier var78 = Identifier.of("hachimiclient", "textures/background.png");
      var7[0] = var78;
      Identifier var81 = Identifier.of("hachimiclient", "textures/gui/bg1.png");
      var7[1] = var81;
      Identifier var84 = Identifier.of("hachimiclient", "textures/gui/bg2.png");
      var7[2] = var84;
      Identifier var87 = Identifier.of("hachimiclient", "textures/gui/bg3.png");
      var7[3] = var87;
      Identifier var90 = Identifier.of("hachimiclient", "textures/gui/bg4.png");
      var7[4] = var90;
      ARRAY = var7;
      int[][] var9 = new int[5][];
      int[] var92 = new int[]{1920, 1200};
      var9[0] = var92;
      int[] var94 = new int[]{2714, 1527};
      var9[1] = var94;
      int[] var96 = new int[]{2560, 1440};
      var9[2] = var96;
      int[] var98 = new int[]{3840, 2040};
      var9[3] = var98;
      int[] var100 = new int[]{2777, 1659};
      var9[4] = var100;
      ARRAY1 = var9;
   }
}
