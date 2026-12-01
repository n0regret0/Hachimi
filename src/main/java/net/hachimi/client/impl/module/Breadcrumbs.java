package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.model.Data27;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.ClientWorldRemoveEntityEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper9;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Breadcrumbs extends Toggle {
   private final Map<Integer, List<Data27>> map;
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Integer> config6;
   Config<Float> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;

   public Breadcrumbs() {
      super("Breadcrumbs", "Renders a line connecting all previous positions", COMBATMISCEnum.RENDER);
      ConcurrentHashMap var21 = new ConcurrentHashMap();
      this.map = var21;
      Boolean var99 = true;
      BooleanConfig var42 = new BooleanConfig("Infinite", "Renders breadcrumbs for all positions since toggle", var99);
      Config var23 = this.register(var42);
      this.config1 = var23;
      Float var103 = 1.0F;
      Float var134 = 2.0F;
      Float var146 = 100.0F;
      NumberConfig var43 = new NumberConfig<>("MaxPosition", "The maximum time for a given position", var103, var134, var146);
      Config var25 = this.register(var43);
      this.config2 = var25;
      Integer var107 = 0;
      Integer var137 = 1000;
      Integer var148 = 5000;
      NumberConfig var44 = new NumberConfig<>("Fade-Time", "Timer for the fade", var107, var137, var148);
      Config var27 = this.register(var44);
      this.config6 = var27;
      Float var111 = 1.0F;
      Float var140 = 1.0F;
      Float var150 = 5.0F;
      NumberConfig var45 = new NumberConfig<>("Width", "The line width of the path", var111, var140, var150);
      Config var29 = this.register(var45);
      this.config7 = var29;
      Boolean var115 = true;
      BooleanConfig var46 = new BooleanConfig("Self", "Renders breadcrumbs on player", var115);
      Config var31 = this.register(var46);
      this.config8 = var31;
      Boolean var119 = false;
      BooleanConfig var47 = new BooleanConfig("Players", "Renders breadcrumbs on other players", var119);
      Config var33 = this.register(var47);
      this.config9 = var33;
      Boolean var123 = false;
      BooleanConfig var48 = new BooleanConfig("Pearls", "Renders breadcrumbs on thrown pearls", var123);
      Config var35 = this.register(var48);
      this.config10 = var35;
      Boolean var127 = false;
      BooleanConfig var49 = new BooleanConfig("Arrows", "Renders breadcrumbs on arrows", var127);
      Config var37 = this.register(var49);
      this.config11 = var37;
      Boolean var131 = false;
      BooleanConfig var50 = new BooleanConfig("XPBottles", "Renders breadcrumbs on thrown experience bottles", var131);
      Config var39 = this.register(var50);
      this.config12 = var39;
   }

   @Override
   public void onDisable() {
      this.map.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.world != null) {
         for (Entity var106 : MINECRAFTCLIENT.world.getEntities()) {
            Entity var82 = var106;
            if (this.method576(var82)) {
               Entity var58 = var106;
               float var85 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
               Vec3d var107 = Helper9.method128(var58, var85);
               Map var61 = this.map;
               Integer var88 = var106.getId();
               if (var61.containsKey(var88)) {
                  Map var64 = this.map;
                  Integer var91 = var106.getId();
                  List var66 = (List)var64.get(var91);
                  Vec3d var5 = var107;
                  long var6 = System.currentTimeMillis();
                  Data27 var92 = new Data27(var5, var6);
                  boolean var67 = var66.add(var92);
               } else {
                  CopyOnWriteArrayList var68 = new CopyOnWriteArrayList();
                  CopyOnWriteArrayList var108 = var68;
                  CopyOnWriteArrayList var69 = var108;
                  Vec3d var102 = var107;
                  long var103 = System.currentTimeMillis();
                  Data27 var93 = new Data27(var102, var103);
                  boolean var70 = var69.add(var93);
                  Map var72 = this.map;
                  Integer var96 = var106.getId();
                  CopyOnWriteArrayList var101 = var108;
                  Object var73 = var72.put(var96, var101);
               }
            }
         }

         if (!this.config1.getValue()) {
            for (Entry<Integer, List<Data27>> var9 : this.map.entrySet()) {
               for (Data27 var11 : var9.getValue()) {
                  long var42 = System.currentTimeMillis();
                  long var97 = var11.longVal();
                  float var46 = (float)(var42 - var97);
                  float var78 = this.config2.getValue() * 1000.0F;
                  if (var46 > var78) {
                     Map var49 = this.map;
                     Object var80 = var9.getKey();
                     List var51 = (List)var49.get(var80);
                     Data27 var81 = var11;
                     boolean var52 = var51.remove(var81);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientWorldRemoveEntityEvent(ClientWorldRemoveEntityEvent var1) {
      if (this.config1.getValue()) {
         Map var9 = this.map;
         Integer var13 = var1.getEntity350().getId();
         Object var10 = var9.remove(var13);
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (var1.helper6 != null) {
         Iterator var13 = this.map.entrySet().iterator();

         while (var13.hasNext()) {
            List var15 = (List)((Entry)var13.next()).getValue();
            int var16 = 1;

            while (true) {
               int var35 = var16;
               int var57 = var15.size();
               if (var35 >= var57) {
                  break;
               }

               if (var16 > 1) {
                  List var37 = var15;
                  int var60 = var16 - 1;
                  Vec3d var17 = ((Data27)var37.get(var60)).vec3d();
                  List var41 = var15;
                  int var61 = var16;
                  Data27 var18 = (Data27)var41.get(var61);
                  Vec3d var19 = var18.vec3d();
                  if (!this.config1.getValue()) {
                     long var65 = System.currentTimeMillis();
                     long var85 = var18.longVal();
                     float var69 = (float)(var65 - var85);
                     float var80 = this.config6.getValue().intValue();
                     float var71 = MathHelper.clamp(var69 / var80, 0.0F, 1.0F);
                     float var20 = 1.0F - var71;
                     Helper6 var56 = var1.helper6;
                     double var73 = var17.x;
                     double var89 = var17.y;
                     double var94 = var17.z;
                     double var99 = var19.x;
                     double var104 = var19.y;
                     double var109 = var19.z;
                     Settings var112 = Settings.getSettingsModule836();
                     int var122 = (int)(var20 * 255.0F);
                     Color var113 = var112.method840(var122);
                     double var128 = this.config7.getValue().floatValue();
                     var56.method104(var73, var89, var94, var99, var104, var109, var113, var128);
                  } else {
                     Helper6 var52 = var1.helper6;
                     double var63 = var17.x;
                     double var82 = var17.y;
                     double var91 = var17.z;
                     double var96 = var19.x;
                     double var101 = var19.y;
                     double var106 = var19.z;
                     Color var111 = Settings.getSettingsModule836().getColor368();
                     double var118 = this.config7.getValue().floatValue();
                     var52.method104(var63, var82, var91, var96, var101, var106, var111, var118);
                  }
               }

               var16++;
            }
         }
      }
   }

   public boolean method576(Entity var1) {
      if (var1 instanceof PlayerEntity) {
         boolean var16;
         if (!this.config9.getValue()) {
            ClientPlayerEntity var39 = MINECRAFTCLIENT.player;
            if (var1 == var39) {
               if (this.config8.getValue()) {
                  var16 = true;
               } else {
                  var16 = false;
               }
            } else {
               var16 = false;
            }
         } else {
            var16 = true;
         }

         return var16;
      } else {
         label75: {
            if (var1 instanceof EnderPearlEntity) {
               if (this.config10.getValue()) {
                  return true;
               }

               Entity var24 = var1;
               boolean var25 = var24 instanceof ArrowEntity;
               if (!var25) {
                  break label75;
               }
            } else {
               Entity var40 = var1;
               boolean var41 = var40 instanceof ArrowEntity;
               if (!var41) {
                  break label75;
               }
            }

            if (this.config11.getValue()) {
               return true;
            }

            Entity var31 = var1;
            boolean var32 = var31 instanceof ExperienceBottleEntity;
            if (!var32) {
               return false;
            }

            return this.config12.getValue();
         }

         Entity var42 = var1;
         boolean var43 = var42 instanceof ExperienceBottleEntity;
         return !var43 ? false : this.config12.getValue();
      }
   }
}
