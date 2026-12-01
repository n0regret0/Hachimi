package net.hachimi.client.util;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;

public class Helper103 {
   public static RegistryEntry<Enchantment> method1934(RegistryKey<Enchantment> var0) {
      DynamicRegistryManager var6 = MinecraftClient.getInstance().world.getRegistryManager();
      RegistryKey var2 = RegistryKeys.ENCHANTMENT;
      Optional var8 = var6.getWrapperOrThrow(var2).getOptional(var0);
      Object var12 = null;
      return (RegistryEntry<Enchantment>)var8.orElse(var12);
   }

   public static int method1935(ItemStack var0, RegistryKey<Enchantment> var1) {
      ComponentMap var6 = var0.getComponents();
      ComponentType var3 = DataComponentTypes.ENCHANTMENTS;
      if (!var6.contains(var3)) {
         return 0;
      }

      ComponentMap var10 = var0.getComponents();
      ComponentType var35 = DataComponentTypes.ENCHANTMENTS;

      for (Entry var5 : var10.<ItemEnchantmentsComponent>get(var35).getEnchantmentEntries()) {
         if (((RegistryEntry)var5.getKey()).getKey().isPresent() && ((RegistryKey)((RegistryEntry)var5.getKey()).getKey().get()).equals(var1)) {
            return var5.getIntValue();
         }
      }

      return 0;
   }

   public static boolean method1936(ItemStack var0) {
      Set<Entry<RegistryEntry<Enchantment>>> var3 = EnchantmentHelper.getEnchantments(var0).getEnchantmentEntries();
      if (var3.size() > 1) {
         return false;
      }

      for (Entry<RegistryEntry<Enchantment>> var5 : var3) {
         RegistryEntry var6 = (RegistryEntry)var5.getKey();
         if (var5.getIntValue() == 0 && var6.getKey().isPresent()) {
            Object var31 = var6.getKey().get();
            RegistryKey var34 = Enchantments.PROTECTION;
            if (var31 == var34) {
               return true;
            }
         }
      }

      return false;
   }
}
