package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public class CompareToHelper implements Comparable<CompareToHelper> {
   private final RegistryEntry<StatusEffect> registryEntry;
   private final int intVal;
   private int intVal1;

   public CompareToHelper(RegistryEntry<StatusEffect> var1, int var2, int var3) {
      this.registryEntry = var1;
      this.intVal = var2;
      this.intVal1 = var3;
   }

   public void execute815() {
      ClientPlayerEntity var4 = Interface30.MINECRAFTCLIENT.player;
      RegistryEntry var8 = this.registryEntry;
      StatusEffectInstance var3 = var4.getStatusEffect(var8);
      if (var3 != null) {
         int var10 = var3.getDuration();
         this.intVal1 = var10;
      }
   }

   public String getString816() {
      return this.registryEntry.value().getName().getString();
   }

   public RegistryEntry<StatusEffect> getRegistryEntry817() {
      return this.registryEntry;
   }

   public int method818() {
      return this.intVal;
   }

   public int method819() {
      return this.intVal1;
   }

   public int compareTo(CompareToHelper var1) {
      String var4 = var1.getString816();
      String var6 = this.getString816();
      return var4.compareTo(var6);
   }
}
