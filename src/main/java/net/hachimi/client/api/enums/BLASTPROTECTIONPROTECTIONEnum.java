package net.hachimi.client.api.enums;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.registry.RegistryKey;

public enum BLASTPROTECTIONPROTECTIONEnum {
   BLAST_PROTECTION(Enchantments.BLAST_PROTECTION),
   PROTECTION(Enchantments.PROTECTION),
   PROJECTILE_PROTECTION(Enchantments.PROJECTILE_PROTECTION);

   private final RegistryKey<Enchantment> registryKey;

   BLASTPROTECTIONPROTECTIONEnum(RegistryKey<Enchantment> var3) {
      this.registryKey = var3;
   }

   public RegistryKey<Enchantment> getRegistryKey1475() {
      return this.registryKey;
   }
}
