package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.CameraUpdateRotationEvent;
import net.hachimi.client.impl.event.GameOptionsSetPerspectiveEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.MouseOnUpdateEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;

public class FreeLook extends Toggle {
   private float floatVal;
   private float floatVal1;
   private Perspective perspective;

   public FreeLook() {
      super("FreeLook", "Allows you to freely move the camera in third person", COMBATMISCEnum.PLAYER);
   }

   @Override
   public void execute54() {
      Perspective var4 = MINECRAFTCLIENT.options.getPerspective();
      this.perspective = var4;
   }

   @Override
   public void onDisable() {
      if (this.perspective != null) {
         GameOptions var5 = MINECRAFTCLIENT.options;
         Perspective var6 = this.perspective;
         var5.setPerspective(var6);
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (this.perspective != null) {
         Perspective var6 = this.perspective;
         Perspective var3 = Perspective.THIRD_PERSON_BACK;
         if (var6 != var3) {
            GameOptions var8 = MINECRAFTCLIENT.options;
            Perspective var9 = Perspective.THIRD_PERSON_BACK;
            var8.setPerspective(var9);
         }
      }
   }

   @EventListener
   public void onGameOptionsSetPerspectiveEvent(GameOptionsSetPerspectiveEvent var1) {
      Perspective var5 = MINECRAFTCLIENT.options.getPerspective();
      Perspective var10 = var1.getPerspective419();
      if (var5 != var10) {
         Perspective var7 = var1.getPerspective419();
         Perspective var11 = Perspective.FIRST_PERSON;
         if (var7 != var11) {
            float var14 = MINECRAFTCLIENT.player.getYaw();
            this.floatVal = var14;
            float var17 = MINECRAFTCLIENT.player.getPitch();
            this.floatVal1 = var17;
         }
      }
   }

   @EventListener
   public void onCameraUpdateRotationEvent(CameraUpdateRotationEvent var1) {
      Perspective var5 = MINECRAFTCLIENT.options.getPerspective();
      Perspective var3 = Perspective.FIRST_PERSON;
      if (var5 != var3) {
         float var9 = this.floatVal;
         var1.setValue358(var9);
         float var11 = this.floatVal1;
         var1.setValue364(var11);
      }
   }

   @EventListener
   public void onMouseOnUpdateEvent(MouseOnUpdateEvent var1) {
      Perspective var6 = MINECRAFTCLIENT.options.getPerspective();
      Perspective var3 = Perspective.FIRST_PERSON;
      if (var6 != var3) {
         var1.cancel();
         double var10 = var1.method138();
         double var12 = var1.method139();
         this.method642(var10, var12);
      }
   }

   private void method642(double var1, double var3) {
      float var10 = (float)var3 * 0.15F;
      float var11 = (float)var1 * 0.15F;
      float var22 = this.floatVal1;
      float var8 = var10;
      float var23 = var22 + var8;
      this.floatVal1 = var23;
      float var24 = this.floatVal;
      float var29 = var11;
      float var25 = var24 + var29;
      this.floatVal = var25;
      float var28 = MathHelper.clamp(this.floatVal1, -90.0F, 90.0F);
      this.floatVal1 = var28;
   }
}
