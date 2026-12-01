package net.hachimi.client.impl.module;

import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper103;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

public class AntiWeakness extends Toggle {
   public static AntiWeakness antiWeaknessModule;
   Config<ScreenHotbarEnum> config1;
   Config<Float> config2;
   private final Helper98 helper98;
   private boolean flag;

   public AntiWeakness() {
      super("AntiWeakness", "Prevent weakness inability to attack", COMBATMISCEnum.COMBAT);
      ScreenHotbarEnum var36 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var41 = ScreenHotbarEnum.values();
      EnumConfig var22 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var36, var41);
      Config var16 = this.register(var22);
      this.config1 = var16;
      Float var40 = 0.0F;
      Float var44 = 5.0F;
      Float var45 = 100.0F;
      NumberConfig var23 = new NumberConfig<>("Delay", "anti weak switch delay", var40, var44, var45);
      Config var18 = this.register(var23);
      this.config2 = var18;
      Helper98 var19 = new Helper98();
      this.helper98 = var19;
      antiWeaknessModule = this;
   }

   public static AntiWeakness getAntiWeaknessModule978() {
      return antiWeaknessModule;
   }

   @Override
   public String getModuleData() {
      return this.config1.getValue().name();
   }

   @EventListener(priority = 99)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!this.flag) {
            Helper98 var19 = this.helper98;
            Float var69 = this.config2.getValue() * 1000.0F;
            if (var19.method1912(var69)) {
               Packet var6 = var1.getPacket417();
               if (var6 instanceof EntityInterface) {
                  INTERACTATTACKEnum var28 = ((EntityInterface)var6).getType();
                  INTERACTATTACKEnum var70 = INTERACTATTACKEnum.ATTACK;
                  if (var28 == var70) {
                     ItemStack var8 = Managers.manager6.getItemStack631();
                     if (var8.getItem() instanceof PickaxeItem || var8.getItem() instanceof SwordItem) {
                        return;
                     }

                     if (var8.getItem() instanceof AxeItem) {
                        return;
                     }

                     ClientPlayerEntity var41 = MINECRAFTCLIENT.player;
                     RegistryEntry var71 = StatusEffects.WEAKNESS;
                     StatusEffectInstance var9 = var41.getStatusEffect(var71);
                     ClientPlayerEntity var44 = MINECRAFTCLIENT.player;
                     RegistryEntry var72 = StatusEffects.STRENGTH;
                     StatusEffectInstance var10 = var44.getStatusEffect(var72);
                     if (var9 == null) {
                        return;
                     }

                     if (var10 != null) {
                        int var49 = var9.getAmplifier();
                        int var74 = var10.getAmplifier();
                        if (var49 < var74) {
                           return;
                        }
                     }

                     ScreenHotbarEnum var84 = this.config1.getValue();
                     Helper112 var50 = new Helper112(var0 -> {
                        RegistryKey var2 = Enchantments.SHARPNESS;
                        boolean var7;
                        if (Helper103.method1935(var0, var2) <= 0) {
                           if (var0.getItem() instanceof SwordItem) {
                              var7 = true;
                           } else {
                              var7 = false;
                           }
                        } else {
                           var7 = true;
                        }

                        return var7;
                     }, var84);
                     Helper112 var11 = var50.getHelper1121968();
                     if (var11.isFlag84()) {
                        int var12 = Managers.manager6.method77();
                        this.flag = true;
                        Helper112 var57 = var11;
                        int var76 = var12;
                        var57.setValue83(var76);
                        SingleplayerManager var58 = Managers.singleplayerManager;
                        Packet var78 = var1.getPacket417();
                        var58.setValue612(var78);
                        Helper112 var59 = var11;
                        int var79 = var12;
                        var59.setValue199(var79);
                        this.flag = false;
                        this.helper98.execute1919();
                        var1.cancel();
                     }
                  }
               }
            }
         }
      }
   }

   public boolean isFlag87() {
      if (MINECRAFTCLIENT.player == null) {
         return true;
      }

      Item var5 = Managers.manager6.getItemStack631().getItem();
      if (var5 instanceof SwordItem) {
         return true;
      }

      if (!(var5 instanceof PickaxeItem)) {
         ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
         RegistryEntry var2 = StatusEffects.WEAKNESS;
         StatusEffectInstance var6 = var18.getStatusEffect(var2);
         ClientPlayerEntity var21 = MINECRAFTCLIENT.player;
         RegistryEntry var35 = StatusEffects.STRENGTH;
         StatusEffectInstance var7 = var21.getStatusEffect(var35);
         if (var6 == null) {
            return true;
         }

         if (var7 != null) {
            int var26 = var6.getAmplifier();
            int var37 = var7.getAmplifier();
            if (var26 < var37) {
               return true;
            }

            AntiWeakness var27 = this;
            boolean var28 = var27.isFlag84();
            if (!var28) {
               return false;
            }
         } else {
            AntiWeakness var41 = this;
            boolean var42 = var41.isFlag84();
            if (!var42) {
               return false;
            }
         }

         ScreenHotbarEnum var40 = this.config1.getValue();
         Helper112 var30 = new Helper112(var0 -> var0.getItem() instanceof SwordItem, var40);
         return var30.getHelper1121968().isFlag84();
      } else {
         return true;
      }
   }
}
