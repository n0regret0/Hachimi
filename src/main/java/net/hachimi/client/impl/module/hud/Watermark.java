package net.hachimi.client.impl.module.hud;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.impl.module.HUD;
import net.hachimi.client.util.Helper12;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public class Watermark extends Hud {
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/logo.png");
   Config<Boolean> config13;
   Config<Float> config14;
   public String string15;

   public Watermark() {
      super("Watermark", "");
      Boolean var53 = false;
      BooleanConfig var32 = new BooleanConfig("Logo", "Replace watermark with logo", var53);
      Config var21 = this.register(var32);
      this.config13 = var21;
      Float var56 = 0.1F;
      Float var60 = 1.0F;
      Float var63 = 3.0F;
      NumberConfig var33 = new NumberConfig<>("Scale", "", var56, var60, var63, () -> this.config13.getValue());
      Config var23 = this.register(var33);
      this.config14 = var23;
      Object[] var36 = new Object[]{"Hachimi", "2.0"};
      String var26 = String.format("%s §fv%s", var36);
      this.string15 = var26;
      this.execute52();
      Config var16 = this.config1;
      Float var28 = 0.0F;
      var16.setValue(var28);
      Config var18 = this.config2;
      Float var30 = 0.0F;
      var18.setValue(var30);
   }

   @Override
   public void execute59() {
   }

   @Override
   public void setValue869(DrawContext var1) {
      if (this.config13.getValue()) {
         int var24;
         if (HUD.getHUDModule472() != null) {
            HUD var23 = HUD.getHUDModule472();
            double var48 = this.method363() + 18.0;
            double var86 = Helper12.method76();
            double var50 = var48 / var86;
            var24 = var23.method802(var50);
         } else {
            var24 = -1;
         }

         byte var12 = (byte)var24;
         float var29 = (var12 >> 16 & 0xFF) / 255.0F;
         float var59 = (var12 >> 8 & 0xFF) / 255.0F;
         float var79 = (var12 & 0xFF) / 255.0F;
         RenderSystem.setShaderColor(var29, var59, var79, 1.0F);
         RenderSystem.enableBlend();
         int var13 = (int)this.method137();
         int var14 = (int)this.method363();
         float var64 = this.config14.getValue();
         int var15 = (int)(75.0F * var64);
         float var69 = this.config14.getValue();
         int var16 = (int)(27.0F * var69);
         Identifier var70 = IDENTIFIER;
         int var80 = var13;
         int var91 = var14;
         int var8 = var15;
         int var9 = var16;
         int var10 = var15;
         int var11 = var16;
         var1.drawTexture(var70, var80, var91, 0.0F, 0.0F, var8, var9, var10, var11);
         RenderSystem.disableBlend();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      } else {
         String var72 = this.string15;
         float var82 = this.method137();
         float var93 = this.method363();
         this.method903(var1, var72, var82, var93);
      }
   }

   @Override
   public float method366() {
      float var4 = super.method366();
      float var14;
      if (this.config13.getValue()) {
         float var18 = this.config14.getValue();
         var14 = 75.0F * var18;
      } else {
         var14 = Helper12.method71(this.string15);
      }

      return var4 + var14;
   }

   @Override
   public float method429() {
      float var4 = super.method429();
      float var12;
      if (this.config13.getValue()) {
         float var16 = this.config14.getValue();
         var12 = 27.0F * var16;
      } else {
         var12 = Helper12.method76();
      }

      return var4 + var12;
   }
}
