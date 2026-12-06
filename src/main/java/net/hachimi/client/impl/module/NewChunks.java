package net.hachimi.client.impl.module;

import com.google.common.collect.Sets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper134;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;

public class NewChunks extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Integer> config6;
   Config<Color> config7;
   Config<Color> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Color> config12;
   private final Set<ChunkPos> set;
   private final Set<ChunkPos> set13;
   private final List<BlockPos> list;

   public NewChunks() {
      super("NewChunks", "Highlights chunks that have been recently generated", COMBATMISCEnum.EXPLOITS);
      Boolean var104 = true;
      BooleanConfig var47 = new BooleanConfig("NewChunks", "Shows new chunks", var104);
      Config var25 = this.register(var47);
      this.config1 = var25;
      Boolean var108 = false;
      BooleanConfig var48 = new BooleanConfig("OldChunks", "Shows old chunks", var108);
      Config var27 = this.register(var48);
      this.config2 = var27;
      Integer var112 = -64;
      Integer var137 = 0;
      Integer var148 = 256;
      NumberConfig var49 = new NumberConfig<>("YLevel", "The rendering y level", var112, var137, var148);
      Config var29 = this.register(var49);
      this.config6 = var29;
      Color var115 = Color.GREEN;
      ColorConfig var50 = new ColorConfig("NewChunksColor", "The color for rendering new chunks", var115, false, true, () -> this.config1.getValue());
      Config var31 = this.register(var50);
      this.config7 = var31;
      Color var118 = Color.RED;
      ColorConfig var51 = new ColorConfig("OldChunksColor", "The color for rendering old chunks", var118, false, false, () -> this.config2.getValue());
      Config var33 = this.register(var51);
      this.config8 = var33;
      Boolean var122 = false;
      BooleanConfig var52 = new BooleanConfig("SpawnerDetector", "Shows activated spawners", var122);
      Config var35 = this.register(var52);
      this.config9 = var35;
      Boolean var126 = true;
      BooleanConfig var53 = new BooleanConfig("SpawnerRange", "Show spawner range", var126);
      Config var37 = this.register(var53);
      this.config10 = var37;
      Boolean var130 = true;
      BooleanConfig var54 = new BooleanConfig("Notify", "Notify in chat when an activated spawner is found", var130, () -> false);
      Config var39 = this.register(var54);
      this.config11 = var39;
      Color var133 = Color.MAGENTA;
      ColorConfig var55 = new ColorConfig("SpawnerColor", "The color of the tracked spawners", var133, false, false);
      Config var41 = this.register(var55);
      this.config12 = var41;
      Set var42 = Sets.newConcurrentHashSet();
      this.set = var42;
      Set var43 = Sets.newConcurrentHashSet();
      this.set13 = var43;
      ArrayList var44 = new ArrayList();
      this.list = var44;
   }

   @Override
   public void onDisable() {
      this.list.clear();
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.set.clear();
      this.set13.clear();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.world == null) {
         return;
      }
      StageEvent.EventStage var16 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var16 == var3) {
         Iterator var8 = Helper134.getList522().iterator();

         while (true) {
            BlockPos var11;
            while (true) {
               if (!var8.hasNext()) {
                  net.minecraft.entity.Entity cameraEntity = MINECRAFTCLIENT.getCameraEntity();
                  if (cameraEntity == null) {
                     return;
                  }
                  BlockPos var113 = cameraEntity.getBlockPos();
                  double var114 = MINECRAFTCLIENT.options.getViewDistance().getValue() * 16;
                  List<BlockPos> var77 = this.list;
                  BlockPos var94 = var113;
                  double var99 = var114;
                  boolean var78 = var77.removeIf(var3x -> {
                     boolean var9x;
                     if (!var94.isWithinDistance(var3x, var99)) {
                        var9x = true;
                     } else {
                        var9x = false;
                     }

                     return var9x;
                  });
                  return;
               }

               BlockEntity var9 = (BlockEntity)var8.next();
               if (var9 instanceof MobSpawnerBlockEntity var10 && var10.getLogic().spawnDelay != 20) {
                  RegistryKey var33 = MINECRAFTCLIENT.world.getRegistryKey();
                  RegistryKey var80 = World.NETHER;
                  if (var33 == var80) {
                     if (var10.getLogic().spawnDelay != 0) {
                        MobSpawnerBlockEntity var116 = var10;
                        BlockPos var117 = var116.getPos();
                        var11 = var117;
                        NewChunks var118 = this;
                        List var119 = var118.list;
                        BlockPos var121 = var11;
                        boolean var120 = var119.contains(var121);
                        if (var120) {
                           continue;
                        }
                        break;
                     }
                  } else {
                     MobSpawnerBlockEntity var37 = var10;
                     BlockPos var38 = var37.getPos();
                     var11 = var38;
                     NewChunks var39 = this;
                     List var40 = var39.list;
                     BlockPos var81 = var11;
                     boolean var41 = var40.contains(var81);
                     if (var41) {
                        continue;
                     }
                     break;
                  }
               }
            }

            for (int var12 = -16; var12 < 17; var12++) {
               int var13 = -16;

               label72:
               while (var13 < 17) {
                  for (int var14 = -16; var14 < 17; var14++) {
                     int var96 = var11.getX();
                     int var5 = var12;
                     int var97 = var96 + var5;
                     int var102 = var11.getY();
                     int var6 = var13;
                     int var103 = var102 + var6;
                     int var107 = var11.getZ();
                     int var7 = var14;
                     int var108 = var107 + var7;
                     BlockPos var48 = new BlockPos(var97, var103, var108);
                     BlockPos var15 = var48;
                     ClientWorld var50 = MINECRAFTCLIENT.world;
                     BlockPos var85 = var15;
                     Block var52 = var50.getBlockState(var85).getBlock();
                     Block var86 = Blocks.CHEST;
                     if (var52 == var86) {
                        List var54 = this.list;
                        BlockPos var87 = var11;
                        boolean var55 = var54.add(var87);
                        if (this.config11.getValue()) {
                           Object[] var90 = new Object[2];
                           String var110 = this.name;
                           var90[0] = var110;
                           String var112 = var11.toShortString();
                           var90[1] = var112;
                           String var63 = String.format("§s[%s]§f Located activated spawner at %s!", var90);
                           int var92 = var11.hashCode();
                           HachimiHelper2.method1845(var63, var92);
                        }

                        var13++;
                        continue label72;
                     }
                  }

                  var13++;
               }
            }
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      label59: {
         label52: {
            label56: {
               Helper10.execute142();
               if (this.config1.getValue()) {
                  for (ChunkPos var15 : this.set) {
                     MatrixStack var29 = var1.getMatrixStack135();
                     double var87 = var15.getStartX();
                     double var120 = this.config6.getValue().intValue();
                     double var130 = var15.getStartZ();
                     double var139 = var15.getEndX() + 1.0;
                     double var152 = this.config6.getValue().intValue();
                     double var166 = var15.getEndZ() + 1.0;
                     Box var3 = new Box(var87, var120, var130, var139, var152, var166);
                     int var93 = this.config7.getValue().getRGB();
                     Helper12.method170(var29, var3, 1.5F, var93);
                  }

                  NewChunks var30 = this;
                  Config var31 = var30.config2;
                  Object var32 = var31.getValue();
                  Boolean var33 = (Boolean)var32;
                  boolean var34 = var33;
                  if (!var34) {
                     break label56;
                  }
               } else {
                  NewChunks var180 = this;
                  Config var181 = var180.config2;
                  Object var182 = var181.getValue();
                  Boolean var183 = (Boolean)var182;
                  boolean var184 = var183;
                  if (!var184) {
                     break label56;
                  }
               }

               for (ChunkPos var179 : this.set13) {
                  MatrixStack var68 = var1.getMatrixStack135();
                  double var109 = var179.getStartX();
                  double var127 = this.config6.getValue().intValue();
                  double var134 = var179.getStartZ();
                  double var145 = var179.getEndX() + 1.0;
                  double var161 = this.config6.getValue().intValue();
                  double var172 = var179.getEndZ() + 1.0;
                  Box var73 = new Box(var109, var127, var134, var145, var161, var172);
                  int var115 = this.config8.getValue().getRGB();
                  Helper12.method170(var68, var73, 1.5F, var115);
               }

               NewChunks var40 = this;
               Config var41 = var40.config9;
               Object var42 = var41.getValue();
               Boolean var43 = (Boolean)var42;
               boolean var44 = var43;
               if (!var44) {
                  break label59;
               }
               break label52;
            }

            NewChunks var185 = this;
            Config var186 = var185.config9;
            Object var187 = var186.getValue();
            Boolean var188 = (Boolean)var187;
            boolean var189 = var188;
            if (!var189) {
               break label59;
            }
         }

         for (BlockPos var178 : this.list) {
            MatrixStack var54 = var1.getMatrixStack135();
            BlockPos var69 = var178;
            int var80 = Helper116.method1984(this.config12.getValue().getRGB(), 70);
            Helper12.method155(var54, var69, var80);
            MatrixStack var56 = var1.getMatrixStack135();
            BlockPos var70 = var178;
            int var100 = Helper116.method1984(this.config12.getValue().getRGB(), 145);
            Helper12.method169(var56, var70, 1.5F, var100);
            if (this.config10.getValue()) {
               MatrixStack var63 = var1.getMatrixStack135();
               BlockPos var101 = var178;
               Box var71 = new Box(var101);
               Box var72 = var71.expand(4.0);
               int var106 = this.config12.getValue().getRGB();
               Helper12.method170(var63, var72, 1.5F, var106);
            }
         }

         Helper10.execute143();
         return;
      }

      Helper10.execute143();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.getPacket417() instanceof ChunkDataS2CPacket var6) {
            int var422 = var6.getChunkX();
            int var466 = var6.getChunkZ();
            ChunkPos var36 = new ChunkPos(var422, var466);
            ChunkPos var469 = var36;
            ClientWorld var424 = MINECRAFTCLIENT.world;
            ChunkPos var467 = var469;
            WorldChunk var37 = new WorldChunk(var424, var467);
            WorldChunk var8 = var37;
            PacketByteBuf var9 = var6.getChunkData().getSectionsDataBuf();
            boolean var10 = false;
            boolean var11 = false;
            ByteBuf var427 = Unpooled.copiedBuffer(var9.nioBuffer());
            PacketByteBuf var43 = new PacketByteBuf(var427);
            PacketByteBuf var12 = var43;
            if (var9.readableBytes() < 3) {
               return;
            }

            short var47 = var9.readShort();
            short var13 = var9.readUnsignedByte();
            if (var13 >= 4 && var13 <= 8) {
               int var14 = var9.readVarInt();
               if (var9.readVarInt() == 0) {
                  RegistryKey var59 = MINECRAFTCLIENT.world.getRegistryKey();
                  RegistryKey var327 = World.END;
                  if (var59 != var327) {
                     var11 = true;
                  }
               }
            }

            if (var12.readableBytes() < 2) {
               return;
            }

            byte var470 = 0;
            byte var471 = 0;
            int var16 = 0;

            while (true) {
               label762: {
                  label761: {
                     label760: {
                        label773: {
                           label758: {
                              label804: {
                                 label805: {
                                    try {
                                       if (var12.readableBytes() <= 0 || var470 >= 8) {
                                          break label805;
                                       }

                                       short var17 = var12.readShort();
                                       if (var12.readableBytes() < 1) {
                                          break label805;
                                       }
                                    } catch (Exception var545) {
                                       var545.printStackTrace();
                                       RegistryKey var104 = MINECRAFTCLIENT.world.getRegistryKey();
                                       RegistryKey var336 = World.NETHER;
                                       if (var104 == var336) {
                                          break label773;
                                       }
                                       break label758;
                                    }

                                    label778: {
                                       label806: {
                                          label780: {
                                             short var481;
                                             try {
                                                var481 = var12.readUnsignedByte();
                                                if (var481 == 0) {
                                                   int var484 = var12.readVarInt();
                                                   int var323 = var12.readVarInt();
                                                   break label780;
                                                }
                                             } catch (Exception var535) {
                                                var535.printStackTrace();
                                                RegistryKey var553 = MINECRAFTCLIENT.world.getRegistryKey();
                                                RegistryKey var617 = World.NETHER;
                                                if (var553 == var617) {
                                                   break label773;
                                                }
                                                break label758;
                                             }

                                             label828: {
                                                PalettedContainer var21;
                                                HashSet var22;
                                                int var23;
                                                label738:
                                                try {
                                                   if (var481 >= 4 && var481 <= 8) {
                                                      ChunkSection[] var185 = var8.getSectionArray();
                                                      byte var351 = var470;
                                                      var21 = var185[var351].getBlockStateContainer();
                                                      HashSet var189 = new HashSet();
                                                      var22 = var189;
                                                      var23 = 0;
                                                      break label738;
                                                   }
                                                   break label828;
                                                } catch (Exception var544) {
                                                   var544.printStackTrace();
                                                   RegistryKey var554 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var618 = World.NETHER;
                                                   if (var554 == var618) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                while (true) {
                                                   int var24;
                                                   try {
                                                      if (var23 >= 16) {
                                                         break;
                                                      }

                                                      var24 = 0;
                                                   } catch (Exception var541) {
                                                      var541.printStackTrace();
                                                      RegistryKey var557 = MINECRAFTCLIENT.world.getRegistryKey();
                                                      RegistryKey var621 = World.NETHER;
                                                      if (var557 == var621) {
                                                         break label773;
                                                      }
                                                      break label758;
                                                   }

                                                   while (true) {
                                                      int var25;
                                                      try {
                                                         if (var24 >= 16) {
                                                            break;
                                                         }

                                                         var25 = 0;
                                                      } catch (Exception var543) {
                                                         var543.printStackTrace();
                                                         RegistryKey var558 = MINECRAFTCLIENT.world.getRegistryKey();
                                                         RegistryKey var622 = World.NETHER;
                                                         if (var558 == var622) {
                                                            break label773;
                                                         }
                                                         break label758;
                                                      }

                                                      while (true) {
                                                         try {
                                                            if (var25 < 16) {
                                                               HashSet var196 = var22;
                                                               PalettedContainer var355 = var21;
                                                               int var456 = var23;
                                                               int var468 = var24;
                                                               int var5 = var25;
                                                               BlockState var357 = (BlockState)var355.get(var456, var468, var5);
                                                               boolean var197 = var196.add(var357);
                                                               var25++;
                                                               continue;
                                                            }
                                                         } catch (Exception var542) {
                                                            var542.printStackTrace();
                                                            RegistryKey var559 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var623 = World.NETHER;
                                                            if (var559 == var623) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }

                                                         try {
                                                            var24++;
                                                            break;
                                                         } catch (Exception var515) {
                                                            var515.printStackTrace();
                                                            RegistryKey var560 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var624 = World.NETHER;
                                                            if (var560 == var624) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }
                                                      }
                                                   }

                                                   try {
                                                      var23++;
                                                   } catch (Exception var514) {
                                                      var514.printStackTrace();
                                                      RegistryKey var561 = MINECRAFTCLIENT.world.getRegistryKey();
                                                      RegistryKey var625 = World.NETHER;
                                                      if (var561 == var625) {
                                                         break label773;
                                                      }
                                                      break label758;
                                                   }
                                                }

                                                int var26;
                                                int var490;
                                                byte var492;
                                                byte var493;
                                                try {
                                                   var490 = var12.readVarInt();
                                                   var492 = 0;
                                                   var493 = 0;
                                                   var26 = var22.size();
                                                   if (var26 <= 1) {
                                                      var26 = var490;
                                                   }
                                                } catch (Exception var540) {
                                                   var540.printStackTrace();
                                                   RegistryKey var562 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var626 = World.NETHER;
                                                   if (var562 == var626) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   int var206 = var26;
                                                   int var359 = var490;
                                                   if (var206 < var359) {
                                                      var492 = 2;
                                                      var471 += 1;
                                                   }
                                                } catch (Exception var539) {
                                                   var539.printStackTrace();
                                                   RegistryKey var563 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var627 = World.NETHER;
                                                   if (var563 == var627) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                int var27;
                                                try {
                                                   var27 = 0;
                                                } catch (Exception var513) {
                                                   var513.printStackTrace();
                                                   RegistryKey var564 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var628 = World.NETHER;
                                                   if (var564 == var628) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                while (true) {
                                                   int var28;
                                                   try {
                                                      int var209 = var27;
                                                      int var360 = var490;
                                                      if (var209 >= var360) {
                                                         break;
                                                      }

                                                      var28 = var12.readVarInt();
                                                      if (var27 == 0 && var28 == 0) {
                                                         RegistryKey var275 = MINECRAFTCLIENT.world.getRegistryKey();
                                                         RegistryKey var392 = World.OVERWORLD;
                                                         if (var275 == var392) {
                                                            var492 += 1;
                                                         }
                                                      }
                                                   } catch (Exception var538) {
                                                      var538.printStackTrace();
                                                      RegistryKey var565 = MINECRAFTCLIENT.world.getRegistryKey();
                                                      RegistryKey var629 = World.NETHER;
                                                      if (var565 == var629) {
                                                         break label773;
                                                      }
                                                      break label758;
                                                   }

                                                   label564: {
                                                      label809: {
                                                         try {
                                                            if (var27 != 1) {
                                                               break label564;
                                                            }

                                                            if (var28 != 80 && var28 != 1 && var28 != 9) {
                                                               if (var28 != 5781) {
                                                                  break label564;
                                                               }

                                                               MinecraftClient var610 = MINECRAFTCLIENT;
                                                               ClientWorld var611 = var610.world;
                                                               RegistryKey var612 = var611.getRegistryKey();
                                                               RegistryKey var666 = World.OVERWORLD;
                                                               if (var612 != var666) {
                                                                  break label564;
                                                               }
                                                               break label809;
                                                            }
                                                         } catch (Exception var526) {
                                                            var526.printStackTrace();
                                                            RegistryKey var566 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var630 = World.NETHER;
                                                            if (var566 == var630) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }

                                                         try {
                                                            MinecraftClient var281 = MINECRAFTCLIENT;
                                                            ClientWorld var282 = var281.world;
                                                            RegistryKey var283 = var282.getRegistryKey();
                                                            RegistryKey var398 = World.OVERWORLD;
                                                            if (var283 != var398) {
                                                               break label564;
                                                            }
                                                         } catch (Exception var525) {
                                                            var525.printStackTrace();
                                                            RegistryKey var567 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var631 = World.NETHER;
                                                            if (var567 == var631) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }
                                                      }

                                                      try {
                                                         var492 += 1;
                                                      } catch (Exception var512) {
                                                         var512.printStackTrace();
                                                         RegistryKey var568 = MINECRAFTCLIENT.world.getRegistryKey();
                                                         RegistryKey var632 = World.NETHER;
                                                         if (var568 == var632) {
                                                            break label773;
                                                         }
                                                         break label758;
                                                      }
                                                   }

                                                   label534: {
                                                      label810: {
                                                         try {
                                                            if (var27 != 2) {
                                                               break label534;
                                                            }

                                                            if (var28 != 5781 && var28 != 10) {
                                                               if (var28 != 22318) {
                                                                  break label534;
                                                               }

                                                               MinecraftClient var613 = MINECRAFTCLIENT;
                                                               ClientWorld var614 = var613.world;
                                                               RegistryKey var615 = var614.getRegistryKey();
                                                               RegistryKey var667 = World.OVERWORLD;
                                                               if (var615 != var667) {
                                                                  break label534;
                                                               }
                                                               break label810;
                                                            }
                                                         } catch (Exception var524) {
                                                            var524.printStackTrace();
                                                            RegistryKey var569 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var633 = World.NETHER;
                                                            if (var569 == var633) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }

                                                         try {
                                                            MinecraftClient var288 = MINECRAFTCLIENT;
                                                            ClientWorld var289 = var288.world;
                                                            RegistryKey var290 = var289.getRegistryKey();
                                                            RegistryKey var403 = World.OVERWORLD;
                                                            if (var290 != var403) {
                                                               break label534;
                                                            }
                                                         } catch (Exception var523) {
                                                            var523.printStackTrace();
                                                            RegistryKey var570 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var634 = World.NETHER;
                                                            if (var570 == var634) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }
                                                      }

                                                      try {
                                                         var492 += 1;
                                                      } catch (Exception var511) {
                                                         var511.printStackTrace();
                                                         RegistryKey var571 = MINECRAFTCLIENT.world.getRegistryKey();
                                                         RegistryKey var635 = World.NETHER;
                                                         if (var571 == var635) {
                                                            break label773;
                                                         }
                                                         break label758;
                                                      }
                                                   }

                                                   label789: {
                                                      label509: {
                                                         label829: {
                                                            label504:
                                                            try {
                                                               if (var470 == 4 && var28 == 79) {
                                                                  RegistryKey var295 = MINECRAFTCLIENT.world.getRegistryKey();
                                                                  RegistryKey var406 = World.OVERWORLD;
                                                                  if (var295 == var406) {
                                                                     Set var297 = this.set13;
                                                                     ChunkPos var407 = var469;
                                                                     if (!var297.contains(var407)) {
                                                                        Set var300 = this.set;
                                                                        ChunkPos var408 = var469;
                                                                        if (!var300.contains(var408)) {
                                                                           Set var303 = this.set13;
                                                                           ChunkPos var409 = var469;
                                                                           boolean var304 = var303.add(var409);
                                                                           return;
                                                                        }
                                                                        break label504;
                                                                     }
                                                                  }
                                                               }
                                                               break label829;
                                                            } catch (Exception var522) {
                                                               var522.printStackTrace();
                                                               RegistryKey var572 = MINECRAFTCLIENT.world.getRegistryKey();
                                                               RegistryKey var636 = World.NETHER;
                                                               if (var572 == var636) {
                                                                  break label773;
                                                               }
                                                               break label758;
                                                            }

                                                            try {
                                                               int var616 = var28;
                                                               if (var616 != 0) {
                                                                  break label789;
                                                               }
                                                               break label509;
                                                            } catch (Exception var521) {
                                                               var521.printStackTrace();
                                                               RegistryKey var574 = MINECRAFTCLIENT.world.getRegistryKey();
                                                               RegistryKey var638 = World.NETHER;
                                                               if (var574 == var638) {
                                                                  break label773;
                                                               }
                                                               break label758;
                                                            }
                                                         }

                                                         try {
                                                            int var305 = var28;
                                                            if (var305 != 0) {
                                                               break label789;
                                                            }
                                                         } catch (Exception var520) {
                                                            var520.printStackTrace();
                                                            RegistryKey var573 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var637 = World.NETHER;
                                                            if (var573 == var637) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }
                                                      }

                                                      boolean var310;
                                                      label482: {
                                                         try {
                                                            RegistryKey var308 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var410 = World.NETHER;
                                                            if (var308 == var410) {
                                                               var310 = true;
                                                               break label482;
                                                            }
                                                         } catch (Exception var519) {
                                                            var519.printStackTrace();
                                                            RegistryKey var575 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var639 = World.NETHER;
                                                            if (var575 == var639) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }

                                                         try {
                                                            var310 = false;
                                                         } catch (Exception var510) {
                                                            var510.printStackTrace();
                                                            RegistryKey var576 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var640 = World.NETHER;
                                                            if (var576 == var640) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }
                                                      }

                                                      boolean var414;
                                                      label475: {
                                                         try {
                                                            RegistryKey var413 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var463 = World.END;
                                                            if (var413 == var463) {
                                                               var414 = true;
                                                               break label475;
                                                            }
                                                         } catch (Exception var518) {
                                                            var518.printStackTrace();
                                                            RegistryKey var577 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var641 = World.NETHER;
                                                            if (var577 == var641) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }

                                                         try {
                                                            var414 = false;
                                                         } catch (Exception var509) {
                                                            var509.printStackTrace();
                                                            RegistryKey var578 = MINECRAFTCLIENT.world.getRegistryKey();
                                                            RegistryKey var642 = World.NETHER;
                                                            if (var578 == var642) {
                                                               break label773;
                                                            }
                                                            break label758;
                                                         }
                                                      }

                                                      try {
                                                         if (var310 | var414) {
                                                            var493 += 1;
                                                         }
                                                      } catch (Exception var517) {
                                                         var517.printStackTrace();
                                                         RegistryKey var579 = MINECRAFTCLIENT.world.getRegistryKey();
                                                         RegistryKey var643 = World.NETHER;
                                                         if (var579 == var643) {
                                                            break label773;
                                                         }
                                                         break label758;
                                                      }
                                                   }

                                                   try {
                                                      var27++;
                                                   } catch (Exception var508) {
                                                      var508.printStackTrace();
                                                      RegistryKey var580 = MINECRAFTCLIENT.world.getRegistryKey();
                                                      RegistryKey var644 = World.NETHER;
                                                      if (var580 == var644) {
                                                         break label773;
                                                      }
                                                      break label758;
                                                   }
                                                }

                                                try {
                                                   if (var493 >= 2) {
                                                      var16++;
                                                   }
                                                } catch (Exception var537) {
                                                   var537.printStackTrace();
                                                   RegistryKey var581 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var645 = World.NETHER;
                                                   if (var581 == var645) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   if (var492 >= 2) {
                                                      var471 += 1;
                                                   }
                                                } catch (Exception var536) {
                                                   var536.printStackTrace();
                                                   RegistryKey var582 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var646 = World.NETHER;
                                                   if (var582 == var646) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   int var494 = var12.readVarInt();
                                                   int var215 = var12.readableBytes();
                                                   int var364 = var494 * 8;
                                                   if (var215 < var364) {
                                                      break label806;
                                                   }

                                                   PacketByteBuf var216 = var12;
                                                   int var366 = var494 * 8;
                                                   PacketByteBuf var217 = var216.skipBytes(var366);
                                                   break label780;
                                                } catch (Exception var534) {
                                                   var534.printStackTrace();
                                                   RegistryKey var583 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var647 = World.NETHER;
                                                   if (var583 == var647) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }
                                             }

                                             try {
                                                if (var481 != 15) {
                                                   break label805;
                                                }

                                                int var483 = var12.readVarInt();
                                                int var315 = var12.readableBytes();
                                                int var417 = var483 * 8;
                                                if (var315 < var417) {
                                                   break label778;
                                                }

                                                PacketByteBuf var318 = var12;
                                                int var421 = var483 * 8;
                                                PacketByteBuf var319 = var318.skipBytes(var421);
                                             } catch (Exception var533) {
                                                var533.printStackTrace();
                                                RegistryKey var555 = MINECRAFTCLIENT.world.getRegistryKey();
                                                RegistryKey var619 = World.NETHER;
                                                if (var555 == var619) {
                                                   break label773;
                                                }
                                                break label758;
                                             }
                                          }

                                          try {
                                             if (var12.readableBytes() < 1) {
                                                break label805;
                                             }
                                          } catch (Exception var532) {
                                             var532.printStackTrace();
                                             RegistryKey var585 = MINECRAFTCLIENT.world.getRegistryKey();
                                             RegistryKey var649 = World.NETHER;
                                             if (var585 == var649) {
                                                break label773;
                                             }
                                             break label758;
                                          }

                                          label830: {
                                             short var482;
                                             try {
                                                var482 = var12.readUnsignedByte();
                                                if (var482 == 0) {
                                                   if (var12.readVarInt() == 39) {
                                                      RegistryKey var228 = MINECRAFTCLIENT.world.getRegistryKey();
                                                      RegistryKey var369 = World.END;
                                                      if (var228 == var369) {
                                                         var10 = true;
                                                      }
                                                   }
                                                   break label830;
                                                }
                                             } catch (Exception var531) {
                                                var531.printStackTrace();
                                                RegistryKey var586 = MINECRAFTCLIENT.world.getRegistryKey();
                                                RegistryKey var650 = World.NETHER;
                                                if (var586 == var650) {
                                                   break label773;
                                                }
                                                break label758;
                                             }

                                             int var486;
                                             byte var488;
                                             label814: {
                                                try {
                                                   if (var482 >= 1 && var482 <= 3) {
                                                      var486 = var12.readVarInt();
                                                      var488 = 0;
                                                      break label814;
                                                   }
                                                } catch (Exception var530) {
                                                   var530.printStackTrace();
                                                   RegistryKey var588 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var652 = World.NETHER;
                                                   if (var588 == var652) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   if (var482 != 6) {
                                                      break label805;
                                                   }

                                                   int var487 = var12.readVarInt();
                                                   int var262 = var12.readableBytes();
                                                   int var385 = var487 * 8;
                                                   if (var262 >= var385) {
                                                      PacketByteBuf var263 = var12;
                                                      int var387 = var487 * 8;
                                                      PacketByteBuf var264 = var263.skipBytes(var387);
                                                      break label804;
                                                   }
                                                } catch (Exception var529) {
                                                   var529.printStackTrace();
                                                   RegistryKey var589 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var653 = World.NETHER;
                                                   if (var589 == var653) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   PacketByteBuf var265 = var12;
                                                   int var389 = var12.readableBytes();
                                                   PacketByteBuf var266 = var265.skipBytes(var389);
                                                   break label805;
                                                } catch (Exception var505) {
                                                   var505.printStackTrace();
                                                   RegistryKey var590 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var654 = World.NETHER;
                                                   if (var590 == var654) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }
                                             }

                                             while (true) {
                                                try {
                                                   byte var237 = var488;
                                                   int var372 = var486;
                                                   if (var237 >= var372 || var12.readableBytes() < 1) {
                                                      break;
                                                   }
                                                } catch (Exception var528) {
                                                   var528.printStackTrace();
                                                   RegistryKey var591 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var655 = World.NETHER;
                                                   if (var591 == var655) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   int var491 = var12.readVarInt();
                                                   if (var488 == 0 && var491 == 39) {
                                                      RegistryKey var246 = MINECRAFTCLIENT.world.getRegistryKey();
                                                      RegistryKey var375 = World.END;
                                                      if (var246 == var375) {
                                                         var10 = true;
                                                      }
                                                   }
                                                } catch (Exception var516) {
                                                   var516.printStackTrace();
                                                   RegistryKey var592 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var656 = World.NETHER;
                                                   if (var592 == var656) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }

                                                try {
                                                   var488 += 1;
                                                } catch (Exception var507) {
                                                   var507.printStackTrace();
                                                   RegistryKey var593 = MINECRAFTCLIENT.world.getRegistryKey();
                                                   RegistryKey var657 = World.NETHER;
                                                   if (var593 == var657) {
                                                      break label773;
                                                   }
                                                   break label758;
                                                }
                                             }

                                             try {
                                                if (var12.readableBytes() < 1) {
                                                   break label805;
                                                }

                                                int var489 = var12.readVarInt();
                                                int var253 = var12.readableBytes();
                                                int var378 = var489 * 8;
                                                if (var253 >= var378) {
                                                   PacketByteBuf var254 = var12;
                                                   int var380 = var489 * 8;
                                                   PacketByteBuf var255 = var254.skipBytes(var380);
                                                   break label804;
                                                }
                                             } catch (Exception var527) {
                                                var527.printStackTrace();
                                                RegistryKey var594 = MINECRAFTCLIENT.world.getRegistryKey();
                                                RegistryKey var658 = World.NETHER;
                                                if (var594 == var658) {
                                                   break label773;
                                                }
                                                break label758;
                                             }

                                             try {
                                                PacketByteBuf var256 = var12;
                                                int var382 = var12.readableBytes();
                                                PacketByteBuf var257 = var256.skipBytes(var382);
                                                break label805;
                                             } catch (Exception var506) {
                                                var506.printStackTrace();
                                                RegistryKey var595 = MINECRAFTCLIENT.world.getRegistryKey();
                                                RegistryKey var659 = World.NETHER;
                                                if (var595 == var659) {
                                                   break label773;
                                                }
                                                break label758;
                                             }
                                          }

                                          try {
                                             int var231 = var12.readVarInt();
                                             break label804;
                                          } catch (Exception var502) {
                                             var502.printStackTrace();
                                             RegistryKey var587 = MINECRAFTCLIENT.world.getRegistryKey();
                                             RegistryKey var651 = World.NETHER;
                                             if (var587 == var651) {
                                                break label773;
                                             }
                                             break label758;
                                          }
                                       }

                                       try {
                                          PacketByteBuf var267 = var12;
                                          int var391 = var12.readableBytes();
                                          PacketByteBuf var268 = var267.skipBytes(var391);
                                          break label805;
                                       } catch (Exception var504) {
                                          var504.printStackTrace();
                                          RegistryKey var584 = MINECRAFTCLIENT.world.getRegistryKey();
                                          RegistryKey var648 = World.NETHER;
                                          if (var584 == var648) {
                                             break label773;
                                          }
                                          break label758;
                                       }
                                    }

                                    try {
                                       PacketByteBuf var316 = var12;
                                       int var419 = var12.readableBytes();
                                       PacketByteBuf var317 = var316.skipBytes(var419);
                                    } catch (Exception var503) {
                                       var503.printStackTrace();
                                       RegistryKey var556 = MINECRAFTCLIENT.world.getRegistryKey();
                                       RegistryKey var620 = World.NETHER;
                                       if (var556 == var620) {
                                          break label773;
                                       }
                                       break label758;
                                    }
                                 }

                                 label802: {
                                    label419: {
                                       try {
                                          if (var470 <= 0) {
                                             break;
                                          }

                                          RegistryKey var76 = MINECRAFTCLIENT.world.getRegistryKey();
                                          RegistryKey var331 = World.NETHER;
                                          if (var76 != var331) {
                                             RegistryKey var79 = MINECRAFTCLIENT.world.getRegistryKey();
                                             RegistryKey var332 = World.END;
                                             if (var79 != var332) {
                                                break label802;
                                             }

                                             int var547 = var16;
                                             double var548 = var547;
                                             byte var668 = var470;
                                             double var669 = var668;
                                             double var549 = var548 / var669;
                                             double var670 = 100.0;
                                             double var550 = var549 * var670;
                                             double var676 = var550;
                                             double var551 = var676;
                                             double var671 = 25.0;
                                             double var677;
                                             int var552 = (var677 = var551 - var671) == 0.0 ? 0 : (var677 < 0.0 ? -1 : 1);
                                             if (var552 < 0) {
                                                break label802;
                                             }
                                             break label419;
                                          }
                                       } catch (Exception var501) {
                                          var501.printStackTrace();
                                          RegistryKey var597 = MINECRAFTCLIENT.world.getRegistryKey();
                                          RegistryKey var661 = World.NETHER;
                                          if (var597 == var661) {
                                             break label773;
                                          }
                                          break label758;
                                       }

                                       try {
                                          int var80 = var16;
                                          double var81 = var80;
                                          byte var428 = var470;
                                          double var429 = var428;
                                          double var83 = var81 / var429;
                                          double var431 = 100.0;
                                          double var85 = var83 * var431;
                                          double var472 = var85;
                                          double var87 = var472;
                                          double var433 = 25.0;
                                          double var678;
                                          int var89 = (var678 = var87 - var433) == 0.0 ? 0 : (var678 < 0.0 ? -1 : 1);
                                          if (var89 < 0) {
                                             break label802;
                                          }
                                       } catch (Exception var500) {
                                          var500.printStackTrace();
                                          RegistryKey var598 = MINECRAFTCLIENT.world.getRegistryKey();
                                          RegistryKey var662 = World.NETHER;
                                          if (var598 == var662) {
                                             break label773;
                                          }
                                          break label758;
                                       }
                                    }

                                    try {
                                       var10 = false;
                                       Set var92 = this.set13;
                                       ChunkPos var333 = var469;
                                       if (!var92.contains(var333)) {
                                          Set var95 = this.set;
                                          ChunkPos var334 = var469;
                                          if (!var95.contains(var334)) {
                                             Set var98 = this.set13;
                                             ChunkPos var335 = var469;
                                             boolean var99 = var98.add(var335);
                                             return;
                                          }
                                       }
                                    } catch (Exception var499) {
                                       var499.printStackTrace();
                                       RegistryKey var599 = MINECRAFTCLIENT.world.getRegistryKey();
                                       RegistryKey var663 = World.NETHER;
                                       if (var599 == var663) {
                                          break label773;
                                       }
                                       break label758;
                                    }
                                 }

                                 try {
                                    RegistryKey var167 = MINECRAFTCLIENT.world.getRegistryKey();
                                    RegistryKey var348 = World.OVERWORLD;
                                    if (var167 == var348) {
                                       double var169 = var471;
                                       double var450 = var470;
                                       if (var169 / var450 * 100.0 >= 65.0) {
                                          var10 = true;
                                       }
                                    }
                                    break;
                                 } catch (Exception var498) {
                                    var498.printStackTrace();
                                    RegistryKey var600 = MINECRAFTCLIENT.world.getRegistryKey();
                                    RegistryKey var664 = World.NETHER;
                                    if (var600 == var664) {
                                       break label773;
                                    }
                                    break label758;
                                 }
                              }

                              try {
                                 var470 += 1;
                                 continue;
                              } catch (Exception var497) {
                                 var497.printStackTrace();
                                 RegistryKey var596 = MINECRAFTCLIENT.world.getRegistryKey();
                                 RegistryKey var660 = World.NETHER;
                                 if (var596 == var660) {
                                    break label773;
                                 }
                              }
                           }

                           RegistryKey var107 = MINECRAFTCLIENT.world.getRegistryKey();
                           RegistryKey var337 = World.END;
                           if (var107 != var337) {
                              break label761;
                           }

                           int var108 = var16;
                           double var109 = var108;
                           byte var435 = var470;
                           double var436 = var435;
                           double var111 = var109 / var436;
                           double var438 = 100.0;
                           double var113 = var111 * var438;
                           double var18 = var113;
                           double var115 = var18;
                           double var440 = 25.0;
                           double var679;
                           int var117 = (var679 = var115 - var440) == 0.0 ? 0 : (var679 < 0.0 ? -1 : 1);
                           if (var117 < 0) {
                              break label761;
                           }
                           break label760;
                        }

                        int var601 = var16;
                        double var602 = var601;
                        byte var672 = var470;
                        double var673 = var672;
                        double var603 = var602 / var673;
                        double var674 = 100.0;
                        double var604 = var603 * var674;
                        double var546 = var604;
                        double var605 = var546;
                        double var675 = 25.0;
                        double var680;
                        int var606 = (var680 = var605 - var675) == 0.0 ? 0 : (var680 < 0.0 ? -1 : 1);
                        if (var606 < 0) {
                           break label761;
                        }
                     }

                     var10 = false;
                     Set var120 = this.set13;
                     ChunkPos var338 = var469;
                     if (!var120.contains(var338)) {
                        Set var123 = this.set;
                        ChunkPos var339 = var469;
                        if (!var123.contains(var339)) {
                           Set var126 = this.set13;
                           ChunkPos var340 = var469;
                           boolean var127 = var126.add(var340);
                           return;
                        }

                        MinecraftClient var128 = MINECRAFTCLIENT;
                        ClientWorld var129 = var128.world;
                        RegistryKey var130 = var129.getRegistryKey();
                        RegistryKey var341 = World.OVERWORLD;
                        if (var130 != var341) {
                           break;
                        }
                        break label762;
                     }
                  }

                  MinecraftClient var607 = MINECRAFTCLIENT;
                  ClientWorld var608 = var607.world;
                  RegistryKey var609 = var608.getRegistryKey();
                  RegistryKey var665 = World.OVERWORLD;
                  if (var609 != var665) {
                     break;
                  }
               }

               double var132 = var471;
               double var443 = var470;
               if (var132 / var443 * 100.0 >= 65.0) {
                  var10 = true;
               }
               break;
            }

            if (var11) {
               var10 = true;
            }

            if (!var10) {
               try {
                  Set var146 = this.set13;
                  ChunkPos var342 = var469;
                  if (!var146.contains(var342)) {
                     Set var149 = this.set;
                     ChunkPos var343 = var469;
                     if (!var149.contains(var343)) {
                        Set var152 = this.set13;
                        ChunkPos var344 = var469;
                        boolean var153 = var152.add(var344);
                     }
                  }
               } catch (Exception var496) {
               }
            } else {
               try {
                  Set var156 = this.set13;
                  ChunkPos var345 = var469;
                  if (!var156.contains(var345)) {
                     Set var159 = this.set;
                     ChunkPos var346 = var469;
                     if (!var159.contains(var346)) {
                        Set var162 = this.set;
                        ChunkPos var347 = var469;
                        boolean var163 = var162.add(var347);
                     }
                  }
               } catch (Exception var495) {
               }
            }
         }
      }
   }
}
