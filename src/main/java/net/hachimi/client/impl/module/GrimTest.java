package net.hachimi.client.impl.module;

import net.hachimi.client.api.LastSpoofedYawInterface;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.GrimTestEvent;
import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.client.mixin.ClientPlayerEntityAccessor;
import net.hachimi.client.mixin.FireworkRocketEntityAccessor;
import net.hachimi.client.util.CloneHelper;
import net.hachimi.client.util.Helper101;
import net.hachimi.client.util.Helper132;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class GrimTest extends Toggle {
   private static GrimTest grimTestModule;
   CloneHelper cloneHelper;
   CloneHelper cloneHelper1;

   public GrimTest() {
      super("GrimTest", "Allows you to change the acceleration of your firework", COMBATMISCEnum.MOVEMENT);
      CloneHelper var14 = method1396(0.0, 0.0, 0.0);
      this.cloneHelper = var14;
      CloneHelper var17 = method1396(0.0, 0.0, 0.0);
      this.cloneHelper1 = var17;
      grimTestModule = this;
   }

   public static GrimTest getGrimTestModule1391() {
      return grimTestModule;
   }

   @EventListener(priority = -99999)
   public void onEntityEvent(EntityEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntityAccessor var10 = (ClientPlayerEntityAccessor)(Object)MINECRAFTCLIENT.player;
         double var22 = var1.method138();
         double var45 = var10.getLastX();
         double var11 = var22 - var45;
         double var27 = var1.method139();
         double var48 = var10.getLastBaseY();
         double var13 = var27 - var48;
         double var32 = var1.method140();
         double var51 = var10.getLastZ();
         double var15 = var32 - var51;
         double var3 = var11;
         double var6 = var13;
         double var8 = var15;
         CloneHelper var38 = method1396(var3, var6, var8);
         this.cloneHelper = var38;
         double var42 = MINECRAFTCLIENT.player.getVelocity().x;
         double var56 = MINECRAFTCLIENT.player.getVelocity().y;
         double var61 = MINECRAFTCLIENT.player.getVelocity().z;
         CloneHelper var44 = method1396(var42, var56, var61);
         this.cloneHelper1 = var44;
      }
   }

   private float method137() {
      ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
      float var17 = MINECRAFTCLIENT.player.getYaw();
      float var19 = MINECRAFTCLIENT.player.getPitch();
      GrimTestEvent var1 = new GrimTestEvent(var15, var17, var19);
      GrimTestEvent var5 = var1;
      EventBus var6 = EventBus.INSTANCE;
      GrimTestEvent var14 = var5;
      boolean var7 = var6.dispatch(var14);
      float var13;
      if (var5.isCanceled()) {
         var13 = var5.floatVal1;
      } else {
         var13 = MINECRAFTCLIENT.player.getPitch();
      }

      return var13;
   }

   private Vec3d getVec3d349() {
      ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
      float var17 = MINECRAFTCLIENT.player.getYaw();
      float var19 = MINECRAFTCLIENT.player.getPitch();
      GrimTestEvent var1 = new GrimTestEvent(var15, var17, var19);
      GrimTestEvent var5 = var1;
      EventBus var6 = EventBus.INSTANCE;
      GrimTestEvent var14 = var5;
      boolean var7 = var6.dispatch(var14);
      Vec3d var13;
      if (var5.isCanceled()) {
         var13 = var5.getVec3d349();
      } else {
         var13 = MINECRAFTCLIENT.player.getRotationVector();
      }

      return var13;
   }

   public CloneHelper method1392(float var1, float var2) {
      float var8 = var2 * 0.017453292F;
      float var9 = var1 * 0.017453292F;
      float var10 = MathHelper.cos(var9);
      float var11 = MathHelper.sin(var9);
      float var12 = MathHelper.cos(var8);
      float var13 = MathHelper.sin(var8);
      float var25 = var11;
      float var31 = var12;
      double var27 = var25 * var31;
      double var32 = var13;
      float var6 = var10;
      float var7 = var12;
      double var35 = var6 * var7;
      return method1396(var27, var32, var35);
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (this.isFlag87()) {
         var1.cancel();
         Vec3d var8 = this.getVec3d349();
         CloneHelper var30 = this.cloneHelper1;
         double var31 = var8.x;
         double var34 = var8.y;
         double var36 = var8.z;
         CloneHelper var33 = method1396(var31, var34, var36);
         CloneHelper var20 = this.method1394(var30, var33);
         CloneHelper var9 = this.method1393(var20);
         double var22 = var9.doubleVal;
         var1.setValue359(var22);
         double var25 = var9.doubleVal1;
         var1.setValue360(var25);
         double var28 = var9.doubleVal2;
         var1.setValue361(var28);
         var1.cancel();
      }
   }

   private boolean isFlag87() {
      for (Entity var4 : MINECRAFTCLIENT.world.getEntities()) {
         if (var4 instanceof FireworkRocketEntity && ((FireworkRocketEntityAccessor)(Object)var4).hookWasShotByEntity()) {
            LivingEntity var21 = ((FireworkRocketEntityAccessor)(Object)var4).hookGetShooter();
            ClientPlayerEntity var23 = MINECRAFTCLIENT.player;
            if (var21 == var23) {
               return true;
            }
         }
      }

      return false;
   }

   public CloneHelper method1393(CloneHelper var1) {
      Vec3d var15 = this.getVec3d349();
      float var16 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedYaw();
      float var17 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedPitch();
      float var3 = var16;
      float var4 = var17;
      CloneHelper var18 = this.method1392(var3, var4);
      double var174 = var15.getX();
      double var61 = Math.min(-0.05, var174);
      double var281 = var18.method1889();
      double var178 = Math.min(-0.05, var281);
      double var19 = var61 + var178;
      double var181 = var15.getY();
      double var67 = Math.min(-0.05, var181);
      double var284 = var18.method1890();
      double var185 = Math.min(-0.05, var284);
      double var21 = var67 + var185;
      double var188 = var15.getZ();
      double var73 = Math.min(-0.05, var188);
      double var287 = var18.method1891();
      double var192 = Math.min(-0.05, var287);
      double var23 = var73 + var192;
      double var195 = var15.getX();
      double var79 = Math.max(0.05, var195);
      double var290 = var18.method1889();
      double var199 = Math.max(0.05, var290);
      double var25 = var79 + var199;
      double var202 = var15.getY();
      double var85 = Math.max(0.05, var202);
      double var293 = var18.method1890();
      double var206 = Math.max(0.05, var293);
      double var27 = var85 + var206;
      double var209 = var15.getZ();
      double var91 = Math.max(0.05, var209);
      double var296 = var18.method1891();
      double var213 = Math.max(0.05, var296);
      double var29 = var91 + var213;
      double var217 = var19 * 1.7;
      double var335 = Math.max(-1.7, var217);
      double var221 = var21 * 1.7;
      double var337 = Math.max(-1.7, var221);
      double var225 = var23 * 1.7;
      double var339 = Math.max(-1.7, var225);
      double var229 = var25 * 1.7;
      double var341 = Math.min(1.7, var229);
      double var233 = var27 * 1.7;
      double var343 = Math.min(1.7, var233);
      double var237 = var29 * 1.7;
      double var345 = Math.min(1.7, var237);
      double var119 = var335;
      double var239 = var337;
      double var310 = var339;
      double var9 = var341;
      double var11 = var343;
      double var13 = var345;
      Helper132 var31 = method1395(var119, var239, var310, var9, var11, var13);
      CloneHelper var32 = var1.getCloneHelper1899();
      CloneHelper var33 = var1.getCloneHelper1899();
      CloneHelper var241 = var32;
      CloneHelper var5 = var33;
      Helper132 var126 = new Helper132(var241, var5);
      Helper132 var34 = var126;
      Helper132 var128 = var34.getHelper1322096();
      double var243 = var31.doubleVal;
      double var313 = var1.method1889();
      double var245 = var243 - var313;
      double var35 = Math.min(0.0, var245);
      double var248 = var31.doubleVal1;
      double var316 = var1.method1890();
      double var250 = var248 - var316;
      double var37 = Math.min(0.0, var250);
      double var253 = var31.doubleVal2;
      double var319 = var1.method1891();
      double var255 = var253 - var319;
      double var39 = Math.min(0.0, var255);
      double var258 = var31.doubleVal3;
      double var322 = var1.method1889();
      double var260 = var258 - var322;
      double var41 = Math.max(0.0, var260);
      double var263 = var31.doubleVal4;
      double var325 = var1.method1890();
      double var265 = var263 - var325;
      double var43 = Math.max(0.0, var265);
      double var268 = var31.doubleVal5;
      double var328 = var1.method1891();
      double var270 = var268 - var328;
      double var45 = Math.max(0.0, var270);
      Helper132 var153 = var34;
      double var165 = var35;
      double var277 = var37;
      double var7 = var39;
      Helper132 var154 = var153.method2097(var165, var277, var7);
      Helper132 var155 = var34;
      double var167 = var41;
      double var279 = var43;
      double var333 = var45;
      Helper132 var156 = var155.method2098(var167, var279, var333);
      Vec3d var47 = this.getVec3d349().multiply(10.0);
      double var161 = var47.x;
      double var273 = var47.y;
      double var331 = var47.z;
      CloneHelper var163 = method1396(var161, var273, var331);
      CloneHelper var172 = var34.getCloneHelper2100();
      CloneHelper var276 = var34.getCloneHelper2099();
      return Helper101.method1922(var163, var172, var276);
   }

   public CloneHelper method1394(CloneHelper var1, CloneHelper var2) {
      float var17 = Helper101.method1925(this.method137());
      double var32 = var2.method1889();
      double var145 = var2.method1889();
      double var34 = var32 * var145;
      double var148 = var2.method1891();
      double var207 = var2.method1891();
      double var150 = var148 * var207;
      double var18 = Math.sqrt(var34 + var150);
      double var20 = var1.getCloneHelper1899().getCloneHelper1893().method1902();
      double var22 = var2.method1902();
      double var24 = Math.cos(var17);
      double var53 = var24;
      double var152 = var24;
      double var55 = var53 * var152;
      double var211 = var22 / 0.4;
      double var156 = Math.min(1.0, var211);
      double var265 = (float)(var55 * var156);
      double var26 = 0.08;
      if (MINECRAFTCLIENT.player.getVelocity().getY() <= 0.0) {
         RegistryEntry var28 = StatusEffects.SLOW_FALLING;
         ClientPlayerEntity var72 = MINECRAFTCLIENT.player;
         RegistryEntry var4 = var28;
         if (var72.hasStatusEffect(var4)) {
            var26 = Math.min(0.08, 0.01);
         }
      }

      double var6 = var26;
      double var246 = var265 * 0.75;
      double var213 = -1.0 + var246;
      double var180 = var6 * var213;
      CloneHelper var79 = var1.method1896(0.0, var180, 0.0);
      if (var1.method1890() < 0.0 && var18 > 0.0) {
         double var90 = var1.method1890() * -0.1;
         double var168 = var265;
         double var267 = var90 * var168;
         double var118 = var2.method1889();
         double var182 = var267;
         double var120 = var118 * var182;
         double var184 = var18;
         double var122 = var120 / var184;
         double var186 = var267;
         double var218 = var2.method1891();
         double var248 = var267;
         double var220 = var218 * var248;
         double var250 = var18;
         double var222 = var220 / var250;
         CloneHelper var95 = var1.method1896(var122, var186, var222);
      }

      if (var17 < 0.0F && var18 > 0.0) {
         double var101 = var20;
         double var174 = Helper101.method1927(var17);
         double var269 = var101 * var174 * 0.04;
         double var128 = -var2.method1889();
         double var188 = var269;
         double var130 = var128 * var188;
         double var190 = var18;
         double var132 = var130 / var190;
         double var194 = var269 * 3.2;
         double var229 = -var2.method1891();
         double var252 = var269;
         double var231 = var229 * var252;
         double var254 = var18;
         double var233 = var231 / var254;
         CloneHelper var108 = var1.method1896(var132, var194, var233);
      }

      if (var18 > 0.0) {
         double var135 = var2.method1889();
         double var196 = var18;
         double var137 = var135 / var196;
         double var198 = var20;
         double var139 = var137 * var198;
         double var201 = var1.method1889();
         double var143 = (var139 - var201) * 0.1;
         double var236 = var2.method1891();
         double var256 = var18;
         double var238 = var236 / var256;
         double var258 = var20;
         double var240 = var238 * var258;
         double var261 = var1.method1891();
         double var244 = (var240 - var261) * 0.1;
         CloneHelper var113 = var1.method1896(var143, 0.0, var244);
      }

      return var1;
   }

   private static Helper132 method1395(double var0, double var2, double var4, double var6, double var8, double var10) {
      return new Helper132(var0, var2, var4, var6, var8, var10);
   }

   private static CloneHelper method1396(double var0, double var2, double var4) {
      return new CloneHelper(var0, var2, var4);
   }
}
