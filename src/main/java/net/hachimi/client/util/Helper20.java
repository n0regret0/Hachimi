package net.hachimi.client.util;

import net.hachimi.client.api.Interface7;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.texture.AbstractTexture;

public class Helper20 extends Helper19 {
   public Helper20(String var1) {
      super(var1);
   }

   @Override
   public void setValue255(AbstractTexture var1) {
      this.setValue254(var1);
   }

   @Override
   public void setValue256(Framebuffer var1) {
      this.setValue254(var1);
   }

   @Override
   public void setValue257(int var1) {
      Integer var4 = var1;
      this.setValue254(var4);
   }

   @Override
   protected void setValue254(Object var1) {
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

            Interface7[] var20 = var6;
            int var26 = var8;
            ShaderProgram var23 = (ShaderProgram)var20[var26];
            String var28 = this.string;
            var23.addSampler(var28, var1);
            var8++;
         }
      }
   }
}
