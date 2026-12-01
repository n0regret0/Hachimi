package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public class CompareToHelper2 implements Comparable<CompareToHelper2> {
   private final RegistryEntry<StatusEffect> registryEntry;
   private final int intVal;
   private int intVal1;

   public CompareToHelper2(RegistryEntry<StatusEffect> var1, int var2, int var3) {
      this.registryEntry = var1;
      this.intVal = var2;
      this.intVal1 = var3;
   }

   public void execute891() {
      ClientPlayerEntity var4 = Interface30.MINECRAFTCLIENT.player;
      RegistryEntry var8 = this.registryEntry;
      StatusEffectInstance var3 = var4.getStatusEffect(var8);
      if (var3 != null) {
         int var10 = var3.getDuration();
         this.intVal1 = var10;
      }
   }

   public String getString892() {
      return this.getRegistryEntry893().value().getName().getString();
   }

   public RegistryEntry<StatusEffect> getRegistryEntry893() {
      return this.registryEntry;
   }

   public int method894() {
      return this.intVal;
   }

   public int method895() {
      return this.intVal1;
   }

   public int compareTo(CompareToHelper2 var1) {
      String var4 = var1.getString892();
      String var6 = this.getString892();
      return var4.compareTo(var6);
   }
}
