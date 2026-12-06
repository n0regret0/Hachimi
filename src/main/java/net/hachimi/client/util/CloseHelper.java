package net.hachimi.client.util;



import net.minecraft.client.render.VertexFormat;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Map;
import java.util.regex.Pattern;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.model.Data4;
import net.hachimi.client.api.model.Data5;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.impl.module.Socials;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class CloseHelper implements Closeable, Interface30 {
   private Font font;
   private final float floatVal;
   private int intVal;
   private int intVal1;
   private static final Pattern PATTERN = Pattern.compile("(?i)\\u00A7[0-9A-FK-OG]");
   private final ObjectList<Helper3> objectList;
   private final Char2ObjectArrayMap<Data4> char2ObjectArrayMap;
   private final Map<Identifier, ObjectList<Data5>> map;

   public CloseHelper(InputStream var1, float var2) {
      ObjectArrayList var4 = new ObjectArrayList();
      this.objectList = var4;
      Char2ObjectArrayMap var18 = new Char2ObjectArrayMap();
      this.char2ObjectArrayMap = var18;
      Object2ObjectOpenHashMap var19 = new Object2ObjectOpenHashMap();
      this.map = var19;

      try {
         Font var21 = Font.createFont(0, var1);
         this.font = var21;
      } catch (Throwable var32) {
         var32.printStackTrace();
         int var31 = Math.round(var2);
         Font var25 = new Font("Verdana", 0, var31);
         this.font = var25;
      }

      this.floatVal = var2;
      Font var24 = this.font;
      this.method439(var24, var2);
   }

   public static String method387(String var0) {
      return PATTERN.matcher(var0).replaceAll("");
   }

   private void method439(Font var1, float var2) {
      int var12 = Math.max(1, (int)MINECRAFTCLIENT.getWindow().getScaleFactor());
      this.intVal1 = var12;
      int var14 = this.intVal1;
      this.intVal = var14;
      float var19 = this.intVal;
      float var17 = var2 * var19;
      Font var16 = var1.deriveFont(var17);
      this.font = var16;
   }

   public void method440(MatrixStack var1, String var2, double var3, double var5, int var7) {
      double var21 = var3 + 0.5;
      double var27 = var5 + 0.5;
      this.method442(var1, var2, var21, var27, var7, true);
      this.method442(var1, var2, var3, var5, var7, false);
   }

   public void method441(MatrixStack var1, String var2, double var3, double var5, int var7) {
      this.method442(var1, var2, var3, var5, var7, false);
   }

   private void method442(MatrixStack var1, String var2, double var3, double var5, int var7, boolean var8) {
      float var49;
      if (var8) {
         var49 = 0.25F;
      } else {
         var49 = 1.0F;
      }

      float var21 = var49;
      float var30 = (var7 >> 16 & 0xFF) / 255.0F;
      float var52 = var21;
      float var22 = var30 * var52;
      float var36 = (var7 >> 8 & 0xFF) / 255.0F;
      float var56 = var21;
      float var23 = var36 * var56;
      float var41 = (var7 & 0xFF) / 255.0F;
      float var59 = var21;
      float var24 = var41 * var59;
      float var25 = (var7 >> 24 & 0xFF) / 255.0F;
      float var64 = (float)var3;
      float var65 = (float)var5;
      float var16 = var22;
      float var17 = var23;
      float var18 = var24;
      float var19 = var25;
      float var20 = var21;
      this.method445(var1, var2, var64, var65, var16, var17, var18, var19, var20);
   }

   public void method443(MatrixStack var1, String var2, double var3, double var5, Color var7) {
      this.method444(var1, var2, var3, var5, var7, false);
   }

   public void method444(MatrixStack var1, String var2, double var3, double var5, Color var7, boolean var8) {
      float var23;
      if (var8) {
         var23 = 0.25F;
      } else {
         var23 = 1.0F;
      }

      float var21 = var23;
      float var24 = (float)var3;
      float var25 = (float)var5;
      float var28 = var7.getRed() / 255.0F;
      float var30 = var21;
      float var29 = var28 * var30;
      float var34 = var7.getGreen() / 255.0F;
      float var36 = var21;
      float var35 = var34 * var36;
      float var40 = var7.getBlue() / 255.0F;
      float var42 = var21;
      float var41 = var40 * var42;
      float var45 = var7.getAlpha() / 255.0F;
      float var20 = var21;
      this.method445(var1, var2, var24, var25, var29, var35, var41, var45, var20);
   }

   public void method445(
      MatrixStack matrixStack,
      String s,
      float n,
      float n2,
      float n3,
      float n4,
      float n5,
      float n6,
      float n7
   ) {
      if (Math.max(1, (int) MINECRAFTCLIENT.getWindow().getScaleFactor()) != this.intVal1) {
         this.close();
         this.method439(this.font, this.floatVal);
      }
      float r = n3;
      float g = n4;
      float b = n5;
      matrixStack.push();
      matrixStack.translate(n, n2 - 3.0F, 0.0F);
      matrixStack.scale(1.0F / this.intVal, 1.0F / this.intVal, 0.0F);
      RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
      Tessellator tessellator = Tessellator.getInstance();
      Matrix4f matrix4f = matrixStack.peek().getPositionMatrix();
      char[] chars = s.toCharArray();
      float x = 0.0F;
      float y = 0.0F;
      boolean colorNext = false;
      int beginIndex = 0;
      this.char2ObjectArrayMap.clear();
      synchronized (this.map) {
         for (int i = 0; i < chars.length; ++i) {
            char c = chars[i];
            if (colorNext) {
               colorNext = false;
               if (c == 'r') {
                  r = n3;
                  g = n4;
                  b = n5;
               } else {
                  int[] col = this.method452(this.method453(c));
                  r = col[0] / 255.0F * n7;
                  g = col[1] / 255.0F * n7;
                  b = col[2] / 255.0F * n7;
               }
            } else if (c == '\u00a7') {
               colorNext = true;
            } else if (c == '\n') {
               y += this.method451(s.substring(beginIndex, i)) * this.intVal;
               x = 0.0F;
               beginIndex = i + 1;
            } else {
               Data4 data4 = this.char2ObjectArrayMap.computeIfAbsent(c, ch -> this.method72(ch));
               if (data4 != null) {
                  if (data4.field() != ' ') {
                     this.map.computeIfAbsent(data4.helper3().getIdentifier75(), id -> new ObjectArrayList())
                        .add(new Data5(x, y, r, g, b, data4));
                  }
                  x += data4.intVal2();
               }
            }
         }
         for (Identifier id : this.map.keySet()) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.texParameter(3553, 10241, 9729);
            RenderSystem.texParameter(3553, 10240, 9729);
            try {
               RenderSystem.setShaderTexture(0, id);
            } catch (Exception ignored) {
               continue;
            }
            List<Data5> list = this.map.get(id);
            BufferBuilder buf = tessellator.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            for (Data5 data5 : list) {
               float fx = data5.floatVal();
               float fy = data5.floatVal1();
               float fr = data5.floatVal2();
               float fg = data5.floatVal3();
               float fb = data5.floatVal4();
               Data4 d4 = data5.data4();
               Helper3 h3 = d4.helper3();
               float w = d4.intVal2();
               float h = d4.intVal3();
               float u0 = d4.intVal() / (float) h3.method76();
               float v0 = d4.intVal1() / (float) h3.method77();
               float u1 = (d4.intVal() + d4.intVal2()) / (float) h3.method76();
               float v1 = (d4.intVal1() + d4.intVal3()) / (float) h3.method77();
               buf.vertex(matrix4f, fx + 0.0F, fy + h, 0.0F).color(fr, fg, fb, n6).texture(u0, v1);
               buf.vertex(matrix4f, fx + w, fy + h, 0.0F).color(fr, fg, fb, n6).texture(u1, v1);
               buf.vertex(matrix4f, fx + w, fy + 0.0F, 0.0F).color(fr, fg, fb, n6).texture(u1, v0);
               buf.vertex(matrix4f, fx + 0.0F, fy + 0.0F, 0.0F).color(fr, fg, fb, n6).texture(u0, v0);
            }
            BuiltBuffer built = buf.endNullable();
            if (built != null) {
               BufferRenderer.drawWithGlobalProgram(built);
            }
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
         }
         this.map.clear();
      }
      matrixStack.pop();
   }

   public void method446(MatrixStack var1, String var2, double var3, double var5, int var7) {
      this.method442(var1, var2, var3, var5, var7, false);
   }

   public void method447(MatrixStack var1, String var2, double var3, double var5, int var7, boolean var8) {
      float var52;
      if (var8) {
         var52 = 0.25F;
      } else {
         var52 = 1.0F;
      }

      float var21 = var52;
      float var30 = (var7 >> 16 & 0xFF) / 255.0F;
      float var55 = var21;
      float var22 = var30 * var55;
      float var36 = (var7 >> 8 & 0xFF) / 255.0F;
      float var59 = var21;
      float var23 = var36 * var59;
      float var41 = (var7 & 0xFF) / 255.0F;
      float var62 = var21;
      float var24 = var41 * var62;
      float var50;
      if ((var7 & 0xFF000000) != -16777216) {
         var50 = 1.0F;
      } else {
         float var49 = (var7 >> 24 & 0xFF) / 255.0F;
         float var68 = var21;
         var50 = var49 * var68;
      }

      float var25 = var50;
      double var76 = this.method450(var2) / 2.0F;
      float var72 = (float)(var3 - var76);
      float var73 = (float)var5;
      float var78 = var22;
      float var80 = var23;
      float var18 = var24;
      float var19 = var25;
      float var20 = var21;
      this.method445(var1, var2, var72, var73, var78, var80, var18, var19, var20);
   }

   public void method448(MatrixStack var1, String var2, double var3, double var5, Color var7) {
      this.method444(var1, var2, var3, var5, var7, false);
   }

   public void method449(MatrixStack var1, String var2, double var3, double var5, Color var7, boolean var8) {
      float var23;
      if (var8) {
         var23 = 0.25F;
      } else {
         var23 = 1.0F;
      }

      float var21 = var23;
      double var30 = this.method450(var2) / 2.0F;
      float var26 = (float)(var3 - var30);
      float var27 = (float)var5;
      float var35 = var7.getRed() / 255.0F;
      float var39 = var21;
      float var36 = var35 * var39;
      float var43 = var7.getGreen() / 255.0F;
      float var45 = var21;
      float var44 = var43 * var45;
      float var49 = var7.getBlue() / 255.0F;
      float var51 = var21;
      float var50 = var49 * var51;
      float var55 = var7.getAlpha() / 255.0F;
      float var56 = var21;
      this.method445(var1, var2, var26, var27, var36, var44, var50, var55, var56);
   }

   public float method450(String var1) {
      char[] var5 = method387(var1).toCharArray();
      float var6 = 0.0F;
      float var7 = 0.0F;
      char[] var8 = var5;
      int var9 = var8.length;
      int var10 = 0;

      while (true) {
         int var22 = var10;
         int var3 = var9;
         if (var22 >= var3) {
            float var39 = var6;
            float var47 = var7;
            return Math.max(var39, var47);
         }

         char[] var23 = var8;
         int var41 = var10;
         char var11 = var23[var41];
         if (var11 == '\n') {
            float var36 = var6;
            float var46 = var7;
            var7 = Math.max(var36, var46);
            var6 = 0.0F;
         } else {
            Char2ObjectArrayMap<Data4> var27 = this.char2ObjectArrayMap;
            char var43 = var11;
            Data4 var12 = var27.computeIfAbsent(var43, var1x -> this.method72(var1x));
            float var31;
            if (var12 == null) {
               var31 = 0.0F;
            } else {
               var31 = var12.intVal2();
            }

            float var13 = var31;
            float var32 = var6;
            float var44 = var13;
            float var51 = this.intVal;
            float var45 = var44 / var51;
            var6 = var32 + var45;
         }

         var10++;
      }
   }

   public float method451(String var1) {
      char[] var5 = method387(var1).toCharArray();
      if (var5.length == 0) {
         char[] var19 = new char[]{(char)32};
         var5 = var19;
      }

      float var6 = 0.0F;
      float var7 = 0.0F;
      char[] var8 = var5;
      int var9 = var8.length;
      int var10 = 0;

      while (true) {
         int var26 = var10;
         int var56 = var9;
         if (var26 >= var56) {
            float var54 = var6;
            float var70 = var7;
            return var54 + var70;
         }

         char[] var27 = var8;
         int var57 = var10;
         char var11 = var27[var57];
         if (var11 == '\n') {
            if (var6 == 0.0F) {
               Data4 spaceGlyph = this.char2ObjectArrayMap.computeIfAbsent((char)32, var1x -> this.method72(var1x));
               float var38 = spaceGlyph != null ? spaceGlyph.intVal3() : 0.0F;
               float var63 = this.intVal;
               var6 = var38 / var63;
            }

            float var40 = var7;
            float var64 = var6;
            var7 = var40 + var64;
            var6 = 0.0F;
         } else {
            Char2ObjectArrayMap<Data4> var44 = this.char2ObjectArrayMap;
            char var65 = var11;
            Data4 var75 = var44.computeIfAbsent(var65, var1x -> this.method72(var1x));
            float var48;
            if (var75 == null) {
               var48 = 0.0F;
            } else {
               var48 = var75.intVal3();
            }

            float var49 = var48;
            float var68 = this.intVal;
            float var50 = var49 / var68;
            float var69 = var6;
            var6 = Math.max(var50, var69);
         }

         var10++;
      }
   }

   public float method137() {
      return this.floatVal;
   }

   private Data4 method72(char var1) {
      for (Helper3 var13 : this.objectList) {
         if (var13.method74(var1)) {
            return var13.method72(var1);
         }
      }

      int var41 = (int)Math.floor(var1 / 256.0);
      int var53 = 256 * var41;
      int var47 = var53 + 256;
      Font var49 = this.font;
      Identifier var50 = this.getIdentifier75();
      boolean var51 = net.hachimi.client.impl.module.Font.getFontModule796().isFlag87();
      boolean var52 = net.hachimi.client.impl.module.Font.getFontModule796().isFlag415();
      Helper3 var27 = new Helper3(var53, var47, var49, var50, 5, var51, var52);
      Helper3 var54 = var27;
      ObjectList var29 = this.objectList;
      Helper3 var42 = var54;
      boolean var30 = var29.add(var42);
      return var54.method72(var1);
   }

   @Override
    public void close() {
        try {
            final ObjectListIterator iterator = this.objectList.iterator();
            while (((Iterator)iterator).hasNext()) {
                ((Helper3)((Iterator)iterator).next()).execute51();
            }
            this.objectList.clear();
            this.char2ObjectArrayMap.clear();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }

   public Identifier getIdentifier75() {
      String var8 = "font/storage/" + Helper90.method1290(32);
      return Identifier.of("hachimi", var8);
   }

   public int[] method452(int var1) {
      float var6 = var1 >> 16 & 0xFF;
      float var7 = var1 >> 8 & 0xFF;
      float var8 = var1 & 0xFF;
      float var27;
      if ((var1 & 0xFF000000) != -16777216) {
         var27 = 255.0F;
      } else {
         var27 = var1 >> 24 & 0xFF;
      }

      float var9 = var27;
      int[] var23 = new int[4];
      int var39 = (int)var6;
      var23[0] = var39;
      int var41 = (int)var7;
      var23[1] = var41;
      int var43 = (int)var8;
      var23[2] = var43;
      int var45 = (int)var9;
      var23[3] = var45;
      return var23;
   }

   private int method453(char var1) {
      return switch (var1) {
         case '0' -> Color.BLACK.getRGB();
         case '1' -> -16777046;
         case '2' -> -16733696;
         case '3' -> -16733526;
         case '4' -> -5636096;
         case '5' -> -5635926;
         case '6' -> -22016;
         case '7' -> -5592406;
         case '8' -> -11184811;
         case '9' -> -11184641;
         case 'a' -> -11141291;
         case 'b' -> -11141121;
         case 'c' -> -43691;
         case 'd' -> -43521;
         case 'e' -> -171;
         case 'f' -> -1;
         case 'g' -> Socials.getSocialsModule843().method76();
         case 's' -> Settings.getSettingsModule836().getInteger841();
         default -> -1;
      };
   }
}
