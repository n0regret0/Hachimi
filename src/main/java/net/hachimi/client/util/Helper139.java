package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;

public class Helper139 implements Interface30 {
   public static int method76() {
      RegistryKey var2 = MINECRAFTCLIENT.world.getRegistryKey();
      RegistryKey var5 = var2;
      RegistryKey var1 = World.OVERWORLD;
      if (var5 == var1) {
         return 1;
      }

      RegistryKey var7 = var2;
      RegistryKey var12 = World.NETHER;
      if (var7 == var12) {
         return 0;
      }

      RegistryKey var9 = var2;
      RegistryKey var13 = World.END;
      return var9 == var13 ? -1 : 1;
   }
}
