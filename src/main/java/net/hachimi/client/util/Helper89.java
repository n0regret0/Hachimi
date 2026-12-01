package net.hachimi.client.util;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LimbAnimator;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;

public class Helper89 extends OtherClientPlayerEntity implements Interface30 {
   public static final AtomicInteger ATOMICINTEGER;
   private final PlayerEntity playerEntity;

   public Helper89(PlayerEntity var1, String var2) {
      super(MinecraftClient.getInstance().world, new GameProfile(UUID.fromString("8667ba71-b85a-4004-af54-457a9734eed7"), var2));
      this.playerEntity = var1;
      this.copyPositionAndRotation(var1);
      float var43 = this.getYaw();
      this.prevYaw = var43;
      float var45 = this.getPitch();
      this.prevPitch = var45;
      float var47 = var1.headYaw;
      this.headYaw = var47;
      float var49 = this.headYaw;
      this.prevHeadYaw = var49;
      float var51 = var1.bodyYaw;
      this.bodyYaw = var51;
      float var53 = this.bodyYaw;
      this.prevBodyYaw = var53;
      LimbAnimator var19 = this.limbAnimator;
      float var56 = var1.limbAnimator.getPos();
      var19.pos = var56;
      LimbAnimator var21 = this.limbAnimator;
      float var59 = var1.limbAnimator.getSpeed();
      var21.setSpeed(var59);
      DataTracker var23 = var1.getDataTracker();
      TrackedData<Byte> var60 = PlayerEntity.PLAYER_MODEL_PARTS;
      Byte var9 = var23.get(var60);
      DataTracker var27 = this.dataTracker;
      TrackedData var61 = PlayerEntity.PLAYER_MODEL_PARTS;
      Byte var79 = var9;
      var27.set(var61, var79);
      AttributeContainer var29 = this.getAttributes();
      AttributeContainer var63 = var1.getAttributes();
      var29.setFrom(var63);
      boolean var65 = var1.isSneaking();
      this.setSneaking(var65);
      boolean var67 = var1.isSwimming();
      this.setSwimming(var67);
      EntityPose var69 = var1.getPose();
      this.setPose(var69);
      float var71 = var1.getHealth();
      this.setHealth(var71);
      float var73 = var1.getAbsorptionAmount();
      this.setAbsorptionAmount(var73);
      PlayerInventory var36 = this.getInventory();
      PlayerInventory var75 = var1.getInventory();
      var36.clone(var75);
      int var77 = ATOMICINTEGER.incrementAndGet();
      this.setId(var77);
      this.age = 100;
   }

   public Helper89(PlayerEntity var1) {
      this(var1, var1.getName().getString());
   }

   public void execute51() {
      if (MINECRAFTCLIENT.world != null) {
         this.unsetRemoved();
         MINECRAFTCLIENT.world.addEntity(this);
      }
   }

   public void execute52() {
      if (MINECRAFTCLIENT.world != null) {
         ClientWorld var6 = MINECRAFTCLIENT.world;
         int var8 = this.getId();
         RemovalReason var3 = RemovalReason.DISCARDED;
         var6.removeEntity(var8, var3);
         RemovalReason var9 = RemovalReason.DISCARDED;
         this.setRemoved(var9);
      }
   }

   @Override
   public boolean isDead() {
      return false;
   }

   public PlayerEntity getPlayerEntity580() {
      return this.playerEntity;
   }

   static {
      AtomicInteger var0 = new AtomicInteger(1000000);
      ATOMICINTEGER = var0;
   }
}
