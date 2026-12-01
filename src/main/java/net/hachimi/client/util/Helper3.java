package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.RenderingHints.Key;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.model.Data4;
import net.hachimi.client.mixin.NativeImageAccessor;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryUtil;

public class Helper3 implements Interface30 {
   private final char field;
   private final char field1;
   private final Font font;
   private final Identifier identifier;
   private final int intVal;
   private int intVal2;
   private int intVal3;
   private final Char2ObjectArrayMap<Data4> char2ObjectArrayMap;
   private boolean flag;
   private final boolean flag4;
   private final boolean flag5;

   public Helper3(char var1, char var2, Font var3, Identifier var4, int var5, boolean var6, boolean var7) {
      Char2ObjectArrayMap var9 = new Char2ObjectArrayMap();
      this.char2ObjectArrayMap = var9;
      this.field = var1;
      this.field1 = var2;
      this.font = var3;
      this.identifier = var4;
      this.intVal = var5;
      this.flag4 = var6;
      this.flag5 = var7;
   }

   public Data4 method72(char var1) {
      if (!this.flag) {
         this.execute52();
      }

      return this.char2ObjectArrayMap.get(var1);
   }

   public void execute51() {
      TextureManager var3 = MINECRAFTCLIENT.getTextureManager();
      Identifier var7 = this.identifier;
      var3.destroyTexture(var7);
      this.char2ObjectArrayMap.clear();
      this.flag = false;
   }

