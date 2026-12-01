package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper112;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class KeyPearl extends Toggle {
   private static KeyPearl keyPearlModule;
   Config<ScreenHotbarEnum> config1;
   Config<NormalPacketEnum6> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;

   public KeyPearl() {
      super("KeyPearl", "Throws an ender pearl when toggled.", COMBATMISCEnum.COMBAT);
      ScreenHotbarEnum var69 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var89 = ScreenHotbarEnum.values();
      EnumConfig var31 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var69, var89);
      Config var18 = this.register(var31);
      this.config1 = var18;
      NormalPacketEnum6 var72 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var91 = NormalPacketEnum6.values();
      EnumConfig var32 = new EnumConfig<>("Swing", "Swing side for throw pearl", var72, var91);
      Config var20 = this.register(var32);
      this.config2 = var20;
      Boolean var76 = true;
      BooleanConfig var33 = new BooleanConfig("NoEntityTrace", "Throw pearl without requiring an entity in crosshair", var76);
      Config var22 = this.register(var33);
      this.config6 = var22;
      Boolean var80 = true;
      BooleanConfig var34 = new BooleanConfig("Solid", "Throw pearl even when facing a solid block", var80);
      Config var24 = this.register(var34);
      this.config7 = var24;
      Boolean var84 = false;
      BooleanConfig var35 = new BooleanConfig("DisableOnElytra", "Auto-disable module while gliding with elytra", var84);
      Config var26 = this.register(var35);
      this.config8 = var26;
      Boolean var88 = false;
      BooleanConfig var36 = new BooleanConfig("DisableOnRiding", "Auto-disable module while riding a vehicle", var88);
      Config var28 = this.register(var36);
      this.config9 = var28;
      keyPearlModule = this;
   }

   public static KeyPearl getKeyPearlModule1188() {
      return keyPearlModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label40: {
               Helper112 var5;
               label39: {
                  label46: {
                     if (this.config8.getValue()) {
                        if (MINECRAFTCLIENT.player.isFallFlying()) {
                           this.execute53();
                           return;
                        }

                        KeyPearl var19 = this;
                        Config var20 = var19.config9;
                        Object var21 = var20.getValue();
                        Boolean var22 = (Boolean)var21;
                        boolean var23 = var22;
                        if (!var23) {
                           break label46;
                        }
                     } else {
                        KeyPearl var56 = this;
                        Config var57 = var56.config9;
                        Object var58 = var57.getValue();
                        Boolean var59 = (Boolean)var58;
                        boolean var60 = var59;
                        if (!var60) {
                           break label46;
                        }
                     }

                     if (MINECRAFTCLIENT.player.hasVehicle()) {
                        this.execute53();
                        return;
                     }

                     Item var3 = Items.ENDER_PEARL;
                     KeyPearl var4 = this;
                     Config var51 = var4.config1;
                     Object var52 = var51.getValue();
                     ScreenHotbarEnum var53 = (ScreenHotbarEnum)var52;
                     Helper112 var28 = new Helper112(var3, var53);
                     Helper112 var29 = var28.getHelper1121968();
                     var5 = var29;
                     Helper112 var30 = var5;
                     boolean var31 = var30.isFlag84();
                     if (!var31) {
                        break label40;
                     }
                     break label39;
                  }

                  Item var54 = Items.ENDER_PEARL;
                  KeyPearl var55 = this;
                  Config var65 = var55.config1;
                  Object var66 = var65.getValue();
                  ScreenHotbarEnum var67 = (ScreenHotbarEnum)var66;
                  Helper112 var61 = new Helper112(var54, var67);
                  Helper112 var62 = var61.getHelper1121968();
                  var5 = var62;
                  Helper112 var63 = var5;
                  boolean var64 = var63.isFlag84();
                  if (!var64) {
                     break label40;
                  }
               }

               ItemCooldownManager var34 = MINECRAFTCLIENT.player.getItemCooldownManager();
               Item var46 = Items.ENDER_PEARL;
               if (!var34.isCoolingDown(var46)) {
                  int var6 = Managers.manager6.method77();
                  Helper112 var38 = var5;
                  int var47 = var6;
                  var38.setValue83(var47);
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2 = Hand.MAIN_HAND;
                     float var7 = MINECRAFTCLIENT.player.getYaw();
                     float var9 = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2, var0, var7, var9);
                  });
                  NormalPacketEnum6 var43 = this.config2.getValue();
                  Hand var49 = Hand.MAIN_HAND;
                  var43.swing(var49);
                  Helper112 var44 = var5;
                  int var50 = var6;
                  var44.setValue199(var50);
               }
            }

            this.execute53();
         }
      }
   }
}
