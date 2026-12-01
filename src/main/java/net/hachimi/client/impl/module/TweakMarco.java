package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.FRIENDEnum;
import net.hachimi.client.api.enums.NetheriteDiamondEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper108;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper127;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.ToJsonHelper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterials;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class TweakMarco extends Rotation {
   private static TweakMarco tweakMarcoModule;
   Config<ScreenHotbarEnum> config1;
   Config<NormalPacketEnum6> config2;
   Config<ToJsonHelper> config6;
   Config<ToJsonHelper> config7;
   Config<ToJsonHelper> config8;
   Config<NetheriteDiamondEnum> config9;
   Config<Boolean> config10;
   Config<ToJsonHelper> config11;
   Config<ToJsonHelper> config12;
   Config<ToJsonHelper> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;

   public static TweakMarco getTweakMarcoModule1612() {
      return tweakMarcoModule;
   }

   public TweakMarco() {
      super("TweakMarco", "Adds an additional bind on the button", COMBATMISCEnum.PLAYER);
      ScreenHotbarEnum var178 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var223 = ScreenHotbarEnum.values();
      EnumConfig var62 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var178, var223);
      Config var31 = this.register(var62);
      this.config1 = var31;
      NormalPacketEnum6 var181 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var225 = NormalPacketEnum6.values();
      EnumConfig var63 = new EnumConfig<>("Swing", "Swing side for interact block", var181, var225);
      Config var33 = this.register(var63);
      this.config2 = var33;
      tweakMarcoModule = this;
      String var240 = this.getId() + "-friend";
      ToJsonHelper var184 = new ToJsonHelper(var240, -1, this::execute62);
      MacroConfig var64 = new MacroConfig("Friend", "Friends players when click", var184);
      Config var35 = this.register(var64);
      this.config6 = var35;
      String var243 = this.getId() + "-firework";
      ToJsonHelper var187 = new ToJsonHelper(var243, -1, this::execute948);
      MacroConfig var65 = new MacroConfig("Firework", "Uses firework to boost elytra when click", var187);
      Config var37 = this.register(var65);
      this.config7 = var37;
      String var246 = this.getId() + "-chestswap";
      ToJsonHelper var190 = new ToJsonHelper(var246, -1, this::execute967);
      MacroConfig var66 = new MacroConfig("ChestSwap", "Swaps chestplate when click", var190);
      Config var39 = this.register(var66);
      this.config8 = var39;
      NetheriteDiamondEnum var193 = NetheriteDiamondEnum.Netherite;
      NetheriteDiamondEnum[] var230 = NetheriteDiamondEnum.values();
      EnumConfig var67 = new EnumConfig<>("Priority", "The chestplate material to prioritize", var193, var230);
      Config var41 = this.register(var67);
      this.config9 = var41;
      Boolean var197 = false;
      BooleanConfig var68 = new BooleanConfig("WithFirework", "Automatically fireworks when swapping to an elytra", var197);
      Config var43 = this.register(var68);
      this.config10 = var43;
      String var249 = this.getId() + "-pearl";
      ToJsonHelper var200 = new ToJsonHelper(var249, -1, this::execute949);
      MacroConfig var69 = new MacroConfig("Pearl", "Throws a pearl when click", var200);
      Config var45 = this.register(var69);
      this.config11 = var45;
      String var252 = this.getId() + "-shulkerbox";
      ToJsonHelper var203 = new ToJsonHelper(var252, -1, this::execute61);
      MacroConfig var70 = new MacroConfig("Regear", "Regear when click", var203);
      Config var47 = this.register(var70);
      this.config12 = var47;
      String var255 = this.getId() + "-enderchest";
      ToJsonHelper var206 = new ToJsonHelper(var255, -1, this::execute60);
      MacroConfig var71 = new MacroConfig("EnderChest", "Regear when click", var206);
      Config var49 = this.register(var71);
      this.config13 = var49;
      Boolean var210 = false;
      BooleanConfig var72 = new BooleanConfig("ThroughWall", "Place the shulkerbox through the wall", var210);
      Config var51 = this.register(var72);
      this.config14 = var51;
      Boolean var214 = false;
      BooleanConfig var73 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var214);
      Config var53 = this.register(var73);
      this.config15 = var53;
      Boolean var218 = true;
      BooleanConfig var74 = new BooleanConfig("AutoOpen", "Open shulkerbox after place", var218);
      Config var55 = this.register(var74);
      this.config16 = var55;
      Boolean var222 = true;
      BooleanConfig var75 = new BooleanConfig("Rotate", "Automatically faces towards the block being placed", var222);
      Config var57 = this.register(var75);
      this.config17 = var57;
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var28 = Managers.errorInHashManager;
         ToJsonHelper[] var59 = new ToJsonHelper[6];
         ToJsonHelper var115 = this.config11.getValue();
         var59[0] = var115;
         ToJsonHelper var119 = this.config7.getValue();
         var59[1] = var119;
         ToJsonHelper var123 = this.config6.getValue();
         var59[2] = var123;
         ToJsonHelper var127 = this.config8.getValue();
         var59[3] = var127;
         ToJsonHelper var131 = this.config12.getValue();
         var59[4] = var131;
         ToJsonHelper var135 = this.config13.getValue();
         var59[5] = var135;
         var28.setValue560(var59);
      }
   }

   public void execute60() {
      if (this.isFlag84() && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            HitResult var7 = MINECRAFTCLIENT.crosshairTarget;
            BlockPos var214;
            if (var7 instanceof BlockHitResult) {
               BlockPos var9 = ((BlockHitResult)var7).getBlockPos();
               ClientWorld var27 = MINECRAFTCLIENT.world;
               BlockPos var2 = var9;
               if (var27.getBlockState(var2).getBlock() instanceof EnderChestBlock) {
                  BlockPos var31 = var9;
                  boolean var111 = this.config17.getValue();
                  boolean var32 = Helper144.method709(var31, var111);
                  return;
               }

               TweakMarco var33 = this;
               BlockPos var34 = var33.getBlockPos406();
               var214 = var34;
               BlockPos var35 = var214;
               if (var35 == null) {
                  return;
               }
            } else {
               TweakMarco var216 = this;
               BlockPos var217 = var216.getBlockPos406();
               var214 = var217;
               BlockPos var218 = var214;
               if (var218 == null) {
                  return;
               }
            }

            Direction var215 = method931(var214);
            if (var215 != null) {
               BlockPos var3 = var214;
               boolean var165 = this.config15.getValue();
               ScreenHotbarEnum var213 = this.config1.getValue();
               Helper126 var39 = new Helper126(var3, var0 -> {
                  Item var3x = var0.getItem();
                  boolean var12x;
                  if (var3x instanceof BlockItem && ((BlockItem)var3x).getBlock() instanceof EnderChestBlock) {
                     var12x = true;
                  } else {
                     var12x = false;
                  }

                  return var12x;
               }, var165, var213);
               Helper126 var10 = var39;
               boolean var41 = var10.method2067(4.5, false);
               if (var10.isFlag86()) {
                  int var12;
                  label73: {
                     label72: {
                        label71: {
                           int var11 = this.method77();
                           var12 = Managers.manager6.method77();
                           if (this.config16.getValue()) {
                              Object var55 = this.config1.getValue();
                              ScreenHotbarEnum var114 = ScreenHotbarEnum.Hotbar;
                              if (var55 != var114) {
                                 if (var11 != -1) {
                                    if (var11 != -2) {
                                       Manager6 var72 = Managers.manager6;
                                       int var123 = var11;
                                       var72.setValue83(var123);
                                       Helper112 var74 = var10.helper112;
                                       int var124 = var11;
                                       var74.setValue83(var124);
                                       if (var10.direction3 == null) {
                                          if (var10.direction != null) {
                                             BlockPos var80 = var10.blockPos;
                                             Direction var125 = var215;
                                             Hand var140 = Hand.MAIN_HAND;
                                             boolean var153 = var10.flag;
                                             boolean var185 = this.config17.getValue();
                                             Helper144.method2177(var80, var125, var140, var153, var185);
                                          }
                                       } else {
                                          BlockPos var87 = var10.blockPos;
                                          Direction var130 = var10.direction3;
                                          Hand var142 = Hand.MAIN_HAND;
                                          boolean var156 = var10.flag;
                                          boolean var195 = this.config17.getValue();
                                          Helper144.method2178(var87, var130, var142, var156, var195);
                                       }

                                       var10.execute52();
                                       Helper112 var83 = var10.helper112;
                                       int var126 = var11;
                                       var83.setValue199(var126);
                                       BlockPos var84 = var214;
                                       Direction var127 = var215;
                                       Hand var141 = Hand.MAIN_HAND;
                                       boolean var190 = this.config17.getValue();
                                       Helper144.method2179(var84, var127, var141, true, var190);
                                       Manager6 var85 = Managers.manager6;
                                       int var128 = var12;
                                       var85.setValue83(var128);
                                    } else {
                                       Helper112 var59 = var10.helper112;
                                       int var117 = var12;
                                       var59.setValue83(var117);
                                       if (var10.direction3 == null) {
                                          if (var10.direction != null) {
                                             BlockPos var65 = var10.blockPos;
                                             Direction var118 = var215;
                                             Hand var137 = Hand.MAIN_HAND;
                                             boolean var148 = var10.flag;
                                             boolean var170 = this.config17.getValue();
                                             Helper144.method2177(var65, var118, var137, var148, var170);
                                          }
                                       } else {
                                          BlockPos var71 = var10.blockPos;
                                          Direction var122 = var10.direction3;
                                          Hand var139 = Hand.MAIN_HAND;
                                          boolean var151 = var10.flag;
                                          boolean var180 = this.config17.getValue();
                                          Helper144.method2178(var71, var122, var139, var151, var180);
                                       }

                                       var10.execute52();
                                       Helper112 var68 = var10.helper112;
                                       int var119 = var12;
                                       var68.setValue199(var119);
                                       BlockPos var69 = var214;
                                       Direction var120 = var215;
                                       Hand var138 = Hand.MAIN_HAND;
                                       boolean var175 = this.config17.getValue();
                                       Helper144.method2179(var69, var120, var138, true, var175);
                                    }

                                    return;
                                 }

                                 Helper126 var219 = var10;
                                 Helper112 var220 = var219.helper112;
                                 int var223 = var12;
                                 var220.setValue83(var223);
                                 Helper126 var221 = var10;
                                 Direction var222 = var221.direction3;
                                 if (var222 != null) {
                                    break label72;
                                 }
                                 break label71;
                              }
                           }

                           Helper126 var88 = var10;
                           Helper112 var89 = var88.helper112;
                           int var131 = var12;
                           var89.setValue83(var131);
                           Helper126 var90 = var10;
                           Direction var91 = var90.direction3;
                           if (var91 != null) {
                              break label72;
                           }
                        }

                        if (var10.direction != null) {
                           BlockPos var95 = var10.blockPos;
                           Direction var132 = var215;
                           Hand var143 = Hand.MAIN_HAND;
                           boolean var158 = var10.flag;
                           boolean var200 = this.config17.getValue();
                           Helper144.method2177(var95, var132, var143, var158, var200);
                        }
                        break label73;
                     }

                     BlockPos var106 = var10.blockPos;
                     Direction var136 = var10.direction3;
                     Hand var145 = Hand.MAIN_HAND;
                     boolean var161 = var10.flag;
                     boolean var210 = this.config17.getValue();
                     Helper144.method2178(var106, var136, var145, var161, var210);
                  }

                  var10.execute52();
                  if (this.config16.getValue()) {
                     BlockPos var102 = var214;
                     Direction var133 = var215;
                     Hand var144 = Hand.MAIN_HAND;
                     boolean var205 = this.config17.getValue();
                     Helper144.method2179(var102, var133, var144, true, var205);
                  }

                  Helper112 var104 = var10.helper112;
                  int var134 = var12;
                  var104.setValue199(var134);
               }
            }
         }
      }
   }

   public void execute61() {
      if (this.isFlag84() && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            HitResult var7 = MINECRAFTCLIENT.crosshairTarget;
            BlockPos var226;
            if (var7 instanceof BlockHitResult) {
               BlockPos var9 = ((BlockHitResult)var7).getBlockPos();
               ClientWorld var27 = MINECRAFTCLIENT.world;
               BlockPos var2 = var9;
               if (var27.getBlockState(var2).getBlock() instanceof ShulkerBoxBlock) {
                  BlockPos var31 = var9;
                  boolean var118 = this.config17.getValue();
                  boolean var32 = Helper144.method709(var31, var118);
                  return;
               }

               TweakMarco var33 = this;
               BlockPos var34 = var33.method1538();
               var226 = var34;
               BlockPos var35 = var226;
               if (var35 == null) {
                  return;
               }
            } else {
               TweakMarco var228 = this;
               BlockPos var229 = var228.method1538();
               var226 = var229;
               BlockPos var230 = var226;
               if (var230 == null) {
                  return;
               }
            }

            Direction var227 = method931(var226);
            if (var227 != null) {
               BlockPos var3 = var226;
               boolean var177 = this.config15.getValue();
               ScreenHotbarEnum var225 = this.config1.getValue();
               Helper126 var39 = new Helper126(var3, var0 -> {
                  Item var3x = var0.getItem();
                  boolean var12x;
                  if (var3x instanceof BlockItem) {
                     if (((BlockItem)var3x).getBlock() instanceof ShulkerBoxBlock) {
                        var12x = true;
                     } else {
                        var12x = false;
                     }
                  } else {
                     var12x = false;
                  }

                  return var12x;
               }, var177, var225);
               Helper126 var10 = var39;
               boolean var41 = var10.method2067(4.5, false);
               Helper126 var42 = var10;
               Direction var122 = method932(var226);
               var42.direction3 = var122;
               if (var10.isFlag86()) {
                  int var12;
                  label88: {
                     label87: {
                        label86: {
                           int var11 = this.method77();
                           var12 = Managers.manager6.method77();
                           if (this.config16.getValue()) {
                              Object var56 = this.config1.getValue();
                              ScreenHotbarEnum var123 = ScreenHotbarEnum.Hotbar;
                              if (var56 != var123) {
                                 if (var11 != -1) {
                                    if (var11 != -2) {
                                       Manager6 var59 = Managers.manager6;
                                       int var126 = var11;
                                       var59.setValue83(var126);
                                       Helper112 var61 = var10.helper112;
                                       int var127 = var11;
                                       var61.setValue83(var127);
                                       if (var10.direction3 == null) {
                                          if (var10.direction != null) {
                                             BlockPos var76 = var10.blockPos;
                                             Direction var134 = var227;
                                             Hand var151 = Hand.MAIN_HAND;
                                             boolean var163 = var10.flag;
                                             boolean var192 = this.config17.getValue();
                                             Helper144.method2177(var76, var134, var151, var163, var192);
                                          }
                                       } else {
                                          BlockPos var65 = var10.blockPos;
                                          Direction var129 = var10.direction3;
                                          Hand var149 = Hand.MAIN_HAND;
                                          boolean var160 = var10.flag;
                                          boolean var182 = this.config17.getValue();
                                          Helper144.method2178(var65, var129, var149, var160, var182);
                                       }

                                       if (AntiRegear.getAntiRegearModule942() != null) {
                                          AntiRegear var67 = AntiRegear.getAntiRegearModule942();
                                          BlockPos var130 = var226;
                                          var67.setValue975(var130);
                                       }

                                       var10.execute52();
                                       Helper112 var70 = var10.helper112;
                                       int var131 = var11;
                                       var70.setValue199(var131);
                                       BlockPos var71 = var226;
                                       Direction var132 = var227;
                                       Hand var150 = Hand.MAIN_HAND;
                                       boolean var187 = this.config17.getValue();
                                       Helper144.method2179(var71, var132, var150, true, var187);
                                       Manager6 var72 = Managers.manager6;
                                       int var133 = var12;
                                       var72.setValue83(var133);
                                    } else {
                                       Helper112 var78 = var10.helper112;
                                       int var135 = var12;
                                       var78.setValue83(var135);
                                       if (var10.direction3 == null) {
                                          if (var10.direction != null) {
                                             BlockPos var92 = var10.blockPos;
                                             Direction var141 = var227;
                                             Hand var154 = Hand.MAIN_HAND;
                                             boolean var168 = var10.flag;
                                             boolean var207 = this.config17.getValue();
                                             Helper144.method2177(var92, var141, var154, var168, var207);
                                          }
                                       } else {
                                          BlockPos var82 = var10.blockPos;
                                          Direction var137 = var10.direction3;
                                          Hand var152 = Hand.MAIN_HAND;
                                          boolean var165 = var10.flag;
                                          boolean var197 = this.config17.getValue();
                                          Helper144.method2178(var82, var137, var152, var165, var197);
                                       }

                                       if (AntiRegear.getAntiRegearModule942() != null) {
                                          AntiRegear var84 = AntiRegear.getAntiRegearModule942();
                                          BlockPos var138 = var226;
                                          var84.setValue975(var138);
                                       }

                                       var10.execute52();
                                       Helper112 var87 = var10.helper112;
                                       int var139 = var12;
                                       var87.setValue199(var139);
                                       BlockPos var88 = var226;
                                       Direction var140 = var227;
                                       Hand var153 = Hand.MAIN_HAND;
                                       boolean var202 = this.config17.getValue();
                                       Helper144.method2179(var88, var140, var153, true, var202);
                                    }

                                    return;
                                 }

                                 Helper126 var231 = var10;
                                 Helper112 var232 = var231.helper112;
                                 int var235 = var12;
                                 var232.setValue83(var235);
                                 Helper126 var233 = var10;
                                 Direction var234 = var233.direction3;
                                 if (var234 != null) {
                                    break label87;
                                 }
                                 break label86;
                              }
                           }

                           Helper126 var93 = var10;
                           Helper112 var94 = var93.helper112;
                           int var142 = var12;
                           var94.setValue83(var142);
                           Helper126 var95 = var10;
                           Direction var96 = var95.direction3;
                           if (var96 != null) {
                              break label87;
                           }
                        }

                        if (var10.direction != null) {
                           BlockPos var100 = var10.blockPos;
                           Direction var143 = var227;
                           Hand var155 = Hand.MAIN_HAND;
                           boolean var170 = var10.flag;
                           boolean var212 = this.config17.getValue();
                           Helper144.method2177(var100, var143, var155, var170, var212);
                        }
                        break label88;
                     }

                     BlockPos var113 = var10.blockPos;
                     Direction var148 = var10.direction3;
                     Hand var157 = Hand.MAIN_HAND;
                     boolean var173 = var10.flag;
                     boolean var222 = this.config17.getValue();
                     Helper144.method2178(var113, var148, var157, var173, var222);
                  }

                  if (AntiRegear.getAntiRegearModule942() != null) {
                     AntiRegear var102 = AntiRegear.getAntiRegearModule942();
                     BlockPos var144 = var226;
                     var102.setValue975(var144);
                  }

                  var10.execute52();
                  if (this.config16.getValue()) {
                     BlockPos var109 = var226;
                     Direction var145 = var227;
                     Hand var156 = Hand.MAIN_HAND;
                     boolean var217 = this.config17.getValue();
                     Helper144.method2179(var109, var145, var156, true, var217);
                  }

                  Helper112 var111 = var10.helper112;
                  int var146 = var12;
                  var111.setValue199(var146);
               }
            }
         }
      }
   }

   private int method77() {
      ItemStack var3 = Managers.manager6.getItemStack370();
      int var4;
      if (!var3.isEmpty()) {
         if (var3.getItem() instanceof BlockItem) {
            return -2;
         }

         byte var13 = 0;
         var4 = var13;
      } else {
         byte var27 = 0;
         var4 = var27;
      }

      while (var4 < 9) {
         PlayerInventory var17 = MINECRAFTCLIENT.player.getInventory();
         int var26 = var4;
         ItemStack var5 = var17.getStack(var26);
         if (!var5.isEmpty()) {
            if (var5.getItem() instanceof BlockItem) {
               return var4;
            }

            var4++;
         } else {
            var4++;
         }
      }

      return -1;
   }

   public static Direction method931(BlockPos var0) {
      Direction var9 = null;
      double var10 = 1.7976931348623157E308;
      Direction[] var12 = Direction.values();
      int var13 = var12.length;
      int var14 = 0;

      while (true) {
         int var24 = var14;
         int var2 = var13;
         if (var24 >= var2) {
            return var9;
         }

         Direction[] var25 = var12;
         int var41 = var14;
         Direction var15 = var25[var41];
         Vec3d var29 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var43 = var0.toCenterPos();
         Direction var3 = var15;
         Vec3d var44 = var43.offset(var3, 0.5);
         double var16 = var29.distanceTo(var44);
         double var32 = var16;
         double var46 = var10;
         if (var32 < var46) {
            Helper127 var35 = Helper144.helper127;
            Direction var48 = var15;
            ClientWorld var50 = MINECRAFTCLIENT.world;
            ClientPlayerEntity var51 = MINECRAFTCLIENT.player;
            BlockState var52 = Blocks.SHULKER_BOX.getDefaultState();
            if (var35.method2085(var0, var48, var50, var51, var0, var52)) {
               var10 = var16;
               var9 = var15;
            }
         }

         var14++;
      }
   }

   public static Direction method932(BlockPos var0) {
      int var13 = var0.getY();
      int var50 = MINECRAFTCLIENT.world.getBottomY();
      if (var13 >= var50) {
         int var15 = var0.getY();
         int var53 = MINECRAFTCLIENT.world.getTopY();
         if (var15 >= var53) {
            return null;
         }

         Direction[] var6 = Direction.values();
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            int var20 = var8;
            int var54 = var7;
            if (var20 >= var54) {
               break;
            }

            label48: {
               Direction[] var21 = var6;
               int var55 = var8;
               Direction var9 = var21[var55];
               Direction var56 = var9;
               BlockPos var10 = var0.offset(var56);
               ClientWorld var26 = MINECRAFTCLIENT.world;
               BlockPos var57 = var10;
               BlockState var11 = var26.getBlockState(var57);
               Direction var59 = var9.getOpposite();
               BlockPos var12 = var0.offset(var59);
               ClientWorld var31 = MINECRAFTCLIENT.world;
               BlockPos var60 = var12;
               if (!var31.isAir(var60)) {
                  ClientWorld var34 = MINECRAFTCLIENT.world;
                  BlockPos var61 = var12;
                  if (var34.getBlockState(var61).getFluidState().isEmpty()) {
                     break label48;
                  }

                  BlockState var38 = var11;
                  BlockPos var62 = var10;
                  boolean var39 = Helper144.method2101(var38, var62);
                  if (var39) {
                     break label48;
                  }
               } else {
                  BlockState var67 = var11;
                  BlockPos var69 = var10;
                  boolean var68 = Helper144.method2101(var67, var69);
                  if (var68) {
                     break label48;
                  }
               }

               if (var11.isReplaceable()) {
                  var8++;
                  continue;
               }

               if (var11.getFluidState().isEmpty()) {
                  Helper127 var45 = Helper144.helper127;
                  BlockPos var63 = var10;
                  Direction var64 = var9.getOpposite();
                  ClientWorld var65 = MINECRAFTCLIENT.world;
                  ClientPlayerEntity var66 = MINECRAFTCLIENT.player;
                  if (var45.method2084(var63, var64, var65, var66)) {
                     return var9;
                  }
               }
            }

            var8++;
         }
      }

      return null;
   }

   public void execute62() {
      if (this.isFlag84()) {
         if (MINECRAFTCLIENT.player != null) {
            double var5 = MINECRAFTCLIENT.player.getEntityInteractionRange();
            EntityHitResult var22;
            if (Freecam.getFreecamModule1504() != null) {
               if (Freecam.getFreecamModule1504().isFlag84()) {
                  double var20 = var5;
                  Vec3d var46 = Freecam.getFreecamModule1504().getVec3d349();
                  float[] var47 = Freecam.getFreecamModule1504().method1110();
                  var22 = Helper108.method1951(var20, var46, var47);
               } else {
                  double var38 = var5;
                  var22 = Helper108.method1952(var38);
               }
            } else {
               double var48 = var5;
               var22 = Helper108.method1952(var48);
            }

            EntityHitResult var7 = var22;
            if (var7 != null) {
               Type var25 = var7.getType();
               Type var2 = Type.ENTITY;
               if (var25 == var2 && var7.getEntity() instanceof PlayerEntity var8) {
                  MsgManager var33 = Managers.msgManager;
                  Text var41 = var8.getName();
                  if (var33.method567(var41)) {
                     MsgManager var35 = Managers.msgManager;
                     Text var43 = var8.getName();
                     FRIENDEnum var36 = var35.method570(var43);
                  } else {
                     MsgManager var37 = Managers.msgManager;
                     Text var45 = var8.getName();
                     var37.setValue390(var45);
                  }
               }
            }
         }
      }
   }

   public void execute948() {
      if (this.isFlag84()) {
         if (MINECRAFTCLIENT.player != null) {
            Item var2 = Items.FIREWORK_ROCKET;
            ScreenHotbarEnum var31 = this.config1.getValue();
            Helper112 var9 = new Helper112(var2, var31);
            Helper112 var4 = var9.getHelper1121968();
            if (MINECRAFTCLIENT.player.isFallFlying()) {
               if (var4.isFlag84()) {
                  int var5 = Managers.manager6.method77();
                  Helper112 var18 = var4;
                  int var25 = var5;
                  var18.setValue83(var25);
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2x = Hand.MAIN_HAND;
                     float var7 = MINECRAFTCLIENT.player.getYaw();
                     float var9x = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2x, var0, var7, var9x);
                  });
                  NormalPacketEnum6 var23 = this.config2.getValue();
                  Hand var27 = Hand.MAIN_HAND;
                  var23.swing(var27);
                  Helper112 var24 = var4;
                  int var28 = var5;
                  var24.setValue199(var28);
               }
            }
         }
      }
   }

   public void execute949() {
      if (this.isFlag84()) {
         if (MINECRAFTCLIENT.player != null) {
            ItemCooldownManager var14 = MINECRAFTCLIENT.player.getItemCooldownManager();
            Item var2 = Items.ENDER_PEARL;
            if (!var14.isCoolingDown(var2)) {
               int var20 = this.config11.getValue().method76();
               int var51 = this.config7.getValue().method76();
               Helper112 var5;
               if (var20 == var51) {
                  if (MINECRAFTCLIENT.player.isFallFlying()) {
                     Item var3 = Items.FIREWORK_ROCKET;
                     ScreenHotbarEnum var62 = this.config1.getValue();
                     Helper112 var24 = new Helper112(var3, var62);
                     if (var24.getHelper1121968().isFlag84()) {
                        return;
                     }
                  }

                  Item var58 = Items.ENDER_PEARL;
                  TweakMarco var63 = this;
                  Config var64 = var63.config1;
                  Object var65 = var64.getValue();
                  ScreenHotbarEnum var66 = (ScreenHotbarEnum)var65;
                  Helper112 var27 = new Helper112(var58, var66);
                  Helper112 var28 = var27.getHelper1121968();
                  var5 = var28;
                  Helper112 var29 = var5;
                  boolean var30 = var29.isFlag84();
                  if (!var30) {
                     return;
                  }
               } else {
                  Item var71 = Items.ENDER_PEARL;
                  TweakMarco var72 = this;
                  Config var73 = var72.config1;
                  Object var74 = var73.getValue();
                  ScreenHotbarEnum var75 = (ScreenHotbarEnum)var74;
                  Helper112 var67 = new Helper112(var71, var75);
                  Helper112 var68 = var67.getHelper1121968();
                  var5 = var68;
                  Helper112 var69 = var5;
                  boolean var70 = var69.isFlag84();
                  if (!var70) {
                     return;
                  }
               }

               float var6 = MINECRAFTCLIENT.player.getYaw();
               float var7 = MINECRAFTCLIENT.player.getPitch();
               int var8 = Managers.manager6.method77();
               float var39 = var6;
               float var52 = var7;
               Helper110.method755(var39, var52);
               Helper112 var40 = var5;
               int var53 = var8;
               var40.setValue83(var53);
               SingleplayerManager var41 = Managers.singleplayerManager;
               float var54 = var6;
               float var59 = var7;
               var41.setValue614(var2x -> {
                  Hand var4 = Hand.MAIN_HAND;
                  return new PlayerInteractItemC2SPacket(var4, var2x, var54, var59);
               });
               NormalPacketEnum6 var45 = this.config2.getValue();
               Hand var56 = Hand.MAIN_HAND;
               var45.swing(var56);
               Helper112 var46 = var5;
               int var57 = var8;
               var46.setValue199(var57);
               Helper110.execute52();
            }
         }
      }
   }

   public void execute967() {
      if (this.isFlag84()) {
         if (MINECRAFTCLIENT.player != null) {
            Item var5 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2).getItem();
            int var7;
            if (var5 instanceof ArmorItem) {
               EquipmentSlot var24 = ((ArmorItem)var5).getSlotType();
               EquipmentSlot var79 = EquipmentSlot.CHEST;
               if (var24 == var79) {
                  int var109 = this.method397();
                  if (var109 != -1) {
                     int var40;
                     if (var109 < 9) {
                        var40 = var109 + 36;
                     } else {
                        var40 = var109;
                     }

                     int var110 = var40;
                     Manager6 var41 = Managers.manager6;
                     int var88 = var110;
                     int var42 = var41.method626(var88);
                     int var44 = Managers.manager6.method626(6);
                     Manager6 var45 = Managers.manager6;
                     int var90 = var110;
                     int var46 = var45.method626(var90);
                     if (this.config10.getValue() && !MINECRAFTCLIENT.player.isOnGround()) {
                        SingleplayerManager var55 = Managers.singleplayerManager;
                        ClientPlayerEntity var108 = MINECRAFTCLIENT.player;
                        Mode var4 = Mode.START_FALL_FLYING;
                        ClientCommandC2SPacket var91 = new ClientCommandC2SPacket(var108, var4);
                        var55.setValue612(var91);
                        MINECRAFTCLIENT.player.startFallFlying();
                        int var9 = -1;
                        int var10 = 0;

                        while (true) {
                           if (var10 >= 45) {
                              int var115 = var9;
                              byte var117 = -1;
                              if (var115 == var117) {
                                 return;
                              }
                              break;
                           }

                           PlayerInventory var63 = MINECRAFTCLIENT.player.getInventory();
                           int var93 = var10;
                           Item var65 = var63.getStack(var93).getItem();
                           Item var94 = Items.FIREWORK_ROCKET;
                           if (var65 == var94) {
                              var9 = var10;
                              int var67 = var9;
                              byte var95 = -1;
                              if (var67 == var95) {
                                 return;
                              }
                              break;
                           }

                           var10++;
                        }

                        if (var9 >= 9) {
                           Manager6 var69 = Managers.manager6;
                           int var97 = var9;
                           int var105 = Managers.manager6.method77();
                           var69.method203(var97, var105);
                           Managers.singleplayerManager.setValue614(var0 -> {
                              Hand var2 = Hand.MAIN_HAND;
                              float var7x = MINECRAFTCLIENT.player.getYaw();
                              float var9x = MINECRAFTCLIENT.player.getPitch();
                              return new PlayerInteractItemC2SPacket(var2, var0, var7x, var9x);
                           });
                           Manager6 var71 = Managers.manager6;
                           int var99 = var9;
                           int var107 = Managers.manager6.method77();
                           var71.method203(var99, var107);
                        } else {
                           int var111 = Managers.manager6.method77();
                           Manager6 var74 = Managers.manager6;
                           int var100 = var9;
                           var74.setValue83(var100);
                           Managers.singleplayerManager.setValue614(var0 -> {
                              Hand var2 = Hand.MAIN_HAND;
                              float var7x = MINECRAFTCLIENT.player.getYaw();
                              float var9x = MINECRAFTCLIENT.player.getPitch();
                              return new PlayerInteractItemC2SPacket(var2, var0, var7x, var9x);
                           });
                           Manager6 var76 = Managers.manager6;
                           int var102 = var111;
                           var76.setValue83(var102);
                        }

                        return;
                     }
                  }

                  return;
               }

               TweakMarco var25 = this;
               int var26 = var25.method396();
               var7 = var26;
               int var27 = var7;
               byte var80 = -1;
               if (var27 == var80) {
                  return;
               }
            } else {
               TweakMarco var112 = this;
               int var113 = var112.method396();
               var7 = var113;
               int var114 = var7;
               byte var116 = -1;
               if (var114 == var116) {
                  return;
               }
            }

            int var78;
            if (var7 < 9) {
               var78 = var7 + 36;
            } else {
               var78 = var7;
            }

            int var8 = var78;
            Manager6 var29 = Managers.manager6;
            int var82 = var8;
            int var30 = var29.method626(var82);
            int var32 = Managers.manager6.method626(6);
            Manager6 var33 = Managers.manager6;
            int var84 = var8;
            int var34 = var33.method626(var84);
         }
      }
   }

   private int method396() {
      int var3 = -1;

      for (int var4 = 0; var4 < 36; var4++) {
         PlayerInventory var12 = MINECRAFTCLIENT.player.getInventory();
         int var34 = var4;
         if (var12.getStack(var34).getItem() instanceof ArmorItem var6) {
            EquipmentSlot var20 = var6.getSlotType();
            EquipmentSlot var35 = EquipmentSlot.CHEST;
            if (var20 == var35) {
               label42: {
                  RegistryEntry var22 = var6.getMaterial();
                  RegistryEntry var36 = ArmorMaterials.NETHERITE;
                  if (var22 == var36) {
                     Object var25 = this.config9.getValue();
                     NetheriteDiamondEnum var37 = NetheriteDiamondEnum.Netherite;
                     if (var25 == var37) {
                        return var4;
                     }

                     ArmorItem var26 = var6;
                     RegistryEntry var27 = var26.getMaterial();
                     RegistryEntry var38 = ArmorMaterials.DIAMOND;
                     if (var27 != var38) {
                        break label42;
                     }
                  } else {
                     ArmorItem var40 = var6;
                     RegistryEntry var41 = var40.getMaterial();
                     RegistryEntry var43 = ArmorMaterials.DIAMOND;
                     if (var41 != var43) {
                        break label42;
                     }
                  }

                  Object var30 = this.config9.getValue();
                  NetheriteDiamondEnum var39 = NetheriteDiamondEnum.Diamond;
                  if (var30 == var39) {
                     return var4;
                  }

                  int var31 = var4;
                  var3 = var31;
                  continue;
               }

               int var42 = var4;
               var3 = var42;
            }
         }
      }

      return var3;
   }

   private int method397() {
      for (int var3 = 0; var3 < 36; var3++) {
         PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
         int var13 = var3;
         if (var8.getStack(var13).getItem() instanceof ElytraItem) {
            return var3;
         }
      }

      return -1;
   }

   private BlockPos getBlockPos406() {
      Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var11 = MINECRAFTCLIENT.player.getRotationVec(1.0F);
      Vec3d var26 = var10;
      Vec3d var100 = var11.multiply(4.5);
      Vec3d var12 = var26.add(var100);
      double var13 = 4.5;
      ClientWorld var31 = MINECRAFTCLIENT.world;
      Vec3d var5 = var10;
      Vec3d var6 = var12;
      ShapeType var7 = ShapeType.OUTLINE;
      FluidHandling var8 = FluidHandling.NONE;
      ClientPlayerEntity var169 = MINECRAFTCLIENT.player;
      RaycastContext var101 = new RaycastContext(var5, var6, var7, var8, var169);
      BlockHitResult var15 = var31.raycast(var101);
      Type var34 = var15.getType();
      Type var102 = Type.BLOCK;
      if (var34 == var102) {
         Vec3d var35 = var10;
         Vec3d var104 = var15.getPos();
         var13 = var35.distanceTo(var104);
      }

      BlockPos var16 = null;
      double var17 = 0.0;

      while (true) {
         double var41 = var17;
         double var119 = var13;
         if (!(var41 <= var119)) {
            if (var16 != null) {
               return var16;
            }

            if (!this.config14.getValue()) {
               return null;
            }

            double var170 = 0.0;

            while (var170 <= 4.5) {
               Vec3d var76 = var10;
               Vec3d var112 = var11;
               double var134 = var170;
               Vec3d var113 = var112.multiply(var134);
               Vec3d var172 = var76.add(var113);
               int var141 = (int)Math.floor(var172.x);
               int var156 = (int)Math.floor(var172.y);
               int var168 = (int)Math.floor(var172.z);
               BlockPos var78 = new BlockPos(var141, var156, var168);
               BlockPos var173 = var78;
               ClientWorld var80 = MINECRAFTCLIENT.world;
               BlockPos var115 = var173.up();
               if (!var80.getBlockState(var115).blocksMovement()) {
                  BlockPos var83 = var173;
                  Block var142 = Blocks.SHULKER_BOX;
                  if (!Helper138.method2145(var83, true, var142)) {
                     double var175 = var170;
                     double var177 = 0.2;
                     double var176 = var175 + var177;
                     var170 = var176;
                     continue;
                  }

                  if (this.config15.getValue()) {
                     return var173;
                  }

                  if (Helper144.method2182(var173, 4.5) != null) {
                     return var173;
                  }
               }

               double var93 = var170;
               double var143 = 0.2;
               double var95 = var93 + var143;
               var170 = var95;
            }

            return null;
         }

         Vec3d var44 = var10;
         Vec3d var105 = var11;
         double var121 = var17;
         Vec3d var106 = var105.multiply(var121);
         Vec3d var19 = var44.add(var106);
         int var128 = (int)Math.floor(var19.x);
         int var150 = (int)Math.floor(var19.y);
         int var162 = (int)Math.floor(var19.z);
         BlockPos var46 = new BlockPos(var128, var150, var162);
         BlockPos var20 = var46;
         ClientWorld var48 = MINECRAFTCLIENT.world;
         BlockPos var108 = var20.up();
         if (!var48.getBlockState(var108).blocksMovement()) {
            BlockPos var51 = var20;
            Block var129 = Blocks.ENDER_CHEST;
            if (Helper138.method2145(var51, true, var129)) {
               if (!this.config15.getValue()) {
                  if (Helper144.method2182(var20, 4.5) != null) {
                     BlockPos var60 = var20;
                     var16 = var60;
                  }
               } else {
                  BlockPos var174 = var20;
                  var16 = var174;
               }
            }
         }

         var17 += 0.2;
      }
   }

   private BlockPos method1538() {
      Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var11 = MINECRAFTCLIENT.player.getRotationVec(1.0F);
      Vec3d var26 = var10;
      Vec3d var92 = var11.multiply(4.5);
      Vec3d var12 = var26.add(var92);
      double var13 = 4.5;
      ClientWorld var31 = MINECRAFTCLIENT.world;
      Vec3d var5 = var10;
      Vec3d var6 = var12;
      ShapeType var7 = ShapeType.OUTLINE;
      FluidHandling var8 = FluidHandling.NONE;
      ClientPlayerEntity var153 = MINECRAFTCLIENT.player;
      RaycastContext var93 = new RaycastContext(var5, var6, var7, var8, var153);
      BlockHitResult var15 = var31.raycast(var93);
      Type var34 = var15.getType();
      Type var94 = Type.BLOCK;
      if (var34 == var94) {
         Vec3d var35 = var10;
         Vec3d var96 = var15.getPos();
         var13 = var35.distanceTo(var96);
      }

      BlockPos var16 = null;
      double var17 = 0.0;

      while (true) {
         double var41 = var17;
         double var103 = var13;
         if (!(var41 <= var103)) {
            if (var16 != null) {
               return var16;
            }

            if (this.config14.getValue()) {
               double var154 = 0.0;

               while (var154 <= 4.5) {
                  Vec3d var57 = var10;
                  Vec3d var97 = var11;
                  double var107 = var154;
                  Vec3d var98 = var97.multiply(var107);
                  Vec3d var19 = var57.add(var98);
                  int var114 = (int)Math.floor(var19.x);
                  int var134 = (int)Math.floor(var19.y);
                  int var146 = (int)Math.floor(var19.z);
                  BlockPos var59 = new BlockPos(var114, var134, var146);
                  BlockPos var20 = var59;
                  BlockPos var60 = var20;
                  Block var115 = Blocks.SHULKER_BOX;
                  if (Helper138.method2145(var60, true, var115)) {
                     if (this.config15.getValue()) {
                        return var20;
                     }

                     if (method932(var20) != null) {
                        return var20;
                     }

                     double var70 = var154;
                     double var116 = 0.2;
                     double var72 = var70 + var116;
                     var154 = var72;
                  } else {
                     double var158 = var154;
                     double var161 = 0.2;
                     double var159 = var158 + var161;
                     var154 = var159;
                  }
               }

               return null;
            }

            return null;
         }

         Vec3d var74 = var10;
         Vec3d var100 = var11;
         double var118 = var17;
         Vec3d var101 = var100.multiply(var118);
         Vec3d var156 = var74.add(var101);
         int var125 = (int)Math.floor(var156.x);
         int var140 = (int)Math.floor(var156.y);
         int var152 = (int)Math.floor(var156.z);
         BlockPos var76 = new BlockPos(var125, var140, var152);
         BlockPos var157 = var76;
         BlockPos var77 = var157;
         Block var126 = Blocks.SHULKER_BOX;
         if (Helper138.method2145(var77, true, var126)) {
            if (!this.config15.getValue()) {
               if (method932(var157) != null) {
                  BlockPos var86 = var157;
                  var16 = var86;
               }
            } else {
               BlockPos var160 = var157;
               var16 = var160;
            }
         }

         var17 += 0.2;
      }
   }
}
