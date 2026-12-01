package net.hachimi.client.util;

import com.google.common.base.Preconditions;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.hachimi.client.api.Interface10;
import net.hachimi.client.api.Interface5;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.mixin.PostEffectProcessorAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

public class SamplerHelper2 extends ToStringHelper<PostEffectProcessor> implements Interface6 {
   private final Consumer<Interface6> consumer;
   private final Map<String, Helper18> map1;
   private final Map<String, Helper21> map2;

   public SamplerHelper2(Identifier var1, Consumer<Interface6> var2) {
      super(var1);
      HashMap var8 = new HashMap();
      this.map2 = var8;
      this.consumer = var2;
      HashMap var10 = new HashMap();
      this.map1 = var10;
   }

   @Override
   public PostEffectProcessor getPostEffectProcessor259() {
      return this.getPostEffectProcessor313();
   }

   protected PostEffectProcessor method295(ResourceFactory var1, MinecraftClient var2, Identifier var3) throws IOException {
      TextureManager var9 = var2.getTextureManager();
      ResourceManager var10 = var2.getResourceManager();
      Framebuffer var11 = var2.getFramebuffer();
      return new PostEffectProcessor(var9, var10, var11, var3);
   }

   @Override
   public void method292(int var1, int var2) {
      Object var10 = Preconditions.checkNotNull(this.autoCloseable);
      this.autoCloseable.setupDimensions(var1, var2);

      for (Helper22 var36 : this.getCollection298()) {
         AutoCloseable var42 = this.autoCloseable;
         boolean var23 = this.method293(var36, var42);
      }

      for (Helper18 var33 : this.map1.values()) {
         PostEffectProcessor var39 = this.autoCloseable;
         var33.setValue239(var39);
      }

      this.consumer.accept(this);
   }

   @Override
   public void setValue260(float var1) {
      PostEffectProcessor var4 = this.getPostEffectProcessor259();
      if (var4 != null) {
         RenderSystem.disableBlend();
         RenderSystem.disableDepthTest();
         RenderSystem.resetTextureMatrix();
         var4.render(var1);
         MinecraftClient.getInstance().getFramebuffer().beginWrite(true);
         RenderSystem.disableBlend();
         RenderSystem.blendFunc(770, 771);
         RenderSystem.enableDepthTest();
      }
   }

   @Override
   public Interface5 method261(String var1) {
      return this.map1.computeIfAbsent(var1, var1x -> {
         Helper18 var2 = new Helper18(var1x);
         Helper18 var4 = var2;
         if (this.autoCloseable != null) {
            Helper18 var7 = var4;
            PostEffectProcessor var11 = this.autoCloseable;
            var7.setValue239(var11);
         }

         return var4;
      });
   }

   @Override
   public void method262(String var1, int var2) {
      this.method303(var1).setValue257(var2);
   }

   @Override
   public void method263(String var1, float var2) {
      this.method307(var1).setValue272(var2);
   }

   @Override
   public void method264(String var1, float var2, float var3) {
      this.method308(var1).method273(var2, var3);
   }

   @Override
   public void method265(String var1, float var2, float var3, float var4) {
      this.method309(var1).method275(var2, var3, var4);
   }

   @Override
   public void method266(String var1, float var2, float var3, float var4, float var5) {
      this.method310(var1).method277(var2, var3, var4, var5);
   }

   @Override
   public Interface10 method268(String var1) {
      Map var11 = this.map2;
      return this.method302(var11, Helper21::new, var1, "sampler");
   }

   @Override
   protected boolean method293(Helper22 var1, AutoCloseable var2) {
      List var7 = ((PostEffectProcessorAccessor)(Object)var2).hookGetPasses();
      return var1.method249(var7);
   }

   @Override
   protected void setValue294(IOException var1) {
      Logger var2 = LogUtils.getLogger();
      Identifier var8 = this.getIdentifier301();
      var2.error("Could not create screen shader {}", var8, var1);
   }

   private PostEffectProcessor getPostEffectProcessor313() {
      if (!this.isFlag299() && !this.isFlag300()) {
         ResourceManager var10 = MinecraftClient.getInstance().getResourceManager();
         this.setValue296(var10);
      }

      return this.autoCloseable;
   }
}
