package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper2;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;

public class AntiKick extends Toggle {
   private static final Helper98 HELPER98;
   private static final ErrorInHashHelper2 ERRORINHASHHELPER2;
   private static boolean flag;
   private static int intVal;
   private static int intVal1;
   Config<Integer> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;

   public AntiKick() {
      super("AntiKick", "Worked in 3c3u", COMBATMISCEnum.EXPLOIT);
      Integer var43 = 0;
      Integer var53 = 0;
      Integer var56 = 1000;
      NumberConfig var22 = new NumberConfig<>("PacketThreshold", "Maximum packet rate per second (0 to disable)", var43, var53, var56);
      Config var15 = this.register(var22);
      this.config2 = var15;
      Boolean var47 = true;
      BooleanConfig var23 = new BooleanConfig("Elytra", "When static in the air, equip elytra to prevent kicks", var47);
      Config var17 = this.register(var23);
      this.config6 = var17;
      Boolean var51 = true;
      BooleanConfig var24 = new BooleanConfig("GrimFix", "Fix sneak state", var51);
      Config var19 = this.register(var24);
      this.config7 = var19;
   }

   @EventListener(priority = -999999999)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (this.config2.getValue() != 0) {
         int var9 = ERRORINHASHHELPER2.method1904();
         int var15 = this.config2.getValue();
         if (var9 > var15) {
            var1.cancel();
         } else {
            ERRORINHASHHELPER2.execute1903();
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            label111: {
               label101: {
                  double var18 = MINECRAFTCLIENT.player.getY();
                  double var161 = MINECRAFTCLIENT.player.prevY;
                  if (!(var18 < var161)) {
                     double var23 = MINECRAFTCLIENT.player.getX();
                     double var165 = MINECRAFTCLIENT.player.prevX;
                     if (var23 == var165) {
                        double var28 = MINECRAFTCLIENT.player.getZ();
                        double var169 = MINECRAFTCLIENT.player.prevZ;
                        if (var28 == var169) {
                           if (MINECRAFTCLIENT.player.isOnGround()) {
                              HELPER98.execute1919();
                              int var119 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                              int var157 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                              if (var119 != var157) {
                                 return;
                              }

                              if (!this.config6.getValue()) {
                                 return;
                              }

                              ClientPlayerEntity var126 = MINECRAFTCLIENT.player;
                              EquipmentSlot var158 = EquipmentSlot.CHEST;
                              ItemStack var128 = var126.getEquippedStack(var158);
                              Item var159 = Items.ELYTRA;
                              if (var128.isOf(var159)) {
                                 return;
                              }

                              Helper98 var60 = HELPER98;
                              short var140 = 1000;
                              Integer var141 = Integer.valueOf(var140);
                              boolean var61 = var60.method1912(var141);
                              if (!var61) {
                                 return;
                              }
                              break label111;
                           }
                        } else {
                           Helper98 var247 = HELPER98;
                           var247.execute1919();
                        }
                        break label101;
                     }
                  }

                  Helper98 var31 = HELPER98;
                  var31.execute1919();
               }

               int var35 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
               int var132 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
               if (var35 != var132) {
                  return;
               }

               if (!this.config6.getValue()) {
                  return;
               }

               ClientPlayerEntity var42 = MINECRAFTCLIENT.player;
               EquipmentSlot var133 = EquipmentSlot.CHEST;
               ItemStack var44 = var42.getEquippedStack(var133);
               Item var134 = Items.ELYTRA;
               if (var44.isOf(var134)) {
                  Manager8 var46 = Managers.manager8;
                  float var190 = Managers.manager8.method366();
                  float var207 = RANDOM.nextFloat() * 2.0F;
                  float var192 = var190 + var207 - 1.0F;
                  float var210 = Managers.manager8.method687();
                  float var235 = RANDOM.nextFloat() * 2.0F;
                  float var212 = var210 + var235 - 1.0F;
                  Helper40 var135 = new Helper40(51, var192, var212);
                  var46.setValue681(var135);
                  int var11 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                  if (intVal < 9) {
                     ClientPlayerInteractionManager var53 = MINECRAFTCLIENT.interactionManager;
                     int var137 = var11;
                     int var177 = intVal;
                     SlotActionType var193 = SlotActionType.SWAP;
                     ClientPlayerEntity var214 = MINECRAFTCLIENT.player;
                     var53.clickSlot(var137, 6, var177, var193, var214);
                  } else {
                     ClientPlayerInteractionManager var57 = MINECRAFTCLIENT.interactionManager;
                     int var138 = var11;
                     SlotActionType var194 = SlotActionType.SWAP;
                     ClientPlayerEntity var216 = MINECRAFTCLIENT.player;
                     var57.clickSlot(var138, 6, 8, var194, var216);
                     ClientPlayerInteractionManager var59 = MINECRAFTCLIENT.interactionManager;
                     int var139 = var11;
                     int var173 = intVal;
                     SlotActionType var195 = SlotActionType.SWAP;
                     ClientPlayerEntity var218 = MINECRAFTCLIENT.player;
                     var59.clickSlot(var139, var173, 8, var195, var218);
                  }

                  flag = false;
                  HELPER98.execute1919();
                  return;
               }

               Helper98 var248 = HELPER98;
               short var251 = 1000;
               Integer var252 = Integer.valueOf(var251);
               boolean var249 = var248.method1912(var252);
               if (!var249) {
                  return;
               }
            }

            label92: {
               int var243 = 0;
               int var245;
               if (MINECRAFTCLIENT.player.getInventory().getStack(0).getItem() instanceof ElytraItem) {
                  var245 = 0;
                  flag = true;
                  intVal = 0;
               } else {
                  var243 += 1;
                  int var92 = var243;
                  byte var148 = 36;
                  if (var92 >= var148) {
                     return;
                  }

                  while (true) {
                     PlayerInventory var95 = MINECRAFTCLIENT.player.getInventory();
                     int var149 = var243;
                     if (var95.getStack(var149).getItem() instanceof ElytraItem) {
                        var245 = var243;
                        if (var243 == -1) {
                           return;
                        }

                        flag = true;
                        intVal = var243;
                        if (var243 >= 9) {
                           int var246 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                           ClientPlayerInteractionManager var109 = MINECRAFTCLIENT.interactionManager;
                           int var152 = var246;
                           int var175 = var243;
                           SlotActionType var204 = SlotActionType.SWAP;
                           ClientPlayerEntity var230 = MINECRAFTCLIENT.player;
                           var109.clickSlot(var152, var175, 8, var204, var230);
                           ClientPlayerInteractionManager var111 = MINECRAFTCLIENT.interactionManager;
                           int var153 = var246;
                           SlotActionType var205 = SlotActionType.SWAP;
                           ClientPlayerEntity var232 = MINECRAFTCLIENT.player;
                           var111.clickSlot(var153, 6, 8, var205, var232);
                           break label92;
                        }
                        break;
                     }

                     var243 += 1;
                     var92 = var243;
                     var148 = 36;
                     if (var92 >= var148) {
                        return;
                     }
                  }
               }

               int var12 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
               ClientPlayerInteractionManager var77 = MINECRAFTCLIENT.interactionManager;
               int var143 = var12;
               int var180 = var245;
               SlotActionType var196 = SlotActionType.SWAP;
               ClientPlayerEntity var220 = MINECRAFTCLIENT.player;
               var77.clickSlot(var143, 6, var180, var196, var220);
            }

            SingleplayerManager var78 = Managers.singleplayerManager;
            ClientPlayerEntity var182 = MINECRAFTCLIENT.player;
            Mode var197 = Mode.START_FALL_FLYING;
            ClientCommandC2SPacket var144 = new ClientCommandC2SPacket(var182, var197);
            var78.setValue612(var144);
            if (this.config7.getValue() && !MINECRAFTCLIENT.player.isSneaking()) {
               SingleplayerManager var87 = Managers.singleplayerManager;
               ClientPlayerEntity var184 = MINECRAFTCLIENT.player;
               Mode var198 = Mode.PRESS_SHIFT_KEY;
               ClientCommandC2SPacket var145 = new ClientCommandC2SPacket(var184, var198);
               var87.setValue612(var145);
               SingleplayerManager var88 = Managers.singleplayerManager;
               ClientPlayerEntity var186 = MINECRAFTCLIENT.player;
               Mode var199 = Mode.RELEASE_SHIFT_KEY;
               ClientCommandC2SPacket var146 = new ClientCommandC2SPacket(var186, var199);
               var88.setValue612(var146);
            }

            HELPER98.execute1919();
            intVal1 = 0;
            Manager8 var91 = Managers.manager8;
            float var201 = Managers.manager8.method366();
            float var223 = RANDOM.nextFloat() * 2.0F;
            float var203 = var201 + var223 - 1.0F;
            float var226 = Managers.manager8.method687();
            float var240 = RANDOM.nextFloat() * 2.0F;
            float var228 = var226 + var240 - 1.0F;
            Helper40 var147 = new Helper40(51, var203, var228);
            var91.setValue681(var147);
         }
      }
   }

   static {
      Helper98 var0 = new Helper98();
      HELPER98 = var0;
      ErrorInHashHelper2 var1 = new ErrorInHashHelper2();
      ERRORINHASHHELPER2 = var1;
   }
}
