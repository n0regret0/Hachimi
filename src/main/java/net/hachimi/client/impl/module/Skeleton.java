package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent3;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper11;
import net.hachimi.client.util.Helper9;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LimbAnimator;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public class Skeleton extends Toggle {
   Config<Float> config1;

   public Skeleton() {
      super("Skeleton", "Renders a skeleton to show player limbs", COMBATMISCEnum.RENDER);
      Float var25 = 1.0F;
      Float var27 = 1.0F;
      Float var28 = 5.0F;
      NumberConfig var16 = new NumberConfig<>("Width", "The line width of the skeleton", var25, var27, var28);
      Config var13 = this.register(var16);
      this.config1 = var13;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent3(GameRendererRenderWorldEvent3 var1) {
      MatrixStack var16 = var1.getMatrixStack135();
      float var17 = var1.method137();
      Helper10.execute142();

      for (Entity var19 : MINECRAFTCLIENT.world.getEntities()) {
         if (var19 != null && var19.isAlive() && var19 instanceof PlayerEntity var20) {
            Vec3d var21;
            PlayerEntityModel var23;
            boolean var24;
            float var78;
            float var248;
            label154: {
               label153: {
                  if (MINECRAFTCLIENT.options.getPerspective().isFirstPerson()) {
                     PlayerEntity var65 = var20;
                     ClientPlayerEntity var183 = MINECRAFTCLIENT.player;
                     if (var65 == var183) {
                        continue;
                     }

                     Entity var66 = var19;
                     float var184 = var17;
                     Vec3d var67 = Helper9.method128(var66, var184);
                     var21 = var67;
                     MinecraftClient var68 = MINECRAFTCLIENT;
                     EntityRenderDispatcher var69 = var68.getEntityRenderDispatcher();
                     PlayerEntity var185 = var20;
                     EntityRenderer var70 = var69.getRenderer(var185);
                     LivingEntityRenderer var71 = (LivingEntityRenderer)var70;
                     PlayerEntityRenderer var72 = (PlayerEntityRenderer)var71;
                     PlayerEntityRenderer var22 = var72;
                     PlayerEntityRenderer var73 = var22;
                     EntityModel var74 = var73.getModel();
                     PlayerEntityModel var75 = (PlayerEntityModel)var74;
                     var23 = var75;
                     Manager8 var76 = Managers.manager8;
                     boolean var77 = var76.isFlag87();
                     var24 = var77;
                     var78 = var17;
                     boolean var186 = var24;
                     if (var186) {
                        break label153;
                     }
                  } else {
                     Entity var406 = var19;
                     float var419 = var17;
                     Vec3d var407 = Helper9.method128(var406, var419);
                     var21 = var407;
                     MinecraftClient var408 = MINECRAFTCLIENT;
                     EntityRenderDispatcher var409 = var408.getEntityRenderDispatcher();
                     PlayerEntity var420 = var20;
                     EntityRenderer var410 = var409.getRenderer(var420);
                     LivingEntityRenderer var411 = (LivingEntityRenderer)var410;
                     PlayerEntityRenderer var412 = (PlayerEntityRenderer)var411;
                     PlayerEntityRenderer var405 = var412;
                     PlayerEntityRenderer var413 = var405;
                     EntityModel var414 = var413.getModel();
                     PlayerEntityModel var415 = (PlayerEntityModel)var414;
                     var23 = var415;
                     Manager8 var416 = Managers.manager8;
                     boolean var417 = var416.isFlag87();
                     var24 = var417;
                     var78 = var17;
                     boolean var421 = var24;
                     if (var421) {
                        break label153;
                     }
                  }

                  var248 = var20.prevBodyYaw;
                  break label154;
               }

               var248 = Managers.manager8.method137();
            }

            float var250;
            if (var24) {
               var250 = Managers.manager8.method137();
            } else {
               var250 = var20.bodyYaw;
            }

            float var25 = MathHelper.lerpAngleDegrees(var78, var248, var250);
            float var80 = var17;
            float var190;
            if (var24) {
               var190 = Managers.manager8.method137();
            } else {
               var190 = var20.prevHeadYaw;
            }

            float var291;
            if (var24) {
               var291 = Managers.manager8.method137();
            } else {
               var291 = var20.headYaw;
            }

            float var26 = MathHelper.lerpAngleDegrees(var80, var190, var291);
            float var84 = var20.limbAnimator.getPos();
            float var193 = var20.limbAnimator.getSpeed();
            float var5 = var17;
            float var254 = 1.0F - var5;
            float var194 = var193 * var254;
            float var27 = var84 - var194;
            LimbAnimator var87 = var20.limbAnimator;
            float var195 = var17;
            float var28 = var87.getSpeed(var195);
            float var91 = var20.age;
            float var196 = var17;
            float var29 = var91 + var196;
            float var93 = var26;
            float var197 = var25;
            float var30 = var93 - var197;
            float var182;
            if (var24) {
               var182 = Managers.manager8.method363();
            } else {
               PlayerEntity var96 = var20;
               float var198 = var17;
               var182 = var96.getPitch(var198);
            }

            float var31 = var182;
            PlayerEntityModel var97 = var23;
            PlayerEntity var199 = var20;
            float var255 = var27;
            float var293 = var28;
            float var6 = var17;
            var97.animateModel(var199, var255, var293, var6);
            PlayerEntityModel var98 = var23;
            PlayerEntity var200 = var20;
            float var256 = var27;
            float var294 = var28;
            float var328 = var29;
            float var7 = var30;
            float var8 = var31;
            var98.setAngles(var200, var256, var294, var328, var7, var8);
            boolean var32 = var20.isInSwimmingPose();
            boolean var33 = var20.isSneaking();
            boolean var34 = var20.isFallFlying();
            ModelPart var35 = var23.head;
            ModelPart var36 = var23.leftArm;
            ModelPart var37 = var23.rightArm;
            ModelPart var38 = var23.leftLeg;
            ModelPart var39 = var23.rightLeg;
            var16.push();
            MatrixStack var116 = var16;
            double var202 = var21.x;
            double var296 = var21.y;
            double var342 = var21.z;
            var116.translate(var202, var296, var342);
            if (var32) {
               var16.translate(0.0F, 0.35F, 0.0F);
            }

            MatrixStack var119 = var16;
            Quaternionf var205 = new Quaternionf();
            double var264 = (var25 + 180.0F) * 3.141592653589793 / 180.0;
            Quaternionf var206 = var205.setAngleAxis(var264, 0.0, -1.0, 0.0);
            var119.multiply(var206);
            if (!var32) {
               if (var34) {
                  MatrixStack var122 = var16;
                  Quaternionf var207 = new Quaternionf();
                  float var266 = 90.0F;
                  float var300 = var31;
                  float var267 = var266 + var300;
                  double var268 = var267;
                  double var335 = 3.141592653589793;
                  double var270 = var268 * var335;
                  double var337 = 180.0;
                  double var272 = var270 / var337;
                  double var339 = -1.0;
                  double var364 = 0.0;
                  double var380 = 0.0;
                  Quaternionf var208 = var207.setAngleAxis(var272, var339, var364, var380);
                  var122.multiply(var208);
               }
            } else {
               MatrixStack var418 = var16;
               Quaternionf var422 = new Quaternionf();
               float var424 = 90.0F;
               float var429 = var31;
               float var425 = var424 + var429;
               double var426 = var425;
               double var430 = 3.141592653589793;
               double var427 = var426 * var430;
               double var431 = 180.0;
               double var428 = var427 / var431;
               double var432 = -1.0;
               double var433 = 0.0;
               double var434 = 0.0;
               Quaternionf var423 = var422.setAngleAxis(var428, var432, var433, var434);
               var418.multiply(var423);
            }

            if (var32) {
               var16.translate(0.0F, -0.95F, 0.0F);
            }

            Helper11 var125 = Helper10.HELPER112;
            MatrixStack var210 = var16;
            var125.setValue146(var210);
            RenderSystem.lineWidth(this.config1.getValue());
            Color var40 = Settings.getSettingsModule836().getColor368();
            MsgManager var133 = Managers.msgManager;
            Text var212 = var20.getName();
            if (var133.method567(var212)) {
               var40 = Socials.getSocialsModule843().getColor368();
            }

            Helper11 var137 = Helper10.HELPER112;
            int var214 = var40.getRGB();
            var137.setValue152(var214);
            Helper11 var138 = Helper10.HELPER112;
            double var215 = 0.0;
            double var321;
            if (var33) {
               var321 = 0.6000000238418579;
            } else {
               var321 = 0.699999988079071;
            }

            double var358;
            if (var33) {
               var358 = 0.23000000417232513;
            } else {
               var358 = 0.0;
            }

            double var9 = 0.0;
            double var382;
            if (var33) {
               var382 = 1.0499999523162842;
            } else {
               var382 = 1.399999976158142;
            }

            Helper11 var139 = var138.method151(var215, var321, var358, var9, var382, 0.0);
            Helper11 var140 = Helper10.HELPER112;
            double var217 = -0.3700000047683716;
            double var326;
            if (var33) {
               var326 = 1.0499999523162842;
            } else {
               var326 = 1.350000023841858;
            }

            double var345 = 0.0;
            double var366 = 0.3700000047683716;
            double var385;
            if (var33) {
               var385 = 1.0499999523162842;
            } else {
               var385 = 1.350000023841858;
            }

            Helper11 var141 = var140.method151(var217, var326, var345, var366, var385, 0.0);
            Helper11 var142 = Helper10.HELPER112;
            double var219 = -0.15000000596046448;
            double var323;
            if (var33) {
               var323 = 0.6000000238418579;
            } else {
               var323 = 0.699999988079071;
            }

            double var360;
            if (var33) {
               var360 = 0.23000000417232513;
            } else {
               var360 = 0.0;
            }

            double var368 = 0.15000000596046448;
            double var398;
            if (var33) {
               var398 = 0.6000000238418579;
            } else {
               var398 = 0.699999988079071;
            }

            double var403;
            if (var33) {
               var403 = 0.23000000417232513;
            } else {
               var403 = 0.0;
            }

            Helper11 var143 = var142.method151(var219, var323, var360, var368, var398, var403);
            Helper10.HELPER112.execute148();
            var16.push();
            MatrixStack var146 = var16;
            float var221 = 0.0F;
            float var287;
            if (var33) {
               var287 = 1.05F;
            } else {
               var287 = 1.4F;
            }

            var146.translate(var221, var287, 0.0F);
            MatrixStack var222 = var16;
            ModelPart var276 = var35;
            this.method1774(var222, var276);
            Helper11 var148 = Helper10.HELPER112;
            MatrixStack var223 = var16;
            var148.setValue147(var223);
            Helper11 var150 = Helper10.HELPER112.method151(0.0, 0.0, 0.0, 0.0, 0.25, 0.0);
            var16.pop();
            var16.push();
            MatrixStack var153 = var16;
            float var226 = 0.15F;
            float var278;
            if (var33) {
               var278 = 0.6F;
            } else {
               var278 = 0.7F;
            }

            float var309;
            if (var33) {
               var309 = 0.23F;
            } else {
               var309 = 0.0F;
            }

            var153.translate(var226, var278, var309);
            MatrixStack var227 = var16;
            ModelPart var279 = var39;
            this.method1774(var227, var279);
            Helper11 var155 = Helper10.HELPER112;
            MatrixStack var228 = var16;
            var155.setValue147(var228);
            Helper11 var157 = Helper10.HELPER112.method151(0.0, 0.0, 0.0, 0.0, -0.6000000238418579, 0.0);
            var16.pop();
            var16.push();
            MatrixStack var160 = var16;
            float var231 = -0.15F;
            float var290;
            if (var33) {
               var290 = 0.6F;
            } else {
               var290 = 0.7F;
            }

            float var325;
            if (var33) {
               var325 = 0.23F;
            } else {
               var325 = 0.0F;
            }

            var160.translate(var231, var290, var325);
            MatrixStack var232 = var16;
            ModelPart var281 = var38;
            this.method1774(var232, var281);
            Helper11 var162 = Helper10.HELPER112;
            MatrixStack var233 = var16;
            var162.setValue147(var233);
            Helper11 var164 = Helper10.HELPER112.method151(0.0, 0.0, 0.0, 0.0, -0.6000000238418579, 0.0);
            var16.pop();
            var16.push();
            MatrixStack var167 = var16;
            float var236 = 0.37F;
            float var283;
            if (var33) {
               var283 = 1.05F;
            } else {
               var283 = 1.35F;
            }

            var167.translate(var236, var283, 0.0F);
            MatrixStack var237 = var16;
            ModelPart var284 = var37;
            this.method1774(var237, var284);
            Helper11 var169 = Helper10.HELPER112;
            MatrixStack var238 = var16;
            var169.setValue147(var238);
            Helper11 var171 = Helper10.HELPER112.method151(0.0, 0.0, 0.0, 0.0, -0.550000011920929, 0.0);
            var16.pop();
            var16.push();
            MatrixStack var174 = var16;
            float var241 = -0.37F;
            float var292;
            if (var33) {
               var292 = 1.05F;
            } else {
               var292 = 1.35F;
            }

            var174.translate(var241, var292, 0.0F);
            MatrixStack var242 = var16;
            ModelPart var286 = var36;
            this.method1774(var242, var286);
            Helper11 var176 = Helper10.HELPER112;
            MatrixStack var243 = var16;
            var176.setValue147(var243);
            Helper11 var178 = Helper10.HELPER112.method151(0.0, 0.0, 0.0, 0.0, -0.550000011920929, 0.0);
            var16.pop();
            var16.pop();
         }
      }

      Helper10.execute143();
      Helper10.HELPER112.execute148();
   }

   private void method1774(MatrixStack var1, ModelPart var2) {
      if (var2.roll != 0.0F) {
         RotationAxis var17 = RotationAxis.POSITIVE_Z;
         float var25 = var2.roll;
         Quaternionf var18 = var17.rotation(var25);
         var1.multiply(var18);
      }

      if (var2.yaw != 0.0F) {
         RotationAxis var20 = RotationAxis.NEGATIVE_Y;
         float var27 = var2.yaw;
         Quaternionf var21 = var20.rotation(var27);
         var1.multiply(var21);
      }

      if (var2.pitch != 0.0F) {
         RotationAxis var23 = RotationAxis.NEGATIVE_X;
         float var29 = var2.pitch;
         Quaternionf var24 = var23.rotation(var29);
         var1.multiply(var24);
      }
   }
}
