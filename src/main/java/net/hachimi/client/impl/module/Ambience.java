package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BiomeGetFoliageColorEvent;
import net.hachimi.client.impl.event.BiomeGetGrassColorAtEvent;
import net.hachimi.client.impl.event.BiomeGetWaterColorEvent;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.LightmapTextureManagerUpdateEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;

public class Ambience extends Toggle {
   private static Ambience ambienceModule;
   Config<Boolean> config1;
   Config<Color> config2;
   Config<Boolean> config6;
   Config<Color> config7;
   Config<Boolean> config8;
   Config<Color> config9;
   Config<Boolean> config10;
   Config<Color> config11;

   public Ambience() {
      super("Ambience", "Changes rendering of world", COMBATMISCEnum.RENDER);
      Boolean var90 = false;
      BooleanConfig var39 = new BooleanConfig("Light", "Colors the light", var90);
      Config var22 = this.register(var39);
      this.config1 = var22;
      Color var93 = Color.RED;
      ColorConfig var40 = new ColorConfig("LightColor", "The color of the light", var93, false, true, () -> this.config1.getValue());
      Config var24 = this.register(var40);
      this.config2 = var24;
      Boolean var97 = false;
      BooleanConfig var41 = new BooleanConfig("Grass", "Colors the grass", var97);
      Config var26 = this.register(var41);
      this.config6 = var26;
      Color var100 = Color.RED;
      ColorConfig var42 = new ColorConfig("GrassColor", "The color of the grass", var100, false, true, () -> this.config6.getValue());
      Config var28 = this.register(var42);
      this.config7 = var28;
      Boolean var104 = false;
      BooleanConfig var43 = new BooleanConfig("Foliage", "Colors the foliage", var104);
      Config var30 = this.register(var43);
      this.config8 = var30;
      Color var107 = Color.RED;
      ColorConfig var44 = new ColorConfig("FoliageColor", "The color of the foliage", var107, false, true, () -> this.config8.getValue());
      Config var32 = this.register(var44);
      this.config9 = var32;
      Boolean var111 = false;
      BooleanConfig var45 = new BooleanConfig("Water", "Colors the water", var111);
      Config var34 = this.register(var45);
      this.config10 = var34;
      Color var114 = Color.RED;
      ColorConfig var46 = new ColorConfig("WaterColor", "The color of the water", var114, false, true, () -> this.config10.getValue());
      Config var36 = this.register(var46);
      this.config11 = var36;
      ambienceModule = this;
   }

   public static Ambience getAmbienceModule1613() {
      return ambienceModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.world != null) {
         MINECRAFTCLIENT.worldRenderer.reload();
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.world != null) {
         MINECRAFTCLIENT.worldRenderer.reload();
      }
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      if (MINECRAFTCLIENT.world != null && var1.getConfig97().getContainer() == this) {
         Config var9 = var1.getConfig97();
         Config var17 = this.config1;
         if (var9 == var17) {
            Config var11 = var1.getConfig97();
            Config var19 = this.config2;
            if (var11 == var19) {
               return;
            }

            BlockListConfigAddEvent var12 = var1;
            StageEvent.EventStage var13 = var12.getStage();
            StageEvent.EventStage var20 = StageEvent.EventStage.POST;
            if (var13 != var20) {
               return;
            }
         } else {
            BlockListConfigAddEvent var21 = var1;
            StageEvent.EventStage var22 = var21.getStage();
            StageEvent.EventStage var23 = StageEvent.EventStage.POST;
            if (var22 != var23) {
               return;
            }
         }

         MINECRAFTCLIENT.worldRenderer.reload();
      }
   }

   @EventListener
   public void onLightmapTextureManagerUpdateEvent(LightmapTextureManagerUpdateEvent var1) {
      if (this.config1.getValue()) {
         var1.cancel();
         Color var12 = this.config2.getValue();
         var1.setValue354(var12);
      }
   }

   @EventListener
   public void onBiomeGetGrassColorAtEvent(BiomeGetGrassColorAtEvent var1) {
      if (this.config6.getValue()) {
         var1.cancel();
         Color var12 = this.config7.getValue();
         var1.setValue354(var12);
      }
   }

   @EventListener
   public void onBiomeGetFoliageColorEvent(BiomeGetFoliageColorEvent var1) {
      if (this.config8.getValue()) {
         var1.cancel();
         Color var12 = this.config9.getValue();
         var1.setValue354(var12);
      }
   }

   @EventListener
   public void onBiomeGetWaterColorEvent(BiomeGetWaterColorEvent var1) {
      if (this.config10.getValue()) {
         var1.cancel();
         Color var12 = this.config11.getValue();
         var1.setValue354(var12);
      }
   }
}
