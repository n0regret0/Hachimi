package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class Helper10 {
   public static final Helper11 HELPER11;
   public static final Helper11 HELPER111;
   public static final Helper11 HELPER112;
   private static final List<Runnable> LIST;
   private static boolean flag = false;

   public static void execute142() {
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      RenderSystem.disableCull();
      RenderSystem.enableBlend();
      RenderSystem.blendFunc(770, 771);
      RenderSystem.disableDepthTest();
      flag = true;
   }

   public static void execute143() {
      flag = false;
      RenderSystem.enableDepthTest();
      RenderSystem.disableBlend();
      RenderSystem.enableCull();
      GL11.glDisable(2848);
      Iterator var1 = LIST.iterator();

      while (var1.hasNext()) {
         ((Runnable)var1.next()).run();
      }

      LIST.clear();
   }

   public static void setValue144(Runnable var0) {
      if (flag) {
         boolean var5 = LIST.add(var0);
      } else {
         var0.run();
      }
   }

   public static Matrix4d method145(Matrix4f var0) {
      double var19 = var0.m00();
      double var22 = var0.m01();
      double var25 = var0.m02();
      double var28 = var0.m03();
      double var31 = var0.m10();
      double var34 = var0.m11();
      double var37 = var0.m12();
      double var40 = var0.m13();
      double var43 = var0.m20();
      double var46 = var0.m21();
      double var49 = var0.m22();
      double var52 = var0.m23();
      double var55 = var0.m30();
      double var58 = var0.m31();
      double var61 = var0.m32();
      double var64 = var0.m33();
      return new Matrix4d(var19, var22, var25, var28, var31, var34, var37, var40, var43, var46, var49, var52, var55, var58, var61, var64);
   }

   static {
      DrawMode var1 = DrawMode.QUADS;
      VertexFormat var2 = VertexFormats.POSITION_COLOR;
      Helper11 var0 = new Helper11(var1, var2);
      HELPER11 = var0;
      DrawMode var7 = DrawMode.QUADS;
      VertexFormat var9 = VertexFormats.POSITION_TEXTURE;
      Helper11 var3 = new Helper11(var7, var9);
      HELPER111 = var3;
      DrawMode var8 = DrawMode.LINES;
      VertexFormat var10 = VertexFormats.LINES;
      Helper11 var4 = new Helper11(var8, var10);
      HELPER112 = var4;
      ArrayList var5 = new ArrayList();
      LIST = var5;
   }
}
