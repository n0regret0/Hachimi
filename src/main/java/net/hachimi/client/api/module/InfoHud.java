package net.hachimi.client.api.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper122;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public abstract class InfoHud extends Hud {
   protected final Helper122 helper1222;
   protected final Helper122 helper1223;
   protected Config<Boolean> config13;
   public String string14;
   protected float floatVal;

   public InfoHud(String var1, String var2) {
      super(var1, var2);
      Helper122 var12 = new Helper122();
      this.helper1222 = var12;
      Helper122 var13 = new Helper122();
      this.helper1223 = var13;
      Boolean var20 = true;
      BooleanConfig var16 = new BooleanConfig("Animation", "", var20);
      Config var15 = this.register(var16);
      this.config13 = var15;
   }

   @Override
   public void execute59() {
      if (this.config13.getValue()) {
         Helper122 var15 = this.helper1222;
         double var20 = this.method137();
         LINEARSINEINEnum var6 = LINEARSINEINEnum.BACK_OUT;
         float var18 = (float)var15.method2055(var20, 300L, var6);
         this.floatVal = var18;
      } else {
         float var13 = this.method137();
         this.floatVal = var13;
      }
   }

   @Override
   public void setValue869(DrawContext var1) {
      if (this.string14 != null) {
         String var9 = this.string14;
         float var10 = this.floatVal;
         float var11 = this.method363();
         this.method903(var1, var9, var10, var11);
      }
   }

   @Override
   public void setValue871(DrawContext var1) {
      MatrixStack var9 = var1.getMatrices();
      float var10 = this.floatVal;
      float var11 = this.method363();
      float var12 = this.method366();
      float var13 = this.method429();
      float var17 = this.config10.getValue();
      Color var20 = this.config11.getValue();
      Helper12.method190(var9, var10, var11, var12, var13, var17, var20);
   }

   @Override
   public float method366() {
      if (this.string14 == null) {
         return 1.0F;
      } else if (this.config13.getValue()) {
         Helper122 var15 = this.helper1223;
         float var26 = Helper12.method71(this.string14);
         float var32 = super.method366();
         double var28 = var26 + var32;
         LINEARSINEINEnum var6 = LINEARSINEINEnum.BACK_OUT;
         return (float)var15.method2055(var28, 300L, var6);
      } else {
         float var22 = Helper12.method71(this.string14);
         float var31 = super.method366();
         return var22 + var31;
      }
   }

   @Override
   public float method429() {
      float var3 = Helper12.method76();
      float var5 = super.method429();
      return var3 + var5;
   }
}
