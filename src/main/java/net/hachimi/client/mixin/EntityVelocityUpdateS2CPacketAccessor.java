package net.hachimi.client.mixin;

import net.hachimi.client.api.VelocityXInterface;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EntityVelocityUpdateS2CPacket.class)
public interface EntityVelocityUpdateS2CPacketAccessor extends VelocityXInterface {
   @Accessor("velocityX")
   @Override
   int getVelocityX();

   @Accessor("velocityY")
   @Override
   int getVelocityY();

   @Accessor("velocityZ")
   @Override
   int getVelocityZ();

   @Accessor("velocityX")
   @Mutable
   @Override
   void setVelocityX(int var1);

   @Accessor("velocityY")
   @Mutable
   @Override
   void setVelocityY(int var1);

   @Accessor("velocityZ")
   @Mutable
   @Override
   void setVelocityZ(int var1);
}
