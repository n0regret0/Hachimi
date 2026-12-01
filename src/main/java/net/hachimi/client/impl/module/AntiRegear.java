package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BlockBreakEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.SilentVanillaEnum;
import net.hachimi.client.api.enums.ViewFeetEnum;
import net.hachimi.client.api.model.Data10;
import net.hachimi.client.api.model.Data11;
import net.hachimi.client.api.model.Data12;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientEvent26;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnInventoryEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenHeadEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper4;
import net.hachimi.client.util.Helper5;
import net.hachimi.client.util.Helper50;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.WorldChunk;

public class AntiRegear extends BlockPlacer {
   private static AntiRegear antiRegearModule;
   private final List<Data12> list;
   public final List<BlockPos> list1;
   Config<BlockBreakEnum> config2;
   Config<Double> config6;
   Config<Integer> config7;
   Config<Boolean> config8;
   Config<Double> config9;
   Config<Boolean> config10;
   Config<Double> config11;
   Config<Boolean> config12;
   Config<ScreenHotbarEnum> config13;
   Config<Double> z;
   Config<ViewFeetEnum> y;
   Config<SilentVanillaEnum> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Integer> u;
   Config<Integer> t;
   Config<Integer> s;
   private BlockBreakEnum r;
   private static final long q = 20L;
   private static final long p = 40L;
   private static final long o = 40L;
   private static final long n = 200L;
   private static final double m = 0.08;
   private static final double l = 0.92;
   private static final double[] k;
   private final Map<BlockPos, Long> j;
   private final Map<BlockPos, Long> i;
   private final Map<BlockPos, Long> h;
   private final Set<BlockPos> g;
   private final Map<BlockPos, Integer> f;
   private final Map<BlockPos, Long> e;
   private final Map<BlockPos, Long> d;
   private final Map<BlockPos, Long> c;
   private BlockPos b;
   private BlockPos a;
   private long longVal;
   private int intVal14;
   private int intVal15;
   private int intVal16;
   private long longVal17;
   private List<Item> list18;
   private String string19;

   public AntiRegear() {
      super("AntiRegear", "Lets go to fuck enemy shulkers", COMBATMISCEnum.COMBAT);
      ArrayList var43 = new ArrayList();
      this.list = var43;
      ArrayList var44 = new ArrayList();
      this.list1 = var44;
      BlockBreakEnum var195 = BlockBreakEnum.Break;
      BlockBreakEnum[] var261 = BlockBreakEnum.values();
      EnumConfig var91 = new EnumConfig<>("Mode", "mode", var195, var261);
      Config var46 = this.register(var91);
      this.config2 = var46;
      Double var200 = 0.0;
      Double var265 = 4.0;
      Double var311 = 6.0;
      NumberConfig var92 = new NumberConfig<>("ShulkerRange", "The maximum range the shulker box can be to destory it", var200, var265, var311);
      Config var48 = this.register(var92);
      this.config6 = var48;
      Integer var204 = 0;
      Integer var268 = 9;
      Integer var313 = 10;
      NumberConfig var93 = new NumberConfig<>("MinePriority", "Priority of mining shulker", var204, var268, var313);
      Config var50 = this.register(var93);
      this.config7 = var50;
      Boolean var208 = true;
      BooleanConfig var94 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var208, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Block;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            BlockBreakEnum var13 = BlockBreakEnum.Both;
            if (var7 != var13) {
               Object var10 = this.config2.getValue();
               BlockBreakEnum var14 = BlockBreakEnum.Scavenge;
               boolean var15;
               if (var10 == var14) {
                  var15 = true;
               } else {
                  var15 = false;
               }

               return var15;
            }
         }

