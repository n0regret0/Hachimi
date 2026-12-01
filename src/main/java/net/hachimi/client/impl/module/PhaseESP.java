package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper125;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class PhaseESP extends Toggle {
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Color> config8;
   Config<Color> config9;
   Config<Color> config10;

   public PhaseESP() {
      super("PhaseESP", "Displays safe phase blocks", COMBATMISCEnum.RENDER);
      Boolean var82 = true;
      BooleanConfig var37 = new BooleanConfig("Line", "Renders line phase blocks", var82);
      Config var22 = this.register(var37);
      this.config1 = var22;
      Float var86 = 1.0F;
      Float var106 = 1.0F;
      Float var115 = 5.0F;
      NumberConfig var38 = new NumberConfig<>("Width", "The line width of the render", var86, var106, var115);
      Config var24 = this.register(var38);
      this.config2 = var24;
      Boolean var90 = true;
      BooleanConfig var39 = new BooleanConfig("Diagonal", "Renders safe diagonal phase blocks", var90);
      Config var26 = this.register(var39);
      this.config6 = var26;
      Boolean var94 = false;
      BooleanConfig var40 = new BooleanConfig("Safe", "Highlights safe phase blocks", var94);
      Config var28 = this.register(var40);
      this.config7 = var28;
      Color var97 = new Color(255, 0, 0, 50);
      ColorConfig var41 = new ColorConfig("UnsafeColor", "The color for rendering unsafe phase blocks", var97, true, false);
      Config var30 = this.register(var41);
      this.config8 = var30;
      Color var100 = new Color(255, 255, 0, 50);
      ColorConfig var42 = new ColorConfig("ObsidianColor", "The color for rendering obsidian phase blocks", var100, true, false, () -> this.config7.getValue());
      Config var32 = this.register(var42);
      this.config9 = var32;
      Color var103 = new Color(0, 255, 0, 50);
      ColorConfig var43 = new ColorConfig("BedrockColor", "The color for rendering bedrock phase blocks", var103, true, false, () -> this.config7.getValue());
      Config var34 = this.register(var43);
      this.config10 = var34;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && MINECRAFTCLIENT.player.isOnGround()) {
         if (var1.helper6 != null) {
            BlockPos var21 = MINECRAFTCLIENT.player.getBlockPos();
            Vec3d var22 = MINECRAFTCLIENT.player.getPos();
            double var57 = var22.getX();
            double var302 = var21.getX();
            double var23 = var57 - var302;
            double var62 = var22.getZ();
            double var306 = var21.getZ();
            double var25 = var62 - var306;
            Direction[] var27 = Direction.values();
            int var28 = var27.length;
            int var29 = 0;

            while (true) {
               int var70 = var29;
               int var3 = var28;
               if (var70 >= var3) {
                  if (this.config6.getValue()) {
                     double var718 = var21.getX();
                     double var720 = var21.getY();
                     double var31 = var21.getZ();
                     BlockPos var88 = var21;
                     Direction var251 = Direction.WEST;
                     BlockPos var89 = var88.offset(var251);
                     Direction var252 = Direction.NORTH;
                     BlockPos var34 = var89.offset(var252);
                     BlockPos var253 = var34;
                     Color var35 = this.method1725(var253);
                     if (var35 != null && var23 <= 0.35 && var25 <= 0.35) {
                        if (!this.config1.getValue()) {
                           Helper6 var106 = var1.helper6;
                           double var343 = var34.getX();
                           double var397 = var34.getY();
                           double var442 = var34.getZ();
                           double var492 = var34.getX() + 1;
                           double var555 = var34.getY() + 0.01;
                           double var616 = var34.getZ() + 1;
                           Box var254 = new Box(var343, var397, var442, var492, var555, var616);
                           Color var312 = var35;
                           Color var345 = var35;
                           LinesSidesEnum var6 = LinesSidesEnum.Both;
                           var106.method119(var254, var312, var345, var6, 0);
                        } else {
                           Helper6 var171 = var1.helper6;
                           double var277 = var718;
                           double var371 = var720;
                           double var425 = var31;
                           double var470 = var718;
                           double var527 = var720 + 1.0;
                           double var593 = var31;
                           Color var646 = var35;
                           double var686 = this.config2.getValue().floatValue();
                           var171.method104(var277, var371, var425, var470, var527, var593, var646, var686);
                        }
                     }

                     BlockPos var107 = var21;
                     Direction var255 = Direction.WEST;
                     BlockPos var108 = var107.offset(var255);
                     Direction var256 = Direction.SOUTH;
                     BlockPos var36 = var108.offset(var256);
                     BlockPos var257 = var36;
                     Color var37 = this.method1725(var257);
                     if (var37 != null && var23 <= 0.35 && var25 >= 0.65) {
                        if (!this.config1.getValue()) {
                           Helper6 var169 = var1.helper6;
                           double var368 = var36.getX();
                           double var422 = var36.getY();
                           double var468 = var36.getZ();
                           double var523 = var36.getX() + 1;
                           double var589 = var36.getY() + 0.01;
                           double var644 = var36.getZ() + 1;
                           Box var276 = new Box(var368, var422, var468, var523, var589, var644);
                           Color var327 = var37;
                           Color var370 = var37;
                           LinesSidesEnum var389 = LinesSidesEnum.Both;
                           var169.method119(var276, var327, var370, var389, 0);
                        } else {
                           Helper6 var125 = var1.helper6;
                           double var258 = var718;
                           double var346 = var720;
                           double var402 = var31 + 1.0;
                           double var446 = var718;
                           double var496 = var720 + 1.0;
                           double var561 = var31 + 1.0;
                           Color var620 = var37;
                           double var662 = this.config2.getValue().floatValue();
                           var125.method104(var258, var346, var402, var446, var496, var561, var620, var662);
                        }
                     }

                     BlockPos var126 = var21;
                     Direction var260 = Direction.EAST;
                     BlockPos var127 = var126.offset(var260);
                     Direction var261 = Direction.NORTH;
                     BlockPos var38 = var127.offset(var261);
                     BlockPos var262 = var38;
                     Color var39 = this.method1725(var262);
                     if (var39 != null && var23 >= 0.65 && var25 <= 0.35) {
                        if (!this.config1.getValue()) {
                           Helper6 var167 = var1.helper6;
                           double var363 = var38.getX();
                           double var417 = var38.getY();
                           double var464 = var38.getZ();
                           double var518 = var38.getX() + 1;
                           double var583 = var38.getY() + 0.01;
                           double var637 = var38.getZ() + 1;
                           Box var275 = new Box(var363, var417, var464, var518, var583, var637);
                           Color var326 = var39;
                           Color var365 = var39;
                           LinesSidesEnum var388 = LinesSidesEnum.Both;
                           var167.method119(var275, var326, var365, var388, 0);
                        } else {
                           Helper6 var144 = var1.helper6;
                           double var265 = var718 + 1.0;
                           double var350 = var720;
                           double var404 = var31;
                           double var450 = var718 + 1.0;
                           double var502 = var720 + 1.0;
                           double var565 = var31;
                           Color var621 = var39;
                           double var669 = this.config2.getValue().floatValue();
                           var144.method104(var265, var350, var404, var450, var502, var565, var621, var669);
                        }
                     }

                     BlockPos var145 = var21;
                     Direction var267 = Direction.EAST;
                     BlockPos var146 = var145.offset(var267);
                     Direction var268 = Direction.SOUTH;
                     BlockPos var40 = var146.offset(var268);
                     BlockPos var269 = var40;
                     Color var41 = this.method1725(var269);
                     if (var41 != null && var23 >= 0.65 && var25 >= 0.65) {
                        if (!this.config1.getValue()) {
                           Helper6 var163 = var1.helper6;
                           double var354 = var40.getX();
                           double var408 = var40.getY();
                           double var454 = var40.getZ();
                           double var507 = var40.getX() + 1;
                           double var571 = var40.getY() + 0.01;
                           double var627 = var40.getZ() + 1;
                           Box var270 = new Box(var354, var408, var454, var507, var571, var627);
                           Color var325 = var41;
                           Color var356 = var41;
                           LinesSidesEnum var387 = LinesSidesEnum.Both;
                           var163.method119(var270, var325, var356, var387, 0);
                        } else {
                           Helper6 var165 = var1.helper6;
                           double var273 = var718 + 1.0;
                           double var359 = var720;
                           double var413 = var31 + 1.0;
                           double var460 = var718 + 1.0;
                           double var513 = var720 + 1.0;
                           double var577 = var31 + 1.0;
                           Color var631 = var41;
                           double var677 = this.config2.getValue().floatValue();
                           var165.method104(var273, var359, var413, var460, var513, var577, var631, var677);
                        }
                     }
                  }

                  return;
               }

               Direction[] var172 = var27;
               int var279 = var29;
               Direction var30 = var172[var279];
               if (var30.getAxis().isHorizontal()) {
                  BlockPos var177 = var21;
                  Direction var280 = var30;
                  BlockPos var722 = var177.offset(var280);
                  ClientWorld var180 = MINECRAFTCLIENT.world;
                  BlockPos var281 = var722;
                  if (!var180.getBlockState(var281).isReplaceable()) {
                     BlockPos var282 = var722;
                     Color var33 = this.method1725(var282);
                     label136:
                     if (var33 != null) {
                        double var723;
                        double var725;
                        double var727;
                        Box var729;
                        label134: {
                           label150: {
                              label132: {
                                 label151: {
                                    var723 = var722.getX();
                                    var725 = var722.getY();
                                    var727 = var722.getZ();
                                    double var328 = var723;
                                    double var390 = var725;
                                    double var8 = var727;
                                    double var488 = var723 + 1.0;
                                    double var550 = var725 + 0.01;
                                    double var611 = var727 + 1.0;
                                    Box var198 = new Box(var328, var390, var8, var488, var550, var611);
                                    var729 = var198;
                                    Direction var199 = var30;
                                    Direction var283 = Direction.EAST;
                                    if (var199 == var283) {
                                       if (var23 >= 0.65) {
                                          if (!this.config1.getValue()) {
                                             Helper6 var250 = var1.helper6;
                                             Box var300 = var729;
                                             Color var341 = var33;
                                             Color var386 = var33;
                                             LinesSidesEnum var395 = LinesSidesEnum.Both;
                                             var250.method119(var300, var341, var386, var395, 0);
                                          } else {
                                             Helper6 var248 = var1.helper6;
                                             double var298 = var723;
                                             double var384 = var725;
                                             double var438 = var727;
                                             double var486 = var723;
                                             double var541 = var725;
                                             double var607 = var727 + 1.0;
                                             Color var656 = var33;
                                             double var716 = this.config2.getValue().floatValue();
                                             var248.method104(var298, var384, var438, var486, var541, var607, var656, var716);
                                          }
                                          break label136;
                                       }

                                       Direction var203 = var30;
                                       Direction var284 = Direction.WEST;
                                       if (var203 != var284) {
                                          break label151;
                                       }
                                    } else {
                                       Direction var730 = var30;
                                       Direction var733 = Direction.WEST;
                                       if (var730 != var733) {
                                          break label151;
                                       }
                                    }

                                    if (var23 <= 0.35) {
                                       if (!this.config1.getValue()) {
                                          Helper6 var215 = var1.helper6;
                                          Box var289 = var729;
                                          Color var334 = var33;
                                          Color var377 = var33;
                                          LinesSidesEnum var392 = LinesSidesEnum.Both;
                                          var215.method119(var289, var334, var377, var392, 0);
                                       } else {
                                          Helper6 var213 = var1.helper6;
                                          double var287 = var723 + 1.0;
                                          double var375 = var725;
                                          double var427 = var727;
                                          double var474 = var723 + 1.0;
                                          double var531 = var725;
                                          double var597 = var727 + 1.0;
                                          Color var649 = var33;
                                          double var695 = this.config2.getValue().floatValue();
                                          var213.method104(var287, var375, var427, var474, var531, var597, var649, var695);
                                       }
                                       break label136;
                                    }

                                    Direction var216 = var30;
                                    Direction var290 = Direction.SOUTH;
                                    if (var216 != var290) {
                                       break label150;
                                    }
                                    break label132;
                                 }

                                 Direction var731 = var30;
                                 Direction var734 = Direction.SOUTH;
                                 if (var731 != var734) {
                                    break label150;
                                 }
                              }

                              if (var25 >= 0.65) {
                                 if (!this.config1.getValue()) {
                                    Helper6 var226 = var1.helper6;
                                    Box var291 = var729;
                                    Color var337 = var33;
                                    Color var378 = var33;
                                    LinesSidesEnum var393 = LinesSidesEnum.Both;
                                    var226.method119(var291, var337, var378, var393, 0);
                                 } else {
                                    Helper6 var228 = var1.helper6;
                                    double var292 = var723;
                                    double var379 = var725;
                                    double var431 = var727;
                                    double var478 = var723 + 1.0;
                                    double var535 = var725;
                                    double var599 = var727;
                                    Color var650 = var33;
                                    double var702 = this.config2.getValue().floatValue();
                                    var228.method104(var292, var379, var431, var478, var535, var599, var650, var702);
                                 }
                                 break label136;
                              }

                              Direction var229 = var30;
                              Direction var294 = Direction.NORTH;
                              if (var229 != var294) {
                                 break label136;
                              }
                              break label134;
                           }

                           Direction var732 = var30;
                           Direction var735 = Direction.NORTH;
                           if (var732 != var735) {
                              break label136;
                           }
                        }

                        if (var25 <= 0.35) {
                           if (!this.config1.getValue()) {
                              Helper6 var239 = var1.helper6;
                              Box var295 = var729;
                              Color var340 = var33;
                              Color var381 = var33;
                              LinesSidesEnum var394 = LinesSidesEnum.Both;
                              var239.method119(var295, var340, var381, var394, 0);
                           } else {
                              Helper6 var241 = var1.helper6;
                              double var296 = var723;
                              double var382 = var725;
                              double var436 = var727 + 1.0;
                              double var484 = var723 + 1.0;
                              double var539 = var725;
                              double var603 = var727 + 1.0;
                              Color var653 = var33;
                              double var709 = this.config2.getValue().floatValue();
                              var241.method104(var296, var382, var436, var484, var539, var603, var653, var709);
                           }
                        }
                     }
                  }
               }

               var29++;
            }
         }
      }
   }

   private Color method1725(BlockPos var1) {
      if (MINECRAFTCLIENT.world.getBlockState(var1).isAir()) {
         return null;
      }

      ClientWorld var11 = MINECRAFTCLIENT.world;
      BlockPos var38 = var1.down();
      BlockState var4 = var11.getBlockState(var38);
      Color var5 = null;
      if (var4.isReplaceable()) {
         var5 = this.config8.getValue();
      } else if (this.config7.getValue()) {
         if (Helper125.method1532(var4.getBlock())) {
            var5 = this.config10.getValue();
         } else {
            var5 = this.config9.getValue();
         }
      }

      return var5;
   }
}
