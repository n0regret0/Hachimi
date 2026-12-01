package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

public class AutoFrameDupe extends Toggle {
   Config<Float> config1;
   Config<Integer> config2;
   Config<Integer> config6;
   Config<Boolean> config7;
   private int intVal;

   public AutoFrameDupe() {
      super("AutoFrameDupe", "Automatically dupes using frames", COMBATMISCEnum.MISC);
      Float var54 = 1.0F;
      Float var68 = 5.0F;
      Float var76 = 7.0F;
      NumberConfig var27 = new NumberConfig<>("Range", "The maximum distance to interact with item frames", var54, var68, var76);
      Config var17 = this.register(var27);
      this.config1 = var17;
      Integer var58 = 1;
      Integer var71 = 5;
      Integer var78 = 10;
      NumberConfig var28 = new NumberConfig<>("Turns", "How many times to rotate the item in the frame", var58, var71, var78);
      Config var19 = this.register(var28);
      this.config2 = var19;
      Integer var62 = 1;
      Integer var74 = 5;
      Integer var80 = 10;
      NumberConfig var29 = new NumberConfig<>("Ticks", "Delay between interactions in ticks", var62, var74, var80);
      Config var21 = this.register(var29);
      this.config6 = var21;
      Boolean var66 = true;
      BooleanConfig var30 = new BooleanConfig("Switch", "Automatically switch to shulker boxes when needed", var66);
      Config var23 = this.register(var30);
      this.config7 = var23;
      this.intVal = 0;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.world != null && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            for (Entity var7 : MINECRAFTCLIENT.world.getEntities()) {
               if (var7 instanceof ItemFrameEntity var8) {
                  ClientPlayerEntity var32 = MINECRAFTCLIENT.player;
                  ItemFrameEntity var3 = var8;
                  float var33 = var32.distanceTo(var3);
                  float var81 = this.config1.getValue();
                  if (var33 <= var81) {
                     int var36 = this.intVal;
                     int var86 = this.config6.getValue();
                     if (var36 >= var86) {
                        boolean var74;
                        if (!var8.getHeldItemStack().isEmpty()) {
                           var74 = true;
                        } else {
                           var74 = false;
                        }

                        boolean var10 = var74;
                        boolean var76;
                        if (!MINECRAFTCLIENT.player.getMainHandStack().isEmpty()) {
                           var76 = true;
                        } else {
                           var76 = false;
                        }

                        boolean var11;
                        var11 = var76;
                        label76:
                        if (this.config7.getValue()) {
                           int var12;
                           if (var11) {
                              ItemStack var89 = MINECRAFTCLIENT.player.getMainHandStack();
                              if (this.method499(var89)) {
                                 break label76;
                              }

                              AutoFrameDupe var53 = this;
                              int var54 = var53.method76();
                              var12 = var54;
                              int var55 = var12;
                              byte var90 = -1;
                              if (var55 == var90) {
                                 break label76;
                              }
                           } else {
                              AutoFrameDupe var111 = this;
                              int var112 = var111.method76();
                              var12 = var112;
                              int var113 = var12;
                              byte var114 = -1;
                              if (var113 == var114) {
                                 break label76;
                              }
                           }

                           PlayerInventory var58 = MINECRAFTCLIENT.player.getInventory();
                           int var91 = var12;
                           var58.selectedSlot = var91;
                           var11 = true;
                        }

                        if (!var10 && var11) {
                           ClientPlayerInteractionManager var63 = MINECRAFTCLIENT.interactionManager;
                           ClientPlayerEntity var93 = MINECRAFTCLIENT.player;
                           ItemFrameEntity var4 = var8;
                           Hand var5 = Hand.MAIN_HAND;
                           ActionResult var64 = var63.interactEntity(var93, var4, var5);
                        }

                        if (var10) {
                           int var110 = 0;

                           while (true) {
                              int var67 = var110;
                              int var98 = this.config2.getValue();
                              if (var67 >= var98) {
                                 ClientPlayerInteractionManager var72 = MINECRAFTCLIENT.interactionManager;
                                 ClientPlayerEntity var102 = MINECRAFTCLIENT.player;
                                 ItemFrameEntity var107 = var8;
                                 var72.attackEntity(var102, var107);
                                 break;
                              }

                              ClientPlayerInteractionManager var69 = MINECRAFTCLIENT.interactionManager;
                              ClientPlayerEntity var100 = MINECRAFTCLIENT.player;
                              ItemFrameEntity var106 = var8;
                              Hand var109 = Hand.MAIN_HAND;
                              ActionResult var70 = var69.interactEntity(var100, var106, var109);
                              var110++;
                           }
                        }

                        this.intVal = 0;
                     } else {
                        int var105 = this.intVal + 1;
                        this.intVal = var105;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method499(ItemStack var1) {
      Item var4 = var1.getItem();
      Item var6 = var4;
      Item var3 = Items.SHULKER_BOX;
      if (var6 != var3) {
         Item var7 = var4;
         Item var24 = Items.WHITE_SHULKER_BOX;
         if (var7 != var24) {
            Item var8 = var4;
            Item var25 = Items.ORANGE_SHULKER_BOX;
            if (var8 != var25) {
               Item var9 = var4;
               Item var26 = Items.MAGENTA_SHULKER_BOX;
               if (var9 != var26) {
                  Item var10 = var4;
                  Item var27 = Items.LIGHT_BLUE_SHULKER_BOX;
                  if (var10 != var27) {
                     Item var11 = var4;
                     Item var28 = Items.YELLOW_SHULKER_BOX;
                     if (var11 != var28) {
                        Item var12 = var4;
                        Item var29 = Items.LIME_SHULKER_BOX;
                        if (var12 != var29) {
                           Item var13 = var4;
                           Item var30 = Items.PINK_SHULKER_BOX;
                           if (var13 != var30) {
                              Item var14 = var4;
                              Item var31 = Items.GRAY_SHULKER_BOX;
                              if (var14 != var31) {
                                 Item var15 = var4;
                                 Item var32 = Items.LIGHT_GRAY_SHULKER_BOX;
                                 if (var15 != var32) {
                                    Item var16 = var4;
                                    Item var33 = Items.CYAN_SHULKER_BOX;
                                    if (var16 != var33) {
                                       Item var17 = var4;
                                       Item var34 = Items.PURPLE_SHULKER_BOX;
                                       if (var17 != var34) {
                                          Item var18 = var4;
                                          Item var35 = Items.BLUE_SHULKER_BOX;
                                          if (var18 != var35) {
                                             Item var19 = var4;
                                             Item var36 = Items.BROWN_SHULKER_BOX;
                                             if (var19 != var36) {
                                                Item var20 = var4;
                                                Item var37 = Items.GREEN_SHULKER_BOX;
                                                if (var20 != var37) {
                                                   Item var21 = var4;
                                                   Item var38 = Items.RED_SHULKER_BOX;
                                                   if (var21 != var38) {
                                                      Item var22 = var4;
                                                      Item var39 = Items.BLACK_SHULKER_BOX;
                                                      boolean var23;
                                                      if (var22 == var39) {
                                                         var23 = true;
                                                      } else {
                                                         var23 = false;
                                                      }

                                                      return var23;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private int method76() {
      for (int var3 = 0; var3 < 9; var3++) {
         PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
         int var14 = var3;
         ItemStack var15 = var8.getStack(var14);
         if (this.method499(var15)) {
            return var3;
         }
      }

      return -1;
   }
}
