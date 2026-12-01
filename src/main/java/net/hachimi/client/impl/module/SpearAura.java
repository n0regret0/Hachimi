package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BabyAdultEnum3;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public class SpearAura extends Toggle {
   private static SpearAura spearAuraModule;
   private final List<Entity> list;
   private final Helper98 helper98;
   Config<Boolean> config1;
   Config<Double> config2;
   Config<Double> config6;
   Config<Double> config7;
   Config<Boolean> config8;
   Config<ScreenHotbarEnum> config9;
   Config<LowestDistanceHighestDistanceEnum3> config10;
   Config<Double> config11;
   Config<Double> config12;
   Config<BabyAdultEnum3> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;
   Config<Boolean> config18;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Boolean> x;

   public static SpearAura getSpearAuraModule1219() {
      return spearAuraModule;
   }

   public SpearAura() {
      super("SpearAura", "Attacks specified entities around you", COMBATMISCEnum.COMBAT, 700);
      ArrayList var33 = new ArrayList();
      this.list = var33;
      Helper98 var34 = new Helper98();
      this.helper98 = var34;
      Boolean var186 = true;
      BooleanConfig var73 = new BooleanConfig("MissMode", "Magic.", var186);
      Config var36 = this.register(var73);
      this.config1 = var36;
      Double var191 = 0.0;
      Double var260 = 2.0;
      Double var292 = 4.0;
      NumberConfig var74 = new NumberConfig<>("WidthLimit", "Magic.", var191, var260, var292);
      Config var38 = this.register(var74);
      this.config2 = var38;
      Double var196 = 0.0;
      Double var264 = 3.5;
      Double var295 = 6.0;
      NumberConfig var75 = new NumberConfig<>("HeightLimit", "Magic.", var196, var264, var295);
      Config var40 = this.register(var75);
      this.config6 = var40;
      Double var201 = 0.0;
      Double var268 = 2.0;
      Double var298 = 10.0;
      NumberConfig var76 = new NumberConfig<>("FallDistance", "Min fall distance to active", var201, var268, var298);
      Config var42 = this.register(var76);
      this.config7 = var42;
      Boolean var205 = true;
      BooleanConfig var77 = new BooleanConfig("Rotate", "Automatically faces towards the target", var205);
      Config var44 = this.register(var77);
      this.config8 = var44;
      ScreenHotbarEnum var208 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var271 = ScreenHotbarEnum.values();
      EnumConfig var78 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var208, var271);
      Config var46 = this.register(var78);
      this.config9 = var46;
      LowestDistanceHighestDistanceEnum3 var211 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var273 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var79 = new EnumConfig<>("SortPriority", "How to filter targets within range", var211, var273);
      Config var48 = this.register(var79);
      this.config10 = var48;
      Double var216 = 0.0;
      Double var277 = 3.0;
      Double var301 = 6.0;
      NumberConfig var80 = new NumberConfig<>("Range", "The maximum range the entity can be to attack it", var216, var277, var301);
      Config var50 = this.register(var80);
      this.config11 = var50;
      Double var221 = 0.0;
      Double var281 = 3.0;
      Double var304 = 6.0;
      NumberConfig var81 = new NumberConfig<>("WallsRange", "The maximum range the entity can be attacked through walls", var221, var281, var304);
      Config var52 = this.register(var81);
      this.config12 = var52;
      BabyAdultEnum3 var224 = BabyAdultEnum3.Adult;
      BabyAdultEnum3[] var283 = BabyAdultEnum3.values();
      EnumConfig var82 = new EnumConfig<>("MobAgeFilter", "Determines the age of the mobs to target (baby, adult, or both)", var224, var283);
      Config var54 = this.register(var82);
      this.config13 = var54;
      Boolean var228 = false;
      BooleanConfig var83 = new BooleanConfig("IgnoreNamed", "Whether or not to attack mobs with a name", var228);
      Config var56 = this.register(var83);
      this.config14 = var56;
      Boolean var232 = true;
      BooleanConfig var84 = new BooleanConfig("IgnorePassive", "Will only attack sometimes passive mobs if they are targeting you", var232);
      Config var58 = this.register(var84);
      this.config15 = var58;
      Boolean var236 = false;
      BooleanConfig var85 = new BooleanConfig("IgnoreTamed", "Will avoid attacking mobs you tamed", var236);
      Config var60 = this.register(var85);
      this.config16 = var60;
      Boolean var240 = true;
      BooleanConfig var86 = new BooleanConfig("Players", "Entities to attack", var240);
      Config var62 = this.register(var86);
      this.config17 = var62;
      Boolean var244 = false;
      BooleanConfig var87 = new BooleanConfig("Mobs", "Entities to attack", var244);
      Config var64 = this.register(var87);
      this.config18 = var64;
      Boolean var248 = false;
      BooleanConfig var88 = new BooleanConfig("Animals", "Entities to attack", var248);
      Config var66 = this.register(var88);
      this.z = var66;
      Boolean var252 = false;
      BooleanConfig var89 = new BooleanConfig("Villagers", "Entities to attack", var252);
      Config var68 = this.register(var89);
      this.y = var68;
      Boolean var256 = false;
      BooleanConfig var90 = new BooleanConfig("Slimes", "Entities to attack", var256);
      Config var70 = this.register(var90);
      this.x = var70;
      spearAuraModule = this;
   }

   @Override
   public void onDisable() {
      this.list.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            GameMode var18 = ErrorInHashHelper.method1866(MINECRAFTCLIENT.player);
            GameMode var3 = GameMode.SPECTATOR;
            if (var18 != var3 && !Blink.isFlag415()) {
               this.list.clear();
               List var23 = this.list;
               Comparator var100 = this.config10.getValue();
               ErrorInHashHelper.method1865(var23, var1x -> {
                  ClientPlayerEntity var117 = MINECRAFTCLIENT.player;
                  if (!var1x.equals(var117)) {
                     Entity var119x = MINECRAFTCLIENT.cameraEntity;
                     if (var1x.equals(var119x)) {
                        return false;
                     }

                     if (var1x instanceof LivingEntity) {
                        if (((LivingEntity)var1x).isDead()) {
                           return false;
                        }

                        Entity var17 = var1x;
                        boolean var18x = var17.isAlive();
                        if (!var18x) {
                           return false;
                        }
                     } else {
                        Entity var147x = var1x;
                        boolean var148x = var147x.isAlive();
                        if (!var148x) {
                           return false;
                        }
                     }

                     Vec3d var22 = MINECRAFTCLIENT.player.getEyePos();
                     Box var121 = var1x.getBoundingBox();
                     Vec3d var141 = Helper137.method1126(var22, var121);
                     Vec3d var26 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var122 = var141;
                     double var27 = var26.distanceTo(var122);
                     double var132x = this.config11.getValue();
                     if (var27 > var132x) {
                        return false;
                     }

                     if (!this.method936(var1x)) {
                        return false;
                     }

                     label156: {
                        label135: {
                           label134: {
                              label133: {
                                 label157: {
                                    label131: {
                                       label130: {
                                          label129: {
                                             label158: {
                                                if (this.config14.getValue()) {
                                                   if (var1x.hasCustomName()) {
                                                      return false;
                                                   }

                                                   Entity var42x = var1x;
                                                   boolean var43 = Helper149.method937(var42x);
                                                   if (var43) {
                                                      break label158;
                                                   }
                                                } else {
                                                   Entity var149x = var1x;
                                                   boolean var150 = Helper149.method937(var149x);
                                                   if (var150) {
                                                      break label158;
                                                   }
                                                }

                                                Vec3d var46 = MINECRAFTCLIENT.player.getEyePos();
                                                Vec3d var124 = var141;
                                                double var47 = var46.distanceTo(var124);
                                                double var138 = this.config12.getValue();
                                                if (var47 > var138) {
                                                   return false;
                                                }

                                                SpearAura var51 = this;
                                                Config var52 = var51.config16;
                                                Object var53 = var52.getValue();
                                                Boolean var54 = (Boolean)var53;
                                                boolean var55 = var54;
                                                if (!var55) {
                                                   break label130;
                                                }
                                                break label129;
                                             }

                                             SpearAura var151 = this;
                                             Config var152 = var151.config16;
                                             Object var153 = var152.getValue();
                                             Boolean var154 = (Boolean)var153;
                                             boolean var155 = var154;
                                             if (!var155) {
                                                break label130;
                                             }
                                          }

                                          if (var1x instanceof Tameable var7x && var7x.getOwnerUuid() != null) {
                                             UUID var63x = var7x.getOwnerUuid();
                                             UUID var127 = MINECRAFTCLIENT.player.getUuid();
                                             if (var63x.equals(var127)) {
                                                return false;
                                             }

                                             SpearAura var65 = this;
                                             Config var66 = var65.config15;
                                             Object var67 = var66.getValue();
                                             Boolean var68x = (Boolean)var67;
                                             boolean var69 = var68x;
                                             if (!var69) {
                                                break label157;
                                             }
                                             break label131;
                                          }
                                       }

                                       SpearAura var156 = this;
                                       Config var157 = var156.config15;
                                       Object var158 = var157.getValue();
                                       Boolean var159 = (Boolean)var158;
                                       boolean var160 = var159;
                                       if (!var160) {
                                          break label157;
                                       }
                                    }

                                    label113: {
                                       label159: {
                                          if (var1x instanceof EndermanEntity) {
                                             if (!((EndermanEntity)var1x).isAngry()) {
                                                return false;
                                             }

                                             Entity var77x = var1x;
                                             boolean var78x = var77x instanceof ZombifiedPiglinEntity;
                                             if (!var78x) {
                                                break label159;
                                             }
                                          } else {
                                             Entity var161 = var1x;
                                             boolean var162 = var161 instanceof ZombifiedPiglinEntity;
                                             if (!var162) {
                                                break label159;
                                             }
                                          }

                                          if (!((ZombifiedPiglinEntity)var1x).isAttacking()) {
                                             return false;
                                          }

                                          Entity var84 = var1x;
                                          boolean var85 = var84 instanceof WolfEntity;
                                          if (!var85) {
                                             break label133;
                                          }
                                          break label113;
                                       }

                                       Entity var163 = var1x;
                                       boolean var164 = var163 instanceof WolfEntity;
                                       if (!var164) {
                                          break label133;
                                       }
                                    }

                                    if (!((WolfEntity)var1x).isAttacking()) {
                                       return false;
                                    }
                                 }

                                 Entity var165 = var1x;
                                 boolean var166 = var165 instanceof PlayerEntity;
                                 if (var166) {
                                    break label135;
                                 }
                                 break label134;
                              }

                              Entity var91x = var1x;
                              boolean var92 = var91x instanceof PlayerEntity;
                              if (var92) {
                                 break label135;
                              }
                           }

                           Entity var100x = var1x;
                           boolean var101 = var100x instanceof AnimalEntity;
                           if (!var101) {
                              return true;
                           }
                           break label156;
                        }

                        PlayerEntity var145x = (PlayerEntity)var1x;
                        if (var145x.isCreative()) {
                           return false;
                        }

                        MsgManager var97x = Managers.msgManager;
                        PlayerEntity var128 = var145x;
                        if (var97x.method566(var128)) {
                           return false;
                        }

                        Entity var167 = var1x;
                        boolean var168 = var167 instanceof AnimalEntity;
                        if (!var168) {
                           return true;
                        }
                     }

                     AnimalEntity var146x = (AnimalEntity)var1x;

                     return switch ((BabyAdultEnum3)this.config13.getValue()) {
                        case Baby -> var146x.isBaby();
                        case Adult -> {
                           if (!var146x.isBaby()) {
                              yield true;
                           } else {
                              yield false;
                           }
                        }
                        case Both -> true;
                        default -> {
                           Object var140x = null;
                           Object var5 = null;
                           MatchException var110x = new MatchException((String)var140x, (Throwable)var5);
                           throw var110x;
                        }
                     };
                  } else {
                     return false;
                  }
               }, var100, 1);
               if (!this.list.isEmpty() && SpearFix.method499(MINECRAFTCLIENT.player.getMainHandStack())) {
                  double var34 = MINECRAFTCLIENT.player.fallDistance;
                  double var105 = this.config7.getValue();
                  if (var34 >= var105) {
                     Helper98 var38 = this.helper98;
                     Integer var89 = 500;
                     if (var38.method1912(var89)) {
                        int var9 = Managers.manager6.method77();
                        Item var107 = Items.MACE;
                        ScreenHotbarEnum var130 = this.config9.getValue();
                        Helper112 var42 = new Helper112(var107, var130);
                        Helper112 var10 = var42.getHelper1121968();
                        if (var10.isFlag84()) {
                           boolean var145;
                           label51: {
                              if (this.config1.getValue()) {
                                 Entity var11 = this.list.getFirst();
                                 if (var11 instanceof LivingEntity var12) {
                                    double var61 = MINECRAFTCLIENT.player.getX();
                                    double var110 = MINECRAFTCLIENT.player.getZ();
                                    double var133 = var12.getX();
                                    double var140 = var12.getZ();
                                    double var63 = Helper149.method2211(var61, var110, var133, var140);
                                    double var116 = this.config2.getValue();
                                    if (var63 > var116) {
                                       return;
                                    }

                                    double var68 = MINECRAFTCLIENT.player.getEyeY();
                                    double var119 = var12.getEyeY();
                                    double var70 = var68 - var119;
                                    double var125 = this.config6.getValue();
                                    if (var70 > var125) {
                                       return;
                                    }
                                 }

                                 MinecraftClient var73 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var74 = var73.player;
                                 boolean var75 = var74.isUsingItem();
                                 var145 = var75;
                                 boolean var76 = var145;
                                 if (!var76) {
                                    break label51;
                                 }
                              } else {
                                 MinecraftClient var146 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var147 = var146.player;
                                 boolean var148 = var147.isUsingItem();
                                 var145 = var148;
                                 boolean var149 = var145;
                                 if (!var149) {
                                    break label51;
                                 }
                              }

                              SingleplayerManager var77 = Managers.singleplayerManager;
                              Action var131 = Action.RELEASE_USE_ITEM;
                              BlockPos var135 = BlockPos.ORIGIN;
                              Direction var7 = Direction.DOWN;
                              PlayerActionC2SPacket var90 = new PlayerActionC2SPacket(var131, var135, var7);
                              var77.setValue612(var90);
                           }

                           Helper112 var78 = var10;
                           int var91 = var9;
                           var78.setValue83(var91);
                           Entity var95 = this.list.getFirst();
                           this.setValue983(var95);
                           Helper112 var80 = var10;
                           int var96 = var9;
                           var80.setValue199(var96);
                           if (var145) {
                              ClientPlayNetworkHandler var83 = MINECRAFTCLIENT.getNetworkHandler();
                              Hand var132 = Hand.MAIN_HAND;
                              float var139 = MINECRAFTCLIENT.player.getYaw();
                              float var144 = MINECRAFTCLIENT.player.getPitch();
                              PlayerInteractItemC2SPacket var97 = new PlayerInteractItemC2SPacket(var132, 0, var139, var144);
                              var83.sendPacket(var97);
                           }

                           this.helper98.execute1919();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void setValue983(Entity var1) {
      Vec3d var5 = Helper137.method1020(var1.getBoundingBox());
      Vec3d var11 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var3 = var5;
      double var12 = var11.distanceTo(var3);
      double var52 = this.config11.getValue();
      if (var12 <= var52) {
         if (this.config8.getValue()) {
            float[] var6 = Helper110.method1962(var5);
            float var23 = var6[0];
            float var43 = var6[1];
            Helper110.method755(var23, var43);
         }

         if (Helper144.flag5) {
            ClientPlayNetworkHandler var27 = MINECRAFTCLIENT.player.networkHandler;
            boolean var57 = MINECRAFTCLIENT.player.isSneaking();
            PlayerInteractEntityC2SPacket var45 = PlayerInteractEntityC2SPacket.attack(var1, var57);
            var27.sendPacket(var45);
            MINECRAFTCLIENT.player.resetLastAttackedTicks();
         } else {
            ClientPlayerInteractionManager var40 = MINECRAFTCLIENT.interactionManager;
            ClientPlayerEntity var48 = MINECRAFTCLIENT.player;
            var40.attackEntity(var48, var1);
         }

         ClientPlayerEntity var31 = MINECRAFTCLIENT.player;
         Hand var46 = Hand.MAIN_HAND;
         var31.swingHand(var46);
         Sprint.flag = true;
         if (this.config8.getValue()) {
            Managers.manager8.execute51();
         }
      }
   }

   private boolean method936(Entity var1) {
      if (var1 instanceof SlimeEntity) {
         return this.x.getValue();
      }

      if (var1 instanceof PlayerEntity) {
         return this.config17.getValue();
      }

      if (!(var1 instanceof VillagerEntity)) {
         if (var1 instanceof WanderingTraderEntity) {
            SpearAura var40 = this;
            Config var41 = var40.y;
            Object var42 = var41.getValue();
            Boolean var43 = (Boolean)var42;
            return var43;
         } else if (var1 instanceof AnimalEntity) {
            return this.z.getValue();
         } else {
            return var1 instanceof MobEntity ? this.config18.getValue() : false;
         }
      } else {
         SpearAura var35 = this;
         Config var36 = var35.y;
         Object var37 = var36.getValue();
         Boolean var38 = (Boolean)var37;
         return var38;
      }
   }

   public Entity getEntity350() {
      Entity var7;
      if (!this.list.isEmpty()) {
         var7 = this.list.getFirst();
      } else {
         var7 = null;
      }

      return var7;
   }

   @Override
   public String getModuleData() {
      String var8;
      if (!this.list.isEmpty()) {
         var8 = this.getEntity350().getName().getString();
      } else {
         var8 = super.getModuleData();
      }

      return var8;
   }
}
