package net.hachimi.client.api.enums;

public enum LinearSineOutEnum {
   Linear {
      @Override
      public double ease(double var1) {
         return var1;
      }
   },
   SineOut {
      @Override
      public double ease(double var1) {
         return Math.sin(var1 * 3.141592653589793 / 2.0);
      }
   },
   SineInOut {
      @Override
      public double ease(double var1) {
         return -(Math.cos(3.141592653589793 * var1) - 1.0) / 2.0;
      }
   },
   CubicIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 3.0);
      }
   },
   CubicOut {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(1.0 - var1, 3.0);
         return 1.0 - var13;
      }
   },
   CubicInOut {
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
   QuadIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 2.0);
      }
   },
   QuadOut {
      @Override
      public double ease(double var1) {
         double var13 = 1.0 - var1;
         double var19 = 1.0 - var1;
         double var15 = var13 * var19;
         return 1.0 - var15;
      }
   },
   QuadInOut {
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
   QuartIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 4.0);
      }
   },
   QuartOut {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(1.0 - var1, 4.0);
         return 1.0 - var13;
      }
   },
   QuartInOut {
      @Override
      public double ease(double var1) {
         double var14;
         if (var1 < 0.5) {
            double var18 = Math.pow(var1, 4.0);
            var14 = 8.0 * var18;
         } else {
            double var28 = Math.pow(-2.0 * var1 + 2.0, 4.0) / 2.0;
            var14 = 1.0 - var28;
         }

         return var14;
      }
   },
   QuintIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 5.0);
      }
   },
   QuintOut {
      @Override
      public double ease(double var1) {
         double var13 = Math.pow(1.0 - var1, 5.0);
         return 1.0 - var13;
      }
   },
   QuintInOut {
      @Override
      public double ease(double var1) {
         double var14;
         if (var1 < 0.5) {
            double var28 = Math.pow(var1, 5.0);
            var14 = 16.0 * var28;
         } else {
            double var24 = Math.pow(-2.0 * var1 + 2.0, 5.0) / 2.0;
            var14 = 1.0 - var24;
         }

         return var14;
      }
   },
   CircIn {
      @Override
      public double ease(double var1) {
         double var17 = Math.pow(var1, 2.0);
         double var15 = Math.sqrt(1.0 - var17);
         return 1.0 - var15;
      }
   },
   CircOut {
      @Override
      public double ease(double var1) {
         double var15 = Math.pow(var1 - 1.0, 2.0);
         return Math.sqrt(1.0 - var15);
      }
   },
   CircInOut {
      @Override
      public double ease(double var1) {
         double var24;
         if (var1 < 0.5) {
            double var48 = Math.pow(2.0 * var1, 2.0);
            double var30 = Math.sqrt(1.0 - var48);
            var24 = (1.0 - var30) / 2.0;
         } else {
            double var40 = Math.pow(-2.0 * var1 + 2.0, 2.0);
            var24 = (Math.sqrt(1.0 - var40) + 1.0) / 2.0;
         }

         return var24;
      }
   },
   Expo {
      @Override
      public double ease(double var1) {
         double var26;
         if (var1 == 0.0) {
            var26 = 0.0;
         } else if (var1 == 1.0) {
            var26 = 1.0;
         } else if (var1 < 0.5) {
            double var42 = 20.0 * var1 - 10.0;
            var26 = Math.pow(2.0, var42) / 2.0;
         } else {
            double var48 = -20.0 * var1 + 10.0;
            double var34 = Math.pow(2.0, var48);
            var26 = (2.0 - var34) / 2.0;
         }

         return var26;
      }
   },
   BackOut {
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
   BackInOut {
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
   Bounce {
      @Override
      public double ease(double var1) {
         if (var1 < 0.36363636363636365) {
            return 7.5625 * var1 * var1;
         } else if (var1 < 0.7272727272727273) {
            double var88 = var1 - 0.5454545454545454;
            double var64 = var88;
            double var23 = 7.5625 * var64;
            double var66 = var88;
            return var23 * var66 + 0.75;
         } else if (var1 < 0.9090909090909091) {
            double var92 = var1 - 0.8181818181818182;
            double var82 = var92;
            double var50 = 7.5625 * var82;
            double var84 = var92;
            return var50 * var84 + 0.9375;
         } else {
            double var90 = var1 - 0.9545454545454546;
            double var74 = var90;
            double var38 = 7.5625 * var74;
            double var76 = var90;
            return var38 * var76 + 0.984375;
         }
      }
   };
   public abstract double ease(double var1);
}