   public boolean method74(char var1) {
      char var6 = this.field;
      boolean var5;
      if (var1 >= var6) {
         char var8 = this.field1;
         if (var1 < var8) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   public void execute52() {
      if (!this.flag) {
         ArrayList<Data4> var26 = new ArrayList<>();
         ArrayList<Data4> var9 = var26;
         char var28 = this.field1;
         char var113 = this.field;
         int var10 = var28 - var113 - 1;
         int var11 = (int)(Math.ceil(Math.sqrt(var10)) * 1.5);
         int var12 = 0;
         int var13 = 0;
         int var14 = 0;
         int var15 = 0;
         int var16 = 0;
         int var17 = 0;
         int var18 = 0;
         AffineTransform var150 = new AffineTransform();
         boolean var176 = this.flag4;
         boolean var190 = this.flag5;
         FontRenderContext var48 = new FontRenderContext(var150, var176, var190);
         FontRenderContext var19 = var48;

         while (true) {
            int var49 = var12;
            int var115 = var10;
            if (var49 > var115) {
               int var151 = var14;
               int var178 = this.intVal;
               int var153 = Math.max(var151 + var178, 1);
               int var180 = var15;
               int var192 = this.intVal;
               int var182 = Math.max(var180 + var192, 1);
               BufferedImage var50 = new BufferedImage(var153, var182, 2);
               BufferedImage var20 = var50;
               int var117 = var20.getWidth();
               this.intVal2 = var117;
               int var119 = var20.getHeight();
               this.intVal3 = var119;
               Graphics2D var21 = var20.createGraphics();
               Graphics2D var55 = var21;
               Color var120 = new Color(255, 255, 255, 0);
               var55.setColor(var120);
               Graphics2D var56 = var21;
               int var185 = this.intVal2;
               int var197 = this.intVal3;
               var56.fillRect(0, 0, var185, var197);
               Graphics2D var57 = var21;
               Color var122 = Color.WHITE;
               var57.setColor(var122);
               Graphics2D var58 = var21;
               Key var123 = RenderingHints.KEY_FRACTIONALMETRICS;
               Object var157;
               if (this.flag5) {
                  var157 = RenderingHints.VALUE_FRACTIONALMETRICS_ON;
               } else {
                  var157 = RenderingHints.VALUE_FRACTIONALMETRICS_OFF;
               }

               var58.setRenderingHint(var123, var157);
               Graphics2D var59 = var21;
               Key var124 = RenderingHints.KEY_ANTIALIASING;
               Object var167;
               if (this.flag4) {
                  var167 = RenderingHints.VALUE_ANTIALIAS_ON;
               } else {
                  var167 = RenderingHints.VALUE_ANTIALIAS_OFF;
               }

               var59.setRenderingHint(var124, var167);
               Graphics2D var60 = var21;
               Key var125 = RenderingHints.KEY_TEXT_ANTIALIASING;
               Object var162;
               if (this.flag4) {
                  var162 = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;
               } else {
                  var162 = RenderingHints.VALUE_TEXT_ANTIALIAS_OFF;
               }

               var60.setRenderingHint(var125, var162);

               for (Data4 var23 : var9) {
                  Graphics2D var68 = var21;
                  Font var127 = this.font;
                  var68.setFont(var127);
                  FontMetrics var24 = var21.getFontMetrics();
                  Graphics2D var71 = var21;
                  String var130 = String.valueOf(var23.field());
                  int var164 = var23.intVal();
                  int var187 = var23.intVal1();
                  int var199 = var24.getAscent();
                  int var188 = var187 + var199;
                  var71.drawString(var130, var164, var188);
                  Char2ObjectArrayMap var73 = this.char2ObjectArrayMap;
                  char var132 = var23.field();
                  Data4 var165 = var23;
                  Object var74 = var73.put(var132, var165);
               }

               Identifier var134 = this.identifier;
               BufferedImage var166 = var20;
               this.method78(var134, var166);
               this.flag = true;
               return;
            }

            char var78 = this.field;
            int var136 = var12;
            char var203 = (char)(var78 + var136);
            Font var82 = this.font;
            String var138 = String.valueOf(var203);
            FontRenderContext var168 = var19;
            Rectangle2D var204 = var82.getStringBounds(var138, var168);
            int var205 = (int)Math.ceil(var204.getWidth());
            int var206 = (int)Math.ceil(var204.getHeight());
            var12++;
            int var96 = var14;
            int var139 = var16;
            int var169 = var205;
            int var140 = var139 + var169;
            var14 = Math.max(var96, var140);
            int var98 = var15;
            int var141 = var17;
            int var170 = var206;
            int var142 = var141 + var170;
            var15 = Math.max(var98, var142);
            int var100 = var13;
            int var143 = var11;
            if (var100 >= var143) {
               var16 = 0;
               int var102 = var17;
               int var144 = var18;
               int var172 = this.intVal;
               int var145 = var144 + var172;
               var17 = var102 + var145;
               var13 = 0;
               var18 = 0;
            }

            int var106 = var18;
            int var146 = var206;
            var18 = Math.max(var106, var146);
            ArrayList var108 = var9;
            int var189 = var16;
            int var200 = var17;
            int var201 = var205;
            int var202 = var206;
            char var7 = var203;
            Data4 var147 = new Data4(var189, var200, var201, var202, var7, this);
            boolean var109 = var108.add(var147);
            int var110 = var16;
            int var148 = var205;
            int var174 = this.intVal;
            int var149 = var148 + var174;
            var16 = var110 + var149;
            var13++;
         }
      }
   }

   public Identifier getIdentifier75() {
      return this.identifier;
   }

   public int method76() {
      return this.intVal2;
   }

   public int method77() {
      return this.intVal3;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void method78(Identifier var1, BufferedImage var2) {
      int var8;
      int var9;
      NativeImage var10;
      IntBuffer var13;
      WritableRaster var14;
      ColorModel var15;
      Object var83;
      label112: {
         int var17;
         label116: {
            int var16;
            label117: {
               label118: {
                  label119: {
                     label107: {
                        try {
                           var8 = var2.getWidth();
                           var9 = var2.getHeight();
                           Format var4 = Format.RGBA;
                           int var5 = var8;
                           int var6 = var9;
                           NativeImage var29 = new NativeImage(var4, var5, var6, false);
                           var10 = var29;
                           long var34 = ((NativeImageAccessor)(Object)var10).hookGetPointer();
                           int var103 = var10.getWidth();
                           int var114 = var10.getHeight();
                           int var104 = var103 * var114;
                           var13 = MemoryUtil.memIntBuffer(var34, var104);
                           var14 = var2.getRaster();
                           var15 = var2.getColorModel();
                           var16 = var14.getNumBands();
                           var17 = var14.getDataBuffer().getDataType();
                           switch (var17) {
                              case 0:
                                 break;
                              case 1:
                                 break label107;
                              case 3:
                                 break label119;
                              case 4:
                                 break label118;
                              case 5:
                                 break label117;
                              default:
                                 break label116;
                           }
                        } catch (Throwable var130) {
                           var130.printStackTrace();
                           return;
                        }

                        try {
                           var83 = new byte[var16];
                           break label112;
                        } catch (Throwable var129) {
                           var129.printStackTrace();
                           return;
                        }
                     }

                     try {
                        var83 = new short[var16];
                        break label112;
                     } catch (Throwable var128) {
                        var128.printStackTrace();
                        return;
                     }
                  }

                  try {
                     var83 = new int[var16];
                     break label112;
                  } catch (Throwable var127) {
                     var127.printStackTrace();
                     return;
                  }
               }

               try {
                  var83 = new float[var16];
                  break label112;
               } catch (Throwable var126) {
                  var126.printStackTrace();
                  return;
               }
            }

            try {
               var83 = new double[var16];
               break label112;
            } catch (Throwable var125) {
               var125.printStackTrace();
               return;
            }
         }

         try {
            String var112 = "Unknown data buffer type: " + var17;
            IllegalArgumentException var84 = new IllegalArgumentException(var112);
            throw var84;
         } catch (Throwable var124) {
            var124.printStackTrace();
            return;
         }
      }

      Object var18;
      int var19;
      try {
         var18 = var83;
         var19 = 0;
      } catch (Throwable var121) {
         var121.printStackTrace();
         return;
      }

      while (true) {
         int var20;
         try {
            int var49 = var19;
            int var85 = var9;
            if (var49 >= var85) {
               break;
            }

            var20 = 0;
         } catch (Throwable var122) {
            var122.printStackTrace();
            return;
         }

         while (true) {
            try {
               int var61 = var20;
               int var89 = var8;
               if (var61 < var89) {
                  WritableRaster var62 = var14;
                  int var90 = var20;
                  int var108 = var19;
                  Object var115 = var18;
                  Object var63 = var62.getDataElements(var90, var108, var115);
                  ColorModel var64 = var15;
                  Object var91 = var18;
                  int var21 = var64.getAlpha(var91);
                  ColorModel var66 = var15;
                  Object var92 = var18;
                  int var22 = var66.getRed(var92);
                  ColorModel var68 = var15;
                  Object var93 = var18;
                  int var23 = var68.getGreen(var93);
                  ColorModel var70 = var15;
                  Object var94 = var18;
                  int var24 = var70.getBlue(var94);
                  int var73 = var21 << 24;
                  int var97 = var24 << 16;
                  int var74 = var73 | var97;
                  int var99 = var23 << 8;
                  int var75 = var74 | var99;
                  int var100 = var22;
                  int var25 = var75 | var100;
                  IntBuffer var77 = var13;
                  int var101 = var25;
                  IntBuffer var78 = var77.put(var101);
                  var20++;
                  continue;
               }
            } catch (Throwable var123) {
               var123.printStackTrace();
               return;
            }

            try {
               var19++;
               break;
            } catch (Throwable var120) {
               var120.printStackTrace();
               return;
            }
         }
      }

      NativeImageBackedTexture var117;
      try {
         NativeImage var105 = var10;
         NativeImageBackedTexture var50 = new NativeImageBackedTexture(var105);
         var117 = var50;
         var117.upload();
         var117.setFilter(true, true);
         if (RenderSystem.isOnRenderThread()) {
            TextureManager var55 = MINECRAFTCLIENT.getTextureManager();
            NativeImageBackedTexture var107 = var117;
            var55.registerTexture(var1, var107);
            return;
         }
      } catch (Throwable var119) {
         var119.printStackTrace();
         return;
      }

      try {
         NativeImageBackedTexture var88 = var117;
         RenderSystem.recordRenderCall(() -> MINECRAFTCLIENT.getTextureManager().registerTexture(var1, var88));
      } catch (Throwable var118) {
         var118.printStackTrace();
      }
   }
}
