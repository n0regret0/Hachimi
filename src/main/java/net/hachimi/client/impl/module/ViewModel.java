package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.HeldItemRendererRenderFirstPersonIteEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

public class ViewModel extends Toggle {
   Config<Float> config1;
   Config<Float> config2;
   Config<Float> config6;
   Config<Float> config7;
   Config<Float> config8;
   Config<Float> config9;
   Config<Float> config10;
   Config<Float> config11;
   Config<Float> config12;

   public ViewModel() {
      super("ViewModel", "Changes the first-person viewmodel", COMBATMISCEnum.RENDER);
      Float var97 = -3.0F;
      Float var131 = 0.0F;
      Float var156 = 3.0F;
      NumberConfig var40 = new NumberConfig<>("X", "Translation in x-direction", var97, var131, var156);
      Config var21 = this.register(var40);
      this.config1 = var21;
      Float var101 = -3.0F;
      Float var134 = 0.0F;
      Float var158 = 3.0F;
      NumberConfig var41 = new NumberConfig<>("Y", "Translation in y-direction", var101, var134, var158);
      Config var23 = this.register(var41);
      this.config2 = var23;
      Float var105 = -3.0F;
      Float var137 = 0.0F;
      Float var160 = 3.0F;
      NumberConfig var42 = new NumberConfig<>("Z", "Translation in z-direction", var105, var137, var160);
      Config var25 = this.register(var42);
      this.config6 = var25;
      Float var109 = 0.1F;
      Float var140 = 1.0F;
      Float var162 = 2.0F;
      NumberConfig var43 = new NumberConfig<>("ScaleX", "Scaling in x-direction", var109, var140, var162);
      Config var27 = this.register(var43);
      this.config7 = var27;
      Float var113 = 0.1F;
      Float var143 = 1.0F;
      Float var164 = 2.0F;
      NumberConfig var44 = new NumberConfig<>("ScaleY", "Scaling in y-direction", var113, var143, var164);
      Config var29 = this.register(var44);
      this.config8 = var29;
      Float var117 = 0.1F;
      Float var146 = 1.0F;
      Float var166 = 2.0F;
      NumberConfig var45 = new NumberConfig<>("ScaleZ", "Scaling in z-direction", var117, var146, var166);
      Config var31 = this.register(var45);
      this.config9 = var31;
      Float var121 = -180.0F;
      Float var149 = 0.0F;
      Float var168 = 180.0F;
      NumberConfig var46 = new NumberConfig<>("RotateX", "Rotation in x-direction", var121, var149, var168);
      Config var33 = this.register(var46);
      this.config10 = var33;
      Float var125 = -180.0F;
      Float var152 = 0.0F;
      Float var170 = 180.0F;
      NumberConfig var47 = new NumberConfig<>("RotateY", "Rotation in y-direction", var125, var152, var170);
      Config var35 = this.register(var47);
      this.config11 = var35;
      Float var129 = -180.0F;
      Float var155 = 0.0F;
      Float var172 = 180.0F;
      NumberConfig var48 = new NumberConfig<>("RotateZ", "Rotation in z-direction", var129, var155, var172);
      Config var37 = this.register(var48);
      this.config12 = var37;
   }

   @EventListener
   public void onHeldItemRendererRenderFirstPersonIteEvent(HeldItemRendererRenderFirstPersonIteEvent var1) {
      MatrixStack var6 = var1.matrixStack;
      float var26 = this.config7.getValue();
      float var51 = this.config8.getValue();
      float var90 = this.config9.getValue();
      var6.scale(var26, var51, var90);
      MatrixStack var8 = var1.matrixStack;
      RotationAxis var27 = RotationAxis.POSITIVE_X;
      float var56 = this.config10.getValue();
      Quaternionf var28 = var27.rotationDegrees(var56);
      var8.multiply(var28);
      Hand var10 = var1.hand;
      Hand var29 = Hand.MAIN_HAND;
      if (var10 == var29) {
         MatrixStack var12 = var1.matrixStack;
         float var34 = this.config1.getValue();
         float var61 = this.config2.getValue();
         float var95 = this.config6.getValue();
         var12.translate(var34, var61, var95);
         MatrixStack var14 = var1.matrixStack;
         RotationAxis var35 = RotationAxis.POSITIVE_Y;
         float var66 = this.config11.getValue();
         Quaternionf var36 = var35.rotationDegrees(var66);
         var14.multiply(var36);
         MatrixStack var16 = var1.matrixStack;
         RotationAxis var37 = RotationAxis.POSITIVE_Z;
         float var71 = this.config12.getValue();
         Quaternionf var38 = var37.rotationDegrees(var71);
         var16.multiply(var38);
      } else {
         MatrixStack var18 = var1.matrixStack;
         float var43 = this.config1.getValue();
         float var76 = this.config2.getValue();
         float var100 = this.config6.getValue();
         var18.translate(var43, var76, var100);
         MatrixStack var20 = var1.matrixStack;
         RotationAxis var44 = RotationAxis.POSITIVE_Y;
         float var81 = this.config11.getValue();
         Quaternionf var45 = var44.rotationDegrees(var81);
         var20.multiply(var45);
         MatrixStack var22 = var1.matrixStack;
         RotationAxis var46 = RotationAxis.POSITIVE_Z;
         float var86 = this.config12.getValue();
         Quaternionf var47 = var46.rotationDegrees(var86);
         var22.multiply(var47);
      }
   }
}
