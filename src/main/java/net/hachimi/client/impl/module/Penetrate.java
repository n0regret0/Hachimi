package net.hachimi.client.impl.module;

import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.GlassLeafEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientEvent22;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.TransparentBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class Penetrate extends BlockPlacer {
   private static Penetrate penetrateModule;
   public final Config<GlassLeafEnum> config2;
   public final Config<Integer> config6;
   public final Config<Integer> config7;
   public final Config<ScreenHotbarEnum> config8;
   public final Config<Boolean> config9;
   public final Config<Double> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   private int intVal15;
   private int z;

   public Penetrate() {
      super("Penetrate", "2024 Magic", COMBATMISCEnum.COMBAT);
      GlassLeafEnum var106 = GlassLeafEnum.Glass;
      GlassLeafEnum[] var143 = GlassLeafEnum.values();
      EnumConfig var44 = new EnumConfig<>("Block", "Block to use", var106, var143);
      Config var23 = this.register(var44);
      this.config2 = var23;
      Integer var110 = 0;
      Integer var146 = 0;
      Integer var161 = 20;
      NumberConfig var45 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var110, var146, var161);
      Config var25 = this.register(var45);
      this.config6 = var25;
      Integer var114 = 0;
      Integer var149 = 4;
      Integer var163 = 20;
      NumberConfig var46 = new NumberConfig<>("Wait", "Wait for item entity push", var114, var149, var163);
      Config var27 = this.register(var46);
      this.config7 = var27;
      ScreenHotbarEnum var117 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var151 = ScreenHotbarEnum.values();
      EnumConfig var47 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var117, var151);
      Config var29 = this.register(var47);
      this.config8 = var29;
      Boolean var121 = true;
      BooleanConfig var48 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var121);
      Config var31 = this.register(var48);
      this.config9 = var31;
      Double var126 = 0.0;
      Double var156 = 4.5;
      Double var166 = 6.0;
      NumberConfig var49 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var126, var156, var166);
      Config var33 = this.register(var49);
      this.config10 = var33;
      Boolean var130 = false;
      BooleanConfig var50 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var130);
      Config var35 = this.register(var50);
      this.config11 = var35;
      Boolean var134 = false;
      BooleanConfig var51 = new BooleanConfig("GroundOnly", "Works only when you are standing on blocks", var134);
      Config var37 = this.register(var51);
      this.config12 = var37;
      Boolean var138 = false;
      BooleanConfig var52 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var138);
      Config var39 = this.register(var52);
      this.config13 = var39;
      Boolean var142 = false;
      BooleanConfig var53 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var142);
      Config var41 = this.register(var53);
      this.config14 = var41;
      penetrateModule = this;
   }

   public static Penetrate getPenetrateModule1198() {
      return penetrateModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      int var6 = this.intVal15 - 1;
      this.intVal15 = var6;
      int var8 = this.z - 1;
      this.z = var8;
   }

   @EventListener
   public void onClientEvent22(ClientEvent22 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Iterator var267;
            label163: {
               label169: {
                  label161: {
                     label170: {
                        label159: {
                           label171: {
                              label157: {
                                 int var168 = this.z - 1;
                                 this.z = var168;
                                 if (this.config12.getValue()) {
                                    if (MINECRAFTCLIENT.player.isOnGround()) {
                                       Penetrate var279 = this;
                                       Config var280 = var279.config13;
                                       Object var281 = var280.getValue();
                                       Boolean var282 = (Boolean)var281;
                                       boolean var283 = var282;
                                       if (!var283) {
                                          break label171;
                                       }
                                       break label157;
                                    }

                                    BlockPos var14 = MINECRAFTCLIENT.player.getBlockPos();
                                    ClientWorld var43 = MINECRAFTCLIENT.world;
                                    BlockPos var169 = var14;
                                    if (!(var43.getBlockState(var169).getBlock() instanceof LadderBlock)) {
                                       return;
                                    }
                                 }

                                 Penetrate var47 = this;
                                 Config var48 = var47.config13;
                                 Object var49 = var48.getValue();
                                 Boolean var50 = (Boolean)var49;
                                 boolean var51 = var50;
                                 if (!var51) {
                                    break label171;
                                 }
                              }

                              if (MINECRAFTCLIENT.player.isFallFlying()) {
                                 return;
                              }

                              Penetrate var55 = this;
                              Config var56 = var55.config14;
                              Object var57 = var56.getValue();
                              Boolean var58 = (Boolean)var57;
                              boolean var59 = var58;
                              if (!var59) {
                                 break label170;
                              }
                              break label159;
                           }

                           Penetrate var284 = this;
                           Config var285 = var284.config14;
                           Object var286 = var285.getValue();
                           Boolean var287 = (Boolean)var286;
                           boolean var288 = var287;
                           if (!var288) {
                              break label170;
                           }
                        }

                        if (MINECRAFTCLIENT.player.isInFluid()) {
                           return;
                        }

                        Penetrate var63 = this;
                        Config var64 = var63.config1;
                        Object var65 = var64.getValue();
                        Boolean var66 = (Boolean)var65;
                        boolean var67 = var66;
                        if (var67) {
                           break label169;
                        }
                        break label161;
                     }

                     Penetrate var289 = this;
                     Config var290 = var289.config1;
                     Object var291 = var290.getValue();
                     Boolean var292 = (Boolean)var291;
                     boolean var293 = var292;
                     if (var293) {
                        break label169;
                     }
                  }

                  if (MINECRAFTCLIENT.player.isUsingItem()) {
                     return;
                  }

                  MinecraftClient var71 = MINECRAFTCLIENT;
                  ClientWorld var72 = var71.world;
                  List var73 = var72.getPlayers();
                  Iterator var74 = var73.iterator();
                  var267 = var74;
                  break label163;
               }

               MinecraftClient var294 = MINECRAFTCLIENT;
               ClientWorld var295 = var294.world;
               List var296 = var295.getPlayers();
               Iterator var297 = var296.iterator();
               var267 = var297;
            }

            label137:
            while (true) {
               if (!var267.hasNext()) {
                  return;
               }

               PlayerEntity var15 = (PlayerEntity)var267.next();
               if (var15.isAlive()) {
                  ClientPlayerEntity var83 = MINECRAFTCLIENT.player;
                  PlayerEntity var170 = var15;
                  if (var83 != var170) {
                     MsgManager var84 = Managers.msgManager;
                     Text var172 = var15.getName();
                     if (!var84.method567(var172)) {
                        for (BlockPos var17 : Helper149.method599(var15.getPos())) {
                           Direction[] var18 = Direction.values();
                           int var19 = var18.length;
                           int var20 = 0;

                           while (true) {
                              int var99 = var20;
                              int var173 = var19;
                              if (var99 >= var173) {
                                 break;
                              }

                              Direction[] var100 = var18;
                              int var174 = var20;
                              Direction var21 = var100[var174];
                              BlockPos var102 = var17;
                              Direction var175 = var21;
                              BlockPos var22 = var102.offset(var175);
                              BlockPos var104 = var22;
                              BlockPos var177 = var1.getBlockPos406();
                              if (!var104.equals(var177)) {
                                 var20++;
                              } else {
                                 label175: {
                                    Box var268;
                                    label128: {
                                       Object var108 = this.config2.getValue();
                                       GlassLeafEnum var178 = GlassLeafEnum.Anchor;
                                       if (var108 != var178) {
                                          BlockPos var23 = var22.down();
                                          ClientWorld var112 = MINECRAFTCLIENT.world;
                                          BlockPos var179 = var23;
                                          BlockState var24 = var112.getBlockState(var179);
                                          BlockState var114 = var24;
                                          Block var180 = Blocks.BEDROCK;
                                          if (!var114.isOf(var180)) {
                                             BlockState var116 = var24;
                                             Block var181 = Blocks.OBSIDIAN;
                                             if (!var116.isOf(var181)) {
                                                break label175;
                                             }
                                          }

                                          BlockPos var220 = var22;
                                          int var221 = var220.getX();
                                          double var222 = var221;
                                          BlockPos var5 = var22;
                                          int var238 = var5.getY();
                                          double var239 = var238;
                                          BlockPos var7 = var22;
                                          int var252 = var7.getZ();
                                          double var253 = var252;
                                          BlockPos var8 = var22;
                                          int var255 = var8.getX();
                                          byte var9 = 1;
                                          int var256 = var255 + var9;
                                          double var257 = var256;
                                          BlockPos var10 = var22;
                                          int var259 = var10.getY();
                                          byte var11 = 2;
                                          int var260 = var259 + var11;
                                          double var261 = var260;
                                          BlockPos var12 = var22;
                                          int var263 = var12.getZ();
                                          byte var13 = 1;
                                          int var264 = var263 + var13;
                                          double var265 = var264;
                                          Box var118 = new Box(var222, var239, var253, var257, var261, var265);
                                          var268 = var118;
                                          ClientEvent22 var119 = var1;
                                          StageEvent.EventStage var120 = var119.getStage();
                                          StageEvent.EventStage var182 = StageEvent.EventStage.PRE;
                                          if (var120 != var182) {
                                             break label128;
                                          }
                                       } else {
                                          BlockPos var306 = var22;
                                          int var307 = var306.getX();
                                          double var308 = var307;
                                          BlockPos var271 = var22;
                                          int var309 = var271.getY();
                                          double var310 = var309;
                                          BlockPos var272 = var22;
                                          int var311 = var272.getZ();
                                          double var312 = var311;
                                          BlockPos var273 = var22;
                                          int var313 = var273.getX();
                                          byte var274 = 1;
                                          int var314 = var313 + var274;
                                          double var315 = var314;
                                          BlockPos var275 = var22;
                                          int var316 = var275.getY();
                                          byte var276 = 2;
                                          int var317 = var316 + var276;
                                          double var318 = var317;
                                          BlockPos var277 = var22;
                                          int var319 = var277.getZ();
                                          byte var278 = 1;
                                          int var320 = var319 + var278;
                                          double var321 = var320;
                                          Box var298 = new Box(var308, var310, var312, var315, var318, var321);
                                          var268 = var298;
                                          ClientEvent22 var299 = var1;
                                          StageEvent.EventStage var300 = var299.getStage();
                                          StageEvent.EventStage var304 = StageEvent.EventStage.PRE;
                                          if (var300 != var304) {
                                             break label128;
                                          }
                                       }

                                       Object var123 = this.config2.getValue();
                                       GlassLeafEnum var183 = GlassLeafEnum.Anchor;
                                       if (var123 != var183) {
                                          ClientWorld var130 = MINECRAFTCLIENT.world;
                                          BlockPos var186 = var22;
                                          if (!(var130.getBlockState(var186).getBlock() instanceof TransparentBlock)) {
                                             ClientWorld var135 = MINECRAFTCLIENT.world;
                                             BlockPos var187 = var22;
                                             if (!(var135.getBlockState(var187).getBlock() instanceof LeavesBlock)) {
                                                break label175;
                                             }

                                             Penetrate var139 = this;
                                             Box var188 = var268;
                                             boolean var140 = var139.method180(var188);
                                             if (var140) {
                                                break label137;
                                             }
                                          } else {
                                             Penetrate var301 = this;
                                             Box var305 = var268;
                                             boolean var302 = var301.method180(var305);
                                             if (var302) {
                                                break label137;
                                             }
                                          }

                                          if (this.z > 0) {
                                             ClientEvent22 var143 = var1;
                                             var143.cancel();
                                             return;
                                          }
                                       } else {
                                          ClientWorld var125 = MINECRAFTCLIENT.world;
                                          BlockPos var184 = var22;
                                          Block var127 = var125.getBlockState(var184).getBlock();
                                          Block var185 = Blocks.RESPAWN_ANCHOR;
                                          if (var127 == var185) {
                                             var1.cancel();
                                             return;
                                          }
                                       }
                                       break label175;
                                    }

                                    BlockPos var224 = var22;
                                    boolean var245 = this.config11.getValue();
                                    ScreenHotbarEnum var249 = this.config8.getValue();
                                    Helper126 var144 = new Helper126(var224, this::method499, var245, var249);
                                    Helper126 var269 = var144;
                                    Box var189 = var268;
                                    if (!this.method180(var189)) {
                                       Item var226 = Items.END_CRYSTAL;
                                       ScreenHotbarEnum var237 = this.config8.getValue();
                                       Helper112 var156 = new Helper112(var226, var237);
                                       Helper112 var270 = var156.getHelper1121969();
                                       if (var270.isFlag84()) {
                                          int var26 = Managers.manager6.method77();
                                          Helper112 var162 = var270;
                                          int var213 = var26;
                                          var162.setValue83(var213);
                                          BlockPos var164 = var22.down();
                                          boolean var218 = this.config9.getValue();
                                          boolean var165 = Helper144.method709(var164, var218);
                                          Helper112 var166 = var270;
                                          int var219 = var26;
                                          var166.setValue199(var219);
                                       }

                                       return;
                                    }

                                    Helper126 var147 = var269;
                                    double var194 = this.config10.getValue();
                                    boolean var25 = var147.method2070(var194, false);
                                    if (this.intVal15 <= 0 && var25) {
                                       Helper126 var152 = var269;
                                       double var200 = this.config10.getValue();
                                       boolean var233 = this.config9.getValue();
                                       boolean var153 = var152.method2075(var200, var233, false, 0.0);
                                       int var206 = this.config6.getValue();
                                       this.intVal15 = var206;
                                       int var212 = this.config7.getValue() + 1;
                                       this.z = var212;
                                       return;
                                    }
                                 }

                                 var20++;
                              }
                           }
                        }
                     }
                  }
               }
            }

            ClientEvent22 var303 = var1;
            var303.cancel();
         }
      }
   }

   boolean method180(Box var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Object var3 = null;
      boolean var9;
      if (!var6.getOtherEntities((Entity)var3, var1, Penetrate::method576).isEmpty()) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   static boolean method576(Entity var0) {
      return var0 instanceof ItemEntity;
   }

   boolean method499(ItemStack var1) {
      label81: {
         label61: {
            label68: {
               Item var4;
               label59: {
                  label69: {
                     Item var6 = var1.getItem();
                     Item var3 = Items.RESPAWN_ANCHOR;
                     if (var6 == var3) {
                        Object var9 = this.config2.getValue();
                        GlassLeafEnum var43 = GlassLeafEnum.Anchor;
                        if (var9 == var43) {
                           return true;
                        }

                        ItemStack var11 = var1;
                        Item var12 = var11.getItem();
                        var4 = var12;
                        Item var13 = var4;
                        boolean var14 = var13 instanceof BlockItem;
                        if (!var14) {
                           break label69;
                        }
                     } else {
                        ItemStack var49 = var1;
                        Item var50 = var49.getItem();
                        var4 = var50;
                        Item var51 = var4;
                        boolean var52 = var51 instanceof BlockItem;
                        if (!var52) {
                           break label69;
                        }
                     }

                     if (((BlockItem)var4).getBlock() instanceof LeavesBlock) {
                        Object var22 = this.config2.getValue();
                        GlassLeafEnum var44 = GlassLeafEnum.Leaf;
                        if (var22 == var44) {
                           return true;
                        }
                     }

                     Item var23 = var4;
                     boolean var24 = var23 instanceof BlockItem;
                     if (!var24) {
                        break label68;
                     }
                     break label59;
                  }

                  Item var53 = var4;
                  boolean var54 = var53 instanceof BlockItem;
                  if (!var54) {
                     break label68;
                  }
               }

               if (!(((BlockItem)var4).getBlock() instanceof TransparentBlock)) {
                  ItemStack var34 = var1;
                  Item var35 = var34.getItem();
                  Item var46 = Items.BLUE_ICE;
                  if (var35 == var46) {
                     break label81;
                  }
                  break label61;
               }

               Object var32 = this.config2.getValue();
               GlassLeafEnum var45 = GlassLeafEnum.Glass;
               if (var32 == var45) {
                  return true;
               }
            }

            ItemStack var55 = var1;
            Item var56 = var55.getItem();
            Item var60 = Items.BLUE_ICE;
            if (var56 == var60) {
               break label81;
            }
         }

         Item var37 = var1.getItem();
         Item var47 = Items.PACKED_ICE;
         if (var37 != var47) {
            return false;
         }

         Penetrate var38 = this;
         Config var39 = var38.config2;
         Object var40 = var39.getValue();
         GlassLeafEnum var48 = GlassLeafEnum.ICE;
         if (var40 == var48) {
            return true;
         }

         return false;
      }

      Penetrate var57 = this;
      Config var58 = var57.config2;
      Object var59 = var58.getValue();
      GlassLeafEnum var61 = GlassLeafEnum.ICE;
      return var59 == var61;
   }
}
