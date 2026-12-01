package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.SwitchRandomEnum2;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public class ShieldBreaker extends BlockPlacer {
   private static ShieldBreaker shieldBreakerModule;
   private final List<Entity> list;
   private final Helper98 helper98;
   private boolean flag;
   private int intVal1;
   Config<Boolean> config2;
   Config<NormalPacketEnum6> config6;
   Config<ScreenHotbarEnum> config7;
   Config<LowestDistanceHighestDistanceEnum3> config8;
   Config<Integer> config9;
   Config<SwitchRandomEnum2> config10;
   Config<Double> config11;
   Config<Double> z;
   Config<Float> y;

   public static ShieldBreaker getShieldBreakerModule1218() {
      return shieldBreakerModule;
   }

   public ShieldBreaker() {
      super("ShieldBreaker", "Attacks specified entities around you", COMBATMISCEnum.COMBAT, 700);
      ArrayList var23 = new ArrayList();
      this.list = var23;
      Helper98 var24 = new Helper98();
      this.helper98 = var24;
      Boolean var103 = true;
      BooleanConfig var45 = new BooleanConfig("Rotate", "Automatically faces towards the target", var103);
      Config var26 = this.register(var45);
      this.config2 = var26;
      NormalPacketEnum6 var106 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var135 = NormalPacketEnum6.values();
      EnumConfig var46 = new EnumConfig<>("Swing", "Swing side for attack", var106, var135);
      Config var28 = this.register(var46);
      this.config6 = var28;
      ScreenHotbarEnum var109 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var137 = ScreenHotbarEnum.values();
      EnumConfig var47 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var109, var137);
      Config var30 = this.register(var47);
      this.config7 = var30;
      LowestDistanceHighestDistanceEnum3 var112 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var139 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var48 = new EnumConfig<>("SortPriority", "How to filter targets within range", var112, var139);
      Config var32 = this.register(var48);
      this.config8 = var32;
      Integer var116 = 1;
      Integer var142 = 1;
      Integer var156 = 10;
      NumberConfig var49 = new NumberConfig<>("MaxTargets", "How many entities to target at once", var116, var142, var156);
      Config var34 = this.register(var49);
      this.config9 = var34;
      SwitchRandomEnum2 var119 = SwitchRandomEnum2.Switch;
      SwitchRandomEnum2[] var144 = SwitchRandomEnum2.values();
      EnumConfig var50 = new EnumConfig<>("Mode", "mode", var119, var144, () -> {
         boolean var8;
         if (this.config9.getValue() > 1) {
            var8 = true;
         } else {
            var8 = false;
         }

         return var8;
      });
      Config var36 = this.register(var50);
      this.config10 = var36;
      Double var124 = 0.0;
      Double var148 = 3.0;
      Double var161 = 6.0;
      NumberConfig var51 = new NumberConfig<>("Range", "The maximum range the entity can be to attack it", var124, var148, var161);
      Config var38 = this.register(var51);
      this.config11 = var38;
      Double var129 = 0.0;
      Double var152 = 3.0;
      Double var164 = 6.0;
      NumberConfig var52 = new NumberConfig<>("WallsRange", "The maximum range the entity can be attacked through walls", var129, var152, var164);
      Config var40 = this.register(var52);
      this.z = var40;
      Float var133 = 0.0F;
      Float var155 = 11.0F;
      Float var166 = 60.0F;
      NumberConfig var53 = new NumberConfig<>("HitDelay", "How fast you hit the entity", var133, var155, var166);
      Config var42 = this.register(var53);
      this.y = var42;
      shieldBreakerModule = this;
   }

   @Override
   protected void onDisable() {
      this.list.clear();
      this.intVal1 = 0;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            GameMode var13 = ErrorInHashHelper.method1866(MINECRAFTCLIENT.player);
            GameMode var3 = GameMode.SPECTATOR;
            if (var13 != var3) {
               if (!this.config1.getValue()) {
                  if (this.method753(true)) {
                     return;
                  }

                  boolean var21 = Blink.isFlag415();
                  if (var21) {
                     return;
                  }
               } else {
                  boolean var66 = Blink.isFlag415();
                  if (var66) {
                     return;
                  }
               }

               this.list.clear();
               List var25 = this.list;
               Comparator var55 = this.config8.getValue();
               int var61 = this.config9.getValue();
               ErrorInHashHelper.method1865(var25, var1x -> {
                  ClientPlayerEntity var56 = MINECRAFTCLIENT.player;
                  if (!var1x.equals(var56)) {
                     Entity var58 = MINECRAFTCLIENT.cameraEntity;
                     if (var1x.equals(var58)) {
                        return false;
                     }

                     if (var1x instanceof LivingEntity) {
                        if (((LivingEntity)var1x).isDead()) {
                           return false;
                        }

                        Entity var17 = var1x;
                        boolean var18 = var17.isAlive();
                        if (!var18) {
                           return false;
                        }
                     } else {
                        Entity var76 = var1x;
                        boolean var77 = var76.isAlive();
                        if (!var77) {
                           return false;
                        }
                     }

                     Vec3d var22 = MINECRAFTCLIENT.player.getEyePos();
                     Box var60 = var1x.getBoundingBox();
                     Vec3d var75 = Helper137.method1126(var22, var60);
                     Vec3d var26 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var61x = var75;
                     double var27 = var26.distanceTo(var61x);
                     double var67 = this.config11.getValue();
                     if (var27 > var67) {
                        return false;
                     }

                     if (!Helper149.method937(var1x)) {
                        Vec3d var35 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var62 = var75;
                        double var36 = var35.distanceTo(var62);
                        double var73 = this.z.getValue();
                        if (var36 > var73) {
                           return false;
                        }

                        Entity var40x = var1x;
                        boolean var41 = var40x instanceof PlayerEntity;
                        if (!var41) {
                           return false;
                        }
                     } else {
                        Entity var78 = var1x;
                        boolean var79 = var78 instanceof PlayerEntity;
                        if (!var79) {
                           return false;
                        }
                     }

                     PlayerEntity var6x = (PlayerEntity)var1x;
                     if (!var6x.isCreative() && var6x.isUsingItem()) {
                        MsgManager var49 = Managers.msgManager;
                        PlayerEntity var63 = var6x;
                        return var49.method566(var63) ? false : var6x.getActiveItem().getItem() instanceof ShieldItem;
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               }, var55, var61);
               if (!this.list.isEmpty()) {
                  Helper98 var30 = this.helper98;
                  Float var50 = this.y.getValue() * 50.0F;
                  if (var30.method1912(var50)) {
                     ScreenHotbarEnum var65 = this.config7.getValue();
                     Helper112 var32 = new Helper112(var0 -> var0.getItem() instanceof AxeItem, var65);
                     Helper112 var6 = var32.getHelper1121968();
                     int var7 = Managers.manager6.method77();
                     if (var6.isFlag84()) {
                        Helper112 var38 = var6;
                        int var51 = var7;
                        var38.setValue83(var51);
                        this.execute60();
                        Helper112 var40 = var6;
                        int var52 = var7;
                        var40.setValue199(var52);
                     }
                  }
               }
            }
         }
      }
   }

   private void execute60() {
      this.flag = true;
      if (this.list.size() > 1) {
         switch ((SwitchRandomEnum2)this.config10.getValue()) {
            case Switch:
               int var13 = this.intVal1;
               int var25 = this.list.size();
               if (var13 >= var25) {
                  this.intVal1 = 0;
               }

               List var28 = this.list;
               int var42 = this.intVal1;
               int var46 = var42 + 1;
               this.intVal1 = var46;
               Entity var30 = (Entity)var28.get(var42);
               this.setValue983(var30);
               break;
            case Random:
               List var33 = this.list;
               Random var40 = RANDOM;
               int var45 = this.list.size();
               int var41 = var40.nextInt(var45);
               Entity var35 = (Entity)var33.get(var41);
               this.setValue983(var35);
               break;
            case Multi:
               this.list.forEach(this::setValue983);
         }
      } else {
         this.list.forEach(this::setValue983);
      }

      this.flag = false;
   }

   @EventListener(priority = 999999)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (this.flag && var1.getPacket417() instanceof EntityInterface var4) {
         INTERACTATTACKEnum var14 = var4.getType();
         INTERACTATTACKEnum var3 = INTERACTATTACKEnum.ATTACK;
         if (var14 == var3) {
            var4.setHandled(true);
         }
      }
   }

   private void setValue983(Entity var1) {
      Vec3d var5 = Helper137.method1020(var1.getBoundingBox());
      Vec3d var11 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var3 = var5;
      double var12 = var11.distanceTo(var3);
      double var56 = this.config11.getValue();
      if (var12 <= var56) {
         if (this.config2.getValue()) {
            float[] var6 = Helper110.method1962(var5);
            float var23 = var6[0];
            float var47 = var6[1];
            Helper110.method755(var23, var47);
         }

         if (Helper144.flag5) {
            ClientPlayNetworkHandler var42 = MINECRAFTCLIENT.player.networkHandler;
            boolean var62 = MINECRAFTCLIENT.player.isSneaking();
            PlayerInteractEntityC2SPacket var52 = PlayerInteractEntityC2SPacket.attack(var1, var62);
            var42.sendPacket(var52);
            MINECRAFTCLIENT.player.resetLastAttackedTicks();
         } else {
            ClientPlayerInteractionManager var26 = MINECRAFTCLIENT.interactionManager;
            ClientPlayerEntity var49 = MINECRAFTCLIENT.player;
            var26.attackEntity(var49, var1);
         }

         Sprint.flag = true;
         NormalPacketEnum6 var31 = this.config6.getValue();
         Hand var50 = Hand.MAIN_HAND;
         var31.swing(var50);
         if (this.config2.getValue()) {
            Managers.manager8.execute51();
         }

         this.helper98.execute1919();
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
      String var7;
      if (!this.list.isEmpty()) {
         var7 = this.getEntity350().getName().getString();
      } else {
         var7 = super.getModuleData();
      }

      return var7;
   }
}
