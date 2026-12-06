package net.hachimi.client.api.model;

import net.minecraft.block.Block;

public record Data8(Block block, int intVal) {
   @Override
   public boolean equals(Object var1) {
      boolean var10;
      if (var1 instanceof Data8) {
         Block var9 = ((Data8)var1).block();
         Block var11 = this.block;
         if (var9 == var11) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   @Override
   public int hashCode() {
      return java.util.Objects.hashCode(this.block);
   }
}
