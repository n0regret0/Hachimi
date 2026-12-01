package net.hachimi.client.util;

import java.util.List;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.mixin.TextRendererAccessor;
import net.minecraft.client.font.EmptyGlyphRenderer;
import net.minecraft.client.font.FontStorage;
import net.minecraft.client.font.Glyph;
import net.minecraft.client.font.GlyphRenderer;
import net.minecraft.client.font.GlyphRenderer.Rectangle;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.text.CharacterVisitor;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

public class AcceptHelper implements CharacterVisitor {
   final VertexConsumerProvider vertexConsumerProvider;
   private final float floatVal;
   private final float floatVal1;
   private final float floatVal2;
   private final float floatVal3;
   private final float floatVal4;
   private final Matrix4f matrix4f;
   private final TextLayerType textRenderer_TextLayerTy;
   private final int intVal;
   float floatVal5;
   float floatVal6;
   @Nullable
   private List<Rectangle> list;

   public AcceptHelper(VertexConsumerProvider var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, TextLayerType var7, int var8) {
      this.vertexConsumerProvider = var1;
      this.floatVal5 = var2;
      this.floatVal6 = var3;
      float var51;
      if (var5) {
         var51 = 0.25F;
      } else {
         var51 = 1.0F;
      }

      this.floatVal = var51;
      float var30 = (var4 >> 16 & 0xFF) / 255.0F;
      float var55 = this.floatVal;
      float var31 = var30 * var55;
      this.floatVal1 = var31;
      float var36 = (var4 >> 8 & 0xFF) / 255.0F;
      float var60 = this.floatVal;
      float var37 = var36 * var60;
      this.floatVal2 = var37;
      float var41 = (var4 & 0xFF) / 255.0F;
      float var64 = this.floatVal;
      float var42 = var41 * var64;
      this.floatVal3 = var42;
      float var47 = (var4 >> 24 & 0xFF) / 255.0F;
      this.floatVal4 = var47;
      this.matrix4f = var6;
      this.textRenderer_TextLayerTy = var7;
      this.intVal = var8;
   }

   @Override
   public boolean accept(int var1, Style var2, int var3) {
      TextRendererAccessor var27 = (TextRendererAccessor)(Object)Interface30.MINECRAFTCLIENT.textRenderer;
      Identifier var84 = var2.getFont();
      FontStorage var18 = var27.hookGetFontStorage(var84);
      FontStorage var29 = var18;
      boolean var111 = ((TextRendererAccessor)(Object)Interface30.MINECRAFTCLIENT.textRenderer).hookGetValidateAdvance();
      Glyph var19 = var29.getGlyph(var3, var111);
      GlyphRenderer var82;
      if (var2.isObfuscated() && var3 != 32) {
         FontStorage var81 = var18;
         Glyph var108 = var19;
         var82 = var81.getObfuscatedGlyphRenderer(var108);
      } else {
         var82 = var18.getGlyphRenderer(var3);
      }

      GlyphRenderer var20 = var82;
      boolean var21 = var2.isBold();
      float var22 = this.floatVal4;
      TextColor var23 = var2.getColor();
      float var121;
      float var122;
      float var123;
      if (var23 != null) {
         int var125 = var23.getRgb();
         float var68 = (var125 >> 16 & 0xFF) / 255.0F;
         float var98 = this.floatVal;
         var123 = var68 * var98;
         float var74 = (var125 >> 8 & 0xFF) / 255.0F;
         float var103 = this.floatVal;
         var122 = var74 * var103;
         float var79 = (var125 & 0xFF) / 255.0F;
         float var107 = this.floatVal;
         var121 = var79 * var107;
      } else {
         var123 = this.floatVal1;
         var122 = this.floatVal2;
         var121 = this.floatVal3;
      }

      if (!(var20 instanceof EmptyGlyphRenderer)) {
         float var83;
         if (var21) {
            var83 = var19.getBoldOffset();
         } else {
            var83 = 0.0F;
         }

         float var24 = var83;
         VertexConsumerProvider var53 = this.vertexConsumerProvider;
         GlyphRenderer var88 = var20;
         TextLayerType var113 = this.textRenderer_TextLayerTy;
         RenderLayer var89 = var88.getLayer(var113);
         VertexConsumer var25 = var53.getBuffer(var89);
         TextRendererAccessor var57 = (TextRendererAccessor)(Object)Interface30.MINECRAFTCLIENT.textRenderer;
         GlyphRenderer var90 = var20;
         boolean var114 = var21;
         boolean var116 = var2.isItalic();
         float var8 = var24;
         float var117 = this.floatVal5;
         float var118 = this.floatVal6;
         Matrix4f var119 = this.matrix4f;
         VertexConsumer var12 = var25;
         float var13 = var123;
         float var14 = var122;
         float var15 = var121;
         float var16 = var22;
         int var120 = this.intVal;
         var57.hookDrawGlyph(var90, var114, var116, var8, var117, var118, var119, var12, var13, var14, var15, var16, var120);
      }

      Glyph var58 = var19;
      boolean var91 = var21;
      float var124 = var58.getAdvance(var91);
      float var92 = this.floatVal5;
      float var115 = var124;
      float var93 = var92 + var115;
      this.floatVal5 = var93;
      return true;
   }

   public void execute461() {
      if (this.list != null) {
         TextRendererAccessor var13 = (TextRendererAccessor)(Object)Interface30.MINECRAFTCLIENT.textRenderer;
         Identifier var2 = Style.DEFAULT_FONT_ID;
         GlyphRenderer var6 = var13.hookGetFontStorage(var2).getRectangleRenderer();
         VertexConsumerProvider var17 = this.vertexConsumerProvider;
         GlyphRenderer var28 = var6;
         TextLayerType var31 = this.textRenderer_TextLayerTy;
         RenderLayer var29 = var28.getLayer(var31);
         VertexConsumer var7 = var17.getBuffer(var29);

         for (Rectangle var9 : this.list) {
            GlyphRenderer var27 = var6;
            Rectangle var30 = var9;
            Matrix4f var33 = this.matrix4f;
            VertexConsumer var4 = var7;
            int var34 = this.intVal;
            var27.drawRectangle(var30, var33, var4, var34);
         }
      }
   }
}
