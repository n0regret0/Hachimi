package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.VertexSorter;
import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper145;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper9;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.EggItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.LingeringPotionItem;
import net.minecraft.item.SnowballItem;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;

public class Trajectories extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;

   public Trajectories() {
      super("Trajectories", "Renders the trajectory path of projectiles", COMBATMISCEnum.RENDER);
      Boolean var33 = true;
      BooleanConfig var18 = new BooleanConfig("Hand", "Render the trajectory of the projectile you’re holding", var33);
      Config var13 = this.register(var18);
      this.config1 = var13;
      Boolean var37 = true;
      BooleanConfig var19 = new BooleanConfig("Pearl", "Render the trajectory path of the pearls", var37);
      Config var15 = this.register(var19);
      this.config2 = var15;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (var1.helper6 != null) {
            MatrixStack var57 = new MatrixStack();
            MatrixStack var19 = var57;
            if (!this.config2.getValue()) {
               Trajectories var858 = this;
               Config var859 = var858.config1;
               Object var860 = var859.getValue();
               Boolean var861 = (Boolean)var860;
               boolean var862 = var861;
               if (!var862) {
                  return;
               }
            } else {
               for (Entity var21 : MINECRAFTCLIENT.world.getEntities()) {
                  if (var21 instanceof EnderPearlEntity) {
                     ProjectileEntity var478 = (ProjectileEntity)var21;
                     Helper145 var74 = new Helper145(var478);
                     Helper145 var22 = var74;
                     byte var23 = 0;

                     for (int var24 = 0; var24 < 500; var24++) {
                        HitResult var25 = var22.getHitResult2190();
                        if (var25 != null) {
                           Type var82 = var25.getType();
                           Type var403 = Type.BLOCK;
                           if (var82 == var403 && var25 instanceof BlockHitResult var26) {
                              int var28 = var26.getBlockPos().getX();
                              int var29 = var26.getBlockPos().getY();
                              int var30 = var26.getBlockPos().getZ();
                              Helper6 var97 = var1.helper6;
                              double var405 = var28;
                              double var625 = var29;
                              double var697 = var30;
                              double var728 = var28 + 1;
                              double var752 = var29 + 1;
                              double var774 = var30 + 1;
                              Color var795 = Settings.getSettingsModule836().method840(40);
                              Color var805 = Settings.getSettingsModule836().method840(140);
                              LinesSidesEnum var814 = LinesSidesEnum.Both;
                              var97.method117(var405, var625, var697, var728, var752, var774, var795, var805, var814, 0);
                              break;
                           }

                           Type var99 = var25.getType();
                           Type var407 = Type.ENTITY;
                           if (var99 == var407 && var25 instanceof EntityHitResult) {
                              Box var830 = Helper9.method133(((EntityHitResult)var25).getEntity());
                              Helper6 var108 = var1.helper6;
                              Box var408 = var830;
                              Color var480 = Settings.getSettingsModule836().method840(40);
                              Color var629 = Settings.getSettingsModule836().method840(140);
                              LinesSidesEnum var661 = LinesSidesEnum.Both;
                              var108.method119(var408, var480, var629, var661, 0);
                           }
                           break;
                        }

                        Helper6 var110 = var1.helper6;
                        double var410 = var22.prevX;
                        double var631 = var22.prevY;
                        double var701 = var22.prevZ;
                        double var731 = var22.getX();
                        double var755 = var22.getY();
                        double var777 = var22.getZ();
                        Settings var796 = Settings.getSettingsModule836();
                        byte var815 = var23;
                        int var807 = Math.min(255, var815);
                        Color var797 = var796.method840(var807);
                        var110.method102(var410, var631, var701, var731, var755, var777, var797);
                        var23 += 40;
                     }
                  }
               }

               Trajectories var111 = this;
               Config var112 = var111.config1;
               Object var113 = var112.getValue();
               Boolean var114 = (Boolean)var113;
               boolean var115 = var114;
               if (!var115) {
                  return;
               }
            }

            boolean var400;
            Item var822;
            Matrix4f var823;
            label184: {
               label183: {
                  label182: {
                     label224: {
                        double var819 = MINECRAFTCLIENT.options.getFov().getValue().intValue();
                        var822 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
                        MatrixStack var129 = var19;
                        GameRenderer var413 = MINECRAFTCLIENT.gameRenderer;
                        double var481 = var819;
                        Matrix4f var414 = var413.getBasicProjectionMatrix(var481);
                        var129.multiplyPositionMatrix(var414);
                        var823 = RenderSystem.getProjectionMatrix();
                        Matrix4f var133 = var19.peek().getPositionMatrix();
                        VertexSorter var415 = VertexSorter.BY_DISTANCE;
                        RenderSystem.setProjectionMatrix(var133, var415);
                        if (!(var822 instanceof BowItem) && !(var822 instanceof CrossbowItem)) {
                           if (!(var822 instanceof TridentItem)) {
                              Trajectories var866 = this;
                              Item var873 = var822;
                              boolean var867 = var866.method1195(var873);
                              if (var867) {
                                 break label183;
                              }
                              break label182;
                           }

                           MinecraftClient var863 = MINECRAFTCLIENT;
                           ClientPlayerEntity var864 = var863.player;
                           int var865 = var864.getItemUseTime();
                           if (var865 > 0) {
                              break label224;
                           }
                        } else {
                           MinecraftClient var140 = MINECRAFTCLIENT;
                           ClientPlayerEntity var141 = var140.player;
                           int var142 = var141.getItemUseTime();
                           if (var142 > 0) {
                              break label224;
                           }
                        }

                        Trajectories var143 = this;
                        Item var416 = var822;
                        boolean var144 = var143.method1195(var416);
                        if (var144) {
                           break label183;
                        }
                        break label182;
                     }

                     var400 = true;
                     break label184;
                  }

                  var400 = false;
                  break label184;
               }

               var400 = true;
            }

            if (!var400) {
               Matrix4f var146 = var823;
               VertexSorter var417 = VertexSorter.BY_DISTANCE;
               RenderSystem.setProjectionMatrix(var146, var417);
            } else {
               float var825 = MINECRAFTCLIENT.player.getYaw();
               double var152 = MINECRAFTCLIENT.player.prevX;
               double var485 = MINECRAFTCLIENT.player.getX();
               double var665 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
               double var826 = Helper9.method130(var152, var485, var665);
               double var158 = MINECRAFTCLIENT.player.prevY;
               double var489 = MINECRAFTCLIENT.player.getY();
               double var670 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
               double var831 = Helper9.method130(var158, var489, var670);
               double var164 = MINECRAFTCLIENT.player.prevZ;
               double var493 = MINECRAFTCLIENT.player.getZ();
               double var675 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
               double var31 = Helper9.method130(var164, var493, var675);
               double var168 = var831;
               ClientPlayerEntity var496 = MINECRAFTCLIENT.player;
               EntityPose var635 = MINECRAFTCLIENT.player.getPose();
               double var498 = var496.getEyeHeight(var635);
               double var833 = var168 + var498 - 0.1000000014901161;
               Item var174 = var822;
               Item var421 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
               double var828;
               double var835;
               if (var174 == var421) {
                  double var175 = var826;
                  double var507 = MathHelper.cos(var825 / 180.0F * 3.1415927F) * 0.16F;
                  var828 = var175 - var507;
                  double var179 = var31;
                  double var514 = MathHelper.sin(var825 / 180.0F * 3.1415927F) * 0.16F;
                  var835 = var179 - var514;
               } else {
                  double var391 = var826;
                  double var616 = MathHelper.cos(var825 / 180.0F * 3.1415927F) * 0.16F;
                  var828 = var391 + var616;
                  double var395 = var31;
                  double var623 = MathHelper.sin(var825 / 180.0F * 3.1415927F) * 0.16F;
                  var835 = var395 + var623;
               }

               float var390;
               if (var822 instanceof BowItem) {
                  var390 = 1.0F;
               } else {
                  var390 = 0.4F;
               }

               float var33 = var390;
               float var188 = MathHelper.sin(var825 / 180.0F * 3.1415927F);
               float var429 = MathHelper.cos(MINECRAFTCLIENT.player.getPitch() / 180.0F * 3.1415927F);
               float var189 = var188 * var429;
               float var430 = var33;
               double var34 = var189 * var430;
               float var195 = MINECRAFTCLIENT.player.getPitch();
               byte var477;
               if (var822 instanceof SplashPotionItem || var822 instanceof LingeringPotionItem) {
                  var477 = -20;
               } else if (var822 instanceof ExperienceBottleItem) {
                  var477 = -20;
               } else {
                  var477 = 0;
               }

               float var437 = var477;
               float var199 = MathHelper.sin((var195 + var437) / 180.0F * 3.1415927F);
               float var440 = var33;
               double var36 = var199 * var440;
               float var206 = MathHelper.cos(var825 / 180.0F * 3.1415927F);
               float var448 = MathHelper.cos(MINECRAFTCLIENT.player.getPitch() / 180.0F * 3.1415927F);
               float var207 = var206 * var448;
               float var449 = var33;
               double var38 = var207 * var449;
               float var40 = MINECRAFTCLIENT.player.getItemUseTime() / 20.0F;
               float var216 = var40;
               float var451 = var40;
               float var217 = var216 * var451;
               float var453 = var40 * 2.0F;
               float var855 = (var217 + var453) / 3.0F;
               if (var855 > 1.0F) {
                  var855 = 1.0F;
               }

               double var223 = var34;
               double var521 = var34;
               double var225 = var223 * var521;
               double var523 = var36;
               double var677 = var36;
               double var525 = var523 * var677;
               double var227 = var225 + var525;
               double var527 = var38;
               double var679 = var38;
               double var529 = var527 * var679;
               float var41 = MathHelper.sqrt((float)(var227 + var529));
               double var233 = var34;
               double var532 = var41;
               double var837 = var233 / var532;
               double var237 = var36;
               double var535 = var41;
               double var843 = var237 / var535;
               double var241 = var38;
               double var538 = var41;
               double var849 = var241 / var538;
               float var401;
               if (var822 instanceof BowItem) {
                  var401 = var855 * 2.0F;
               } else if (var822 instanceof CrossbowItem) {
                  var401 = 2.2F;
               } else {
                  var401 = 1.0F;
               }

               Item var540 = var822;
               float var457 = this.method1784(var540);
               float var42 = var401 * var457;
               double var250 = var837;
               double var542 = var42;
               double var839 = var250 * var542;
               double var254 = var843;
               double var545 = var42;
               double var845 = var254 * var545;
               double var258 = var849;
               double var548 = var42;
               double var851 = var258 * var548;
               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  double var265 = var845;
                  double var553 = MINECRAFTCLIENT.player.getVelocity().getY();
                  var845 = var265 + var553;
               }

               double var269 = var839;
               double var558 = MINECRAFTCLIENT.player.getVelocity().getX();
               double var841 = var269 + var558;
               double var273 = var851;
               double var563 = MINECRAFTCLIENT.player.getVelocity().getZ();
               double var853 = var273 + var563;
               float var399;
               if (!(var822 instanceof BowItem)) {
                  if (var822 instanceof CrossbowItem) {
                     var399 = 0.3F;
                  } else {
                     var399 = 0.25F;
                  }
               } else {
                  var399 = 0.3F;
               }

               float var43 = var399;
               boolean var44 = false;

               while (!var44) {
                  boolean var45 = false;
                  double var565 = var828;
                  double var681 = var833;
                  double var7 = var835;
                  Vec3d var284 = new Vec3d(var565, var681, var7);
                  Vec3d var46 = var284;
                  double var285 = var828;
                  double var567 = var841;
                  var828 = var285 + var567;
                  double var289 = var833;
                  double var569 = var845;
                  var833 = var289 + var569;
                  double var293 = var835;
                  double var571 = var853;
                  var835 = var293 + var571;
                  double var297 = var828;
                  double var573 = var833;
                  double var683 = var835;
                  BlockPos var47 = BlockPos.ofFloored(var297, var573, var683);
                  ClientWorld var301 = MINECRAFTCLIENT.world;
                  BlockPos var458 = var47;
                  Block var303 = var301.getBlockState(var458).getBlock();
                  Block var459 = Blocks.WATER;
                  double var847;
                  if (var303 == var459) {
                     var841 *= 0.8;
                     var847 = var845 * 0.8;
                     var853 *= 0.8;
                  } else {
                     var841 *= 0.99;
                     var847 = var845 * 0.99;
                     var853 *= 0.99;
                  }

                  if (!(var822 instanceof BowItem)) {
                     if (MINECRAFTCLIENT.player.getMainHandStack().getItem() instanceof CrossbowItem) {
                        double var372 = var847;
                        double var603 = 0.05000000074505806;
                        double var374 = var372 - var603;
                        var845 = var374;
                     } else {
                        var845 = var847 - 0.029999999329447746;
                     }
                  } else {
                     double var871 = var847;
                     double var876 = 0.05000000074505806;
                     double var872 = var871 - var876;
                     var845 = var872;
                  }

                  double var583 = var828;
                  double var686 = var43;
                  double var585 = var583 - var686;
                  double var688 = var833;
                  double var718 = var43;
                  double var690 = var688 - var718;
                  double var720 = var835;
                  double var745 = var43;
                  double var722 = var720 - var745;
                  double var747 = var828;
                  double var767 = var43;
                  double var749 = var747 + var767;
                  double var769 = var833;
                  double var789 = var43;
                  double var771 = var769 + var789;
                  double var791 = var835;
                  double var809 = var43;
                  double var793 = var791 + var809;
                  Box var327 = new Box(var585, var690, var722, var749, var771, var793);
                  Box var48 = var327;
                  ClientWorld var329 = MINECRAFTCLIENT.world;
                  Object var460 = null;
                  Box var587 = var48;

                  for (Entity var857 : var329.getOtherEntities((Entity)var460, var587)) {
                     Entity var364 = var857;
                     ClientPlayerEntity var472 = MINECRAFTCLIENT.player;
                     if (var364 != var472) {
                        Entity var473 = var857;
                        if (!this.method576(var473)) {
                           Box var51 = Helper9.method133(var857);
                           Helper6 var370 = var1.helper6;
                           Box var474 = var51;
                           Color var602 = Settings.getSettingsModule836().method840(40);
                           Color var654 = Settings.getSettingsModule836().method840(140);
                           LinesSidesEnum var696 = LinesSidesEnum.Both;
                           var370.method119(var474, var602, var654, var696, 0);
                           var45 = true;
                        }
                     }
                  }

                  double var588 = var828;
                  double var692 = var833;
                  double var724 = var835;
                  Vec3d var334 = new Vec3d(var588, var692, var724);
                  Vec3d var856 = var334;
                  ClientWorld var336 = MINECRAFTCLIENT.world;
                  Vec3d var642 = var46;
                  Vec3d var694 = var856;
                  ShapeType var706 = ShapeType.COLLIDER;
                  FluidHandling var726 = FluidHandling.NONE;
                  ClientPlayerEntity var734 = MINECRAFTCLIENT.player;
                  RaycastContext var461 = new RaycastContext(var642, var694, var706, var726, var734);
                  BlockHitResult var50 = var336.raycast(var461);
                  if (var50 != null) {
                     Type var340 = var50.getType();
                     Type var462 = Type.BLOCK;
                     if (var340 == var462) {
                        var45 = true;
                        Helper6 var343 = var1.helper6;
                        double var465 = var828 - 0.25;
                        double var647 = var833 - 0.25;
                        double var711 = var835 - 0.25;
                        double var739 = var828 + 0.25;
                        double var761 = var833 + 0.25;
                        double var783 = var835 + 0.25;
                        Color var801 = Settings.getSettingsModule836().method840(40);
                        Color var813 = Settings.getSettingsModule836().method840(140);
                        LinesSidesEnum var817 = LinesSidesEnum.Both;
                        var343.method117(var465, var647, var711, var739, var761, var783, var801, var813, var817, 0);
                     }
                  }

                  double var344 = var833;
                  double var593 = MINECRAFTCLIENT.world.getBottomY();
                  if (var344 < var593) {
                     Matrix4f var347 = var823;
                     VertexSorter var467 = VertexSorter.BY_DISTANCE;
                     RenderSystem.setProjectionMatrix(var347, var467);
                     return;
                  }

                  label151: {
                     if (var841 == 0.0) {
                        if (var845 != 0.0) {
                           GameRendererRenderWorldEvent2 var868 = var1;
                           Helper6 var869 = var868.helper6;
                           Vec3d var874 = var46;
                           double var875 = var874.getX();
                           Vec3d var877 = var46;
                           double var878 = var877.getY();
                           Vec3d var879 = var46;
                           double var880 = var879.getZ();
                           Vec3d var881 = var856;
                           double var882 = var881.getX();
                           Vec3d var883 = var856;
                           double var884 = var883.getY();
                           Vec3d var885 = var856;
                           double var886 = var885.getZ();
                           Settings var887 = Settings.getSettingsModule836();
                           Color var888 = var887.getColor368();
                           var869.method102(var875, var878, var880, var882, var884, var886, var888);
                           boolean var870 = var45;
                           if (!var870) {
                              continue;
                           }
                           break label151;
                        }

                        if (var853 == 0.0) {
                           continue;
                        }
                     }

                     GameRendererRenderWorldEvent2 var357 = var1;
                     Helper6 var358 = var357.helper6;
                     Vec3d var468 = var46;
                     double var469 = var468.getX();
                     Vec3d var649 = var46;
                     double var650 = var649.getY();
                     Vec3d var713 = var46;
                     double var714 = var713.getZ();
                     Vec3d var741 = var856;
                     double var742 = var741.getX();
                     Vec3d var763 = var856;
                     double var764 = var763.getY();
                     Vec3d var785 = var856;
                     double var786 = var785.getZ();
                     Settings var802 = Settings.getSettingsModule836();
                     Color var803 = var802.getColor368();
                     var358.method102(var469, var650, var714, var742, var764, var786, var803);
                     boolean var359 = var45;
                     if (!var359) {
                        continue;
                     }
                  }

                  var44 = true;
               }

               Matrix4f var388 = var823;
               VertexSorter var475 = VertexSorter.BY_DISTANCE;
               RenderSystem.setProjectionMatrix(var388, var475);
            }
         }
      }
   }

   private float method1784(Item var1) {
      if (!(var1 instanceof SplashPotionItem)) {
         if (var1 instanceof LingeringPotionItem) {
            return 0.4F;
         }

         if (var1 instanceof ExperienceBottleItem) {
            return 0.5F;
         }

         float var10;
         if (var1 instanceof TridentItem) {
            var10 = 2.0F;
         } else {
            var10 = 1.5F;
         }

         return var10;
      } else {
         return 0.4F;
      }
   }

   private boolean method1195(Item var1) {
      boolean var14;
      if (var1 instanceof EnderPearlItem
         || var1 instanceof ExperienceBottleItem
         || var1 instanceof SnowballItem
         || var1 instanceof EggItem
         || var1 instanceof SplashPotionItem) {
         var14 = true;
      } else if (var1 instanceof LingeringPotionItem) {
         var14 = true;
      } else {
         var14 = false;
      }

      return var14;
   }

   private boolean method576(Entity var1) {
      boolean var18;
      if (var1 instanceof ExperienceBottleEntity
         || var1 instanceof EnderPearlEntity
         || var1 instanceof ExperienceOrbEntity
         || var1 instanceof PotionEntity
         || var1 instanceof ArrowEntity
         || var1 instanceof TridentEntity
         || var1 instanceof SnowballEntity) {
         var18 = true;
      } else if (var1 instanceof EggEntity) {
         var18 = true;
      } else {
         var18 = false;
      }

      return var18;
   }
}
