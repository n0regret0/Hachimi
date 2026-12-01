package net.hachimi.client.impl.module;


import java.lang.invoke.LambdaMetafactory;
import java.util.function.Predicate;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.PLAINSHIFTEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.WHITELISTBLACKLISTEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.AbstractBlockAccessor;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SelfFill extends BlockPlacer {
   private static SelfFill selfFillModule;
   public final Config<List<Block>> config2;
   public final Config<WHITELISTBLACKLISTEnum> config6;
   public final Config<PLAINSHIFTEnum> config7;
   public final Config<ScreenHotbarEnum> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> config15;
   private BlockPos z;
   private boolean y;
   private boolean x;
   public double w;

   public SelfFill() {
      super("SelfFill", "Places solid blocks inside you blocking your lower hitbox.", COMBATMISCEnum.COMBAT, 101);
      Block[] var118 = new Block[2];
      Block var10 = Blocks.OBSIDIAN;
      var118[0] = var10;
      Block var178 = Blocks.ENDER_CHEST;
      var118[1] = var178;
      BlockListConfig var48 = new BlockListConfig("Blocks", "Blocks to use for self-fill", var118);
      Config var25 = this.register(var48);
      this.config2 = var25;
      WHITELISTBLACKLISTEnum var121 = WHITELISTBLACKLISTEnum.WHITELIST;
      WHITELISTBLACKLISTEnum[] var157 = WHITELISTBLACKLISTEnum.values();
      EnumConfig var49 = new EnumConfig<>("Selection", "Filter mode for the block list", var121, var157);
      Config var27 = this.register(var49);
      this.config6 = var27;
      PLAINSHIFTEnum var124 = PLAINSHIFTEnum.PLAIN;
      PLAINSHIFTEnum[] var159 = PLAINSHIFTEnum.values();
      EnumConfig var50 = new EnumConfig<>("Mode", "The mode for block fill", var124, var159);
      Config var29 = this.register(var50);
      this.config7 = var29;
      ScreenHotbarEnum var127 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var161 = ScreenHotbarEnum.values();
      EnumConfig var51 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var127, var161);
      Config var31 = this.register(var51);
      this.config8 = var31;
      Boolean var131 = true;
      BooleanConfig var52 = new BooleanConfig("Rotate", "Rotates to block before placing", var131);
      Config var33 = this.register(var52);
      this.config9 = var33;
      Boolean var135 = true;
      BooleanConfig var53 = new BooleanConfig("Attack", "Attacks crystals or instant-breaks blocks in the way", var135);
      Config var35 = this.register(var53);
      this.config10 = var35;
      Boolean var139 = false;
      BooleanConfig var54 = new BooleanConfig("Center", "Centers the player on the block before filling", var139);
      Config var37 = this.register(var54);
      this.config11 = var37;
      Boolean var143 = false;
      BooleanConfig var55 = new BooleanConfig("Head", "Also fills head block when Cobweb is whitelisted", var143, this::isFlag764);
      Config var39 = this.register(var55);
      this.config12 = var39;
      Boolean var147 = true;
      BooleanConfig var56 = new BooleanConfig("MultiPlace", "Fills all occupied block positions", var147, () -> {
         boolean var6;
         if (!this.config11.getValue()) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var41 = this.register(var56);
      this.config13 = var41;
      Boolean var151 = false;
      BooleanConfig var57 = new BooleanConfig("Persistent", "Keeps SelfFill enabled after filling", var151, () -> {
         Object var4 = this.config7.getValue();
         PLAINSHIFTEnum var2 = PLAINSHIFTEnum.NO_LAG_BACK;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var43 = this.register(var57);
      this.config14 = var43;
      Boolean var155 = true;
      BooleanConfig var58 = new BooleanConfig("JumpDisable", "Disables when jumping while Persistent is active", var155, () -> {
         boolean var11;
         if (this.config14.getValue()) {
            Object var9 = this.config7.getValue();
            PLAINSHIFTEnum var2 = PLAINSHIFTEnum.NO_LAG_BACK;
            if (var9 != var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var45 = this.register(var58);
      this.config15 = var45;
      selfFillModule = this;
   }

   public static SelfFill getSelfFillModule1211() {
      return selfFillModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            SelfFill var19 = this;
            var19.execute53();
         } else {
            if (this.config11.getValue()) {
               Helper149.execute51();
               this.x = true;
            }

            double var17 = MINECRAFTCLIENT.player.getY();
            this.w = var17;
            this.y = false;
         }
      } else {
         SelfFill var6 = this;
         var6.execute53();
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.execute53();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var6) {
            double var27 = var6.getX();
            double var31 = var6.getY();
            double var33 = var6.getZ();
            Vec3d var15 = new Vec3d(var27, var31, var33);
            Vec3d var35 = var15;
            Vec3d var18 = MINECRAFTCLIENT.player.getPos();
            Vec3d var23 = var35;
            if (var18.squaredDistanceTo(var23) > 9.0) {
               double var25 = var6.getY();
               this.w = var25;
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label103: {
               double var26 = MINECRAFTCLIENT.player.getY();
               double var138 = this.w;
               if (var26 > var138) {
                  if (!this.config14.getValue()) {
                     MinecraftClient var184 = MINECRAFTCLIENT;
                     ClientPlayerEntity var185 = var184.player;
                     boolean var186 = var185.hasVehicle();
                     if (var186) {
                        return;
                     }
                     break label103;
                  }

                  if (this.config15.getValue()) {
                     Object var41 = this.config7.getValue();
                     PLAINSHIFTEnum var3 = PLAINSHIFTEnum.NO_LAG_BACK;
                     if (var41 != var3) {
                        this.execute53();
                        return;
                     }
                  }
               }

               MinecraftClient var43 = MINECRAFTCLIENT;
               ClientPlayerEntity var44 = var43.player;
               boolean var45 = var44.hasVehicle();
               if (var45) {
                  return;
               }
            }

            if (this.x) {
               this.x = false;
            } else {
               int var16;
               label91: {
                  label112: {
                     if (this.isFlag415()) {
                        if (!this.config1.getValue()) {
                           return;
                        }

                        MinecraftClient var55 = MINECRAFTCLIENT;
                        ClientPlayerEntity var56 = var55.player;
                        Box var57 = var56.getBoundingBox();
                        double var123 = 1.0E-4;
                        double var5 = 0.0;
                        double var8 = 1.0E-4;
                        Box var58 = var57.contract(var123, var5, var8);
                        Box var14 = var58;
                        Box var140 = var14;
                        double var141 = var140.minX;
                        Box var7 = var14;
                        double var164 = var7.minY;
                        Box var10 = var14;
                        double var166 = var10.minZ;
                        Box var11 = var14;
                        double var168 = var11.maxX;
                        Box var12 = var14;
                        double var170 = var12.minY;
                        Box var13 = var14;
                        double var172 = var13.maxZ;
                        Box var59 = new Box(var141, var164, var166, var168, var170, var172);
                        Box var15 = var59;
                        Box var60 = var15;
                        Stream var61 = BlockPos.stream(var60);
                        long var62 = var61.count();
                        long var143 = 1L;
                        long var209;
                        int var64 = (var209 = var62 - var143) == 0L ? 0 : (var209 < 0L ? -1 : 1);
                        if (var64 == 0) {
                           break label112;
                        }
                     } else {
                        MinecraftClient var187 = MINECRAFTCLIENT;
                        ClientPlayerEntity var188 = var187.player;
                        Box var189 = var188.getBoundingBox();
                        double var199 = 1.0E-4;
                        double var175 = 0.0;
                        double var177 = 1.0E-4;
                        Box var190 = var189.contract(var199, var175, var177);
                        Box var182 = var190;
                        Box var201 = var182;
                        double var202 = var201.minX;
                        Box var176 = var182;
                        double var204 = var176.minY;
                        Box var178 = var182;
                        double var205 = var178.minZ;
                        Box var179 = var182;
                        double var206 = var179.maxX;
                        Box var180 = var182;
                        double var207 = var180.minY;
                        Box var181 = var182;
                        double var208 = var181.maxZ;
                        Box var191 = new Box(var202, var204, var205, var206, var207, var208);
                        Box var183 = var191;
                        Box var192 = var183;
                        Stream var193 = BlockPos.stream(var192);
                        long var194 = var193.count();
                        long var203 = 1L;
                        long var210;
                        int var195 = (var210 = var194 - var203) == 0L ? 0 : (var210 < 0L ? -1 : 1);
                        if (var195 == 0) {
                           break label112;
                        }
                     }

                     if (Helper106.isFlag87()) {
                        return;
                     }

                     SelfFill var66 = this;
                     int var67 = var66.method77();
                     var16 = var67;
                     int var68 = var16;
                     short var125 = 999;
                     if (var68 == var125) {
                        return;
                     }
                     break label91;
                  }

                  SelfFill var196 = this;
                  int var197 = var196.method77();
                  var16 = var197;
                  int var198 = var16;
                  short var200 = 999;
                  if (var198 == var200) {
                     return;
                  }
               }

               ScreenHotbarEnum var157 = this.config8.getValue();
               Helper112 var69 = new Helper112(var1x -> {
                  boolean var15x;
                  if (!var1x.isEmpty()) {
                     Item var5x = var1x.getItem();
                     if (var5x instanceof BlockItem) {
                        Block var16x = ((BlockItem)var5x).getBlock();
                        if (this.method1212(var16x)) {
                           var15x = true;
                           return var15x;
                        }
                     }

                     var15x = false;
                  } else {
                     var15x = false;
                  }

                  return var15x;
               }, var157);
               Helper112 var17 = var69.getHelper1121968();
               if (!var17.isFlag84()) {
                  HachimiHelper2.setValue1848("SelfFill is out of blocks!");
                  this.execute53();
               } else {
                  ClientPlayerEntity var128 = MINECRAFTCLIENT.player;
                  Set<BlockPos> var18 = this.method1213(var128);
                  boolean var79 = var18.removeIf(var1x -> {
                     boolean var5x;
                     if (!this.method438(var1x)) {
                        var5x = true;
                     } else {
                        var5x = false;
                     }

                     return var5x;
                  });
                  if (!var18.isEmpty()) {
                     for (BlockPos var131 : var18) {
                        if (this.method603(var131)) {
                           return;
                        }
                     }

                     float[] var92 = new float[2];
                     float var160 = MINECRAFTCLIENT.player.getYaw();
                     var92[0] = var160;
                     var92[1] = 90.0F;
                     float[] var174 = var92;
                     if (this.z != null && this.config9.getValue()) {
                        var174 = Helper110.method1962(this.z.toCenterPos());
                     }

                     Set var132 = var18;
                     Iterable var133 = this.method1214(var132);
                     Helper112 var150 = var17;
                     int var162 = var16;
                     this.method1215(var133, var150, var162);
                     if (this.config9.getValue()) {
                        float var135 = var174[0];
                        float var153 = var174[1];
                        this.method682(var135, var153);
                     }

                     if (this.y && !this.config14.getValue()) {
                        this.y = false;
                        this.execute53();
                     }
                  }
               }
            }
         }
      }
   }

   private int method77() {
      BlockPos var5 = MINECRAFTCLIENT.player.getBlockPos();
      int var6 = -8;

      while (var6 < 8) {
         if (var6 != 0) {
            if (var6 == 1) {
               var6++;
               continue;
            }

            BlockPos var15 = var5;
            int var3 = var6;
            BlockPos var7 = var15.add(0, var3, 0);
            ClientWorld var18 = MINECRAFTCLIENT.world;
            BlockPos var25 = var7;
            BlockState var19 = var18.getBlockState(var25);
            ClientWorld var27 = MINECRAFTCLIENT.world;
            BlockPos var28 = var7;
            if (var19.getCollisionShape(var27, var28).isEmpty()) {
               return var6;
            }
         }

         var6++;
      }

      return 999;
   }

   private boolean method1212(Block var1) {
      boolean var4 = this.config2.getValue().contains(var1);
      Object var11 = this.config6.getValue();
      WHITELISTBLACKLISTEnum var14 = WHITELISTBLACKLISTEnum.WHITELIST;
      boolean var13;
      if (var11 == var14) {
         var13 = var4;
      } else if (!var4) {
         var13 = true;
      } else {
         var13 = false;
      }

      return var13;
   }

   private boolean method499(ItemStack var1) {
      if (var1 != null) {
         Item var4 = var1.getItem();
         return var4 instanceof BlockItem ? ((AbstractBlockAccessor)(Object)((BlockItem)var4).getBlock()).isCollidable() : false;
      } else {
         return false;
      }
   }

   private boolean isFlag764() {
      List var5 = this.config2.getValue();
      Block var2 = Blocks.COBWEB;
      boolean var10;
      if (var5.contains(var2)) {
         Object var9 = this.config6.getValue();
         WHITELISTBLACKLISTEnum var11 = WHITELISTBLACKLISTEnum.WHITELIST;
         if (var9 == var11) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   private Set<BlockPos> method1213(PlayerEntity var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      LinkedHashSet var8 = var2;
      Box var9 = var1.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4);
      int var10 = (int)Math.floor(var9.minX);
      int var11 = (int)Math.floor(var9.maxX);
      int var12 = (int)Math.floor(var9.minZ);
      int var13 = (int)Math.floor(var9.maxZ);
      int var14 = (int)Math.round(var1.getY());
      int var15 = var10;

      while (true) {
         int var51 = var15;
         int var59 = var11;
         if (var51 > var59) {
            return var8;
         }

         int var16 = var12;

         while (true) {
            int var53 = var16;
            int var60 = var13;
            if (var53 > var60) {
               var15++;
               break;
            }

            LinkedHashSet var54 = var8;
            int var62 = var15;
            int var5 = var14;
            int var63 = var16;
            BlockPos var61 = new BlockPos(var62, var5, var63);
            boolean var55 = var54.add(var61);
            var16++;
         }
      }
   }

   private boolean method438(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var5 = var2;
      ClientWorld var10 = MINECRAFTCLIENT.world;
      Class<PlayerEntity> var43 = PlayerEntity.class;
      Box var48 = var5;
      if (!var10.getEntitiesByClass(var43, var48, var0 -> {
         ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
         boolean var5x;
         if (var0 != var6 && var0.isAlive()) {
            var5x = true;
         } else {
            var5x = false;
         }

         return var5x;
      }).isEmpty()) {
         return false;
      }

      if (!MINECRAFTCLIENT.player.isOnGround()) {
         return false;
      }

      BlockState var7 = MINECRAFTCLIENT.world.getBlockState(var1);
      boolean var8 = var7.isReplaceable();
      if (this.config10.getValue()) {
         BlockState var28 = var7;
         ClientWorld var46 = MINECRAFTCLIENT.world;
         if (var28.getHardness(var46, var1) == 0.0F && !var7.isAir()) {
            var8 = true;
         }
      }

      if (var8) {
         if (!var7.getFluidState().isEmpty()) {
            return false;
         }

         boolean var40;
         if (Helper144.method2107(var1) != null) {
            var40 = true;
         } else {
            var40 = false;
         }

         return var40;
      } else {
         return false;
      }
   }

   private boolean method603(BlockPos var1) {
      if (!this.config10.getValue()) {
         return false;
      }

      Object var3 = null;
      this.z = (BlockPos)var3;
      ClientWorld var16 = MINECRAFTCLIENT.world;
      Object var42 = null;
      Box var4 = new Box(var1);
      Optional var20 = var16.getOtherEntities((Entity)var42, var4).stream().filter(var0 -> {
         boolean var5;
         if (var0 instanceof EndCrystalEntity && var0.isAlive()) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }).findFirst();
      Object var44 = null;
      Entity var7 = (Entity)var20.orElse(var44);
      if (var7 != null) {
         Entity var24 = var7;
         boolean var61 = this.config9.getValue();
         boolean var25 = Helper144.method1200(var24, 6.0, var61);
         BlockPos var48 = var7.getBlockPos();
         this.z = var48;
      }

      BlockState var8 = MINECRAFTCLIENT.world.getBlockState(var1);
      if (!var8.isReplaceable()) {
         BlockState var32 = var8;
         ClientWorld var51 = MINECRAFTCLIENT.world;
         if (var32.getHardness(var51, var1) == 0.0F) {
            SingleplayerManager var35 = Managers.singleplayerManager;
            Action var62 = Action.START_DESTROY_BLOCK;
            Direction var6 = Direction.UP;
            PlayerActionC2SPacket var53 = new PlayerActionC2SPacket(var62, var1, var6);
            var35.setValue612(var53);
            SingleplayerManager var36 = Managers.singleplayerManager;
            Action var63 = Action.STOP_DESTROY_BLOCK;
            Direction var66 = Direction.UP;
            PlayerActionC2SPacket var54 = new PlayerActionC2SPacket(var63, var1, var66);
            var36.setValue612(var54);
            this.z = var1;
            return true;
         }

         SelfFill var39 = this;
         BlockPos var40 = var39.z;
         if (var40 != null) {
            return true;
         }
      } else {
         SelfFill var67 = this;
         BlockPos var68 = var67.z;
         if (var68 != null) {
            return true;
         }
      }

      return false;
   }

   private Iterable<BlockPos> method1214(Collection<BlockPos> var1) {
      ArrayList<BlockPos> var4;
      label50: {
         ArrayList<BlockPos> var2 = new ArrayList<>(var1);
         var4 = var2;
         BlockPos var5;
         double var6;
         Iterator var9;
         if (this.config13.getValue()) {
            if (!this.config11.getValue()) {
               break label50;
            }

            Object var23 = null;
            var5 = (BlockPos)var23;
            double var24 = 999.0;
            var6 = var24;
            Collection var26 = var1;
            Iterator var27 = var26.iterator();
            var9 = var27;
         } else {
            Object var78 = null;
            var5 = (BlockPos)var78;
            double var79 = 999.0;
            var6 = var79;
            Collection var80 = var1;
            Iterator var81 = var80.iterator();
            var9 = var81;
         }

         while (var9.hasNext()) {
            BlockPos var10 = (BlockPos)var9.next();
            Vec3d var59 = MINECRAFTCLIENT.player.getPos();
            Vec3d var73 = var10.toCenterPos();
            double var11 = var59.squaredDistanceTo(var73);
            double var62 = var11;
            double var74 = var6;
            if (var62 < var74) {
               var5 = var10;
               var6 = var11;
            }
         }

         var4.clear();
         if (var5 != null) {
            ArrayList var32 = var4;
            BlockPos var68 = var5;
            boolean var33 = var32.add(var68);
         }
      }

      if (this.config12.getValue() && this.isFlag764()) {
         ArrayList var41 = new ArrayList();
         ArrayList var76 = var41;

         for (BlockPos var8 : var4) {
            ArrayList var49 = var76;
            BlockPos var70 = var8.up();
            boolean var50 = var49.add(var70);
         }

         ArrayList var51 = var4;
         ArrayList var71 = var76;
         boolean var52 = var51.addAll(var71);
      }

      return var4;
   }

    private void method1215(Iterable<BlockPos> iterable, Helper112 helper112, int n) {
        int n2;
        ItemStack itemStack = helper112.itemStack;
        boolean bl = this.method499(itemStack);
        boolean bl2 = true;
        block6: for (BlockPos blockPos : iterable) {
            int n3 = 1;
            while (n3 < 3) {
                int n4;
                BlockPos blockPos2;
                ClientWorld clientWorld = SelfFill.MINECRAFTCLIENT.world;
                BlockPos blockPos3 = blockPos;
                if (clientWorld.getBlockState(blockPos2 = blockPos3.up(n4 = n3++)).isReplaceable()) continue;
                bl2 = false;
                continue block6;
            }
        }
        if (!bl) {
            bl2 = true;
        }
        if (!bl2) {
            return;
        }
        int n5 = n2 = Managers.manager6.method77();
        helper112.setValue83(n5);
        try {
            Box box;
            ClientPlayerEntity clientPlayerEntity;
            Vec3d vec3d = SelfFill.MINECRAFTCLIENT.player.getPos();
            if (bl) {
                int n6;
                int n7;
                double[] dArray = this.config7.getValue().jumpOffsets;
                int n8 = dArray.length;
                int n9 = 0;
                while ((n7 = n9) < (n6 = n8)) {
                    Vec3d vec3d2;
                    double[] dArray2 = dArray;
                    int n10 = n9++;
                    double d = dArray2[n10];
                    double d2 = SelfFill.MINECRAFTCLIENT.player.getX();
                    double d3 = SelfFill.MINECRAFTCLIENT.player.getY();
                    double d4 = d;
                    double d5 = d3 + d4;
                    double d6 = SelfFill.MINECRAFTCLIENT.player.getZ();
                    double d7 = d2;
                    double d8 = d5;
                    double d9 = d6;
                    vec3d = vec3d2 = new Vec3d(d7, d8, d9);
                    SingleplayerManager singleplayerManager = Managers.singleplayerManager;
                    double d10 = d2;
                    double d11 = d5;
                    double d12 = d6;
                    float f = SelfFill.MINECRAFTCLIENT.player.getYaw();
                    PlayerMoveC2SPacket.Full full = new PlayerMoveC2SPacket.Full(d10, d11, d12, f, 90.0f, false);
                    singleplayerManager.setValue612(full);
                }
            }
            Box box2 = SelfFill.MINECRAFTCLIENT.player.getBoundingBox();
            double d = box2.getLengthX();
            double d13 = box2.getLengthY();
            double d14 = box2.getLengthZ();
            double d15 = -d / 2.0;
            double d16 = -d13;
            double d17 = d / 2.0;
            double d18 = d13;
            double d19 = d14 / 2.0;
            Box box3 = new Box(d15, 0.0, d16, d17, d18, d19);
            Vec3d vec3d3 = vec3d;
            Box box4 = box3.offset(vec3d3);
            ClientPlayerEntity clientPlayerEntity2 = SelfFill.MINECRAFTCLIENT.player;
            Box box5 = box4;
            clientPlayerEntity2.setBoundingBox(box5);
            try {
                for (BlockPos blockPos : iterable) {
                    Direction direction = Helper144.method2107(blockPos);
                    if (direction == null) continue;
                    BlockPos blockPos4 = blockPos;
                    Direction direction2 = direction;
                    Hand hand = Hand.MAIN_HAND;
                    boolean bl3 = this.config9.getValue();
                    Helper144.method2178(blockPos4, direction2, hand, false, bl3);
                }
                clientPlayerEntity = SelfFill.MINECRAFTCLIENT.player;
                box = box2;
            }
            catch (Throwable throwable) {
                ClientPlayerEntity clientPlayerEntity3 = SelfFill.MINECRAFTCLIENT.player;
                Box box6 = box2;
                clientPlayerEntity3.setBoundingBox(box6);
                throw throwable;
            }
            clientPlayerEntity.setBoundingBox(box);
            if (bl) {
                double d20 = n;
                this.setValue359(d20);
            }
            this.y = true;
            return;
        }
        finally {
            int n11 = n2;
            helper112.setValue199(n11);
        }
    }

   private void setValue359(double var1) {
      Object var14 = this.config7.getValue();
      PLAINSHIFTEnum var4 = PLAINSHIFTEnum.NO_LAG_BACK;
      if (var14 == var4) {
         ClientPlayerEntity var16 = MINECRAFTCLIENT.player;
         double var27 = MINECRAFTCLIENT.player.getX();
         double var37 = MINECRAFTCLIENT.player.getY() + 1.0;
         double var53 = MINECRAFTCLIENT.player.getZ();
         var16.setPosition(var27, var37, var53);
         MINECRAFTCLIENT.player.setOnGround(true);
      } else {
         Object var21 = this.config7.getValue();
         PLAINSHIFTEnum var30 = PLAINSHIFTEnum.SHIFT;
         if (var21 == var30) {
            SingleplayerManager var23 = Managers.singleplayerManager;
            double var45 = MINECRAFTCLIENT.player.getX();
            double var65 = MINECRAFTCLIENT.player.getY() + 1.15;
            double var79 = MINECRAFTCLIENT.player.getZ();
            float var89 = MINECRAFTCLIENT.player.getYaw();
            Full var32 = new Full(var45, var65, var79, var89, 90.0F, false);
            var23.setValue612(var32);
            SingleplayerManager var24 = Managers.singleplayerManager;
            double var49 = MINECRAFTCLIENT.player.getX();
            double var69 = MINECRAFTCLIENT.player.getY();
            double var83 = MINECRAFTCLIENT.player.getZ();
            float var92 = MINECRAFTCLIENT.player.getYaw();
            Full var33 = new Full(var49, var69, var83, var92, 90.0F, false);
            var24.setValue612(var33);
         } else {
            SingleplayerManager var22 = Managers.singleplayerManager;
            double var41 = MINECRAFTCLIENT.player.getX();
            double var59 = MINECRAFTCLIENT.player.getY() + var1;
            double var73 = MINECRAFTCLIENT.player.getZ();
            float var86 = MINECRAFTCLIENT.player.getYaw();
            Full var31 = new Full(var41, var59, var73, var86, 90.0F, false);
            var22.setValue612(var31);
         }
      }
   }
}
