package net.hachimi.client.util;

import net.hachimi.client.impl.module.Freecam;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class Helper65 extends KeyboardInput {
   private final GameOptions gameOptions;
   final Freecam freecamModule;

   public Helper65(Freecam var1, GameOptions var2) {
      super(var2);
      this.freecamModule = var1;
      this.gameOptions = var2;
   }

   @Override
   public void tick(boolean var1, float var2) {
      if (this.freecamModule.flag) {
         super.tick(var1, var2);
      } else {
         this.execute1513();
         float var9 = this.freecamModule.config1.getValue() / 10.0F;
         Freecam var25 = this.freecamModule;
         boolean var54 = this.gameOptions.forwardKey.isPressed();
         boolean var72 = this.gameOptions.backKey.isPressed();
         float var10 = var25.method1511(var54, var72);
         Freecam var28 = this.freecamModule;
         boolean var58 = this.gameOptions.leftKey.isPressed();
         boolean var76 = this.gameOptions.rightKey.isPressed();
         float var11 = var28.method1511(var58, var76);
         Freecam var31 = this.freecamModule;
         float var59 = var9;
         float var77 = var10;
         float var6 = var11;
         Vec2f var12 = var31.method1512(var59, var77, var6);
         float var13 = 0.0F;
         if (this.gameOptions.jumpKey.isPressed()) {
            float var48 = var13;
            float var68 = var9;
            var13 = var48 + var68;
         } else if (this.gameOptions.sneakKey.isPressed()) {
            float var42 = var13;
            float var60 = var9;
            var13 = var42 - var60;
         }

         Freecam var45 = this.freecamModule;
         Vec3d var63 = this.freecamModule.vec3d;
         var45.vec3d9 = var63;
         Freecam var47 = this.freecamModule;
         Vec3d var66 = this.freecamModule.vec3d;
         double var80 = var12.x;
         double var83 = var13;
         double var86 = var12.y;
         Vec3d var67 = var66.add(var80, var83, var86);
         var47.vec3d = var67;
      }
   }

   private void execute1513() {
      this.pressingForward = false;
      this.pressingBack = false;
      this.pressingLeft = false;
      this.pressingRight = false;
      this.movementForward = 0.0F;
      this.movementSideways = 0.0F;
      this.jumping = false;
      this.sneaking = false;
   }
}
