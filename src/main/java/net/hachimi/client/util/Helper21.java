package net.hachimi.client.util;

import java.util.Objects;
import java.util.function.IntSupplier;
import net.hachimi.client.api.Interface10;
import net.hachimi.client.api.Interface7;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.JsonEffectShaderProgram;
import net.minecraft.client.texture.AbstractTexture;

public class Helper21 extends Helper19 implements Interface10 {
   public Helper21(String var1) {
      super(var1);
   }

   @Override
   public void setValue255(AbstractTexture var1) {
      Object var5 = Objects.requireNonNull(var1);
      this.setValue258(var1::getGlId);
   }

   @Override
   public void setValue256(Framebuffer var1) {
      Object var5 = Objects.requireNonNull(var1);
      this.setValue258(var1::getColorAttachment);
   }

   @Override
   public void setValue257(int var1) {
      this.setValue258(() -> var1);
   }

   @Override
   protected void setValue254(Object var1) {
      IntSupplier var4 = (IntSupplier)var1;
      this.setValue258(var4);
   }

   @Override
   public void setValue258(IntSupplier var1) {
      Interface7[] var5 = this.array;
      if (var5.length > 0 && this.object != var1) {
         Interface7[] var6 = var5;
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            int var19 = var8;
            int var25 = var7;
            if (var19 >= var25) {
               this.object = var1;
               break;
            }

            Interface7[] var21 = var6;
            int var27 = var8;
            JsonEffectShaderProgram var24 = (JsonEffectShaderProgram)var21[var27];
            String var29 = this.string;
            var24.bindSampler(var29, var1);
            var8++;
         }
      }
   }
}
