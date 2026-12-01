package net.hachimi.client.api.config.setting;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.impl.module.Settings;

public class ColorConfig extends Config<Color> {
   private final boolean allowAlpha;
   private boolean global;

   public ColorConfig(String var1, String var2, Color var3, boolean var4, boolean var5) {
      super(var1, var2, var3);
      this.allowAlpha = var4;
      this.setGlobal(var5);
   }

   public ColorConfig(String var1, String var2, Color var3) {
      this(var1, var2, var3, true, true);
   }

   public ColorConfig(String var1, String var2, Color var3, boolean var4, boolean var5, Supplier<Boolean> var6) {
      super(var1, var2, var3, var6);
      this.allowAlpha = var4;
      this.setGlobal(var5);
   }

   public ColorConfig(String var1, String var2, Color var3, boolean var4, Supplier<Boolean> var5) {
      this(var1, var2, var3, var4, true, var5);
   }

   public ColorConfig(String var1, String var2, Color var3, Supplier<Boolean> var4) {
      this(var1, var2, var3, true, var4);
   }

   public ColorConfig(String var1, String var2, Integer var3, boolean var4) {
      this(var1, var2, new Color(var3, (var3 & 0xFF000000) != -16777216), var4, true);
   }

   public ColorConfig(String var1, String var2, Integer var3) {
      this(var1, var2, var3, false);
   }

   public Color getValue() {
      Color var11;
      int var15;
      int var18;
      int var21;
      int var26;
      label20: {
         label19: {
            if (Settings.getSettingsModule836() != null) {
               if (this.global) {
                  Settings var9 = Settings.getSettingsModule836();
                  int var12 = this.getAlpha();
                  return var9.method840(var12);
               }

               ColorConfig var3 = this;
               Object var13 = var3.value;
               Color var14 = (Color)var13;
               var15 = var14.getRed();
               ColorConfig var4 = this;
               Object var16 = var4.value;
               Color var17 = (Color)var16;
               var18 = var17.getGreen();
               ColorConfig var5 = this;
               Object var19 = var5.value;
               Color var20 = (Color)var19;
               var21 = var20.getBlue();
               ColorConfig var6 = this;
               boolean var22 = var6.allowAlpha;
               if (var22) {
                  break label19;
               }
            } else {
               ColorConfig var27 = this;
               Object var31 = var27.value;
               Color var32 = (Color)var31;
               var15 = var32.getRed();
               ColorConfig var28 = this;
               Object var33 = var28.value;
               Color var34 = (Color)var33;
               var18 = var34.getGreen();
               ColorConfig var29 = this;
               Object var35 = var29.value;
               Color var36 = (Color)var35;
               var21 = var36.getBlue();
               ColorConfig var30 = this;
               boolean var37 = var30.allowAlpha;
               if (var37) {
                  break label19;
               }
            }

            var26 = 255;
            break label20;
         }

         var26 = this.value.getAlpha();
      }

      var11 = new Color(var15, var18, var21, var26);
      return var11;
   }

   public Color getValue(int var1) {
      if (Settings.getSettingsModule836() != null) {
         if (this.global) {
            return Settings.getSettingsModule836().method840(var1);
         }

         ColorConfig var22 = this;
         Object var26 = var22.value;
         Color var27 = (Color)var26;
         int var28 = var27.getRed();
         ColorConfig var23 = this;
         Object var29 = var23.value;
         Color var30 = (Color)var29;
         int var31 = var30.getGreen();
         ColorConfig var24 = this;
         Object var32 = var24.value;
         Color var33 = (Color)var32;
         int var34 = var33.getBlue();
         int var25 = var1;
         return new Color(var28, var31, var34, var25);
      } else {
         ColorConfig var4 = this;
         Object var13 = var4.value;
         Color var14 = (Color)var13;
         int var15 = var14.getRed();
         ColorConfig var5 = this;
         Object var16 = var5.value;
         Color var17 = (Color)var16;
         int var18 = var17.getGreen();
         ColorConfig var6 = this;
         Object var19 = var6.value;
         Color var20 = (Color)var19;
         int var21 = var20.getBlue();
         int var7 = var1;
         return new Color(var15, var18, var21, var7);
      }
   }

   public void setValue(int var1) {
      Color var2;
      boolean var10;
      if ((var1 & 0xFF000000) != -16777216) {
         var10 = true;
      } else {
         var10 = false;
      }

      var2 = new Color(var1, var10);
      Color var8 = var2;
      this.setValue(var8);
   }

   public int getRgb() {
      return this.getValue().getRGB();
   }

   public int getRgb(int var1) {
      return this.getValue(var1).getRGB();
   }

   public int getRed() {
      return this.value.getRed();
   }

   public int getGreen() {
      return this.value.getGreen();
   }

   public int getBlue() {
      return this.value.getBlue();
   }

   public boolean allowAlpha() {
      return this.allowAlpha;
   }

   public int getAlpha() {
      int var6;
      if (this.allowAlpha) {
         var6 = this.value.getAlpha();
      } else {
         var6 = 255;
      }

      return var6;
   }

   public float[] getHsb() {
      int var9 = this.value.getRed();
      int var15 = this.value.getGreen();
      int var18 = this.value.getBlue();
      Object var4 = null;
      float[] var6 = Color.RGBtoHSB(var9, var15, var18, (float[])var4);
      float[] var12 = new float[4];
      float var24 = var6[0];
      var12[0] = var24;
      float var26 = var6[1];
      var12[1] = var26;
      float var28 = var6[2];
      var12[2] = var28;
      byte var22 = 3;
      float var36;
      if (this.allowAlpha) {
         var36 = this.value.getAlpha() / 255.0F;
      } else {
         var36 = 1.0F;
      }

      var12[var22] = var36;
      return var12;
   }

   public boolean isGlobal() {
      return this.global;
   }

   public void setGlobal() {
      this.setGlobal(true);
   }

   public void setGlobal(boolean var1) {
      this.global = var1;
      this.configAnimation.setValue2027(var1);
      if (Settings.getSettingsModule836() != null && var1) {
         Settings var11 = Settings.getSettingsModule836();
         int var13 = this.getAlpha();
         Color var12 = var11.method840(var13);
         this.setValue(var12);
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var5 = super.toJson();
      JsonObject var7 = var5;
      String var15 = Integer.toHexString(this.getRgb());
      var7.addProperty("value", var15);
      JsonObject var8 = var5;
      Boolean var19 = this.global;
      var8.addProperty("global", var19);
      return var5;
   }

   public Color fromJson(JsonObject var1) {
      if (var1.has("value")) {
         String var7 = var1.get("value").getAsString();
         if (var1.has("global")) {
            boolean var31 = var1.get("global").getAsBoolean();
            this.setGlobal(var31);
         }

         String var32 = var7;
         return this.parseColor(var32);
      } else {
         return null;
      }
   }

   public Color parseColor(String var1) {
      int var7 = (int)Long.parseLong(var1, 16);
      return new Color(var7, true);
   }
}
