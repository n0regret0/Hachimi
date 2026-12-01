package net.hachimi.client.util;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.font.Font;
import net.minecraft.client.font.FontStorage;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TrueTypeFontLoader;
import net.minecraft.client.font.Font.FontFilterPair;
import net.minecraft.client.font.FontFilterType.FilterMap;
import net.minecraft.client.font.FontLoader.Loadable;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.font.TrueTypeFontLoader.Shift;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.resource.ResourceManager;
import net.minecraft.text.Style;
import net.minecraft.text.TextVisitFactory;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

@Deprecated
public class Helper26 implements Interface30 {
   public static TextRenderer method454(String var0) throws IOException {
      ArrayList var7 = Lists.newArrayList();
      Object[] var37 = new Object[]{var0};
      Identifier var30 = Identifier.of(String.format("hachimiclient:font/%s.ttf", var37));
      Shift var47 = Shift.NONE;
      TrueTypeFontLoader var12 = new TrueTypeFontLoader(var30, 11.0F, 20.0F, var47, "");
      Loadable var17 = var12.build().orThrow();
      ResourceManager var25 = MINECRAFTCLIENT.getResourceManager();
      Font var10 = var17.load(var25);
      ArrayList var19 = var7;
      Font var39 = var10;
      FilterMap var45 = FilterMap.NO_FILTER;
      FontFilterPair var26 = new FontFilterPair(var39, var45);
      boolean var20 = var19.add(var26);
      TextureManager var32 = MINECRAFTCLIENT.getTextureManager();
      Identifier var42 = Identifier.of("hachimiclient:tr");
      FontStorage var21 = new FontStorage(var32, var42);
      FontStorage var11 = var21;
      FontStorage var22 = var11;
      ArrayList var27 = var7;
      Set var33 = Collections.emptySet();
      var22.setFonts(var27, var33);
      return new TextRenderer(var1 -> var11, true);
   }

   public void method455(MatrixStack var1, String var2, float var3, float var4, int var5) {
      float var16 = var3 + 1.0F;
      float var19 = var4 + 1.0F;
      this.method456(var1, var2, var16, var19, var5, true);
      this.method456(var1, var2, var3, var4, var5, false);
   }

   public void method456(MatrixStack var1, String var2, float var3, float var4, int var5, boolean var6) {
      Matrix4f var15 = var1.peek().getPositionMatrix();
      this.method457(var2, var3, var4, var5, var15, var6);
   }

   private void method457(String var1, float var2, float var3, int var4, Matrix4f var5, boolean var6) {
      if (var1 != null) {
         BufferAllocator var18 = new BufferAllocator(1536);
         Immediate var17 = VertexConsumerProvider.immediate(var18);
         Immediate var13 = var17;
         TextLayerType var14 = TextLayerType.NORMAL;
         this.method458(var1, var2, var3, var4, var6, var5, var13, var14, 0, 15728880);
         var17.draw();
      }
   }

   public void method458(
      String var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, VertexConsumerProvider var7, TextLayerType var8, int var9, int var10
   ) {
      this.method459(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private void method459(
      String var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, VertexConsumerProvider var7, TextLayerType var8, int var9, int var10
   ) {
      Matrix4f var11 = new Matrix4f(var6);
      Matrix4f var16 = var11;
      this.method460(var1, var2, var3, var4, var5, var16, var7, var8, var9, var10);
   }

   private void method460(
      String var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, VertexConsumerProvider var7, TextLayerType var8, int var9, int var10
   ) {
      AcceptHelper var11 = new AcceptHelper(var7, var2, var3, var4, var5, var6, var8, var10);
      AcceptHelper var20 = var11;
      Style var24 = Style.EMPTY;
      AcceptHelper var25 = var20;
      boolean var22 = TextVisitFactory.visitFormatted(var1, var24, var25);
      var20.execute461();
   }
}
