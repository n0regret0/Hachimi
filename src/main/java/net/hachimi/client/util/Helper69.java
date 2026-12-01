package net.hachimi.client.util;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;

public class Helper69 extends Helper89 {
   private final Helper17<AbstractClientPlayerEntity> helper17;

   public Helper69(PlayerEntity var1, float var2) {
      super(var1);
      AbstractClientPlayerEntity var19 = (AbstractClientPlayerEntity)var1;
      Helper17 var12 = new Helper17<>(var19, false, var2);
      this.helper17 = var12;
      float var14 = var1.leaningPitch;
      this.leaningPitch = var14;
      float var16 = var1.leaningPitch;
      this.lastLeaningPitch = var16;
      EntityPose var18 = var1.getPose();
      this.setPose(var18);
   }

   public Helper17<AbstractClientPlayerEntity> getHelper171640() {
      return this.helper17;
   }
}
