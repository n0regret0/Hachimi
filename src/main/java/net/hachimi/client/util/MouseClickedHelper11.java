package net.hachimi.client.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.ArrayUtils;

public class MouseClickedHelper11<T extends Number> extends ConfigHelper<T> {
   private final int scale;
   private char[] buffer;
   private boolean typing;
   private boolean idling;
   private final Interface31 idleTimer;

   public MouseClickedHelper11(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<T> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
      Helper98 var30 = new Helper98();
      this.idleTimer = var30;
      String var12 = String.valueOf(var3.getValue());
      int var54;
      if (var12.contains(".")) {
         String var33 = var12;
         int var59 = var12.indexOf(".") + 1;
         var54 = var33.substring(var59).length();
      } else {
         var54 = 0;
      }

      this.scale = var54;
      if (var3.getValue() instanceof Integer) {
         char[] var53 = String.valueOf(((Number)var3.getValue()).intValue()).toCharArray();
         this.buffer = var53;
      } else if (var3.getValue() instanceof Float) {
         char[] var47 = String.valueOf(((Number)var3.getValue()).floatValue()).toCharArray();
         this.buffer = var47;
      } else if (var3.getValue() instanceof Double) {
         char[] var41 = String.valueOf(((Number)var3.getValue()).doubleValue()).toCharArray();
         this.buffer = var41;
      }
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var20 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var242 = UI.getUIModule845().method77();
      float var167 = var8 + var242;
      this.setHeight(var167);
      this.x = var2;
      this.y = var3;
      boolean var21 = this.isWithin(var4, var5);
      boolean var36 = var21;
      boolean var173 = this.hoverAnimation.isFlag2028();
      if (var36 != var173) {
         Animation var38 = this.hoverAnimation;
         boolean var174 = var21;
         var38.setValue2027(var174);
      }

      Number var22 = ((NumberConfig)this.config).getMin();
      Number var23 = ((NumberConfig)this.config).getMax();
      if (ClickGuiScreen.ACTIVE_COMPONENT == this) {
         float var49 = var4 - var2;
         float var178 = this.width;
         float var244 = var20;
         float var179 = var178 * var244;
         float var24 = var49 / var179;
         if (this.config.getValue() instanceof Integer) {
            float var156 = var22.floatValue();
            float var235 = var24;
            int var276 = var23.intValue();
            int var290 = var22.intValue();
            float var278 = var276 - var290;
            float var236 = var235 * var278;
            float var158 = var156 + var236;
            float var239 = var22.intValue();
            float var281 = var23.intValue();
            int var349 = (int)MathHelper.clamp(var158, var239, var281);
            NumberConfig var163 = (NumberConfig)this.config;
            Integer var241 = var349;
            var163.setValue(var241);
         } else if (this.config.getValue() instanceof Float) {
            float var144 = var22.floatValue();
            float var227 = var24;
            float var267 = var23.floatValue();
            float var288 = var22.floatValue();
            float var268 = var267 - var288;
            float var228 = var227 * var268;
            float var146 = var144 + var228;
            float var230 = var22.floatValue();
            float var270 = var23.floatValue();
            float var347 = MathHelper.clamp(var146, var230, var270);
            double var272 = var347;
            BigDecimal var148 = new BigDecimal(var272);
            BigDecimal var149 = var148;
            int var232 = this.scale;
            RoundingMode var274 = RoundingMode.HALF_UP;
            float var348 = var149.setScale(var232, var274).floatValue();
            NumberConfig var154 = (NumberConfig)this.config;
            Float var234 = var348;
            var154.setValue(var234);
         } else if (this.config.getValue() instanceof Double) {
            double var64 = var22.doubleValue();
            double var246 = var24;
            double var291 = var23.doubleValue();
            double var323 = var22.doubleValue();
            double var293 = var291 - var323;
            double var248 = var246 * var293;
            double var68 = var64 + var248;
            double var251 = var22.doubleValue();
            double var296 = var23.doubleValue();
            double var28 = MathHelper.clamp(var68, var251, var296);
            double var253 = var28;
            BigDecimal var72 = new BigDecimal(var253);
            BigDecimal var73 = var72;
            int var181 = this.scale;
            RoundingMode var255 = RoundingMode.HALF_UP;
            double var350 = var73.setScale(var181, var255).doubleValue();
            NumberConfig var79 = (NumberConfig)this.config;
            Double var184 = var350;
            var79.setValue(var184);
         }

         float var81 = this.x;
         float var185 = var20;
         float var342 = MathHelper.ceil(var81 + var185);
         float var86 = this.x;
         float var187 = this.width;
         float var256 = var20;
         float var188 = var187 * var256;
         float var87 = var86 + var188;
         float var189 = var20;
         float var27 = MathHelper.floor(var87 - var189);
         float var190 = var342;
         if (var4 < var190) {
            Config var94 = this.config;
            Number var191 = var22;
            var94.setValue(var191);
         } else {
            float var225 = var27;
            if (var4 >= var225) {
               Config var142 = this.config;
               Number var226 = var23;
               var142.setValue(var226);
            }
         }
      }

      if (!this.typing) {
         if (this.config.getValue() instanceof Integer) {
            char[] var198 = String.valueOf(this.config.getValue().intValue()).toCharArray();
            this.buffer = var198;
         } else if (this.config.getValue() instanceof Float) {
            char[] var216 = String.valueOf(this.config.getValue().floatValue()).toCharArray();
            this.buffer = var216;
         } else if (this.config.getValue() instanceof Double) {
            char[] var224 = String.valueOf(this.config.getValue().doubleValue()).toCharArray();
            this.buffer = var224;
         }

         float var106 = this.config.getValue().floatValue();
         float var200 = var22.floatValue();
         float var107 = var106 - var200;
         float var202 = var23.floatValue();
         float var258 = var22.floatValue();
         float var203 = var202 - var258;
         float var340 = var107 / var203;
         double var260 = var2;
         double var299 = var3;
         float var325 = var340;
         float var332 = this.width;
         float var326 = var325 * var332;
         float var333 = var20;
         double var328 = var326 * var333;
         float var334 = this.height;
         float var16 = var20;
         double var336 = var334 * var16;
         boolean var19 = var21;
         int var339 = this.getAnimatedButtonColor(true, var19).getRGB();
         this.fillStyledButton(var1, var260, var299, var328, var336, var339);
      }

      int var164;
      if (UI.isFlag87()) {
         var164 = -16777216;
      } else {
         var164 = -1;
      }

      byte var341 = (byte)var164;
      String var165;
      if (this.typing) {
         char[] var265 = this.buffer;
         String var128 = new String(var265);
         String var209 = this.getInsertionPoint();
         var165 = var128 + var209;
      } else {
         var165 = UI.method387(this.config.getDisplayName());
      }

      String var262 = var165;
      float var12 = var20;
      float var302 = 2.0F * var12;
      float var282 = var2 + var302;
      float var314 = UI.getUIModule845().method137();
      float var330 = var20;
      float var315 = var314 * var330;
      float var304 = var3 + var315;
      byte var316 = var341;
      this.drawStringScaled(var1, var262, var282, var304, var316);
      if (!this.typing) {
         String var346 = String.valueOf(this.config.getValue());
         float var125 = Helper12.method71(var346);
         float var206 = var20;
         float var352 = var125 * var206;
         String var263 = var346;
         float var306 = this.width;
         float var317 = var20;
         float var307 = var306 * var317;
         float var284 = var2 + var307;
         float var318 = var20;
         float var309 = 2.0F * var318;
         float var285 = var284 - var309;
         float var310 = var352;
         float var286 = var285 - var310;
         float var320 = UI.getUIModule845().method137();
         float var331 = var20;
         float var321 = var320 * var331;
         float var312 = var3 + var321;
         this.drawStringScaled(var1, var263, var286, var312, -5592406);
      }
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.isWithin(var1, var3)) {
         if (var5 == 0) {
            ClickGuiScreen.ACTIVE_COMPONENT = this;
         } else if (var5 == 1) {
            if (this.typing) {
               char[] var64 = this.buffer;
               String var23 = new String(var64);
               String var12 = var23;

               try {
                  if (this.config.getValue() instanceof Integer) {
                     NumberConfig var46 = (NumberConfig)this.config;
                     Integer var61 = Integer.parseInt(var12);
                     var46.setValue(var61);
                  } else if (this.config.getValue() instanceof Float) {
                     NumberConfig var43 = (NumberConfig)this.config;
                     Float var58 = Float.parseFloat(var12);
                     var43.setValue(var58);
                  } else if (this.config.getValue() instanceof Double) {
                     NumberConfig var38 = (NumberConfig)this.config;
                     Double var54 = Double.parseDouble(var12);
                     var38.setValue(var54);
                  }
               } catch (NumberFormatException var65) {
               }

               this.typing = false;
            } else {
               this.typing = true;
            }
         }

         if (UI.getUIModule845().isFlag764()) {
            HachimiclientManager var19 = Managers.hachimiclientManager;
            SoundEvent var49 = HachimiclientManager.SOUNDEVENT;
            var19.setValue737(var49);
         }
      } else {
         this.typing = false;
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      if (this.typing) {
         switch (var1) {
            case 256:
               if (this.config.getValue() instanceof Integer) {
                  char[] var112 = String.valueOf(this.config.getValue().intValue()).toCharArray();
                  this.buffer = var112;
               } else if (this.config.getValue() instanceof Float) {
                  char[] var128 = String.valueOf(this.config.getValue().floatValue()).toCharArray();
                  this.buffer = var128;
               } else if (this.config.getValue() instanceof Double) {
                  char[] var121 = String.valueOf(this.config.getValue().doubleValue()).toCharArray();
                  this.buffer = var121;
               }

               this.typing = false;
               break;
            case 257:
               char[] var133 = this.buffer;
               String var16 = new String(var133);
               String var8 = var16;

               try {
                  if (this.config.getValue() instanceof Integer) {
                     NumberConfig var23 = (NumberConfig)this.config;
                     Integer var75 = Integer.parseInt(var8);
                     var23.setValue(var75);
                  } else if (this.config.getValue() instanceof Float) {
                     NumberConfig var47 = (NumberConfig)this.config;
                     Float var101 = Float.parseFloat(var8);
                     var47.setValue(var101);
                  } else if (this.config.getValue() instanceof Double) {
                     NumberConfig var54 = (NumberConfig)this.config;
                     Double var105 = Double.parseDouble(var8);
                     var54.setValue(var105);
                  }
               } catch (NumberFormatException var134) {
               }

               if (this.config.getValue() instanceof Integer) {
                  char[] var98 = String.valueOf(this.config.getValue().intValue()).toCharArray();
                  this.buffer = var98;
               } else if (this.config.getValue() instanceof Float) {
                  char[] var82 = String.valueOf(this.config.getValue().floatValue()).toCharArray();
                  this.buffer = var82;
               } else if (this.config.getValue() instanceof Double) {
                  char[] var91 = String.valueOf(this.config.getValue().doubleValue()).toCharArray();
                  this.buffer = var91;
               }

               this.typing = false;
               break;
            case 259:
               if (this.buffer.length != 0) {
                  char[] var71 = this.buffer;
                  int var131 = this.buffer.length - 1;
                  char[] var72 = ArrayUtils.remove(var71, var131);
                  this.buffer = var72;
               }
         }
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
      if (this.typing) {
         if (Character.isDigit(var1) || var1 == '.') {
            MouseClickedHelper11 var17 = this;
            MouseClickedHelper11 var18 = this;
            char[] var19 = var18.buffer;
            char var16 = var1;
            char[] var20 = ArrayUtils.add(var19, var16);
            var17.buffer = var20;
         } else if (var1 == '-') {
            MouseClickedHelper11 var11 = this;
            MouseClickedHelper11 var13 = this;
            char[] var14 = var13.buffer;
            char var5 = var1;
            char[] var15 = ArrayUtils.add(var14, var5);
            var11.buffer = var15;
         }
      }
   }

   public String getInsertionPoint() {
      Interface31 var4 = this.idleTimer;
      Integer var15 = 250;
      if (var4.method1912(var15)) {
         MouseClickedHelper11 var6 = this;
         boolean var19;
         if (!this.idling) {
            var19 = true;
         } else {
            var19 = false;
         }

         var6.idling = var19;
         this.idleTimer.execute1919();
      }

      String var14;
      if (this.idling) {
         if (this.typing) {
            var14 = "_";
         } else {
            var14 = "";
         }
      } else {
         var14 = "";
      }

      return var14;
   }

   public void endTyping() {
      if (this.typing) {
         char[] var41 = this.buffer;
         String var6 = new String(var41);
         String var3 = var6;

         try {
            if (this.config.getValue() instanceof Integer) {
               NumberConfig var13 = (NumberConfig)this.config;
               Integer var32 = Integer.parseInt(var3);
               var13.setValue(var32);
            } else if (this.config.getValue() instanceof Float) {
               NumberConfig var22 = (NumberConfig)this.config;
               Float var36 = Float.parseFloat(var3);
               var22.setValue(var36);
            } else if (this.config.getValue() instanceof Double) {
               NumberConfig var29 = (NumberConfig)this.config;
               Double var40 = Double.parseDouble(var3);
               var29.setValue(var40);
            }
         } catch (NumberFormatException var42) {
         }
      }

      this.typing = false;
   }

   public boolean isTyping() {
      return this.typing;
   }
}
