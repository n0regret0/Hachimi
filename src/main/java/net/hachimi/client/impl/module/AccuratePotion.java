package net.hachimi.client.impl.module;

import java.util.Iterator;
import java.util.Objects;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;

public class AccuratePotion extends Rotation {
   public static AccuratePotion accuratePotionModule;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<NormalPacketEnum6> config6;
   Config<Boolean> config7;
   private static int intVal8;
   private static boolean flag;
   private static final Helper98 HELPER98;

   public AccuratePotion() {
      super("AccuratePotion", "Freeze and throw RESISTANCE potion.", COMBATMISCEnum.PLAYER, 900);
      Boolean var53 = true;
      BooleanConfig var25 = new BooleanConfig("SwapAlternative", "Uses inventory swap for swapping to potions", var53);
      Config var16 = this.register(var25);
      this.config1 = var16;
      Boolean var57 = false;
      Config<Boolean> var67 = this.config1;
      Object var72 = Objects.requireNonNull(var67);
      BooleanConfig var26 = new BooleanConfig("Always", "Always inventory swap", var57, var67::getValue);
      Config var18 = this.register(var26);
      this.config2 = var18;
      NormalPacketEnum6 var60 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var70 = NormalPacketEnum6.values();
      EnumConfig var27 = new EnumConfig<>("Swing", "Swing side for throw", var60, var70);
      Config var20 = this.register(var27);
      this.config6 = var20;
      Boolean var64 = true;
      BooleanConfig var28 = new BooleanConfig("MultiTask", "Allows throwing while using items", var64);
      Config var22 = this.register(var28);
      this.config7 = var22;
      accuratePotionModule = this;
   }

   public static AccuratePotion getAccuratePotionModule1464() {
      return accuratePotionModule;
   }

   @Override
   protected void execute54() {
      intVal8 = 2;
      flag = false;
   }

   public int method872(RegistryEntry<StatusEffect> var1) {
      int var5 = 0;

      int var32;
      byte var45;
      do {
         byte var42;
         label38: {
            label44: {
               PlayerInventory var15 = MINECRAFTCLIENT.player.getInventory();
               int var3 = var5;
               ItemStack var8 = var15.getStack(var3);
               Item var18 = var8.getItem();
               Item var43 = Items.SPLASH_POTION;
               if (var18 != var43) {
                  var5++;
                  AccuratePotion var46 = this;
                  Config var47 = var46.config1;
                  Object var48 = var47.getValue();
                  Boolean var49 = (Boolean)var48;
                  boolean var50 = var49;
                  if (var50) {
                     break label44;
                  }
               } else {
                  ItemStack var19 = var8;
                  ComponentType var44 = DataComponentTypes.POTION_CONTENTS;
                  PotionContentsComponent var4 = PotionContentsComponent.DEFAULT;
                  Iterator var10 = var19.getOrDefault(var44, var4).getEffects().iterator();

                  while (var10.hasNext()) {
                     if (((StatusEffectInstance)var10.next()).getEffectType() == var1) {
                        int var41;
                        if (var5 < 9) {
                           var41 = var5 + 36;
                        } else {
                           var41 = var5;
                        }

                        return var41;
                     }
                  }

                  var5++;
                  AccuratePotion var27 = this;
                  Config var28 = var27.config1;
                  Object var29 = var28.getValue();
                  Boolean var30 = (Boolean)var29;
                  boolean var31 = var30;
                  if (var31) {
                     break label44;
                  }
               }

               var42 = 9;
               break label38;
            }

            var42 = 45;
         }

         byte var6 = var42;
         var32 = var5;
         var45 = var6;
      } while (var32 < var45);

      return -1;
   }

   @EventListener
   public void onPlayerEntityTravelHeadEvent(PlayerEntityTravelHeadEvent var1) {
      var1.cancel();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         RegistryEntry var3 = StatusEffects.RESISTANCE;
         if (this.method872(var3) == -1) {
            this.execute53();
         } else {
            intVal8 = 1;
         }
      }
   }

   private static Packet<ServerPlayPacketListener> method1465(float var0, int var1) {
      return method1466(Hand.MAIN_HAND, var1, var0);
   }

   private static PlayerInteractItemC2SPacket method1466(Hand var0, int var1, float var2) {
      return new PlayerInteractItemC2SPacket(var0, var1, var2, -90.0F);
   }

   static {
      Helper98 var0 = new Helper98();
      HELPER98 = var0;
   }
}
