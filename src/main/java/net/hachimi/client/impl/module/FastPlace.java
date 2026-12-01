package net.hachimi.client.impl.module;

import java.util.List;
import java.util.concurrent.TimeUnit;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.WHITELISTBLACKLISTEnum2;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.Helper146;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;

public class FastPlace extends Toggle {
   Config<WHITELISTBLACKLISTEnum2> config1;
   Config<Integer> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<List<Item>> config8;
   Config<List<Item>> config9;
   private final Helper98 helper98;

   public FastPlace() {
      super("FastPlace", "Place items and blocks faster", COMBATMISCEnum.PLAYER);
      WHITELISTBLACKLISTEnum2 var72 = WHITELISTBLACKLISTEnum2.WHITELIST;
      WHITELISTBLACKLISTEnum2[] var93 = WHITELISTBLACKLISTEnum2.values();
      EnumConfig var34 = new EnumConfig<>("Selection", "The selection of items to apply fast placements", var72, var93);
      Config var20 = this.register(var34);
      this.config1 = var20;
      Integer var76 = 0;
      Integer var96 = 1;
      Integer var103 = 4;
      NumberConfig var35 = new NumberConfig<>("Delay", "Fast place click delay", var76, var96, var103);
      Config var22 = this.register(var35);
      this.config2 = var22;
      Float var80 = 0.0F;
      Float var99 = 0.0F;
      Float var105 = 1.0F;
      NumberConfig var36 = new NumberConfig<>("StartDelay", "Fast place start delay", var80, var99, var105);
      Config var24 = this.register(var36);
      this.config6 = var24;
      Boolean var84 = false;
      BooleanConfig var37 = new BooleanConfig("GhostFix", "Fixes item ghosting issue on some servers", var84);
      Config var26 = this.register(var37);
      this.config7 = var26;
      Item[] var88 = new Item[3];
      Item var10 = Items.EXPERIENCE_BOTTLE;
      var88[0] = var10;
      Item var111 = Items.SNOWBALL;
      var88[1] = var111;
      Item var112 = Items.EGG;
      var88[2] = var112;
      ItemListConfig var38 = new ItemListConfig("Whitelist", "Valid item whitelist", var88);
      Config var28 = this.register(var38);
      this.config8 = var28;
      Item[] var92 = new Item[2];
      Item var113 = Items.ENDER_PEARL;
      var92[0] = var113;
      Item var114 = Items.ENDER_EYE;
      var92[1] = var114;
      ItemListConfig var39 = new ItemListConfig("Blacklist", "Valid item blacklist", var92);
      Config var30 = this.register(var39);
      this.config9 = var30;
      Helper98 var31 = new Helper98();
      this.helper98 = var31;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3) {
         if (!MINECRAFTCLIENT.options.useKey.isPressed()) {
            this.helper98.execute1919();
         } else {
            Helper98 var13 = this.helper98;
            Number var31 = this.config6.getValue();
            TimeUnit var4 = TimeUnit.SECONDS;
            if (var13.method1913(var31, var4)) {
               int var17 = ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).hookGetItemUseCooldown();
               int var36 = this.config2.getValue();
               if (var17 > var36) {
                  ItemStack var39 = MINECRAFTCLIENT.player.getMainHandStack();
                  if (this.method499(var39)) {
                     if (this.config7.getValue()) {
                        Managers.singleplayerManager.setValue614(var0 -> {
                           Hand var7 = MINECRAFTCLIENT.player.getActiveHand();
                           float var9 = MINECRAFTCLIENT.player.getYaw();
                           float var11 = MINECRAFTCLIENT.player.getPitch();
                           return new PlayerInteractItemC2SPacket(var7, var0, var9, var11);
                        });
                     }

                     MinecraftClientAccessor var27 = (MinecraftClientAccessor)(Object)MINECRAFTCLIENT;
                     int var45 = this.config2.getValue();
                     var27.hookSetItemUseCooldown(var45);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof PlayerInteractBlockC2SPacket var5 && this.config7.getValue() && !var1.isFlag84()) {
               ClientPlayerEntity var31 = MINECRAFTCLIENT.player;
               Hand var36 = var5.getHand();
               ItemStack var32 = var31.getStackInHand(var36);
               if (this.method499(var32)) {
                  ClientWorld var26 = MINECRAFTCLIENT.world;
                  BlockPos var35 = var5.getBlockHitResult().getBlockPos();
                  if (!Helper146.method2191(var26.getBlockState(var35))) {
                     var1.cancel();
                  }
               }
            }
         }
      }
   }

   private boolean method499(ItemStack var1) {
      return switch ((WHITELISTBLACKLISTEnum2)this.config1.getValue()) {
         case WHITELIST -> {
            ItemListConfig var12 = (ItemListConfig)this.config8;
            Item var19 = var1.getItem();
            yield var12.contains(var19);
         }
         case BLACKLIST -> {
            ItemListConfig var15 = (ItemListConfig)this.config9;
            Item var21 = var1.getItem();
            if (!var15.contains(var21)) {
               yield true;
            } else {
               yield false;
            }
         }
         case ALL -> true;
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var9 = new MatchException((String)var3, (Throwable)var4);
            throw var9;
         }
      };
   }
}
