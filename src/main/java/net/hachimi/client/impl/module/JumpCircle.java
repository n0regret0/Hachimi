package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.model.Data28;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.Helper116;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class JumpCircle extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Float> config6;
   Config<Float> config7;
   Config<Color> config8;
   Config<Boolean> config9;
   Config<Float> config10;
   Config<Float> config11;
   private final List<PlayerEntity> list;
   private final List<Data28> list12;
   private static final int INTVAL = 32;
   private static final float FLOATVAL = 0.8F;

   public JumpCircle() {
      super("JumpCircle", "Leaves a ring wherever a player jumped from", COMBATMISCEnum.RENDER);
      Boolean var93 = true;
      BooleanConfig var42 = new BooleanConfig("OnlySelf", "Only shows a ring for your own jumps, not other players'", var93);
      Config var23 = this.register(var42);
      this.config1 = var23;
      Boolean var97 = true;
      BooleanConfig var43 = new BooleanConfig("EaseOut", "Eases the ring's growth instead of expanding at a constant rate", var97);
      Config var25 = this.register(var43);
      this.config2 = var25;
      Float var101 = 0.5F;
      Float var124 = 2.0F;
      Float var137 = 5.0F;
      NumberConfig var44 = new NumberConfig<>("RotateSpeed", "How fast the ring rotates", var101, var124, var137);
      Config var27 = this.register(var44);
      this.config6 = var27;
      Float var105 = 0.5F;
      Float var127 = 1.0F;
      Float var139 = 5.0F;
      NumberConfig var45 = new NumberConfig<>("CircleScale", "Size of the ring", var105, var127, var139);
      Config var29 = this.register(var45);
      this.config7 = var29;
      Color var108 = new Color(13143039, true);
      ColorConfig var46 = new ColorConfig("CircleColor", "Color of the ring", var108, true, false);
      Config var31 = this.register(var46);
      this.config8 = var31;
      Boolean var112 = false;
      BooleanConfig var47 = new BooleanConfig("Bounce", "Adds a bounce effect to the ring", var112);
      Config var33 = this.register(var47);
      this.config9 = var33;
      Float var116 = 0.1F;
      Float var133 = 0.2F;
      Float var143 = 1.0F;
      NumberConfig var48 = new NumberConfig<>("BounceHeight", "Height of the bounce", var116, var133, var143, () -> this.config9.getValue());
      Config var35 = this.register(var48);
      this.config10 = var35;
      Float var120 = 0.1F;
      Float var136 = 1.0F;
      Float var145 = 5.0F;
      NumberConfig var49 = new NumberConfig<>("BounceSpeed", "Speed of the bounce animation", var120, var136, var145, () -> this.config9.getValue());
      Config var37 = this.register(var49);
      this.config11 = var37;
      ArrayList var38 = new ArrayList();
      this.list = var38;
      ArrayList var39 = new ArrayList();
      this.list12 = var39;
   }

   @Override
   protected void onDisable() {
      this.list.clear();
      this.list12.clear();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var12 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var12 == var3) {
         if (MINECRAFTCLIENT.world != null) {
            if (MINECRAFTCLIENT.player != null) {
               for (PlayerEntity var9 : MINECRAFTCLIENT.world.getPlayers()) {
                  List var38 = this.list;
                  PlayerEntity var56 = var9;
                  if (!var38.contains(var56) && var9.isOnGround()) {
                     PlayerEntity var42 = var9;
                     ClientPlayerEntity var58 = MINECRAFTCLIENT.player;
                     if (var42 != var58) {
                        if (!this.config1.getValue()) {
                           JumpCircle var48 = this;
                           List var49 = var48.list;
                           PlayerEntity var59 = var9;
                           boolean var50 = var49.add(var59);
                        }
                     } else {
                        JumpCircle var62 = this;
                        List var63 = var62.list;
                        PlayerEntity var65 = var9;
                        boolean var64 = var63.add(var65);
                     }
                  }
               }

               long var60 = System.currentTimeMillis();
               List<PlayerEntity> var26 = this.list;
               long var4 = var60;
               boolean var27 = var26.removeIf(var3x -> {
                  if (var3x.isOnGround()) {
                     return false;
                  }

                  List var13 = this.list12;
                  double var19 = var3x.getX();
                  double var25 = Math.floor(var3x.getY()) + 0.001;
                  double var28 = var3x.getZ();
                  Vec3d var6x = new Vec3d(var19, var25, var28);
                  Data28 var5 = new Data28(var6x, var4);
                  boolean var14 = var13.add(var5);
                  return true;
               });
               long var10 = this.method808();
               List<Data28> var32 = this.list12;
               long var53 = var60;
               long var6 = var10;
               boolean var33 = var32.removeIf(var4x -> {
                  long var12x = var4x.longVal();
                  boolean var11;
                  if (var53 - var12x > var6) {
                     var11 = true;
                  } else {
                     var11 = false;
                  }

                  return var11;
               });
            }
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (!this.list12.isEmpty()) {
         MatrixStack var11 = var1.getMatrixStack135();
         Vec3d var12 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
         long var13 = System.currentTimeMillis();
         long var15 = this.method808();
         RenderSystem.enableBlend();
         RenderSystem.defaultBlendFunc();
         RenderSystem.disableDepthTest();
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);

         for (Data28 var18 : this.list12) {
            long var61 = var13;
            long var204 = var18.longVal();
            long var19 = var61 - var204;
            float var67 = (float)var19;
            float var162 = (float)var15;
            float var21 = MathHelper.clamp(var67 / var162, 0.0F, 1.0F);
            float var159;
            if (this.config2.getValue()) {
               LINEARSINEINEnum var75 = LINEARSINEINEnum.SMOOTH_STEP;
               double var234 = var21 * 2.5;
               double var166 = Math.min(1.0, var234);
               var159 = (float)var75.ease(var166);
            } else {
               float var202 = var21 * 1.5F;
               var159 = Math.min(1.0F, var202);
            }

            float var22 = var159;
            float var168 = var21;
            float var23 = 1.0F - var168;
            float var80 = var22;
            float var173 = this.config7.getValue();
            float var24 = var80 * var173;
            float var25 = var24 * 0.8F;
            float var26 = 0.0F;
            if (this.config9.getValue()) {
               float var92 = (float)var19;
               float var179 = this.config11.getValue();
               double var100 = Math.sin(var92 * var179 / 1000.0F * 3.141592653589793);
               double var214 = this.config10.getValue().floatValue();
               double var102 = var100 * var214;
               float var6 = var21;
               float var237 = 1.0F - var6;
               double var218 = Math.max(0.0F, var237);
               var26 = (float)(var102 * var218);
            }

            float var109 = (float)var19;
            float var185 = this.config6.getValue();
            float var278 = var109 * var185 * 0.1F;
            var11.push();
            MatrixStack var113 = var11;
            double var189 = var18.vec3d().x;
            double var239 = var12.x;
            double var191 = var189 - var239;
            double var243 = var18.vec3d().y;
            double var258 = var12.y;
            double var245 = var243 - var258;
            double var261 = var26;
            double var247 = var245 + var261;
            double var265 = var18.vec3d().z;
            double var276 = var12.z;
            double var267 = var265 - var276;
            var113.translate(var191, var247, var267);
            MatrixStack var114 = var11;
            RotationAxis var193 = RotationAxis.POSITIVE_Y;
            float var220 = var278;
            Quaternionf var194 = var193.rotationDegrees(var220);
            var114.multiply(var194);
            Matrix4f var28 = var11.peek().getPositionMatrix();
            Tessellator var118 = Tessellator.getInstance();
            DrawMode var195 = DrawMode.TRIANGLE_STRIP;
            VertexFormat var221 = VertexFormats.POSITION_COLOR;
            BufferBuilder var29 = var118.begin(var195, var221);
            Color var30 = this.config8.getValue();
            int var125 = var30.getRGB();
            float var196 = var23;
            int var31 = Helper116.method1983(var125, var196);
            int var32 = Helper116.method1983(var30.getRGB(), 0.0F);

            for (int var33 = 0; var33 <= 32; var33++) {
               double var34 = var33 * 3.141592653589793 * 2.0 / 32.0;
               float var36 = (float)Math.cos(var34);
               float var37 = (float)Math.sin(var34);
               BufferBuilder var199 = var29;
               Matrix4f var228 = var28;
               float var249 = var36;
               float var253 = var24;
               float var250 = var249 * var253;
               float var269 = var37;
               float var9 = var24;
               float var270 = var269 * var9;
               int var273 = var32;
               this.method1660(var199, var228, var250, 0.0F, var270, var273);
               BufferBuilder var200 = var29;
               Matrix4f var229 = var28;
               float var251 = var36;
               float var255 = var25;
               float var252 = var251 * var255;
               float var271 = var37;
               float var274 = var25;
               float var272 = var271 * var274;
               int var275 = var31;
               this.method1660(var200, var229, var252, 0.0F, var272, var275);
            }

            BuiltBuffer var279 = var29.endNullable();
            if (var279 != null) {
               BufferRenderer.drawWithGlobalProgram(var279);
            }

            var11.pop();
         }

         RenderSystem.enableDepthTest();
         RenderSystem.disableBlend();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void method1660(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
      int var12 = var6 >> 24 & 0xFF;
      int var13 = var6 >> 16 & 0xFF;
      int var14 = var6 >> 8 & 0xFF;
      int var15 = var6 & 0xFF;
      VertexConsumer var27 = var1.vertex(var2, var3, var4, var5);
      int var36 = var13;
      int var37 = var14;
      int var38 = var15;
      int var39 = var12;
      VertexConsumer var28 = var27.color(var36, var37, var38, var39);
   }

   private long method808() {
      long var6;
      if (this.config2.getValue()) {
         var6 = 5000L;
      } else {
         var6 = 6000L;
      }

      return var6;
   }
}
