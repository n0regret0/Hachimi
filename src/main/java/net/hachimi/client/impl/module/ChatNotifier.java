package net.hachimi.client.impl.module;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.UUID;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.ClientWorldAddEntityEvent;
import net.hachimi.client.impl.event.ClientWorldRemoveEntityEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.manager.Manager13;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper89;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Action;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.sound.SoundEvent;

public class ChatNotifier extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;

   public ChatNotifier() {
      super("ChatNotifier", "Notifies in chat", COMBATMISCEnum.MISC);
      Boolean var87 = true;
      BooleanConfig var36 = new BooleanConfig("TotemPop", "Notifies in chat when a player pops a totem", var87);
      Config var19 = this.register(var36);
      this.config1 = var19;
      Boolean var91 = false;
      BooleanConfig var37 = new BooleanConfig("Sounds", "Plays sound when player enters visual range", var91);
      Config var21 = this.register(var37);
      this.config2 = var21;
      Boolean var95 = false;
      BooleanConfig var38 = new BooleanConfig("VisualRange", "Notifies in chat when player enters visual range", var95);
      Config var23 = this.register(var38);
      this.config6 = var23;
      Boolean var99 = false;
      BooleanConfig var39 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var99);
      Config var25 = this.register(var39);
      this.config7 = var25;
      Boolean var103 = false;
      BooleanConfig var40 = new BooleanConfig("Join", "Notifies in chat when a player joins", var103);
      Config var27 = this.register(var40);
      this.config8 = var27;
      Boolean var107 = false;
      BooleanConfig var41 = new BooleanConfig("Leave", "Notifies in chat when a player leaves", var107);
      Config var29 = this.register(var41);
      this.config9 = var29;
      Boolean var111 = false;
      BooleanConfig var42 = new BooleanConfig("Friends", "Notifies for friends", var111);
      Config var31 = this.register(var42);
      this.config10 = var31;
      Boolean var115 = false;
      BooleanConfig var43 = new BooleanConfig("Grim", "Notifies you if the server you join is running Grim", var115);
      Config var33 = this.register(var43);
      this.config11 = var33;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof EntityStatusS2CPacket var5 && var5.getStatus() == 35 && this.config1.getValue()) {
               EntityStatusS2CPacket var28 = var5;
               ClientWorld var125 = MINECRAFTCLIENT.world;
               Entity var157 = var28.getEntity(var125);
               if (!(var157 instanceof LivingEntity)) {
                  return;
               }

               Manager13 var32 = Managers.manager13;
               Entity var126 = var157;
               int var7 = var32.method582(var126);
               String var8 = var157.getName().getString();
               MsgManager var37 = Managers.msgManager;
               String var127 = var8;
               boolean var9 = var37.method56(var127);
               if (var9) {
                  if (!this.config10.getValue()) {
                     return;
                  }

                  Entity var45 = var157;
                  MinecraftClient var128 = MINECRAFTCLIENT;
                  ClientPlayerEntity var129 = var128.player;
                  if (var45 == var129) {
                     return;
                  }
               } else {
                  Entity var165 = var157;
                  MinecraftClient var167 = MINECRAFTCLIENT;
                  ClientPlayerEntity var168 = var167.player;
                  if (var165 == var168) {
                     return;
                  }
               }

               String var122;
               if (var9) {
                  var122 = "§g";
               } else {
                  var122 = "§7";
               }

               String var131 = var8;
               int var148 = var7;
               String var48 = var122 + var131 + "§f popped §s" + var148 + "§f totems";
               int var133 = var157.hashCode();
               HachimiHelper2.method546(var48, var133);
            }

            if (var1.getPacket417() instanceof PlayerListS2CPacket var155 && this.config8.getValue()) {
               EnumSet var61 = var155.getActions();
               Action var134 = Action.ADD_PLAYER;
               if (!var61.contains(var134)) {
                  return;
               }

               if (MINECRAFTCLIENT.player.age < 20) {
                  return;
               }

               var155.getEntries().stream().filter(var0 -> {
                  boolean var4;
                  if (var0 != null) {
                     if (var0.profile() != null) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }
                  } else {
                     var4 = false;
                  }

                  return var4;
               }).filter(var0 -> {
                  if (var0.profile().getName() != null) {
                     if (!var0.profile().getName().isEmpty()) {
                        return true;
                     }

                     Entry var8x = var0;
                     GameProfile var9x = var8x.profile();
                     UUID var10x = var9x.getId();
                     if (var10x != null) {
                        return true;
                     }
                  } else {
                     Entry var12 = var0;
                     GameProfile var13 = var12.profile();
                     UUID var14 = var13.getId();
                     if (var14 != null) {
                        return true;
                     }
                  }

                  return false;
               }).forEach(var1x -> {
                  String var5x = var1x.profile().getName();
                  if (var5x != null) {
                     String var22;
                     label22: {
                        label21: {
                           MsgManager var10x = Managers.msgManager;
                           String var3 = var5x;
                           boolean var6 = var10x.method56(var3);
                           if (!this.config10.getValue()) {
                              if (var6) {
                                 return;
                              }

                              boolean var18 = var6;
                              if (var18) {
                                 break label21;
                              }
                           } else {
                              boolean var27 = var6;
                              if (var27) {
                                 break label21;
                              }
                           }

                           var22 = "§7";
                           break label22;
                        }

                        var22 = "§g";
                     }

                     String var24 = var5x;
                     String var20 = var22 + var24 + "§f has joined the server";
                     int var26 = var5x.hashCode();
                     HachimiHelper2.method546(var20, var26);
                  }
               });
            }

            if (var1.getPacket417() instanceof PlayerRemoveS2CPacket var156) {
               if (this.config9.getValue()) {
                  if (MINECRAFTCLIENT.getNetworkHandler() == null) {
                     return;
                  }

                  for (UUID var161 : var156.profileIds()) {
                     String var162 = null;
                     Collection<PlayerListEntry> var151 = MINECRAFTCLIENT.getNetworkHandler().getPlayerList();

                     for (PlayerListEntry var10 : new ArrayList<>(var151)) {
                        if (var10 != null) {
                           GameProfile var11 = var10.getProfile();
                           UUID var117 = var11.getId();
                           UUID var146 = var161;
                           if (var117.equals(var146)) {
                              var162 = var11.getName();
                           }
                        }
                     }

                     if (var162 != null) {
                        String var123;
                        label96: {
                           label95: {
                              MsgManager var98 = Managers.msgManager;
                              String var140 = var162;
                              boolean var164 = var98.method56(var140);
                              if (!this.config10.getValue()) {
                                 if (var164) {
                                    return;
                                 }

                                 boolean var106 = var164;
                                 if (var106) {
                                    break label95;
                                 }
                              } else {
                                 boolean var166 = var164;
                                 if (var166) {
                                    break label95;
                                 }
                              }

                              var123 = "§7";
                              break label96;
                           }

                           var123 = "§g";
                        }

                        String var142 = var162;
                        String var108 = var123 + var142 + "§f has left the server";
                        int var144 = var162.hashCode();
                        HachimiHelper2.method546(var108, var144);
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientWorldAddEntityEvent(ClientWorldAddEntityEvent var1) {
      if (this.config6.getValue() && var1.getEntity350() instanceof PlayerEntity var6) {
         if (!(var1.getEntity350() instanceof Helper89)) {
            String var61 = var1.getEntity350().getName().getString();
            MsgManager var26 = Managers.msgManager;
            String var3 = var61;
            boolean var8 = var26.method56(var3);
            if (var8) {
               if (!this.config10.getValue()) {
                  return;
               }

               ClientWorldAddEntityEvent var34 = var1;
               Entity var35 = var34.getEntity350();
               MinecraftClient var52 = MINECRAFTCLIENT;
               ClientPlayerEntity var53 = var52.player;
               if (var35 == var53) {
                  return;
               }
            } else {
               ClientWorldAddEntityEvent var62 = var1;
               Entity var63 = var62.getEntity350();
               MinecraftClient var70 = MINECRAFTCLIENT;
               ClientPlayerEntity var71 = var70.player;
               if (var63 == var71) {
                  return;
               }
            }

            if (!var61.equalsIgnoreCase("ShaderPlayer")) {
               if (this.config7.getValue()) {
                  if (Helper149.method2227(var6)) {
                     return;
                  }

                  MinecraftClient var45 = MINECRAFTCLIENT;
                  boolean var56 = var8;
                  String var59 = var61;
                  PlayerEntity var60 = var6;
                  Runnable var57 = () -> {
                     String var9;
                     if (var56) {
                        var9 = "§g";
                     } else {
                        var9 = "§7";
                     }

                     String var19 = var9;
                     String var7 = "§s[VisualRange] " + var19 + var59 + "§f entered your visual range";
                     int var12 = var60.hashCode();
                     HachimiHelper2.method1845(var7, var12);
                  };
                  var45.executeSync(var57);
                  ChatNotifier var46 = this;
                  Config var47 = var46.config2;
                  Object var48 = var47.getValue();
                  Boolean var49 = (Boolean)var48;
                  boolean var50 = var49;
                  if (!var50) {
                     return;
                  }
               } else {
                  MinecraftClient var64 = MINECRAFTCLIENT;
                  boolean var72 = var8;
                  String var74 = var61;
                  PlayerEntity var75 = var6;
                  Runnable var73 = () -> {
                     String var9;
                     if (var72) {
                        var9 = "§g";
                     } else {
                        var9 = "§7";
                     }

                     String var19 = var9;
                     String var7 = "§s[VisualRange] " + var19 + var74 + "§f entered your visual range";
                     int var12 = var75.hashCode();
                     HachimiHelper2.method1845(var7, var12);
                  };
                  var64.executeSync(var73);
                  ChatNotifier var65 = this;
                  Config var66 = var65.config2;
                  Object var67 = var66.getValue();
                  Boolean var68 = (Boolean)var67;
                  boolean var69 = var68;
                  if (!var69) {
                     return;
                  }
               }

               HachimiclientManager var51 = Managers.hachimiclientManager;
               SoundEvent var58 = HachimiclientManager.SOUNDEVENT3;
               var51.setValue737(var58);
            }
         }
      }
   }

   @EventListener
   public void onClientWorldRemoveEntityEvent(ClientWorldRemoveEntityEvent var1) {
      if (this.config6.getValue() && var1.getEntity350() instanceof PlayerEntity var6) {
         if (!(var1.getEntity350() instanceof Helper89)) {
            String var54 = var1.getEntity350().getName().getString();
            MsgManager var26 = Managers.msgManager;
            String var3 = var54;
            boolean var8 = var26.method56(var3);
            if (var8) {
               if (!this.config10.getValue()) {
                  return;
               }

               ClientWorldRemoveEntityEvent var34 = var1;
               Entity var35 = var34.getEntity350();
               MinecraftClient var46 = MINECRAFTCLIENT;
               ClientPlayerEntity var47 = var46.player;
               if (var35 == var47) {
                  return;
               }
            } else {
               ClientWorldRemoveEntityEvent var55 = var1;
               Entity var56 = var55.getEntity350();
               MinecraftClient var58 = MINECRAFTCLIENT;
               ClientPlayerEntity var59 = var58.player;
               if (var56 == var59) {
                  return;
               }
            }

            if (!var54.equalsIgnoreCase("ShaderPlayer")) {
               if (!this.config7.getValue()) {
                  MinecraftClient var45 = MINECRAFTCLIENT;
                  boolean var50 = var8;
                  String var52 = var54;
                  PlayerEntity var53 = var6;
                  Runnable var51 = () -> {
                     String var7;
                     if (var50) {
                        var7 = "§g";
                     } else {
                        var7 = "§c";
                     }

                     String var19 = var7;
                     String var8x = "§s[VisualRange] " + var19 + var52 + "§f left your visual range";
                     int var12 = var53.hashCode();
                     HachimiHelper2.method1845(var8x, var12);
                  };
                  var45.executeSync(var51);
               } else if (!Helper149.method2227(var6)) {
                  MinecraftClient var57 = MINECRAFTCLIENT;
                  boolean var60 = var8;
                  String var62 = var54;
                  PlayerEntity var63 = var6;
                  Runnable var61 = () -> {
                     String var7;
                     if (var60) {
                        var7 = "§g";
                     } else {
                        var7 = "§c";
                     }

                     String var19 = var7;
                     String var8x = "§s[VisualRange] " + var19 + var62 + "§f left your visual range";
                     int var12 = var63.hashCode();
                     HachimiHelper2.method1845(var8x, var12);
                  };
                  var57.executeSync(var61);
               }
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      if (this.config1.getValue()) {
         Manager13 var12 = Managers.manager13;
         LivingEntity var34 = var1.getLivingEntity372();
         int var5 = var12.method582(var34);
         if (var5 != 0) {
            String var6 = var1.getLivingEntity372().getName().getString();
            MsgManager var19 = Managers.msgManager;
            String var35 = var6;
            boolean var7 = var19.method56(var35);
            if (var7) {
               if (!this.config10.getValue()) {
                  return;
               }

               MinecraftClient2TickPostEvent var27 = var1;
               LivingEntity var28 = var27.getLivingEntity372();
               MinecraftClient var36 = MINECRAFTCLIENT;
               ClientPlayerEntity var37 = var36.player;
               if (var28 == var37) {
                  return;
               }
            } else {
               MinecraftClient2TickPostEvent var45 = var1;
               LivingEntity var46 = var45.getLivingEntity372();
               MinecraftClient var47 = MINECRAFTCLIENT;
               ClientPlayerEntity var48 = var47.player;
               if (var46 == var48) {
                  return;
               }
            }

            String var33;
            if (var7) {
               var33 = "§g";
            } else {
               var33 = "§7";
            }

            String var39 = var6;
            int var44 = var5;
            String var31 = var33 + var39 + "§f died after popping §s" + var44 + "§f totems";
            int var42 = var1.getLivingEntity372().hashCode();
            HachimiHelper2.method546(var31, var42);
         }
      }
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      if (this.config11.getValue() && !MINECRAFTCLIENT.isInSingleplayer()) {
         if (Managers.manager9.isFlag84()) {
            HachimiHelper2.method546("This server is running GrimAC", 102);
         } else {
            HachimiHelper2.method546("This server is not running GrimAC", 102);
         }
      }
   }
}
