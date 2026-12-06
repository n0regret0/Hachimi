package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BothSidesEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper14;
import net.hachimi.client.util.Helper17;
import net.hachimi.client.util.Helper79;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

public class PopChams extends Toggle {
   private static PopChams popChamsModule;
   public final Config<Boolean> config1;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Config<BothSidesEnum> config7;
   public final Config<Color> config8;
   public final Config<Color> config9;
   public final Config<Float> config10;
   public final Config<Float> config11;
   public final Config<Float> config12;
   public final Config<Float> config13;
   public final Config<LINEARSINEINEnum> config14;
   public final Config<Integer> config15;
   public final Config<Boolean> config16;
   public final Config<Boolean> config17;
   public final Config<Boolean> config18;
   private final List<Helper79> list;

   public static PopChams getPopChamsModule1728() {
      return popChamsModule;
   }

   public PopChams() {
      super("PopChams", "Renders a ghost where players pop their totem", COMBATMISCEnum.RENDER);
      Boolean var157 = false;
      BooleanConfig var64 = new BooleanConfig("OnlyOne", "Only allow one ghost per player", var157);
      Config var32 = this.register(var64);
      this.config1 = var32;
      Boolean var161 = true;
      BooleanConfig var65 = new BooleanConfig("FadeOut", "Fades out the color", var161);
      Config var34 = this.register(var65);
      this.config2 = var34;
      Boolean var165 = true;
      BooleanConfig var66 = new BooleanConfig("IgnoreSelf", "Ignore your own pops", var165);
      Config var36 = this.register(var66);
      this.config6 = var36;
      BothSidesEnum var168 = BothSidesEnum.Both;
      BothSidesEnum[] var213 = BothSidesEnum.values();
      EnumConfig var67 = new EnumConfig<>("Shape", "How the shapes are rendered", var168, var213);
      Config var38 = this.register(var67);
      this.config7 = var38;
      Color var171 = new Color(255, 255, 255, 25);
      ColorConfig var68 = new ColorConfig("Side", "The side color", var171, true, true);
      Config var40 = this.register(var68);
      this.config8 = var40;
      Color var174 = new Color(255, 255, 255, 127);
      ColorConfig var69 = new ColorConfig("Line", "The line color", var174, true, true);
      Config var42 = this.register(var69);
      this.config9 = var42;
      Float var178 = 0.0F;
      Float var220 = 1.0F;
      Float var242 = 3.0F;
      NumberConfig var70 = new NumberConfig<>("Scale", "Model scale", var178, var220, var242);
      Config var44 = this.register(var70);
      this.config10 = var44;
      Float var182 = 0.0F;
      Float var223 = 1.0F;
      Float var244 = 3.0F;
      NumberConfig var71 = new NumberConfig<>("ScaleTo", "Scale animation target", var182, var223, var244);
      Config var46 = this.register(var71);
      this.config11 = var46;
      Float var186 = -5.0F;
      Float var226 = 0.5F;
      Float var246 = 5.0F;
      NumberConfig var72 = new NumberConfig<>("Yadd", "Y position animation offset", var186, var226, var246);
      Config var48 = this.register(var72);
      this.config12 = var48;
      Float var190 = 0.0F;
      Float var229 = 0.0F;
      Float var248 = 720.0F;
      NumberConfig var73 = new NumberConfig<>("Spin", "Add yaw per animation step", var190, var229, var248);
      Config var50 = this.register(var73);
      this.config13 = var50;
      LINEARSINEINEnum var193 = LINEARSINEINEnum.LINEAR;
      LINEARSINEINEnum[] var231 = LINEARSINEINEnum.values();
      EnumConfig var74 = new EnumConfig<>("Easing", "Animation easing function", var193, var231);
      Config var52 = this.register(var74);
      this.config14 = var52;
      Integer var197 = 0;
      Integer var234 = 1000;
      Integer var250 = 2000;
      NumberConfig var75 = new NumberConfig<>("AnimationTime", "Animation duration (ms)", var197, var234, var250);
      Config var54 = this.register(var75);
      this.config15 = var54;
      Boolean var201 = false;
      BooleanConfig var76 = new BooleanConfig("NoSwing", "Ghost will never swing", var201);
      Config var56 = this.register(var76);
      this.config16 = var56;
      Boolean var205 = false;
      BooleanConfig var77 = new BooleanConfig("Sneaking", "Ghost will be sneaking", var205);
      Config var58 = this.register(var77);
      this.config17 = var58;
      Boolean var209 = false;
      BooleanConfig var78 = new BooleanConfig("Shine", "Enable model shine", var209);
      Config var60 = this.register(var78);
      this.config18 = var60;
      ArrayList var61 = new ArrayList();
      this.list = var61;
      popChamsModule = this;
   }

