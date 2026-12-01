package net.hachimi.client.util;

import java.util.UUID;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public class Helper79 {
   public final UUID uUID;
   public final AbstractClientPlayerEntity abstractClientPlayerEnti;
   public final Helper17<AbstractClientPlayerEntity> helper17;
   public final long longVal;
   public final float floatVal;

   public Helper79(AbstractClientPlayerEntity var1) {
      UUID var13 = var1.getUuid();
      this.uUID = var13;
      this.abstractClientPlayerEnti = var1;
      float var21 = Interface30.MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      Helper17 var15 = new Helper17<>(var1, false, var21);
      this.helper17 = var15;
      long var16 = System.currentTimeMillis();
      this.longVal = var16;
      float var19 = var1.getYaw();
      this.floatVal = var19;
   }
}
