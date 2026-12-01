package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.NormalMaceEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper109;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Follower extends BlockPlacer {
   private static Follower followerModule;
   private final List<Entity> list;
   private final Interface31 interface31;
   public final Config<NormalMaceEnum> config2;
   public final Config<LowestDistanceHighestDistanceEnum3> config6;
   public final Config<Double> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Double> config10;
   public final Config<Double> config11;
   public final Config<Double> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> z;

   public Follower() {
      super("Follower", "Follow your enemy", COMBATMISCEnum.MOVEMENT, 114514);
      ArrayList var26 = new ArrayList();
      this.list = var26;
      Helper98 var27 = new Helper98();
      this.interface31 = var27;
      NormalMaceEnum var113 = NormalMaceEnum.Normal;
      NormalMaceEnum[] var153 = NormalMaceEnum.values();
      EnumConfig var50 = new EnumConfig<>("Mode", "mode", var113, var153);
      Config var29 = this.register(var50);
      this.config2 = var29;
      LowestDistanceHighestDistanceEnum3 var116 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var155 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var51 = new EnumConfig<>("SortPriority", "How to filter targets within range", var116, var155);
      Config var31 = this.register(var51);
      this.config6 = var31;
      Double var121 = 0.0;
      Double var159 = 40.0;
      Double var176 = 300.0;
      NumberConfig var52 = new NumberConfig<>("Range", "The maximum range the entity can be to attack it", var121, var159, var176);
      Config var33 = this.register(var52);
      this.config7 = var33;
      Boolean var125 = false;
      BooleanConfig var53 = new BooleanConfig("Friend", "Follow your friend", var125);
      Config var35 = this.register(var53);
      this.config8 = var35;
      Boolean var129 = false;
      BooleanConfig var54 = new BooleanConfig("OnlyFlying", "Only working when you fly", var129);
      Config var37 = this.register(var54);
      this.config9 = var37;
      Double var134 = 0.0;
      Double var165 = 40.0;
      Double var179 = 300.0;
      NumberConfig var55 = new NumberConfig<>("FallDistance", "Rise height", var134, var165, var179, () -> {
         Object var4 = this.config2.getValue();
         NormalMaceEnum var2 = NormalMaceEnum.Mace;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var39 = this.register(var55);
      this.config10 = var39;
      Double var139 = 0.0;
      Double var169 = 1000.0;
      Double var182 = 3000.0;
      NumberConfig var56 = new NumberConfig<>("AttackDelay", "Add delays between attacks", var139, var169, var182, () -> {
         Object var4 = this.config2.getValue();
         NormalMaceEnum var2 = NormalMaceEnum.Mace;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var41 = this.register(var56);
      this.config11 = var41;
      Double var144 = 0.0;
      Double var173 = 2.0;
      Double var185 = 10.0;
      NumberConfig var57 = new NumberConfig<>("PredictTicks", "Lead target ticks ahead", var144, var173, var185);
      Config var43 = this.register(var57);
      this.config12 = var43;
      Boolean var148 = true;
      BooleanConfig var58 = new BooleanConfig("AutoSprint", "Sprint while following", var148);
      Config var45 = this.register(var58);
      this.config13 = var45;
      Boolean var152 = false;
      BooleanConfig var59 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var152);
      Config var47 = this.register(var59);
      this.z = var47;
      followerModule = this;
   }

   public static Follower getFollowerModule1390() {
      return followerModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      this.list.clear();
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            ElytraFly var8 = ElytraFly.getElytraFlyModule1374();
            if (this.config9.getValue()) {
               if (var8 == null) {
                  return;
               }

               if (!var8.isFlag765()) {
                  return;
               }

               Follower var29 = this;
               List var30 = var29.list;
               Follower var3 = this;
               Predicate<Entity> var112 = var3::method576;
               Follower var4 = this;
               Config var166 = var4.config6;
               Object var167 = var166.getValue();
               Comparator var168 = (Comparator)var167;
               byte var5 = 1;
               ErrorInHashHelper.method1861(var30, var112, var168, var5);
               Follower var31 = this;
               List var32 = var31.list;
               boolean var33 = var32.isEmpty();
               if (var33) {
                  return;
               }
            } else {
               Follower var353 = this;
               List var354 = var353.list;
               Follower var350 = this;
               Predicate<Entity> var358 = var350::method576;
               Follower var351 = this;
               Config var359 = var351.config6;
               Object var360 = var359.getValue();
               Comparator var361 = (Comparator)var360;
               byte var352 = 1;
               ErrorInHashHelper.method1861(var354, var358, var361, var352);
               Follower var355 = this;
               List var356 = var355.list;
               boolean var357 = var356.isEmpty();
               if (var357) {
                  return;
               }
            }

            Object var36 = this.config2.getValue();
            NormalMaceEnum var113 = NormalMaceEnum.Mace;
            if (var36 == var113) {
               for (Entity var10 : this.list) {
                  Vec3d var46 = var10.getEyePos();
                  double var115 = var10.getX();
                  double var186 = var10.prevX;
                  double var117 = var115 - var186;
                  double var192 = this.config12.getValue();
                  double var119 = var117 * var192;
                  double var195 = var10.getY();
                  double var247 = var10.prevY;
                  double var197 = var195 - var247;
                  double var253 = this.config12.getValue();
                  double var199 = var197 * var253;
                  double var256 = var10.getZ();
                  double var312 = var10.prevZ;
                  double var258 = var256 - var312;
                  double var318 = this.config12.getValue();
                  double var260 = var258 * var318;
                  Vec3d var11 = var46.add(var119, var199, var260);
                  if (var10 instanceof PlayerEntity var12) {
                     PlayerEntity var121 = var12;
                     if (this.method566(var121)) {
                        Vec3d var54 = var11;
                        PlayerEntity var169 = var12;
                        Vec3d var123 = this.method923(var169);
                        var11 = var54.add(var123);
                     }
                  }

                  Vec3d var124 = var11;
                  Vec3d var346 = this.method1019(var124);
                  if (var346 != null) {
                     Interface31 var60 = this.interface31;
                     Number var128 = this.config11.getValue();
                     Vec3d var66;
                     if (!var60.method1912(var128)) {
                        Vec3d var65 = var346;
                        double var266 = this.config10.getValue();
                        double var204 = 0.5 + var266;
                        var66 = var65.add(0.0, var204, 0.0);
                     } else {
                        var66 = var346;
                     }

                     float[] var14 = Helper110.method1962(var66);
                     float var130 = var14[0];
                     float var172 = var14[1];
                     this.method682(var130, var172);
                     return;
                  }
               }

               for (Entity var342 : this.list) {
                  Vec3d var85 = var342.getEyePos();
                  double var141 = var342.getX();
                  double var210 = var342.prevX;
                  double var143 = var141 - var210;
                  double var216 = this.config12.getValue();
                  double var145 = var143 * var216;
                  double var219 = var342.getY();
                  double var273 = var342.prevY;
                  double var221 = var219 - var273;
                  double var279 = this.config12.getValue();
                  double var223 = var221 * var279;
                  double var282 = var342.getZ();
                  double var321 = var342.prevZ;
                  double var284 = var282 - var321;
                  double var327 = this.config12.getValue();
                  double var286 = var284 * var327;
                  Vec3d var344 = var85.add(var145, var223, var286);
                  if (var342 instanceof PlayerEntity var347) {
                     PlayerEntity var147 = var347;
                     if (this.method566(var147)) {
                        Vec3d var93 = var344;
                        PlayerEntity var177 = var347;
                        Vec3d var149 = this.method923(var177);
                        var344 = var93.add(var149);
                     }
                  }

                  Vec3d var95 = var344;
                  double var292 = this.config10.getValue();
                  double var227 = 0.5 + var292;
                  Vec3d var348 = var95.add(0.0, var227, 0.0);
                  Vec3d var154 = MINECRAFTCLIENT.player.getPos();
                  Vec3d var178 = var348;
                  if (!this.method1118(var154, var178)) {
                     float[] var349 = Helper110.method1962(var348);
                     float var156 = var349[0];
                     float var181 = var349[1];
                     this.method682(var156, var181);
                     return;
                  }
               }

               Vec3d var339 = MINECRAFTCLIENT.player.getEyePos().add(0.0, 10.0, 0.0);
               Vec3d var137 = MINECRAFTCLIENT.player.getPos();
               Vec3d var173 = var339;
               if (!this.method1118(var137, var173)) {
                  float[] var341 = Helper110.method1962(var339);
                  float var139 = var341[0];
                  float var176 = var341[1];
                  this.method682(var139, var176);
               }
            } else {
               Entity var340 = this.list.getFirst();
               Vec3d var107 = var340.getEyePos();
               double var158 = var340.getX();
               double var231 = var340.prevX;
               double var160 = var158 - var231;
               double var237 = this.config12.getValue();
               double var162 = var160 * var237;
               double var240 = var340.getY();
               double var297 = var340.prevY;
               double var242 = var240 - var297;
               double var303 = this.config12.getValue();
               double var244 = var242 * var303;
               double var306 = var340.getZ();
               double var330 = var340.prevZ;
               double var308 = var306 - var330;
               double var336 = this.config12.getValue();
               double var310 = var308 * var336;
               float[] var345 = Helper110.method1962(var107.add(var162, var244, var310));
               float var165 = var345[0];
               float var184 = var345[1];
               this.method682(var165, var184);
            }
         }
      }
   }

   public Vec3d method1019(Vec3d var1) {
      Vec3d var8 = MINECRAFTCLIENT.player.getPos();
      Vec3d var4 = var8;
      if (!this.method1118(var1, var4)) {
         return var1;
      }

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var10 = -1; var10 <= 1; var10++) {
            double var30 = var9;
            double var34 = var10;
            Vec3d var11 = var1.add(var30, 0.5, var34);
            Vec3d var32 = var11;
            Vec3d var33 = var8;
            if (!this.method1118(var32, var33)) {
               return var11;
            }
         }
      }

      return null;
   }

   public boolean method1118(Vec3d var1, Vec3d var2) {
      ShapeType var6 = ShapeType.COLLIDER;
      FluidHandling var7 = FluidHandling.NONE;
      ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
      RaycastContext var3 = new RaycastContext(var1, var2, var6, var7, var17);
      RaycastContext var9 = var3;
      ClientWorld var11 = MINECRAFTCLIENT.world;
      RaycastContext var15 = var9;
      Type var13 = var11.raycast(var15).getType();
      Type var16 = Type.BLOCK;
      boolean var14;
      if (var13 == var16) {
         var14 = true;
      } else {
         var14 = false;
      }

      return var14;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.world != null && MINECRAFTCLIENT.player != null) {
         Packet var4 = var1.getPacket417();
         if (var4 instanceof EntityInterface) {
            INTERACTATTACKEnum var16 = ((EntityInterface)var4).getType();
            INTERACTATTACKEnum var3 = INTERACTATTACKEnum.ATTACK;
            if (var16 == var3) {
               this.interface31.execute1919();
            }
         }
      }
   }

   @EventListener(priority = -99)
   public void onKeyboardInputTickPreEvent(KeyboardInputTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && !this.list.isEmpty()) {
         MINECRAFTCLIENT.player.input.movementForward = 1.0F;
         MINECRAFTCLIENT.player.input.movementSideways = 0.0F;
         if (this.config13.getValue()) {
            MINECRAFTCLIENT.player.setSprinting(true);
         }
      }
   }

   public boolean isFlag764() {
      boolean var6;
      if (this.isFlag84()) {
         if (!this.list.isEmpty()) {
            var6 = true;
         } else {
            var6 = false;
         }
      } else {
         var6 = false;
      }

      return var6;
   }

   boolean method576(Entity var1) {
      ClientPlayerEntity var44 = MINECRAFTCLIENT.player;
      if (!var1.equals(var44)) {
         Entity var46 = MINECRAFTCLIENT.cameraEntity;
         if (var1.equals(var46)) {
            return false;
         }

         if (var1 instanceof PlayerEntity var5) {
            if (!var5.isDead() && var5.isAlive()) {
               if (var5.isCreative()) {
                  return false;
               }

               Vec3d var22 = MINECRAFTCLIENT.player.getEyePos();
               Vec3d var48 = var5.getPos();
               double var23 = var22.distanceTo(var48);
               double var55 = this.config7.getValue();
               if (var23 > var55) {
                  return false;
               }

               if (this.z.getValue()) {
                  if (Helper149.method917(var5)) {
                     return false;
                  }

                  Follower var35 = this;
                  Config var36 = var35.config8;
                  Object var37 = var36.getValue();
                  Boolean var38 = (Boolean)var37;
                  boolean var39 = var38;
                  if (var39) {
                     return true;
                  }
               } else {
                  Follower var57 = this;
                  Config var58 = var57.config8;
                  Object var59 = var58.getValue();
                  Boolean var60 = (Boolean)var59;
                  boolean var61 = var60;
                  if (var61) {
                     return true;
                  }
               }

               MsgManager var40 = Managers.msgManager;
               String var51 = var5.getName().getString();
               boolean var42;
               if (!var40.method56(var51)) {
                  var42 = true;
               } else {
                  var42 = false;
               }

               return var42;
            }

            return false;
         }
      }

      return false;
   }

   private boolean method566(PlayerEntity var1) {
      ItemStack var4 = var1.getMainHandStack();
      Item var3 = Items.SHIELD;
      boolean var9;
      if (!var4.isOf(var3)) {
         ItemStack var7 = var1.getOffHandStack();
         Item var10 = Items.SHIELD;
         if (var7.isOf(var10)) {
            var9 = true;
         } else {
            var9 = false;
         }
      } else {
         var9 = true;
      }

      return var9;
   }

   private Vec3d method923(PlayerEntity var1) {
      float var21 = var1.getYaw();
      Vec3d var5 = Helper109.method1425(0.0F, var21);
      double var11 = -var5.x;
      double var26 = -var5.z;
      Vec3d var6 = method1163(var11, var26);
      Vec3d var20;
      if (var6.lengthSquared() == 0.0) {
         var20 = Vec3d.ZERO;
      } else {
         var20 = var6.normalize().multiply(0.8);
      }

      return var20;
   }

   private static Vec3d method1163(double var0, double var2) {
      return new Vec3d(var0, 0.0, var2);
   }
}
