package net.hachimi.client.util;

import com.google.gson.JsonObject;
import net.hachimi.client.api.Interface30;
import net.minecraft.util.math.MathHelper;

public class HudXHelper implements Interface30 {
   private float floatVal;
   private float floatVal1;

   public HudXHelper(float var1, float var2) {
      this.floatVal = var1;
      this.floatVal1 = var2;
   }

   public int method76() {
      float var3 = this.floatVal;
      float var7 = this.method396();
      return (int)(var3 * var7);
   }

   public int method77() {
      float var3 = this.floatVal1;
      float var7 = this.method397();
      return (int)(var3 * var7);
   }

   public void method203(int var1, int var2) {
      int var7 = this.method396();
      int var8 = this.method397();
      float var22;
      if (var7 > 0) {
         float var20 = var1;
         float var26 = var7;
         var22 = MathHelper.clamp(var20 / var26, 0.0F, 1.0F);
      } else {
         var22 = 0.0F;
      }

      this.floatVal = var22;
      HudXHelper var13 = this;
      float var15;
      if (var8 > 0) {
         float var17 = var2;
         float var23 = var8;
         var15 = MathHelper.clamp(var17 / var23, 0.0F, 1.0F);
      } else {
         var15 = 0.0F;
      }

      var13.floatVal1 = var15;
   }

   public float method137() {
      return this.floatVal;
   }

   public float method363() {
      return this.floatVal1;
   }

   public void setValue358(float var1) {
      float var6 = MathHelper.clamp(var1, 0.0F, 1.0F);
      this.floatVal = var6;
   }

   public void setValue364(float var1) {
      float var6 = MathHelper.clamp(var1, 0.0F, 1.0F);
      this.floatVal1 = var6;
   }

   public void setValue915(JsonObject var1) {
      Float var12 = this.floatVal;
      var1.addProperty("hud_x", var12);
      Float var16 = this.floatVal1;
      var1.addProperty("hud_y", var16);
   }

   public void setValue916(JsonObject var1) {
      if (var1.has("hud_x")) {
         float var30 = MathHelper.clamp(var1.get("hud_x").getAsFloat(), 0.0F, 1.0F);
         this.floatVal = var30;
      }

      if (var1.has("hud_y")) {
         float var36 = MathHelper.clamp(var1.get("hud_y").getAsFloat(), 0.0F, 1.0F);
         this.floatVal1 = var36;
      }

      if (!var1.has("hud_x") && var1.has("HudX")) {
         int var7 = this.method396();
         int var8 = this.method397();
         if (var7 > 0) {
            float var44 = var1.get("HudX").getAsInt();
            float var65 = var7;
            float var46 = MathHelper.clamp(var44 / var65, 0.0F, 1.0F);
            this.floatVal = var46;
         }

         if (var8 > 0) {
            float var50 = var1.get("HudY").getAsInt();
            float var70 = var8;
            float var52 = MathHelper.clamp(var50 / var70, 0.0F, 1.0F);
            this.floatVal1 = var52;
         }
      }
   }

   private int method396() {
      int var6;
      if (MINECRAFTCLIENT != null && MINECRAFTCLIENT.getWindow() != null) {
         var6 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      } else {
         var6 = 1920;
      }

      return var6;
   }

   private int method397() {
      int var6;
      if (MINECRAFTCLIENT != null) {
         if (MINECRAFTCLIENT.getWindow() != null) {
            var6 = MINECRAFTCLIENT.getWindow().getScaledHeight();
         } else {
            var6 = 1080;
         }
      } else {
         var6 = 1080;
      }

      return var6;
   }
}
