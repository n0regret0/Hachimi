package net.hachimi.client.api.model;

import net.minecraft.block.Block;

public record Data7(Block block, int intVal) {
   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof Data7) {
         Block var10 = ((Data7)var1).block();
         Block var12 = this.block;
         boolean var11;
         if (var10 == var12) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return java.util.Objects.hashCode(this.block);
   }
}
