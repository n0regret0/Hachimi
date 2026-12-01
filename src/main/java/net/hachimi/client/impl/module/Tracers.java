package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.FEETTORSOEnum;
import net.hachimi.client.api.enums.ONSCREENOFFSCREENEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper88;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class Tracers extends Toggle {
   Config<ONSCREENOFFSCREENEnum> config1;
   Config<FEETTORSOEnum> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<Color> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Color> config11;
   Config<Boolean> config12;
   Config<Color> config13;
   Config<Boolean> config14;
   Config<Color> config15;
   Config<Boolean> config16;
   Config<Color> config17;
   Config<Boolean> config18;
   Config<Color> config19;
   private int intVal;

   public Tracers() {
      super("Tracers", "Draws a tracer to all entities in render distance", COMBATMISCEnum.RENDER);
      ONSCREENOFFSCREENEnum var161 = ONSCREENOFFSCREENEnum.NORMAL;
      ONSCREENOFFSCREENEnum[] var215 = ONSCREENOFFSCREENEnum.values();
      EnumConfig var63 = new EnumConfig<>("Mode", "Render tracers to entities not visible on the screen", var161, var215);
      Config var30 = this.register(var63);
      this.config1 = var30;
      FEETTORSOEnum var164 = FEETTORSOEnum.FEET;
      FEETTORSOEnum[] var217 = FEETTORSOEnum.values();
      EnumConfig var64 = new EnumConfig<>("Target", "The body part of the entity to target", var164, var217);
      Config var32 = this.register(var64);
      this.config2 = var32;
      Float var168 = 1.0F;
      Float var220 = 1.0F;
      Float var242 = 5.0F;
      NumberConfig var65 = new NumberConfig<>("Width", "The line width of the tracer", var168, var220, var242);
      Config var34 = this.register(var65);
      this.config6 = var34;
      Boolean var172 = true;
      BooleanConfig var66 = new BooleanConfig("Players", "Render tracers to player", var172);
      Config var36 = this.register(var66);
      this.config7 = var36;
      Color var175 = new Color(200, 60, 60);
      ColorConfig var67 = new ColorConfig("PlayersColor", "The render color for players", var175, false, () -> this.config7.getValue());
      Config var38 = this.register(var67);
      this.config8 = var38;
      Boolean var179 = false;
      BooleanConfig var68 = new BooleanConfig("Friends", "Render tracers to players that are friended", var179, () -> this.config7.getValue());
      Config var40 = this.register(var68);
      this.config9 = var40;
      Boolean var183 = false;
      BooleanConfig var69 = new BooleanConfig("Invisibles", "Render tracers to invisible entities", var183);
      Config var42 = this.register(var69);
      this.config10 = var42;
      Color var186 = new Color(200, 100, 0);
      ColorConfig var70 = new ColorConfig("InvisiblesColor", "The render color for invisibles", var186, false, () -> this.config10.getValue());
      Config var44 = this.register(var70);
      this.config11 = var44;
      Boolean var190 = false;
      BooleanConfig var71 = new BooleanConfig("Monsters", "Render tracers to monsters", var190);
      Config var46 = this.register(var71);
      this.config12 = var46;
      Color var193 = new Color(200, 60, 60);
      ColorConfig var72 = new ColorConfig("MonstersColor", "The render color for monsters", var193, false, () -> this.config12.getValue());
      Config var48 = this.register(var72);
      this.config13 = var48;
      Boolean var197 = false;
      BooleanConfig var73 = new BooleanConfig("Animals", "Render tracers to animals", var197);
      Config var50 = this.register(var73);
      this.config14 = var50;
      Color var200 = new Color(0, 200, 0);
      ColorConfig var74 = new ColorConfig("AnimalsColor", "The render color for animals", var200, false, () -> this.config14.getValue());
      Config var52 = this.register(var74);
      this.config15 = var52;
      Boolean var204 = false;
      BooleanConfig var75 = new BooleanConfig("Vehicles", "Render tracers to vehicles", var204);
      Config var54 = this.register(var75);
      this.config16 = var54;
      Color var207 = new Color(200, 100, 0);
      ColorConfig var76 = new ColorConfig("VehiclesColor", "The render color for vehicles", var207, false, () -> this.config16.getValue());
      Config var56 = this.register(var76);
      this.config17 = var56;
      Boolean var211 = false;
      BooleanConfig var77 = new BooleanConfig("Items", "Render tracers to items", var211);
      Config var58 = this.register(var77);
      this.config18 = var58;
      Color var214 = new Color(255, 255, 255);
      ColorConfig var78 = new ColorConfig("ItemsColor", "The render color for items", var214, false, () -> this.config18.getValue());
      Config var60 = this.register(var78);
      this.config19 = var60;
   }

   @Override
   public String getModuleData() {
      return Integer.toString(this.intVal);
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && var1.helper6 != null) {
         if (!MINECRAFTCLIENT.options.hudHidden) {
            this.intVal = 0;
            Vector3f var42 = new Vector3f(0.0F, 0.0F, 1.0F);
            Vector3f var19 = var42;
            if (MINECRAFTCLIENT.options.getBobView().getValue() && !Freecam.getFreecamModule1504().isFlag84()) {
               MatrixStack var51 = new MatrixStack();
               MatrixStack var20 = var51;
               if (MinecraftClient.getInstance().getCameraEntity() instanceof PlayerEntity var22) {
                  float var23 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                  float var62 = var22.horizontalSpeed;
                  float var158 = var22.prevHorizontalSpeed;
                  float var24 = var62 - var158;
                  float var65 = var22.horizontalSpeed;
                  float var159 = var24;
                  float var215 = var23;
                  float var160 = var159 * var215;
                  float var25 = var65 + var160;
                  float var67 = var23;
                  float var162 = var22.prevStrideDistance;
                  float var217 = var22.strideDistance;
                  float var26 = MathHelper.lerp(var67, var162, var217);
                  MatrixStack var69 = var20;
                  float var165 = MathHelper.sin(var25 * 3.1415927F);
                  float var219 = var26;
                  double var171 = -(var165 * var219 * 0.5);
                  float var273 = MathHelper.cos(var25 * 3.1415927F);
                  float var290 = var26;
                  double var276 = Math.abs(var273 * var290);
                  var69.translate(var171, var276, 0.0);
                  MatrixStack var70 = var20;
                  RotationAxis var173 = RotationAxis.POSITIVE_Z;
                  float var222 = MathHelper.sin(var25 * 3.1415927F);
                  float var279 = var26;
                  float var224 = var222 * var279 * 3.0F;
                  Quaternionf var174 = var173.rotationDegrees(var224);
                  var70.multiply(var174);
                  MatrixStack var71 = var20;
                  RotationAxis var175 = RotationAxis.POSITIVE_X;
                  float var228 = MathHelper.cos(var25 * 3.1415927F - 0.2F);
                  float var283 = var26;
                  float var231 = Math.abs(var228 * var283) * 5.0F;
                  Quaternionf var176 = var175.rotationDegrees(var231);
                  var71.multiply(var176);
               }

               Vector3f var72 = var19;
               Matrix4f var180 = var20.peek().getPositionMatrix().invert();
               Vector3f var73 = var72.mulPosition(var180);
            }

            double var234 = var19.x;
            double var293 = var19.y;
            double var319 = var19.z;
            Vec3d var74 = new Vec3d(var234, var293, var319);
            float var189 = (float)Math.toRadians(MINECRAFTCLIENT.gameRenderer.getCamera().getPitch());
            Vec3d var75 = var74.rotateX(var189);
            float var198 = (float)Math.toRadians(MINECRAFTCLIENT.gameRenderer.getCamera().getYaw());
            Vec3d var76 = var75.rotateY(var198);
            Vec3d var202 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
            Vec3d var328 = var76.add(var202);
            float var329 = var1.method137();

            for (Entity var331 : MINECRAFTCLIENT.world.getEntities()) {
               if (var331 != null && var331.isAlive()) {
                  Entity var92 = var331;
                  ClientPlayerEntity var204 = MINECRAFTCLIENT.player;
                  if (var92 != var204) {
                     if (switch ((ONSCREENOFFSCREENEnum)this.config1.getValue()) {
                        case ON_SCREEN -> Helper12.method180(var331.getBoundingBox());
                        case OFF_SCREEN -> {
                           if (!Helper12.method180(var331.getBoundingBox())) {
                              yield true;
                           } else {
                              yield false;
                           }
                        }
                        case NORMAL -> true;
                        default -> {
                           Object var268 = null;
                           Object var288 = null;
                           MatchException var149 = new MatchException((String)var268, (Throwable)var288);
                           throw var149;
                        }
                     }) {
                        Color var333;
                        label70: {
                           if (var331 instanceof PlayerEntity) {
                              MsgManager var101 = Managers.msgManager;
                              Text var206 = var331.getDisplayName();
                              if (!var101.method567(var206)) {
                                 Tracers var336 = this;
                                 Entity var339 = var331;
                                 Color var337 = var336.method1648(var339);
                                 var333 = var337;
                                 Color var338 = var333;
                                 if (var338 == null) {
                                    continue;
                                 }
                                 break label70;
                              }

                              if (!this.config9.getValue()) {
                                 continue;
                              }
                           }

                           Tracers var108 = this;
                           Entity var207 = var331;
                           Color var109 = var108.method1648(var207);
                           var333 = var109;
                           Color var110 = var333;
                           if (var110 == null) {
                              continue;
                           }
                        }

                        double var112 = var331.prevX;
                        double var237 = var331.getX();
                        double var296 = var331.prevX;
                        double var239 = var237 - var296;
                        double var299 = var329;
                        double var241 = var239 * var299;
                        double var334 = var112 + var241;
                        double var117 = var331.prevY;
                        double var244 = var331.getY();
                        double var302 = var331.prevY;
                        double var246 = var244 - var302;
                        double var305 = var329;
                        double var248 = var246 * var305;
                        double var27 = var117 + var248;
                        double var122 = var331.prevZ;
                        double var251 = var331.getZ();
                        double var308 = var331.prevZ;
                        double var253 = var251 - var308;
                        double var311 = var329;
                        double var255 = var253 * var311;
                        double var29 = var122 + var255;
                        double var128 = var331.getBoundingBox().maxY;
                        double var259 = var331.getBoundingBox().minY;
                        double var31 = var128 - var259;
                        Object var134 = this.config2.getValue();
                        FEETTORSOEnum var208 = FEETTORSOEnum.HEAD;
                        if (var134 == var208) {
                           double var145 = var27;
                           double var266 = var31;
                           var27 = var145 + var266;
                        } else {
                           Object var137 = this.config2.getValue();
                           FEETTORSOEnum var209 = FEETTORSOEnum.TORSO;
                           if (var137 == var209) {
                              double var138 = var27;
                              double var263 = var31 / 2.0;
                              var27 = var138 + var263;
                           }
                        }

                        Helper6 var143 = var1.helper6;
                        double var211 = var328.x;
                        double var286 = var328.y;
                        double var316 = var328.z;
                        double var10 = var334;
                        double var12 = var27;
                        double var14 = var29;
                        Color var16 = var333;
                        double var326 = this.config6.getValue() / 4.0F;
                        var143.method104(var211, var286, var316, var10, var12, var14, var16, var326);
                        int var214 = this.intVal + 1;
                        this.intVal = var214;
                     }
                  }
               }
            }
         }
      }
   }

   private Color method1648(Entity var1) {
      label102: {
         label82: {
            label81: {
               label90: {
                  label79: {
                     label91: {
                        label77: {
                           label92: {
                              if (var1.isInvisible()) {
                                 if (this.config10.getValue()) {
                                    return this.config11.getValue();
                                 }

                                 Entity var11 = var1;
                                 boolean var12 = var11 instanceof PlayerEntity;
                                 if (!var12) {
                                    break label92;
                                 }
                              } else {
                                 Entity var80 = var1;
                                 boolean var81 = var80 instanceof PlayerEntity;
                                 if (!var81) {
                                    break label92;
                                 }
                              }

                              PlayerEntity var4 = (PlayerEntity)var1;
                              if (this.config7.getValue()) {
                                 MsgManager var20 = Managers.msgManager;
                                 Text var79 = var4.getName();
                                 if (var20.method567(var79)) {
                                    return Socials.getSocialsModule843().getColor368();
                                 }

                                 return this.config8.getValue();
                              }

                              Entity var28 = var1;
                              boolean var29 = Helper88.method576(var28);
                              if (!var29) {
                                 break label91;
                              }
                              break label77;
                           }

                           Entity var82 = var1;
                           boolean var83 = Helper88.method576(var82);
                           if (!var83) {
                              break label91;
                           }
                        }

                        if (this.config12.getValue()) {
                           return this.config13.getValue();
                        }

                        Entity var39 = var1;
                        boolean var40 = Helper88.method938(var39);
                        if (var40) {
                           break label90;
                        }
                        break label79;
                     }

                     Entity var84 = var1;
                     boolean var85 = Helper88.method938(var84);
                     if (var85) {
                        break label90;
                     }
                  }

                  if (!Helper88.method937(var1)) {
                     Entity var52 = var1;
                     boolean var53 = Helper88.method1878(var52);
                     if (!var53) {
                        break label102;
                     }
                     break label82;
                  }

                  Tracers var43 = this;
                  Config var44 = var43.config14;
                  Object var45 = var44.getValue();
                  Boolean var46 = (Boolean)var45;
                  boolean var47 = var46;
                  if (var47) {
                     return this.config15.getValue();
                  }
                  break label81;
               }

               Tracers var86 = this;
               Config var87 = var86.config14;
               Object var88 = var87.getValue();
               Boolean var89 = (Boolean)var88;
               boolean var90 = var89;
               if (var90) {
                  return this.config15.getValue();
               }
            }

            Entity var91 = var1;
            boolean var92 = Helper88.method1878(var91);
            if (!var92) {
               break label102;
            }
         }

         if (this.config16.getValue()) {
            return this.config17.getValue();
         }

         Entity var59 = var1;
         boolean var60 = var59 instanceof ItemEntity;
         if (!var60) {
            return null;
         }

         return this.config18.getValue() ? this.config19.getValue() : null;
      }

      Entity var93 = var1;
      boolean var94 = var93 instanceof ItemEntity;
      if (!var94) {
         return null;
      } else {
         return this.config18.getValue() ? this.config19.getValue() : null;
      }
   }
}
