package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.List;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.model.Data19;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityPushAwayFromEvent;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper89;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class FakePlayer extends Toggle {
   public static FakePlayer fakePlayerModule;
   Config<String> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   private Helper89 helper89;
   private final List<Data19> list;
   private int intVal;
   private boolean flag;

   public FakePlayer() {
      super("FakePlayer", "Spawns a client-side player that simulates damage and totem pops", COMBATMISCEnum.MISC);
      StringConfig var38 = new StringConfig("Name", "FakePlayer name", "FakePlayer");
      Config var22 = this.register(var38);
      this.config1 = var22;
      Boolean var81 = true;
      BooleanConfig var39 = new BooleanConfig("Damage", "Simulate explosion damage", var81);
      Config var24 = this.register(var39);
      this.config2 = var24;
      Boolean var85 = false;
      BooleanConfig var40 = new BooleanConfig("AssumeBestArmor", "Assumes Prot 0 armor is max armor", var85);
      Config var26 = this.register(var40);
      this.config6 = var26;
      Boolean var89 = true;
      BooleanConfig var41 = new BooleanConfig("AutoTotem", "Equip totem in both hands each tick", var89);
      Config var28 = this.register(var41);
      this.config7 = var28;
      Boolean var93 = false;
      BooleanConfig var42 = new BooleanConfig("Record", "Record player movement", var93);
      Config var30 = this.register(var42);
      this.config8 = var30;
      Boolean var97 = false;
      BooleanConfig var43 = new BooleanConfig("Play", "Replay recorded movement", var97);
      Config var32 = this.register(var43);
      this.config9 = var32;
      ArrayList var33 = new ArrayList();
      this.list = var33;
      this.intVal = 0;
      this.flag = false;
      fakePlayerModule = this;
   }

   public static FakePlayer getFakePlayerModule1305() {
      return fakePlayerModule;
   }

   public Helper89 getHelper891306() {
      return this.helper89;
   }

   @Override
   public String getModuleData() {
      return this.config1.getValue();
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            FakePlayer var16 = this;
            var16.execute53();
         } else {
            ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
            String var15 = this.config1.getValue();
            Helper89 var2 = new Helper89(var12, var15);
            this.helper89 = var2;
            this.helper89.execute51();
         }
      } else {
         FakePlayer var11 = this;
         var11.execute53();
      }
   }

   @Override
   public void onDisable() {
      if (this.helper89 != null) {
         this.helper89.execute52();
         Object var2 = null;
         this.helper89 = (Helper89)var2;
      }

      this.list.clear();
      this.intVal = 0;
      this.flag = false;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (this.helper89 != null) {
         if (MINECRAFTCLIENT.world == null) {
            FakePlayer var150 = this;
            var150.execute53();
         } else {
            World var17 = this.helper89.getWorld();
            ClientWorld var84 = MINECRAFTCLIENT.world;
            if (var17 != var84) {
               this.execute53();
            } else {
               if (this.config7.getValue()) {
                  ItemStack var26 = this.helper89.getOffHandStack();
                  Item var85 = Items.TOTEM_OF_UNDYING;
                  if (!var26.isOf(var85)) {
                     Helper89 var29 = this.helper89;
                     Hand var86 = Hand.OFF_HAND;
                     Item var5 = Items.TOTEM_OF_UNDYING;
                     ItemStack var4 = new ItemStack(var5);
                     var29.setStackInHand(var86, var4);
                  }

                  ItemStack var32 = this.helper89.getMainHandStack();
                  Item var87 = Items.TOTEM_OF_UNDYING;
                  if (!var32.isOf(var87)) {
                     Helper89 var35 = this.helper89;
                     Hand var88 = Hand.MAIN_HAND;
                     Item var129 = Items.TOTEM_OF_UNDYING;
                     ItemStack var117 = new ItemStack(var129);
                     var35.setStackInHand(var88, var117);
                  }
               }

               boolean var40 = this.config8.getValue();
               boolean var90 = this.flag;
               if (var40 != var90 && this.config8.getValue()) {
                  this.list.clear();
               }

               boolean var95 = this.config8.getValue();
               this.flag = var95;
               if (this.config8.getValue()) {
                  List var55 = this.list;
                  double var121 = MINECRAFTCLIENT.player.getX();
                  double var131 = MINECRAFTCLIENT.player.getY();
                  double var140 = MINECRAFTCLIENT.player.getZ();
                  float var146 = MINECRAFTCLIENT.player.getYaw();
                  float var149 = MINECRAFTCLIENT.player.getPitch();
                  Data19 var96 = new Data19(var121, var131, var140, var146, var149);
                  boolean var56 = var55.add(var96);
               }

               if (this.config9.getValue() && !this.list.isEmpty()) {
                  int var98 = this.intVal + 1;
                  this.intVal = var98;
                  int var67 = this.intVal;
                  int var101 = this.list.size();
                  if (var67 >= var101) {
                     this.intVal = 0;
                  }

                  List var70 = this.list;
                  int var104 = this.intVal;
                  Data19 var11 = (Data19)var70.get(var104);
                  Helper89 var74 = this.helper89;
                  float var106 = var11.floatVal();
                  var74.setYaw(var106);
                  Helper89 var76 = this.helper89;
                  float var108 = var11.floatVal3();
                  var76.setPitch(var108);
                  Helper89 var78 = this.helper89;
                  float var110 = var11.floatVal();
                  var78.setHeadYaw(var110);
                  Helper89 var80 = this.helper89;
                  double var112 = var11.doubleVal();
                  double var124 = var11.doubleVal1();
                  double var134 = var11.doubleVal2();
                  var80.updateTrackedPosition(var112, var124, var134);
                  Helper89 var82 = this.helper89;
                  double var115 = var11.doubleVal();
                  double var127 = var11.doubleVal1();
                  double var137 = var11.doubleVal2();
                  float var143 = var11.floatVal();
                  float var144 = var11.floatVal3();
                  var82.updateTrackedPositionAndAngles(var115, var127, var137, var143, var144, 3);
               }
            }
         }
      } else {
         FakePlayer var83 = this;
         var83.execute53();
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (this.helper89 != null && MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player != null) {
            if (var1.getPacket417() instanceof EntityInterface var11) {
               INTERACTATTACKEnum var26 = var11.getType();
               INTERACTATTACKEnum var3 = INTERACTATTACKEnum.ATTACK;
               if (var26 == var3) {
                  Entity var28 = var11.getEntity();
                  Helper89 var68 = this.helper89;
                  if (var28 == var68) {
                     boolean var66;
                     float var104;
                     ClientWorld var30 = MINECRAFTCLIENT.world;
                     ClientPlayerEntity var70 = MINECRAFTCLIENT.player;
                     double var80 = this.helper89.getX();
                     double var87 = this.helper89.getY();
                     double var94 = this.helper89.getZ();
                     SoundEvent var7 = SoundEvents.ENTITY_PLAYER_HURT;
                     SoundCategory var8 = SoundCategory.PLAYERS;
                     var30.playSound(var70, var80, var87, var94, var7, var8, 1.0F, 1.0F);
                     var104 = this.method137();
                     label54:
                     if (!(MINECRAFTCLIENT.player.fallDistance > 0.0F)) {
                        if (Criticals.getCriticalsModule1178() != null
                           && Criticals.getCriticalsModule1178().isFlag84()
                           && !MINECRAFTCLIENT.player.isOnGround()
                           && !MINECRAFTCLIENT.player.isClimbing()
                           && !MINECRAFTCLIENT.player.isTouchingWater()) {
                           ClientPlayerEntity var50 = MINECRAFTCLIENT.player;
                           RegistryEntry var72 = StatusEffects.BLINDNESS;
                           if (!var50.hasStatusEffect(var72)) {
                              if (!MINECRAFTCLIENT.player.hasVehicle()) {
                                 var66 = true;
                              } else {
                                 var66 = false;
                              }
                              break label54;
                           }
                        }

                        var66 = false;
                     } else {
                        var66 = true;
                     }

                     if (var66) {
                        ClientWorld var57 = MINECRAFTCLIENT.world;
                        ClientPlayerEntity var74 = MINECRAFTCLIENT.player;
                        double var84 = this.helper89.getX();
                        double var91 = this.helper89.getY();
                        double var98 = this.helper89.getZ();
                        SoundEvent var100 = SoundEvents.ENTITY_PLAYER_ATTACK_CRIT;
                        SoundCategory var101 = SoundCategory.PLAYERS;
                        var57.playSound(var74, var84, var91, var98, var100, var101, 1.0F, 1.0F);
                        ClientPlayerEntity var59 = MINECRAFTCLIENT.player;
                        Helper89 var76 = this.helper89;
                        var59.addCritParticles(var76);
                        var104 *= 1.5F;
                     }

                     if (this.helper89.hurtTime <= 0) {
                        float var78 = var104;
                        this.setValue358(var78);
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (this.config2.getValue() && this.helper89 != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.helper89.hurtTime <= 0) {
               if (var1.getPacket417() instanceof ExplosionS2CPacket var7) {
                  double var43 = var7.getX();
                  double var52 = var7.getY();
                  double var54 = var7.getZ();
                  Vec3d var27 = new Vec3d(var43, var52, var54);
                  Vec3d var56 = var27;
                  Vec3d var28 = var56;
                  Vec3d var40 = this.helper89.getPos();
                  if (!(var28.squaredDistanceTo(var40) > 100.0)) {
                     Helper89 var33 = this.helper89;
                     Vec3d var41 = var56;
                     boolean var51 = this.config6.getValue();
                     float var42 = (float)ErrorInHashHelper3.method2153(var33, var41, false, var51);
                     this.setValue358(var42);
                  }
               }
            }
         }
      }
   }

   private void setValue358(float var1) {
      if (this.helper89 != null) {
         if (MINECRAFTCLIENT.world != null) {
            this.helper89.hurtTime = 10;
            float var5 = this.helper89.getAbsorptionAmount();
            if (var5 >= var1) {
               Helper89 var19 = this.helper89;
               float var37 = var5 - var1;
               var19.setAbsorptionAmount(var37);
            } else {
               float var39 = var5;
               float var6 = var1 - var39;
               this.helper89.setAbsorptionAmount(0.0F);
               float var31 = this.helper89.getHealth();
               float var41 = var6;
               float var7 = var31 - var41;
               Helper89 var34 = this.helper89;
               float var42 = var7;
               var34.setHealth(var42);
            }

            if (this.helper89.getHealth() <= 0.0F) {
               this.execute59();
            }
         }
      }
   }

   private void execute59() {
      if (this.helper89 != null) {
         ItemStack var5 = this.helper89.getOffHandStack();
         ItemStack var6 = this.helper89.getMainHandStack();
         ItemStack var7 = null;
         Hand var8 = null;
         ItemStack var18 = var5;
         Item var2 = Items.TOTEM_OF_UNDYING;
         if (var18.isOf(var2)) {
            var7 = var5;
            var8 = Hand.OFF_HAND;
         } else {
            ItemStack var34 = var6;
            Item var44 = Items.TOTEM_OF_UNDYING;
            if (var34.isOf(var44)) {
               var7 = var6;
               var8 = Hand.MAIN_HAND;
            }
         }

         if (var7 == null) {
            this.helper89.setHealth(11.0F);
         } else {
            Helper89 var26 = this.helper89;
            Hand var39 = var8;
            ItemStack var3 = ItemStack.EMPTY;
            var26.setStackInHand(var39, var3);
            this.helper89.setHealth(11.0F);
            this.helper89.setAbsorptionAmount(0.0F);
            if (MINECRAFTCLIENT.getNetworkHandler() != null) {
               Helper89 var46 = this.helper89;
               EntityStatusS2CPacket var33 = new EntityStatusS2CPacket(var46, (byte)35);
               ClientPlayNetworkHandler var43 = MINECRAFTCLIENT.getNetworkHandler();
               var33.apply(var43);
            }
         }
      }
   }

   private float method137() {
      if (MINECRAFTCLIENT.player == null) {
         return 0.0F;
      }

      ClientPlayerEntity var5 = MINECRAFTCLIENT.player;
      RegistryEntry var2 = EntityAttributes.GENERIC_ATTACK_DAMAGE;
      return (float)var5.getAttributeValue(var2);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      Object var3 = null;
      this.helper89 = (Helper89)var3;
      this.execute53();
   }

   @EventListener
   public void onEntityPushAwayFromEvent(EntityPushAwayFromEvent var1) {
      Entity var4 = var1.getEntity350();
      ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
      if (var4.equals(var10)) {
         Entity var7 = var1.getEntity384();
         Helper89 var12 = this.helper89;
         if (var7.equals(var12)) {
            var1.setCanceled(true);
         }
      }
   }
}
