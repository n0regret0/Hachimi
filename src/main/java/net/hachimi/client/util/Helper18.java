package net.hachimi.client.util;

import com.mojang.logging.LogUtils;
import net.hachimi.client.api.Interface5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.util.Window;
import org.slf4j.Logger;

public class Helper18 implements Interface5 {
   private final String string;
   private Framebuffer framebuffer;

   Helper18(String var1) {
      this.string = var1;
   }

   void setValue239(PostEffectProcessor var1) {
      if (var1 == null) {
         Object var3 = null;
         this.framebuffer = (Framebuffer)var3;
      } else {
         String var15 = this.string;
         Framebuffer var12 = var1.getSecondaryTarget(var15);
         this.framebuffer = var12;
         if (this.framebuffer == null) {
            Logger var10 = LogUtils.getLogger();
            String var18 = this.string;
            String var20 = var1.getName();
            var10.warn("No target framebuffer found with name {} in shader {}", var18, var20);
         }
      }
   }

   public String getString240() {
      return this.string;
   }

   @Override
   public Framebuffer getFramebuffer241() {
      return this.framebuffer;
   }

   @Override
   public void setValue242(boolean var1) {
      if (this.framebuffer != null) {
         this.framebuffer.beginWrite(var1);
      }
   }

   @Override
   public void execute243() {
      Window var5 = MinecraftClient.getInstance().getWindow();
      int var8 = var5.getFramebufferWidth();
      int var9 = var5.getFramebufferHeight();
      this.method244(var8, var9, true);
   }

   @Override
   public void method244(int var1, int var2, boolean var3) {
      if (this.framebuffer != null) {
         this.framebuffer.draw(var1, var2, var3);
      }
   }

   @Override
   public void execute245() {
      boolean var2 = MinecraftClient.IS_SYSTEM_MAC;
      this.setValue246(var2);
   }

   @Override
   public void setValue246(boolean var1) {
      if (this.framebuffer != null) {
         this.framebuffer.clear(var1);
      }
   }
}
