package net.hachimi.client.mixin;

import io.netty.buffer.Unpooled;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerInteractEntityC2SPacket.class)
public abstract class PlayerInteractEntityC2SPacketMixin implements EntityInterface, Interface30 {
   @Shadow
   @Final
   private int entityId;
   @Unique
   private boolean hachimi$handled;

   @Override
   public boolean isHandled() {
      return this.hachimi$handled;
   }

   @Override
   public void setHandled(boolean var1) {
      this.hachimi$handled = var1;
   }

   @Shadow
   public abstract void write(PacketByteBuf var1);

   @Override
   public Entity getEntity() {
      return MINECRAFTCLIENT.world == null ? null : MINECRAFTCLIENT.world.getEntityById(this.entityId);
   }

   @Override
   public int getEntityId() {
      return this.entityId;
   }

   @Override
   public INTERACTATTACKEnum getType() {
      PacketByteBuf var1 = new PacketByteBuf(Unpooled.buffer());
      this.write(var1);
      var1.readVarInt();
      return var1.readEnumConstant(INTERACTATTACKEnum.class);
   }
}
