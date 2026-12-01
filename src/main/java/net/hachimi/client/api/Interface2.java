package net.hachimi.client.api;

import net.hachimi.client.api.model.Data4;
import net.minecraft.client.render.VertexConsumerProvider;
import org.joml.Matrix4f;

public interface Interface2 extends Interface30 {
   Interface3 INTERFACE3 = (var0, var1, var2, var4, var6, var7) -> {
      int var17 = var0.method70(var0, var1, var2, var4, var6, var7);
      int var18 = var17;
      if (var7) {
         double var31 = var2 + 1.0;
         double var37 = var4 + 1.0;
         var18 = var0.method70(var0, var1, var31, var37, var6, false);
      }

      int var24 = var17;
      int var27 = var18;
      return Math.max(var24, var27);
   };

   void method67(Matrix4f var1, String var2, double var3, double var5, int var7, boolean var8);

   void method68(Matrix4f var1, Interface3 var2, String var3, double var4, double var6, int var8, boolean var9);

   void method69(Matrix4f var1, Interface3 var2, VertexConsumerProvider var3, String var4, double var5, double var7, int var9, boolean var10);

   int method70(Interface2 var1, char var2, double var3, double var5, int var7, boolean var8);

   int method71(String var1);

   Data4 method72(char var1);

   Data4[] method73();
}
