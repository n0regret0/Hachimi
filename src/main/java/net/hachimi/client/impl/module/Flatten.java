package net.hachimi.client.impl.module;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper42;
import net.hachimi.client.util.Helper44;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class Flatten extends BlockPlacer {
   private static final Set<BlockPos> SET;
   private static Flatten flattenModule;
   public final Config<List<Block>> config2;
   public final Config<Integer> config6;
   public final Config<Integer> config7;
   public final Config<ScreenHotbarEnum> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Double> config11;
   public final Config<Boolean> config12;
   public final Config<Double> config13;
   public final Config<Boolean> config14;
   public final Config<Double> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Boolean> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<Boolean> r;
   private int q;

   public Flatten() {
      super("Flatten", "Flatten your ground", COMBATMISCEnum.COMBAT, 950);
      Block[] var190 = new Block[1];
      Block var10 = Blocks.OBSIDIAN;
      var190[0] = var10;
      BlockListConfig var72 = new BlockListConfig("Blocks", "What blocks to use for surround", var190);
      Config var33 = this.register(var72);
      this.config2 = var33;
      Integer var194 = 0;
      Integer var267 = 2;
      Integer var298 = 20;
      NumberConfig var73 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var194, var267, var298);
      Config var35 = this.register(var73);
      this.config6 = var35;
      Integer var198 = 1;
      Integer var270 = 1;
      Integer var300 = 8;
      NumberConfig var74 = new NumberConfig<>("BPT", "in places, number of blocks", var198, var270, var300);
      Config var37 = this.register(var74);
      this.config7 = var37;
      ScreenHotbarEnum var201 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var272 = ScreenHotbarEnum.values();
      EnumConfig var75 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var201, var272);
      Config var39 = this.register(var75);
      this.config8 = var39;
      Boolean var205 = false;
      BooleanConfig var76 = new BooleanConfig("Cover", "Only place covered blocks", var205);
      Config var41 = this.register(var76);
      this.config9 = var41;
      Boolean var209 = true;
      BooleanConfig var77 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var209);
      Config var43 = this.register(var77);
      this.config10 = var43;
      Double var214 = 0.0;
      Double var278 = 4.5;
      Double var303 = 6.0;
      NumberConfig var78 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var214, var278, var303);
      Config var45 = this.register(var78);
      this.config11 = var45;
      Boolean var218 = true;
      BooleanConfig var79 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var218);
      Config var47 = this.register(var79);
      this.config12 = var47;
      Double var223 = 0.0;
      Double var283 = 3.0;
      Double var306 = 6.0;
      NumberConfig var80 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var223, var283, var306);
      Config var49 = this.register(var80);
      this.config13 = var49;
      Boolean var227 = true;
      BooleanConfig var81 = new BooleanConfig("AssumeBreak", "Assuming it has been broken", var227);
      Config var51 = this.register(var81);
      this.config14 = var51;
      Double var232 = 0.0;
      Double var288 = 0.7;
      Double var309 = 2.0;
      NumberConfig var82 = new NumberConfig<>("BreakTime", "Break time", var232, var288, var309, () -> this.config14.getValue());
      Config var53 = this.register(var82);
      this.z = var53;
      Boolean var236 = false;
      BooleanConfig var83 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var236);
      Config var55 = this.register(var83);
      this.y = var55;
      Boolean var240 = true;
      BooleanConfig var84 = new BooleanConfig("Multi", "Not only place one block", var240);
      Config var57 = this.register(var84);
      this.x = var57;
      Boolean var244 = false;
      BooleanConfig var85 = new BooleanConfig("GroundOnly", "Works only when you are standing on blocks", var244);
      Config var59 = this.register(var85);
      this.w = var59;
      Boolean var248 = false;
      BooleanConfig var86 = new BooleanConfig("PhasedOnly", "Works only when you are phasing", var248);
      Config var61 = this.register(var86);
      this.v = var61;
      Boolean var252 = false;
      BooleanConfig var87 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var252);
      Config var63 = this.register(var87);
      this.u = var63;
      Boolean var256 = false;
      BooleanConfig var88 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var256);
      Config var65 = this.register(var88);
      this.t = var65;
      Boolean var260 = false;
      BooleanConfig var89 = new BooleanConfig("DisableOnJump", "Automatically disables when you jumping", var260);
      Config var67 = this.register(var89);
      this.s = var67;
      Boolean var264 = true;
      BooleanConfig var90 = new BooleanConfig("DisableOnDeath", "Toggles off when you die", var264);
      Config var69 = this.register(var90);
      this.r = var69;
      flattenModule = this;
   }

   public static Flatten getFlattenModule1182() {
      return flattenModule;
   }

   @Override
   public void execute54() {
      this.q = 0;
   }

   @Override
   public void onDisable() {
      SET.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label167: {
               SET.clear();
               if (this.s.getValue()) {
                  if (MINECRAFTCLIENT.player.input.jumping) {
                     this.execute53();
                     return;
                  }

                  Flatten var24 = this;
                  int var25 = var24.q;
                  if (var25 > 0) {
                     break label167;
                  }
               } else {
                  Flatten var158 = this;
                  int var159 = var158.q;
                  if (var159 > 0) {
                     break label167;
                  }
               }

               label142: {
                  label157: {
                     label140: {
                        label158: {
                           Blink var154;
                           label138: {
                              label159: {
                                 label136: {
                                    label160: {
                                       label134: {
                                          label161: {
                                             label132: {
                                                label165: {
                                                   int var132 = this.config6.getValue();
                                                   this.q = var132;
                                                   if (this.w.getValue() && !MINECRAFTCLIENT.player.isOnGround()) {
                                                      BlockPos var5 = MINECRAFTCLIENT.player.getBlockPos();
                                                      ClientWorld var39 = MINECRAFTCLIENT.world;
                                                      BlockPos var133 = var5;
                                                      if (!(var39.getBlockState(var133).getBlock() instanceof LadderBlock)) {
                                                         return;
                                                      }

                                                      Flatten var160 = this;
                                                      Config var161 = var160.v;
                                                      Object var162 = var161.getValue();
                                                      Boolean var163 = (Boolean)var162;
                                                      boolean var164 = var163;
                                                      if (!var164) {
                                                         break label165;
                                                      }
                                                   } else {
                                                      Flatten var43 = this;
                                                      Config var44 = var43.v;
                                                      Object var45 = var44.getValue();
                                                      Boolean var46 = (Boolean)var45;
                                                      boolean var47 = var46;
                                                      if (!var47) {
                                                         break label165;
                                                      }
                                                   }

                                                   if (!Velocity.isFlag765()) {
                                                      return;
                                                   }

                                                   Flatten var49 = this;
                                                   Config var50 = var49.u;
                                                   Object var51 = var50.getValue();
                                                   Boolean var52 = (Boolean)var51;
                                                   boolean var53 = var52;
                                                   if (!var53) {
                                                      break label161;
                                                   }
                                                   break label132;
                                                }

                                                Flatten var165 = this;
                                                Config var166 = var165.u;
                                                Object var167 = var166.getValue();
                                                Boolean var168 = (Boolean)var167;
                                                boolean var169 = var168;
                                                if (!var169) {
                                                   break label161;
                                                }
                                             }

                                             if (MINECRAFTCLIENT.player.isFallFlying()) {
                                                return;
                                             }

                                             Flatten var57 = this;
                                             Config var58 = var57.t;
                                             Object var59 = var58.getValue();
                                             Boolean var60 = (Boolean)var59;
                                             boolean var61 = var60;
                                             if (!var61) {
                                                break label160;
                                             }
                                             break label134;
                                          }

                                          Flatten var170 = this;
                                          Config var171 = var170.t;
                                          Object var172 = var171.getValue();
                                          Boolean var173 = (Boolean)var172;
                                          boolean var174 = var173;
                                          if (!var174) {
                                             break label160;
                                          }
                                       }

                                       if (MINECRAFTCLIENT.player.isInFluid()) {
                                          return;
                                       }

                                       Flatten var65 = this;
                                       Config var66 = var65.config1;
                                       Object var67 = var66.getValue();
                                       Boolean var68 = (Boolean)var67;
                                       boolean var69 = var68;
                                       if (var69) {
                                          break label159;
                                       }
                                       break label136;
                                    }

                                    Flatten var175 = this;
                                    Config var176 = var175.config1;
                                    Object var177 = var176.getValue();
                                    Boolean var178 = (Boolean)var177;
                                    boolean var179 = var178;
                                    if (var179) {
                                       break label159;
                                    }
                                 }

                                 if (MINECRAFTCLIENT.player.isUsingItem()) {
                                    return;
                                 }

                                 Blink var73 = Blink.getBlinkModule1255();
                                 var154 = var73;
                                 Blink var74 = var154;
                                 if (var74 == null) {
                                    break label158;
                                 }
                                 break label138;
                              }

                              Blink var180 = Blink.getBlinkModule1255();
                              var154 = var180;
                              Blink var181 = var154;
                              if (var181 == null) {
                                 break label158;
                              }
                           }

                           if (var154.isFlag84()) {
                              return;
                           }

                           Flatten var77 = this;
                           Config var78 = var77.x;
                           Object var79 = var78.getValue();
                           Boolean var80 = (Boolean)var79;
                           boolean var81 = var80;
                           if (!var81) {
                              break label157;
                           }
                           break label140;
                        }

                        Flatten var182 = this;
                        Config var183 = var182.x;
                        Object var184 = var183.getValue();
                        Boolean var185 = (Boolean)var184;
                        boolean var186 = var185;
                        if (!var186) {
                           break label157;
                        }
                     }

                     List var155 = Helper149.method599(MINECRAFTCLIENT.player.getPos());
                     Iterator var156 = var155.iterator();

                     while (true) {
                        if (!var156.hasNext()) {
                           break label142;
                        }

                        BlockPos var157 = (BlockPos)var156.next();
                        BlockPos var9 = var157.down();
                        List var116 = var155;
                        BlockPos var145 = var9;
                        if (!var116.contains(var145)) {
                           if (this.config9.getValue()) {
                              ClientPlayerEntity var124 = MINECRAFTCLIENT.player;
                              BlockPos var153 = var157;
                              Box var146 = new Box(var153);
                              if (Helper138.method922(var124, var146)) {
                                 Set var126 = SET;
                                 BlockPos var147 = var9;
                                 boolean var127 = var126.add(var147);
                              }
                           } else {
                              Set var189 = SET;
                              BlockPos var195 = var9;
                              boolean var190 = var189.add(var195);
                           }
                        }
                     }
                  }

                  if (this.config9.getValue()) {
                     ClientPlayerEntity var88 = MINECRAFTCLIENT.player;
                     BlockPos var152 = MINECRAFTCLIENT.player.getBlockPos();
                     Box var134 = new Box(var152);
                     if (Helper138.method922(var88, var134)) {
                        Set var90 = SET;
                        MinecraftClient var135 = MINECRAFTCLIENT;
                        ClientPlayerEntity var136 = var135.player;
                        BlockPos var137 = var136.getBlockPos();
                        BlockPos var138 = var137.down();
                        boolean var91 = var90.add(var138);
                     }
                  } else {
                     Set var187 = SET;
                     MinecraftClient var191 = MINECRAFTCLIENT;
                     ClientPlayerEntity var192 = var191.player;
                     BlockPos var193 = var192.getBlockPos();
                     BlockPos var194 = var193.down();
                     boolean var188 = var187.add(var194);
                  }
               }

               int var6 = 0;

               for (BlockPos var139 : SET) {
                  if (this.method438(var139)) {
                     var6++;
                  }

                  int var102 = var6;
                  int var144 = this.config7.getValue();
                  if (var102 >= var144) {
                     return;
                  }
               }

               return;
            }

            int var149 = this.q - 1;
            this.q = var149;
         }
      }
   }

   private boolean method438(BlockPos var1) {
      List var51 = this.config2.getValue();
      boolean var67 = this.y.getValue();
      ScreenHotbarEnum var80 = this.config8.getValue();
      Helper126 var2 = new Helper126(var1, var51, var67, var80);
      Helper126 var7 = var2;
      Helper42 var8 = Managers.manager16.method707(var1);
      if (this.config14.getValue() && var8 != null) {
         Helper44 var18 = var8.helper44;
         long var35 = (long)(this.z.getValue() * 1000.0);
         if (var18.method722(var35)) {
            Helper126 var93 = var7;
            Flatten var95 = this;
            Config var96 = var95.config11;
            Object var97 = var96.getValue();
            Double var98 = (Double)var97;
            double var99 = var98;
            Flatten var105 = this;
            Config var106 = var105.config10;
            Object var107 = var106.getValue();
            Boolean var108 = (Boolean)var107;
            boolean var109 = var108;
            Flatten var115 = this;
            Config var116 = var115.config12;
            Object var117 = var116.getValue();
            Boolean var118 = (Boolean)var117;
            boolean var119 = var118;
            Flatten var125 = this;
            Config var126 = var125.config13;
            Object var127 = var126.getValue();
            Double var128 = (Double)var127;
            double var129 = var128;
            return var93.method2075(var99, var109, var119, var129);
         } else if (!var8.flag1) {
            Helper126 var94 = var7;
            Flatten var100 = this;
            Config var101 = var100.config11;
            Object var102 = var101.getValue();
            Double var103 = (Double)var102;
            double var104 = var103;
            Flatten var110 = this;
            Config var111 = var110.config10;
            Object var112 = var111.getValue();
            Boolean var113 = (Boolean)var112;
            boolean var114 = var113;
            Flatten var120 = this;
            Config var121 = var120.config12;
            Object var122 = var121.getValue();
            Boolean var123 = (Boolean)var122;
            boolean var124 = var123;
            Flatten var130 = this;
            Config var131 = var130.config13;
            Object var132 = var131.getValue();
            Double var133 = (Double)var132;
            double var134 = var133;
            return var94.method2071(var104, var114, var124, var134);
         } else {
            Helper126 var22 = var7;
            Flatten var37 = this;
            Config var38 = var37.config11;
            Object var39 = var38.getValue();
            Double var40 = (Double)var39;
            double var41 = var40;
            Flatten var54 = this;
            Config var55 = var54.config10;
            Object var56 = var55.getValue();
            Boolean var57 = (Boolean)var56;
            boolean var58 = var57;
            Flatten var68 = this;
            Config var69 = var68.config12;
            Object var70 = var69.getValue();
            Boolean var71 = (Boolean)var70;
            boolean var72 = var71;
            Flatten var81 = this;
            Config var82 = var81.config13;
            Object var83 = var82.getValue();
            Double var84 = (Double)var83;
            double var85 = var84;
            return var22.method2075(var41, var58, var72, var85);
         }
      } else {
         Helper126 var24 = var7;
         Flatten var43 = this;
         Config var44 = var43.config11;
         Object var45 = var44.getValue();
         Double var46 = (Double)var45;
         double var47 = var46;
         Flatten var59 = this;
         Config var60 = var59.config10;
         Object var61 = var60.getValue();
         Boolean var62 = (Boolean)var61;
         boolean var63 = var62;
         Flatten var73 = this;
         Config var74 = var73.config12;
         Object var75 = var74.getValue();
         Boolean var76 = (Boolean)var75;
         boolean var77 = var76;
         Flatten var87 = this;
         Config var88 = var87.config13;
         Object var89 = var88.getValue();
         Double var90 = (Double)var89;
         double var91 = var90;
         return var24.method2071(var47, var63, var77, var91);
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && var1.getPacket417() instanceof DeathMessageS2CPacket var4) {
         ClientWorld var16 = MINECRAFTCLIENT.world;
         int var24 = var4.playerId();
         Entity var17 = var16.getEntityById(var24);
         ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
         if (var17 == var26 && this.r.getValue()) {
            this.execute53();
         }
      }
   }

   static {
      HashSet var0 = new HashSet();
      SET = var0;
   }
}
