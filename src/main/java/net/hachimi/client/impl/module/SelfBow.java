package net.hachimi.client.impl.module;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TippedArrowItem;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class SelfBow extends Rotation {
   private static SelfBow selfBowModule;
   private int intVal1;
   private final Set<StatusEffectInstance> set;

   public SelfBow() {
      super("SelfBow", "Shoots player with beneficial tipped arrows", COMBATMISCEnum.COMBAT, 755);
      HashSet var9 = new HashSet();
      this.set = var9;
      selfBowModule = this;
   }

   public static SelfBow getSelfBowModule1210() {
      return selfBowModule;
   }

   @Override
   public void onDisable() {
      MINECRAFTCLIENT.options.useKey.setPressed(false);
      this.set.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      int var8 = -1;
      StatusEffectInstance var9 = null;
      int var10 = 0;

      byte var169;
      byte var170;
      while (true) {
         if (var10 >= 36) {
            byte var174 = -1;
            var169 = var174;
            byte var175 = 0;
            var170 = var175;
            break;
         }

         PlayerInventory var21 = MINECRAFTCLIENT.player.getInventory();
         int var117 = var10;
         ItemStack var11 = var21.getStack(var117);
         if (var11.isEmpty()) {
            var10++;
         } else {
            label93:
            if (var11.getItem() instanceof TippedArrowItem) {
               label107: {
                  ComponentMap var29 = var11.getComponents();
                  ComponentType var118 = DataComponentTypes.POTION_CONTENTS;
                  if (var29.contains(var118)) {
                     ComponentMap var32 = var11.getComponents();
                     ComponentType var119 = DataComponentTypes.POTION_CONTENTS;
                     Iterator var13 = ((List)var32.<PotionContentsComponent>get(var119).getEffects()).iterator();

                     while (true) {
                        if (!var13.hasNext()) {
                           int var173 = var8;
                           byte var184 = -1;
                           if (var173 == var184) {
                              break label93;
                           }
                           break label107;
                        }

                        StatusEffectInstance var14 = (StatusEffectInstance)var13.next();
                        if (var14.getEffectType().value().isBeneficial()) {
                           Set var51 = this.set;
                           StatusEffectInstance var120 = var14;
                           if (!var51.contains(var120)) {
                              var8 = var10;
                              var9 = var14;
                              break;
                           }
                        }
                     }
                  }

                  int var55 = var8;
                  byte var121 = -1;
                  if (var55 == var121) {
                     break label93;
                  }
               }

               byte var56 = -1;
               var169 = var56;
               byte var57 = 0;
               var170 = var57;
               break;
            }

            var10++;
         }
      }

      while (true) {
         float var171;
         if (var170 < 9) {
            PlayerInventory var61 = MINECRAFTCLIENT.player.getInventory();
            byte var123 = var170;
            ItemStack var172 = var61.getStack(var123);
            if (var172.isEmpty()) {
               var170 += 1;
               continue;
            }

            Item var66 = var172.getItem();
            Item var124 = Items.BOW;
            if (var66 != var124) {
               var170 += 1;
               continue;
            }

            var169 = var170;
            SelfBow var68 = this;
            int var69 = var68.intVal1;
            float var70 = BowItem.getPullProgress(var69);
            var171 = var70;
            MinecraftClient var71 = MINECRAFTCLIENT;
            ClientPlayerEntity var72 = var71.player;
            ItemStack var73 = var72.getMainHandStack();
            Item var74 = var73.getItem();
            Item var125 = Items.BOW;
            if (var74 != var125) {
               break;
            }
         } else {
            SelfBow var176 = this;
            int var177 = var176.intVal1;
            float var178 = BowItem.getPullProgress(var177);
            var171 = var178;
            MinecraftClient var179 = MINECRAFTCLIENT;
            ClientPlayerEntity var180 = var179.player;
            ItemStack var181 = var180.getMainHandStack();
            Item var182 = var181.getItem();
            Item var185 = Items.BOW;
            if (var182 != var185) {
               break;
            }
         }

         if (var169 != -1) {
            if (var8 == -1) {
               SelfBow var77 = this;
               var77.execute53();
               return;
            }

            float var130 = MINECRAFTCLIENT.player.getYaw();
            this.method682(var130, -90.0F);
            if (var8 != 9) {
               Item var84 = MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().getItem();
               Item var132 = Items.TIPPED_ARROW;
               if (var84 != var132) {
                  ClientPlayerInteractionManager var86 = MINECRAFTCLIENT.interactionManager;
                  byte var133 = 0;
                  int var152;
                  if (var8 < 9) {
                     var152 = var8 + 36;
                  } else {
                     var152 = var8;
                  }

                  SlotActionType var6 = SlotActionType.PICKUP;
                  ClientPlayerEntity var163 = MINECRAFTCLIENT.player;
                  var86.clickSlot(var133, var152, 0, var6, var163);
               }

               Item var91 = MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().getItem();
               Item var134 = Items.TIPPED_ARROW;
               if (var91 == var134) {
                  ClientPlayerInteractionManager var93 = MINECRAFTCLIENT.interactionManager;
                  SlotActionType var160 = SlotActionType.PICKUP;
                  ClientPlayerEntity var165 = MINECRAFTCLIENT.player;
                  var93.clickSlot(0, 9, 0, var160, var165);
               }

               if (!MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
                  ClientPlayerInteractionManager var100 = MINECRAFTCLIENT.interactionManager;
                  byte var136 = 0;
                  int var150;
                  if (var8 < 9) {
                     var150 = var8 + 36;
                  } else {
                     var150 = var8;
                  }

                  SlotActionType var161 = SlotActionType.PICKUP;
                  ClientPlayerEntity var167 = MINECRAFTCLIENT.player;
                  var100.clickSlot(var136, var150, 0, var161, var167);
               }
            }

            if (var171 >= 0.15F) {
               Set var104 = this.set;
               StatusEffectInstance var138 = var9;
               boolean var105 = var104.add(var138);
               MINECRAFTCLIENT.options.useKey.setPressed(false);
               SingleplayerManager var109 = Managers.singleplayerManager;
               Action var159 = Action.RELEASE_USE_ITEM;
               BlockPos var162 = BlockPos.ORIGIN;
               Direction var168 = Direction.DOWN;
               PlayerActionC2SPacket var140 = new PlayerActionC2SPacket(var159, var162, var168);
               var109.setValue612(var140);
               MINECRAFTCLIENT.player.stopUsingItem();
               this.intVal1 = 0;
            } else {
               MINECRAFTCLIENT.options.useKey.setPressed(true);
               int var144 = this.intVal1 + 1;
               this.intVal1 = var144;
            }

            return;
         }
         break;
      }

      SelfBow var183 = this;
      var183.execute53();
   }
}