   @Override
   public void onDisable() {
      synchronized (this.list) {
         this.list.clear();
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Packet<?> packet = var1.getPacket417();
      if (!(packet instanceof EntityStatusS2CPacket entityStatusS2CPacket)) {
         return;
      }
      if (entityStatusS2CPacket.getStatus() != 35) {
         return;
      }
      if (MINECRAFTCLIENT.world == null) {
         return;
      }
      Entity entity = entityStatusS2CPacket.getEntity(MINECRAFTCLIENT.world);
      if (!(entity instanceof AbstractClientPlayerEntity playerEntity)) {
         return;
      }
      if (this.config6.getValue() && entity == MINECRAFTCLIENT.player) {
         return;
      }
      synchronized (this.list) {
         if (this.config1.getValue()) {
            this.list.removeIf(helper79 -> helper79.uUID.equals(entity.getUuid()));
         }
         this.list.add(new Helper79(playerEntity));
      }
   }

   @EventListener(priority = -2)
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.world != null) {
         long var7 = System.currentTimeMillis();
         int var9 = this.config15.getValue();
         synchronized (this.list) {
            this.list.removeIf(var5 -> {
               float var18;
               if (var9 > 0) {
                  var18 = Math.min(1.0F, (float)(var7 - var5.longVal) / (float)var9);
               } else {
                  var18 = 1.0F;
               }

               LINEARSINEINEnum var32 = this.config14.getValue();
               float var19 = (float)var32.ease(var18);
               if (var19 >= 1.0F) {
                  return true;
               }

               Color var254;
               Color var255;
               if (this.config2.getValue()) {
                  Color var46 = this.config8.getValue();
                  int var133 = (int)(var46.getAlpha() * (1.0F - var19));
                  var254 = method1568(var46, var133);
                  Color var51 = this.config9.getValue();
                  int var141 = (int)(var51.getAlpha() * (1.0F - var19));
                  var255 = method1568(var51, var141);
               } else {
                  var254 = this.config8.getValue();
                  var255 = this.config9.getValue();
               }

               float var57 = this.config10.getValue();
               float var20 = var57 + (this.config11.getValue() - var57) * var19;
               float var21x = this.config12.getValue() * var19;
               float var22 = var5.floatVal + this.config13.getValue() * var19;
               var5.helper17.sneaking = this.config17.getValue();
               if (this.config16.getValue()) {
                  var5.helper17.handSwingProgress = 0.0F;
               }

               MatrixStack matrices = var1.getMatrixStack135();
               float tickDelta = var1.method137();
               matrices.push();
               double var23x = MathHelper.lerp(tickDelta, var5.abstractClientPlayerEnti.lastRenderX, var5.abstractClientPlayerEnti.getX());
               double var25x = MathHelper.lerp(tickDelta, var5.abstractClientPlayerEnti.lastRenderY, var5.abstractClientPlayerEnti.getY()) + var21x;
               double var27 = MathHelper.lerp(tickDelta, var5.abstractClientPlayerEnti.lastRenderZ, var5.abstractClientPlayerEnti.getZ());
               matrices.translate(var23x, var25x, var27);
               matrices.scale(var20, var20, var20);
               Quaternionf var166 = RotationAxis.POSITIVE_Y.rotationDegrees(var22);
               matrices.multiply(var166);
               matrices.translate(-var23x, -var25x, -var27);
               Helper14.method206(
                  matrices,
                  var5.abstractClientPlayerEnti,
                  var5.helper17,
                  tickDelta,
                  var254.getRGB(),
                  var255.getRGB(),
                  1.5F,
                  this.config7.getValue().isFlag1642(),
                  this.config7.getValue().isFlag1641(),
                  this.config18.getValue(),
                  false
               );
               matrices.pop();
               return false;
            });
         }
      }
   }

   private static Color method1568(Color var0, int var1) {
      int var9 = var0.getRed();
      int var10 = var0.getGreen();
      int var11 = var0.getBlue();
      int var13 = Math.min(255, var1);
      int var12 = Math.max(0, var13);
      return new Color(var9, var10, var11, var12);
   }
}
