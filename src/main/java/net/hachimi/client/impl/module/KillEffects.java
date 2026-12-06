package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.util.Helper71;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.particle.FireworksSparkParticle.Explosion;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.Vec3d;

public class KillEffects extends Toggle {
   private final Map<Entity, Long> map;
   private final ConcurrentLinkedQueue<Helper71> concurrentLinkedQueue;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Integer> config8;
   Config<Boolean> config9;
   Config<Color> config10;
   Config<Float> config11;

   public KillEffects() {
      super("KillEffects", "Adds effects to player deaths", COMBATMISCEnum.RENDER);
      ConcurrentHashMap var22 = new ConcurrentHashMap();
      this.map = var22;
      ConcurrentLinkedQueue var23 = new ConcurrentLinkedQueue();
      this.concurrentLinkedQueue = var23;
      Boolean var91 = true;
      BooleanConfig var42 = new BooleanConfig("IgnoreSelf", "Dont adds effects when you die", var91);
      Config var25 = this.register(var42);
      this.config1 = var25;
      Boolean var95 = true;
      BooleanConfig var43 = new BooleanConfig("OnlyAttacked", "Only adds effects to attacked player's death", var95);
      Config var27 = this.register(var43);
      this.config2 = var27;
      Boolean var99 = true;
      BooleanConfig var44 = new BooleanConfig("Firework", "Explodes a firework at the player's death", var99);
      Config var29 = this.register(var44);
      this.config6 = var29;
      Boolean var103 = true;
      BooleanConfig var45 = new BooleanConfig("Lightning", "Summon lightning at the player's death", var103);
      Config var31 = this.register(var45);
      this.config7 = var31;
      Integer var107 = 1;
      Integer var122 = 1;
      Integer var127 = 5;
      NumberConfig var46 = new NumberConfig<>("Strikes", "The number of lightning strikes", var107, var122, var127, () -> this.config7.getValue());
      Config var33 = this.register(var46);
      this.config8 = var33;
      Boolean var110 = true;
      BooleanConfig var47 = new BooleanConfig("Hive", "", var110);
      Config var35 = this.register(var47);
      this.config9 = var35;
      Color var112 = Color.WHITE;
      ColorConfig var48 = new ColorConfig("HiveColor", "", var112, true, false, () -> this.config9.getValue());
      Config var37 = this.register(var48);
      this.config10 = var37;
      Float var116 = 0.1F;
      Float var126 = 0.7F;
      Float var130 = 1.0F;
      NumberConfig var49 = new NumberConfig<>("HiveDuration", "The duration of the hive", var116, var126, var130, () -> this.config9.getValue());
      Config var39 = this.register(var49);
      this.config11 = var39;
   }

