package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BlockWebEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.block.PistonBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Type;

public class AntiPiston extends Toggle {
   Config<BlockWebEnum> config1;
   Config<Double> config2;
   Config<ScreenHotbarEnum> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<LinesSidesEnum> config10;
   Config<Color> config11;
   Config<Color> config12;
   Config<Color> config13;
   Config<Color> config14;
   private final CopyOnWriteArrayList<BlockPos> copyOnWriteArrayList;
   private final CopyOnWriteArrayList<BlockPos> copyOnWriteArrayList15;

   public AntiPiston() {
      super("AntiPiston", "Blocks or cobwebs nearby pistons before they eject you", COMBATMISCEnum.COMBAT);
      BlockWebEnum var122 = BlockWebEnum.Block;
      BlockWebEnum[] var158 = BlockWebEnum.values();
      EnumConfig var54 = new EnumConfig<>("Mode", "How to answer piston threats", var122, var158);
      Config var29 = this.register(var54);
      this.config1 = var29;
      Double var127 = 1.0;
      Double var162 = 5.0;
      Double var182 = 6.0;
      NumberConfig var55 = new NumberConfig<>("PlaceRange", "Max placement range", var127, var162, var182);
      Config var31 = this.register(var55);
      this.config2 = var31;
      ScreenHotbarEnum var130 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var164 = ScreenHotbarEnum.values();
      EnumConfig var56 = new EnumConfig<>("Swap", "Slot swap mode", var130, var164);
      Config var33 = this.register(var56);
      this.config6 = var33;
      Boolean var134 = true;
      BooleanConfig var57 = new BooleanConfig("Rotate", "Rotate toward placements", var134);
      Config var35 = this.register(var57);
      this.config7 = var35;
      Boolean var138 = true;
      BooleanConfig var58 = new BooleanConfig("PauseEat", "Pause while using an item", var138);
      Config var37 = this.register(var58);
      this.config8 = var37;
      Boolean var142 = true;
      BooleanConfig var59 = new BooleanConfig("Render", "Render planned anti-piston placements", var142);
      Config var39 = this.register(var59);
      this.config9 = var39;
      LinesSidesEnum var145 = LinesSidesEnum.Both;
      LinesSidesEnum[] var169 = LinesSidesEnum.values();
      EnumConfig var60 = new EnumConfig<>("Shape", "How render boxes are drawn", var145, var169, () -> this.config9.getValue());
      Config var41 = this.register(var60);
      this.config10 = var41;
      Color var148 = new Color(255, 180, 60, 25);
      ColorConfig var61 = new ColorConfig("TargetSide", "Fill color for planned placements", var148, () -> this.config9.getValue());
      Config var43 = this.register(var61);
      this.config11 = var43;
      Color var151 = new Color(255, 180, 60, 255);
      ColorConfig var62 = new ColorConfig("TargetLine", "Line color for planned placements", var151, () -> this.config9.getValue());
      Config var45 = this.register(var62);
      this.config12 = var45;
      Color var154 = new Color(60, 200, 255, 20);
      ColorConfig var63 = new ColorConfig("PlacedSide", "Fill color for placed blocks", var154, () -> this.config9.getValue());
      Config var47 = this.register(var63);
      this.config13 = var47;
      Color var157 = new Color(60, 200, 255, 255);
      ColorConfig var64 = new ColorConfig("PlacedLine", "Line color for placed blocks", var157, () -> this.config9.getValue());
      Config var49 = this.register(var64);
      this.config14 = var49;
      CopyOnWriteArrayList var50 = new CopyOnWriteArrayList();
      this.copyOnWriteArrayList = var50;
      CopyOnWriteArrayList var51 = new CopyOnWriteArrayList();
      this.copyOnWriteArrayList15 = var51;
   }

   @Override
   public void execute54() {
      this.copyOnWriteArrayList.clear();
      this.copyOnWriteArrayList15.clear();
   }

