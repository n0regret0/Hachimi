package net.hachimi.client.api.enums;


import net.hachimi.client.impl.module.UI;
import net.hachimi.client.util.Helper116;
import java.awt.Color;

public enum AstolfoMioEnum {
   Astolfo {
      @Override
      public boolean isFlag861() {
         return true;
      }

      @Override
      public boolean isFlag862() {
         return true;
      }

      @Override
      public boolean isFlag863() {
         return true;
      }

      @Override
      public NormalHorizontalEnum getNormalHorizontalEnum864() {
         return NormalHorizontalEnum.Normal;
      }

      @Override
      public boolean isFlag865() {
         return false;
      }

      @Override
      public Color getColor866() {
         return UI.COLOR;
      }

      @Override
      public Color getColor867() {
         return UI.COLOR2;
      }

      @Override
      public boolean isFlag868() {
         return false;
      }
   },
   Mio {
      @Override
      public boolean isFlag861() {
         return false;
      }

      @Override
      public boolean isFlag862() {
         return false;
      }

      @Override
      public boolean isFlag863() {
         return false;
      }

      @Override
      public NormalHorizontalEnum getNormalHorizontalEnum864() {
         return NormalHorizontalEnum.Normal;
      }

      @Override
      public boolean isFlag865() {
         return false;
      }

      @Override
      public Color getColor866() {
         int var6 = Helper116.method1984(UI.getUIModule845().method802(0.0), 60);
         return new Color(var6, true);
      }

      @Override
      public Color getColor867() {
         int var6 = Helper116.method1984(UI.getUIModule845().method802(0.0), 180);
         return new Color(var6, true);
      }

      @Override
      public boolean isFlag868() {
         return false;
      }
   },
   Smartica {
      @Override
      public boolean isFlag861() {
         return true;
      }

      @Override
      public boolean isFlag862() {
         return false;
      }

      @Override
      public boolean isFlag863() {
         return true;
      }

      @Override
      public NormalHorizontalEnum getNormalHorizontalEnum864() {
         return NormalHorizontalEnum.Horizontal;
      }

      @Override
      public boolean isFlag865() {
         return true;
      }

      @Override
      public Color getColor866() {
         return new Color(20, 20, 20, 200);
      }

      @Override
      public Color getColor867() {
         return new Color(75, 30, 110, 230);
      }

      @Override
      public boolean isFlag868() {
         return true;
      }
   },
   Custom {
      @Override
      public boolean isFlag861() {
         return UI.getUIModule845().v.getValue();
      }

      @Override
      public boolean isFlag862() {
         return UI.getUIModule845().u.getValue();
      }

      @Override
      public boolean isFlag863() {
         return UI.getUIModule845().s.getValue();
      }

      @Override
      public NormalHorizontalEnum getNormalHorizontalEnum864() {
         return UI.getUIModule845().r.getValue();
      }

      @Override
      public boolean isFlag865() {
         return UI.getUIModule845().t.getValue();
      }

      @Override
      public Color getColor866() {
         return UI.getUIModule845().x.getValue();
      }

      @Override
      public Color getColor867() {
         return UI.getUIModule845().w.getValue();
      }

      @Override
      public boolean isFlag868() {
         Object var4 = UI.getUIModule845().q.getValue();
         NormalFlatEnum var2 = NormalFlatEnum.Flat;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }
   };
   public abstract boolean isFlag861();

   public abstract boolean isFlag862();

   public abstract boolean isFlag863();

   public abstract NormalHorizontalEnum getNormalHorizontalEnum864();

   public abstract boolean isFlag865();

   public abstract Color getColor866();

   public abstract Color getColor867();

   public abstract boolean isFlag868();
}
