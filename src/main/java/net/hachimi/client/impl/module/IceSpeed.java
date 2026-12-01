package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.mixin.AbstractBlockAccessor;
import net.minecraft.block.Blocks;

public class IceSpeed extends Toggle {
   public IceSpeed() {
      super("IceSpeed", "Modifies the walking speed on ice", COMBATMISCEnum.MOVEMENT);
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.world != null) {
         ((AbstractBlockAccessor)(Object)Blocks.ICE).setSlipperiness(0.4F);
         ((AbstractBlockAccessor)(Object)Blocks.PACKED_ICE).setSlipperiness(0.4F);
         ((AbstractBlockAccessor)(Object)Blocks.BLUE_ICE).setSlipperiness(0.4F);
         ((AbstractBlockAccessor)(Object)Blocks.FROSTED_ICE).setSlipperiness(0.4F);
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.world != null) {
         ((AbstractBlockAccessor)(Object)Blocks.ICE).setSlipperiness(0.98F);
         ((AbstractBlockAccessor)(Object)Blocks.PACKED_ICE).setSlipperiness(0.98F);
         ((AbstractBlockAccessor)(Object)Blocks.BLUE_ICE).setSlipperiness(0.98F);
         ((AbstractBlockAccessor)(Object)Blocks.FROSTED_ICE).setSlipperiness(0.98F);
      }
   }
}
