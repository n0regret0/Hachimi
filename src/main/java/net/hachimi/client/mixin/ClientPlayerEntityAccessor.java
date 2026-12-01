package net.hachimi.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerEntity.class)
public interface ClientPlayerEntityAccessor {
   @Accessor("lastX")
   double getLastX();

   @Accessor("lastX")
   void setLastX(double var1);

   @Accessor("lastBaseY")
   double getLastBaseY();

   @Accessor("lastBaseY")
   void setLastBaseY(double var1);

   @Accessor("lastZ")
   double getLastZ();

   @Accessor("lastZ")
   void setLastZ(double var1);

   @Accessor("ticksSinceLastPositionPacketSent")
   void hookSetTicksSinceLastPositionPacketSent(int var1);
}
