package net.hachimi.client.impl.module;

import java.time.Instant;
import java.util.BitSet;
import java.util.Optional;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper104;
import net.hachimi.client.util.Helper89;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.encryption.NetworkEncryptionUtils.SecureRandomUtil;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.message.LastSeenMessageList.Acknowledgment;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.text.Text;

public class AutoLog extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Integer> config8;
   Config<Boolean> config9;
   Config<Float> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Integer> config13;
   Config<Boolean> config14;
   private final Interface31 interface31;
   private static final String a = "[AutoLog] Your current altitude is";

   public AutoLog() {
      super("AutoLog", "Automatically disconnects from server during combat", COMBATMISCEnum.COMBAT);
      Float var118 = 0.1F;
      Float var160 = 5.0F;
      Float var177 = 19.0F;
      NumberConfig var49 = new NumberConfig<>("Health", "Disconnects when player reaches this health", var118, var160, var177);
      Config var25 = this.register(var49);
      this.config1 = var25;
      Boolean var122 = true;
      BooleanConfig var50 = new BooleanConfig("HealthTotems", "Totem check for health config", var122);
      Config var27 = this.register(var50);
      this.config2 = var27;
      Boolean var126 = false;
      BooleanConfig var51 = new BooleanConfig("OnRender", "Disconnects when a player enters render distance", var126);
      Config var29 = this.register(var51);
      this.config6 = var29;
      Boolean var130 = false;
      BooleanConfig var52 = new BooleanConfig("NoTotems", "Disconnects when player has no totems in the inventory", var130);
      Config var31 = this.register(var52);
      this.config7 = var31;
      Integer var134 = 0;
      Integer var166 = 1;
      Integer var179 = 5;
      NumberConfig var53 = new NumberConfig<>("Totems", "The number of totems before disconnecting", var134, var166, var179);
      Config var33 = this.register(var53);
      this.config8 = var33;
      Boolean var138 = false;
      BooleanConfig var54 = new BooleanConfig("SpawnInvincibility", "Accounts for spawn invincibility for logout", var138);
      Config var35 = this.register(var54);
      this.config9 = var35;
      Float var142 = 0.1F;
      Float var170 = 2.9F;
      Float var181 = 5.0F;
      NumberConfig var55 = new NumberConfig<>("InvincibilityTime", "The spawn invincibility time ", var142, var170, var181, () -> this.config9.getValue());
      Config var37 = this.register(var55);
      this.config10 = var37;
      Boolean var146 = false;
      BooleanConfig var56 = new BooleanConfig("IllegalDisconnect", "Disconnects from the server using invalid packets", var146);
      Config var39 = this.register(var56);
      this.config11 = var39;
      Boolean var150 = false;
      BooleanConfig var57 = new BooleanConfig("YCheck", "Disconnects when player current altitude is lower than the set value", var150);
      Config var41 = this.register(var57);
      this.config12 = var41;
      Integer var154 = -100;
      Integer var175 = 0;
      Integer var183 = 500;
      NumberConfig var58 = new NumberConfig<>("MinY", "The number of height before disconnecting", var154, var175, var183);
      Config var43 = this.register(var58);
      this.config13 = var43;
      Boolean var158 = true;
      BooleanConfig var59 = new BooleanConfig("AutoDisable", "Automatically disables", var158);
      Config var45 = this.register(var59);
      this.config14 = var45;
      Helper98 var46 = new Helper98();
      this.interface31 = var46;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var11 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var11 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            int var9;
            boolean var56;
            float var151;
            label79: {
               label78: {
                  label77: {
                     label86: {
                        label75: {
                           label87: {
                              if (this.config9.getValue()) {
                                 Interface31 var22 = this.interface31;
                                 Float var81 = this.config10.getValue() * 1000.0F;
                                 if (!var22.method1912(var81)) {
                                    return;
                                 }

                                 AutoLog var24 = this;
                                 Config var25 = var24.config12;
                                 Object var26 = var25.getValue();
                                 Boolean var27 = (Boolean)var26;
                                 boolean var28 = var27;
                                 if (!var28) {
                                    break label87;
                                 }
                              } else {
                                 AutoLog var152 = this;
                                 Config var153 = var152.config12;
                                 Object var154 = var153.getValue();
                                 Boolean var155 = (Boolean)var154;
                                 boolean var156 = var155;
                                 if (!var156) {
                                    break label87;
                                 }
                              }

                              double var31 = MINECRAFTCLIENT.player.getY();
                              double var116 = this.config13.getValue().intValue();
                              if (var31 < var116) {
                                 String var110 = a + MINECRAFTCLIENT.player.getY();
                                 Object[] var131 = new Object[0];
                                 this.method1107(var110, var131);
                                 return;
                              }

                              AutoLog var34 = this;
                              Config var35 = var34.config6;
                              Object var36 = var35.getValue();
                              Boolean var37 = (Boolean)var36;
                              boolean var38 = var37;
                              if (!var38) {
                                 break label86;
                              }
                              break label75;
                           }

                           AutoLog var157 = this;
                           Config var158 = var157.config6;
                           Object var159 = var158.getValue();
                           Boolean var160 = (Boolean)var159;
                           boolean var161 = var160;
                           if (!var161) {
                              break label86;
                           }
                        }

                        Optional var44 = MINECRAFTCLIENT.world.getPlayers().stream().filter(var1x -> {
                           ClientPlayerEntity var9x = MINECRAFTCLIENT.player;
                           if (var1x != var9x) {
                              MsgManager var4 = Managers.msgManager;
                              Text var11x = var1x.getName();
                              if (!var4.method567(var11x)) {
                                 boolean var8x;
                                 if (!(var1x instanceof Helper89)) {
                                    var8x = true;
                                 } else {
                                    var8x = false;
                                 }

                                 return var8x;
                              }
                           }

                           return false;
                        }).findFirst();
                        Object var84 = null;
                        AbstractClientPlayerEntity var8 = (AbstractClientPlayerEntity)var44.orElse(var84);
                        if (var8 != null) {
                           Object[] var120 = new Object[1];
                           String var140 = var8.getName().getString();
                           var120[0] = var140;
                           this.method1107("[AutoLog] %s came into render distance.", var120);
                           return;
                        }

                        MinecraftClient var49 = MINECRAFTCLIENT;
                        ClientPlayerEntity var50 = var49.player;
                        float var51 = var50.getHealth();
                        MinecraftClient var87 = MINECRAFTCLIENT;
                        ClientPlayerEntity var88 = var87.player;
                        float var89 = var88.getAbsorptionAmount();
                        float var52 = var51 + var89;
                        var151 = var52;
                        Item var53 = Items.TOTEM_OF_UNDYING;
                        int var54 = Helper104.method906(var53);
                        var9 = var54;
                        int var55 = var9;
                        AutoLog var90 = this;
                        Config var91 = var90.config8;
                        Object var92 = var91.getValue();
                        Integer var93 = (Integer)var92;
                        int var94 = var93;
                        if (var55 <= var94) {
                           break label78;
                        }
                        break label77;
                     }

                     MinecraftClient var162 = MINECRAFTCLIENT;
                     ClientPlayerEntity var163 = var162.player;
                     float var164 = var163.getHealth();
                     MinecraftClient var170 = MINECRAFTCLIENT;
                     ClientPlayerEntity var171 = var170.player;
                     float var172 = var171.getAbsorptionAmount();
                     float var165 = var164 + var172;
                     var151 = var165;
                     Item var166 = Items.TOTEM_OF_UNDYING;
                     int var167 = Helper104.method906(var166);
                     var9 = var167;
                     int var168 = var9;
                     AutoLog var173 = this;
                     Config var174 = var173.config8;
                     Object var175 = var174.getValue();
                     Integer var176 = (Integer)var175;
                     int var177 = var176;
                     if (var168 <= var177) {
                        break label78;
                     }
                  }

                  var56 = false;
                  break label79;
               }

               var56 = true;
            }

            boolean var10 = var56;
            float var57 = var151;
            float var99 = this.config1.getValue();
            if (var57 <= var99) {
               if (!this.config2.getValue()) {
                  Object[] var123 = new Object[1];
                  Integer var143 = (int)var151;
                  var123[0] = var143;
                  this.method1107("[AutoLog] logged out with %d hearts remaining.", var123);
                  return;
               }

               if (var10) {
                  Object[] var126 = new Object[2];
                  Integer var145 = var9;
                  var126[0] = var145;
                  Integer var148 = (int)var151;
                  var126[1] = var148;
                  this.method1107("[AutoLog] logged out with %d totems and %d hearts remaining.", var126);
                  return;
               }

               boolean var67 = var10;
               if (!var67) {
                  return;
               }
            } else {
               boolean var169 = var10;
               if (!var169) {
                  return;
               }
            }

            if (this.config7.getValue()) {
               Object[] var129 = new Object[1];
               Integer var150 = var9;
               var129[0] = var150;
               this.method1107("[AutoLog] logged out with %d totems remaining.", var129);
            }
         }
      }
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.interface31.execute1919();
   }

   private void method1107(String var1, Object... var2) {
      if (this.config11.getValue()) {
         SingleplayerManager var17 = Managers.singleplayerManager;
         Instant var49 = Instant.now();
         long var50 = SecureRandomUtil.nextLong();
         Object var8 = null;
         BitSet var11 = new BitSet(2);
         Acknowledgment var9 = new Acknowledgment(1, var11);
         ChatMessageC2SPacket var4 = new ChatMessageC2SPacket("§", var49, var50, (MessageSignatureData)var8, var9);
         var17.setValue612(var4);
         if (this.config14.getValue()) {
            this.execute53();
         }
      } else if (MINECRAFTCLIENT.getNetworkHandler() == null) {
         MINECRAFTCLIENT.world.disconnect();
         if (this.config14.getValue()) {
            this.execute53();
         }
      } else {
         String var52 = String.format(var1, var2);
         ClientConnection var30 = MINECRAFTCLIENT.getNetworkHandler().getConnection();
         Text var47 = Text.of(var52);
         var30.disconnect(var47);
         if (this.config14.getValue()) {
            this.execute53();
         }
      }
   }
}
