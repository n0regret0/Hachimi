package net.hachimi.client.util;

import java.awt.Color;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Helper71 {
   public static final Color COLOR;
   public final Vec3d vec3d;
   public final Color color;
   public boolean flag = true;
   public final Animation animation;

   public Helper71(Vec3d var1, Color var2, long var3) {
      float var18 = (float)var3;
      LINEARSINEINEnum var10 = LINEARSINEINEnum.QUINT_OUT;
      Animation var15 = new Animation(true, var18, var10);
      this.animation = var15;
      this.vec3d = var1;
      this.color = var2;
   }

   public boolean isFlag1662() {
      return this.flag;
   }

   public void setValue1663(GameRendererRenderWorldEvent2 var1) {
      double var20 = this.animation.method2029();
      boolean var46;
      if (var20 >= 0.97) {
         var46 = true;
      } else {
         var46 = false;
      }

      this.flag = var46;
      double var22 = var20 * 8.0;
      double var47 = var20;
      double var24 = (1.0 - var47) * 1.2000000476837158;
      double var53 = this.vec3d.x;
      double var9 = var24;
      double var55 = var53 - var9;
      double var61 = this.vec3d.y;
      double var66 = this.vec3d.z;
      double var12 = var24;
      double var68 = var66 - var12;
      double var72 = this.vec3d.x;
      double var14 = var24;
      double var74 = var72 + var14;
      double var78 = this.vec3d.y;
      double var16 = var22;
      double var80 = var78 + var16;
      double var84 = this.vec3d.z;
      double var18 = var24;
      double var86 = var84 + var18;
      Box var41 = new Box(var55, var61, var68, var74, var80, var86);
      Box var26 = var41;
      Helper6 var43 = var1.helper6;
      Box var45 = var26;
      LinesSidesEnum var57 = LinesSidesEnum.Sides;
      Color var58 = COLOR;
      Color var64 = this.color;
      var43.method122(var45, var57, var58, var64);
   }

   public Helper71 getHelper711664() {
      this.animation.execute2037();
      return this;
   }

   static {
      Color var0 = new Color(0, 0, 0, 0);
      COLOR = var0;
   }
}
