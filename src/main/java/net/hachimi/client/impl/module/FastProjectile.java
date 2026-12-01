package net.hachimi.client.impl.module;

import java.text.DecimalFormat;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;

public class FastProjectile extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   private final Interface31 interface31;

   public FastProjectile() {
      super("FastProjectile", "Allows projectiles to travel at absurd speeds", COMBATMISCEnum.EXPLOITS);
      Float var81 = 1.0F;
      Float var107 = 2.0F;
      Float var114 = 5.0F;
      NumberConfig var36 = new NumberConfig<>("Charge", "Time to charge after applying fast projectiles", var81, var107, var114);
      Config var20 = this.register(var36);
      this.config1 = var20;
      Boolean var85 = true;
      BooleanConfig var37 = new BooleanConfig("Arrow", "Applies to arrows shot from a bow", var85);
      Config var22 = this.register(var37);
      this.config2 = var22;
      Boolean var89 = false;
      BooleanConfig var38 = new BooleanConfig("Potion", "Applies to splash/lingering potions", var89);
      Config var24 = this.register(var38);
      this.config6 = var24;
      Boolean var93 = false;
      BooleanConfig var39 = new BooleanConfig("EnderPearl", "Applies to ender pearls", var93);
      Config var26 = this.register(var39);
      this.config7 = var26;
      Boolean var97 = false;
      BooleanConfig var40 = new BooleanConfig("Snowball", "Applies to snowball", var97);
      Config var28 = this.register(var40);
      this.config8 = var28;
      Boolean var101 = false;
      BooleanConfig var41 = new BooleanConfig("Egg", "Applies to eggs", var101);
      Config var30 = this.register(var41);
      this.config9 = var30;
      Boolean var105 = false;
      BooleanConfig var42 = new BooleanConfig("Trident", "Applies to thrown tridents", var105);
      Config var32 = this.register(var42);
      this.config10 = var32;
      Helper98 var33 = new Helper98();
      this.interface31 = var33;
   }

   @Override
   public String getModuleData() {
      Interface31 var7 = this.interface31;
      Float var20 = this.config1.getValue() * 1000.0F;
      if (var7.method1912(var20)) {
         return "Charged";
      }

      DecimalFormat var9 = new DecimalFormat("0.0");
      DecimalFormat var10 = var9;
      float var33 = (float)this.interface31.method1914();
      double var24 = (2000.0F - var33) / 1000.0F;
      return var10.format(var24) + "s";
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Interface31 var10 = this.interface31;
         Float var80 = this.config1.getValue() * 1000.0F;
         if (var10.method1912(var80)) {
            if (var1.getPacket417() instanceof PlayerInteractItemC2SPacket var5) {
               label87: {
                  label70: {
                     ItemStack var92;
                     label79: {
                        label68: {
                           label80: {
                              label66: {
                                 ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
                                 Hand var84 = var5.getHand();
                                 var92 = var40.getStackInHand(var84);
                                 Item var43 = var92.getItem();
                                 Item var85 = Items.SPLASH_POTION;
                                 if (var43 != var85) {
                                    Item var45 = var92.getItem();
                                    Item var86 = Items.LINGERING_POTION;
                                    if (var45 != var86) {
                                       ItemStack var51 = var92;
                                       Item var52 = var51.getItem();
                                       Item var87 = Items.ENDER_PEARL;
                                       if (var52 != var87) {
                                          break label80;
                                       }
                                       break label66;
                                    }

                                    FastProjectile var46 = this;
                                    Config var47 = var46.config6;
                                    Object var48 = var47.getValue();
                                    Boolean var49 = (Boolean)var48;
                                    boolean var50 = var49;
                                    if (var50) {
                                       break label87;
                                    }
                                 } else {
                                    FastProjectile var93 = this;
                                    Config var94 = var93.config6;
                                    Object var95 = var94.getValue();
                                    Boolean var96 = (Boolean)var95;
                                    boolean var97 = var96;
                                    if (var97) {
                                       break label87;
                                    }
                                 }

                                 ItemStack var98 = var92;
                                 Item var99 = var98.getItem();
                                 Item var107 = Items.ENDER_PEARL;
                                 if (var99 != var107) {
                                    break label80;
                                 }
                              }

                              if (this.config7.getValue()) {
                                 break label87;
                              }

                              ItemStack var58 = var92;
                              Item var59 = var58.getItem();
                              Item var88 = Items.SNOWBALL;
                              if (var59 != var88) {
                                 break label79;
                              }
                              break label68;
                           }

                           ItemStack var100 = var92;
                           Item var101 = var100.getItem();
                           Item var108 = Items.SNOWBALL;
                           if (var101 != var108) {
                              break label79;
                           }
                        }

                        if (this.config8.getValue()) {
                           break label87;
                        }

                        ItemStack var65 = var92;
                        Item var66 = var65.getItem();
                        Item var89 = Items.EGG;
                        if (var66 != var89) {
                           return;
                        }
                        break label70;
                     }

                     ItemStack var102 = var92;
                     Item var103 = var102.getItem();
                     Item var109 = Items.EGG;
                     if (var103 != var109) {
                        return;
                     }
                  }

                  if (this.config9.getValue()) {
                     FastProjectile var72 = this;
                     Interface31 var73 = var72.interface31;
                     var73.execute1919();
                     FastProjectile var74 = this;
                     var74.execute59();
                  }

                  return;
               }

               FastProjectile var104 = this;
               Interface31 var105 = var104.interface31;
               var105.execute1919();
               FastProjectile var106 = this;
               var106.execute59();
            } else {
               Packet var90 = var1.getPacket417();
               if (var90 instanceof PlayerActionC2SPacket) {
                  Action var23 = ((PlayerActionC2SPacket)var90).getAction();
                  Action var81 = Action.RELEASE_USE_ITEM;
                  if (var23 == var81) {
                     Item var28 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
                     Item var82 = Items.BOW;
                     if (var28 == var82 && this.config2.getValue()) {
                        this.interface31.execute1919();
                        this.execute59();
                     }
                  }
               }
            }
         }
      }
   }

   private void execute59() {
      double var10 = MINECRAFTCLIENT.player.getX();
      double var12 = MINECRAFTCLIENT.player.getY();
      double var14 = MINECRAFTCLIENT.player.getZ();
      SingleplayerManager var28 = Managers.singleplayerManager;
      ClientPlayerEntity var36 = MINECRAFTCLIENT.player;
      Mode var4 = Mode.START_SPRINTING;
      ClientCommandC2SPacket var2 = new ClientCommandC2SPacket(var36, var4);
      var28.setValue612(var2);

      for (int var16 = 0; var16 < 100; var16++) {
         SingleplayerManager var31 = Managers.singleplayerManager;
         double var37 = var10;
         double var41 = var12 - 1.0E-10;
         double var47 = var14;
         PositionAndOnGround var34 = new PositionAndOnGround(var37, var41, var47, true);
         var31.setValue612(var34);
         SingleplayerManager var32 = Managers.singleplayerManager;
         double var39 = var10;
         double var45 = var12 + 1.0E-10;
         double var51 = var14;
         PositionAndOnGround var35 = new PositionAndOnGround(var39, var45, var51, false);
         var32.setValue612(var35);
      }
   }
}
