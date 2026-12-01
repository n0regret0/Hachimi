package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.GAMMALIGHTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.LightmapTextureManagerUpdateEvent;
import net.hachimi.client.impl.event.LightmapTextureManagerUpdateEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;

public class Fullbright extends Toggle {
   Config<GAMMALIGHTEnum> config1;
   Config<Color> config2;

   public Fullbright() {
      super("Fullbright", "Brightens the world", COMBATMISCEnum.RENDER);
      GAMMALIGHTEnum var34 = GAMMALIGHTEnum.GAMMA;
      GAMMALIGHTEnum[] var38 = GAMMALIGHTEnum.values();
      EnumConfig var20 = new EnumConfig<>("Mode", "Mode for world brightness", var34, var38);
      Config var15 = this.register(var20);
      this.config1 = var15;
      Color var37 = Color.WHITE;
      ColorConfig var21 = new ColorConfig("LightColor", "The color of the light", var37, false, false, () -> {
         Object var4 = this.config1.getValue();
         GAMMALIGHTEnum var2 = GAMMALIGHTEnum.LIGHT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var17 = this.register(var21);
      this.config2 = var17;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         Object var11 = this.config1.getValue();
         GAMMALIGHTEnum var2 = GAMMALIGHTEnum.POTION;
         if (var11 == var2) {
            ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
            RegistryEntry var3 = StatusEffects.NIGHT_VISION;
            StatusEffectInstance var15 = new StatusEffectInstance(var3, -1, 0);
            boolean var14 = var13.addStatusEffect(var15);
         }
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         Object var8 = this.config1.getValue();
         GAMMALIGHTEnum var2 = GAMMALIGHTEnum.POTION;
         if (var8 == var2) {
            ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
            RegistryEntry var12 = StatusEffects.NIGHT_VISION;
            boolean var11 = var10.removeStatusEffect(var12);
         }
      }
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.onDisable();
      this.execute54();
   }

   @EventListener
   public void onLightmapTextureManagerUpdateEvent2(LightmapTextureManagerUpdateEvent2 var1) {
      Object var5 = this.config1.getValue();
      GAMMALIGHTEnum var3 = GAMMALIGHTEnum.GAMMA;
      if (var5 == var3) {
         var1.cancel();
         var1.setValue83(-1);
      }
   }

   @EventListener
   public void onLightmapTextureManagerUpdateEvent(LightmapTextureManagerUpdateEvent var1) {
      Object var9 = this.config1.getValue();
      GAMMALIGHTEnum var3 = GAMMALIGHTEnum.LIGHT;
      if (var9 == var3) {
         var1.cancel();
         Color var7 = this.config2.getValue();
         int var17 = var7.getBlue();
         int var18 = var7.getGreen();
         int var19 = var7.getRed();
         Color var16 = new Color(var17, var18, var19);
         var1.setValue354(var16);
      }
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Config var6 = this.config1;
         Config var15 = var1.getConfig97();
         if (var6 == var15) {
            StageEvent.EventStage var8 = var1.getStage();
            StageEvent.EventStage var16 = StageEvent.EventStage.POST;
            if (var8 == var16) {
               Object var11 = this.config1.getValue();
               GAMMALIGHTEnum var17 = GAMMALIGHTEnum.POTION;
               if (var11 != var17) {
                  ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
                  RegistryEntry var18 = StatusEffects.NIGHT_VISION;
                  boolean var14 = var13.removeStatusEffect(var18);
               }
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var10 = this.config1.getValue();
         GAMMALIGHTEnum var3 = GAMMALIGHTEnum.POTION;
         if (var10 == var3) {
            ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
            RegistryEntry var17 = StatusEffects.NIGHT_VISION;
            if (!var12.hasStatusEffect(var17)) {
               ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
               RegistryEntry var4 = StatusEffects.NIGHT_VISION;
               StatusEffectInstance var18 = new StatusEffectInstance(var4, -1, 0);
               boolean var16 = var15.addStatusEffect(var18);
            }
         }
      }
   }
}
