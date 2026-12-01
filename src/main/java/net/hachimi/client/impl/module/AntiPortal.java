package net.hachimi.client.impl.module;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NETHEROVERWORLDEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AntiPortal extends Toggle {
   Interface31 interface31;
   private final Config<Boolean> config1;
   Config<NETHEROVERWORLDEnum> config2;
   Config<Integer> config6;
   Config<Boolean> config7;
   Config<ScreenHotbarEnum> config8;
   Config<NormalPacketEnum6> config9;

   public AntiPortal() {
      super("AntiPortal", "Say go fuck your self to portals", COMBATMISCEnum.MISC);
      Helper98 var18 = new Helper98();
      this.interface31 = var18;
      Boolean var72 = false;
      BooleanConfig var33 = new BooleanConfig("1.21", "No need toggle this", var72);
      Config var20 = this.register(var33);
      this.config1 = var20;
      NETHEROVERWORLDEnum var75 = NETHEROVERWORLDEnum.OVERWORLD;
      NETHEROVERWORLDEnum[] var91 = NETHEROVERWORLDEnum.values();
      EnumConfig var34 = new EnumConfig<>("World", "Working in the specified world", var75, var91);
      Config var22 = this.register(var34);
      this.config2 = var22;
      Integer var79 = 0;
      Integer var94 = 1000;
      Integer var100 = 5000;
      NumberConfig var35 = new NumberConfig<>("Delay", "Delay between placements (ms)", var79, var94, var100);
      Config var24 = this.register(var35);
      this.config6 = var24;
      Boolean var83 = true;
      BooleanConfig var36 = new BooleanConfig("Rotate", "Look at placement when its being placed", var83);
      Config var26 = this.register(var36);
      this.config7 = var26;
      ScreenHotbarEnum var86 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var97 = ScreenHotbarEnum.values();
      EnumConfig var37 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var86, var97);
      Config var28 = this.register(var37);
      this.config8 = var28;
      NormalPacketEnum6 var89 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var99 = NormalPacketEnum6.values();
      EnumConfig var38 = new EnumConfig<>("Swing", "Swing side for block interaction", var89, var99);
      Config var30 = this.register(var38);
      this.config9 = var30;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Interface31 var18 = this.interface31;
            Number var98 = this.config6.getValue();
            if (var18.method1912(var98)) {
               if (MINECRAFTCLIENT.player.isOnGround()) {
                  Helper112 var6;
                  switch ((NETHEROVERWORLDEnum)this.config2.getValue()) {
                     case NETHER:
                        RegistryKey var95 = MINECRAFTCLIENT.world.getRegistryKey();
                        RegistryKey var117 = World.NETHER;
                        if (var95 != var117) {
                           return;
                        }
                     default:
                        Item var127 = Items.WATER_BUCKET;
                        AntiPortal var128 = this;
                        Config var133 = var128.config8;
                        Object var134 = var133.getValue();
                        ScreenHotbarEnum var135 = (ScreenHotbarEnum)var134;
                        Helper112 var129 = new Helper112(var127, var135);
                        Helper112 var130 = var129.getHelper1121968();
                        var6 = var130;
                        Helper112 var131 = var6;
                        boolean var132 = var131.isFlag84();
                        if (!var132) {
                           return;
                        }
                        break;
                     case OVERWORLD:
                        RegistryKey var30 = MINECRAFTCLIENT.world.getRegistryKey();
                        RegistryKey var99 = World.OVERWORLD;
                        if (var30 != var99) {
                           return;
                        }

                        Item var4 = Items.WATER_BUCKET;
                        AntiPortal var5 = this;
                        Config var122 = var5.config8;
                        Object var123 = var122.getValue();
                        ScreenHotbarEnum var124 = (ScreenHotbarEnum)var123;
                        Helper112 var31 = new Helper112(var4, var124);
                        Helper112 var32 = var31.getHelper1121968();
                        var6 = var32;
                        Helper112 var33 = var6;
                        boolean var34 = var33.isFlag84();
                        if (!var34) {
                           return;
                        }
                  }

                  for (BlockPos var8 : Helper137.method1202(MINECRAFTCLIENT.player.getBoundingBox())) {
                     ClientWorld var46 = MINECRAFTCLIENT.world;
                     BlockPos var100 = var8;
                     BlockState var48 = var46.getBlockState(var100);
                     Block var101 = Blocks.NETHER_PORTAL;
                     if (var48.isOf(var101)) {
                        BlockPos var10 = var8.down();
                        ClientWorld var53 = MINECRAFTCLIENT.world;
                        BlockPos var102 = var10;
                        BlockState var54 = var53.getBlockState(var102);
                        Block var103 = Blocks.OBSIDIAN;
                        if (var54.isOf(var103)) {
                           int var11 = Managers.manager6.method77();
                           Helper112 var58 = var6;
                           int var104 = var11;
                           var58.setValue83(var104);
                           float[] var12 = Helper110.method1962(var8.toBottomCenterPos());
                           Manager8 var62 = Managers.manager8;
                           float var106 = var12[0];
                           float var120 = var12[1];
                           var62.method682(var106, var120);
                           if (this.config1.getValue()) {
                              float[] var13 = var12;
                              Managers.singleplayerManager.setValue614(var1x -> method1285(var13, var1x));
                           } else {
                              if (this.config7.getValue()) {
                                 float var85 = var12[0];
                                 float var114 = var12[1];
                                 Helper110.method755(var85, var114);
                              }

                              float[] var126 = var12;
                              Managers.singleplayerManager.setValue614(var1x -> method1284(var126, var1x));
                              if (this.config7.getValue()) {
                                 Helper110.execute52();
                              }
                           }

                           NormalPacketEnum6 var73 = this.config9.getValue();
                           Hand var109 = Hand.MAIN_HAND;
                           var73.swing(var109);
                           ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).hookSetItemUseCooldown(4);
                           Helper112 var76 = var6;
                           int var111 = var11;
                           var76.setValue199(var111);
                           this.interface31.execute1919();
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static Packet<ServerPlayPacketListener> method1284(float[] var0, int var1) {
      Hand var3 = Hand.MAIN_HAND;
      float var8 = var0[0];
      float var10 = var0[1];
      return new PlayerInteractItemC2SPacket(var3, var1, var8, var10);
   }

   static Packet<ServerPlayPacketListener> method1285(float[] var0, int var1) {
      Hand var3 = Hand.MAIN_HAND;
      float var8 = var0[0];
      float var10 = var0[1];
      return new PlayerInteractItemC2SPacket(var3, var1, var8, var10);
   }
}
