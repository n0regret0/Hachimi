package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockCollisionSpliteratorGetCollisioEvent;
import net.hachimi.client.impl.event.LivingEntityClimbingHookEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper138;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Avoid extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;

   public Avoid() {
      super("Avoid", "Prevents player from entering harmful areas", COMBATMISCEnum.MOVEMENT);
      Boolean var69 = true;
      BooleanConfig var30 = new BooleanConfig("Void", "Prevents player from falling into the void", var69);
      Config var17 = this.register(var30);
      this.config1 = var17;
      Boolean var73 = false;
      BooleanConfig var31 = new BooleanConfig("Fire", "Prevents player from walking into fire", var73);
      Config var19 = this.register(var31);
      this.config2 = var19;
      Boolean var77 = false;
      BooleanConfig var32 = new BooleanConfig("BerryBush", "Prevents player from walking into sweet berry bushes", var77);
      Config var21 = this.register(var32);
      this.config6 = var21;
      Boolean var81 = false;
      BooleanConfig var33 = new BooleanConfig("Cactus", "Prevents player from walking into cacti", var81);
      Config var23 = this.register(var33);
      this.config7 = var23;
      Boolean var85 = false;
      BooleanConfig var34 = new BooleanConfig("Unloaded", "Prevents player from entering chunks that haven't been loaded", var85);
      Config var25 = this.register(var34);
      this.config8 = var25;
      Boolean var89 = false;
      BooleanConfig var35 = new BooleanConfig("Climb", "Prevents player from climbing up blocks", var89);
      Config var27 = this.register(var35);
      this.config9 = var27;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3 && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && this.config1.getValue() && !MINECRAFTCLIENT.player.isSpectator()) {
         double var20 = MINECRAFTCLIENT.player.getY();
         double var28 = MINECRAFTCLIENT.world.getBottomY();
         if (var20 < var28) {
            Managers.manager10.setValue360(0.0);
         }
      }
   }

   @EventListener
   public void onBlockCollisionSpliteratorGetCollisioEvent(BlockCollisionSpliteratorGetCollisioEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         label68: {
            BlockPos var7;
            label54: {
               label60: {
                  label52: {
                     label61: {
                        label50: {
                           var7 = var1.getBlockPos406();
                           if (this.config2.getValue()) {
                              Block var17 = var1.getBlock357();
                              Block var3 = Blocks.FIRE;
                              if (var17 == var3) {
                                 double var20 = MINECRAFTCLIENT.player.getY();
                                 double var55 = var7.getY() + 1.0;
                                 if (var20 < var55) {
                                    break label68;
                                 }

                                 Avoid var61 = this;
                                 Config var62 = var61.config7;
                                 Object var63 = var62.getValue();
                                 Boolean var64 = (Boolean)var63;
                                 boolean var65 = var64;
                                 if (!var65) {
                                    break label61;
                                 }
                                 break label50;
                              }
                           }

                           Avoid var23 = this;
                           Config var24 = var23.config7;
                           Object var25 = var24.getValue();
                           Boolean var26 = (Boolean)var25;
                           boolean var27 = var26;
                           if (!var27) {
                              break label61;
                           }
                        }

                        Block var29 = var1.getBlock357();
                        Block var49 = Blocks.CACTUS;
                        if (var29 == var49) {
                           break label68;
                        }

                        Avoid var30 = this;
                        Config var31 = var30.config6;
                        Object var32 = var31.getValue();
                        Boolean var33 = (Boolean)var32;
                        boolean var34 = var33;
                        if (!var34) {
                           break label60;
                        }
                        break label52;
                     }

                     Avoid var66 = this;
                     Config var67 = var66.config6;
                     Object var68 = var67.getValue();
                     Boolean var69 = (Boolean)var68;
                     boolean var70 = var69;
                     if (!var70) {
                        break label60;
                     }
                  }

                  Block var36 = var1.getBlock357();
                  Block var50 = Blocks.SWEET_BERRY_BUSH;
                  if (var36 == var50) {
                     break label68;
                  }

                  Avoid var37 = this;
                  Config var38 = var37.config8;
                  Object var39 = var38.getValue();
                  Boolean var40 = (Boolean)var39;
                  boolean var41 = var40;
                  if (!var41) {
                     return;
                  }
                  break label54;
               }

               Avoid var71 = this;
               Config var72 = var71.config8;
               Object var73 = var72.getValue();
               Boolean var74 = (Boolean)var73;
               boolean var75 = var74;
               if (!var75) {
                  return;
               }
            }

            double var44 = var7.getX();
            double var59 = var7.getZ();
            if (!Helper138.method897(var44, var59)) {
               BlockCollisionSpliteratorGetCollisioEvent var47 = var1;
               var47.cancel();
               BlockCollisionSpliteratorGetCollisioEvent var48 = var1;
               VoxelShape var51 = VoxelShapes.fullCube();
               var48.setValue432(var51);
            }

            return;
         }

         BlockCollisionSpliteratorGetCollisioEvent var76 = var1;
         var76.cancel();
         BlockCollisionSpliteratorGetCollisioEvent var77 = var1;
         VoxelShape var78 = VoxelShapes.fullCube();
         var77.setValue432(var78);
      }
   }

   @EventListener
   public void onLivingEntityClimbingHookEvent(LivingEntityClimbingHookEvent var1) {
      if (this.config9.getValue()) {
         var1.cancel();
      }
   }
}
