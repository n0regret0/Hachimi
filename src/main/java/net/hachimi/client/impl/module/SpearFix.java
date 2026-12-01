package net.hachimi.client.impl.module;

import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.Helper112;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SpearFix extends Toggle {
   private static SpearFix spearFixModule;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<ScreenHotbarEnum> config7;
   public static double doubleVal = 0.0;
   public static double doubleVal8 = 0.0;
   public static final Identifier[] ARRAY;
   public static final Identifier[] ARRAY9;

   public static SpearFix getSpearFixModule1276() {
      return spearFixModule;
   }

   public SpearFix() {
      super("SpearFix", "", COMBATMISCEnum.EXPLOITS);
      Boolean var50 = true;
      BooleanConfig var25 = new BooleanConfig("Stab", "Fix stab", var50);
      Config var17 = this.register(var25);
      this.config1 = var17;
      Boolean var54 = true;
      BooleanConfig var26 = new BooleanConfig("Texture", "Fix texture", var54);
      Config var19 = this.register(var26);
      this.config2 = var19;
      Boolean var58 = true;
      BooleanConfig var27 = new BooleanConfig("CrystalFix", "Fix attack crystal", var58);
      Config var21 = this.register(var27);
      this.config6 = var21;
      ScreenHotbarEnum var61 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var65 = ScreenHotbarEnum.values();
      EnumConfig var28 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var61, var65, () -> this.config6.getValue());
      Config var23 = this.register(var28);
      this.config7 = var23;
      spearFixModule = this;
   }

   public boolean isFlag87() {
      return this.config2.getValue();
   }

   public BakedModel method1277(ItemStack var1, boolean var2) {
      Identifier[] var10;
      if (var2) {
         var10 = ARRAY9;
      } else {
         var10 = ARRAY;
      }

      int var12 = method906(var1.getItem());
      Identifier var5 = var10[var12];
      BakedModelManager var8 = MINECRAFTCLIENT.getBakedModelManager();
      Identifier var13 = var5;
      return var8.getModel(var13);
   }

   private static int method906(Item var0) {
      Item var2 = Items.WOODEN_SWORD;
      if (var0 == var2) {
         return 0;
      }

      Item var12 = Items.STONE_SWORD;
      if (var0 == var12) {
         return 1;
      }

      Item var13 = Items.GOLDEN_SWORD;
      if (var0 == var13) {
         return 3;
      }

      Item var14 = Items.DIAMOND_SWORD;
      if (var0 == var14) {
         return 4;
      }

      Item var15 = Items.NETHERITE_SWORD;
      byte var10;
      if (var0 == var15) {
         var10 = 5;
      } else {
         var10 = 2;
      }

      return var10;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         doubleVal8 = doubleVal;
         if (MINECRAFTCLIENT.player.isUsingItem() && method499(MINECRAFTCLIENT.player.getMainHandStack())) {
            if (doubleVal <= 0.0) {
               ClientPlayerEntity var22 = MINECRAFTCLIENT.player;
               SoundEvent var45 = SoundEvent.of(Identifier.of("minecraft", "item.spear.use"));
               var22.playSound(var45, 1.0F, 1.0F);
            }

            doubleVal += 0.25;
         } else if (doubleVal > 0.0) {
            doubleVal -= 0.25;
            if (doubleVal > 0.74) {
               MINECRAFTCLIENT.player.resetLastAttackedTicks();
            }
         }

         doubleVal = Math.clamp(doubleVal, 0.0, 1.0);
      }
   }

   @EventListener(priority = 150)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (this.config6.getValue() && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof EntityInterface var6 && !var6.isHandled()) {
               INTERACTATTACKEnum var27 = var6.getType();
               INTERACTATTACKEnum var3 = INTERACTATTACKEnum.ATTACK;
               if (var27 == var3) {
                  boolean var57 = method499(Managers.manager6.getItemStack631());
                  if (!(var6.getEntity() instanceof EndCrystalEntity)) {
                     if (!(MINECRAFTCLIENT.targetedEntity instanceof EndCrystalEntity)) {
                        return;
                     }

                     boolean var37 = var57;
                     if (!var37) {
                        return;
                     }
                  } else {
                     boolean var58 = var57;
                     if (!var58) {
                        return;
                     }
                  }

                  ScreenHotbarEnum var56 = this.config7.getValue();
                  Helper112 var38 = new Helper112(var0 -> {
                     boolean var4;
                     if (!(var0.getItem() instanceof SwordItem)) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     return var4;
                  }, var56);
                  Helper112 var8 = var38.getHelper1121968();
                  if (var8.isFlag84()) {
                     var6.setHandled(true);
                     int var9 = Managers.manager6.method77();
                     Helper112 var45 = var8;
                     int var50 = var9;
                     var45.setValue83(var50);
                     SingleplayerManager var46 = Managers.singleplayerManager;
                     Packet var52 = var1.getPacket417();
                     var46.setValue612(var52);
                     Helper112 var47 = var8;
                     int var53 = var9;
                     var47.setValue199(var53);
                     var1.cancel();
                  }
               }
            }
         }
      }
   }

   public boolean isFlag415() {
      if (this.config1.getValue()) {
         if (MINECRAFTCLIENT.player == null) {
            return false;
         }

         if (!method499(Managers.manager6.getItemStack631())) {
            return false;
         }

         if (MINECRAFTCLIENT.player.getAttackCooldownProgress(0.0F) >= 1.0F) {
            BlockPos var10 = BlockPos.ORIGIN;
            ClientPlayNetworkHandler var29 = MINECRAFTCLIENT.player.networkHandler;
            Hand var3 = Hand.MAIN_HAND;
            Vec3d var5 = Vec3d.ZERO;
            Direction var6 = Direction.DOWN;
            BlockPos var7 = var10;
            BlockHitResult var4 = new BlockHitResult(var5, var6, var7, false);
            PlayerInteractBlockC2SPacket var39 = new PlayerInteractBlockC2SPacket(var3, var4, 0);
            var29.sendPacket(var39);
            ClientPlayerEntity var31 = MINECRAFTCLIENT.player;
            Hand var40 = Hand.MAIN_HAND;
            var31.swingHand(var40);
            MINECRAFTCLIENT.player.resetLastAttackedTicks();
            ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).hookSetAttackCooldown(10);
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean method499(ItemStack var0) {
      if (var0 != null) {
         if (!(var0.getItem() instanceof SwordItem)) {
            return false;
         }

         ComponentType<NbtComponent> var2 = DataComponentTypes.CUSTOM_DATA;
         NbtComponent var5 = var0.get(var2);
         boolean var17;
         if (var5 != null) {
            if (var5.toString().contains("\"VB|Protocol1_21_11To1_21_9|id\":1302")) {
               var17 = true;
            } else {
               var17 = false;
            }
         } else {
            var17 = false;
         }

         return var17;
      } else {
         return false;
      }
   }

   static {
      Identifier[] var10 = new Identifier[6];
      Identifier var25 = Identifier.of("minecraft", "item/wooden_spear");
      var10[0] = var25;
      Identifier var28 = Identifier.of("minecraft", "item/stone_spear");
      var10[1] = var28;
      Identifier var31 = Identifier.of("minecraft", "item/iron_spear");
      var10[2] = var31;
      Identifier var34 = Identifier.of("minecraft", "item/golden_spear");
      var10[3] = var34;
      Identifier var37 = Identifier.of("minecraft", "item/diamond_spear");
      var10[4] = var37;
      Identifier var40 = Identifier.of("minecraft", "item/netherite_spear");
      var10[5] = var40;
      ARRAY = var10;
      Identifier[] var12 = new Identifier[6];
      Identifier var43 = Identifier.of("minecraft", "item/wooden_spear_in_hand");
      var12[0] = var43;
      Identifier var46 = Identifier.of("minecraft", "item/stone_spear_in_hand");
      var12[1] = var46;
      Identifier var49 = Identifier.of("minecraft", "item/iron_spear_in_hand");
      var12[2] = var49;
      Identifier var52 = Identifier.of("minecraft", "item/golden_spear_in_hand");
      var12[3] = var52;
      Identifier var55 = Identifier.of("minecraft", "item/diamond_spear_in_hand");
      var12[4] = var55;
      Identifier var58 = Identifier.of("minecraft", "item/netherite_spear_in_hand");
      var12[5] = var58;
      ARRAY9 = var12;
   }
}
