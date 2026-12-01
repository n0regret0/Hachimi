package net.hachimi.client.impl.module;

import java.util.Set;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.EmperiumSpawnmasonsEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.PlayerListEntryGetSkinTexturesEvent;
import net.hachimi.client.mixin.GameOptionsAccessor;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.util.Identifier;

public class Capes extends Toggle {
   public static Capes capesModule;
   public Config<EmperiumSpawnmasonsEnum> config1;
   Config<Boolean> config2;
   private boolean flag;

   public Capes() {
      super("Capes", "Shows player capes", COMBATMISCEnum.CLIENT);
      EmperiumSpawnmasonsEnum var34 = EmperiumSpawnmasonsEnum.OFF;
      EmperiumSpawnmasonsEnum[] var39 = EmperiumSpawnmasonsEnum.values();
      EnumConfig var20 = new EnumConfig<>("Cape", "Select cape style", var34, var39);
      Config var15 = this.register(var20);
      this.config1 = var15;
      Boolean var38 = true;
      BooleanConfig var21 = new BooleanConfig("Optifine", "Shows optifine capes", var38);
      Config var17 = this.register(var21);
      this.config2 = var17;
      this.execute52();
      capesModule = this;
   }

   @Override
   protected void execute54() {
      if (MINECRAFTCLIENT.options != null) {
         Set var10 = ((GameOptionsAccessor)(Object)MINECRAFTCLIENT.options).getPlayerModelParts();
         PlayerModelPart var3 = PlayerModelPart.CAPE;
         boolean var11 = var10.contains(var3);
         this.flag = var11;
         GameOptions var7 = MINECRAFTCLIENT.options;
         PlayerModelPart var12 = PlayerModelPart.CAPE;
         var7.togglePlayerModelPart(var12, true);
      }
   }

   @Override
   protected void onDisable() {
      if (MINECRAFTCLIENT.options != null) {
         GameOptions var6 = MINECRAFTCLIENT.options;
         PlayerModelPart var2 = PlayerModelPart.CAPE;
         boolean var7 = this.flag;
         var6.togglePlayerModelPart(var2, var7);
      }
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.execute54();
   }

   @EventListener
   public void onPlayerListEntryGetSkinTexturesEvent(PlayerListEntryGetSkinTexturesEvent var1) {
      Object var7 = this.config1.getValue();
      EmperiumSpawnmasonsEnum var3 = EmperiumSpawnmasonsEnum.OFF;
      boolean var21;
      if (var7 != var3) {
         var21 = true;
      } else {
         var21 = false;
      }

      boolean var4 = var21;
      if (!this.config2.getValue()) {
         if (!var4) {
            return;
         }

         PlayerListEntryGetSkinTexturesEvent var14 = var1;
         var14.cancel();
         PlayerListEntryGetSkinTexturesEvent var15 = var1;
         Capes var22 = this;
         Config var23 = var22.config2;
         Object var24 = var23.getValue();
         Boolean var25 = (Boolean)var24;
         boolean var26 = var25;
         var15.setValue85(var26);
         boolean var16 = var4;
         if (!var16) {
            return;
         }
      } else {
         PlayerListEntryGetSkinTexturesEvent var32 = var1;
         var32.cancel();
         PlayerListEntryGetSkinTexturesEvent var33 = var1;
         Capes var35 = this;
         Config var36 = var35.config2;
         Object var37 = var36.getValue();
         Boolean var38 = (Boolean)var37;
         boolean var39 = var38;
         var33.setValue85(var39);
         boolean var34 = var4;
         if (!var34) {
            return;
         }
      }

      EmperiumSpawnmasonsEnum var30 = this.config1.getValue();
      Identifier var5 = this.method794(var30);
      if (var5 != null) {
         Identifier var31 = var5;
         var1.setValue409(var31);
      }
   }

   private Identifier method794(EmperiumSpawnmasonsEnum var1) {
      EmperiumSpawnmasonsEnum var3 = EmperiumSpawnmasonsEnum.OFF;
      if (var1 == var3) {
         return null;
      }

      String var12 = "textures/cape/" + var1.getString795() + ".png";
      return Identifier.of("hachimiclient", var12);
   }
}
