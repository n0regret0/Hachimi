package net.hachimi.client.impl.module;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientWorldRemoveEntityEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.mixin.StatusEffectInstanceAccessor;
import net.hachimi.client.util.Helper137;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class PotionTracker extends Toggle {
   private static PotionTracker potionTrackerModule;
   public static final Map<Integer, Iterable<StatusEffectInstance>> MAP;
   private static final DecimalFormat DECIMALFORMAT;
   public final Config<Boolean> config1;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Map<Entity, List<StatusEffectInstance>> map;
   public static final Map<Integer, Iterable<StatusEffectInstance>> MAP7;
   public final Map<Entity, List<StatusEffectInstance>> map8;

   public PotionTracker() {
      super("PotionTracker", "Prediction of thrown potion effects", COMBATMISCEnum.MISC);
      Boolean var48 = true;
      BooleanConfig var27 = new BooleanConfig("Radar", "Show potion duration on TextRadar", var48);
      Config var17 = this.register(var27);
      this.config1 = var17;
      Boolean var52 = true;
      BooleanConfig var28 = new BooleanConfig("Nametags", "Show potion duration on Nametags", var52);
      Config var19 = this.register(var28);
      this.config2 = var19;
      Boolean var56 = true;
      BooleanConfig var29 = new BooleanConfig("VersionFix", "On 1.21.6+", var56, () -> true);
      Config var21 = this.register(var29);
      this.config6 = var21;
      ConcurrentHashMap var22 = new ConcurrentHashMap();
      this.map = var22;
      Map var24 = this.map;
      this.map8 = var24;
      potionTrackerModule = this;
   }

   public static PotionTracker getPotionTrackerModule1336() {
      return potionTrackerModule;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var11 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var11 == var3) {
         if (MINECRAFTCLIENT.world != null) {
            for (PlayerEntity var6 : MINECRAFTCLIENT.world.getPlayers()) {
               Item var25 = var6.getMainHandStack().getItem();
               Item var75 = Items.GLASS_BOTTLE;
               if (var25 == var75) {
                  Map<Integer, Iterable<StatusEffectInstance>> var26 = MAP;
                  Integer var78 = var6.getId();
                  Iterable<StatusEffectInstance> var7 = var26.get(var78);
                  if (var7 != null) {
                     for (StatusEffectInstance var9 : var7) {
                        if (!var9.getEffectType().value().isInstant()) {
                           Map<Entity, List<StatusEffectInstance>> var43 = this.map;
                           PlayerEntity var79 = var6;
                           ArrayList<StatusEffectInstance> var4 = new ArrayList<>();
                           List<StatusEffectInstance> var10 = var43.getOrDefault(var79, var4);
                           List<StatusEffectInstance> var46 = var10;
                           StatusEffectInstance var80 = var9;
                           boolean var47 = var46.add(var80);
                           Map<Entity, List<StatusEffectInstance>> var49 = this.map;
                           PlayerEntity var81 = var6;
                           List var90 = var10;
                           Object var50 = var49.put(var81, var90);
                        }
                     }
                  }
               }
            }

            MAP.clear();

            for (PlayerEntity var93 : MINECRAFTCLIENT.world.getPlayers()) {
               Item var63 = var93.getMainHandStack().getItem();
               Item var82 = Items.POTION;
               if (var63 == var82) {
                  ItemStack var84 = var93.getMainHandStack();
                  Iterable var94 = this.method1340(var84);
                  Map var66 = MAP;
                  Integer var87 = var93.getId();
                  Iterable var91 = var94;
                  Object var67 = var66.put(var87, var91);
               }
            }

            this.map.values().forEach(PotionTracker::setValue604);
            boolean var74 = this.map.values().removeIf(List::isEmpty);
         }
      }
   }

   @Override
   public void onDisable() {
      this.map.clear();
      MAP.clear();
   }

   public boolean isFlag87() {
      boolean var8;
      if (this.isFlag84()) {
         if (this.config2.getValue()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public boolean isFlag415() {
      boolean var8;
      if (this.isFlag84()) {
         if (this.config1.getValue()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public Map<Entity, List<StatusEffectInstance>> getMap1309() {
      return this.map;
   }

   public String method1337(PlayerEntity var1) {
      StringBuilder var2 = new StringBuilder();
      StringBuilder var5 = var2;
      List<StatusEffectInstance> var6 = this.map.get(var1);
      if (var6 == null) {
         StringBuilder var92 = var5;
         return var92.toString();
      }

      if (!var6.isEmpty()) {
         HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var20 = new HashMap<>();
         HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var7 = var20;

         for (StatusEffectInstance var90 : var6) {
            RegistryEntry<StatusEffect> var91 = var90.getEffectType();
            HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var54 = var7;
            RegistryEntry<StatusEffect> var74 = var91;
            StatusEffectInstance var12 = var54.get(var74);
            if (var12 != null) {
               int var59 = var90.getAmplifier();
               int var76 = var12.getAmplifier();
               if (var59 < var76) {
                  continue;
               }

               int var61 = var90.getAmplifier();
               int var78 = var12.getAmplifier();
               if (var61 == var78) {
                  int var63 = var90.getDuration();
                  int var80 = var12.getDuration();
                  if (var63 >= var80) {
                     HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var93 = var7;
                     RegistryEntry<StatusEffect> var95 = var91;
                     StatusEffectInstance var96 = var90;
                     Object var94 = var93.put(var95, var96);
                  }
                  continue;
               }
            }

            HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var64 = var7;
            RegistryEntry<StatusEffect> var81 = var91;
            StatusEffectInstance var87 = var90;
            Object var65 = var64.put(var81, var87);
         }

         for (StatusEffectInstance var9 : var7.values()) {
            RegistryEntry var34 = var9.getEffectType();
            RegistryEntry var67 = StatusEffects.RESISTANCE;
            if (var34 == var67) {
               StringBuilder var36 = var5.append("§9");
               double var10 = var9.getDuration() / 20.0;
               StringBuilder var43 = var5;
               DecimalFormat var70 = DECIMALFORMAT;
               double var84 = var10;
               String var71 = var70.format(var84);
               StringBuilder var44 = var43.append(var71);
               StringBuilder var46 = var5.append(" §r");
            }
         }
      }

      StringBuilder var47 = var5;
      return var47.toString();
   }

   public static String method1338(PlayerEntity var0) {
      PotionTracker var3 = getPotionTrackerModule1336();
      String var8;
      if (var3 != null) {
         if (var3.isFlag415()) {
            var8 = var3.method1337(var0);
         } else {
            var8 = "";
         }
      } else {
         var8 = "";
      }

      return var8;
   }

   public static String method1339(PlayerEntity var0) {
      PotionTracker var3 = getPotionTrackerModule1336();
      String var8;
      if (var3 != null && var3.isFlag87()) {
         var8 = var3.method1337(var0);
      } else {
         var8 = "";
      }

      return var8;
   }

   @EventListener
   public void onClientWorldRemoveEntityEvent(ClientWorldRemoveEntityEvent var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.getEntity350() instanceof PotionEntity var13) {
            Vec3d var14 = var13.getPos();
            Box var15 = var13.getBoundingBox().expand(4.0, 2.0, 4.0);
            ClientWorld var44 = MINECRAFTCLIENT.world;
            Class<LivingEntity> var126 = LivingEntity.class;
            Box var5 = var15;

            for (LivingEntity var18 : var44.getNonSpectatingEntities(var126, var5)) {
               if (var18.isAffectedBySplashPotions()) {
                  double var160;
                  if (this.config6.getValue()) {
                     Box var162 = var13.getBoundingBox();
                     Box var117 = var18.getBoundingBox();
                     double var140 = method989(var13);
                     Box var163 = var117.expand(var140);
                     Vec3d var119 = var14;
                     Box var142 = var163;
                     Vec3d var164 = Helper137.method1126(var119, var142);
                     Box var121 = var162;
                     Vec3d var143 = var164;
                     var160 = Math.sqrt(var121.squaredMagnitude(var143));
                  } else {
                     Vec3d var61 = var18.getPos();
                     Vec3d var127 = var14;
                     var160 = var61.distanceTo(var127);
                  }

                  if (var160 < 4.0) {
                     HitResult var19 = ProjectileUtil.getCollision(var13, Entity::canHit);
                     Entity var20 = null;
                     Type var71 = var19.getType();
                     Type var129 = Type.ENTITY;
                     if (var71 == var129) {
                        var20 = ((EntityHitResult)var19).getEntity();
                     }

                     ItemStack var131 = var13.getStack();
                     Iterable<StatusEffectInstance> var21 = this.method1340(var131);
                     if (var21 == null) {
                        return;
                     }

                     for (StatusEffectInstance var23 : var21) {
                        RegistryEntry var24 = var23.getEffectType();
                        if (!((StatusEffect)var24.value()).isInstant()) {
                           double var93;
                           if (var20 != null) {
                              LivingEntity var92 = var18;
                              Entity var132 = var20;
                              if (var92 == var132) {
                                 var93 = 1.0;
                              } else {
                                 double var112 = 1.0;
                                 double var149 = var160;
                                 double var155 = 4.0;
                                 double var151 = var149 / var155;
                                 var93 = var112 - var151;
                              }
                           } else {
                              double var165 = 1.0;
                              double var166 = var160;
                              double var168 = 4.0;
                              double var167 = var166 / var168;
                              var93 = var165 - var167;
                           }

                           int var28 = var23.mapDuration(var2 -> method1341(var93, var2));
                           RegistryEntry var146 = var24;
                           int var153 = var28;
                           int var154 = var23.getAmplifier();
                           boolean var158 = var23.isAmbient();
                           boolean var159 = var23.shouldShowParticles();
                           StatusEffectInstance var100 = new StatusEffectInstance(var146, var153, var154, var158, var159);
                           StatusEffectInstance var29 = var100;
                           if (!var29.isDurationBelow(1)) {
                              Map<Entity, List<StatusEffectInstance>> var104 = this.map;
                              LivingEntity var135 = var18;
                              ArrayList<StatusEffectInstance> var147 = new ArrayList<>();
                              List<StatusEffectInstance> var30 = var104.getOrDefault(var135, var147);
                              List<StatusEffectInstance> var107 = var30;
                              StatusEffectInstance var136 = var29;
                              boolean var108 = var107.add(var136);
                              Map<Entity, List<StatusEffectInstance>> var110 = this.map;
                              LivingEntity var137 = var18;
                              List<StatusEffectInstance> var148 = var30;
                              Object var111 = var110.put(var137, var148);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static float method989(Entity var0) {
      return Math.clamp((var0.age - 2) / 20.0F, 0.0F, 0.3F);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null
         && MINECRAFTCLIENT.world != null
         && var1.getPacket417() instanceof EntityStatusS2CPacket var4
         && var4.getStatus() == 35) {
         EntityStatusS2CPacket var17 = var4;
         ClientWorld var25 = MINECRAFTCLIENT.world;
         Entity var27 = var17.getEntity(var25);
         if (var27 instanceof LivingEntity) {
            Map var22 = this.map;
            Entity var26 = var27;
            Object var23 = var22.remove(var26);
         }
      }
   }

   private Iterable<StatusEffectInstance> method1340(ItemStack var1) {
      ComponentType var3 = DataComponentTypes.POTION_CONTENTS;
      PotionContentsComponent var4 = PotionContentsComponent.DEFAULT;
      PotionContentsComponent var5 = var1.getOrDefault(var3, var4);
      Iterable var10;
      if (var5.hasEffects()) {
         var10 = var5.getEffects();
      } else {
         var10 = null;
      }

      return var10;
   }

   static int method1341(double var0, int var2) {
      double var11 = var2;
      return (int)(var0 * var11 + 0.5);
   }

   static void setValue604(List<StatusEffectInstance> var0) {
      var0.forEach(PotionTracker::setValue1343);
      boolean var4 = var0.removeIf(PotionTracker::method1342);
   }

   static boolean method1342(StatusEffectInstance var0) {
      boolean var3;
      if (var0.getDuration() <= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   static void setValue1343(StatusEffectInstance var0) {
      StatusEffectInstanceAccessor var4 = (StatusEffectInstanceAccessor)(Object)var0;
      int var6 = var0.getDuration() - 1;
      var4.setDuration(var6);
   }

   static {
      HashMap var0 = new HashMap();
      MAP = var0;
      DecimalFormat var4 = new DecimalFormat("0.0");
      DECIMALFORMAT = var4;
      MAP7 = MAP;
   }
}
