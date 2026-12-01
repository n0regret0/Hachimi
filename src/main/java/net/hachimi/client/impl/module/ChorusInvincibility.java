package net.hachimi.client.impl.module;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.ItemFinishUsingEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper104;
import net.hachimi.client.util.Helper107;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class ChorusInvincibility extends Toggle {
   private static ChorusInvincibility chorusInvincibilityModul;
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<Integer> config7;
   private boolean flag;
   private final Interface31 interface31;

   public ChorusInvincibility() {
      super("ChorusInvincibility", "Automatically uses chorus during invincibility frames", COMBATMISCEnum.EXPLOITS);
      Boolean var56 = false;
      BooleanConfig var29 = new BooleanConfig("CheckHealth", "Checks health when joining game", var56);
      Config var19 = this.register(var29);
      this.config1 = var19;
      Float var60 = 1.0F;
      Float var71 = 20.0F;
      Float var76 = 20.0F;
      NumberConfig var30 = new NumberConfig<>("Health", "The health to use chorus", var60, var71, var76, () -> this.config1.getValue());
      Config var21 = this.register(var30);
      this.config2 = var21;
      Boolean var64 = false;
      BooleanConfig var31 = new BooleanConfig("CheckTotems", "Checks totems when joining game", var64);
      Config var23 = this.register(var31);
      this.config6 = var23;
      Integer var68 = 0;
      Integer var75 = 0;
      Integer var78 = 5;
      NumberConfig var32 = new NumberConfig<>("Totems", "The totems to use chorus", var68, var75, var78, () -> this.config6.getValue());
      Config var25 = this.register(var32);
      this.config7 = var25;
      Helper98 var26 = new Helper98();
      this.interface31 = var26;
      chorusInvincibilityModul = this;
   }

   public static ChorusInvincibility method1258() {
      return chorusInvincibilityModul;
   }

   @Override
   public void onDisable() {
      this.flag = false;
      MINECRAFTCLIENT.options.useKey.setPressed(false);
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      if (this.isFlag87()) {
         this.flag = true;
         this.interface31.execute1919();
         AutoAnchor.getAutoAnchorModule995().execute53();
         AutoCrystal.getAutoCrystalModule1001().execute53();
         AutoTrap.getAutoTrapModule1139().execute53();
         CrawlTrap.getCrawlTrapModule1177().execute53();
         AutoXP.getAutoXPModule1164().execute53();
         SelfTrap.getSelfTrapModule1216().execute53();
         Surround.getSurroundModule1220().execute53();
         AutoMine.getAutoMineModule1127().execute53();
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var7 == var3 && this.flag) {
         Interface31 var11 = this.interface31;
         Integer var29 = 5000;
         if (!var11.method1912(var29)) {
            int var4 = -1;

            for (int var5 = 0; var5 < 9; var5++) {
               PlayerInventory var23 = MINECRAFTCLIENT.player.getInventory();
               int var34 = var5;
               Item var26 = var23.getStack(var34).getItem();
               Item var35 = Items.CHORUS_FRUIT;
               if (var26 == var35) {
                  var4 = var5;
               }
            }

            if (var4 != -1) {
               Manager6 var17 = Managers.manager6;
               int var32 = var4;
               var17.setValue624(var32);
               MINECRAFTCLIENT.options.useKey.setPressed(true);
            }
         }
      }
   }

   @EventListener
   public void onItemFinishUsingEvent(ItemFinishUsingEvent var1) {
      if (this.flag) {
         Item var7 = var1.getItemStack370().getItem();
         Item var3 = Items.CHORUS_FRUIT;
         if (var7 == var3) {
            this.execute53();
         }
      }
   }

   private boolean isFlag87() {
      if (this.config1.getValue()) {
         float var7 = Helper107.method137();
         float var21 = this.config2.getValue();
         if (var7 > var21) {
            return false;
         }

         ChorusInvincibility var9 = this;
         Config var10 = var9.config6;
         Object var11 = var10.getValue();
         Boolean var12 = (Boolean)var11;
         boolean var13 = var12;
         if (!var13) {
            return true;
         }
      } else {
         ChorusInvincibility var27 = this;
         Config var28 = var27.config6;
         Object var29 = var28.getValue();
         Boolean var30 = (Boolean)var29;
         boolean var31 = var30;
         if (!var31) {
            return true;
         }
      }

      int var15 = Helper104.method906(Items.TOTEM_OF_UNDYING);
      int var26 = this.config7.getValue();
      boolean var17;
      if (var15 <= var26) {
         var17 = true;
      } else {
         var17 = false;
      }

      return var17;
   }

   public boolean isFlag415() {
      return this.flag;
   }
}
