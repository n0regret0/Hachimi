package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.util.Helper134;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.state.property.EnumProperty;

public class Chests extends InfoHud {
   public Chests() {
      super("Chests", "");
   }

   @Override
   public void execute59() {
      int var9 = 0;
      int var10 = 0;

      for (BlockEntity var12 : Helper134.getList522()) {
         if (var12 instanceof ChestBlockEntity) {
            BlockState var13 = var12.getCachedState();
            BlockState var28 = var13;
            EnumProperty var34 = ChestBlock.CHEST_TYPE;
            if (var28.contains(var34)) {
               BlockState var30 = var13;
               EnumProperty var35 = ChestBlock.CHEST_TYPE;
               Comparable var31 = var30.get(var35);
               ChestType var36 = ChestType.SINGLE;
               if (var31 == var36) {
                  var9++;
               } else {
                  var10++;
               }
            }
         }
      }

      Object[] var38 = new Object[1];
      int var6 = var9;
      int var41 = var10 / 2;
      Integer var40 = var6 + var41;
      var38[0] = var40;
      String var33 = String.format("Chests §f%d", var38);
      this.string14 = var33;
      super.execute59();
   }
}
