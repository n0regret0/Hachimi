package net.hachimi.client.impl.module;

import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DisabledVanillaEnum;
import net.hachimi.client.api.enums.DisabledVanillaEnum2;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockGetSlipperinessEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent3;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent4;
import net.hachimi.client.impl.event.ClientPlayerEntitySetCurrentHandEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickMovementPostEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityGetVelocityMultiplierEvent;
import net.hachimi.client.impl.event.EntitySlowMovementEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.SlimeBlockOnSteppedOnEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.KeyBindingAccessor;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.CobwebBlock;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class NoSlow extends Toggle {
   public static NoSlow noSlowModule;
   public final Config<Boolean> config1;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Config<DisabledVanillaEnum2> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<DisabledVanillaEnum> config11;
   public final Config<Boolean> config12;
   public final Config<Float> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> config15;
   public final Config<Boolean> config16;
   private boolean flag;
   private int intVal;

   public NoSlow() {
      super("NoSlow", "Prevents items from slowing down player", COMBATMISCEnum.MOVEMENT);
      Boolean var137 = false;
      BooleanConfig var56 = new BooleanConfig("AirStrict", "Strict NCP bypass for air slowdowns", var137);
      Config var28 = this.register(var56);
      this.config1 = var28;
      Boolean var141 = true;
      BooleanConfig var57 = new BooleanConfig("InventoryMove", "Allows the player to move while in inventories or screens", var141);
      Config var30 = this.register(var57);
      this.config2 = var30;
      Boolean var145 = false;
      BooleanConfig var58 = new BooleanConfig("ArrowMove", "Allows the player to look while in inventories or screens by using the arrow keys", var145);
      Config var32 = this.register(var58);
      this.config6 = var32;
      DisabledVanillaEnum2 var148 = DisabledVanillaEnum2.Vanilla;
      DisabledVanillaEnum2[] var187 = DisabledVanillaEnum2.values();
      EnumConfig var59 = new EnumConfig<>("Items", "Removes the slowdown effect caused by using items", var148, var187);
      Config var34 = this.register(var59);
      this.config7 = var34;
      Boolean var152 = true;
      BooleanConfig var60 = new BooleanConfig("Shields", "Removes the slowdown effect caused by shields", var152, () -> {
         Object var4 = this.config7.getValue();
         DisabledVanillaEnum2 var2 = DisabledVanillaEnum2.Disabled;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var36 = this.register(var60);
      this.config8 = var36;
      Boolean var156 = false;
      BooleanConfig var61 = new BooleanConfig("Sneak", "Removes sneak slowdown", var156);
      Config var38 = this.register(var61);
      this.config9 = var38;
      Boolean var160 = false;
      BooleanConfig var62 = new BooleanConfig("Crawl", "Removes crawl slowdown", var160);
      Config var40 = this.register(var62);
      this.config10 = var40;
      DisabledVanillaEnum var163 = DisabledVanillaEnum.Disabled;
      DisabledVanillaEnum[] var194 = DisabledVanillaEnum.values();
      EnumConfig var63 = new EnumConfig<>("Webs", "Removes the slowdown caused when moving through webs", var163, var194);
      Config var42 = this.register(var63);
      this.config11 = var42;
      Boolean var167 = false;
      BooleanConfig var64 = new BooleanConfig("BerryBush", "Removes the slowdown caused when moving through webs", var167);
      Config var44 = this.register(var64);
      this.config12 = var44;
      Float var171 = 0.0F;
      Float var198 = 1.0F;
      Float var202 = 1.0F;
      NumberConfig var65 = new NumberConfig<>("WebMultiplier", "Speed to fall through webs", var171, var198, var202, () -> {
         Object var4 = this.config11.getValue();
         DisabledVanillaEnum var2 = DisabledVanillaEnum.Disabled;
         boolean var11;
         if (var4 == var2) {
            if (this.config12.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = true;
         }

         return var11;
      });
      Config var46 = this.register(var65);
      this.config13 = var46;
      Boolean var175 = false;
      BooleanConfig var66 = new BooleanConfig("SoulSand", "Removes the slowdown effect caused by walking over SoulSand blocks", var175);
      Config var48 = this.register(var66);
      this.config14 = var48;
      Boolean var179 = false;
      BooleanConfig var67 = new BooleanConfig("HoneyBlock", "Removes the slowdown effect caused by walking over Honey blocks", var179);
      Config var50 = this.register(var67);
      this.config15 = var50;
      Boolean var183 = false;
      BooleanConfig var68 = new BooleanConfig("SlimeBlock", "Removes the slowdown effect caused by walking over Slime blocks", var183);
      Config var52 = this.register(var68);
      this.config16 = var52;
      this.intVal = -1;
      noSlowModule = this;
   }

   public static NoSlow getNoSlowModule1409() {
      return noSlowModule;
   }

   @Override
   public void onDisable() {
      if (this.config1.getValue() && this.flag && MINECRAFTCLIENT.player != null) {
         SingleplayerManager var13 = Managers.singleplayerManager;
         ClientPlayerEntity var19 = MINECRAFTCLIENT.player;
         Mode var4 = Mode.RELEASE_SHIFT_KEY;
         ClientCommandC2SPacket var2 = new ClientCommandC2SPacket(var19, var4);
         var13.setValue612(var2);
      }

      this.flag = false;
      if (Managers.manager4 != null) {
         Managers.manager4.setValue358(1.0F);
      }
   }

   @EventListener
   public void onClientPlayerEntitySetCurrentHandEvent(ClientPlayerEntitySetCurrentHandEvent var1) {
      if (this.config1.getValue() && !this.flag && this.isFlag415()) {
         this.flag = true;
         SingleplayerManager var15 = Managers.singleplayerManager;
         ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
         Mode var5 = Mode.PRESS_SHIFT_KEY;
         ClientCommandC2SPacket var16 = new ClientCommandC2SPacket(var17, var5);
         var15.setValue612(var16);
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent4(ClientPlayerEntitySendMovementPacketEvent4 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Object var14 = this.config7.getValue();
            DisabledVanillaEnum2 var3 = DisabledVanillaEnum2.GrimLegacy;
            label76:
            if (var14 == var3 && MINECRAFTCLIENT.player.isUsingItem()) {
               Hand var20 = MINECRAFTCLIENT.player.getActiveHand();
               Hand var66 = Hand.OFF_HAND;
               if (var20 == var66) {
                  ItemStack var68 = Managers.manager6.getItemStack631();
                  if (this.method499(var68)) {
                     Managers.singleplayerManager.setValue614(var0 -> {
                        Hand var2 = Hand.MAIN_HAND;
                        float var7 = MINECRAFTCLIENT.player.getYaw();
                        float var9 = MINECRAFTCLIENT.player.getPitch();
                        return new PlayerInteractItemC2SPacket(var2, var0, var7, var9);
                     });
                     break label76;
                  }
               }

               ItemStack var86 = MINECRAFTCLIENT.player.getOffHandStack();
               if (this.method499(var86)) {
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2 = Hand.OFF_HAND;
                     float var7 = MINECRAFTCLIENT.player.getYaw();
                     float var9 = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2, var0, var7, var9);
                  });
               }
            }

            Object var26 = this.config11.getValue();
            DisabledVanillaEnum var70 = DisabledVanillaEnum.Vanilla;
            if (var26 != var70 && this.isFlag87()) {
               for (BlockPos var8 : Helper149.method1202(MINECRAFTCLIENT.player.getBoundingBox())) {
                  SingleplayerManager var39 = Managers.singleplayerManager;
                  Action var4 = Action.STOP_DESTROY_BLOCK;
                  BlockPos var5 = var8;
                  Direction var6 = Direction.DOWN;
                  PlayerActionC2SPacket var71 = new PlayerActionC2SPacket(var4, var5, var6);
                  var39.setValue612(var71);
               }

               NoSlow var95 = this;
               Config var96 = var95.config7;
               Object var97 = var96.getValue();
               DisabledVanillaEnum2 var101 = DisabledVanillaEnum2.Grim95;
               if (var97 != var101) {
                  return;
               }
            } else {
               NoSlow var40 = this;
               Config var41 = var40.config7;
               Object var42 = var41.getValue();
               DisabledVanillaEnum2 var72 = DisabledVanillaEnum2.Grim95;
               if (var42 != var72) {
                  return;
               }
            }

            if (this.isFlag415()) {
               Hand var47 = MINECRAFTCLIENT.player.getActiveHand();
               Hand var73 = Hand.OFF_HAND;
               if (var47 != var73) {
                  if (MINECRAFTCLIENT.player.getItemUseTime() > 1) {
                     if (MINECRAFTCLIENT.player.getItemUseTime() % 2 != 0) {
                        return;
                     }

                     MinecraftClient var55 = MINECRAFTCLIENT;
                     ClientPlayerEntity var56 = var55.player;
                     int var57 = var56.getItemUseTime();
                     byte var76 = 2;
                     if (var57 < var76) {
                        return;
                     }
                  } else {
                     MinecraftClient var98 = MINECRAFTCLIENT;
                     ClientPlayerEntity var99 = var98.player;
                     int var100 = var99.getItemUseTime();
                     byte var102 = 2;
                     if (var100 < var102) {
                        return;
                     }
                  }

                  int var78 = this.method76();
                  this.intVal = var78;
                  if (this.intVal != -1) {
                     ClientPlayerInteractionManager var62 = MINECRAFTCLIENT.interactionManager;
                     int var83 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                     int var89 = this.intVal;
                     int var91 = Managers.manager6.method396();
                     SlotActionType var92 = SlotActionType.SWAP;
                     ClientPlayerEntity var94 = MINECRAFTCLIENT.player;
                     var62.clickSlot(var83, var89, var91, var92, var94);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent3(ClientPlayerEntitySendMovementPacketEvent3 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Object var13 = this.config7.getValue();
            DisabledVanillaEnum2 var3 = DisabledVanillaEnum2.Grim95;
            if (var13 == var3 && this.isFlag415()) {
               Hand var18 = MINECRAFTCLIENT.player.getActiveHand();
               Hand var33 = Hand.OFF_HAND;
               if (var18 != var33) {
                  if (MINECRAFTCLIENT.player.getItemUseTime() > 1) {
                     if (MINECRAFTCLIENT.player.getItemUseTime() % 2 != 0) {
                        return;
                     }

                     MinecraftClient var26 = MINECRAFTCLIENT;
                     ClientPlayerEntity var27 = var26.player;
                     int var28 = var27.getItemUseTime();
                     byte var36 = 2;
                     if (var28 < var36) {
                        return;
                     }
                  } else {
                     MinecraftClient var45 = MINECRAFTCLIENT;
                     ClientPlayerEntity var46 = var45.player;
                     int var47 = var46.getItemUseTime();
                     byte var48 = 2;
                     if (var47 < var48) {
                        return;
                     }
                  }

                  if (this.intVal != -1) {
                     ClientPlayerInteractionManager var32 = MINECRAFTCLIENT.interactionManager;
                     int var41 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                     int var42 = this.intVal;
                     int var43 = Managers.manager6.method396();
                     SlotActionType var6 = SlotActionType.SWAP;
                     ClientPlayerEntity var44 = MINECRAFTCLIENT.player;
                     var32.clickSlot(var41, var42, var43, var6, var44);
                  }
               }
            }
         }
      }
   }

   private boolean method499(ItemStack var1) {
      ComponentMap var4 = var1.getComponents();
      ComponentType var3 = DataComponentTypes.FOOD;
      if (!var4.contains(var3)) {
         Item var7 = var1.getItem();
         Item var13 = Items.BOW;
         if (var7 == var13) {
            return false;
         }

         Item var9 = var1.getItem();
         Item var14 = Items.CROSSBOW;
         if (var9 != var14) {
            Item var11 = var1.getItem();
            Item var15 = Items.SHIELD;
            if (var11 != var15) {
               return true;
            }
         }
      }

      return false;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.config6.getValue() && this.isFlag764() && MINECRAFTCLIENT.player != null) {
         long var6 = MINECRAFTCLIENT.getWindow().getHandle();
         float var8 = MINECRAFTCLIENT.player.getYaw();
         float var9 = MINECRAFTCLIENT.player.getPitch();
         float var10 = var1.method137() / 10.0F;
         if (InputUtil.isKeyPressed(var6, 265)) {
            float var35 = var9;
            float var56 = var10;
            var9 = var35 - var56;
         }

         if (InputUtil.isKeyPressed(var6, 264)) {
            float var40 = var9;
            float var57 = var10;
            var9 = var40 + var57;
         }

         if (InputUtil.isKeyPressed(var6, 263)) {
            float var45 = var8;
            float var58 = var10;
            var8 = var45 - var58;
         }

         if (InputUtil.isKeyPressed(var6, 262)) {
            float var50 = var8;
            float var59 = var10;
            var8 = var50 + var59;
         }

         ClientPlayerEntity var53 = MINECRAFTCLIENT.player;
         float var60 = var8;
         var53.setYaw(var60);
         ClientPlayerEntity var55 = MINECRAFTCLIENT.player;
         float var62 = MathHelper.clamp(var9, -90.0F, 90.0F);
         var55.setPitch(var62);
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         StageEvent.EventStage var16 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
         if (var16 == var3) {
            if (this.config1.getValue() && !MINECRAFTCLIENT.player.isUsingItem() && this.flag) {
               this.flag = false;
               SingleplayerManager var28 = Managers.singleplayerManager;
               ClientPlayerEntity var67 = MINECRAFTCLIENT.player;
               Mode var5 = Mode.RELEASE_SHIFT_KEY;
               ClientCommandC2SPacket var54 = new ClientCommandC2SPacket(var67, var5);
               var28.setValue612(var54);
            }

            if (this.config2.getValue() && this.isFlag764()) {
               long var6 = MINECRAFTCLIENT.getWindow().getHandle();
               KeyBinding[] var41 = new KeyBinding[5];
               KeyBinding var70 = MINECRAFTCLIENT.options.jumpKey;
               var41[0] = var70;
               KeyBinding var73 = MINECRAFTCLIENT.options.forwardKey;
               var41[1] = var73;
               KeyBinding var76 = MINECRAFTCLIENT.options.backKey;
               var41[2] = var76;
               KeyBinding var79 = MINECRAFTCLIENT.options.rightKey;
               var41[3] = var79;
               KeyBinding var82 = MINECRAFTCLIENT.options.leftKey;
               var41[4] = var82;
               KeyBinding[] var9 = var41;
               int var10 = var9.length;
               int var11 = 0;

               while (true) {
                  int var46 = var11;
                  int var55 = var10;
                  if (var46 >= var55) {
                     return;
                  }

                  KeyBinding[] var47 = var9;
                  int var56 = var11;
                  KeyBinding var12 = var47[var56];
                  long var49 = var6;
                  int var66 = ((KeyBindingAccessor)(Object)var12).getBoundKey().getCode();
                  boolean var13 = InputUtil.isKeyPressed(var49, var66);
                  KeyBinding var52 = var12;
                  boolean var57 = var13;
                  var52.setPressed(var57);
                  var11++;
               }
            }
         }
      }
   }

   @EventListener(priority = 100)
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && this.config2.getValue()) {
         if (!this.isFlag764()) {
            return;
         }

         long var5 = MINECRAFTCLIENT.getWindow().getHandle();
         KeyBinding[] var26 = new KeyBinding[5];
         KeyBinding var50 = MINECRAFTCLIENT.options.jumpKey;
         var26[0] = var50;
         KeyBinding var53 = MINECRAFTCLIENT.options.forwardKey;
         var26[1] = var53;
         KeyBinding var56 = MINECRAFTCLIENT.options.backKey;
         var26[2] = var56;
         KeyBinding var59 = MINECRAFTCLIENT.options.rightKey;
         var26[3] = var59;
         KeyBinding var62 = MINECRAFTCLIENT.options.leftKey;
         var26[4] = var62;
         KeyBinding[] var8 = var26;
         int var9 = var8.length;
         int var10 = 0;

         while (true) {
            int var31 = var10;
            int var38 = var9;
            if (var31 >= var38) {
               break;
            }

            KeyBinding[] var32 = var8;
            int var39 = var10;
            KeyBinding var11 = var32[var39];
            long var34 = var5;
            int var48 = ((KeyBindingAccessor)(Object)var11).getBoundKey().getCode();
            boolean var12 = InputUtil.isKeyPressed(var34, var48);
            KeyBinding var37 = var11;
            boolean var40 = var12;
            var37.setPressed(var40);
            var10++;
         }
      }
   }

   @EventListener
   public void onEntitySlowMovementEvent(EntitySlowMovementEvent var1) {
      float var5;
      label31: {
         label34: {
            Block var4 = var1.getBlockState377().getBlock();
            if (var4 instanceof CobwebBlock) {
               if (this.isFlag87()) {
                  NoSlow var19 = this;
                  Config var20 = var19.config13;
                  Object var21 = var20.getValue();
                  Float var22 = (Float)var21;
                  float var23 = var22;
                  var5 = var23;
                  float var24 = var5;
                  float var3 = 1.0F;
                  float var40;
                  int var25 = (var40 = var24 - var3) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
                  if (var25 != 0) {
                     break label31;
                  }
                  break label34;
               }

               Block var12 = var4;
               boolean var13 = var12 instanceof SweetBerryBushBlock;
               if (!var13) {
                  return;
               }
            } else {
               Block var31 = var4;
               boolean var32 = var31 instanceof SweetBerryBushBlock;
               if (!var32) {
                  return;
               }
            }

            if (!this.config12.getValue()) {
               return;
            }

            NoSlow var33 = this;
            Config var34 = var33.config13;
            Object var35 = var34.getValue();
            Float var36 = (Float)var35;
            float var37 = var36;
            var5 = var37;
            float var38 = var5;
            float var30 = 1.0F;
            float var41;
            int var39 = (var41 = var38 - var30) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
            if (var39 != 0) {
               break label31;
            }
         }

         var5 = 0.0F;
      }

      var1.cancel();
      float var29 = var5;
      var1.setValue358(var29);
   }

   @EventListener
   public void onClientPlayerEntityTickMovementPostEvent(ClientPlayerEntityTickMovementPostEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         label29: {
            if (this.config9.getValue()) {
               if (MINECRAFTCLIENT.player.isSneaking()) {
                  float var23 = 1.0F;
                  MinecraftClient var3 = MINECRAFTCLIENT;
                  ClientPlayerEntity var35 = var3.player;
                  RegistryEntry var4 = EntityAttributes.PLAYER_SNEAKING_SPEED;
                  double var36 = var35.getAttributeValue(var4);
                  float var38 = (float)var36;
                  float var24 = var23 / var38;
                  float var5 = var24;
                  ClientPlayerEntityTickMovementPostEvent var25 = var1;
                  Input var26 = var25.input;
                  float var39 = var26.movementForward;
                  float var47 = var5;
                  float var40 = var39 * var47;
                  var26.movementForward = var40;
                  ClientPlayerEntityTickMovementPostEvent var27 = var1;
                  Input var28 = var27.input;
                  float var41 = var28.movementSideways;
                  float var48 = var5;
                  float var42 = var41 * var48;
                  var28.movementSideways = var42;
                  break label29;
               }

               NoSlow var15 = this;
               Config var16 = var15.config10;
               Object var17 = var16.getValue();
               Boolean var18 = (Boolean)var17;
               boolean var19 = var18;
               if (!var19) {
                  break label29;
               }
            } else {
               NoSlow var52 = this;
               Config var53 = var52.config10;
               Object var54 = var53.getValue();
               Boolean var55 = (Boolean)var54;
               boolean var56 = var55;
               if (!var56) {
                  break label29;
               }
            }

            if (MINECRAFTCLIENT.player.isCrawling()) {
               float var57 = 1.0F;
               MinecraftClient var49 = MINECRAFTCLIENT;
               ClientPlayerEntity var63 = var49.player;
               RegistryEntry var50 = EntityAttributes.PLAYER_SNEAKING_SPEED;
               double var64 = var63.getAttributeValue(var50);
               float var65 = (float)var64;
               float var58 = var57 / var65;
               float var51 = var58;
               ClientPlayerEntityTickMovementPostEvent var59 = var1;
               Input var60 = var59.input;
               float var66 = var60.movementForward;
               float var70 = var51;
               float var67 = var66 * var70;
               var60.movementForward = var67;
               ClientPlayerEntityTickMovementPostEvent var61 = var1;
               Input var62 = var61.input;
               float var68 = var62.movementSideways;
               float var71 = var51;
               float var69 = var68 * var71;
               var62.movementSideways = var69;
            }
         }

         if (this.isFlag415()) {
            Input var32 = var1.input;
            float var44 = var32.movementForward * 5.0F;
            var32.movementForward = var44;
            Input var34 = var1.input;
            float var46 = var34.movementSideways * 5.0F;
            var34.movementSideways = var46;
         }
      }
   }

   @EventListener
   public void onEntityGetVelocityMultiplierEvent(EntityGetVelocityMultiplierEvent var1) {
      Block var4 = var1.getBlock357();
      Block var3 = Blocks.SOUL_SAND;
      if (var4 == var3) {
         if (this.config14.getValue()) {
            EntityGetVelocityMultiplierEvent var17 = var1;
            var17.cancel();
            return;
         }

         EntityGetVelocityMultiplierEvent var10 = var1;
         Block var11 = var10.getBlock357();
         Block var18 = Blocks.HONEY_BLOCK;
         if (var11 != var18) {
            return;
         }
      } else {
         EntityGetVelocityMultiplierEvent var19 = var1;
         Block var20 = var19.getBlock357();
         Block var22 = Blocks.HONEY_BLOCK;
         if (var20 != var22) {
            return;
         }
      }

      if (this.config15.getValue()) {
         EntityGetVelocityMultiplierEvent var21 = var1;
         var21.cancel();
      }
   }

   @EventListener
   public void onSlimeBlockOnSteppedOnEvent(SlimeBlockOnSteppedOnEvent var1) {
      if (this.config16.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onBlockGetSlipperinessEvent(BlockGetSlipperinessEvent var1) {
      Block var4 = var1.getBlock357();
      Block var3 = Blocks.SLIME_BLOCK;
      if (var4 == var3 && this.config16.getValue()) {
         var1.cancel();
         var1.setValue358(0.6F);
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!MINECRAFTCLIENT.isInSingleplayer()) {
            label51: {
               Packet var6 = var1.getPacket417();
               if (var6 instanceof PlayerMoveC2SPacket) {
                  if (!((PlayerMoveC2SPacket)var6).changesPosition()) {
                     Packet var58 = var6;
                     boolean var59 = var58 instanceof ClickSlotC2SPacket;
                     if (!var59) {
                        return;
                     }
                     break label51;
                  }

                  Object var23 = this.config7.getValue();
                  DisabledVanillaEnum2 var3 = DisabledVanillaEnum2.NCP;
                  if (var23 == var3 && this.isFlag415()) {
                     Manager6 var26 = Managers.manager6;
                     int var48 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
                     var26.setValue625(var48);
                     return;
                  }
               }

               Packet var27 = var6;
               boolean var28 = var27 instanceof ClickSlotC2SPacket;
               if (!var28) {
                  return;
               }
            }

            Object var31 = this.config7.getValue();
            DisabledVanillaEnum2 var49 = DisabledVanillaEnum2.NCP;
            if (var31 == var49) {
               if (MINECRAFTCLIENT.player.isUsingItem()) {
                  MINECRAFTCLIENT.player.stopUsingItem();
               }

               if (!this.flag) {
                  if (Managers.manager7.isFlag84()) {
                     SingleplayerManager var41 = Managers.singleplayerManager;
                     MinecraftClient var4 = MINECRAFTCLIENT;
                     ClientPlayerEntity var52 = var4.player;
                     Mode var5 = Mode.RELEASE_SHIFT_KEY;
                     ClientCommandC2SPacket var50 = new ClientCommandC2SPacket(var52, var5);
                     var41.setValue612(var50);
                  }
               } else {
                  SingleplayerManager var60 = Managers.singleplayerManager;
                  MinecraftClient var56 = MINECRAFTCLIENT;
                  ClientPlayerEntity var62 = var56.player;
                  Mode var57 = Mode.RELEASE_SHIFT_KEY;
                  ClientCommandC2SPacket var61 = new ClientCommandC2SPacket(var62, var57);
                  var60.setValue612(var61);
               }

               if (Managers.manager7.isFlag86()) {
                  SingleplayerManager var44 = Managers.singleplayerManager;
                  ClientPlayerEntity var54 = MINECRAFTCLIENT.player;
                  Mode var55 = Mode.STOP_SPRINTING;
                  ClientCommandC2SPacket var51 = new ClientCommandC2SPacket(var54, var55);
                  var44.setValue612(var51);
               }
            }
         }
      }
   }

   @Override
   public String getModuleData() {
      Object var4 = this.config7.getValue();
      DisabledVanillaEnum2 var2 = DisabledVanillaEnum2.Disabled;
      String var9;
      if (var4 != var2) {
         var9 = this.config7.getValue().name();
      } else {
         var9 = super.getModuleData();
      }

      return var9;
   }

   public boolean isFlag87() {
      Object var6 = this.config11.getValue();
      DisabledVanillaEnum var2 = DisabledVanillaEnum.Disabled;
      if (var6 == var2) {
         return false;
      }

      Object var9 = this.config11.getValue();
      DisabledVanillaEnum var23 = DisabledVanillaEnum.GrimMineable;
      if (var9 != var23) {
         return true;
      }

      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null) {
         if (var3.getBlockPos1573() == null) {
            return true;
         }

         BlockPos var4 = var3.getBlockPos1573();
         ClientWorld var18 = MINECRAFTCLIENT.world;
         BlockPos var24 = var4;
         if (!var18.isAir(var24)) {
            return false;
         }
      }

      return true;
   }

   public boolean isFlag415() {
      Object var4 = this.config7.getValue();
      DisabledVanillaEnum2 var2 = DisabledVanillaEnum2.Disabled;
      if (var4 != var2) {
         if (MINECRAFTCLIENT.player == null) {
            return false;
         }

         label89: {
            label78: {
               label90: {
                  Object var10 = this.config7.getValue();
                  DisabledVanillaEnum2 var61 = DisabledVanillaEnum2.Grim50;
                  if (var10 == var61) {
                     if (MINECRAFTCLIENT.player.getItemUseTime() <= 1) {
                        return false;
                     }

                     if (MINECRAFTCLIENT.player.getItemUseTime() % 2 == 0) {
                        return false;
                     }

                     NoSlow var19 = this;
                     Config var20 = var19.config7;
                     Object var21 = var20.getValue();
                     DisabledVanillaEnum2 var64 = DisabledVanillaEnum2.Grim95;
                     if (var21 != var64) {
                        break label90;
                     }
                  } else {
                     NoSlow var72 = this;
                     Config var73 = var72.config7;
                     Object var74 = var73.getValue();
                     DisabledVanillaEnum2 var78 = DisabledVanillaEnum2.Grim95;
                     if (var74 != var78) {
                        break label90;
                     }
                  }

                  if (MINECRAFTCLIENT.player.isFallFlying() || MINECRAFTCLIENT.player.getItemUseTime() < 2) {
                     return false;
                  }

                  int var31 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                  int var69 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                  if (var31 != var69) {
                     return false;
                  }

                  if (this.method76() == -1) {
                     return false;
                  }

                  Hand var36 = MINECRAFTCLIENT.player.getActiveHand();
                  Hand var71 = Hand.OFF_HAND;
                  if (var36 == var71) {
                     if (MINECRAFTCLIENT.player.getItemUseTime() <= 1) {
                        return false;
                     }

                     if (MINECRAFTCLIENT.player.getItemUseTime() % 2 == 0) {
                        return false;
                     }

                     MinecraftClient var45 = MINECRAFTCLIENT;
                     ClientPlayerEntity var46 = var45.player;
                     boolean var47 = var46.isRiding();
                     if (var47) {
                        break label89;
                     }
                     break label78;
                  }
               }

               MinecraftClient var75 = MINECRAFTCLIENT;
               ClientPlayerEntity var76 = var75.player;
               boolean var77 = var76.isRiding();
               if (var77) {
                  break label89;
               }
            }

            if (MINECRAFTCLIENT.player.isUsingItem()) {
               boolean var79 = true;
               return var79;
            }

            if (MINECRAFTCLIENT.player.isBlocking()) {
               boolean var59;
               if (this.config8.getValue()) {
                  var59 = true;
               } else {
                  var59 = false;
               }

               return var59;
            }
         }

         boolean var80 = false;
         return var80;
      } else {
         return false;
      }
   }

   private int method76() {
      Iterator var3 = MINECRAFTCLIENT.player.playerScreenHandler.slots.iterator();

      Slot var4;
      while (true) {
         if (!var3.hasNext()) {
            return -1;
         }

         var4 = (Slot)var3.next();
         if (var4.id > 0) {
            if (var4.id < 5) {
               Slot var20 = var4;
               ItemStack var21 = var20.getStack();
               boolean var22 = var21.isEmpty();
               if (var22) {
                  break;
               }
               continue;
            }

            Slot var18 = var4;
            int var19 = var18.id;
            byte var26 = 8;
            if (var19 <= var26) {
               continue;
            }
         } else {
            Slot var27 = var4;
            int var28 = var27.id;
            byte var32 = 8;
            if (var28 <= var32) {
               continue;
            }
         }

         Slot var29 = var4;
         ItemStack var30 = var29.getStack();
         boolean var31 = var30.isEmpty();
         if (var31) {
            break;
         }
      }

      return var4.id;
   }

   public boolean isFlag764() {
      boolean var12;
      if (MINECRAFTCLIENT.currentScreen != null) {
         if (!(MINECRAFTCLIENT.currentScreen instanceof ChatScreen)
            && !(MINECRAFTCLIENT.currentScreen instanceof SignEditScreen)
            && !(MINECRAFTCLIENT.currentScreen instanceof DeathScreen)) {
            var12 = true;
         } else {
            var12 = false;
         }
      } else {
         var12 = false;
      }

      return var12;
   }
}
