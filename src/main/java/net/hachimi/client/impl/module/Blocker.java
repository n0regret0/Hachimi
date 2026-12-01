package net.hachimi.client.impl.module;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper42;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.LadderBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class Blocker extends BlockPlacer {
   private static final Set<BlockPos> SET;
   private static Blocker blockerModule;
   public final Config<Integer> config2;
   public final Config<ScreenHotbarEnum> config6;
   public final Config<Boolean> config7;
   public final Config<Double> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   private int intVal13;

   public Blocker() {
      super("Blocker", "Magic to prevents crystals", COMBATMISCEnum.COMBAT);
      Integer var89 = 0;
      Integer var119 = 0;
      Integer var131 = 20;
      NumberConfig var38 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var89, var119, var131);
      Config var21 = this.register(var38);
      this.config2 = var21;
      ScreenHotbarEnum var92 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var121 = ScreenHotbarEnum.values();
      EnumConfig var39 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var92, var121);
      Config var23 = this.register(var39);
      this.config6 = var23;
      Boolean var96 = true;
      BooleanConfig var40 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var96);
      Config var25 = this.register(var40);
      this.config7 = var25;
      Double var101 = 0.0;
      Double var126 = 0.9;
      Double var134 = 1.0;
      NumberConfig var41 = new NumberConfig<>("Progress", "Mining progress to active blocker", var101, var126, var134);
      Config var27 = this.register(var41);
      this.config8 = var27;
      Boolean var105 = false;
      BooleanConfig var42 = new BooleanConfig("GroundOnly", "Works only when you are standing on blocks", var105);
      Config var29 = this.register(var42);
      this.config9 = var29;
      Boolean var109 = false;
      BooleanConfig var43 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var109);
      Config var31 = this.register(var43);
      this.config10 = var31;
      Boolean var113 = false;
      BooleanConfig var44 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var113);
      Config var33 = this.register(var44);
      this.config11 = var33;
      Boolean var117 = true;
      BooleanConfig var45 = new BooleanConfig("SurroundOnly", "Only working when surround/selftrap toggled on", var117);
      Config var35 = this.register(var45);
      this.config12 = var35;
      blockerModule = this;
   }

   public static Blocker getBlockerModule1173() {
      return blockerModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.intVal13 > 0) {
               int var139 = this.intVal13 - 1;
               this.intVal13 = var139;
            } else {
               boolean var137;
               label167: {
                  label166: {
                     SelfTrap var15;
                     label165: {
                        label174: {
                           Surround var191;
                           label163: {
                              label175: {
                                 label161: {
                                    label176: {
                                       label159: {
                                          label177: {
                                             label157: {
                                                label156: {
                                                   Blink var13 = Blink.getBlinkModule1255();
                                                   if (var13 != null) {
                                                      if (var13.isFlag84()) {
                                                         return;
                                                      }

                                                      Blocker var36 = this;
                                                      Config var37 = var36.config9;
                                                      Object var38 = var37.getValue();
                                                      Boolean var39 = (Boolean)var38;
                                                      boolean var40 = var39;
                                                      if (!var40) {
                                                         break label156;
                                                      }
                                                   } else {
                                                      Blocker var193 = this;
                                                      Config var194 = var193.config9;
                                                      Object var195 = var194.getValue();
                                                      Boolean var196 = (Boolean)var195;
                                                      boolean var197 = var196;
                                                      if (!var197) {
                                                         break label156;
                                                      }
                                                   }

                                                   if (!MINECRAFTCLIENT.player.isOnGround()) {
                                                      BlockPos var14 = MINECRAFTCLIENT.player.getBlockPos();
                                                      ClientWorld var48 = MINECRAFTCLIENT.world;
                                                      BlockPos var140 = var14;
                                                      if (!(var48.getBlockState(var140).getBlock() instanceof LadderBlock)) {
                                                         return;
                                                      }

                                                      Blocker var52 = this;
                                                      Config var53 = var52.config10;
                                                      Object var54 = var53.getValue();
                                                      Boolean var55 = (Boolean)var54;
                                                      boolean var56 = var55;
                                                      if (!var56) {
                                                         break label177;
                                                      }
                                                      break label157;
                                                   }
                                                }

                                                Blocker var198 = this;
                                                Config var199 = var198.config10;
                                                Object var200 = var199.getValue();
                                                Boolean var201 = (Boolean)var200;
                                                boolean var202 = var201;
                                                if (!var202) {
                                                   break label177;
                                                }
                                             }

                                             if (MINECRAFTCLIENT.player.isFallFlying()) {
                                                return;
                                             }

                                             Blocker var60 = this;
                                             Config var61 = var60.config11;
                                             Object var62 = var61.getValue();
                                             Boolean var63 = (Boolean)var62;
                                             boolean var64 = var63;
                                             if (!var64) {
                                                break label176;
                                             }
                                             break label159;
                                          }

                                          Blocker var203 = this;
                                          Config var204 = var203.config11;
                                          Object var205 = var204.getValue();
                                          Boolean var206 = (Boolean)var205;
                                          boolean var207 = var206;
                                          if (!var207) {
                                             break label176;
                                          }
                                       }

                                       if (MINECRAFTCLIENT.player.isInFluid()) {
                                          return;
                                       }

                                       Blocker var68 = this;
                                       Config var69 = var68.config1;
                                       Object var70 = var69.getValue();
                                       Boolean var71 = (Boolean)var70;
                                       boolean var72 = var71;
                                       if (var72) {
                                          break label175;
                                       }
                                       break label161;
                                    }

                                    Blocker var208 = this;
                                    Config var209 = var208.config1;
                                    Object var210 = var209.getValue();
                                    Boolean var211 = (Boolean)var210;
                                    boolean var212 = var211;
                                    if (var212) {
                                       break label175;
                                    }
                                 }

                                 if (MINECRAFTCLIENT.player.isUsingItem()) {
                                    return;
                                 }

                                 Surround var76 = Surround.getSurroundModule1220();
                                 var191 = var76;
                                 SelfTrap var77 = SelfTrap.getSelfTrapModule1216();
                                 var15 = var77;
                                 Surround var78 = var191;
                                 if (var78 == null) {
                                    break label174;
                                 }
                                 break label163;
                              }

                              Surround var213 = Surround.getSurroundModule1220();
                              var191 = var213;
                              SelfTrap var214 = SelfTrap.getSelfTrapModule1216();
                              var15 = var214;
                              Surround var215 = var191;
                              if (var215 == null) {
                                 break label174;
                              }
                           }

                           if (var191.isFlag84()) {
                              var137 = true;
                              break label167;
                           }

                           SelfTrap var81 = var15;
                           if (var81 == null) {
                              break label166;
                           }
                           break label165;
                        }

                        SelfTrap var216 = var15;
                        if (var216 == null) {
                           break label166;
                        }
                     }

                     if (var15.isFlag84()) {
                        var137 = true;
                     } else {
                        var137 = false;
                     }
                     break label167;
                  }

                  var137 = false;
               }

               boolean var16 = var137;
               Helper112 var17;
               if (this.config12.getValue()) {
                  if (!var16) {
                     return;
                  }

                  Item var154 = Items.FIREWORK_ROCKET;
                  Blocker var4 = this;
                  Config var170 = var4.config6;
                  Object var171 = var170.getValue();
                  ScreenHotbarEnum var172 = (ScreenHotbarEnum)var171;
                  Helper112 var90 = new Helper112(var154, var172);
                  Helper112 var91 = var90.getHelper1121969();
                  var17 = var91;
                  Helper112 var92 = var17;
                  boolean var93 = var92.isFlag84();
                  if (!var93) {
                     return;
                  }
               } else {
                  Item var225 = Items.FIREWORK_ROCKET;
                  Blocker var192 = this;
                  Config var226 = var192.config6;
                  Object var227 = var226.getValue();
                  ScreenHotbarEnum var228 = (ScreenHotbarEnum)var227;
                  Helper112 var217 = new Helper112(var225, var228);
                  Helper112 var218 = var217.getHelper1121969();
                  var17 = var218;
                  Helper112 var219 = var17;
                  boolean var220 = var219.isFlag84();
                  if (!var220) {
                     return;
                  }
               }

               this.execute60();
               int var18 = Managers.manager6.method77();
               Iterator var19 = SET.iterator();

               label113:
               while (true) {
                  BlockPos var20;
                  Iterator var23;
                  while (true) {
                     if (!var19.hasNext()) {
                        return;
                     }

                     var20 = (BlockPos)var19.next();
                     AutoCrystal var21 = AutoCrystal.getAutoCrystalModule1001();
                     if (var21 != null) {
                        AutoCrystal var106 = var21;
                        BlockPos var142 = var20.down();
                        if (var106.method603(var142)) {
                           Manager16 var108 = Managers.manager16;
                           BlockPos var143 = var20;
                           Helper42 var22 = var108.method707(var143);
                           if (var22 != null) {
                              double var112 = var22.method715();
                              double var159 = this.config8.getValue();
                              if (!(var112 >= var159)) {
                                 if (!var22.flag1) {
                                    continue;
                                 }

                                 MinecraftClient var221 = MINECRAFTCLIENT;
                                 ClientWorld var222 = var221.world;
                                 Iterable var223 = var222.getEntities();
                                 Iterator var224 = var223.iterator();
                                 var23 = var224;
                                 break;
                              }

                              MinecraftClient var117 = MINECRAFTCLIENT;
                              ClientWorld var118 = var117.world;
                              Iterable var119 = var118.getEntities();
                              Iterator var120 = var119.iterator();
                              var23 = var120;
                              break;
                           }
                        }
                     }
                  }

                  while (var23.hasNext()) {
                     Entity var24 = (Entity)var23.next();
                     if (var24 instanceof FireworkRocketEntity) {
                        double var168 = var20.getX();
                        double var174 = var20.getY();
                        double var177 = var20.getZ();
                        double var181 = var20.getX() + 1;
                        double var185 = var20.getY() + 2;
                        double var189 = var20.getZ() + 1;
                        Box var134 = new Box(var168, var174, var177, var181, var185, var189);
                        Box var135 = var134;
                        Box var153 = var24.getBoundingBox();
                        if (var135.intersects(var153)) {
                           continue label113;
                        }
                     }
                  }

                  int var148 = this.config2.getValue();
                  this.intVal13 = var148;
                  Helper112 var124 = var17;
                  int var149 = var18;
                  var124.setValue83(var149);
                  BlockPos var126 = var20.down();
                  Direction var150 = Direction.UP;
                  boolean var165 = this.config7.getValue();
                  boolean var127 = Helper144.method1209(var126, var150, var165);
                  Helper112 var128 = var17;
                  int var151 = var18;
                  var128.setValue199(var151);
               }
            }
         }
      }
   }

   private void execute60() {
      SET.clear();
      List<BlockPos> var3 = Helper149.method599(MINECRAFTCLIENT.player.getPos());

      for (BlockPos var5 : var3) {
         Direction[] var6 = Helper137.ARRAY1;
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            int var26 = var8;
            int var2 = var7;
            if (var26 >= var2) {
               break;
            }

            Direction[] var27 = var6;
            int var35 = var8;
            Direction var9 = var27[var35];
            BlockPos var29 = var5;
            Direction var36 = var9;
            BlockPos var10 = var29.offset(var36);
            List var31 = var3;
            BlockPos var37 = var10;
            if (!var31.contains(var37)) {
               Set var33 = SET;
               BlockPos var38 = var10;
               boolean var34 = var33.add(var38);
            }

            var8++;
         }
      }
   }

   @Override
   public void onDisable() {
      SET.clear();
   }

   static {
      HashSet var0 = new HashSet();
      SET = var0;
   }
}