   @Override
   public void onDisable() {
      this.concurrentLinkedQueue.clear();
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.config9.getValue() && var1.helper6 != null) {
         Iterator var4 = this.concurrentLinkedQueue.iterator();

         while (var4.hasNext()) {
            Helper71 var5 = (Helper71)var4.next();
            var5.setValue1663(var1);
            if (var5.isFlag1662()) {
               var4.remove();
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player != null) {
            LivingEntity var9;
            if (this.config1.getValue()) {
               LivingEntity var22 = var1.getLivingEntity372();
               ClientPlayerEntity var61 = MINECRAFTCLIENT.player;
               if (var22 == var61) {
                  return;
               }

               MinecraftClient2TickPostEvent var23 = var1;
               LivingEntity var24 = var23.getLivingEntity372();
               var9 = var24;
               LivingEntity var25 = var9;
               boolean var26 = var25 instanceof PlayerEntity;
               if (!var26) {
                  return;
               }
            } else {
               MinecraftClient2TickPostEvent var110 = var1;
               LivingEntity var111 = var110.getLivingEntity372();
               var9 = var111;
               LivingEntity var112 = var9;
               boolean var113 = var112 instanceof PlayerEntity;
               if (!var113) {
                  return;
               }
            }

            PlayerEntity var10;
            label55: {
               label54: {
                  label69: {
                     var10 = (PlayerEntity)var9;
                     if (this.config2.getValue()) {
                        PlayerEntity var62 = var10;
                        if (!this.method576(var62)) {
                           return;
                        }

                        KillEffects var36 = this;
                        Config var37 = var36.config7;
                        Object var38 = var37.getValue();
                        Boolean var39 = (Boolean)var38;
                        boolean var40 = var39;
                        if (!var40) {
                           break label69;
                        }
                     } else {
                        KillEffects var114 = this;
                        Config var115 = var114.config7;
                        Object var116 = var115.getValue();
                        Boolean var117 = (Boolean)var116;
                        boolean var118 = var117;
                        if (!var118) {
                           break label69;
                        }
                     }

                     int var11 = 0;

                     while (true) {
                        int var42 = var11;
                        int var67 = this.config8.getValue();
                        if (var42 >= var67) {
                           KillEffects var43 = this;
                           Config var44 = var43.config6;
                           Object var45 = var44.getValue();
                           Boolean var46 = (Boolean)var45;
                           boolean var47 = var46;
                           if (!var47) {
                              break label55;
                           }
                           break label54;
                        }

                        EntityType var77 = EntityType.LIGHTNING_BOLT;
                        ClientWorld var82 = MINECRAFTCLIENT.world;
                        LightningEntity var57 = new LightningEntity(var77, var82);
                        LightningEntity var12 = var57;
                        LightningEntity var58 = var12;
                        double var74 = var10.getX();
                        double var84 = var10.getY();
                        double var100 = var10.getZ();
                        var58.setPos(var74, var84, var100);
                        ClientWorld var60 = MINECRAFTCLIENT.world;
                        LightningEntity var76 = var12;
                        var60.addEntity(var76);
                        var11++;
                     }
                  }

                  KillEffects var119 = this;
                  Config var120 = var119.config6;
                  Object var121 = var120.getValue();
                  Boolean var122 = (Boolean)var121;
                  boolean var123 = var122;
                  if (!var123) {
                     break label55;
                  }
               }

               double var69 = var10.getX();
               double var78 = var10.getY();
               double var90 = var10.getZ();
               this.method381(var69, var78, var90);
            }

            if (this.config9.getValue()) {
               ConcurrentLinkedQueue var55 = this.concurrentLinkedQueue;
               double var93 = var10.getX();
               double var106 = var10.getY();
               double var108 = var10.getZ();
               Vec3d var80 = new Vec3d(var93, var106, var108);
               Color var89 = this.config10.getValue();
               float var105 = this.config11.getValue();
               long var97 = (long)(1000.0F * var105);
               Helper71 var71 = new Helper71(var80, var89, var97);
               Helper71 var72 = var71.getHelper711664();
               boolean var56 = var55.add(var72);
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player != null) {
            if (var1.getPacket417() instanceof EntityDamageS2CPacket var6) {
               int var18 = var6.sourceCauseId();
               int var31 = MINECRAFTCLIENT.player.getId();
               if (var18 == var31) {
                  boolean var22 = this.map.entrySet().removeIf(var0 -> {
                     long var1x = System.currentTimeMillis();
                     long var10 = var0.getValue();
                     boolean var7;
                     if (var1x - var10 > 5000L) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     return var7;
                  });
                  ClientWorld var24 = MINECRAFTCLIENT.world;
                  int var34 = var6.entityId();
                  Entity var37 = var24.getEntityById(var34);
                  if (var37 != null) {
                     Map var28 = this.map;
                     Entity var35 = var37;
                     Long var36 = System.currentTimeMillis();
                     Object var29 = var28.put(var35, var36);
                  }
               }
            }
         }
      }
   }

   private void method381(double var1, double var3, double var5) {
      for (int var23 = -4; var23 <= 4; var23++) {
         for (int var24 = -4; var24 <= 4; var24++) {
            for (int var25 = -4; var25 <= 4; var25++) {
               double var40 = var24;
               double var81 = RANDOM.nextDouble();
               double var118 = RANDOM.nextDouble();
               double var85 = (var81 - var118) * 0.5;
               double var26 = var40 + var85;
               double var45 = var23;
               double var88 = RANDOM.nextDouble();
               double var123 = RANDOM.nextDouble();
               double var92 = (var88 - var123) * 0.5;
               double var28 = var45 + var92;
               double var50 = var25;
               double var95 = RANDOM.nextDouble();
               double var128 = RANDOM.nextDouble();
               double var99 = (var95 - var128) * 0.5;
               double var30 = var50 + var99;
               double var54 = var26;
               double var101 = var26;
               double var56 = var54 * var101;
               double var103 = var28;
               double var132 = var28;
               double var105 = var103 * var132;
               double var58 = var56 + var105;
               double var107 = var30;
               double var134 = var30;
               double var109 = var107 * var134;
               double var64 = Math.sqrt(var58 + var109) / 0.5;
               double var116 = RANDOM.nextGaussian() * 0.05;
               double var32 = var64 + var116;
               if (Math.abs(var32) < 1.0E-6) {
                  continue;
               }
               double var15 = var26;
               double var17 = var32;
               double var138 = var15 / var17;
               double var140 = var28;
               double var19 = var32;
               double var142 = var140 / var19;
               double var144 = var30;
               double var21 = var32;
               double var146 = var144 / var21;
               this.method1661(var1, var3, var5, var138, var142, var146);
               if (var23 != -4 && var23 != 4 && var24 != -4 && var24 != 4) {
                  var25 += 7;
               }
            }
         }
      }
   }

   private void method1661(double var1, double var3, double var5, double var7, double var9, double var11) {
      if (MINECRAFTCLIENT.particleManager != null) {
         if (MINECRAFTCLIENT.world != null) {
            ParticleManager var32 = MINECRAFTCLIENT.particleManager;
            SimpleParticleType var14 = ParticleTypes.FIREWORK;
            if (var32.addParticle(var14, var1, var3, var5, var7, var9, var11) instanceof Explosion var27) {
               var27.setTrail(false);
               var27.setFlicker(false);
               Explosion var38 = var27;
               int var43 = Settings.getSettingsModule836().getInteger841();
               var38.setColor(var43);
            }
         }
      }
   }

   private boolean method576(Entity var1) {
      Long var5 = this.map.get(var1);
      boolean var15;
      if (var5 != null) {
         long var10 = System.currentTimeMillis();
         long var16 = var5;
         if (var10 - var16 < 5000L) {
            var15 = true;
         } else {
            var15 = false;
         }
      } else {
         var15 = false;
      }

      return var15;
   }
}