   @Override
   public void onDisable() {
      this.copyOnWriteArrayList.clear();
      this.copyOnWriteArrayList15.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      Object var3 = null;
      Object var4 = null;
      this.method939((BlockPos)var3, (BlockState)var4);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof BlockUpdateS2CPacket var6) {
               BlockState var26 = var6.getState();
               if (this.method940(var26)) {
                  BlockPos var29 = var6.getPos().toImmutable();
                  BlockState var8 = var6.getState();
                  MinecraftClient var25 = MINECRAFTCLIENT;
                  BlockPos var4 = var29;
                  BlockState var5 = var8;
                  var25.execute(() -> this.method939(var4, var5));
               }
            }
         }
      }
   }

   private void method939(BlockPos var1, BlockState var2) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            int var10;
            BlockPos var11;
            LinkedHashSet<BlockPos> var12;
            int var13;
            if (this.config8.getValue()) {
               if (MINECRAFTCLIENT.player.isUsingItem()) {
                  return;
               }

               AntiPiston var31 = this;
               CopyOnWriteArrayList var32 = var31.copyOnWriteArrayList;
               var32.clear();
               AntiPiston var33 = this;
               CopyOnWriteArrayList var34 = var33.copyOnWriteArrayList15;
               var34.clear();
               MinecraftClient var35 = MINECRAFTCLIENT;
               ClientPlayerEntity var36 = var35.player;
               double var37 = var36.getY();
               double var4 = 0.02;
               double var39 = var37 + var4;
               double var41 = Math.floor(var39);
               int var43 = (int)var41;
               int var9 = var43;
               MinecraftClient var44 = MINECRAFTCLIENT;
               ClientPlayerEntity var45 = var44.player;
               double var46 = var45.getY();
               double var129 = 0.95;
               double var48 = var46 + var129;
               double var50 = Math.floor(var48);
               int var52 = (int)var50;
               var10 = var52;
               MinecraftClient var53 = MINECRAFTCLIENT;
               ClientPlayerEntity var54 = var53.player;
               BlockPos var55 = var54.getBlockPos();
               var11 = var55;
               LinkedHashSet<BlockPos> var56 = new LinkedHashSet<>();
               var12 = var56;
               int var57 = var9;
               var13 = var57;
            } else {
               AntiPiston var176 = this;
               CopyOnWriteArrayList var177 = var176.copyOnWriteArrayList;
               var177.clear();
               AntiPiston var178 = this;
               CopyOnWriteArrayList var179 = var178.copyOnWriteArrayList15;
               var179.clear();
               MinecraftClient var180 = MINECRAFTCLIENT;
               ClientPlayerEntity var181 = var180.player;
               double var182 = var181.getY();
               double var174 = 0.02;
               double var183 = var182 + var174;
               double var184 = Math.floor(var183);
               int var185 = (int)var184;
               int var175 = var185;
               MinecraftClient var186 = MINECRAFTCLIENT;
               ClientPlayerEntity var187 = var186.player;
               double var188 = var187.getY();
               double var197 = 0.95;
               double var189 = var188 + var197;
               double var190 = Math.floor(var189);
               int var191 = (int)var190;
               var10 = var191;
               MinecraftClient var192 = MINECRAFTCLIENT;
               ClientPlayerEntity var193 = var192.player;
               BlockPos var194 = var193.getBlockPos();
               var11 = var194;
               LinkedHashSet<BlockPos> var195 = new LinkedHashSet<>();
               var12 = var195;
               int var196 = var175;
               var13 = var196;
            }

            while (true) {
               int var58 = var13;
               int var111 = var10;
               if (var58 > var111) {
                  if (var12.isEmpty()) {
                     return;
                  }

                  CopyOnWriteArrayList var92 = this.copyOnWriteArrayList;
                  LinkedHashSet<BlockPos> var121 = var12;
                  boolean var93 = var92.addAll(var121);
                  Item var171 = this.getItem371();
                  if (var171 == null) {
                     return;
                  }

                  for (BlockPos var173 : var12) {
                     BlockPos var139 = var173;
                     Item var145 = var171;
                     ScreenHotbarEnum var164 = this.config6.getValue();
                     Helper126 var104 = new Helper126(var139, var145, false, var164);
                     Helper126 var105 = var104;
                     double var126 = this.config2.getValue();
                     boolean var150 = this.config7.getValue();
                     double var169 = this.config2.getValue();
                     if (var105.method2071(var126, var150, true, var169)) {
                        CopyOnWriteArrayList var108 = this.copyOnWriteArrayList15;
                        BlockPos var128 = var173;
                        boolean var109 = var108.add(var128);
                     }
                  }

                  return;
               }

               for (Direction var15 : Type.HORIZONTAL) {
                  BlockPos var16;
                  BlockState var110;
                  label70: {
                     int var132 = var11.getX();
                     int var140 = var15.getOffsetX();
                     int var133 = var132 + var140;
                     int var141 = var13;
                     int var151 = var11.getZ();
                     int var158 = var15.getOffsetZ();
                     int var152 = var151 + var158;
                     BlockPos var66 = new BlockPos(var133, var141, var152);
                     var16 = var66;
                     if (var1 != null) {
                        BlockPos var112 = var16;
                        if (var1.equals(var112)) {
                           var110 = var2;
                           break label70;
                        }
                     }

                     ClientWorld var88 = MINECRAFTCLIENT.world;
                     BlockPos var120 = var16;
                     var110 = var88.getBlockState(var120);
                  }

                  BlockState var113 = var110;
                  Direction var135 = var15.getOpposite();
                  if (this.method941(var113, var135)) {
                     int var137 = var11.getX();
                     int var143 = var15.getOffsetX();
                     int var138 = var137 - var143;
                     int var144 = var13;
                     int var154 = var11.getZ();
                     int var160 = var15.getOffsetZ();
                     int var155 = var154 - var160;
                     BlockPos var72 = new BlockPos(var138, var144, var155);
                     BlockPos var18 = var72;
                     ClientWorld var74 = MINECRAFTCLIENT.world;
                     BlockPos var114 = var18;
                     if (var74.getBlockState(var114).isReplaceable()) {
                        LinkedHashSet var77 = var12;
                        BlockPos var115 = var18;
                        boolean var78 = var77.add(var115);
                     }

                     BlockPos var79 = var16;
                     Direction var117 = var15.getOpposite();
                     BlockPos var19 = var79.offset(var117);
                     ClientWorld var82 = MINECRAFTCLIENT.world;
                     BlockPos var118 = var19;
                     if (var82.getBlockState(var118).isReplaceable()) {
                        LinkedHashSet var85 = var12;
                        BlockPos var119 = var19;
                        boolean var86 = var85.add(var119);
                     }
                  }
               }

               var13++;
            }
         }
      }
   }

   private boolean method940(BlockState var1) {
      boolean var6;
      if (var1 != null) {
         if (var1.getBlock() instanceof PistonBlock) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = false;
      }

      return var6;
   }

   private boolean method941(BlockState var1, Direction var2) {
      if (!this.method940(var1)) {
         return false;
      }

      DirectionProperty var13 = Properties.FACING;
      if (var1.contains(var13)) {
         DirectionProperty var14 = Properties.FACING;
         boolean var12;
         if (var1.get(var14) == var2) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      } else {
         return false;
      }
   }

   private Item getItem371() {
      Object var6 = this.config1.getValue();
      BlockWebEnum var2 = BlockWebEnum.Web;
      if (var6 == var2) {
         return Items.COBWEB;
      }

      Item var3 = Items.OBSIDIAN;
      ScreenHotbarEnum var20 = this.config6.getValue();
      Helper112 var7 = new Helper112(var3, var20);
      if (var7.getHelper1121968().isFlag84()) {
         return Items.OBSIDIAN;
      }

      Item var17 = Items.CRYING_OBSIDIAN;
      ScreenHotbarEnum var24 = this.config6.getValue();
      Helper112 var11 = new Helper112(var17, var24);
      return var11.getHelper1121968().isFlag84() ? Items.CRYING_OBSIDIAN : Items.COBWEB;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.config9.getValue()) {
         if (var1.helper6 != null) {
            for (BlockPos var7 : this.copyOnWriteArrayList) {
               CopyOnWriteArrayList var23 = this.copyOnWriteArrayList15;
               BlockPos var3 = var7;
               if (!var23.contains(var3)) {
                  Helper6 var26 = var1.helper6;
                  BlockPos var4 = var7;
                  Box var37 = new Box(var4);
                  Color var42 = this.config11.getValue();
                  Color var50 = this.config12.getValue();
                  LinesSidesEnum var58 = this.config10.getValue();
                  var26.method121(var37, var42, var50, var58);
               }
            }

            for (BlockPos var64 : this.copyOnWriteArrayList15) {
               Helper6 var36 = var1.helper6;
               BlockPos var51 = var64;
               Box var38 = new Box(var51);
               Color var46 = this.config13.getValue();
               Color var55 = this.config14.getValue();
               LinesSidesEnum var62 = this.config10.getValue();
               var36.method121(var38, var46, var55, var62);
            }
         }
      }
   }
}
