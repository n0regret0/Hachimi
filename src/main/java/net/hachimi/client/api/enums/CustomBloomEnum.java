package net.hachimi.client.api.enums;


import net.hachimi.client.impl.module.Shaders;
public enum CustomBloomEnum {
   Custom {
      @Override
      public boolean isFlag1758() {
         return true;
      }

      @Override
      public boolean isFlag1759() {
         return Shaders.getShadersModule1734().config9.getValue();
      }

      @Override
      public int method1760() {
         return Shaders.getShadersModule1734().config10.getValue();
      }

      @Override
      public int method1761() {
         return Shaders.getShadersModule1734().config11.getValue();
      }

      @Override
      public boolean isFlag1762() {
         return Shaders.getShadersModule1734().config12.getValue();
      }

      @Override
      public boolean isFlag1763() {
         return Shaders.getShadersModule1734().config13.getValue();
      }

      @Override
      public float method1764() {
         return Shaders.getShadersModule1734().config14.getValue();
      }

      @Override
      public float method1765() {
         return Shaders.getShadersModule1734().config8.getValue();
      }
   },
   Bloom {
      @Override
      public boolean isFlag1758() {
         return true;
      }

      @Override
      public boolean isFlag1759() {
         return true;
      }

      @Override
      public int method1760() {
         return 8;
      }

      @Override
      public int method1761() {
         return 4;
      }

      @Override
      public boolean isFlag1762() {
         return true;
      }

      @Override
      public boolean isFlag1763() {
         return true;
      }

      @Override
      public float method1764() {
         return 0.35F;
      }

      @Override
      public float method1765() {
         return 4.0F;
      }
   },
   Default {
      @Override
      public boolean isFlag1758() {
         return true;
      }

      @Override
      public boolean isFlag1759() {
         return true;
      }

      @Override
      public int method1760() {
         return 10;
      }

      @Override
      public int method1761() {
         return 2;
      }

      @Override
      public boolean isFlag1762() {
         return false;
      }

      @Override
      public boolean isFlag1763() {
         return false;
      }

      @Override
      public float method1764() {
         return 0.0F;
      }

      @Override
      public float method1765() {
         return 0.8F;
      }
   },
   Off {
      @Override
      public boolean isFlag1758() {
         return false;
      }

      @Override
      public boolean isFlag1759() {
         return false;
      }

      @Override
      public int method1760() {
         return 0;
      }

      @Override
      public int method1761() {
         return 0;
      }

      @Override
      public boolean isFlag1762() {
         return false;
      }

      @Override
      public boolean isFlag1763() {
         return false;
      }

      @Override
      public float method1764() {
         return 0.0F;
      }

      @Override
      public float method1765() {
         return 0.0F;
      }
   };
   public abstract boolean isFlag1758();

   public abstract boolean isFlag1759();

   public abstract int method1760();

   public abstract int method1761();

   public abstract boolean isFlag1762();

   public abstract boolean isFlag1763();

   public abstract float method1764();

   public abstract float method1765();
}
