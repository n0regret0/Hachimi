package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.text.DecimalFormat;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.IconESPEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper42;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class BreakESP extends Toggle {
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/breakesp/pickaxe.png");
   private final Color color;
   private final Color color1;
   private final Color color2;
   private final DecimalFormat decimalFormat;
   private final Matrix4f matrix4f;
   private final Matrix4f matrix4f3;
   private boolean flag;
   Config<IconESPEnum> config6;
   Config<Float> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<LinesSidesEnum> config10;
   Config<Color> config11;
   Config<Color> config12;
   Config<LINEARSINEINEnum> config13;
   Config<Boolean> config14;
   Config<Color> config15;
   Config<Color> z;

   public BreakESP() {
      super("BreakESP", "Highlights primary and extra mining positions with predicted progress", COMBATMISCEnum.RENDER);
      Color var32 = new Color(255, 6, 6);
      this.color = var32;
      Color var33 = new Color(0, 255, 12);
      this.color1 = var33;
      Color var34 = new Color(255, 179, 96);
      this.color2 = var34;
      DecimalFormat var35 = new DecimalFormat("0.0");
      this.decimalFormat = var35;
      Matrix4f var36 = new Matrix4f();
      this.matrix4f = var36;
      Matrix4f var37 = new Matrix4f();
      this.matrix4f3 = var37;
      this.flag = false;
      IconESPEnum var144 = IconESPEnum.ESP;
      IconESPEnum[] var179 = IconESPEnum.values();
      EnumConfig var63 = new EnumConfig<>("Mode", "Icon renders pickaxe and progress. ESP renders the 3D mining box.", var144, var179);
      Config var40 = this.register(var63);
      this.config6 = var40;
      Float var148 = 5.0F;
      Float var182 = 10.0F;
      Float var202 = 50.0F;
      NumberConfig var64 = new NumberConfig<>("Range", "The range to render breaking blocks", var148, var182, var202);
      Config var42 = this.register(var64);
      this.config7 = var42;
      Boolean var152 = true;
      BooleanConfig var65 = new BooleanConfig("Progress", "Show mining progress", var152);
      Config var44 = this.register(var65);
      this.config8 = var44;
      Boolean var156 = true;
      BooleanConfig var66 = new BooleanConfig("Name", "Show miner name", var156);
      Config var46 = this.register(var66);
      this.config9 = var46;
      LinesSidesEnum var159 = LinesSidesEnum.Both;
      LinesSidesEnum[] var186 = LinesSidesEnum.values();
      EnumConfig var67 = new EnumConfig<>("Shape", "How the shapes are rendered.", var159, var186, () -> {
         Object var4 = this.config6.getValue();
         IconESPEnum var2 = IconESPEnum.ESP;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var48 = this.register(var67);
      this.config10 = var48;
      Color var162 = new Color(181, 156, 255, 70);
      ColorConfig var68 = new ColorConfig("Side", "Color of side", var162, () -> {
         Object var4 = this.config6.getValue();
         IconESPEnum var2 = IconESPEnum.ESP;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var50 = this.register(var68);
      this.config11 = var50;
      Color var165 = new Color(181, 156, 255, 100);
      ColorConfig var69 = new ColorConfig("Line", "Color of line", var165, () -> {
         Object var4 = this.config6.getValue();
         IconESPEnum var2 = IconESPEnum.ESP;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var52 = this.register(var69);
      this.config12 = var52;
      LINEARSINEINEnum var168 = LINEARSINEINEnum.CUBIC_IN_OUT;
      LINEARSINEINEnum[] var194 = LINEARSINEINEnum.values();
      EnumConfig var70 = new EnumConfig<>("Easing", "Animation easing", var168, var194, () -> {
         Object var4 = this.config6.getValue();
         IconESPEnum var2 = IconESPEnum.ESP;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var54 = this.register(var70);
      this.config13 = var54;
      Boolean var172 = true;
      BooleanConfig var71 = new BooleanConfig("ExtraMine", "Shows the second mining position detected from breaking packets.", var172);
      Config var56 = this.register(var71);
      this.config14 = var56;
      Color var175 = new Color(181, 156, 255, 100);
      ColorConfig var72 = new ColorConfig("ExtraBox", "Extra mining outline color", var175, () -> {
         Object var4 = this.config6.getValue();
         IconESPEnum var2 = IconESPEnum.ESP;
         boolean var11;
         if (var4 == var2) {
            if (this.config14.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var58 = this.register(var72);
      this.config15 = var58;
      Color var178 = new Color(181, 156, 255, 70);
      ColorConfig var73 = new ColorConfig("ExtraFill", "Extra mining fill color", var178, () -> {
         Object var4 = this.config6.getValue();
         IconESPEnum var2 = IconESPEnum.ESP;
         boolean var10;
         if (var4 == var2) {
            if (this.config14.getValue()) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var60 = this.register(var73);
      this.z = var60;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && var1.helper6 != null) {
         if (Managers.manager16 != null) {
            if (var1.getMatrixStack135() != null) {
               Matrix4f var20 = this.matrix4f;
               Matrix4f var63 = var1.getMatrixStack135().peek().getPositionMatrix();
               Matrix4f var21 = var20.set(var63);
               Matrix4f var23 = this.matrix4f3;
               Matrix4f var64 = RenderSystem.getProjectionMatrix();
               Matrix4f var24 = var23.set(var64);
               this.flag = true;
            }

            Object var28 = this.config6.getValue();
            IconESPEnum var66 = IconESPEnum.ESP;
            boolean var60;
            if (var28 == var66) {
               var60 = true;
            } else {
               var60 = false;
            }

            boolean var7 = var60;

            for (Helper42 var73 : Managers.manager16.concurrentHashMap.values()) {
               boolean var75 = var7;
               this.method1629(var1, var73, false, var75);
            }

            if (this.config14.getValue()) {
               for (Helper42 var9 : Managers.manager16.concurrentHashMap1.values()) {
                  Manager16 var49 = Managers.manager16;
                  BlockPos var68 = var9.blockPos;
                  Helper42 var10 = var49.method707(var68);
                  if (var10 != null) {
                     BlockPos var53 = var10.blockPos;
                     BlockPos var70 = var9.blockPos;
                     if (!var53.equals(var70)) {
                        BreakESP var55 = this;
                        GameRendererRenderWorldEvent2 var71 = var1;
                        Helper42 var4 = var9;
                        boolean var5 = true;
                        boolean var6 = var7;
                        var55.method1629(var71, var4, var5, var6);
                     }
                  } else {
                     BreakESP var80 = this;
                     GameRendererRenderWorldEvent2 var81 = var1;
                     Helper42 var77 = var9;
                     boolean var78 = true;
                     boolean var79 = var7;
                     var80.method1629(var81, var77, var78, var79);
                  }
               }
            }
         }
      }
   }

   private void method1629(GameRendererRenderWorldEvent2 var1, Helper42 var2, boolean var3, boolean var4) {
      PlayerEntity var18 = var2.getPlayerEntity712();
      if (var18 != null) {
         BlockPos var19 = var2.blockPos;
         double var36 = var19.getX() + 0.5;
         double var139 = var19.getY() + 0.5;
         double var197 = var19.getZ() + 0.5;
         double var38 = Helper149.method2226(var36, var139, var197);
         double var146 = this.config7.getValue().floatValue();
         if (!(var38 > var146)) {
            double var152 = var2.helper44.method721();
            double var200 = var2.doubleVal;
            double var154 = var152 / var200;
            double var20 = Math.min(1.0, var154);
            if (var4) {
               LINEARSINEINEnum var159 = this.config13.getValue();
               double var12 = var20;
               double var176 = 1.0 - var12;
               double var160 = var159.ease(var176);
               double var22 = 0.5 * var160;
               BlockPos var162 = var19;
               Box var50 = new Box(var162);
               double var114 = var22;
               double var178 = var22;
               double var206 = var22;
               Box var51 = var50.shrink(var114, var178, var206);
               double var118 = -var22;
               double var182 = -var22;
               double var210 = -var22;
               Box var25 = var51.shrink(var118, var182, var210);
               Color var57;
               if (var3) {
                  var57 = this.z.getValue();
               } else {
                  var57 = this.config11.getValue();
               }

               Color var26 = var57;
               Color var112;
               if (var3) {
                  var112 = this.config15.getValue();
               } else {
                  var112 = this.config12.getValue();
               }

               Color var27 = var112;
               Helper6 var63 = var1.helper6;
               Box var120 = var25;
               Color var163 = var26;
               Color var184 = var27;
               LinesSidesEnum var205 = this.config10.getValue();
               var63.method121(var120, var163, var184, var205);
            }

            boolean var220 = this.config9.getValue();
            boolean var24 = this.config8.getValue();
            if (var220) {
               MatrixStack var76 = var1.getMatrixStack135();
               String var123 = var18.getGameProfile().getName();
               Vec3d var165 = var19.toCenterPos();
               double var185 = 0.0;
               double var216;
               if (var24) {
                  var216 = 0.15;
               } else {
                  var216 = 0.0;
               }

               Vec3d var166 = var165.add(var185, var216, 0.0);
               Helper12.method196(var76, var123, var166, -1);
            }

            if (var24) {
               String var80;
               if (var3) {
                  var80 = "Double";
               } else if (var2.flag) {
                  var80 = "§4Failed";
               } else if (var2.flag1) {
                  var80 = "Broke";
               } else {
                  DecimalFormat var102 = this.decimalFormat;
                  double var132 = var20 * 100.0;
                  var80 = var102.format(var132) + "%";
               }

               String var221 = var80;
               int var113;
               if (var3) {
                  var113 = this.color2.getRGB();
               } else if (var2.flag1) {
                  ClientWorld var92 = MINECRAFTCLIENT.world;
                  BlockPos var128 = var19;
                  Color var111;
                  if (var92.isAir(var128)) {
                     var111 = this.color1;
                  } else {
                     var111 = this.color;
                  }

                  var113 = var111.getRGB();
               } else {
                  Color var89 = this.color;
                  Color var127 = this.color1;
                  float var173 = (float)var20;
                  var113 = Helper116.method1988(var89, var127, var173).getRGB();
               }

               int var222 = var113;
               MatrixStack var85 = var1.getMatrixStack135();
               String var125 = var221;
               Vec3d var169 = var19.toCenterPos();
               double var188 = 0.0;
               double var214;
               if (var220) {
                  var214 = -0.15;
               } else {
                  var214 = 0.0;
               }

               Vec3d var170 = var169.add(var188, var214, 0.0);
               int var190 = var222;
               Helper12.method196(var85, var125, var170, var190);
            }
         }
      }
   }

   @EventListener
   public void onInGameHudRenderEvent(InGameHudRenderEvent var1) {
      Object var23 = this.config6.getValue();
      IconESPEnum var3 = IconESPEnum.Icon;
      if (var23 == var3 && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (Managers.manager16 != null) {
            for (Helper42 var16 : Managers.manager16.concurrentHashMap.values()) {
               if (var16.getPlayerEntity712() != null) {
                  BlockPos var18 = var16.blockPos;
                  double var47 = var18.getX() + 0.5;
                  double var76 = var18.getY() + 0.5;
                  double var90 = var18.getZ() + 0.5;
                  double var49 = Helper149.method2226(var47, var76, var90);
                  double var83 = this.config7.getValue().floatValue();
                  if (!(var49 > var83)) {
                     Vec3d var68 = var18.toCenterPos();
                     Vec3d var19 = this.method1019(var68);
                     if (var19 != null) {
                        int var20 = (int)var19.x - 8;
                        int var21 = (int)var19.y - 8;
                        DrawContext var66 = var1.getDrawContext386();
                        Identifier var71 = IDENTIFIER;
                        int var85 = var20;
                        int var6 = var21;
                        var66.drawTexture(var71, var85, var6, 0.0F, 0.0F, 16, 16, 16, 16);
                     }
                  }
               }
            }
         }
      }
   }

   private Vec3d method1019(Vec3d var1) {
      if (!this.flag || MINECRAFTCLIENT.gameRenderer == null) {
         return null;
      }

      if (MINECRAFTCLIENT.gameRenderer.getCamera() == null) {
         return null;
      }

      Vec3d var10 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
      double var70 = var1.x;
      double var89 = var10.x;
      float var74 = (float)(var70 - var89);
      double var84 = var1.y;
      double var110 = var10.y;
      float var88 = (float)(var84 - var110);
      double var92 = var1.z;
      double var113 = var10.z;
      float var96 = (float)(var92 - var113);
      Vector4f var27 = new Vector4f(var74, var88, var96, 1.0F);
      Vector4f var11 = var27;
      Vector4f var28 = var11;
      Matrix4f var58 = this.matrix4f;
      Vector4f var29 = var28.mul(var58);
      Matrix4f var60 = this.matrix4f3;
      Vector4f var30 = var29.mul(var60);
      if (var11.w <= 0.0F) {
         return null;
      }

      float var35 = var11.x;
      float var63 = var11.w;
      float var12 = var35 / var63;
      float var38 = var11.y;
      float var65 = var11.w;
      float var13 = var38 / var65;
      float var41 = var11.z;
      float var67 = var11.w;
      float var14 = var41 / var67;
      if (var14 < -1.0F) {
         return null;
      }

      if (var14 > 1.0F) {
         return null;
      }

      int var15 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      int var16 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      double var80 = var12 * 0.5 + 0.5;
      double var102 = var15;
      double var82 = var80 * var102;
      double var118 = var13 * 0.5;
      double var106 = 0.5 - var118;
      double var121 = var16;
      double var108 = var106 * var121;
      double var124 = var14;
      return new Vec3d(var82, var108, var124);
   }
}
