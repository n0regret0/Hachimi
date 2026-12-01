package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BabyAdultEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantments;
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
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.ToolItem;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public class ArmorBreaker extends Rotation {
   private static ArmorBreaker armorBreakerModule;
   private final List<Entity> list;
   Config<Integer> config1;
   Config<Boolean> config2;
   Config<LowestDistanceHighestDistanceEnum3> config6;
   Config<Double> config7;
   Config<Double> config8;
   Config<BabyAdultEnum> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> z;
   private boolean y;
   private int x;

   public ArmorBreaker() {
      super("ArmorBreaker", "Attacks specified entities around you", COMBATMISCEnum.COMBAT, 700);
      ArrayList var29 = new ArrayList();
      this.list = var29;
      Integer var150 = 0;
      Integer var204 = 10;
      Integer var226 = 100;
      NumberConfig var62 = new NumberConfig<>("Shifts", "Magic", var150, var204, var226);
      Config var31 = this.register(var62);
      this.config1 = var31;
      Boolean var154 = true;
      BooleanConfig var63 = new BooleanConfig("Rotate", "Automatically faces towards the target", var154);
      Config var33 = this.register(var63);
      this.config2 = var33;
      LowestDistanceHighestDistanceEnum3 var157 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var207 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var64 = new EnumConfig<>("SortPriority", "How to filter targets within range", var157, var207);
      Config var35 = this.register(var64);
      this.config6 = var35;
      Double var162 = 0.0;
      Double var211 = 3.0;
      Double var229 = 6.0;
      NumberConfig var65 = new NumberConfig<>("Range", "The maximum range the entity can be to attack it", var162, var211, var229);
      Config var37 = this.register(var65);
      this.config7 = var37;
      Double var167 = 0.0;
      Double var215 = 3.0;
      Double var232 = 6.0;
      NumberConfig var66 = new NumberConfig<>("WallsRange", "The maximum range the entity can be attacked through walls", var167, var215, var232);
      Config var39 = this.register(var66);
      this.config8 = var39;
      BabyAdultEnum var170 = BabyAdultEnum.Adult;
      BabyAdultEnum[] var217 = BabyAdultEnum.values();
      EnumConfig var67 = new EnumConfig<>("MobAgeFilter", "Determines the age of the mobs to target (baby, adult, or both)", var170, var217);
      Config var41 = this.register(var67);
      this.config9 = var41;
      Boolean var174 = false;
      BooleanConfig var68 = new BooleanConfig("IgnoreNamed", "Whether or not to attack mobs with a name", var174);
      Config var43 = this.register(var68);
      this.config10 = var43;
      Boolean var178 = true;
      BooleanConfig var69 = new BooleanConfig("IgnorePassive", "Will only attack sometimes passive mobs if they are targeting you", var178);
      Config var45 = this.register(var69);
      this.config11 = var45;
      Boolean var182 = false;
      BooleanConfig var70 = new BooleanConfig("IgnoreTamed", "Will avoid attacking mobs you tamed", var182);
      Config var47 = this.register(var70);
      this.config12 = var47;
      Boolean var186 = true;
      BooleanConfig var71 = new BooleanConfig("Players", "Entities to attack", var186);
      Config var49 = this.register(var71);
      this.config13 = var49;
      Boolean var190 = false;
      BooleanConfig var72 = new BooleanConfig("Mobs", "Entities to attack", var190);
      Config var51 = this.register(var72);
      this.config14 = var51;
      Boolean var194 = false;
      BooleanConfig var73 = new BooleanConfig("Animals", "Entities to attack", var194);
      Config var53 = this.register(var73);
      this.config15 = var53;
      Boolean var198 = false;
      BooleanConfig var74 = new BooleanConfig("Villagers", "Entities to attack", var198);
      Config var55 = this.register(var74);
      this.config16 = var55;
      Boolean var202 = false;
      BooleanConfig var75 = new BooleanConfig("Slimes", "Entities to attack", var202);
      Config var57 = this.register(var75);
      this.z = var57;
      this.y = false;
      this.x = -1;
      armorBreakerModule = this;
   }

   public static ArmorBreaker getArmorBreakerModule981() {
      return armorBreakerModule;
   }

   public void execute60() {
      this.list.clear();
   }

   protected void execute61() {
      this.x = -1;
      this.y = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            GameMode var18 = Helper149.getGameMode2223();
            GameMode var3 = GameMode.SPECTATOR;
            if (var18 != var3 && !Blink.isFlag87()) {
               this.list.clear();
               List var23 = this.list;
               Comparator var223 = this.config6.getValue();
               ErrorInHashHelper.method1861(var23, var1x -> {
                  ClientPlayerEntity var120 = MINECRAFTCLIENT.player;
                  if (!var1x.equals(var120)) {
                     Entity var122x = MINECRAFTCLIENT.cameraEntity;
                     if (var1x.equals(var122x)) {
                        return false;
                     }

                     if (var1x instanceof LivingEntity) {
                        if (((LivingEntity)var1x).isDead()) {
                           return false;
                        }

                        Entity var18x = var1x;
                        boolean var19 = var18x.isAlive();
                        if (!var19) {
                           return false;
                        }
                     } else {
                        Entity var151 = var1x;
                        boolean var152 = var151.isAlive();
                        if (!var152) {
                           return false;
                        }
                     }

                     Vec3d var22 = MINECRAFTCLIENT.player.getEyePos();
                     Box var124x = var1x.getBoundingBox();
                     Vec3d var145 = Helper137.method1126(var22, var124x);
                     Vec3d var26 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var125x = var145;
                     double var27 = var26.distanceTo(var125x);
                     double var136 = this.config7.getValue();
                     if (var27 > var136) {
                        return false;
                     }

                     if (!this.method936(var1x)) {
                        return false;
                     }

                     label135: {
                        label156: {
                           label133: {
                              label157: {
                                 label131: {
                                    label158: {
                                       label129: {
                                          label159: {
                                             if (this.config10.getValue()) {
                                                if (var1x.hasCustomName()) {
                                                   return false;
                                                }

                                                Entity var42 = var1x;
                                                boolean var43 = Helper149.method576(var42);
                                                if (var43) {
                                                   break label159;
                                                }
                                             } else {
                                                Entity var153 = var1x;
                                                boolean var154 = Helper149.method576(var153);
                                                if (var154) {
                                                   break label159;
                                                }
                                             }

                                             Vec3d var46 = MINECRAFTCLIENT.player.getEyePos();
                                             Vec3d var127x = var145;
                                             double var47 = var46.distanceTo(var127x);
                                             double var142 = this.config8.getValue();
                                             if (var47 > var142) {
                                                return false;
                                             }

                                             ArmorBreaker var51 = this;
                                             Config var52 = var51.config12;
                                             Object var53 = var52.getValue();
                                             Boolean var54 = (Boolean)var53;
                                             boolean var55 = var54;
                                             if (!var55) {
                                                break label158;
                                             }
                                             break label129;
                                          }

                                          ArmorBreaker var155 = this;
                                          Config var156 = var155.config12;
                                          Object var157x = var156.getValue();
                                          Boolean var158 = (Boolean)var157x;
                                          boolean var159 = var158;
                                          if (!var159) {
                                             break label158;
                                          }
                                       }

                                       if (!(var1x instanceof Tameable var7x)) {
                                          ArmorBreaker var66x = this;
                                          Config var67 = var66x.config11;
                                          Object var68 = var67.getValue();
                                          Boolean var69x = (Boolean)var68;
                                          boolean var70 = var69x;
                                          if (!var70) {
                                             break label157;
                                          }
                                          break label131;
                                       }

                                       if (var7x.getOwnerUuid() != null) {
                                          UUID var64 = var7x.getOwnerUuid();
                                          UUID var130 = MINECRAFTCLIENT.player.getUuid();
                                          if (var64.equals(var130)) {
                                             return false;
                                          }
                                       }
                                    }

                                    ArmorBreaker var160 = this;
                                    Config var161 = var160.config11;
                                    Object var162 = var161.getValue();
                                    Boolean var163 = (Boolean)var162;
                                    boolean var164 = var163;
                                    if (!var164) {
                                       break label157;
                                    }
                                 }

                                 label113: {
                                    label160: {
                                       if (var1x instanceof EndermanEntity) {
                                          if (!((EndermanEntity)var1x).isAngry()) {
                                             return false;
                                          }

                                          Entity var78 = var1x;
                                          boolean var79 = var78 instanceof ZombifiedPiglinEntity;
                                          if (!var79) {
                                             break label160;
                                          }
                                       } else {
                                          Entity var165 = var1x;
                                          boolean var166 = var165 instanceof ZombifiedPiglinEntity;
                                          if (!var166) {
                                             break label160;
                                          }
                                       }

                                       if (!((ZombifiedPiglinEntity)var1x).isAttacking()) {
                                          return false;
                                       }

                                       Entity var85 = var1x;
                                       boolean var86 = var85 instanceof WolfEntity;
                                       if (!var86) {
                                          break label157;
                                       }
                                       break label113;
                                    }

                                    Entity var167x = var1x;
                                    boolean var168 = var167x instanceof WolfEntity;
                                    if (!var168) {
                                       break label157;
                                    }
                                 }

                                 if (!((WolfEntity)var1x).isAttacking()) {
                                    return false;
                                 }

                                 Entity var92 = var1x;
                                 boolean var93x = var92 instanceof PlayerEntity;
                                 if (!var93x) {
                                    break label156;
                                 }
                                 break label133;
                              }

                              Entity var169 = var1x;
                              boolean var170x = var169 instanceof PlayerEntity;
                              if (!var170x) {
                                 break label156;
                              }
                           }

                           PlayerEntity var149 = (PlayerEntity)var1x;
                           if (var149.isCreative()) {
                              return false;
                           }

                           MsgManager var98x = Managers.msgManager;
                           Text var132 = var149.getName();
                           if (var98x.method567(var132)) {
                              return false;
                           }

                           Entity var101x = var1x;
                           boolean var102 = var101x instanceof AnimalEntity;
                           if (!var102) {
                              return true;
                           }
                           break label135;
                        }

                        Entity var171x = var1x;
                        boolean var172x = var171x instanceof AnimalEntity;
                        if (!var172x) {
                           return true;
                        }
                     }

                     AnimalEntity var150 = (AnimalEntity)var1x;

                     return switch ((BabyAdultEnum)this.config9.getValue()) {
                        case Baby -> var150.isBaby();
                        case Adult -> {
                           if (!var150.isBaby()) {
                              yield true;
                           } else {
                              yield false;
                           }
                        }
                        case Both -> true;
                        default -> {
                           Object var144 = null;
                           Object var5 = null;
                           MatchException var110 = new MatchException((String)var144, (Throwable)var5);
                           throw var110;
                        }
                     };
                  } else {
                     return false;
                  }
               }, var223, 1);
               if (!this.list.isEmpty()) {
                  Entity var6 = this.list.getFirst();
                  Vec3d var7 = Helper137.method1020(var6.getBoundingBox());
                  Vec3d var36 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var170 = var7;
                  double var37 = var36.distanceTo(var170);
                  double var228 = this.config7.getValue();
                  if (!(var37 > var228)) {
                     int var8 = -1;
                     int var9 = 0;

                     while (true) {
                        PlayerInventory var45 = MINECRAFTCLIENT.player.getInventory();
                        int var171 = var9;
                        ComponentMap var48 = var45.getStack(var171).getComponents();
                        ComponentType<ItemEnchantmentsComponent> var172 = DataComponentTypes.ENCHANTMENTS;
                        ItemEnchantmentsComponent var12 = var48.get(var172);
                        if (var12 != null) {
                           for (RegistryEntry var14 : var12.getEnchantments()) {
                              if (var14.getKey().isPresent()) {
                                 RegistryKey var66 = (RegistryKey)var14.getKey().get();
                                 RegistryKey var173 = Enchantments.BREACH;
                                 if (var66.equals(var173)) {
                                    var8 = var9;
                                    break;
                                 }
                              }
                           }

                           int var250 = ++var9;
                           byte var282 = 9;
                           if (var250 >= var282) {
                              break;
                           }
                        } else {
                           int var69 = ++var9;
                           byte var174 = 9;
                           if (var69 >= var174) {
                              break;
                           }
                        }
                     }

                     if (var6 instanceof LivingEntity && ((LivingEntity)var6).hurtTime <= 2) {
                        HachimiHelper2.setValue57("Reset");
                        this.y = false;
                        this.x = -1;
                     }

                     if (this.config2.getValue()) {
                        float[] var242 = Helper110.method1962(var7);
                        float var88 = var242[0];
                        float var181 = var242[1];
                        Helper110.method755(var88, var181);
                     }

                     byte var243 = 0;

                     while (true) {
                        byte var90 = var243;
                        int var186 = this.config1.getValue();
                        if (var90 >= var186) {
                           MinecraftClient var274 = MINECRAFTCLIENT;
                           ClientPlayerEntity var275 = var274.player;
                           var275.resetLastAttackedTicks();
                           boolean var276 = true;
                           Sprint.flag = var276;
                           ArmorBreaker var277 = this;
                           Config var278 = var277.config2;
                           Object var279 = var278.getValue();
                           Boolean var280 = (Boolean)var279;
                           boolean var281 = var280;
                           if (!var281) {
                              return;
                           }
                           break;
                        }

                        label180: {
                           label142: {
                              if (this.x != -1) {
                                 PlayerInventory var134 = MINECRAFTCLIENT.player.getInventory();
                                 int var203 = this.x;
                                 Item var245 = var134.getStack(var203).getItem();
                                 if (!(var245 instanceof MaceItem) && !(var245 instanceof ToolItem)) {
                                    HachimiHelper2.setValue57("Empty stack");
                                    this.x = -1;
                                 }

                                 int var207 = this.x + 1;
                                 this.x = var207;
                                 int var146 = this.x;
                                 int var208 = var8;
                                 if (var146 == var208) {
                                    int var210 = this.x + 1;
                                    this.x = var210;
                                 }

                                 if (this.x > 8) {
                                    if (this.y) {
                                       Manager6 var167 = Managers.manager6;
                                       int var220 = var8 - 1;
                                       var167.setValue624(var220);
                                       break label180;
                                    }

                                    this.x = 0;
                                    this.y = true;
                                 }

                                 do {
                                    PlayerInventory var157 = MINECRAFTCLIENT.player.getInventory();
                                    int var215 = this.x;
                                    Item var249 = var157.getStack(var215).getItem();
                                    if (var249 instanceof MaceItem || var249 instanceof ToolItem) {
                                       break;
                                    }

                                    int var217 = this.x + 1;
                                    this.x = var217;
                                 } while (this.x < 9);
                              } else {
                                 label132: {
                                    ArmorBreaker var93 = this;
                                    int var188 = var93.x;
                                    byte var232 = 1;
                                    int var189 = var188 + var232;
                                    var93.x = var189;
                                    MinecraftClient var94 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var95 = var94.player;
                                    PlayerInventory var96 = var95.getInventory();
                                    PlayerInventory var246 = var96;
                                    PlayerInventory var97 = var246;
                                    ArmorBreaker var190 = this;
                                    int var191 = var190.x;
                                    ItemStack var98 = var97.getStack(var191);
                                    Item var99 = var98.getItem();
                                    Item var244 = var99;
                                    Item var100 = var244;
                                    boolean var101 = var100 instanceof MaceItem;
                                    if (!var101) {
                                       if (!(var244 instanceof ToolItem)) {
                                          break label132;
                                       }

                                       ArmorBreaker var104 = this;
                                       int var105 = var104.x;
                                       byte var192 = 9;
                                       if (var105 >= var192) {
                                          ArmorBreaker var106 = this;
                                          int var107 = var106.x;
                                          byte var193 = 9;
                                          if (var107 >= var193) {
                                             break label180;
                                          }
                                          break label142;
                                       }
                                    } else {
                                       ArmorBreaker var260 = this;
                                       int var263 = var260.x;
                                       byte var287 = 9;
                                       if (var263 >= var287) {
                                          ArmorBreaker var269 = this;
                                          int var273 = var269.x;
                                          byte var293 = 9;
                                          if (var273 >= var293) {
                                             break label180;
                                          }
                                          break label142;
                                       }
                                    }

                                    while (true) {
                                       var93 = this;
                                       var188 = var93.x;
                                       var232 = 1;
                                       var189 = var188 + var232;
                                       var93.x = var189;
                                       var94 = MINECRAFTCLIENT;
                                       var95 = var94.player;
                                       var96 = var95.getInventory();
                                       var246 = var96;
                                       var97 = var246;
                                       var190 = this;
                                       var191 = var190.x;
                                       var98 = var97.getStack(var191);
                                       var99 = var98.getItem();
                                       var244 = var99;
                                       var100 = var244;
                                       var101 = var100 instanceof MaceItem;
                                       if (var101) {
                                          ArmorBreaker var262 = this;
                                          int var265 = var262.x;
                                          byte var289 = 9;
                                          if (var265 >= var289) {
                                             ArmorBreaker var268 = this;
                                             int var272 = var268.x;
                                             byte var292 = 9;
                                             if (var272 >= var292) {
                                                break label180;
                                             }
                                             break label142;
                                          }
                                       } else {
                                          if (!(var244 instanceof ToolItem)) {
                                             break;
                                          }

                                          ArmorBreaker var261 = this;
                                          int var264 = var261.x;
                                          byte var288 = 9;
                                          if (var264 >= var288) {
                                             ArmorBreaker var266 = this;
                                             int var270 = var266.x;
                                             byte var290 = 9;
                                             if (var270 >= var290) {
                                                break label180;
                                             }
                                             break label142;
                                          }
                                       }
                                    }
                                 }
                              }

                              ArmorBreaker var267 = this;
                              int var271 = var267.x;
                              byte var291 = 9;
                              if (var271 >= var291) {
                                 break label180;
                              }
                           }

                           int var109 = this.x;
                           boolean var195 = this.y;
                           HachimiHelper2.setValue57("Current:" + var109 + " Sharp:" + var195);
                           if (this.y) {
                              Manager6 var113 = Managers.manager6;
                              int var196 = var8;
                              var113.setValue83(var196);
                           }

                           ClientPlayNetworkHandler var116 = MINECRAFTCLIENT.player.networkHandler;
                           Entity var197 = var6;
                           boolean var235 = MINECRAFTCLIENT.player.isSneaking();
                           PlayerInteractEntityC2SPacket var198 = PlayerInteractEntityC2SPacket.attack(var197, var235);
                           var116.sendPacket(var198);
                           ClientPlayerEntity var118 = MINECRAFTCLIENT.player;
                           Hand var199 = Hand.MAIN_HAND;
                           var118.swingHand(var199);
                           Manager6 var119 = Managers.manager6;
                           int var201 = this.x;
                           var119.setValue624(var201);
                           if (!this.y) {
                              var243 += 1;
                              continue;
                           }
                        }

                        MinecraftClient var122 = MINECRAFTCLIENT;
                        ClientPlayerEntity var123 = var122.player;
                        var123.resetLastAttackedTicks();
                        boolean var124 = true;
                        Sprint.flag = var124;
                        ArmorBreaker var125 = this;
                        Config var126 = var125.config2;
                        Object var127 = var126.getValue();
                        Boolean var128 = (Boolean)var127;
                        boolean var129 = var128;
                        if (!var129) {
                           return;
                        }
                        break;
                     }

                     Managers.manager8.execute51();
                  }
               }
            }
         }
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

   public String getString89() {
      String var8;
      if (!this.list.isEmpty()) {
         var8 = this.getEntity350().getName().getString();
      } else {
         var8 = super.getModuleData();
      }

      return var8;
   }

   private boolean method936(Entity var1) {
      if (var1 instanceof SlimeEntity) {
         return this.z.getValue();
      }

      if (var1 instanceof PlayerEntity) {
         return this.config13.getValue();
      }

      if (!(var1 instanceof VillagerEntity)) {
         if (var1 instanceof WanderingTraderEntity) {
            ArmorBreaker var35 = this;
            Config var36 = var35.config16;
            Object var37 = var36.getValue();
            Boolean var38 = (Boolean)var37;
            return var38;
         }

         if (var1 instanceof AnimalEntity) {
            return this.config15.getValue();
         }

         boolean var24;
         if (var1 instanceof MobEntity) {
            if (this.config14.getValue()) {
               var24 = true;
            } else {
               var24 = false;
            }
         } else {
            var24 = false;
         }

         return var24;
      } else {
         ArmorBreaker var30 = this;
         Config var31 = var30.config16;
         Object var32 = var31.getValue();
         Boolean var33 = (Boolean)var32;
         return var33;
      }
   }
}
