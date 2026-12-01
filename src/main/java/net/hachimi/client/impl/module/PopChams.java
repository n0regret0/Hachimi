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
import net.minecraft.entity.player.PlayerEntity;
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

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onDisable() {
      List var4 = this.list;
      List var2 = var4;
      synchronized (var4){} // $VF: monitorenter 

      try {
         this.list.clear();
         // $VF: monitorexit
      } catch (Throwable var5) {
         // $VF: monitorexit
         throw var5;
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
      if (!(entity instanceof PlayerEntity playerEntity)) {
         return;
      }
      if (this.config6.getValue() && entity == MINECRAFTCLIENT.player) {
         return;
      }
      synchronized (this.list) {
         if (this.config1.getValue()) {
            this.list.removeIf(helper79 -> helper79.uUID.equals(entity.getUuid()));
         }
         this.list.add(new Helper79((AbstractClientPlayerEntity) playerEntity));
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @EventListener(priority = -2)
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.world != null) {
         long var7 = System.currentTimeMillis();
         int var9 = this.config15.getValue();
         List<Helper79> var21 = this.list;
         List<Helper79> var10 = var21;
         synchronized (var21){} // $VF: monitorenter 

         try {
            List<Helper79> var23 = this.list;
            int var3 = var9;
            long var4 = var7;
            boolean var24 = var23.removeIf(var5 -> {
               float var122;
               if (var3 > 0) {
                  long var221 = var5.longVal;
                  float var177 = (float)(var4 - var221);
                  float var209 = var3;
                  float var178 = var177 / var209;
                  var122 = Math.min(1.0F, var178);
               } else {
                  var122 = 1.0F;
               }

               float var18 = var122;
               LINEARSINEINEnum var32 = this.config14.getValue();
               double var123 = var18;
               float var19 = (float)var32.ease(var123);
               if (var19 >= 1.0F) {
                  return true;
               }

               Color var254;
               Color var255;
               if (this.config2.getValue()) {
                  Color var46 = this.config8.getValue();
                  float var131 = this.config8.getValue().getAlpha();
                  float var9x = var19;
                  float var179 = 1.0F - var9x;
                  int var133 = (int)(var131 * var179);
                  var254 = method1568(var46, var133);
                  Color var51 = this.config9.getValue();
                  float var139 = this.config9.getValue().getAlpha();
                  float var210 = var19;
                  float var181 = 1.0F - var210;
                  int var141 = (int)(var139 * var181);
                  var255 = method1568(var51, var141);
               } else {
                  var254 = this.config8.getValue();
                  var255 = this.config9.getValue();
               }

               float var57 = this.config10.getValue();
               float var146 = this.config11.getValue();
               float var186 = this.config10.getValue();
               float var147 = var146 - var186;
               float var187 = var19;
               float var148 = var147 * var187;
               float var20 = var57 + var148;
               float var63 = this.config12.getValue();
               float var149 = var19;
               float var21x = var63 * var149;
               float var66 = var5.floatVal;
               float var154 = this.config13.getValue();
               float var188 = var19;
               float var155 = var154 * var188;
               float var22 = var66 + var155;
               Helper17 var69 = var5.helper17;
               boolean var160 = this.config17.getValue();
               var69.sneaking = var160;
               if (this.config16.getValue()) {
                  var5.helper17.handSwingProgress = 0.0F;
               }

               var1.getMatrixStack135().push();
               double var81 = var1.method137();
               double var191 = var5.abstractClientPlayerEnti.lastRenderX;
               double var224 = var5.abstractClientPlayerEnti.getX();
               double var23x = MathHelper.lerp(var81, var191, var224);
               double var87 = var1.method137();
               double var195 = var5.abstractClientPlayerEnti.lastRenderY;
               double var228 = var5.abstractClientPlayerEnti.getY();
               double var89 = MathHelper.lerp(var87, var195, var228);
               double var198 = var21x;
               double var25x = var89 + var198;
               double var95 = var1.method137();
               double var202 = var5.abstractClientPlayerEnti.lastRenderZ;
               double var232 = var5.abstractClientPlayerEnti.getZ();
               double var27 = MathHelper.lerp(var95, var202, var232);
               MatrixStack var100 = var1.getMatrixStack135();
               double var162 = var23x;
               double var211 = var25x;
               double var11 = var27;
               var100.translate(var162, var211, var11);
               MatrixStack var102 = var1.getMatrixStack135();
               float var164 = var20;
               float var204 = var20;
               float var213 = var20;
               var102.scale(var164, var204, var213);
               MatrixStack var104 = var1.getMatrixStack135();
               RotationAxis var165 = RotationAxis.POSITIVE_Y;
               float var205 = var22;
               Quaternionf var166 = var165.rotationDegrees(var205);
               var104.multiply(var166);
               MatrixStack var106 = var1.getMatrixStack135();
               double var169 = -var23x;
               double var216 = -var25x;
               double var238 = -var27;
               var106.translate(var169, var216, var238);
               MatrixStack var108 = var1.getMatrixStack135();
               AbstractClientPlayerEntity var172 = var5.abstractClientPlayerEnti;
               Helper17 var207 = var5.helper17;
               float var219 = var1.method137();
               int var235 = var254.getRGB();
               int var241 = var255.getRGB();
               boolean var245 = this.config7.getValue().isFlag1642();
               boolean var249 = this.config7.getValue().isFlag1641();
               boolean var253 = this.config18.getValue();
               Helper14.method206(var108, var172, var207, var219, var235, var241, 1.5F, var245, var249, var253, false);
               var1.getMatrixStack135().pop();
               return false;
            });
            // $VF: monitorexit
         } catch (Throwable var25) {
            // $VF: monitorexit
            throw var25;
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
