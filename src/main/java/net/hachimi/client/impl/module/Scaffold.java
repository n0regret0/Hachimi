package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.NORMALGREATESTEnum;
import net.hachimi.client.api.enums.WhitelistBlacklistEnum4;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.ClientEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper66;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Scaffold extends BlockPlacer {
   private final Map<BlockPos, Animation> map;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<WhitelistBlacklistEnum4> config9;
   Config<List<Block>> config10;
   Config<List<Block>> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<NORMALGREATESTEnum> config14;
   Config<Boolean> config15;
   Config<Integer> z;
   private Helper66 y;
   private Helper66 x;
   private float[] w;
   private int v;

   public Scaffold() {
      super("Scaffold", "Places blocks at the players feet", COMBATMISCEnum.PLAYER, 790);
      HashMap var26 = new HashMap();
      this.map = var26;
      Boolean var130 = false;
      BooleanConfig var54 = new BooleanConfig("Rotate", "Rotates to block before placing", var130);
      Config var28 = this.register(var54);
      this.config2 = var28;
      Boolean var134 = false;
      BooleanConfig var55 = new BooleanConfig("RotateHold", "Holds rotations to scaffold blocks", var134, () -> this.config2.getValue());
      Config var30 = this.register(var55);
      this.config6 = var30;
      Boolean var138 = false;
      BooleanConfig var56 = new BooleanConfig("Grim", "Uses grim interactions", var138);
      Config var32 = this.register(var56);
      this.config7 = var32;
      Boolean var142 = false;
      BooleanConfig var57 = new BooleanConfig("GrimV3", "Uses grim new interactions", var142);
      Config var34 = this.register(var57);
      this.config8 = var34;
      WhitelistBlacklistEnum4 var145 = WhitelistBlacklistEnum4.All;
      WhitelistBlacklistEnum4[] var179 = WhitelistBlacklistEnum4.values();
      EnumConfig var58 = new EnumConfig<>("Selection", "The selection of blocks to use for scaffold", var145, var179);
      Config var36 = this.register(var58);
      this.config9 = var36;
      Block[] var149 = new Block[2];
      Block var10 = Blocks.DIRT;
      var149[0] = var10;
      Block var196 = Blocks.OBSIDIAN;
      var149[1] = var196;
      BlockListConfig var59 = new BlockListConfig("Whitelist", "Valid block whitelist", var149);
      Config var38 = this.register(var59);
      this.config10 = var38;
      Block[] var153 = new Block[1];
      Block var197 = Blocks.SHULKER_BOX;
      var153[0] = var197;
      BlockListConfig var60 = new BlockListConfig("Blacklist", "Valid block blacklist", var153);
      Config var40 = this.register(var60);
      this.config11 = var40;
      Boolean var157 = false;
      BooleanConfig var61 = new BooleanConfig("KeepY", "Keeps the same y-level", var157);
      Config var42 = this.register(var61);
      this.config12 = var42;
      Boolean var161 = true;
      BooleanConfig var62 = new BooleanConfig("Tower", "Goes up faster when holding down space", var161, () -> {
         boolean var3;
         if (!this.isFlag764()) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      });
      Config var44 = this.register(var62);
      this.config13 = var44;
      NORMALGREATESTEnum var164 = NORMALGREATESTEnum.NORMAL;
      NORMALGREATESTEnum[] var187 = NORMALGREATESTEnum.values();
      EnumConfig var63 = new EnumConfig<>("BlockSelection", "How to pick a block from the hotbar", var164, var187);
      Config var46 = this.register(var63);
      this.config14 = var46;
      Boolean var168 = false;
      BooleanConfig var64 = new BooleanConfig("Render", "Renders where scaffold is placing blocks", var168);
      Config var48 = this.register(var64);
      this.config15 = var48;
      Integer var172 = 0;
      Integer var191 = 250;
      Integer var195 = 1000;
      NumberConfig var65 = new NumberConfig<>("Fade-Time", "Timer for the fade", var172, var191, var195);
      Config var50 = this.register(var65);
      this.z = var50;
      this.v = -1;
   }

   @Override
   protected void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         Managers.manager6.execute53();
      }

      this.v = -1;
      Object var11 = null;
      this.w = (float[])var11;
      Object var12 = null;
      this.y = (Helper66)var12;
      Object var13 = null;
      this.x = (Helper66)var13;
      this.map.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label183: {
               int var8;
               if (!this.config1.getValue()) {
                  if (this.isFlag415()) {
                     Object var3 = null;
                     this.y = (Helper66)var3;
                     Object var215 = null;
                     this.x = (Helper66)var215;
                     return;
                  }

                  Scaffold var27 = this;
                  int var28 = var27.method77();
                  var8 = var28;
                  int var29 = var8;
                  byte var216 = -1;
                  if (var29 == var216) {
                     break label183;
                  }
               } else {
                  Scaffold var295 = this;
                  int var296 = var295.method77();
                  var8 = var296;
                  int var297 = var8;
                  byte var316 = -1;
                  if (var297 == var316) {
                     break label183;
                  }
               }

               Helper66 var220 = this.method1548(false);
               this.x = var220;
               boolean var261 = this.config6.getValue();
               Helper66 var222 = this.method1548(var261);
               this.y = var222;
               if (this.y == null) {
                  if (this.config8.getValue() && this.config2.getValue()) {
                     float var9;
                     label150: {
                        label149: {
                           label148: {
                              label184: {
                                 var9 = MINECRAFTCLIENT.player.getYaw();
                                 if (MINECRAFTCLIENT.options.forwardKey.isPressed()) {
                                    if (!MINECRAFTCLIENT.options.backKey.isPressed()) {
                                       if (MINECRAFTCLIENT.options.leftKey.isPressed()) {
                                          if (!MINECRAFTCLIENT.options.rightKey.isPressed()) {
                                             var9 -= 45.0F;
                                             break label150;
                                          }

                                          MinecraftClient var65 = MINECRAFTCLIENT;
                                          GameOptions var66 = var65.options;
                                          KeyBinding var67 = var66.rightKey;
                                          boolean var68 = var67.isPressed();
                                          if (!var68) {
                                             break label150;
                                          }
                                       } else {
                                          MinecraftClient var298 = MINECRAFTCLIENT;
                                          GameOptions var299 = var298.options;
                                          KeyBinding var300 = var299.rightKey;
                                          boolean var301 = var300.isPressed();
                                          if (!var301) {
                                             break label150;
                                          }
                                       }

                                       if (!MINECRAFTCLIENT.options.leftKey.isPressed()) {
                                          var9 += 45.0F;
                                       }
                                       break label150;
                                    }

                                    MinecraftClient var78 = MINECRAFTCLIENT;
                                    GameOptions var79 = var78.options;
                                    KeyBinding var80 = var79.backKey;
                                    boolean var81 = var80.isPressed();
                                    if (!var81) {
                                       break label184;
                                    }
                                 } else {
                                    MinecraftClient var302 = MINECRAFTCLIENT;
                                    GameOptions var303 = var302.options;
                                    KeyBinding var304 = var303.backKey;
                                    boolean var305 = var304.isPressed();
                                    if (!var305) {
                                       break label184;
                                    }
                                 }

                                 if (!MINECRAFTCLIENT.options.forwardKey.isPressed()) {
                                    var9 += 180.0F;
                                    if (MINECRAFTCLIENT.options.leftKey.isPressed()) {
                                       if (!MINECRAFTCLIENT.options.rightKey.isPressed()) {
                                          var9 += 45.0F;
                                          break label150;
                                       }

                                       MinecraftClient var98 = MINECRAFTCLIENT;
                                       GameOptions var99 = var98.options;
                                       KeyBinding var100 = var99.rightKey;
                                       boolean var101 = var100.isPressed();
                                       if (!var101) {
                                          break label150;
                                       }
                                    } else {
                                       MinecraftClient var306 = MINECRAFTCLIENT;
                                       GameOptions var307 = var306.options;
                                       KeyBinding var308 = var307.rightKey;
                                       boolean var309 = var308.isPressed();
                                       if (!var309) {
                                          break label150;
                                       }
                                    }

                                    if (!MINECRAFTCLIENT.options.leftKey.isPressed()) {
                                       var9 -= 45.0F;
                                    }
                                    break label150;
                                 }

                                 MinecraftClient var108 = MINECRAFTCLIENT;
                                 GameOptions var109 = var108.options;
                                 KeyBinding var110 = var109.leftKey;
                                 boolean var111 = var110.isPressed();
                                 if (!var111) {
                                    break label149;
                                 }
                                 break label148;
                              }

                              MinecraftClient var310 = MINECRAFTCLIENT;
                              GameOptions var311 = var310.options;
                              KeyBinding var312 = var311.leftKey;
                              boolean var313 = var312.isPressed();
                              if (!var313) {
                                 break label149;
                              }
                           }

                           if (!MINECRAFTCLIENT.options.rightKey.isPressed()) {
                              var9 -= 90.0F;
                              break label150;
                           }
                        }

                        if (MINECRAFTCLIENT.options.rightKey.isPressed() && !MINECRAFTCLIENT.options.leftKey.isPressed()) {
                           var9 += 90.0F;
                        }
                     }

                     float var225 = MathHelper.wrapDegrees(var9);
                     this.method682(var225, 90.0F);
                  }

                  return;
               }

               Helper66 var233 = this.y;
               this.setValue1547(var233);
               if (this.y.method1554() == null) {
                  if (!this.isFlag764() && this.config2.getValue() && this.w != null) {
                     float var236 = this.w[0];
                     float var266 = this.w[1];
                     this.method682(var236, var266);
                  }

                  return;
               }

               BlockPos var292 = this.y.getBlockPos1553();
               ClientWorld var146 = MINECRAFTCLIENT.world;
               BlockPos var237 = var292;
               if (!var146.getBlockState(var237).isReplaceable()) {
                  return;
               }

               BlockPos var267 = var292;
               Box var149 = new Box(var267);
               if (Helper138.method180(var149)) {
                  Direction var10 = this.y.getBlockHitResult1551().getSide().getOpposite();
                  if (var10 != null) {
                     int var11 = Managers.manager6.method77();
                     if (this.config2.getValue()) {
                        float[] var12 = this.y.method1554();
                        if (var12 == null) {
                           return;
                        }

                        float[] var238 = var12;
                        this.w = var238;
                        if (this.config7.getValue()) {
                           float var209 = var12[0];
                           float var251 = var12[1];
                           Helper110.method755(var209, var251);
                        } else {
                           float var240 = var12[0];
                           float var270 = var12[1];
                           this.method682(var240, var270);
                        }

                        int var175 = var11;
                        int var241 = var8;
                        if (var175 != var241) {
                           Manager6 var205 = Managers.manager6;
                           int var246 = var8;
                           var205.setValue625(var246);
                           BlockPos var206 = var292;
                           Direction var247 = var10;
                           Hand var276 = Hand.MAIN_HAND;
                           Helper144.method2178(var206, var247, var276, false, false);
                           Manager6 var207 = Managers.manager6;
                           int var248 = var11;
                           var207.setValue625(var248);
                        } else {
                           BlockPos var176 = var292;
                           Direction var242 = var10;
                           Hand var271 = Hand.MAIN_HAND;
                           Helper144.method2178(var176, var242, var271, false, false);
                        }

                        Helper110.execute52();
                     } else {
                        int var210 = var11;
                        int var252 = var8;
                        if (var210 != var252) {
                           Manager6 var212 = Managers.manager6;
                           int var254 = var8;
                           var212.setValue625(var254);
                           BlockPos var213 = var292;
                           Direction var255 = var10;
                           Hand var279 = Hand.MAIN_HAND;
                           Helper144.method2178(var213, var255, var279, false, false);
                           Manager6 var214 = Managers.manager6;
                           int var256 = var11;
                           var214.setValue625(var256);
                        } else {
                           BlockPos var211 = var292;
                           Direction var253 = var10;
                           Hand var278 = Hand.MAIN_HAND;
                           Helper144.method2178(var211, var253, var278, false, false);
                        }
                     }

                     if (!this.isFlag764() && this.config13.getValue() && MINECRAFTCLIENT.options.jumpKey.isPressed()) {
                        Vec3d var293 = MINECRAFTCLIENT.player.getVelocity();
                        double var13 = var293.y;
                        if (MINECRAFTCLIENT.player.isOnGround() || var13 < 0.1) {
                           MinecraftClient var314 = MINECRAFTCLIENT;
                           ClientPlayerEntity var315 = var314.player;
                           Vec3d var317 = var293;
                           double var318 = var317.x;
                           double var319 = 0.41999998688697815;
                           Vec3d var294 = var293;
                           double var320 = var294.z;
                           var315.setVelocity(var318, var319, var320);
                        } else if (var13 <= 0.16477328182606651) {
                           MinecraftClient var203 = MINECRAFTCLIENT;
                           ClientPlayerEntity var204 = var203.player;
                           Vec3d var243 = var293;
                           double var244 = var243.x;
                           double var282 = 0.41999998688697815;
                           Vec3d var7 = var293;
                           double var290 = var7.z;
                           var204.setVelocity(var244, var282, var290);
                        }
                     }
                  }
               }

               return;
            }

            Object var217 = null;
            this.y = (Helper66)var217;
            Object var218 = null;
            this.x = (Helper66)var218;
         }
      }
   }

   @EventListener
   public void onClientEvent(ClientEvent var1) {
      if (this.config15.getValue()) {
         for (Entry var8 : this.map.entrySet()) {
            ((Animation)var8.getValue()).setValue2027(false);
            double var74 = ((Animation)var8.getValue()).method2029();
            int var9 = (int)(40.0 * var74);
            double var79 = ((Animation)var8.getValue()).method2029();
            int var10 = (int)(100.0 * var79);
            Settings var39 = Settings.getSettingsModule836();
            int var63 = var9;
            Color var11 = var39.method840(var63);
            Settings var41 = Settings.getSettingsModule836();
            int var64 = var10;
            Color var12 = var41.method840(var64);
            Helper6 var44 = var1.helper6;
            BlockPos var67 = (BlockPos)var8.getKey();
            Color var81 = var11;
            Color var5 = var12;
            LinesSidesEnum var6 = LinesSidesEnum.Both;
            var44.method118(var67, var81, var5, var6);
         }

         if (this.x != null) {
            if (this.x.getBlockHitResult1551() != null) {
               if (this.config15.getValue()) {
                  float var89 = this.z.getValue().intValue();
                  Animation var55 = new Animation(true, var89);
                  Animation var90 = var55;
                  Map var57 = this.map;
                  BlockPos var70 = this.x.getBlockPos1553();
                  Animation var83 = var90;
                  Object var58 = var57.put(var70, var83);
               }

               boolean var62 = this.map.entrySet().removeIf(var0 -> {
                  boolean var9x;
                  if (var0.getValue().method2029() == 0.0) {
                     var9x = true;
                  } else {
                     var9x = false;
                  }

                  return var9x;
               });
            }
         }
      }
   }

   private void setValue1547(Helper66 var1) {
      BlockPos var9 = var1.getBlockHitResult1551().getBlockPos();
      Direction var10 = var1.getBlockHitResult1551().getSide();
      Vec3d var18 = var9.toCenterPos();
      double var25 = var10.getOffsetX() * 0.5F;
      double var33 = var10.getOffsetY() * 0.5F;
      double var40 = var10.getOffsetZ() * 0.5F;
      Vec3d var11 = var18.add(var25, var33, var40);
      float[] var28 = Helper110.method1962(var11);
      var1.setValue1555(var28);
      Vec3d var35 = var11;
      Direction var36 = var10;
      BlockPos var42 = var9;
      BlockHitResult var29 = new BlockHitResult(var35, var36, var42, false);
      var1.setValue1552(var29);
   }

   private Helper66 method1548(boolean var1) {
      int var7 = (int)Math.round(MINECRAFTCLIENT.player.getY()) - 1;
      if (this.config12.getValue() && Helper106.isFlag84()) {
         if (!MINECRAFTCLIENT.player.isOnGround()) {
            if (this.v == -1) {
               Scaffold var37 = this;
               MinecraftClient var93 = MINECRAFTCLIENT;
               ClientPlayerEntity var94 = var93.player;
               double var95 = var94.getY();
               double var97 = Math.floor(var95);
               int var99 = (int)var97;
               byte var4 = 1;
               int var100 = var99 - var4;
               var37.v = var100;
            }
         } else {
            Scaffold var133 = this;
            MinecraftClient var138 = MINECRAFTCLIENT;
            ClientPlayerEntity var139 = var138.player;
            double var140 = var139.getY();
            double var141 = Math.floor(var140);
            int var142 = (int)var141;
            byte var132 = 1;
            int var143 = var142 - var132;
            var133.v = var143;
         }

         var7 = this.v;
      }

      double var103 = MINECRAFTCLIENT.player.getX();
      double var122 = var7;
      double var125 = MINECRAFTCLIENT.player.getZ();
      BlockPos var8 = this.method1549(var103, var122, var125);
      Direction[] var9;
      int var10;
      int var11;
      if (!var1) {
         ClientWorld var44 = MINECRAFTCLIENT.world;
         BlockPos var105 = var8;
         if (!var44.getBlockState(var105).isReplaceable()) {
            return null;
         }

         Direction[] var48 = Direction.values();
         var9 = var48;
         Direction[] var49 = var9;
         int var50 = var49.length;
         var10 = var50;
         byte var51 = 0;
         var11 = var51;
      } else {
         Direction[] var134 = Direction.values();
         var9 = var134;
         Direction[] var135 = var9;
         int var136 = var135.length;
         var10 = var136;
         byte var137 = 0;
         var11 = var137;
      }

      while (true) {
         int var52 = var11;
         int var106 = var10;
         if (var52 >= var106) {
            Direction[] var127 = Direction.values();
            int var128 = var127.length;
            byte var129 = 0;

            while (true) {
               byte var67 = var129;
               int var112 = var128;
               if (var67 >= var112) {
                  return null;
               }

               Direction[] var68 = var127;
               byte var113 = var129;
               Direction var130 = var68[var113];
               BlockPos var70 = var8;
               Direction var114 = var130;
               BlockPos var131 = var70.offset(var114);
               ClientWorld var73 = MINECRAFTCLIENT.world;
               BlockPos var115 = var131;
               if (var73.getBlockState(var115).isReplaceable()) {
                  Direction[] var14 = Direction.values();
                  int var15 = var14.length;
                  int var16 = 0;

                  while (true) {
                     int var80 = var16;
                     int var116 = var15;
                     if (var80 >= var116) {
                        var129 += 1;
                        break;
                     }

                     Direction[] var81 = var14;
                     int var117 = var16;
                     Direction var17 = var81[var117];
                     BlockPos var83 = var131;
                     Direction var118 = var17;
                     BlockPos var18 = var83.offset(var118);
                     ClientWorld var86 = MINECRAFTCLIENT.world;
                     BlockPos var119 = var18;
                     if (!var86.getBlockState(var119).isReplaceable()) {
                        BlockPos var89 = var18;
                        Direction var121 = var17.getOpposite();
                        return Helper66.method1550(var89, var121);
                     }

                     var16++;
                  }
               } else {
                  var129 += 1;
               }
            }
         }

         Direction[] var53 = var9;
         int var107 = var11;
         Direction var12 = var53[var107];
         BlockPos var55 = var8;
         Direction var108 = var12;
         BlockPos var13 = var55.offset(var108);
         ClientWorld var58 = MINECRAFTCLIENT.world;
         BlockPos var109 = var13;
         if (!var58.getBlockState(var109).isReplaceable()) {
            BlockPos var61 = var13;
            Direction var111 = var12.getOpposite();
            return Helper66.method1550(var61, var111);
         }

         var11++;
      }
   }

   public BlockPos method1549(double var1, double var3, double var5) {
      int var14 = MathHelper.floor(var1);
      int var17 = (int)Math.round(var3);
      int var18 = MathHelper.floor(var5);
      return new BlockPos(var14, var17, var18);
   }

   private int method77() {
      ItemStack var3 = Managers.manager6.getItemStack370();
      int var6;
      int var61;
      int var62;
      if (var3 != null) {
         if (!var3.isEmpty()) {
            Item var5 = var3.getItem();
            if (var5 instanceof BlockItem) {
               Block var53 = ((BlockItem)var5).getBlock();
               if (this.method1212(var53)) {
                  return Managers.manager6.method77();
               }
            }
         }

         byte var24 = -1;
         var61 = var24;
         byte var25 = 0;
         var62 = var25;
         byte var26 = 0;
         var6 = var26;
      } else {
         byte var63 = -1;
         var61 = var63;
         byte var64 = 0;
         var62 = var64;
         byte var65 = 0;
         var6 = var65;
      }

      for (; var6 < 9; var6++) {
         PlayerInventory var30 = MINECRAFTCLIENT.player.getInventory();
         int var55 = var6;
         ItemStack var7 = var30.getStack(var55);
         if (!var7.isEmpty()) {
            Item var9 = var7.getItem();
            if (var9 instanceof BlockItem) {
               Block var57 = ((BlockItem)var9).getBlock();
               if (this.method1212(var57)) {
                  Object var44 = this.config14.getValue();
                  NORMALGREATESTEnum var58 = NORMALGREATESTEnum.NORMAL;
                  if (var44 == var58) {
                     return var6;
                  }

                  if (var61 != -1) {
                     int var48 = var7.getCount();
                     int var60 = var62;
                     if (var48 > var60) {
                        int var49 = var6;
                        var61 = var49;
                        ItemStack var50 = var7;
                        int var51 = var50.getCount();
                        var62 = var51;
                     }
                  } else {
                     int var66 = var6;
                     var61 = var66;
                     ItemStack var67 = var7;
                     int var68 = var67.getCount();
                     var62 = var68;
                  }
               }
            }
         }
      }

      return var61;
   }

   private boolean method1212(Block var1) {
      switch ((WhitelistBlacklistEnum4)this.config9.getValue()) {
         case Whitelist:
            Scaffold var18 = this;
            Config var19 = var18.config10;
            BlockListConfig var20 = (BlockListConfig)var19;
            Block var17 = var1;
            return var20.contains(var17);
         case Blacklist:
            Scaffold var21 = this;
            Config var22 = var21.config11;
            BlockListConfig var23 = (BlockListConfig)var22;
            Block var25 = var1;
            boolean var24 = var23.contains(var25);
            if (!var24) {
               return true;
            }
            break;
         case All:
         case ALL:
            return true;
         case WHITELIST:
            Scaffold var8 = this;
            Config var9 = var8.config10;
            BlockListConfig var10 = (BlockListConfig)var9;
            Block var3 = var1;
            return var10.contains(var3);
         case BLACKLIST:
            Scaffold var11 = this;
            Config var12 = var11.config11;
            BlockListConfig var13 = (BlockListConfig)var12;
            Block var16 = var1;
            boolean var14 = var13.contains(var16);
            if (!var14) {
               return true;
            }
            break;
         default:
            return true;
      }

      return false;
   }

   public boolean isFlag764() {
      boolean var11;
      if (!this.config7.getValue()) {
         if (this.config8.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }
      } else {
         var11 = true;
      }

      return var11;
   }
}
