package net.hachimi.client.api;

import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.minecraft.entity.Entity;

@Interface24
public interface EntityInterface {
   Entity getEntity();

   int getEntityId();

   INTERACTATTACKEnum getType();

   boolean isHandled();

   void setHandled(boolean var1);

   default boolean isAttack() {
      return this.getType() == INTERACTATTACKEnum.ATTACK;
   }
}
