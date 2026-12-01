package net.hachimi.client.api.enums;

import java.util.Comparator;
import net.minecraft.entity.Entity;

public enum LowestDistanceHighestDistanceEnum3 implements Comparator<Entity> {
   LowestDistance(LowestDistanceHighestDistanceEnum2.LowestDistance),
   HighestDistance(LowestDistanceHighestDistanceEnum2.HighestDistance),
   LowestHealth(LowestDistanceHighestDistanceEnum2.LowestHealth),
   HighestHealth(LowestDistanceHighestDistanceEnum2.HighestHealth),
   ClosestAngle(LowestDistanceHighestDistanceEnum2.ClosestAngle);

   private final LowestDistanceHighestDistanceEnum2 lowestDistanceHighestDis;

   LowestDistanceHighestDistanceEnum3(LowestDistanceHighestDistanceEnum2 var3) {
      this.lowestDistanceHighestDis = var3;
   }

   public int compare(Entity var1, Entity var2) {
      return this.lowestDistanceHighestDis.compare(var1, var2);
   }
}
