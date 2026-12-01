package net.hachimi.client.impl.module;

import java.util.concurrent.ThreadLocalRandom;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AIMATSMARTEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.model.Data24;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoEc extends Toggle {
   private static AutoEc autoEcModule;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<AIMATSMARTEnum> config6;
   Config<Double> config7;
   private boolean flag;
   private boolean flag8;
   private boolean flag9;
   private BlockPos blockPos;
   private BlockPos blockPos10;
   private int intVal;
   private BlockPos blockPos11;
   private BlockPos blockPos12;
   private boolean flag13;

   public AutoEc() {
      super("AutoEc", "Places and opens an ender chest", COMBATMISCEnum.PLAYER);
      Boolean var54 = true;
      BooleanConfig var27 = new BooleanConfig("AutoDisable", "Disables after the opened ender chest screen is closed", var54);
      Config var18 = this.register(var27);
      this.config1 = var18;
      Boolean var58 = true;
      BooleanConfig var28 = new BooleanConfig("InventorySwap", "Allows using ender chests from the main inventory", var58);
      Config var20 = this.register(var28);
      this.config2 = var20;
      AIMATSMARTEnum var61 = AIMATSMARTEnum.SMART;
      AIMATSMARTEnum[] var69 = AIMATSMARTEnum.values();
      EnumConfig var29 = new EnumConfig<>("PlacementMode", "How the ender chest placement position is selected", var61, var69);
      Config var22 = this.register(var29);
      this.config6 = var22;
      Double var66 = 1.0;
      Double var73 = 4.5;
      Double var74 = 6.0;
      NumberConfig var30 = new NumberConfig<>("PlaceRange", "Maximum distance used for nearby fallback placement", var66, var73, var74);
      Config var24 = this.register(var30);
      this.config7 = var24;
      autoEcModule = this;
   }

   public static AutoEc getAutoEcModule1476() {
      return autoEcModule;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config6.getValue());
   }

   @Override
   public void execute54() {
      this.execute59();
   }

   @Override
   public void onDisable() {
      this.execute59();
   }

   private void execute59() {
      this.flag = false;
      this.flag8 = false;
      this.flag9 = false;
      Object var11 = null;
      this.blockPos = (BlockPos)var11;
      Object var12 = null;
      this.blockPos10 = (BlockPos)var12;
      this.intVal = 0;
      this.execute60();
   }

   private void execute60() {
      Object var2 = null;
      this.blockPos12 = (BlockPos)var2;
      this.flag13 = false;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            if (this.isFlag87()) {
               if (!this.flag) {
                  this.execute61();
                  this.flag = true;
               }
            } else if (this.flag) {
               this.flag = false;
               this.flag8 = false;
               Object var47 = null;
               this.blockPos10 = (BlockPos)var47;
               this.execute60();
               if (this.config1.getValue()) {
                  if (!this.flag9) {
                     this.execute53();
                  }

                  this.flag9 = false;
               }
            } else if (this.blockPos10 != null) {
               this.execute62();
            } else {
               label47: {
                  if (this.flag8) {
                     if (this.blockPos != null) {
                        BlockPos var50 = this.blockPos;
                        boolean var35 = this.method1479(var50, false, false);
                        return;
                     }

                     AutoEc var36 = this;
                     boolean var37 = var36.flag8;
                     if (!var37) {
                        break label47;
                     }
                  } else {
                     AutoEc var51 = this;
                     boolean var52 = var51.flag8;
                     if (!var52) {
                        break label47;
                     }
                  }

                  this.execute59();
                  return;
               }

               boolean var40 = this.method753(false);
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (this.blockPos12 != null) {
         if (var1.getPacket417() instanceof PlaySoundS2CPacket var6) {
            Identifier var19 = var6.getSound().value().getId();
            Identifier var27 = SoundEvents.BLOCK_ENDER_CHEST_OPEN.getId();
            if (var19.equals(var27)) {
               double var22 = var6.getX();
               double var31 = var6.getY();
               double var33 = var6.getZ();
               BlockPos var24 = BlockPos.ofFloored(var22, var31, var33);
               BlockPos var29 = this.blockPos12;
               if (var24.equals(var29)) {
                  this.flag13 = true;
               }
            }
         }
      }
   }

   private boolean isFlag87() {
      return MINECRAFTCLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler;
   }

   private void execute61() {
      if (!this.flag13 && this.blockPos12 != null) {
         if (MINECRAFTCLIENT.world != null) {
            ClientWorld var19 = MINECRAFTCLIENT.world;
            double var25 = this.blockPos12.getX() + 0.5;
            double var33 = this.blockPos12.getY() + 0.5;
            double var40 = this.blockPos12.getZ() + 0.5;
            SoundEvent var42 = SoundEvents.BLOCK_ENDER_CHEST_OPEN;
            SoundCategory var9 = SoundCategory.BLOCKS;
            float var47 = MINECRAFTCLIENT.world.random.nextFloat() * 0.1F + 0.9F;
            var19.playSound(var25, var33, var40, var42, var9, 0.5F, var47, false);
            this.flag13 = true;
         }
      }
   }

   private boolean method753(boolean var1) {
      BlockPos var6 = this.getBlockPos406();
      if (var6 != null) {
         BlockPos var58 = var6;
         this.blockPos = var58;
         this.flag8 = true;
         BlockPos var60 = var6;
         return this.method1479(var60, false, var1);
      }

      Data24 var7 = this.getData241481();
      if (var7 == null) {
         HachimiHelper2.setValue55("§cNo valid place for an ender chest.");
         if (this.config1.getValue()) {
            this.execute53();
         }

         return var1;
      } else if (!this.isFlag415()) {
         String var49;
         if (this.config2.getValue()) {
            var49 = "§cNo ender chest found.";
         } else {
            var49 = "§cNo ender chest found in hotbar.";
         }

         HachimiHelper2.setValue55(var49);
         if (this.config1.getValue()) {
            this.execute53();
         }

         return false;
      } else {
         Data24 var52 = var7;
         if (!this.method1477(var52)) {
            return false;
         }

         BlockPos var54 = var7.blockPos();
         this.blockPos = var54;
         this.flag8 = true;
         BlockPos var57 = var7.blockPos();
         this.method1478(var57, var1);
         return true;
      }
   }

   private boolean method1477(Data24 var1) {
      BlockPos var21 = var1.blockPos();
      Direction var28 = var1.direction();
      if (!this.method1485(var21, var28)) {
         return false;
      }

      ScreenHotbarEnum var20;
      if (this.config2.getValue()) {
         var20 = ScreenHotbarEnum.Screen;
      } else {
         var20 = ScreenHotbarEnum.Hotbar;
      }

      ScreenHotbarEnum var8 = var20;
      BlockPos var30 = var1.blockPos();
      ScreenHotbarEnum var7 = var8;
      Helper126 var17 = new Helper126(var30, AutoEc::method499, false, var7);
      Helper126 var18 = var17;
      double var26 = this.config7.getValue();
      return var18.method2071(var26, true, false, 0.0);
   }

   private static boolean method499(ItemStack var0) {
      Item var3 = var0.getItem();
      boolean var12;
      if (var3 instanceof BlockItem) {
         if (((BlockItem)var3).getBlock() instanceof EnderChestBlock) {
            var12 = true;
         } else {
            var12 = false;
         }
      } else {
         var12 = false;
      }

      return var12;
   }

   private boolean isFlag415() {
      for (int var3 = 0; var3 < 9; var3++) {
         PlayerInventory var7 = MINECRAFTCLIENT.player.getInventory();
         int var26 = var3;
         if (method499(var7.getStack(var26))) {
            return true;
         }
      }

      if (!this.config2.getValue()) {
         return false;
      }

      for (int var29 = 9; var29 < 36; var29++) {
         PlayerInventory var21 = MINECRAFTCLIENT.player.getInventory();
         int var28 = var29;
         if (method499(var21.getStack(var28))) {
            return true;
         }
      }

      return false;
   }

   private void method1478(BlockPos var1, boolean var2) {
      this.blockPos10 = var1;
      this.flag9 = var2;
      this.intVal = 0;
   }

   private void execute62() {
      if (this.blockPos10 != null) {
         if (MINECRAFTCLIENT.currentScreen != null) {
            Object var27 = null;
            this.blockPos10 = (BlockPos)var27;
         } else {
            BlockPos var19 = this.blockPos10;
            if (this.method438(var19)) {
               BlockPos var4 = this.blockPos10;
               Object var24 = null;
               this.blockPos10 = (BlockPos)var24;
               this.intVal = 0;
               BlockPos var26 = var4;
               boolean var30 = this.flag9;
               boolean var17 = this.method1479(var26, false, var30);
            } else {
               int var21 = this.intVal + 1;
               this.intVal = var21;
               if (var21 > 8) {
                  Object var23 = null;
                  this.blockPos10 = (BlockPos)var23;
               }
            }
         }
      }
   }

   private boolean method1479(BlockPos var1, boolean var2, boolean var3) {
      BlockHitResult var8;
      if (var2) {
         if (!this.method438(var1)) {
            return false;
         }

         AutoEc var13 = this;
         BlockPos var40 = var1;
         BlockHitResult var14 = var13.method1480(var40);
         var8 = var14;
         BlockHitResult var15 = var8;
         if (var15 == null) {
            return false;
         }
      } else {
         AutoEc var55 = this;
         BlockPos var58 = var1;
         BlockHitResult var56 = var55.method1480(var58);
         var8 = var56;
         BlockHitResult var57 = var8;
         if (var57 == null) {
            return false;
         }
      }

      float[] var9 = Helper110.method1962(var8.getPos());
      float var20 = var9[0];
      float var43 = var9[1];
      Helper110.method755(var20, var43);
      ClientPlayerInteractionManager var22 = MINECRAFTCLIENT.interactionManager;
      ClientPlayerEntity var45 = MINECRAFTCLIENT.player;
      Hand var54 = Hand.MAIN_HAND;
      BlockHitResult var7 = var8;
      ActionResult var10 = var22.interactBlock(var45, var54, var7);
      Helper110.execute52();
      if (var10.shouldSwingHand()) {
         ClientPlayerEntity var27 = MINECRAFTCLIENT.player;
         Hand var46 = Hand.MAIN_HAND;
         var27.swingHand(var46);
      }

      if (var10.isAccepted()) {
         BlockPos var48 = var1.toImmutable();
         this.blockPos11 = var48;
         this.flag9 = var3;
         BlockPos var51 = this.blockPos12;
         if (!var1.equals(var51)) {
            this.execute60();
            BlockPos var53 = var1.toImmutable();
            this.blockPos12 = var53;
         }
      }

      return var10.isAccepted();
   }

   private BlockPos getBlockPos406() {
      BlockPos var5 = MINECRAFTCLIENT.player.getBlockPos();
      byte var6 = 4;
      BlockPos var7 = null;
      double var8 = 1.7976931348623157E308;

      for (int var10 = -4; var10 <= 4; var10++) {
         for (int var11 = -4; var11 <= 4; var11++) {
            for (int var12 = -4; var12 <= 4; var12++) {
               BlockPos var29 = var5;
               int var45 = var10;
               int var3 = var11;
               int var4 = var12;
               BlockPos var13 = var29.add(var45, var3, var4);
               BlockPos var46 = var13;
               if (this.method438(var46)) {
                  ClientPlayerEntity var34 = MINECRAFTCLIENT.player;
                  Vec3d var48 = Vec3d.ofCenter(var13);
                  double var14 = var34.squaredDistanceTo(var48);
                  double var37 = var14;
                  double var49 = var8;
                  if (var37 < var49) {
                     var8 = var14;
                     var7 = var13;
                  }
               }
            }
         }
      }

      return var7;
   }

   private boolean method438(BlockPos var1) {
      Block var13 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
      Block var36 = Blocks.ENDER_CHEST;
      if (var13 == var36) {
         if (!this.method603(var1)) {
            return false;
         }

         Direction var8 = this.method931(var1);
         if (var8 == null) {
            return false;
         }

         double var25 = this.config7.getValue();
         double var42 = MINECRAFTCLIENT.player.getBlockInteractionRange();
         double var9 = Math.min(var25, var42);
         Vec3d var31 = MINECRAFTCLIENT.player.getEyePos();
         Direction var5 = var8;
         Vec3d var40 = this.method1022(var1, var5);
         double var32 = var31.squaredDistanceTo(var40);
         double var45 = var9;
         double var6 = var9;
         double var47 = var45 * var6;
         boolean var35;
         if (var32 <= var47) {
            var35 = true;
         } else {
            var35 = false;
         }

         return var35;
      } else {
         return false;
      }
   }

   private boolean method603(BlockPos var1) {
      BlockPos var5 = var1.up();
      if (!World.isValid(var5)) {
         return false;
      }

      ClientWorld var11 = MINECRAFTCLIENT.world;
      BlockPos var3 = var5;
      BlockState var13 = var11.getBlockState(var3);
      ClientWorld var18 = MINECRAFTCLIENT.world;
      BlockPos var4 = var5;
      boolean var16;
      if (!var13.isSolidBlock(var18, var4)) {
         var16 = true;
      } else {
         var16 = false;
      }

      return var16;
   }

   private BlockHitResult method1480(BlockPos var1) {
      Direction var9 = this.method931(var1);
      if (var9 == null) {
         return null;
      }

      Direction var6 = var9;
      Vec3d var14 = this.method1022(var1, var6);
      Direction var15 = var9;
      Box var7 = new Box(var1);
      Vec3d var20 = MINECRAFTCLIENT.player.getEyePos();
      boolean var17 = var7.contains(var20);
      return new BlockHitResult(var14, var15, var1, var17);
   }

   private Direction method931(BlockPos var1) {
      Vec3d var6 = MINECRAFTCLIENT.player.getEyePos();
      Direction var7 = null;
      double var8 = 1.7976931348623157E308;
      Direction[] var10 = Direction.values();
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         int var25 = var12;
         int var3 = var11;
         if (var25 >= var3) {
            return var7;
         }

         Direction[] var27 = var10;
         int var41 = var12;
         Direction var13 = var27[var41];
         Direction var4 = var13;
         Vec3d var5 = var6;
         if (this.method963(var1, var4, var5)) {
            Direction var45 = var13;
            Vec3d var32 = this.method1022(var1, var45);
            Vec3d var44 = var6;
            double var14 = var32.squaredDistanceTo(var44);
            double var35 = var14;
            double var46 = var8;
            if (var35 < var46) {
               var8 = var14;
               var7 = var13;
            }
         }

         var12++;
      }
   }

   private boolean method963(BlockPos var1, Direction var2, Vec3d var3) {
      ClientWorld var12 = MINECRAFTCLIENT.world;
      Vec3d var26 = this.method1022(var1, var2);
      ShapeType var27 = ShapeType.OUTLINE;
      FluidHandling var28 = FluidHandling.NONE;
      ClientPlayerEntity var29 = MINECRAFTCLIENT.player;
      RaycastContext var5 = new RaycastContext(var3, var26, var27, var28, var29);
      BlockHitResult var11 = var12.raycast(var5);
      if (var11 != null) {
         Type var16 = var11.getType();
         Type var23 = Type.BLOCK;
         if (var16 == var23 && var11.getBlockPos().equals(var1)) {
            boolean var22;
            if (var11.getSide() == var2) {
               var22 = true;
            } else {
               var22 = false;
            }

            return var22;
         }
      }

      return false;
   }

   private Vec3d method1022(BlockPos var1, Direction var2) {
      Vec3d var11 = Vec3d.ofCenter(var1);
      double var16 = var2.getOffsetX() * 0.5;
      double var22 = var2.getOffsetY() * 0.5;
      double var28 = var2.getOffsetZ() * 0.5;
      return var11.add(var16, var22, var28);
   }

   private Data24 getData241481() {
      Object var5 = this.config6.getValue();
      AIMATSMARTEnum var2 = AIMATSMARTEnum.RANDOM;
      if (var5 == var2) {
         return this.method1483(true);
      }

      Data24 var3 = this.getData241482();
      Object var12 = this.config6.getValue();
      AIMATSMARTEnum var18 = AIMATSMARTEnum.AIM_AT;
      if (var12 == var18) {
         return var3;
      }

      Data24 var15;
      if (var3 != null) {
         var15 = var3;
      } else {
         var15 = this.method1483(false);
      }

      return var15;
   }

   private Data24 getData241482() {
      if (MINECRAFTCLIENT.crosshairTarget instanceof BlockHitResult var7) {
         Type var17 = var7.getType();
         Type var2 = Type.BLOCK;
         if (var17 != var2) {
            return null;
         }

         BlockPos var42 = var7.getBlockPos();
         ClientWorld var21 = MINECRAFTCLIENT.world;
         BlockPos var36 = var42;
         BlockPos var34;
         if (var21.getBlockState(var36).isReplaceable()) {
            var34 = var42;
         } else {
            BlockPos var24 = var42;
            Direction var38 = var7.getSide();
            var34 = var24.offset(var38);
         }

         BlockPos var9 = var34;
         Direction var10 = var7.getSide().getOpposite();
         if (!World.isValid(var9)) {
            return null;
         }

         BlockPos var39 = var9;
         Direction var3 = var10;
         Data24 var33;
         if (this.method1485(var39, var3)) {
            BlockPos var41 = var9.toImmutable();
            Direction var4 = var10;
            var33 = new Data24(var41, var4, 0.0);
         } else {
            var33 = null;
         }

         return var33;
      } else {
         return null;
      }
   }

   private Data24 method1483(boolean var1) {
      double var36 = this.config7.getValue();
      double var148 = MINECRAFTCLIENT.player.getBlockInteractionRange();
      double var10 = Math.min(var36, var148);
      if (var10 <= 0.0) {
         return null;
      }

      Vec3d var12 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var13;
      if (MINECRAFTCLIENT.crosshairTarget instanceof BlockHitResult var14) {
         Type var54 = var14.getType();
         Type var3 = Type.BLOCK;
         if (var54 == var3) {
            var13 = var14.getPos();
         } else {
            Vec3d var125 = var12;
            MinecraftClient var143 = MINECRAFTCLIENT;
            ClientPlayerEntity var144 = var143.player;
            float var183 = 1.0F;
            Vec3d var145 = var144.getRotationVec(var183);
            double var184 = 1.5;
            double var198 = var10;
            double var8 = 0.75;
            double var200 = var198 * var8;
            double var186 = Math.max(var184, var200);
            Vec3d var146 = var145.multiply(var186);
            Vec3d var126 = var125.add(var146);
            var13 = var126;
         }
      } else {
         Vec3d var208 = var12;
         MinecraftClient var210 = MINECRAFTCLIENT;
         ClientPlayerEntity var211 = var210.player;
         float var214 = 1.0F;
         Vec3d var212 = var211.getRotationVec(var214);
         double var215 = 1.5;
         double var217 = var10;
         double var205 = 0.75;
         double var218 = var217 * var205;
         double var216 = Math.max(var215, var218);
         Vec3d var213 = var212.multiply(var216);
         Vec3d var209 = var208.add(var213);
         var13 = var209;
      }

      int var133 = (int)Math.ceil(var10);
      int var202 = Math.max(1, var133);
      double var59 = var10;
      double var152 = var10;
      double var203 = var59 * var152;
      BlockPos var16 = BlockPos.ofFloored(MINECRAFTCLIENT.player.getPos());
      Vec3d var17 = MINECRAFTCLIENT.player.getBoundingBox().getCenter();
      Data24 var18 = null;
      int var19 = 2147483647;
      int var20 = 0;
      int var21 = -var202;

      while (true) {
         int var76 = var21;
         int var134 = var202;
         if (var76 > var134) {
            return var18;
         }

         int var22 = -var202;

         while (true) {
            int var79 = var22;
            int var135 = var202;
            if (var79 > var135) {
               var21++;
               break;
            }

            int var23 = -var202;

            while (true) {
               int var82 = var23;
               int var136 = var202;
               if (var82 > var136) {
                  var22++;
                  break;
               }

               BlockPos var83 = var16;
               int var137 = var21;
               int var154 = var22;
               int var5 = var23;
               BlockPos var24 = var83.add(var137, var154, var5);
               Vec3d var25 = Vec3d.ofCenter(var24);
               Vec3d var87 = var12;
               Vec3d var138 = var25;
               double var26 = var87.squaredDistanceTo(var138);
               double var90 = var26;
               double var155 = var203;
               if (!(var90 > var155)) {
                  BlockPos var139 = var24;
                  Data24 var28 = this.method1484(var139, 0.0);
                  if (var28 != null) {
                     int var29 = (int)Math.floor(var26);
                     double var127;
                     if (var1) {
                        var127 = 0.0;
                     } else {
                        Vec3d var102 = var25;
                        Vec3d var140 = var13;
                        double var105 = var102.squaredDistanceTo(var140) * 18.0;
                        Vec3d var161 = var25;
                        Vec3d var188 = var17;
                        double var164 = var161.squaredDistanceTo(var188) * 8.0;
                        double var107 = var105 + var164;
                        double var167 = var25.y;
                        double var192 = var13.y;
                        double var173 = Math.abs(var167 - var192) * 24.0;
                        var127 = var107 + var173;
                     }

                     double var30 = var127;
                     BlockPos var176 = var28.blockPos();
                     Direction var190 = var28.direction();
                     double var196 = var30;
                     Data24 var109 = new Data24(var176, var190, var196);
                     Data24 var32 = var109;
                     if (var1) {
                        ThreadLocalRandom var121 = ThreadLocalRandom.current();
                        int var142 = ++var20;
                        if (var121.nextInt(var142) == 0) {
                           var18 = var32;
                        }
                     } else {
                        label59: {
                           if (var18 != null) {
                              double var112 = var30;
                              double var178 = var18.doubleVal();
                              if (!(var112 < var178)) {
                                 double var115 = var30;
                                 double var181 = var18.doubleVal();
                                 if (var115 == var181) {
                                    int var118 = var29;
                                    int var141 = var19;
                                    if (var118 < var141) {
                                       Data24 var206 = var32;
                                       var18 = var206;
                                       int var207 = var29;
                                       var19 = var207;
                                    }
                                 }
                                 break label59;
                              }
                           }

                           Data24 var119 = var32;
                           var18 = var119;
                           int var120 = var29;
                           var19 = var120;
                        }
                     }
                  }
               }

               var23++;
            }
         }
      }
   }

   private Data24 method1484(BlockPos var1, double var2) {
      Direction var6 = Direction.DOWN;
      if (this.method1485(var1, var6)) {
         BlockPos var36 = var1.toImmutable();
         Direction var37 = Direction.DOWN;
         return new Data24(var36, var37, var2);
      }

      Direction[] var10 = Direction.values();
      int var11 = var10.length;
      int var12 = 0;

      while (true) {
         int var19 = var12;
         int var28 = var11;
         if (var19 >= var28) {
            return null;
         }

         Direction[] var20 = var10;
         int var29 = var12;
         Direction var13 = var20[var29];
         Direction var22 = var13;
         Direction var30 = Direction.DOWN;
         if (var22 != var30) {
            Direction var32 = var13;
            if (this.method1485(var1, var32)) {
               BlockPos var34 = var1.toImmutable();
               Direction var7 = var13;
               return new Data24(var34, var7, var2);
            }

            var12++;
         } else {
            var12++;
         }
      }
   }

   private boolean method1485(BlockPos var1, Direction var2) {
      if (var1 == null || MINECRAFTCLIENT.world == null || MINECRAFTCLIENT.player == null) {
         return false;
      }

      if (!World.isValid(var1)) {
         return false;
      }

      if (!MINECRAFTCLIENT.world.getBlockState(var1).isReplaceable()) {
         return false;
      }

      double var28 = this.config7.getValue();
      double var74 = MINECRAFTCLIENT.player.getBlockInteractionRange();
      double var9 = Math.min(var28, var74);
      Vec3d var34 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var66 = Vec3d.ofCenter(var1);
      double var35 = var34.squaredDistanceTo(var66);
      double var76 = var9;
      double var7 = var9;
      double var78 = var76 * var7;
      if (var35 > var78) {
         return false;
      }

      BlockState var11 = Blocks.ENDER_CHEST.getDefaultState();
      ClientWorld var42 = MINECRAFTCLIENT.world;
      BlockState var67 = var11;
      ShapeContext var6 = ShapeContext.absent();
      if (!var42.canPlace(var67, var1, var6)) {
         return false;
      }

      if (!this.method603(var1)) {
         return false;
      }

      BlockPos var12 = var1.offset(var2);
      ClientWorld var50 = MINECRAFTCLIENT.world;
      BlockPos var70 = var12;
      BlockState var13 = var50.getBlockState(var70);
      if (!var13.isAir() && !var13.isReplaceable() && var13.getFluidState().isEmpty()) {
         double var71 = var9;
         if (Helper144.method2182(var1, var71) != null) {
            return true;
         }
      }

      return false;
   }

   public BlockPos method1538() {
      return this.blockPos11;
   }
}
