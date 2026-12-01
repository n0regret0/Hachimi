package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.FurnaceBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class StorageESP extends Toggle {
   private static StorageESP storageESPModule;
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Color> config7;
   Config<Boolean> config8;
   Config<Color> config9;
   Config<Boolean> config10;
   Config<Color> config11;
   Config<Boolean> config12;
   Config<Color> config13;
   Config<Boolean> config14;
   Config<Color> config15;

   public StorageESP() {
      super("StorageESP", "Highlights containers in the world", COMBATMISCEnum.RENDER);
      Float var127 = 10.0F;
      Float var168 = 50.0F;
      Float var185 = 200.0F;
      NumberConfig var52 = new NumberConfig<>("Range", "The ESP render range", var127, var168, var185);
      Config var27 = this.register(var52);
      this.config1 = var27;
      Boolean var131 = false;
      BooleanConfig var53 = new BooleanConfig("Fill", "Fills in the highlight", var131);
      Config var29 = this.register(var53);
      this.config2 = var29;
      Boolean var135 = true;
      BooleanConfig var54 = new BooleanConfig("Chests", "Render players through walls", var135);
      Config var31 = this.register(var54);
      this.config6 = var31;
      Color var138 = new Color(200, 200, 101);
      ColorConfig var55 = new ColorConfig("ChestsColor", "The render color for chests", var138, false, false, () -> this.config6.getValue());
      Config var33 = this.register(var55);
      this.config7 = var33;
      Boolean var142 = true;
      BooleanConfig var56 = new BooleanConfig("EnderChests", "Render players through walls", var142);
      Config var35 = this.register(var56);
      this.config8 = var35;
      Color var145 = new Color(155, 0, 200);
      ColorConfig var57 = new ColorConfig("EnderChestsColor", "The render color for ender chests", var145, false, false, () -> this.config8.getValue());
      Config var37 = this.register(var57);
      this.config9 = var37;
      Boolean var149 = true;
      BooleanConfig var58 = new BooleanConfig("Shulkers", "Render players through walls", var149);
      Config var39 = this.register(var58);
      this.config10 = var39;
      Color var152 = new Color(200, 0, 106);
      ColorConfig var59 = new ColorConfig("ShulkersColor", "The render color for shulkers", var152, false, false, () -> this.config10.getValue());
      Config var41 = this.register(var59);
      this.config11 = var41;
      Boolean var156 = false;
      BooleanConfig var60 = new BooleanConfig("Hoppers", "Render players through walls", var156);
      Config var43 = this.register(var60);
      this.config12 = var43;
      Color var159 = new Color(100, 100, 100);
      ColorConfig var61 = new ColorConfig("HoppersColor", "The render color for hoppers", var159, false, false, () -> this.config12.getValue());
      Config var45 = this.register(var61);
      this.config13 = var45;
      Boolean var163 = false;
      BooleanConfig var62 = new BooleanConfig("Furnaces", "Render players through walls", var163);
      Config var47 = this.register(var62);
      this.config14 = var47;
      Color var166 = new Color(100, 100, 100);
      ColorConfig var63 = new ColorConfig("FurnacesColor", "The render color for furnaces", var166, false, false, () -> this.config14.getValue());
      Config var49 = this.register(var63);
      this.config15 = var49;
      storageESPModule = this;
   }

   public static StorageESP getStorageESPModule1777() {
      return storageESPModule;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (var1.helper6 != null) {
            double var19 = ((NumberConfig)this.config1).getValueSq();
            LinesSidesEnum var228;
            if (this.config2.getValue()) {
               var228 = LinesSidesEnum.Both;
            } else {
               var228 = LinesSidesEnum.Lines;
            }

            LinesSidesEnum var21 = var228;

            for (BlockEntity var23 : Helper134.getList522()) {
               ClientPlayerEntity var71 = MINECRAFTCLIENT.player;
               Vec3d var230 = var23.getPos().toCenterPos();
               double var24 = var71.squaredDistanceTo(var230);
               double var74 = var24;
               double var4 = var19;
               if (!(var74 > var4)) {
                  BlockEntity var231 = var23;
                  Color var26 = this.method1755(var231);
                  if (var26 != null) {
                     double var240 = var24;
                     double var7 = var19;
                     double var242 = var240 / var7;
                     double var27 = MathHelper.clamp(1.0 - var242, 0.0, 1.0);
                     BlockPos var29 = var23.getPos();
                     if (var23 instanceof ChestBlockEntity) {
                        double var30 = var29.getX() + 0.06;
                        double var33 = var29.getY();
                        double var35 = var29.getZ() + 0.06;
                        double var37 = var29.getX() + 0.94;
                        double var39 = var29.getY() + 0.875;
                        double var41 = var29.getZ() + 0.94;
                        BlockState var43 = var23.getCachedState();
                        BlockState var126 = var43;
                        EnumProperty var232 = ChestBlock.CHEST_TYPE;
                        if (var126.contains(var232)) {
                           BlockState var128 = var43;
                           DirectionProperty var233 = ChestBlock.FACING;
                           Direction var44 = var128.get(var233);
                           BlockState var131 = var43;
                           EnumProperty<ChestType> var234 = ChestBlock.CHEST_TYPE;
                           ChestType var45 = var131.get(var234);
                           ChestType var134 = var45;
                           ChestType var235 = ChestType.RIGHT;
                           if (var134 == var235) {
                              Direction var416 = var44.rotateYCounterclockwise();
                              if (var416.getOffsetX() < 0) {
                                 double var157 = var30;
                                 double var275 = var416.getOffsetX();
                                 var30 = var157 + var275;
                              } else {
                                 double var139 = var37;
                                 double var258 = var416.getOffsetX();
                                 var37 = var139 + var258;
                              }

                              if (var416.getOffsetZ() < 0) {
                                 double var145 = var35;
                                 double var262 = var416.getOffsetZ();
                                 var35 = var145 + var262;
                              } else {
                                 double var153 = var41;
                                 double var271 = var416.getOffsetZ();
                                 var41 = var153 + var271;
                              }
                           } else {
                              ChestType var161 = var45;
                              ChestType var237 = ChestType.LEFT;
                              if (var161 == var237) {
                                 Direction var417 = var44.rotateYClockwise();
                                 if (var417.getOffsetX() < 0) {
                                    double var180 = var30;
                                    double var291 = var417.getOffsetX();
                                    var30 = var180 + var291;
                                 } else {
                                    double var166 = var37;
                                    double var279 = var417.getOffsetX();
                                    var37 = var166 + var279;
                                 }

                                 if (var417.getOffsetZ() < 0) {
                                    double var172 = var35;
                                    double var283 = var417.getOffsetZ();
                                    var35 = var172 + var283;
                                 } else {
                                    double var176 = var41;
                                    double var287 = var417.getOffsetZ();
                                    var41 = var176 + var287;
                                 }
                              }
                           }

                           int var265 = var26.getRed();
                           int var313 = var26.getGreen();
                           int var334 = var26.getBlue();
                           double var11 = var27;
                           int var350 = (int)(30.0 * var11);
                           Color var149 = new Color(var265, var313, var334, var350);
                           Color var46 = var149;
                           int var267 = var26.getRed();
                           int var315 = var26.getGreen();
                           int var336 = var26.getBlue();
                           double var382 = var27;
                           int var355 = (int)(72.0 * var382);
                           Color var150 = new Color(var267, var315, var336, var355);
                           Color var47 = var150;
                           Helper6 var152 = var1.helper6;
                           double var316 = var30;
                           double var356 = var33;
                           double var384 = var35;
                           double var13 = var37;
                           double var15 = var39;
                           double var17 = var41;
                           Box var236 = new Box(var316, var356, var384, var13, var15, var17);
                           Color var268 = var46;
                           Color var318 = var47;
                           LinesSidesEnum var337 = var21;
                           var152.method119(var236, var268, var318, var337, 0);
                        }
                     } else if (var23 instanceof EnderChestBlockEntity) {
                        double var403 = var29.getX() + 0.06;
                        double var405 = var29.getY();
                        double var407 = var29.getZ() + 0.06;
                        double var409 = var29.getX() + 0.94;
                        double var411 = var29.getY() + 0.875;
                        double var413 = var29.getZ() + 0.94;
                        int var309 = var26.getRed();
                        int var325 = var26.getGreen();
                        int var344 = var26.getBlue();
                        double var390 = var27;
                        int var373 = (int)(30.0 * var390);
                        Color var224 = new Color(var309, var325, var344, var373);
                        Color var415 = var224;
                        int var311 = var26.getRed();
                        int var327 = var26.getGreen();
                        int var346 = var26.getBlue();
                        double var392 = var27;
                        int var378 = (int)(72.0 * var392);
                        Color var225 = new Color(var311, var327, var346, var378);
                        Color var418 = var225;
                        Helper6 var227 = var1.helper6;
                        double var328 = var403;
                        double var379 = var405;
                        double var394 = var407;
                        double var396 = var409;
                        double var398 = var411;
                        double var400 = var413;
                        Box var239 = new Box(var328, var379, var394, var396, var398, var400);
                        Color var312 = var415;
                        Color var330 = var418;
                        LinesSidesEnum var347 = var21;
                        var227.method119(var239, var312, var330, var347, 0);
                     } else {
                        int var294 = var26.getRed();
                        int var320 = var26.getGreen();
                        int var339 = var26.getBlue();
                        double var386 = var27;
                        int var363 = (int)(30.0 * var386);
                        Color var186 = new Color(var294, var320, var339, var363);
                        Color var402 = var186;
                        int var296 = var26.getRed();
                        int var322 = var26.getGreen();
                        int var341 = var26.getBlue();
                        double var388 = var27;
                        int var368 = (int)(72.0 * var388);
                        Color var187 = new Color(var296, var322, var341, var368);
                        Color var32 = var187;
                        Helper6 var189 = var1.helper6;
                        BlockPos var238 = var29;
                        Color var297 = var402;
                        Color var323 = var32;
                        LinesSidesEnum var342 = var21;
                        var189.method118(var238, var297, var323, var342);
                     }
                  }
               }
            }
         }
      }
   }

   public Color method1755(BlockEntity var1) {
      if (var1 instanceof ChestBlockEntity) {
         Color var53;
         if (this.config6.getValue()) {
            var53 = this.config7.getValue();
         } else {
            var53 = null;
         }

         return var53;
      } else if (var1 instanceof EnderChestBlockEntity) {
         Color var14;
         if (this.config8.getValue()) {
            var14 = this.config9.getValue();
         } else {
            var14 = null;
         }

         return var14;
      } else if (var1 instanceof ShulkerBoxBlockEntity) {
         Color var25;
         if (this.config10.getValue()) {
            var25 = this.config11.getValue();
         } else {
            var25 = null;
         }

         return var25;
      } else if (var1 instanceof HopperBlockEntity) {
         Color var47;
         if (this.config12.getValue()) {
            var47 = this.config13.getValue();
         } else {
            var47 = null;
         }

         return var47;
      } else if (var1 instanceof FurnaceBlockEntity) {
         Color var57;
         if (this.config14.getValue()) {
            var57 = this.config15.getValue();
         } else {
            var57 = null;
         }

         return var57;
      } else {
         return null;
      }
   }
}
