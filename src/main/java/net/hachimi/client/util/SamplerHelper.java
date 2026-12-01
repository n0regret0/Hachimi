package net.hachimi.client.util;

import com.google.common.base.Preconditions;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.impl.client.rendering.FabricShaderProgram;
import net.hachimi.client.api.Interface4;
import net.hachimi.client.api.Interface9;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

public class SamplerHelper extends ToStringHelper<ShaderProgram> implements Interface4 {
   private final Consumer<Interface4> consumer;
   private final VertexFormat vertexFormat;
   private final Map<String, Helper20> map1;

   public SamplerHelper(Identifier var1, VertexFormat var2, Consumer<Interface4> var3) {
      super(var1);
      HashMap var9 = new HashMap();
      this.map1 = var9;
      this.vertexFormat = var2;
      this.consumer = var3;
   }

   protected ShaderProgram method295(ResourceFactory var1, MinecraftClient var2, Identifier var3) throws IOException {
      Identifier var8 = this.getIdentifier301();
      VertexFormat var9 = this.vertexFormat;
      return new FabricShaderProgram(var1, var8, var9);
   }

   @Override
   public void method292(int var1, int var2) {
      Object var10 = Preconditions.checkNotNull(this.autoCloseable);

      for (Helper22 var4 : this.getCollection298()) {
         AutoCloseable var24 = this.autoCloseable;
         boolean var20 = this.method293(var4, var24);
      }

      this.consumer.accept(this);
   }

   @Override
   public ShaderProgram getShaderProgram247() {
      return this.autoCloseable;
   }

   @Override
   protected boolean method293(Helper22 var1, AutoCloseable var2) {
      ShaderProgram var6 = (ShaderProgram)var2;
      return var1.method251(var6);
   }

   @Override
   public Interface9 method268(String var1) {
      Map var11 = this.map1;
      return this.method302(var11, Helper20::new, var1, "sampler");
   }

   @Override
   protected void setValue294(IOException var1) {
      Logger var2 = LogUtils.getLogger();
      Identifier var8 = this.getIdentifier301();
      var2.error("Could not create shader program {}", var8, var1);
   }
}
