package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface11;
import net.hachimi.client.api.Interface12;
import net.hachimi.client.api.Interface13;
import net.hachimi.client.api.Interface14;
import net.hachimi.client.api.Interface15;
import net.hachimi.client.api.Interface16;
import net.hachimi.client.api.Interface17;
import net.hachimi.client.api.Interface18;
import net.hachimi.client.api.Interface20;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.gl.JsonEffectShaderProgram;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.ShaderProgram;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class ButGotHelper
   extends Helper22
   implements Interface12,
   Interface14,
   Interface16,
   Interface18,
   Interface11,
   Interface13,
   Interface15,
   Interface17,
   Interface20 {
   private static final GlUniform[] ARRAY;
   private final int intVal;
   private GlUniform[] array;
   private int intVal1;
   private int intVal2;
   private int intVal3;
   private int intVal4;
   private float floatVal;
   private float floatVal5;
   private float floatVal6;
   private float floatVal7;
   private boolean flag;
   static final boolean FLAG;

   public ButGotHelper(String var1, int var2) {
      super(var1);
      GlUniform[] var8 = ARRAY;
      this.array = var8;
      this.flag = true;
      this.intVal = var2;
   }

   @Override
   public boolean method249(List<PostEffectPass> var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var5 = var2;
      Iterator var6 = var1.iterator();

      while (var6.hasNext()) {
         JsonEffectShaderProgram var24 = ((PostEffectPass)var6.next()).getProgram();
         String var37 = this.string;
         GlUniform var8 = var24.getUniformByName(var37);
         if (var8 != null) {
            int var28 = var8.getCount();
            int var39 = this.intVal;
            if (var28 != var39) {
               int var43 = this.intVal;
               int var45 = var8.getCount();
               String var44 = "Mismatched number of values, expected " + var43 + " but JSON definition declares " + var45;
               IllegalStateException var31 = new IllegalStateException(var44);
               throw var31;
            }

            ArrayList var29 = var5;
            GlUniform var40 = var8;
            boolean var30 = var29.add(var40);
         }
      }

      if (var5.size() > 0) {
         ArrayList var32 = var5;
         GlUniform[] var41 = new GlUniform[0];
         GlUniform[] var34 = (GlUniform[])var32.toArray(var41);
         this.array = var34;
         this.execute253();
         return true;
      } else {
         GlUniform[] var35 = ARRAY;
         this.array = var35;
         return false;
      }
   }

   @Override
   public boolean method251(ShaderProgram var1) {
      String var14 = this.string;
      GlUniform var6 = var1.getUniform(var14);
      if (var6 != null) {
         GlUniform[] var17 = new GlUniform[1];
         GlUniform var5 = var6;
         var17[0] = var5;
         this.array = var17;
         this.execute253();
         return true;
      } else {
         GlUniform[] var15 = ARRAY;
         this.array = var15;
         return false;
      }
   }

   private void execute253() {
      if (!this.flag) {
         GlUniform[] var6 = this.array;
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            int var16 = var8;
            int var2 = var7;
            if (var16 >= var2) {
               return;
            }

            GlUniform[] var17 = var6;
            int var27 = var8;
            GlUniform var9 = var17[var27];
            if (var9.getIntData() != null) {
               GlUniform var21 = var9;
               int var29 = this.intVal1;
               int var32 = this.intVal2;
               int var35 = this.intVal3;
               int var38 = this.intVal4;
               var21.setForDataType(var29, var32, var35, var38);
            } else if (!FLAG) {
               if (var9.getFloatData() == null) {
                  AssertionError var26 = new AssertionError();
                  throw var26;
               }

               GlUniform var25 = var9;
               ButGotHelper var30 = this;
               float var31 = var30.floatVal;
               ButGotHelper var33 = this;
               float var34 = var33.floatVal5;
               ButGotHelper var36 = this;
               float var37 = var36.floatVal6;
               ButGotHelper var39 = this;
               float var40 = var39.floatVal7;
               var25.setForDataType(var31, var34, var37, var40);
            } else {
               GlUniform var41 = var9;
               ButGotHelper var42 = this;
               float var43 = var42.floatVal;
               ButGotHelper var44 = this;
               float var45 = var44.floatVal5;
               ButGotHelper var46 = this;
               float var47 = var46.floatVal6;
               ButGotHelper var48 = this;
               float var49 = var48.floatVal7;
               var41.setForDataType(var43, var45, var47, var49);
            }

            var8++;
         }
      }
   }

   @Override
   public void setValue257(int var1) {
      GlUniform[] var4 = this.array;
      if (var4.length > 0) {
         GlUniform[] var6;
         int var7;
         int var8;
         if (!this.flag) {
            if (this.intVal1 == var1) {
               return;
            }

            GlUniform[] var18 = var4;
            var6 = var18;
            GlUniform[] var19 = var6;
            int var20 = var19.length;
            var7 = var20;
            byte var21 = 0;
            var8 = var21;
         } else {
            GlUniform[] var32 = var4;
            var6 = var32;
            GlUniform[] var33 = var6;
            int var34 = var33.length;
            var7 = var34;
            byte var35 = 0;
            var8 = var35;
         }

         while (true) {
            int var22 = var8;
            int var28 = var7;
            if (var22 >= var28) {
               this.intVal1 = var1;
               this.flag = false;
               break;
            }

            GlUniform[] var25 = var6;
            int var31 = var8;
            var25[var31].set(var1);
            var8++;
         }
      }
   }

   @Override
   public void method269(int var1, int var2) {
      GlUniform[] var6 = this.array;
      if (var6.length > 0) {
         GlUniform[] var8;
         int var9;
         int var10;
         if (!this.flag && this.intVal1 == var1) {
            if (this.intVal2 == var2) {
               return;
            }

            GlUniform[] var39 = var6;
            var8 = var39;
            GlUniform[] var40 = var8;
            int var41 = var40.length;
            var9 = var41;
            byte var42 = 0;
            var10 = var42;
         } else {
            GlUniform[] var22 = var6;
            var8 = var22;
            GlUniform[] var23 = var8;
            int var24 = var23.length;
            var9 = var24;
            byte var25 = 0;
            var10 = var25;
         }

         while (true) {
            int var26 = var10;
            int var34 = var9;
            if (var26 >= var34) {
               this.intVal1 = var1;
               this.intVal2 = var2;
               this.flag = false;
               break;
            }

            GlUniform[] var30 = var8;
            int var38 = var10;
            var30[var38].set(var1, var2);
            var10++;
         }
      }
   }

   @Override
   public void method270(int var1, int var2, int var3) {
      GlUniform[] var8 = this.array;
      if (var8.length > 0) {
         GlUniform[] var10;
         int var11;
         int var12;
         if (!this.flag && this.intVal1 == var1 && this.intVal2 == var2) {
            if (this.intVal3 == var3) {
               return;
            }

            GlUniform[] var46 = var8;
            var10 = var46;
            GlUniform[] var47 = var10;
            int var48 = var47.length;
            var11 = var48;
            byte var49 = 0;
            var12 = var49;
         } else {
            GlUniform[] var26 = var8;
            var10 = var26;
            GlUniform[] var27 = var10;
            int var28 = var27.length;
            var11 = var28;
            byte var29 = 0;
            var12 = var29;
         }

         while (true) {
            int var30 = var12;
            int var40 = var11;
            if (var30 >= var40) {
               this.intVal1 = var1;
               this.intVal2 = var2;
               this.intVal3 = var3;
               this.flag = false;
               break;
            }

            GlUniform[] var35 = var10;
            int var45 = var12;
            var35[var45].set(var1, var2, var3);
            var12++;
         }
      }
   }

   @Override
   public void method271(int var1, int var2, int var3, int var4) {
      GlUniform[] var10 = this.array;
      if (var10.length > 0) {
         GlUniform[] var12;
         int var13;
         int var14;
         if (!this.flag && this.intVal1 == var1 && this.intVal2 == var2 && this.intVal3 == var3) {
            if (this.intVal4 == var4) {
               return;
            }

            GlUniform[] var48 = var10;
            var12 = var48;
            GlUniform[] var49 = var12;
            int var50 = var49.length;
            var13 = var50;
            byte var51 = 0;
            var14 = var51;
         } else {
            GlUniform[] var30 = var10;
            var12 = var30;
            GlUniform[] var31 = var12;
            int var32 = var31.length;
            var13 = var32;
            byte var33 = 0;
            var14 = var33;
         }

         while (true) {
            int var34 = var14;
            int var46 = var13;
            if (var34 >= var46) {
               this.intVal1 = var1;
               this.intVal2 = var2;
               this.intVal3 = var3;
               this.intVal4 = var4;
               this.flag = false;
               break;
            }

            GlUniform[] var35 = var12;
            int var47 = var14;
            var35[var47].set(var1, var2, var3, var4);
            var14++;
         }
      }
   }

   @Override
   public void setValue272(float var1) {
      GlUniform[] var4 = this.array;
      if (var4.length > 0) {
         GlUniform[] var6;
         int var7;
         int var8;
         if (!this.flag) {
            if (this.floatVal == var1) {
               return;
            }

            GlUniform[] var19 = var4;
            var6 = var19;
            GlUniform[] var20 = var6;
            int var21 = var20.length;
            var7 = var21;
            byte var22 = 0;
            var8 = var22;
         } else {
            GlUniform[] var33 = var4;
            var6 = var33;
            GlUniform[] var34 = var6;
            int var35 = var34.length;
            var7 = var35;
            byte var36 = 0;
            var8 = var36;
         }

         while (true) {
            int var23 = var8;
            int var29 = var7;
            if (var23 >= var29) {
               this.floatVal = var1;
               this.flag = false;
               break;
            }

            GlUniform[] var26 = var6;
            int var32 = var8;
            var26[var32].set(var1);
            var8++;
         }
      }
   }

   @Override
   public void method273(float var1, float var2) {
      GlUniform[] var6 = this.array;
      if (var6.length > 0) {
         GlUniform[] var8;
         int var9;
         int var10;
         if (!this.flag && this.floatVal == var1) {
            if (this.floatVal5 == var2) {
               return;
            }

            GlUniform[] var38 = var6;
            var8 = var38;
            GlUniform[] var39 = var8;
            int var40 = var39.length;
            var9 = var40;
            byte var41 = 0;
            var10 = var41;
         } else {
            GlUniform[] var24 = var6;
            var8 = var24;
            GlUniform[] var25 = var8;
            int var26 = var25.length;
            var9 = var26;
            byte var27 = 0;
            var10 = var27;
         }

         while (true) {
            int var28 = var10;
            int var36 = var9;
            if (var28 >= var36) {
               this.floatVal = var1;
               this.floatVal5 = var2;
               this.flag = false;
               break;
            }

            GlUniform[] var29 = var8;
            int var37 = var10;
            var29[var37].set(var1, var2);
            var10++;
         }
      }
   }

   @Override
   public void setValue274(Vector2f var1) {
      float var5 = var1.x();
      float var6 = var1.y();
      this.method273(var5, var6);
   }

   @Override
   public void method275(float var1, float var2, float var3) {
      GlUniform[] var8 = this.array;
      if (var8.length > 0) {
         GlUniform[] var10;
         int var11;
         int var12;
         if (!this.flag && this.floatVal == var1 && this.floatVal5 == var2) {
            if (this.floatVal6 == var3) {
               return;
            }

            GlUniform[] var45 = var8;
            var10 = var45;
            GlUniform[] var46 = var10;
            int var47 = var46.length;
            var11 = var47;
            byte var48 = 0;
            var12 = var48;
         } else {
            GlUniform[] var29 = var8;
            var10 = var29;
            GlUniform[] var30 = var10;
            int var31 = var30.length;
            var11 = var31;
            byte var32 = 0;
            var12 = var32;
         }

         while (true) {
            int var33 = var12;
            int var43 = var11;
            if (var33 >= var43) {
               this.floatVal = var1;
               this.floatVal5 = var2;
               this.floatVal6 = var3;
               this.flag = false;
               break;
            }

            GlUniform[] var34 = var10;
            int var44 = var12;
            var34[var44].set(var1, var2, var3);
            var12++;
         }
      }
   }

   @Override
   public void setValue276(Vector3f var1) {
      float var6 = var1.x();
      float var7 = var1.y();
      float var8 = var1.z();
      this.method275(var6, var7, var8);
   }

   @Override
   public void method277(float var1, float var2, float var3, float var4) {
      GlUniform[] var10 = this.array;
      if (var10.length > 0) {
         GlUniform[] var12;
         int var13;
         int var14;
         if (!this.flag && this.floatVal == var1 && this.floatVal5 == var2 && this.floatVal6 == var3) {
            if (this.floatVal7 == var4) {
               return;
            }

            GlUniform[] var52 = var10;
            var12 = var52;
            GlUniform[] var53 = var12;
            int var54 = var53.length;
            var13 = var54;
            byte var55 = 0;
            var14 = var55;
         } else {
            GlUniform[] var34 = var10;
            var12 = var34;
            GlUniform[] var35 = var12;
            int var36 = var35.length;
            var13 = var36;
            byte var37 = 0;
            var14 = var37;
         }

         while (true) {
            int var38 = var14;
            int var50 = var13;
            if (var38 >= var50) {
               this.floatVal = var1;
               this.floatVal5 = var2;
               this.floatVal6 = var3;
               this.floatVal7 = var4;
               this.flag = false;
               break;
            }

            GlUniform[] var39 = var12;
            int var51 = var14;
            var39[var51].set(var1, var2, var3, var4);
            var14++;
         }
      }
   }

   @Override
   public void setValue278(Vector4f var1) {
      float var7 = var1.x();
      float var8 = var1.y();
      float var9 = var1.z();
      float var10 = var1.w();
      this.method277(var7, var8, var9, var10);
   }

   @Override
   public void setValue279(Matrix4f var1) {
      GlUniform[] var4 = this.array;
      if (var4.length > 0) {
         GlUniform[] var6 = var4;
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            int var18 = var8;
            int var3 = var7;
            if (var18 >= var3) {
               return;
            }

            GlUniform[] var19 = var6;
            int var22 = var8;
            var19[var22].set(var1);
            var8++;
         }
      }
   }

   @Override
   public void setValue280(float[] var1) {
      int var12 = this.intVal;
      int var27 = var1.length;
      if (var12 != var27) {
         int var31 = this.intVal;
         int var33 = var1.length;
         String var32 = "Mismatched values size, expected " + var31 + " but got " + var33;
         IllegalArgumentException var13 = new IllegalArgumentException(var32);
         throw var13;
      }

      GlUniform[] var6 = this.array;
      if (var6.length > 0) {
         GlUniform[] var8 = var6;
         int var9 = var8.length;
         int var10 = 0;

         while (true) {
            int var23 = var10;
            int var28 = var9;
            if (var23 >= var28) {
               return;
            }

            GlUniform[] var24 = var8;
            int var29 = var10;
            var24[var29].set(var1);
            var10++;
         }
      }
   }

   static {
      boolean var9;
      if (!ButGotHelper.class.desiredAssertionStatus()) {
         var9 = true;
      } else {
         var9 = false;
      }

      FLAG = var9;
      ARRAY = new GlUniform[0];
   }
}
