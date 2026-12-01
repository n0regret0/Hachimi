package net.hachimi.client.api;

import net.minecraft.entity.Entity;

@Interface24
public interface WasShotInterface {
   boolean wasShot();

   Entity getOwner();
}
