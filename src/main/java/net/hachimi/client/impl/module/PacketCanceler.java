package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CraftRequestC2SPacket;
import net.minecraft.network.packet.c2s.play.CreativeInventoryActionC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;

public class PacketCanceler extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;

   public PacketCanceler() {
      super("PacketCanceler", "Cancels packets when sending to server", COMBATMISCEnum.EXPLOITS);
      Boolean var141 = false;
      BooleanConfig var54 = new BooleanConfig("PlayerMove", "Cancels the PlayerMoveC2SPacket packet", var141);
      Config var25 = this.register(var54);
      this.config1 = var25;
      Boolean var145 = false;
      BooleanConfig var55 = new BooleanConfig("PlayerInput", "Cancels the PlayerInputC2SPacket packet", var145);
      Config var27 = this.register(var55);
      this.config2 = var27;
      Boolean var149 = false;
      BooleanConfig var56 = new BooleanConfig("PlayerInteractBlock", "Cancels the PlayerInteractBlockC2SPacket packet", var149);
      Config var29 = this.register(var56);
      this.config6 = var29;
      Boolean var153 = false;
      BooleanConfig var57 = new BooleanConfig("PlayerInteractEntity", "Cancels the PlayerInteractEntityC2SPacket packet", var153);
      Config var31 = this.register(var57);
      this.config7 = var31;
      Boolean var157 = false;
      BooleanConfig var58 = new BooleanConfig("PlayerInteractItem", "Cancels the PlayerInteractItemC2SPacket packet", var157);
      Config var33 = this.register(var58);
      this.config8 = var33;
      Boolean var161 = false;
      BooleanConfig var59 = new BooleanConfig("CraftRequest", "Cancels the CraftRequestSlotC2SPacket packet", var161);
      Config var35 = this.register(var59);
      this.config9 = var35;
      Boolean var165 = false;
      BooleanConfig var60 = new BooleanConfig("UpdateSelectedSlot", "Cancels the UpdateSelectedSlotC2SPacket packet", var165);
      Config var37 = this.register(var60);
      this.config10 = var37;
      Boolean var169 = false;
      BooleanConfig var61 = new BooleanConfig("ClickSlot", "Cancels the ClickSlotC2SPacket packet", var169);
      Config var39 = this.register(var61);
      this.config11 = var39;
      Boolean var173 = false;
      BooleanConfig var62 = new BooleanConfig("PickFromInventory", "Cancels the PickFromInventoryC2SPacket packet", var173);
      Config var41 = this.register(var62);
      this.config12 = var41;
      Boolean var177 = false;
      BooleanConfig var63 = new BooleanConfig("CreativeInventoryAction", "Cancels the CreativeInventoryActionC2SPacket packet", var177);
      Config var43 = this.register(var63);
      this.config13 = var43;
      Boolean var181 = false;
      BooleanConfig var64 = new BooleanConfig("HandSwing", "Cancels the HandSwingC2SPacket packet", var181);
      Config var45 = this.register(var64);
      this.config14 = var45;
      Boolean var185 = false;
      BooleanConfig var65 = new BooleanConfig("TeleportConfirm", "Cancels the TeleportConfirmC2SPacket packet", var185);
      Config var47 = this.register(var65);
      this.config15 = var47;
      Boolean var189 = false;
      BooleanConfig var66 = new BooleanConfig("KeepAlive", "Cancels the KeepAliveC2SPacket packet", var189);
      Config var49 = this.register(var66);
      this.config16 = var49;
      Boolean var193 = false;
      BooleanConfig var67 = new BooleanConfig("CommonPong", "Cancels the CommonPongC2SPacket packet", var193);
      Config var51 = this.register(var67);
      this.config17 = var51;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      label171: {
         label170: {
            label174: {
               label168: {
                  label175: {
                     label166: {
                        label176: {
                           label164: {
                              label177: {
                                 label162: {
                                    label178: {
                                       label160: {
                                          label179: {
                                             label158: {
                                                label180: {
                                                   label156: {
                                                      label181: {
                                                         label154: {
                                                            label182: {
                                                               label152: {
                                                                  label183: {
                                                                     label150: {
                                                                        label184: {
                                                                           if (var1.getPacket417() instanceof PlayerMoveC2SPacket) {
                                                                              if (this.config1.getValue()) {
                                                                                 var1.cancel();
                                                                                 return;
                                                                              }

                                                                              ClientConnectionSendImmediatelyEvent var11 = var1;
                                                                              Packet var12 = var11.getPacket417();
                                                                              boolean var13 = var12 instanceof PlayerInputC2SPacket;
                                                                              if (!var13) {
                                                                                 break label184;
                                                                              }
                                                                           } else {
                                                                              ClientConnectionSendImmediatelyEvent var113 = var1;
                                                                              Packet var114 = var113.getPacket417();
                                                                              boolean var115 = var114 instanceof PlayerInputC2SPacket;
                                                                              if (!var115) {
                                                                                 break label184;
                                                                              }
                                                                           }

                                                                           if (this.config2.getValue()) {
                                                                              var1.cancel();
                                                                              return;
                                                                           }

                                                                           ClientConnectionSendImmediatelyEvent var20 = var1;
                                                                           Packet var21 = var20.getPacket417();
                                                                           boolean var22 = var21 instanceof PlayerInteractBlockC2SPacket;
                                                                           if (!var22) {
                                                                              break label183;
                                                                           }
                                                                           break label150;
                                                                        }

                                                                        ClientConnectionSendImmediatelyEvent var116 = var1;
                                                                        Packet var117 = var116.getPacket417();
                                                                        boolean var118 = var117 instanceof PlayerInteractBlockC2SPacket;
                                                                        if (!var118) {
                                                                           break label183;
                                                                        }
                                                                     }

                                                                     if (this.config6.getValue()) {
                                                                        var1.cancel();
                                                                        return;
                                                                     }

                                                                     ClientConnectionSendImmediatelyEvent var29 = var1;
                                                                     Packet var30 = var29.getPacket417();
                                                                     boolean var31 = var30 instanceof PlayerInteractEntityC2SPacket;
                                                                     if (!var31) {
                                                                        break label182;
                                                                     }
                                                                     break label152;
                                                                  }

                                                                  ClientConnectionSendImmediatelyEvent var119 = var1;
                                                                  Packet var120 = var119.getPacket417();
                                                                  boolean var121 = var120 instanceof PlayerInteractEntityC2SPacket;
                                                                  if (!var121) {
                                                                     break label182;
                                                                  }
                                                               }

                                                               if (this.config7.getValue()) {
                                                                  var1.cancel();
                                                                  return;
                                                               }

                                                               ClientConnectionSendImmediatelyEvent var38 = var1;
                                                               Packet var39 = var38.getPacket417();
                                                               boolean var40 = var39 instanceof PlayerInteractItemC2SPacket;
                                                               if (!var40) {
                                                                  break label181;
                                                               }
                                                               break label154;
                                                            }

                                                            ClientConnectionSendImmediatelyEvent var122 = var1;
                                                            Packet var123 = var122.getPacket417();
                                                            boolean var124 = var123 instanceof PlayerInteractItemC2SPacket;
                                                            if (!var124) {
                                                               break label181;
                                                            }
                                                         }

                                                         if (this.config8.getValue()) {
                                                            var1.cancel();
                                                            return;
                                                         }

                                                         ClientConnectionSendImmediatelyEvent var47 = var1;
                                                         Packet var48 = var47.getPacket417();
                                                         boolean var49 = var48 instanceof CraftRequestC2SPacket;
                                                         if (!var49) {
                                                            break label180;
                                                         }
                                                         break label156;
                                                      }

                                                      ClientConnectionSendImmediatelyEvent var125 = var1;
                                                      Packet var126 = var125.getPacket417();
                                                      boolean var127 = var126 instanceof CraftRequestC2SPacket;
                                                      if (!var127) {
                                                         break label180;
                                                      }
                                                   }

                                                   if (this.config9.getValue()) {
                                                      var1.cancel();
                                                      return;
                                                   }

                                                   ClientConnectionSendImmediatelyEvent var56 = var1;
                                                   Packet var57 = var56.getPacket417();
                                                   boolean var58 = var57 instanceof UpdateSelectedSlotC2SPacket;
                                                   if (!var58) {
                                                      break label179;
                                                   }
                                                   break label158;
                                                }

                                                ClientConnectionSendImmediatelyEvent var128 = var1;
                                                Packet var129 = var128.getPacket417();
                                                boolean var130 = var129 instanceof UpdateSelectedSlotC2SPacket;
                                                if (!var130) {
                                                   break label179;
                                                }
                                             }

                                             if (this.config10.getValue()) {
                                                var1.cancel();
                                                return;
                                             }

                                             ClientConnectionSendImmediatelyEvent var65 = var1;
                                             Packet var66 = var65.getPacket417();
                                             boolean var67 = var66 instanceof ClickSlotC2SPacket;
                                             if (!var67) {
                                                break label178;
                                             }
                                             break label160;
                                          }

                                          ClientConnectionSendImmediatelyEvent var131 = var1;
                                          Packet var132 = var131.getPacket417();
                                          boolean var133 = var132 instanceof ClickSlotC2SPacket;
                                          if (!var133) {
                                             break label178;
                                          }
                                       }

                                       if (this.config11.getValue()) {
                                          var1.cancel();
                                          return;
                                       }

                                       ClientConnectionSendImmediatelyEvent var74 = var1;
                                       Packet var75 = var74.getPacket417();
                                       boolean var76 = var75 instanceof PickFromInventoryC2SPacket;
                                       if (!var76) {
                                          break label177;
                                       }
                                       break label162;
                                    }

                                    ClientConnectionSendImmediatelyEvent var134 = var1;
                                    Packet var135 = var134.getPacket417();
                                    boolean var136 = var135 instanceof PickFromInventoryC2SPacket;
                                    if (!var136) {
                                       break label177;
                                    }
                                 }

                                 if (this.config12.getValue()) {
                                    var1.cancel();
                                    return;
                                 }

                                 ClientConnectionSendImmediatelyEvent var83 = var1;
                                 Packet var84 = var83.getPacket417();
                                 boolean var85 = var84 instanceof CreativeInventoryActionC2SPacket;
                                 if (!var85) {
                                    break label176;
                                 }
                                 break label164;
                              }

                              ClientConnectionSendImmediatelyEvent var137 = var1;
                              Packet var138 = var137.getPacket417();
                              boolean var139 = var138 instanceof CreativeInventoryActionC2SPacket;
                              if (!var139) {
                                 break label176;
                              }
                           }

                           if (this.config13.getValue()) {
                              var1.cancel();
                              return;
                           }

                           ClientConnectionSendImmediatelyEvent var92 = var1;
                           Packet var93 = var92.getPacket417();
                           boolean var94 = var93 instanceof HandSwingC2SPacket;
                           if (!var94) {
                              break label175;
                           }
                           break label166;
                        }

                        ClientConnectionSendImmediatelyEvent var140 = var1;
                        Packet var141 = var140.getPacket417();
                        boolean var142 = var141 instanceof HandSwingC2SPacket;
                        if (!var142) {
                           break label175;
                        }
                     }

                     if (this.config14.getValue()) {
                        var1.cancel();
                        return;
                     }

                     ClientConnectionSendImmediatelyEvent var101 = var1;
                     Packet var102 = var101.getPacket417();
                     boolean var103 = var102 instanceof TeleportConfirmC2SPacket;
                     if (!var103) {
                        break label174;
                     }
                     break label168;
                  }

                  ClientConnectionSendImmediatelyEvent var143 = var1;
                  Packet var144 = var143.getPacket417();
                  boolean var145 = var144 instanceof TeleportConfirmC2SPacket;
                  if (!var145) {
                     break label174;
                  }
               }

               if (this.config15.getValue()) {
                  var1.cancel();
                  return;
               }

               ClientConnectionSendImmediatelyEvent var110 = var1;
               Packet var111 = var110.getPacket417();
               boolean var112 = var111 instanceof KeepAliveC2SPacket;
               if (!var112) {
                  break label171;
               }
               break label170;
            }

            ClientConnectionSendImmediatelyEvent var146 = var1;
            Packet var147 = var146.getPacket417();
            boolean var148 = var147 instanceof KeepAliveC2SPacket;
            if (!var148) {
               break label171;
            }
         }

         if (this.config16.getValue()) {
            var1.cancel();
            return;
         }
      }

      if (var1.getPacket417() instanceof CommonPongC2SPacket && this.config17.getValue()) {
         var1.cancel();
      }
   }
}
