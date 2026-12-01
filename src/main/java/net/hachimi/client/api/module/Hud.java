package net.hachimi.client.api.module;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.text.DecimalFormat;
import net.hachimi.client.api.Interface27;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LEFTMIDDLEEnum;
import net.hachimi.client.api.enums.TOPMIDDLEEnum;
import net.hachimi.client.impl.manager.RadiusManager;
import net.hachimi.client.impl.module.HUD;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.HudXHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public abstract class Hud extends Toggle implements Interface27 {
   protected static final DecimalFormat DECIMALFORMAT;
   public Config<Float> config1;
   public Config<Float> config2;
   public Config<LEFTMIDDLEEnum> config6;
   public Config<TOPMIDDLEEnum> config7;
   protected Config<String> config8;
   protected Config<Boolean> config9;
   public Config<Float> config10;
   public Config<Color> config11;
   protected Config<Boolean> config12;
   private final HudXHelper hudXHelper;

   public Hud(String var1, String var2) {
      this(var1, var2, COMBATMISCEnum.HUD, 0.01F, 0.01F);
   }

   protected Hud(String var1, String var2, COMBATMISCEnum var3, float var4, float var5) {
      super(var1, var2, var3);
      Float var96 = 0.0F;
      Float var117 = 100.0F;
      Float var128 = 9999.0F;
      NumberConfig var50 = new NumberConfig<>("X-Position", "", var96, var117, var128, () -> false);
      Config var30 = this.register(var50);
      this.config1 = var30;
      Float var99 = 0.0F;
      Float var119 = 100.0F;
      Float var130 = 9999.0F;
      NumberConfig var51 = new NumberConfig<>("Y-Position", "", var99, var119, var130, () -> false);
      Config var32 = this.register(var51);
      this.config2 = var32;
      LEFTMIDDLEEnum var101 = LEFTMIDDLEEnum.LEFT;
      LEFTMIDDLEEnum[] var120 = LEFTMIDDLEEnum.values();
      EnumConfig var52 = new EnumConfig<>("X-Anchor", "", var101, var120, () -> false);
      Config var34 = this.register(var52);
      this.config6 = var34;
      TOPMIDDLEEnum var103 = TOPMIDDLEEnum.TOP;
      TOPMIDDLEEnum[] var121 = TOPMIDDLEEnum.values();
      EnumConfig var53 = new EnumConfig<>("Y-Anchor", "", var103, var121, () -> false);
      Config var36 = this.register(var53);
      this.config7 = var36;
      StringConfig var54 = new StringConfig("SnapAt", "", "", () -> false);
      Config var38 = this.register(var54);
      this.config8 = var38;
      Boolean var108 = false;
      BooleanConfig var55 = new BooleanConfig("BackGround", "", var108);
      Config var40 = this.register(var55);
      this.config9 = var40;
      Float var111 = 0.0F;
      Float var124 = 4.0F;
      Float var134 = 10.0F;
      NumberConfig var56 = new NumberConfig<>("Round", "", var111, var124, var134, () -> this.config9.getValue());
      Config var42 = this.register(var56);
      this.config10 = var42;
      Color var113 = new Color(0, 0, 0, 100);
      ColorConfig var57 = new ColorConfig("BGColor", "", var113, true, false, () -> this.config9.getValue());
      Config var44 = this.register(var57);
      this.config11 = var44;
      Boolean var116 = true;
      BooleanConfig var58 = new BooleanConfig("PostEffect", "", var116, () -> this.config9.getValue());
      Config var46 = this.register(var58);
      this.config12 = var46;
      Config var48 = this.getConfig97();
      this.unregister(var48);
      HudXHelper var49 = new HudXHelper(var4, var5);
      this.hudXHelper = var49;
   }

   protected Hud(String var1, COMBATMISCEnum var2, float var3, float var4) {
      this(var1, "", var2, var3, var4);
   }

   public void setValue523(DrawContext var1) {
      float var9 = this.method137();
      float var10 = this.method363();
      float var11 = this.method366();
      float var12 = this.method429();
      float var3 = var9;
      float var4 = var10;
      float var5 = var11;
      float var6 = var12;
      Color var7 = Color.WHITE;
      method473(var1, var3, var4, var5, var6, var7);
      float var23 = var9;
      float var29 = var11 / 2.0F;
      float var24 = var23 + var29;
      float var30 = var10;
      float var40 = var12 / 2.0F;
      float var32 = var30 + var40 - 2.0F;
      float var42 = var9;
      float var52 = var11 / 2.0F;
      float var43 = var42 + var52;
      float var53 = var10;
      float var64 = var12 / 2.0F;
      float var55 = var53 + var64 + 2.0F;
      Color var66 = Color.WHITE;
      method902(var1, var24, var32, var43, var55, var66);
      float var25 = var9;
      float var34 = var11 / 2.0F;
      float var27 = var25 + var34 - 2.0F;
      float var36 = var10;
      float var46 = var12 / 2.0F;
      float var37 = var36 + var46;
      float var47 = var9;
      float var58 = var11 / 2.0F;
      float var49 = var47 + var58 + 2.0F;
      float var60 = var10;
      float var69 = var12 / 2.0F;
      float var61 = var60 + var69;
      Color var70 = Color.WHITE;
      method902(var1, var27, var37, var49, var61, var70);
   }

   public boolean method897(double var1, double var3) {
      double var15 = this.method137();
      double var18 = this.method363();
      double var21 = this.method366();
      double var24 = this.method429();
      return method898(var1, var3, var15, var18, var21, var24);
   }

   public static boolean method898(double var0, double var2, double var4, double var6, double var8, double var10) {
      boolean var28;
      if (var0 >= var4) {
         double var31 = var4 + var8;
         if (var0 <= var31 && var2 >= var6) {
            double var37 = var6 + var10;
            if (var2 <= var37) {
               var28 = true;
               return var28;
            }
         }

         var28 = false;
      } else {
         var28 = false;
      }

      return var28;
   }

   public abstract void execute59();

   public abstract void setValue869(DrawContext var1);

   public float method137() {
      if (!this.config8.getValue().isEmpty() && Managers.radiusManager != null) {
         RadiusManager var11 = Managers.radiusManager;
         String var65 = this.config8.getValue();
         Hud var5 = var11.method521(var65);
         if (var5 != null) {
            float var52;
            switch ((LEFTMIDDLEEnum)this.config6.getValue()) {
               case LEFT:
                  float var59 = var5.method137();
                  float var100 = this.method366();
                  var52 = var59 - var100;
                  break;
               case MIDDLE:
                  float var56 = var5.method137();
                  float var95 = var5.method366() / 2.0F;
                  float var57 = var56 + var95;
                  float var98 = this.method366() / 2.0F;
                  var52 = var57 - var98;
                  break;
               case RIGHT:
                  float var54 = var5.method137();
                  float var92 = var5.method366();
                  var52 = var54 + var92;
                  break;
               case LEFT_OFFSET:
                  float var62 = var5.method137();
                  float var105 = this.config1.getValue();
                  var52 = var62 + var105;
                  break;
               case RIGHT_OFFSET:
                  float var49 = var5.method137();
                  float var83 = var5.method366();
                  float var50 = var49 + var83;
                  float var85 = this.method366();
                  float var51 = var50 - var85;
                  float var90 = this.config1.getValue();
                  var52 = var51 - var90;
                  break;
               default:
                  Object var109 = null;
                  Object var110 = null;
                  MatchException var60 = new MatchException((String)var109, (Throwable)var110);
                  throw var60;
            }

            return var52;
         }

         MinecraftClient var111 = MINECRAFTCLIENT;
         Window var112 = var111.getWindow();
         if (var112 == null) {
            return this.config1.getValue();
         }
      } else {
         MinecraftClient var14 = MINECRAFTCLIENT;
         Window var15 = var14.getWindow();
         if (var15 == null) {
            return this.config1.getValue();
         }
      }

      float var36;
      switch ((LEFTMIDDLEEnum)this.config6.getValue()) {
         case LEFT:
            Hud var113 = this;
            Config var114 = var113.config1;
            Object var115 = var114.getValue();
            Float var116 = (Float)var115;
            var36 = var116;
            break;
         case MIDDLE:
            float var41 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0F;
            float var76 = this.method366() / 2.0F;
            float var42 = var41 - var76;
            float var81 = this.config1.getValue();
            var36 = var42 + var81;
            break;
         case RIGHT:
            float var34 = MINECRAFTCLIENT.getWindow().getScaledWidth();
            float var67 = this.method366();
            float var35 = var34 - var67;
            float var72 = this.config1.getValue();
            var36 = var35 + var72;
            break;
         case LEFT_OFFSET:
         case RIGHT_OFFSET:
            Hud var26 = this;
            Config var27 = var26.config1;
            Object var28 = var27.getValue();
            Float var29 = (Float)var28;
            var36 = var29;
            break;
         default:
            Object var3 = null;
            Object var4 = null;
            MatchException var30 = new MatchException((String)var3, (Throwable)var4);
            throw var30;
      }

      return var36;
   }

   public float method363() {
      label46: {
         if (!this.config8.getValue().isEmpty()) {
            if (Managers.radiusManager == null) {
               MinecraftClient var131 = MINECRAFTCLIENT;
               Window var132 = var131.getWindow();
               if (var132 == null) {
                  return this.config2.getValue();
               }
               break label46;
            }

            RadiusManager var11 = Managers.radiusManager;
            String var80 = this.config8.getValue();
            Hud var5 = var11.method521(var80);
            if (var5 != null) {
               float var28;
               switch ((TOPMIDDLEEnum)this.config7.getValue()) {
                  case TOP:
                     float var31 = var5.method363();
                     float var99 = this.method429();
                     var28 = var31 - var99;
                     break;
                  case MIDDLE:
                     float var20 = var5.method363();
                     float var83 = var5.method429() / 2.0F;
                     float var21 = var20 + var83;
                     float var86 = this.method429() / 2.0F;
                     var28 = var21 - var86;
                     break;
                  case BOTTOM:
                     float var27 = var5.method363();
                     float var97 = var5.method429();
                     var28 = var27 + var97;
                     break;
                  case TOP_OFFSET:
                     float var33 = var5.method363();
                     float var104 = this.config2.getValue();
                     var28 = var33 + var104;
                     break;
                  case BOTTOM_OFFSET:
                     float var23 = var5.method363();
                     float var88 = var5.method429();
                     float var24 = var23 + var88;
                     float var90 = this.method429();
                     float var25 = var24 - var90;
                     float var95 = this.config2.getValue();
                     var28 = var25 - var95;
                     break;
                  default:
                     Object var123 = null;
                     Object var4 = null;
                     MatchException var29 = new MatchException((String)var123, (Throwable)var4);
                     throw var29;
               }

               return var28;
            }
         }

         MinecraftClient var34 = MINECRAFTCLIENT;
         Window var35 = var34.getWindow();
         if (var35 == null) {
            return this.config2.getValue();
         }
      }

      float var51;
      switch ((TOPMIDDLEEnum)this.config7.getValue()) {
         case TOP:
         case TOP_OFFSET:
            Hud var133 = this;
            Config var134 = var133.config2;
            Object var135 = var134.getValue();
            Float var136 = (Float)var135;
            var51 = var136;
            break;
         case MIDDLE:
            float var56 = MINECRAFTCLIENT.getWindow().getScaledHeight() / 2.0F;
            float var108 = this.method429() / 2.0F;
            float var57 = var56 - var108;
            float var113 = this.config2.getValue();
            var51 = var57 + var113;
            break;
         case BOTTOM:
            double var66;
            if (this.config2.getValue() >= -14.0F) {
               if (HUD.getHUDModule472() != null) {
                  var66 = HUD.getHUDModule472().method138();
               } else {
                  var66 = 0.0;
               }
            } else {
               var66 = 0.0;
            }

            double var129 = var66;
            float var71 = MINECRAFTCLIENT.getWindow().getScaledHeight();
            float var116 = this.method429();
            float var72 = var71 - var116;
            float var121 = this.config2.getValue();
            double var74 = var72 + var121;
            double var126 = var129;
            var51 = (float)(var74 - var126);
            break;
         case BOTTOM_OFFSET:
            Hud var47 = this;
            Config var48 = var47.config2;
            Object var49 = var48.getValue();
            Float var50 = (Float)var49;
            var51 = var50;
            break;
         default:
            Object var124 = null;
            Object var128 = null;
            MatchException var46 = new MatchException((String)var124, (Throwable)var128);
            throw var46;
      }

      return var51;
   }

   public void method899(float var1, float var2, LEFTMIDDLEEnum var3, TOPMIDDLEEnum var4) {
      Config var7 = this.config1;
      Float var16 = var1;
      var7.setValue(var16);
      Config var9 = this.config2;
      Float var18 = var2;
      var9.setValue(var18);
      this.config6.setValue(var3);
      this.config7.setValue(var4);
      this.config8.setValue("");
   }

   public void method900(float var1, TOPMIDDLEEnum var2, String var3) {
      Config var6 = this.config2;
      Float var11 = var1;
      var6.setValue(var11);
      this.config7.setValue(var2);
      this.config8.setValue(var3);
   }

   public void method901(float var1, LEFTMIDDLEEnum var2, String var3) {
      Config var6 = this.config1;
      Float var11 = var1;
      var6.setValue(var11);
      this.config6.setValue(var2);
      this.config8.setValue(var3);
   }

   public String getString89() {
      return this.config8.getValue();
   }

   public boolean isFlag87() {
      return this.config12.getValue();
   }

   public boolean isFlag415() {
      return this.config9.getValue();
   }

   public float method366() {
      float var6;
      if (this.config9.getValue()) {
         var6 = 4.0F;
      } else {
         var6 = 0.0F;
      }

      return var6;
   }

   public float method429() {
      float var6;
      if (this.config9.getValue()) {
         var6 = 4.0F;
      } else {
         var6 = 0.0F;
      }

      return var6;
   }

   public void setValue871(DrawContext var1) {
      MatrixStack var9 = var1.getMatrices();
      float var10 = this.method137();
      float var11 = this.method363();
      float var12 = this.method366();
      float var13 = this.method429();
      float var17 = this.config10.getValue();
      Color var20 = this.config11.getValue();
      Helper12.method190(var9, var10, var11, var12, var13, var17, var20);
   }

   public static void method473(DrawContext var0, float var1, float var2, float var3, float var4, Color var5) {
      Matrix4f var11 = var0.getMatrices().peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var18 = Tessellator.getInstance();
      DrawMode var7 = DrawMode.DEBUG_LINE_STRIP;
      VertexFormat var8 = VertexFormats.POSITION_COLOR;
      BufferBuilder var12 = var18.begin(var7, var8);
      int var13 = var5.getRGB();
      BufferBuilder var22 = var12;
      Matrix4f var39 = var11;
      float var56 = var2 + var4;
      VertexConsumer var23 = var22.vertex(var39, var1, var56, 0.0F);
      int var40 = var13;
      VertexConsumer var24 = var23.color(var40);
      BufferBuilder var25 = var12;
      Matrix4f var41 = var11;
      float var51 = var1 + var3;
      float var59 = var2 + var4;
      VertexConsumer var26 = var25.vertex(var41, var51, var59, 0.0F);
      int var42 = var13;
      VertexConsumer var27 = var26.color(var42);
      BufferBuilder var28 = var12;
      Matrix4f var43 = var11;
      float var53 = var1 + var3;
      VertexConsumer var29 = var28.vertex(var43, var53, var2, 0.0F);
      int var44 = var13;
      VertexConsumer var30 = var29.color(var44);
      BufferBuilder var31 = var12;
      Matrix4f var45 = var11;
      VertexConsumer var32 = var31.vertex(var45, var1, var2, 0.0F);
      int var46 = var13;
      VertexConsumer var33 = var32.color(var46);
      BufferBuilder var34 = var12;
      Matrix4f var47 = var11;
      float var64 = var2 + var4;
      VertexConsumer var35 = var34.vertex(var47, var1, var64, 0.0F);
      int var48 = var13;
      VertexConsumer var36 = var35.color(var48);
      BufferRenderer.drawWithGlobalProgram(var12.end());
      RenderSystem.disableBlend();
   }

   public static void method902(DrawContext var0, float var1, float var2, float var3, float var4, Color var5) {
      Matrix4f var11 = var0.getMatrices().peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var18 = Tessellator.getInstance();
      DrawMode var7 = DrawMode.DEBUG_LINES;
      VertexFormat var8 = VertexFormats.POSITION_COLOR;
      BufferBuilder var12 = var18.begin(var7, var8);
      int var13 = var5.getRGB();
      BufferBuilder var22 = var12;
      Matrix4f var30 = var11;
      VertexConsumer var23 = var22.vertex(var30, var1, var2, 0.0F);
      int var31 = var13;
      VertexConsumer var24 = var23.color(var31);
      BufferBuilder var25 = var12;
      Matrix4f var32 = var11;
      VertexConsumer var26 = var25.vertex(var32, var3, var4, 0.0F);
      int var33 = var13;
      VertexConsumer var27 = var26.color(var33);
      BufferRenderer.drawWithGlobalProgram(var12.end());
      RenderSystem.disableBlend();
   }

   public void method903(DrawContext var1, String var2, float var3, float var4) {
      int var14;
      if (HUD.getHUDModule472() != null) {
         HUD var13 = HUD.getHUDModule472();
         double var16 = var4;
         var14 = var13.method802(var16);
      } else {
         var14 = -1;
      }

      int var11 = var14;
      float var18 = var4 + 1.0F;
      int var19 = var11;
      this.method195(var1, var2, var3, var18, var19);
   }

   public void method195(DrawContext var1, String var2, float var3, float var4, int var5) {
      float var11 = var4 + 1.0F;
      Helper12.method195(var1, var2, var3, var11, var5);
   }

   public LEFTMIDDLEEnum getLEFTMIDDLEEnum904() {
      return this.config6.getValue();
   }

   public TOPMIDDLEEnum getTOPMIDDLEEnum905() {
      return this.config7.getValue();
   }

   @Override
   public boolean isHidden() {
      return true;
   }

   @Override
   public HudXHelper getHudXHelper896() {
      return this.hudXHelper;
   }

   @Override
   public int method76() {
      return (int)this.method137();
   }

   @Override
   public int method77() {
      return (int)this.method363();
   }

   @Override
   public void method203(int var1, int var2) {
      Config var5 = this.config1;
      Float var15 = (float)var1;
      var5.setValue(var15);
      Config var7 = this.config2;
      Float var18 = (float)var2;
      var7.setValue(var18);
      Config var9 = this.config6;
      LEFTMIDDLEEnum var19 = LEFTMIDDLEEnum.LEFT;
      var9.setValue(var19);
      Config var11 = this.config7;
      TOPMIDDLEEnum var20 = TOPMIDDLEEnum.TOP;
      var11.setValue(var20);
      this.config8.setValue("");
   }

   @Override
   public int method396() {
      return (int)this.method366();
   }

   @Override
   public int method397() {
      return (int)this.method429();
   }

   @Override
   public JsonObject toJson() {
      JsonObject var3 = super.toJson();
      HudXHelper var6 = this.hudXHelper;
      JsonObject var2 = var3;
      var6.setValue915(var2);
      return var3;
   }

   @Override
   public Config<?> fromJson(JsonObject var1) {
      Config var4 = super.fromJson(var1);
      this.hudXHelper.setValue916(var1);
      return var4;
   }

   static {
      DecimalFormat var0 = new DecimalFormat("0.0");
      DECIMALFORMAT = var0;
   }
}
