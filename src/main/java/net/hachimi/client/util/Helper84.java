package net.hachimi.client.util;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.impl.module.Socials;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class Helper84 {
   private static final Map<Integer, Formatting> MAP;

   public static String method1839(Text var0) {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var3 = var1;
      Style var2 = Style.EMPTY;
      Optional var5 = var0.visit((var1x, var2x) -> {
         if (!var2x.isEmpty()) {
            if (var1x.getColor() != null) {
               int var7 = var1x.getColor().getRgb();
               int var46 = var7;
               int var82 = Settings.getSettingsModule836().getInteger841() & 16777215;
               if (var46 == var82) {
                  StringBuilder var49 = var3.append((char)167).append("s");
               } else {
                  int var50 = var7;
                  int var88 = Socials.getSocialsModule843().method76() & 16777215;
                  if (var50 == var88) {
                     StringBuilder var53 = var3.append((char)167).append("g");
                  } else {
                     Map var54 = MAP;
                     Integer var93 = var7;
                     Formatting var8 = (Formatting)var54.get(var93);
                     if (var8 != null) {
                        StringBuilder var59 = var3.append((char)167);
                        char var96 = var8.getCode();
                        StringBuilder var60 = var59.append(var96);
                     }
                  }
               }
            } else if (var1x.isObfuscated()) {
               StringBuilder var42 = var3.append((char)167).append("k");
            } else if (var1x.isBold()) {
               StringBuilder var39 = var3.append((char)167).append("l");
            } else if (var1x.isStrikethrough()) {
               StringBuilder var20 = var3.append((char)167).append("m");
            } else if (var1x.isUnderlined()) {
               StringBuilder var28 = var3.append((char)167).append("n");
            } else if (var1x.isItalic()) {
               StringBuilder var33 = var3.append((char)167).append("o");
            } else {
               StringBuilder var36 = var3.append((char)167).append("r");
            }

            StringBuilder var22 = var3.append(var2x);
         }

         return Optional.empty();
      }, var2);
      return var3.toString();
   }

   public static String method1840(OrderedText var0) {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var2 = var1;
      boolean var4 = var0.accept((var1x, var2x, var3) -> {
         if (var2x.getColor() != null) {
            int var8 = var2x.getColor().getRgb();
            int var14 = var8;
            int var62 = Settings.getSettingsModule836().getInteger841() & 16777215;
            if (var14 == var62) {
               StringBuilder var17 = var2.append((char)167).append("s");
            } else {
               int var21 = var8;
               int var69 = Socials.getSocialsModule843().method76() & 16777215;
               if (var21 == var69) {
                  StringBuilder var31 = var2.append((char)167).append("g");
               } else {
                  Map var22 = MAP;
                  Integer var71 = var8;
                  Formatting var9 = (Formatting)var22.get(var71);
                  if (var9 != null) {
                     StringBuilder var27 = var2.append((char)167);
                     char var74 = var9.getCode();
                     StringBuilder var28 = var27.append(var74);
                  }
               }
            }
         } else if (var2x.isObfuscated()) {
            StringBuilder var36 = var2.append((char)167).append("k");
         } else if (var2x.isBold()) {
            StringBuilder var59 = var2.append((char)167).append("l");
         } else if (var2x.isStrikethrough()) {
            StringBuilder var56 = var2.append((char)167).append("m");
         } else if (var2x.isUnderlined()) {
            StringBuilder var53 = var2.append((char)167).append("n");
         } else if (var2x.isItalic()) {
            StringBuilder var47 = var2.append((char)167).append("o");
         } else {
            StringBuilder var50 = var2.append((char)167).append("r");
         }

         StringBuilder var19 = var2.appendCodePoint(var3);
         return true;
      });
      return var2.toString();
   }

   static {
      Stream<Formatting> var4 = Stream.of(Formatting.values()).filter(Formatting::isColor);
      Function<Formatting, Formatting> var2 = Function.identity();
      Collector<Formatting, ?, ImmutableMap<Integer, Formatting>> var8 = ImmutableMap.toImmutableMap(Formatting::getColorValue, var2);
      MAP = var4.collect(var8);
   }
}