         boolean var11 = true;
         return var11;
      });
      Config var52 = this.register(var94);
      this.config8 = var52;
      Double var213 = 0.0;
      Double var275 = 4.5;
      Double var316 = 6.0;
      NumberConfig var95 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var213, var275, var316, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Block;
         boolean var8;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            BlockBreakEnum var10 = BlockBreakEnum.Both;
            if (var7 == var10) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = true;
         }

         return var8;
      });
      Config var54 = this.register(var95);
      this.config9 = var54;
      Boolean var217 = true;
      BooleanConfig var96 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var217, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Block;
         boolean var8;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            BlockBreakEnum var10 = BlockBreakEnum.Both;
            if (var7 == var10) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = true;
         }

         return var8;
      });
      Config var56 = this.register(var96);
      this.config10 = var56;
      Double var222 = 0.0;
      Double var282 = 3.0;
      Double var319 = 6.0;
      NumberConfig var97 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var222, var282, var319, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Block;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            BlockBreakEnum var10 = BlockBreakEnum.Both;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var58 = this.register(var97);
      this.config11 = var58;
      Boolean var226 = false;
      BooleanConfig var98 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var226, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Block;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            BlockBreakEnum var10 = BlockBreakEnum.Both;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var60 = this.register(var98);
      this.config12 = var60;
      ScreenHotbarEnum var229 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var287 = ScreenHotbarEnum.values();
      EnumConfig var99 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var229, var287, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Block;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            BlockBreakEnum var10 = BlockBreakEnum.Both;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var62 = this.register(var99);
      this.config13 = var62;
      Double var234 = 0.0;
      Double var291 = 0.0;
      Double var324 = 6.0;
      NumberConfig var100 = new NumberConfig<>("SafeRange", "Does not work on shulker boxes inside this radius around you", var234, var291, var324, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var64 = this.register(var100);
      this.z = var64;
      ViewFeetEnum var237 = ViewFeetEnum.View;
      ViewFeetEnum[] var293 = ViewFeetEnum.values();
      EnumConfig var101 = new EnumConfig<>("ThrowDirection", "Throw spilled items along your view or at your feet", var237, var293, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var66 = this.register(var101);
      this.y = var66;
      SilentVanillaEnum var240 = SilentVanillaEnum.Silent;
      SilentVanillaEnum[] var295 = SilentVanillaEnum.values();
      EnumConfig var102 = new EnumConfig<>("DisplayMode", "Silent hides the shulker screen while spilling", var240, var295, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var68 = this.register(var102);
      this.x = var68;
      Boolean var244 = true;
      BooleanConfig var103 = new BooleanConfig("Notify", "Shows the time from detection to the close packet", var244, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var70 = this.register(var103);
      this.w = var70;
      Boolean var248 = true;
      BooleanConfig var104 = new BooleanConfig("StealBeforeSpill", "Quick-moves kit items first, throws whatever does not fit", var248, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var72 = this.register(var104);
      this.v = var72;
      Integer var252 = 0;
      Integer var304 = 0;
      Integer var330 = 20;
      NumberConfig var105 = new NumberConfig<>("RetryDelay", "Ticks to wait between two open attempts", var252, var304, var330, () -> {
         Object var4 = this.config2.getValue();
         BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var74 = this.register(var105);
      this.u = var74;
      Integer var256 = 1;
      Integer var307 = 10;
      Integer var332 = 50;
      NumberConfig var106 = new NumberConfig<>(
         "MaxOpenAttempts", "Open attempts on one shulker before dropping it from the queue", var256, var307, var332, () -> {
            Object var4 = this.config2.getValue();
            BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
            boolean var5;
            if (var4 == var2) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         }
      );
      Config var76 = this.register(var106);
      this.t = var76;
      Integer var260 = 0;
      Integer var310 = 0;
      Integer var334 = 200;
      NumberConfig var107 = new NumberConfig<>(
         "FailCooldownTicks", "Ticks to wait before retrying a shulker that could not be opened", var260, var310, var334, () -> {
            Object var4 = this.config2.getValue();
            BlockBreakEnum var2 = BlockBreakEnum.Scavenge;
            boolean var5;
            if (var4 == var2) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         }
      );
      Config var78 = this.register(var107);
      this.s = var78;
      HashMap var79 = new HashMap();
      this.j = var79;
      HashMap var80 = new HashMap();
      this.i = var80;
      LinkedHashMap var81 = new LinkedHashMap();
      this.h = var81;
      HashSet var82 = new HashSet();
      this.g = var82;
      HashMap var83 = new HashMap();
      this.f = var83;
      HashMap var84 = new HashMap();
      this.e = var84;
      HashMap var85 = new HashMap();
      this.d = var85;
      HashMap var86 = new HashMap();
      this.c = var86;
      this.intVal16 = -2147483648;
      ArrayList var88 = new ArrayList();
      this.list18 = var88;
      antiRegearModule = this;
   }

   public static AntiRegear getAntiRegearModule942() {
      return antiRegearModule;
   }

   @Override
   protected void onDisable() {
      this.list.clear();
      this.list1.clear();
      this.execute62();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label46: {
               label45: {
                  label52: {
                     Blink var4 = Blink.getBlinkModule1255();
                     if (var4 != null) {
                        if (var4.isFlag84()) {
                           return;
                        }

                        AntiRegear var12 = this;
                        Config var13 = var12.config1;
                        Object var14 = var13.getValue();
                        Boolean var15 = (Boolean)var14;
                        boolean var16 = var15;
                        if (var16) {
                           break label52;
                        }
                     } else {
                        AntiRegear var49 = this;
                        Config var50 = var49.config1;
                        Object var51 = var50.getValue();
                        Boolean var52 = (Boolean)var51;
                        boolean var53 = var52;
                        if (var53) {
                           break label52;
                        }
                     }

                     if (MINECRAFTCLIENT.player.isUsingItem()) {
                        return;
                     }

                     AntiRegear var20 = this;
                     List<Data12> var21 = var20.list;
                     Predicate<Data12> var3 = var0 -> {
                        long var1x = System.currentTimeMillis();
                        long var18 = var0.method977();
                        if (var1x - var18 > 200L) {
                           boolean var15x;
                           if (MINECRAFTCLIENT.world != null) {
                              ClientWorld var11 = MINECRAFTCLIENT.world;
                              BlockPos var17 = var0.getBlockPos976();
                              if (!(var11.getBlockState(var17).getBlock() instanceof ShulkerBoxBlock)) {
                                 var15x = true;
                              } else {
                                 var15x = false;
                              }
                           } else {
                              var15x = true;
                           }

                           return var15x;
                        } else {
                           return false;
                        }
                     };
                     boolean var22 = var21.removeIf(var3);
                     AntiRegear var23 = this;
                     List<BlockPos> var24 = var23.list1;
                     Predicate<BlockPos> var41 = var0 -> {
                        boolean var7;
                        if (!(MINECRAFTCLIENT.world.getBlockState(var0).getBlock() instanceof ShulkerBoxBlock)) {
                           var7 = true;
                        } else {
                           var7 = false;
                        }

                        return var7;
                     };
                     boolean var25 = var24.removeIf(var41);
                     AntiRegear var26 = this;
                     Config var27 = var26.config2;
                     Object var28 = var27.getValue();
                     AntiRegear var42 = this;
                     BlockBreakEnum var43 = var42.r;
                     if (var28 == var43) {
                        break label46;
                     }
                     break label45;
                  }

                  AntiRegear var54 = this;
                  List<Data12> var55 = var54.list;
                  Predicate<Data12> var48 = var0 -> {
                     long var1x = System.currentTimeMillis();
                     long var18 = var0.method977();
                     if (var1x - var18 > 200L) {
                        boolean var15x;
                        if (MINECRAFTCLIENT.world != null) {
                           ClientWorld var11 = MINECRAFTCLIENT.world;
                           BlockPos var17 = var0.getBlockPos976();
                           if (!(var11.getBlockState(var17).getBlock() instanceof ShulkerBoxBlock)) {
                              var15x = true;
                           } else {
                              var15x = false;
                           }
                        } else {
                           var15x = true;
                        }

                        return var15x;
                     } else {
                        return false;
                     }
                  };
                  boolean var56 = var55.removeIf(var48);
                  AntiRegear var57 = this;
                  List<BlockPos> var58 = var57.list1;
                  Predicate<BlockPos> var63 = var0 -> {
                     boolean var7;
                     if (!(MINECRAFTCLIENT.world.getBlockState(var0).getBlock() instanceof ShulkerBoxBlock)) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     return var7;
                  };
                  boolean var59 = var58.removeIf(var63);
                  AntiRegear var60 = this;
                  Config var61 = var60.config2;
                  Object var62 = var61.getValue();
                  AntiRegear var64 = this;
                  BlockBreakEnum var65 = var64.r;
                  if (var62 == var65) {
                     break label46;
                  }
               }

               this.execute62();
               BlockBreakEnum var47 = this.config2.getValue();
               this.r = var47;
            }

            switch ((BlockBreakEnum)this.config2.getValue()) {
               case Block:
                  this.execute61();
                  break;
               case Break:
                  this.execute60();
                  break;
               case Both:
                  this.execute61();
                  this.execute60();
                  break;
               case Scavenge:
                  this.execute949();
            }
         }
      }
   }

   private void execute60() {
      SpeedMine var4 = SpeedMine.getSpeedMineModule1560();
      if (var4 != null) {
         for (BlockEntity var6 : getList522()) {
            if (var6 instanceof ShulkerBoxBlockEntity var7) {
               BlockPos var37 = var7.getPos();
               if (!this.method438(var37)) {
                  Vec3d var8 = var7.getPos().toCenterPos();
                  ClientPlayerEntity var27 = MINECRAFTCLIENT.player;
                  Vec3d var38 = var8;
                  double var32 = MathHelper.sqrt((float)var27.squaredDistanceTo(var38));
                  double var44 = this.config6.getValue();
                  if (var32 <= var44) {
                     SpeedMine var35 = var4;
                     BlockPos var40 = var7.getPos();
                     if (var35.method696(var40)) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   boolean method438(BlockPos var1) {
      if (this.list1.contains(var1)) {
         return true;
      }

      Iterator var4 = this.list.iterator();

      while (var4.hasNext()) {
         if (((Data12)var4.next()).getBlockPos976().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private void execute61() {
      for (BlockEntity var8 : getList522()) {
         if (var8 instanceof ShulkerBoxBlockEntity var9) {
            BlockPos var47 = var9.getPos();
            if (!this.method438(var47)) {
               Vec3d var10 = var9.getPos().toCenterPos();
               ClientPlayerEntity var30 = MINECRAFTCLIENT.player;
               Vec3d var48 = var10;
               double var35 = MathHelper.sqrt((float)var30.squaredDistanceTo(var48));
               double var59 = this.config6.getValue();
               if (var35 <= var59) {
                  BlockPos var11 = var9.getPos();
                  BlockState var42 = var9.getCachedState();
                  DirectionProperty var49 = FacingBlock.FACING;
                  Direction var13 = var42.get(var49);
                  BlockPos var61 = var11;
                  Direction var4 = var13;
                  BlockPos var62 = var61.offset(var4);
                  Item var63 = Items.OBSIDIAN;
                  boolean var72 = this.config12.getValue();
                  ScreenHotbarEnum var80 = this.config13.getValue();
                  Helper126 var45 = new Helper126(var62, var63, var72, var80);
                  double var54 = this.config9.getValue();
                  boolean var68 = this.config8.getValue();
                  boolean var77 = this.config10.getValue();
                  double var85 = this.config11.getValue();
                  if (var45.method2071(var54, var68, var77, var85)) {
                     return;
                  }
               }
            }
         }
      }
   }

   public void setValue943(BlockPos var1) {
      List var7 = this.list;
      long var5 = System.currentTimeMillis();
      Data12 var3 = new Data12(var1, var5);
      boolean var8 = var7.add(var3);
      if (!this.list1.contains(var1)) {
         boolean var14 = this.list1.add(var1);
      }
   }

   @EventListener
   public void onClientEvent26(ClientEvent26 var1) {
      if (var1.block instanceof ShulkerBoxBlock) {
         BlockPos var7 = var1.blockPos;
         this.setValue943(var7);
      }
   }

   @EventListener
   public void onMinecraftClient2SetScreenHeadEvent(MinecraftClient2SetScreenHeadEvent var1) {
      Object var5 = this.config2.getValue();
      BlockBreakEnum var3 = BlockBreakEnum.Scavenge;
      if (var5 == var3 && var1.getScreen353() instanceof ShulkerBoxScreen) {
         if (this.isFlag764()) {
            this.execute948();
            Object var14 = this.x.getValue();
            SilentVanillaEnum var16 = SilentVanillaEnum.Silent;
            if (var14 == var16) {
               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnInventoryEvent(ClientPlayNetworkHandlerOnInventoryEvent var1) {
      Object var5 = this.config2.getValue();
      BlockBreakEnum var3 = BlockBreakEnum.Scavenge;
      if (var5 == var3) {
         int var9 = var1.getInventoryS2CPacket412().getSyncId();
         this.setValue199(var9);
      }
   }

   public static List<BlockEntity> getList522() {
      ArrayList var0 = new ArrayList();
      ArrayList var2 = var0;
      if (MINECRAFTCLIENT.world == null) {
         return var2;
      }

      if (MINECRAFTCLIENT.player == null) {
         return var2;
      }

      ClientChunkManager var3 = MINECRAFTCLIENT.world.getChunkManager();

      for (int var4 = -2; var4 < 2; var4++) {
         for (int var5 = -2; var5 < 2; var5++) {
            int var26 = (int)MINECRAFTCLIENT.player.getX() / 16;
            int var44 = var4;
            int var6 = var26 + var44;
            int var33 = (int)MINECRAFTCLIENT.player.getZ() / 16;
            int var46 = var5;
            int var7 = var33 + var46;
            ClientChunkManager var35 = var3;
            int var47 = var6;
            int var1 = var7;
            WorldChunk var8 = var35.getWorldChunk(var47, var1);
            if (var8 != null) {
               ArrayList var38 = var2;
               Collection var50 = var8.getBlockEntities().values();
               boolean var39 = var38.addAll(var50);
            }
         }
      }

      return var2;
   }

   private void execute62() {
      this.j.clear();
      this.i.clear();
      this.h.clear();
      this.g.clear();
      this.f.clear();
      this.e.clear();
      this.d.clear();
      this.c.clear();
      Object var2 = null;
      this.b = (BlockPos)var2;
      Object var26 = null;
      this.a = (BlockPos)var26;
      this.longVal = 0L;
      this.intVal14 = 0;
      this.intVal15 = 0;
      this.intVal16 = -2147483648;
      this.longVal17 = 0L;
      Object var34 = null;
      this.string19 = (String)var34;
   }

   private boolean isFlag764() {
      boolean var5;
      if (this.b == null) {
         if (this.a != null) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = true;
      }

      return var5;
   }

   private void execute948() {
      this.intVal16 = -2147483648;
   }

   private void setValue199(int var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.player.currentScreenHandler instanceof ShulkerBoxScreenHandler var4) {
            int var21 = var4.syncId;
            if (var1 == var21) {
               if (this.b == null) {
                  if (this.a != null) {
                     AntiRegear var25 = this;
                     ShulkerBoxScreenHandler var27 = var4;
                     int var28 = var27.syncId;
                     var25.intVal16 = var28;
                     AntiRegear var26 = this;
                     ShulkerBoxScreenHandler var29 = var4;
                     var26.setValue965(var29);
                  }
               } else {
                  AntiRegear var19 = this;
                  ShulkerBoxScreenHandler var22 = var4;
                  int var23 = var22.syncId;
                  var19.intVal16 = var23;
                  AntiRegear var20 = this;
                  ShulkerBoxScreenHandler var24 = var4;
                  var20.setValue965(var24);
               }
            }
         }
      }
   }

   private void execute949() {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            this.execute973();
            long var5 = MINECRAFTCLIENT.world.getTime();
            long var2 = var5;
            this.setValue950(var2);
            long var59 = var5;
            this.setValue956(var59);
            if (MINECRAFTCLIENT.player.currentScreenHandler instanceof ShulkerBoxScreenHandler var7) {
               int var57 = this.intVal16;
               int var86 = var7.syncId;
               if (var57 == var86) {
                  ShulkerBoxScreenHandler var87 = var7;
                  this.setValue965(var87);
               }
            } else {
               this.intVal15 = 0;
               this.intVal16 = -2147483648;
               if (this.a != null) {
                  long var30 = var5;
                  long var88 = this.longVal;
                  if (var30 <= var88) {
                     return;
                  }

                  Map<BlockPos, Integer> var34 = this.f;
                  BlockPos var64 = this.a;
                  Integer var91 = 0;
                  int var37 = var34.getOrDefault(var64, var91);
                  int var69 = this.t.getValue();
                  if (var37 >= var69) {
                     Set var39 = this.g;
                     BlockPos var72 = this.a.toImmutable();
                     boolean var40 = var39.add(var72);
                     BlockPos var74 = this.a;
                     this.setValue974(var74);
                     BlockPos var43 = this.a;
                     BlockPos var76 = this.b;
                     if (var43.equals(var76)) {
                        Object var77 = null;
                        this.b = (BlockPos)var77;
                     }
                  }

                  Object var78 = null;
                  this.a = (BlockPos)var78;
                  this.longVal = 0L;
               }

               if (MINECRAFTCLIENT.currentScreen == null) {
                  if (this.intVal14 > 0) {
                     int var82 = this.intVal14 - 1;
                     this.intVal14 = var82;
                  }

                  long var83 = var5;
                  this.setValue957(var83);
               }
            }
         }
      }
   }

   private void setValue950(long var1) {
      double var9 = this.config6.getValue();

      for (BlockEntity var12 : getList522()) {
         if (var12 instanceof ShulkerBoxBlockEntity) {
            BlockPos var13 = var12.getPos();
            BlockPos var4 = var13;
            if (this.method603(var4)) {
               BlockPos var78 = var13;
               this.method951(var78, var1);
            }
         }
      }

      Vec3d var104 = MINECRAFTCLIENT.player.getEyePos();
      BlockPos var105 = MINECRAFTCLIENT.player.getBlockPos();
      int var106 = (int)Math.ceil(var9);
      double var50 = var9;
      double var91 = var9;
      double var14 = var50 * var91;
      Mutable var54 = new Mutable();
      Mutable var16 = var54;
      int var17 = -var106;

      while (true) {
         int var57 = var17;
         int var79 = var106;
         if (var57 > var79) {
            return;
         }

         int var18 = -var106;

         while (true) {
            int var60 = var18;
            int var80 = var106;
            if (var60 > var80) {
               var17++;
               break;
            }

            int var19 = -var106;

            while (true) {
               int var63 = var19;
               int var81 = var106;
               if (var63 > var81) {
                  var18++;
                  break;
               }

               Mutable var64 = var16;
               int var83 = var105.getX();
               int var93 = var17;
               int var84 = var83 + var93;
               int var95 = var105.getY();
               int var7 = var18;
               int var96 = var95 + var7;
               int var102 = var105.getZ();
               int var8 = var19;
               int var103 = var102 + var8;
               Mutable var65 = var64.set(var84, var96, var103);
               Vec3d var66 = var104;
               Vec3d var86 = Vec3d.ofCenter(var16);
               double var67 = var66.squaredDistanceTo(var86);
               double var97 = var14;
               if (!(var67 > var97)) {
                  ClientWorld var71 = MINECRAFTCLIENT.world;
                  Mutable var87 = var16;
                  if (var71.getBlockState(var87).getBlock() instanceof ShulkerBoxBlock) {
                     Mutable var88 = var16;
                     if (this.method603(var88)) {
                        BlockPos var90 = var16.toImmutable();
                        this.method951(var90, var1);
                     }
                  }
               }

               var19++;
            }
         }
      }
   }

   private boolean method603(BlockPos var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1 == null) {
            return false;
         }

         if (this.g.contains(var1) || this.method438(var1) || this.method708(var1)) {
            return false;
         }

         if (this.method696(var1)) {
            return false;
         }

         double var8 = this.config6.getValue();
         Vec3d var30 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var40 = Vec3d.ofCenter(var1);
         double var31 = var30.squaredDistanceTo(var40);
         double var4 = var8;
         double var6 = var8;
         double var41 = var4 * var6;
         boolean var34;
         if (var31 <= var41) {
            var34 = true;
         } else {
            var34 = false;
         }

         return var34;
      } else {
         return false;
      }
   }

   private void method951(BlockPos var1, long var2) {
      if (!this.g.contains(var1)) {
         if (!this.method438(var1)) {
            BlockPos var8 = var1.toImmutable();
            Map var16 = this.c;
            BlockPos var28 = var8;
            Long var32 = System.nanoTime();
            Object var17 = var16.putIfAbsent(var28, var32);
            Map var19 = this.j;
            BlockPos var29 = var8;
            Long var35 = var2;
            Object var20 = var19.put(var29, var35);
            Map var22 = this.i;
            BlockPos var30 = var8;
            Object var23 = var22.computeIfAbsent(var30, var2x -> var2);
            Map var25 = this.h;
            BlockPos var31 = var8;
            Object var26 = var25.computeIfAbsent(var31, var1x -> {
               long var6 = this.longVal17;
               long var8x = var6 + 1L;
               this.longVal17 = var8x;
               return var6;
            });
         }
      }
   }

   private boolean method696(BlockPos var1) {
      double var8 = this.z.getValue();
      if (!(var8 <= 0.0)) {
         if (MINECRAFTCLIENT.player == null) {
            return false;
         }

         Vec3d var22 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var28 = Vec3d.ofCenter(var1);
         double var23 = var22.squaredDistanceTo(var28);
         double var29 = var8;
         double var6 = var8;
         double var31 = var29 * var6;
         boolean var26;
         if (var23 <= var31) {
            var26 = true;
         } else {
            var26 = false;
         }

         return var26;
      } else {
         return false;
      }
   }

   private boolean method708(BlockPos var1) {
      if (MINECRAFTCLIENT.world != null) {
         long var10 = MINECRAFTCLIENT.world.getTime();
         Map<BlockPos, Long> var16 = this.d;
         Long var23 = 0L;
         long var19 = var16.getOrDefault(var1, var23);
         if (var10 - var19 < 0L) {
            return true;
         }
      }

      return false;
   }

   private boolean method711(BlockPos var1) {
      return MINECRAFTCLIENT.world.getBlockState(var1).getBlock() instanceof ShulkerBoxBlock;
   }

   private boolean method952(BlockPos var1, long var2) {
      Long var7 = this.i.get(var1);
      boolean var17;
      if (var7 != null) {
         long var18 = var7;
         if (var2 - var18 >= 0L) {
            var17 = true;
         } else {
            var17 = false;
         }
      } else {
         var17 = true;
      }

      return var17;
   }

   private boolean method953(BlockPos var1, long var2) {
      if (var1 != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         if (this.method711(var1)) {
            return true;
         }

         Long var7 = this.j.get(var1);
         if (var7 != null) {
            long var36 = var7;
            if (var2 - var36 > 40L) {
               return false;
            }

            BlockState var8 = MINECRAFTCLIENT.world.getBlockState(var1);
            boolean var33;
            if (!var8.isAir()) {
               if (var8.isReplaceable()) {
                  var33 = true;
               } else {
                  var33 = false;
               }
            } else {
               var33 = true;
            }

            return var33;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean method954(BlockPos var1, long var2) {
      if (var1 == null || MINECRAFTCLIENT.world == null) {
         return false;
      }

      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      if (this.g.contains(var1) || this.method438(var1) || this.method696(var1)) {
         return false;
      }

      if (!this.j.containsKey(var1)) {
         return false;
      }

      if (!this.method952(var1, var2)) {
         return false;
      }

      if (!this.method953(var1, var2)) {
         return false;
      }

      Map<BlockPos, Long> var63 = this.e;
      Long var74 = 0L;
      long var66 = var63.getOrDefault(var1, var74);
      if (var2 - var66 < 0L) {
         return false;
      }

      double var11 = this.config6.getValue();
      Vec3d var46 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var59 = Vec3d.ofCenter(var1);
      double var47 = var46.squaredDistanceTo(var59);
      double var70 = var11;
      double var75 = var11;
      double var72 = var70 * var75;
      boolean var52;
      if (var47 <= var72) {
         var52 = true;
      } else {
         var52 = false;
      }

      return var52;
   }

   private BlockPos method955(long var1) {
      BlockPos var7 = null;
      long var8 = 9223372036854775807L;

      for (Entry var11 : this.h.entrySet()) {
         BlockPos var12 = (BlockPos)var11.getKey();
         BlockPos var4 = var12;
         if (this.method954(var4, var1)) {
            long var32 = (Long)var11.getValue();
            long var42 = var8;
            if (var32 < var42) {
               var8 = (Long)var11.getValue();
               var7 = var12;
            }
         }
      }

      return var7;
   }

   private void setValue956(long var1) {
      boolean var9 = this.j.entrySet().removeIf(var3 -> {
         long var34 = var3.getValue();
         if (var1 - var34 > 200L) {
            Map var12 = this.i;
            Object var25 = var3.getKey();
            Object var13x = var12.remove(var25);
            Map var15 = this.h;
            Object var27 = var3.getKey();
            Object var16 = var15.remove(var27);
            Map var18 = this.f;
            Object var29 = var3.getKey();
            Object var19 = var18.remove(var29);
            Map var21 = this.c;
            Object var31 = var3.getKey();
            Object var22 = var21.remove(var31);
            return true;
         } else {
            return false;
         }
      });
      boolean var13 = this.d.entrySet().removeIf(var2 -> {
         long var12 = var2.getValue();
         boolean var9x;
         if (var1 - var12 >= 0L) {
            var9x = true;
         } else {
            var9x = false;
         }

         return var9x;
      });
      boolean var17 = this.e.entrySet().removeIf(var2 -> {
         long var12 = var2.getValue();
         boolean var9x;
         if (var1 - var12 >= 0L) {
            var9x = true;
         } else {
            var9x = false;
         }

         return var9x;
      });
   }

   private void setValue957(long var1) {
      ScreenHandler var8 = MINECRAFTCLIENT.player.currentScreenHandler;
      PlayerScreenHandler var23 = MINECRAFTCLIENT.player.playerScreenHandler;
      if (var8 == var23) {
         if (this.a == null) {
            if (this.intVal14 <= 0) {
               BlockPos var25 = this.b;
               if (!this.method954(var25, var1)) {
                  Object var26 = null;
                  this.b = (BlockPos)var26;
               }

               if (this.b == null) {
                  BlockPos var28 = this.method955(var1);
                  this.b = var28;
                  if (this.b != null) {
                     AntiRegear var35 = this;
                     AntiRegear var36 = this;
                     BlockPos var37 = var36.b;
                     long var38 = var1;
                     var35.method958(var37, var38);
                  }
               } else {
                  AntiRegear var21 = this;
                  AntiRegear var29 = this;
                  BlockPos var30 = var29.b;
                  long var33 = var1;
                  var21.method958(var30, var33);
               }
            }
         }
      }
   }

   private void method958(BlockPos var1, long var2) {
      if (!this.method953(var1, var2)) {
         this.setValue974(var1);
         Object var50 = this.c.remove(var1);
         BlockPos var85 = this.b;
         if (var1.equals(var85)) {
            Object var86 = null;
            this.b = (BlockPos)var86;
         }
      } else {
         Map<BlockPos, Integer> var15 = this.f;
         Integer var88 = 0;
         int var89 = var15.getOrDefault(var1, var88);
         Data10 var11 = this.method961(var1, var89);
         if (var11 == null) {
            this.method960(var1, var2);
         } else {
            if (this.config8.getValue()) {
               float[] var108 = Helper110.method1962(var11.vec3d());
               float var44 = var108[0];
               float var79 = var108[1];
               Helper110.method755(var44, var79);
               Data10 var80 = var11;
               this.setValue959(var80);
               Helper110.execute52();
            } else {
               Data10 var56 = var11;
               this.setValue959(var56);
            }

            Map<BlockPos, Integer> var29 = this.f;
            BlockPos var58 = var1.toImmutable();
            Integer var91 = 1;
            int var12 = var29.merge(var58, var91, Integer::sum);
            BlockPos var60 = var1.toImmutable();
            this.a = var60;
            long var63 = var2 + 20L;
            this.longVal = var63;
            int var69 = this.u.getValue();
            this.intVal14 = var69;
            int var36 = var12;
            int var74 = this.t.getValue();
            if (var36 >= var74) {
               Map var38 = this.e;
               BlockPos var76 = var1.toImmutable();
               long var106 = this.s.getValue().intValue();
               Long var96 = var2 + var106;
               Object var39 = var38.put(var76, var96);
            }
         }
      }
   }

   private void setValue959(Data10 var1) {
      ClientPlayerInteractionManager var7 = MINECRAFTCLIENT.interactionManager;
      ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
      Hand var4 = Hand.MAIN_HAND;
      BlockHitResult var15 = var1.blockHitResult();
      if (var7.interactBlock(var13, var4, var15).isAccepted()) {
         ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
         Hand var14 = Hand.MAIN_HAND;
         var12.swingHand(var14);
      }
   }

   private void method960(BlockPos var1, long var2) {
      Map<BlockPos, Integer> var10 = this.f;
      BlockPos var26 = var1.toImmutable();
      Integer var43 = 1;
      int var9 = var10.merge(var26, var43, Integer::sum);
      int var31 = this.u.getValue();
      this.intVal14 = var31;
      int var15 = var9;
      int var36 = this.t.getValue();
      if (var15 >= var36) {
         Set var17 = this.g;
         BlockPos var38 = var1.toImmutable();
         boolean var18 = var17.add(var38);
         this.setValue974(var1);
         Object var22 = this.c.remove(var1);
      } else {
         Map var24 = this.e;
         BlockPos var42 = var1.toImmutable();
         long var53 = this.s.getValue().intValue();
         Long var48 = var2 + var53;
         Object var25 = var24.put(var42, var48);
      }
   }

   private Data10 method961(BlockPos var1, int var2) {
      Data10[] var6 = this.method962(var1);
      if (var6.length == 0) {
         return null;
      }

      if (var2 == 0) {
         return var6[0];
      }

      Data10[] var11 = var6;
      int var19 = var6.length;
      int var17 = Math.floorMod(var2, var19);
      return var11[var17];
   }

   private Data10[] method962(BlockPos var1) {
      Vec3d var15 = MINECRAFTCLIENT.player.getEyePos();
      ArrayList var39 = new ArrayList();
      ArrayList var16 = var39;
      ArrayList var40 = new ArrayList();
      ArrayList var17 = var40;
      Direction[] var18 = Direction.values();
      int var19 = var18.length;
      int var20 = 0;

      while (true) {
         int var45 = var20;
         int var89 = var19;
         if (var45 >= var89) {
            ArrayList var79 = var16;
            Comparator var109 = Comparator.comparingDouble(Data10::doubleVal);
            var79.sort(var109);
            ArrayList var80 = var17;
            Comparator var111 = Comparator.comparingDouble(Data10::doubleVal);
            var80.sort(var111);
            int var126 = var16.size();
            int var139 = var17.size();
            int var127 = var126 + var139;
            ArrayList var81 = new ArrayList(var127);
            ArrayList var163 = var81;
            ArrayList var82 = var163;
            ArrayList var112 = var16;
            boolean var83 = var82.addAll(var112);
            ArrayList var84 = var163;
            ArrayList var113 = var17;
            boolean var85 = var84.addAll(var113);
            ArrayList var86 = var163;
            Data10[] var115 = new Data10[0];
            return (Data10[])var86.toArray(var115);
         }

         Direction[] var46 = var18;
         int var90 = var20;
         Direction var21 = var46[var90];
         Vec3d var49 = Vec3d.ofCenter(var1);
         double var95 = var21.getOffsetX() * 0.5;
         double var132 = var21.getOffsetY() * 0.5;
         double var150 = var21.getOffsetZ() * 0.5;
         Vec3d var22 = var49.add(var95, var132, var150);
         double[] var23 = k;
         int var24 = var23.length;
         int var25 = 0;

         while (true) {
            int var55 = var25;
            int var97 = var24;
            if (var55 >= var97) {
               var20++;
               break;
            }

            double[] var56 = var23;
            int var98 = var25;
            double var26 = var56[var98];
            double[] var28 = k;
            int var29 = var28.length;
            int var30 = 0;

            while (true) {
               int var63 = var30;
               int var99 = var29;
               if (var63 >= var99) {
                  var25++;
                  break;
               }

               double[] var64 = var28;
               int var100 = var30;
               double var31 = var64[var100];
               int[] var67 = Helper50.ARRAY;
               int var103 = var21.getAxis().ordinal();
               Vec3d var69;
               switch (var67[var103]) {
                  case 1:
                     double var7 = var26;
                     double var11 = var31;
                     var69 = new Vec3d(0.0, var7, var11);
                     break;
                  case 2:
                     double var123 = var26;
                     double var160 = var31;
                     var69 = new Vec3d(var123, 0.0, var160);
                     break;
                  case 3:
                     double var120 = var26;
                     double var142 = var31;
                     var69 = new Vec3d(var120, var142, 0.0);
                     break;
                  default:
                     Object var122 = null;
                     Object var137 = null;
                     MatchException var78 = new MatchException((String)var122, (Throwable)var137);
                     throw var78;
               }

               Vec3d var33 = var69;
               Vec3d var104 = var22;
               Vec3d var116 = var33;
               Vec3d var105 = var104.add(var116);
               Direction var134 = var21;
               Vec3d var34 = this.method964(var105, var1, var134);
               Direction var118 = var21;
               Vec3d var135 = var34;
               boolean var35 = this.method963(var1, var118, var135);
               Vec3d var140 = var34;
               Direction var152 = var21;
               BlockHitResult var119 = new BlockHitResult(var140, var152, var1, false);
               Vec3d var136 = var34;
               boolean var141 = var35;
               Vec3d var153 = var15;
               Vec3d var157 = var34;
               double var154 = var153.squaredDistanceTo(var157);
               Data10 var74 = new Data10(var119, var136, var141, var154);
               Data10 var36 = var74;
               ArrayList var77;
               if (var35) {
                  var77 = var16;
               } else {
                  var77 = var17;
               }

               Data10 var107 = var36;
               boolean var76 = var77.add(var107);
               var30++;
            }
         }
      }
   }

   private boolean method963(BlockPos var1, Direction var2, Vec3d var3) {
      ClientWorld var12 = MINECRAFTCLIENT.world;
      Vec3d var27 = MINECRAFTCLIENT.player.getEyePos();
      ShapeType var8 = ShapeType.OUTLINE;
      FluidHandling var9 = FluidHandling.NONE;
      ClientPlayerEntity var28 = MINECRAFTCLIENT.player;
      RaycastContext var5 = new RaycastContext(var27, var3, var8, var9, var28);
      BlockHitResult var11 = var12.raycast(var5);
      if (var11 != null) {
         Type var16 = var11.getType();
         Type var23 = Type.BLOCK;
         if (var16 == var23 && var11.getBlockPos().equals(var1) && var11.getSide() == var2) {
            return true;
         }
      }

      return false;
   }

   private Vec3d method964(Vec3d var1, BlockPos var2, Direction var3) {
      double var20 = var1.x;
      double var42 = var2.getX() + 0.08;
      double var79 = var2.getX() + 0.92;
      double var14 = MathHelper.clamp(var20, var42, var79);
      double var25 = var1.y;
      double var48 = var2.getY() + 0.08;
      double var87 = var2.getY() + 0.92;
      double var16 = MathHelper.clamp(var25, var48, var87);
      double var30 = var1.z;
      double var54 = var2.getZ() + 0.08;
      double var95 = var2.getZ() + 0.92;
      double var18 = MathHelper.clamp(var30, var54, var95);
      int[] var34 = Helper50.ARRAY1;
      int var38 = var3.ordinal();
      Vec3d var37;
      switch (var34[var38]) {
         case 1:
            double var65 = var14;
            double var105 = var2.getY();
            double var129 = var18;
            var37 = new Vec3d(var65, var105, var129);
            break;
         case 2:
            double var71 = var14;
            double var113 = var2.getY() + 1.0;
            double var135 = var18;
            var37 = new Vec3d(var71, var113, var135);
            break;
         case 3:
            double var73 = var14;
            double var115 = var16;
            double var139 = var2.getZ();
            var37 = new Vec3d(var73, var115, var139);
            break;
         case 4:
            double var63 = var14;
            double var101 = var16;
            double var127 = var2.getZ() + 1.0;
            var37 = new Vec3d(var63, var101, var127);
            break;
         case 5:
            double var69 = var2.getX();
            double var107 = var16;
            double var131 = var18;
            var37 = new Vec3d(var69, var107, var131);
            break;
         case 6:
            double var61 = var2.getX() + 1.0;
            double var99 = var16;
            double var121 = var18;
            var37 = new Vec3d(var61, var99, var121);
            break;
         default:
            Object var56 = null;
            Object var7 = null;
            MatchException var36 = new MatchException((String)var56, (Throwable)var7);
            throw var36;
      }

      return var37;
   }

   private void setValue965(ShulkerBoxScreenHandler var1) {
      int var6 = this.intVal16;
      int var23 = var1.syncId;
      if (var6 == var23) {
         if (this.b == null) {
            if (this.a == null) {
               return;
            }

            BlockPos var26 = this.a.toImmutable();
            this.b = var26;
         }

         BlockPos var5 = this.b;
         BlockPos var27 = var5;
         if (this.method438(var27)) {
            MINECRAFTCLIENT.player.closeHandledScreen();
            Map var19 = this.c;
            BlockPos var28 = var5;
            Object var20 = var19.remove(var28);
            this.execute967();
         } else {
            BlockPos var4 = var5;
            this.method966(var1, var4);
         }
      }
   }

   private void method966(ShulkerBoxScreenHandler var1, BlockPos var2) {
      List var5 = this.method968(var1);
      if (this.method970(var1, var5)) {
         this.intVal15 = 0;
         this.intVal14 = 0;
      }

      if (this.method972(var1)) {
         int var64 = this.intVal15 + 1;
         this.intVal15 = var64;
         if (this.intVal15 >= 1) {
            long var11 = MINECRAFTCLIENT.world.getTime();
            Set var31 = this.g;
            BlockPos var67 = var2.toImmutable();
            boolean var32 = var31.add(var67);
            Map var34 = this.d;
            BlockPos var69 = var2.toImmutable();
            Long var79 = var11 + 40L;
            Object var35 = var34.put(var69, var79);
            this.setValue974(var2);
            MINECRAFTCLIENT.player.closeHandledScreen();
            Long var13 = this.c.remove(var2);
            if (this.w.getValue() && var13 != null) {
               long var49 = System.nanoTime();
               long var81 = var13;
               long var14 = (var49 - var81) / 1000000L;
               int var56 = var2.getX();
               int var73 = var2.getY();
               int var86 = var2.getZ();
               long var6 = var14;
               long var90 = var6;
               int var92 = var86;
               int var93 = var73;
               int var94 = var56;
               HachimiHelper2.setValue55("§aScavenged shulker at §7" + var94 + " " + var93 + " " + var92 + " §ain §7" + var90 + " ms");
            }

            this.execute967();
         }
      }
   }

   private void execute967() {
      Object var2 = null;
      this.b = (BlockPos)var2;
      Object var8 = null;
      this.a = (BlockPos)var8;
      this.longVal = 0L;
      int var15 = this.u.getValue();
      this.intVal14 = var15;
      this.intVal15 = 0;
      this.intVal16 = -2147483648;
   }

   private List<Data11> method968(ShulkerBoxScreenHandler var1) {
      ArrayList var2 = new ArrayList(27);
      ArrayList var7 = var2;

      for (int var8 = 0; var8 < 27; var8++) {
         int var25 = var8;
         ItemStack var9 = var1.getSlot(var25).getStack();
         if (!var9.isEmpty()) {
            ArrayList var19 = var7;
            int var4 = var8;
            ItemStack var6 = var9;
            int var28 = this.method969(var6);
            Data11 var26 = new Data11(var4, var28);
            boolean var20 = var19.add(var26);
         }
      }

      ArrayList var12 = var7;
      Comparator var24 = Comparator.comparingInt(Data11::intVal1).thenComparingInt(Data11::intVal);
      var12.sort(var24);
      return var7;
   }

   private int method969(ItemStack var1) {
      if (this.method499(var1)) {
         return 0;
      }

      Item var19 = Items.TOTEM_OF_UNDYING;
      if (var1.isOf(var19)) {
         return 1;
      }

      Item var20 = Items.ENDER_PEARL;
      if (var1.isOf(var20)) {
         return 2;
      }

      Item var21 = Items.OBSIDIAN;
      if (var1.isOf(var21)) {
         return 3;
      }

      Item var22 = Items.END_CRYSTAL;
      return var1.isOf(var22) ? 4 : 5;
   }

   private boolean method499(ItemStack var1) {
      ComponentType<PotionContentsComponent> var3 = DataComponentTypes.POTION_CONTENTS;
      PotionContentsComponent var4 = var1.get(var3);
      if (var4 != null) {
         if (var4.potion().isEmpty()) {
            return false;
         }

         RegistryEntry var5 = var4.potion().get();
         RegistryEntry var16 = var5;
         RegistryEntry var24 = Potions.TURTLE_MASTER;
         if (!var16.matches(var24)) {
            RegistryEntry var18 = var5;
            RegistryEntry var25 = Potions.LONG_TURTLE_MASTER;
            if (!var18.matches(var25)) {
               RegistryEntry var20 = var5;
               RegistryEntry var26 = Potions.STRONG_TURTLE_MASTER;
               boolean var23;
               if (var20.matches(var26)) {
                  var23 = true;
               } else {
                  var23 = false;
               }

               return var23;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private boolean method970(ShulkerBoxScreenHandler var1, List<Data11> var2) {
      if (var2.isEmpty()) {
         return false;
      }

      Object var20 = this.y.getValue();
      ViewFeetEnum var4 = ViewFeetEnum.Feet;
      boolean var21;
      if (var20 == var4) {
         var21 = true;
      } else {
         var21 = false;
      }

      boolean var7 = var21;
      boolean var8 = this.v.getValue();
      this.execute973();
      boolean var9 = false;
      boolean var10 = false;

      try {
         Iterator var11 = var2.iterator();

         while (var11.hasNext()) {
            Data11 var12 = (Data11)var11.next();
            int var74 = var12.intVal();
            ItemStack var13 = var1.getSlot(var74).getStack();
            if (var13.isEmpty()) {
               continue;
            }

            boolean var72 = var8 && (this.list18.isEmpty() || this.list18.contains(var13.getItem()));
            if (var72) {
               ItemStack var5 = var13;
               if (this.method971(var1, var5)) {
                  Manager6 var57 = Managers.manager6;
                  int var79 = var12.intVal();
                  var57.setValue627(var79);
                  var9 = true;
                  int var81 = var12.intVal();
                  if (var1.getSlot(var81).getStack().isEmpty()) {
                     continue;
                  }
               }
            }

            if (var7 && !var10) {
               Helper110.method755(MINECRAFTCLIENT.player.getYaw(), 90.0F);
               var10 = true;
            }

            Manager6 var69 = Managers.manager6;
            int var84 = var12.intVal();
            SlotActionType var6 = SlotActionType.THROW;
            int var70 = var69.method629(var84, 1, var6);
            var9 = true;
         }
      } finally {
         if (var10) {
            Helper110.execute52();
         }
      }

      return var9;
   }

   private boolean method971(ShulkerBoxScreenHandler var1, ItemStack var2) {
      int var5 = 27;

      while (true) {
         int var7 = var5;
         int var21 = var1.slots.size();
         if (var7 >= var21) {
            return false;
         }

         int var22 = var5;
         ItemStack var6 = var1.getSlot(var22).getStack();
         if (var6.isEmpty()) {
            return true;
         }

         int var15 = var6.getCount();
         int var24 = var6.getMaxCount();
         if (var15 < var24) {
            if (ItemStack.areItemsAndComponentsEqual(var6, var2)) {
               return true;
            }

            var5++;
         } else {
            var5++;
         }
      }
   }

   private boolean method972(ShulkerBoxScreenHandler var1) {
      for (int var4 = 0; var4 < 27; var4++) {
         int var12 = var4;
         if (!var1.getSlot(var12).getStack().isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private void execute973() {
      Helper4 var65;
      if (Managers.manager != null) {
         var65 = Managers.manager.getHelper4555();
      } else {
         var65 = null;
      }

      Helper4 var2 = var65;
      String var63;
      if (var2 != null) {
         var63 = var2.string;
      } else {
         var63 = null;
      }

      String var3 = var63;
      if (var2 == null) {
         Kit var4 = Kit.getKitModule1308();
         if (var4 != null) {
            if (var4.isFlag87()) {
               String var81 = var4.getString1313();
               ArrayList var16 = new ArrayList();
               ArrayList var5 = var16;

               for (ItemStack var7 : var4.getMap1312().values()) {
                  if (!var7.isEmpty()) {
                     ArrayList var28 = var5;
                     Item var67 = var7.getItem();
                     if (!var28.contains(var67)) {
                        ArrayList var30 = var5;
                        Item var69 = var7.getItem();
                        boolean var31 = var30.add(var69);
                     }
                  }
               }

               ArrayList var70 = var5;
               this.list18 = var70;
               String var71 = var81;
               this.string19 = var71;
            } else {
               AntiRegear var86 = this;
               ArrayList var93 = new ArrayList();
               var86.list18 = var93;
               AntiRegear var87 = this;
               Object var94 = null;
               var87.string19 = (String)var94;
            }
         } else {
            AntiRegear var34 = this;
            ArrayList var72 = new ArrayList();
            var34.list18 = var72;
            AntiRegear var35 = this;
            Object var73 = null;
            var35.string19 = (String)var73;
         }
      } else {
         ArrayList var82;
         Iterator var83;
         label67: {
            if (var3 != null) {
               String var37 = var3;
               String var75 = this.string19;
               if (!var37.equals(var75)) {
                  ArrayList var88 = new ArrayList();
                  var82 = var88;
                  Helper4 var89 = var2;
                  Map var90 = var89.map;
                  Collection var91 = var90.values();
                  Iterator var92 = var91.iterator();
                  var83 = var92;
                  break label67;
               }

               if (!this.list18.isEmpty()) {
                  return;
               }
            }

            ArrayList var42 = new ArrayList();
            var82 = var42;
            Helper4 var43 = var2;
            Map var44 = var43.map;
            Collection var45 = var44.values();
            Iterator var46 = var45.iterator();
            var83 = var46;
         }

         while (var83.hasNext()) {
            Item var85 = ((Helper5)var83.next()).getItem80();
            if (var85 != null) {
               Item var57 = var85;
               Item var78 = Items.AIR;
               if (var57 != var78) {
                  ArrayList var58 = var82;
                  Item var79 = var85;
                  if (!var58.contains(var79)) {
                     ArrayList var60 = var82;
                     Item var80 = var85;
                     boolean var61 = var60.add(var80);
                  }
               }
            }
         }

         ArrayList var76 = var82;
         this.list18 = var76;
         String var77 = var3;
         this.string19 = var77;
      }
   }

   private void setValue974(BlockPos var1) {
      Object var5 = this.j.remove(var1);
      Object var8 = this.h.remove(var1);
      Object var11 = this.i.remove(var1);
      Object var14 = this.f.remove(var1);
      Object var17 = this.e.remove(var1);
      if (var1 != null) {
         BlockPos var32 = this.b;
         if (var1.equals(var32)) {
            Object var33 = null;
            this.b = (BlockPos)var33;
         }
      }

      if (var1 != null) {
         BlockPos var35 = this.a;
         if (var1.equals(var35)) {
            Object var36 = null;
            this.a = (BlockPos)var36;
            this.longVal = 0L;
         }
      }
   }

   public void setValue975(BlockPos var1) {
      this.setValue943(var1);
   }

   static {
      double[] var11 = new double[]{-0.3, 0.0, 0.3};
      k = var11;
   }
}
