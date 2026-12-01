package net.hachimi.client.impl.module;

import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.NormalGroundEnum;
import net.hachimi.client.api.enums.NormalSwapHitEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public class MaceSpoof extends Toggle {
   public static MaceSpoof maceSpoofModule;
   Config<NormalSwapHitEnum> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Float> config7;
   Config<ScreenHotbarEnum> config8;
   Config<Float> config9;
   Config<NormalGroundEnum> config10;
   private final Helper98 helper98;
   private boolean flag;

   public static MaceSpoof getMaceSpoofModule1269() {
      return maceSpoofModule;
   }

   public MaceSpoof() {
      super("MaceSpoof", "Spoof mace", COMBATMISCEnum.EXPLOITS);
      NormalSwapHitEnum var84 = NormalSwapHitEnum.Normal;
      NormalSwapHitEnum[] var107 = NormalSwapHitEnum.values();
      EnumConfig var40 = new EnumConfig<>("Mode", "Mode", var84, var107);
      Config var23 = this.register(var40);
      this.config1 = var23;
      Boolean var88 = true;
      BooleanConfig var41 = new BooleanConfig("IgnoreCrystal", "Ignore hit crystal", var88, () -> {
         Object var4 = this.config1.getValue();
         NormalSwapHitEnum var2 = NormalSwapHitEnum.SwapHit;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var25 = this.register(var41);
      this.config2 = var25;
      Boolean var92 = true;
      BooleanConfig var42 = new BooleanConfig("WithCriticals", "Still works when criticals is enabled", var92, () -> {
         Object var4 = this.config1.getValue();
         NormalSwapHitEnum var2 = NormalSwapHitEnum.SwapHit;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var27 = this.register(var42);
      this.config6 = var27;
      Float var96 = 0.0F;
      Float var116 = 25.0F;
      Float var124 = 2000.0F;
      NumberConfig var43 = new NumberConfig<>("Height", "Spoof height", var96, var116, var124, () -> {
         Object var4 = this.config1.getValue();
         NormalSwapHitEnum var2 = NormalSwapHitEnum.Normal;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var29 = this.register(var43);
      this.config7 = var29;
      ScreenHotbarEnum var99 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var118 = ScreenHotbarEnum.values();
      EnumConfig var44 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var99, var118, () -> {
         Object var4 = this.config1.getValue();
         NormalSwapHitEnum var2 = NormalSwapHitEnum.SwapHit;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var31 = this.register(var44);
      this.config8 = var31;
      Float var103 = 0.0F;
      Float var121 = 5.0F;
      Float var128 = 100.0F;
      NumberConfig var45 = new NumberConfig<>("Delay", "Delay triggered twice", var103, var121, var128);
      Config var33 = this.register(var45);
      this.config9 = var33;
      NormalGroundEnum var106 = NormalGroundEnum.Normal;
      NormalGroundEnum[] var123 = NormalGroundEnum.values();
      EnumConfig var46 = new EnumConfig<>("Timing", "Ground check.", var106, var123);
      Config var35 = this.register(var46);
      this.config10 = var35;
      Helper98 var36 = new Helper98();
      this.helper98 = var36;
      this.flag = false;
      maceSpoofModule = this;
   }

   public boolean isFlag87() {
      Helper98 var4 = this.helper98;
      Float var34 = this.config9.getValue() * 1000.0F;
      if (!var4.method1912(var34)) {
         return true;
      }

      switch ((NormalGroundEnum)this.config10.getValue()) {
         case Ground:
            if (!MINECRAFTCLIENT.player.isOnGround()) {
               return true;
            }
         default:
            Criticals var35 = Criticals.getCriticalsModule1178();
            if (var35 == null) {
               return false;
            }
            break;
         case Air:
            if (MINECRAFTCLIENT.player.isOnGround()) {
               return true;
            }

            Criticals var15 = Criticals.getCriticalsModule1178();
            if (var15 == null) {
               return false;
            }
      }

      return Criticals.getCriticalsModule1178().isFlag84() && !this.config6.getValue();
   }

   @EventListener(priority = 100)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !this.flag) {
         if (!this.isFlag87()) {
            Packet var6 = var1.getPacket417();
            Object var21 = this.config1.getValue();
            NormalSwapHitEnum var3 = NormalSwapHitEnum.Normal;
            if (var21 == var3) {
               Item var57 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
               Item var92 = Items.MACE;
               if (var57 == var92 && var6 instanceof EntityInterface var109) {
                  INTERACTATTACKEnum var63 = var109.getType();
                  INTERACTATTACKEnum var93 = INTERACTATTACKEnum.ATTACK;
                  if (var63 == var93 && !MINECRAFTCLIENT.player.isInLava() && !MINECRAFTCLIENT.player.isSubmergedInWater()) {
                     int var110;
                     if (this.config2.getValue()) {
                        if (var109.getEntity() instanceof EndCrystalEntity) {
                           return;
                        }

                        byte var78 = 0;
                        var110 = var78;
                     } else {
                        byte var111 = 0;
                        var110 = var111;
                     }

                     while (var110 < 4) {
                        this.setValue359(0.0);
                        var110++;
                     }

                     double var102 = this.config7.getValue().floatValue();
                     this.setValue359(var102);
                     this.setValue359(0.0);
                     this.helper98.execute1919();
                  }
               }
            } else {
               Object var24 = this.config1.getValue();
               NormalSwapHitEnum var85 = NormalSwapHitEnum.SwapHit;
               if (var24 == var85 && var6 instanceof EntityInterface var7) {
                  INTERACTATTACKEnum var30 = var7.getType();
                  INTERACTATTACKEnum var86 = INTERACTATTACKEnum.ATTACK;
                  if (var30 == var86 && !var7.isHandled()) {
                     if (this.config2.getValue() && var7.getEntity() instanceof EndCrystalEntity) {
                        return;
                     }

                     Item var4 = Items.MACE;
                     ScreenHotbarEnum var108 = this.config8.getValue();
                     Helper112 var41 = new Helper112(var4, var108);
                     Helper112 var8 = var41.getHelper1121968();
                     if (var8.isFlag84()) {
                        int var9 = Managers.manager6.method77();
                        var7.setHandled(true);
                        Helper112 var48 = var8;
                        int var88 = var9;
                        var48.setValue83(var88);
                        SingleplayerManager var49 = Managers.singleplayerManager;
                        Packet var90 = var1.getPacket417();
                        var49.setValue612(var90);
                        Helper112 var50 = var8;
                        int var91 = var9;
                        var50.setValue199(var91);
                        this.helper98.execute1919();
                        var1.cancel();
                     }
                  }
               }
            }
         }
      }
   }

   private void setValue359(double var1) {
      ClientPlayNetworkHandler var11 = MINECRAFTCLIENT.player.networkHandler;
      double var13 = MINECRAFTCLIENT.player.getX();
      double var18 = MINECRAFTCLIENT.player.getY() + var1;
      double var22 = MINECRAFTCLIENT.player.getZ();
      PositionAndOnGround var4 = new PositionAndOnGround(var13, var18, var22, false);
      var11.sendPacket(var4);
   }
}
