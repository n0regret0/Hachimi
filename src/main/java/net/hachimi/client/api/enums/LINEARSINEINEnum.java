package net.hachimi.client.api.enums;

public enum LINEARSINEINEnum {
   LINEAR {
      @Override
      public double ease(double var1) {
         return var1;
      }
   },
   SINE_IN {
      @Override
      public double ease(double var1) {
         double var15 = Math.cos(var1 * 3.141592653589793 / 2.0);
         return 1.0 - var15;
      }
   },
   SINE_OUT {
      @Override
      public double ease(double var1) {
         return Math.sin(var1 * 3.141592653589793 / 2.0);
      }
   },
   SINE_IN_OUT {
      @Override
      public double ease(double var1) {
         return -(Math.cos(3.141592653589793 * var1) - 1.0) / 2.0;
      }
   },
   CUBIC_IN {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 3.0);
      }
   },
   CUBIC_OUT {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(1.0 - var1, 3.0);
         return 1.0 - var13;
      }
   },
   CUBIC_IN_OUT {
      @Override
      public double ease(double var1) {
         double var14;
         if (var1 < 0.5) {
            double var28 = Math.pow(var1, 3.0);
            var14 = 4.0 * var28;
         } else {
            double var24 = Math.pow(-2.0 * var1 + 2.0, 3.0) / 2.0;
            var14 = 1.0 - var24;
         }

         return var14;
      }
   },
   QUAD_IN {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 2.0);
      }
   },
   QUAD_OUT {
      @Override
      public double ease(double var1) {
         double var13 = 1.0 - var1;
         double var19 = 1.0 - var1;
         double var15 = var13 * var19;
         return 1.0 - var15;
      }
   },
   QUAD_IN_OUT {
      @Override
      public double ease(double var1) {
         double var12;
         if (var1 < 0.5) {
            double var28 = Math.pow(var1, 4.0);
            var12 = 8.0 * var28;
         } else {
            double var24 = Math.pow(-2.0 * var1 + 2.0, 4.0) / 2.0;
            var12 = 1.0 - var24;
         }

         return var12;
      }
   },
   QUART_IN {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 4.0);
      }
   },
   QUART_OUT {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(1.0 - var1, 4.0);
         return 1.0 - var13;
      }
   },
   QUART_IN_OUT {
      @Override
      public double ease(double var1) {
         double var12;
         if (var1 < 0.5) {
            double var18 = Math.pow(var1, 4.0);
            var12 = 8.0 * var18;
         } else {
            double var28 = Math.pow(-2.0 * var1 + 2.0, 4.0) / 2.0;
            var12 = 1.0 - var28;
         }

         return var12;
      }
   },
   QUINT_IN {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 5.0);
      }
   },
   QUINT_OUT {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(1.0 - var1, 5.0);
         return 1.0 - var13;
      }
   },
   QUINT_IN_OUT {
      @Override
      public double ease(double var1) {
         double var12;
         if (var1 < 0.5) {
            double var28 = Math.pow(var1, 5.0);
            var12 = 16.0 * var28;
         } else {
            double var24 = Math.pow(-2.0 * var1 + 2.0, 5.0) / 2.0;
            var12 = 1.0 - var24;
         }

         return var12;
      }
   },
   CIRC_IN {
      @Override
      public double ease(double var1) {
         double var17 = Math.pow(var1, 2.0);
         double var15 = Math.sqrt(1.0 - var17);
         return 1.0 - var15;
      }
   },
   CIRC_OUT {
      @Override
      public double ease(double var1) {
         double var15 = Math.pow(var1 - 1.0, 2.0);
         return Math.sqrt(1.0 - var15);
      }
   },
   CIRC_IN_OUT {
      @Override
      public double ease(double var1) {
         double var20;
         if (var1 < 0.5) {
            double var54 = Math.pow(2.0 * var1, 2.0);
            double var42 = Math.sqrt(1.0 - var54);
            var20 = (1.0 - var42) / 2.0;
         } else {
            double var32 = Math.pow(-2.0 * var1 + 2.0, 2.0);
            var20 = (Math.sqrt(1.0 - var32) + 1.0) / 2.0;
         }

         return var20;
      }
   },
   EXPO_IN {
      @Override
      public double ease(double var1) {
         double var17 = 10.0 * var1 - 10.0;
         double var13 = Math.pow(2.0, var17);
         return Math.min(0.0, var13);
      }
   },
   EXPO_OUT {
      @Override
      public double ease(double var1) {
         double var19 = -10.0 * var1;
         double var15 = Math.pow(2.0, var19);
         return Math.max(1.0 - var15, 1.0);
      }
   },
   EXPO_IN_OUT {
      @Override
      public double ease(double var1) {
         double var22;
         if (var1 == 0.0) {
            var22 = 0.0;
         } else if (var1 == 1.0) {
            var22 = 1.0;
         } else if (var1 < 0.5) {
            double var36 = 20.0 * var1 - 10.0;
            var22 = Math.pow(2.0, var36) / 2.0;
         } else {
            double var52 = -20.0 * var1 + 10.0;
            double var42 = Math.pow(2.0, var52);
            var22 = (2.0 - var42) / 2.0;
         }

         return var22;
      }
   },
   ELASTIC_IN {
      @Override
      public double ease(double var1) {
         double var19;
         if (var1 == 0.0) {
            var19 = 0.0;
         } else if (var1 == 1.0) {
            var19 = 1.0;
         } else {
            double var27 = 10.0 * var1 - 10.0;
            double var17 = -Math.pow(2.0, var27);
            double var37 = Math.sin((var1 * 10.0 - 10.75) * 2.0943951023931953);
            var19 = var17 * var37;
         }

         return var19;
      }
   },
   ELASTIC_OUT {
      @Override
      public double ease(double var1) {
         double var19;
         if (var1 == 0.0) {
            var19 = 0.0;
         } else if (var1 == 1.0) {
            var19 = 1.0;
         } else {
            double var25 = -10.0 * var1;
            double var15 = Math.pow(2.0, var25);
            double var35 = Math.sin((var1 * 10.0 - 0.75) * 2.0943951023931953);
            var19 = var15 * var35 + 1.0;
         }

         return var19;
      }
   },
   ELASTIC_IN_OUT {
      @Override
      public double ease(double var1) {
         double var9 = Math.sin((20.0 * var1 - 11.125) * 1.3962634015954636);
         double var44;
         if (var1 == 0.0) {
            var44 = 0.0;
         } else if (var1 == 1.0) {
            var44 = 1.0;
         } else if (var1 < 0.5) {
            double var72 = 20.0 * var1 - 10.0;
            double var38 = Math.pow(2.0, var72);
            double var74 = var9;
            var44 = -(var38 * var74) / 2.0;
         } else {
            double var60 = -20.0 * var1 + 10.0;
            double var30 = Math.pow(2.0, var60);
            double var62 = var9;
            var44 = var30 * var62 / 2.0 + 1.0;
         }

         return var44;
      }
   },
   BACK_IN {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(var1, 3.0);
         double var9 = 2.70158 * var13;
         double var19 = 1.70158 * var1 * var1;
         return var9 - var19;
      }
   },
   BACK_OUT {
      @Override
      public double ease(double var1) {
         double var25 = 1.70158 + 1.0;
         double var35 = Math.pow(var1 - 1.0, 3.0);
         double var27 = var25 * var35;
         double var21 = 1.0 + var27;
         double var41 = Math.pow(var1 - 1.0, 2.0);
         double var31 = 1.70158 * var41;
         return var21 + var31;
      }
   },
   BACK_IN_OUT {
      @Override
      public double ease(double var1) {
         double var32;
         if (var1 < 0.5) {
            double var28 = Math.pow(2.0 * var1, 2.0);
            double var58 = 7.189819 * var1 - 2.5949095;
            var32 = var28 * var58 / 2.0;
         } else {
            double var18 = Math.pow(2.0 * var1 - 2.0, 2.0);
            double var64 = var1 * 2.0 - 2.0;
            double var44 = 3.5949095 * var64 + 2.5949095;
            var32 = (var18 * var44 + 2.0) / 2.0;
         }

         return var32;
      }
   },
   BOUNCE_IN {
      @Override
      public double ease(double var1) {
         double var13 = LINEARSINEINEnum.bounceOut(1.0 - var1);
         return 1.0 - var13;
      }
   },
   BOUNCE_OUT {
      @Override
      public double ease(double var1) {
         return LINEARSINEINEnum.bounceOut(var1);
      }
   },
   BOUNCE_IN_OUT {
      @Override
      public double ease(double var1) {
         double var20;
         if (var1 < 0.5) {
            double var40 = 2.0 * var1;
            double var26 = LINEARSINEINEnum.bounceOut(1.0 - var40);
            var20 = (1.0 - var26) / 2.0;
         } else {
            double var36 = LINEARSINEINEnum.bounceOut(2.0 * var1 - 1.0);
            var20 = (1.0 + var36) / 2.0;
         }

         return var20;
      }
   },
   SMOOTH_STEP {
      @Override
      public double ease(double var1) {
         double var11 = var1 * var1;
         double var19 = 2.0 * var1;
         double var17 = 3.0 - var19;
         return var11 * var17;
      }
   };
   public abstract double ease(double var1);

   private static double bounceOut(double var0) {
      double var10 = 7.5625;
      double var12 = 2.75;
      double var6 = var12;
      double var55 = 1.0 / var6;
      if (var0 < var55) {
         return var10 * var0 * var0;
      } else {
         double var93 = var12;
         double var63 = 2.0 / var93;
         if (var0 < var63) {
            double var28 = var10;
            double var8 = var12;
            double var97 = 1.5 / var8;
            double var67 = var0 - var97;
            double var113 = var67;
            double var30 = var28 * var67;
            double var69 = var113;
            return var30 * var69 + 0.75;
         } else {
            double var99 = var12;
            double var75 = 2.5 / var99;
            if (var0 < var75) {
               double var39 = var10;
               double var109 = var12;
               double var103 = 2.25 / var109;
               double var79 = var0 - var103;
               double var115 = var79;
               double var41 = var39 * var79;
               double var81 = var115;
               return var41 * var81 + 0.9375;
            } else {
               double var47 = var10;
               double var111 = var12;
               double var107 = 2.625 / var111;
               double var87 = var0 - var107;
               double var117 = var87;
               double var49 = var47 * var87;
               double var89 = var117;
               return var49 * var89 + 0.984375;
            }
         }
      }
   }
}
