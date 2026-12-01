package net.hachimi.client.mixin;

import net.hachimi.client.api.PlayerVelocityXInterface;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ExplosionS2CPacket.class)
public interface ExplosionS2CPacketAccessor extends PlayerVelocityXInterface {
   @Accessor("playerVelocityX")
   @Override
   float getPlayerVelocityX();

   @Accessor("playerVelocityY")
   @Override
   float getPlayerVelocityY();

   @Accessor("playerVelocityZ")
   @Override
   float getPlayerVelocityZ();

   @Accessor("playerVelocityX")
   @Mutable
   @Override
   void setPlayerVelocityX(float var1);

   @Accessor("playerVelocityY")
   @Mutable
   @Override
   void setPlayerVelocityY(float var1);

   @Accessor("playerVelocityZ")
   @Mutable
   @Override
   void setPlayerVelocityZ(float var1);
}
