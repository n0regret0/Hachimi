package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BouncePitch40Enum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ElytraRoam extends Toggle {
   Config<BouncePitch40Enum> config1;
   Config<Boolean> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Float> config9;
   Config<Float> config10;
   Config<Float> config11;
   private boolean flag;
   private boolean flag12;
   private int intVal;
   private float floatVal;
   private Vec3d vec3d;

   public ElytraRoam() {
      super("ElytraRoam", "Automatically glides with elytra (Bounce or altitude hold)", COMBATMISCEnum.MOVEMENT);
      BouncePitch40Enum var98 = BouncePitch40Enum.Bounce;
      BouncePitch40Enum[] var127 = BouncePitch40Enum.values();
      EnumConfig var48 = new EnumConfig<>("Mode", "Roam mode", var98, var127);
      Config var26 = this.register(var48);
      this.config1 = var26;
      Boolean var102 = false;
      BooleanConfig var49 = new BooleanConfig("PacketArmor", "Allow gliding with chest armor via packet swap", var102);
      Config var28 = this.register(var49);
      this.config2 = var28;
      Float var106 = -90.0F;
      Float var131 = -40.0F;
      Float var147 = 90.0F;
      NumberConfig var50 = new NumberConfig<>("Pitch", "Glide pitch angle (Bounce only)", var106, var131, var147, () -> {
         Object var4 = this.config1.getValue();
         BouncePitch40Enum var2 = BouncePitch40Enum.Bounce;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var30 = this.register(var50);
      this.config6 = var30;
      Boolean var110 = true;
      BooleanConfig var51 = new BooleanConfig("AutoForward", "Auto press W (Bounce only)", var110, () -> {
         Object var4 = this.config1.getValue();
         BouncePitch40Enum var2 = BouncePitch40Enum.Bounce;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var32 = this.register(var51);
      this.config7 = var32;
      Boolean var114 = false;
      BooleanConfig var52 = new BooleanConfig("LagBoost", "Exploit lag boost on bounce (Bounce only)", var114, () -> {
         Object var4 = this.config1.getValue();
         BouncePitch40Enum var2 = BouncePitch40Enum.Bounce;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var34 = this.register(var52);
      this.config8 = var34;
      Float var118 = 50.0F;
      Float var140 = 150.0F;
      Float var149 = 170.0F;
      NumberConfig var53 = new NumberConfig<>("MaxSpeed", "Max glide speed km/h (Pitch40 only)", var118, var140, var149, () -> {
         Object var4 = this.config1.getValue();
         BouncePitch40Enum var2 = BouncePitch40Enum.Pitch40;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var36 = this.register(var53);
      this.config9 = var36;
      Float var122 = 10.0F;
      Float var143 = 25.0F;
      Float var151 = 70.0F;
      NumberConfig var54 = new NumberConfig<>("MinSpeed", "Min glide speed km/h (Pitch40 only)", var122, var143, var151, () -> {
         Object var4 = this.config1.getValue();
         BouncePitch40Enum var2 = BouncePitch40Enum.Pitch40;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var38 = this.register(var54);
      this.config10 = var38;
      Float var126 = -50.0F;
      Float var146 = 300.0F;
      Float var153 = 500.0F;
      NumberConfig var55 = new NumberConfig<>("Height", "Target altitude Y (Pitch40 only)", var126, var146, var153, () -> {
         Object var4 = this.config1.getValue();
         BouncePitch40Enum var2 = BouncePitch40Enum.Pitch40;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var40 = this.register(var55);
      this.config11 = var40;
      this.flag = false;
      this.flag12 = false;
      this.intVal = 0;
      this.floatVal = 0.0F;
      Object var45 = null;
      this.vec3d = (Vec3d)var45;
   }

   @Override
   protected void execute54() {
      boolean var7;
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.isOnGround()) {
         var7 = true;
      } else {
         var7 = false;
      }

      this.flag = var7;
   }

   @Override
   protected void onDisable() {
      this.flag12 = false;
      this.intVal = 0;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            double var19 = MINECRAFTCLIENT.player.prevX;
            double var22 = MINECRAFTCLIENT.player.prevY;
            double var25 = MINECRAFTCLIENT.player.prevZ;
            Vec3d var3 = new Vec3d(var19, var22, var25);
            this.vec3d = var3;
            switch ((BouncePitch40Enum)this.config1.getValue()) {
               case Bounce:
                  this.execute59();
                  break;
               case Pitch40:
                  this.execute60();
            }
         }
      }
   }

   private void execute59() {
      if (!MINECRAFTCLIENT.player.isOnGround()) {
         int var105 = this.intVal + 1;
         this.intVal = var105;
      } else {
         this.intVal = 0;
      }

      MINECRAFTCLIENT.options.jumpKey.setPressed(false);
      if (this.config7.getValue() && !this.flag) {
         MINECRAFTCLIENT.player.input.movementForward = 1.0F;
         MINECRAFTCLIENT.player.input.movementSideways = 0.0F;
      }

      if (this.flag) {
         if (MINECRAFTCLIENT.player.isOnGround()) {
            MINECRAFTCLIENT.player.jump();
            this.flag = false;
            return;
         }

         this.flag = false;
      }

      if (this.flag12) {
         this.execute62();
         this.flag12 = false;
      }

      this.execute61();
      if (!MINECRAFTCLIENT.player.isFallFlying()) {
         if (MINECRAFTCLIENT.player.isOnGround()) {
            this.flag12 = true;
         } else {
            this.execute62();
         }
      }

      label62:
      if (this.config8.getValue() && this.intVal > 1 && !MINECRAFTCLIENT.player.isTouchingWater() && this.vec3d != null) {
         double var63 = MINECRAFTCLIENT.player.getY();
         double var107 = this.vec3d.y;
         double var9 = var63 - var107;
         if (var9 > 0.3) {
            if (var9 < 0.5) {
               MinecraftClient var79 = MINECRAFTCLIENT;
               ClientPlayerEntity var80 = var79.player;
               Vec3d var81 = var80.getVelocity();
               Vec3d var11 = var81;
               MinecraftClient var82 = MINECRAFTCLIENT;
               ClientPlayerEntity var83 = var82.player;
               Vec3d var96 = var11;
               double var97 = var96.x;
               Vec3d var4 = var11;
               double var118 = var4.y;
               double var5 = 2.5;
               MinecraftClient var7 = MINECRAFTCLIENT;
               ClientPlayerEntity var127 = var7.player;
               int var128 = var127.age;
               byte var8 = 3;
               int var129 = var128 % var8;
               byte var133 = 1;
               int var130 = var129 + var133;
               double var131 = var130;
               double var122 = var5 * var131;
               double var120 = var118 + var122;
               Vec3d var124 = var11;
               double var125 = var124.z;
               var83.setVelocity(var97, var120, var125);
               break label62;
            }

            double var73 = var9;
            double var113 = 0.0;
            double var160;
            int var75 = (var160 = var73 - var113) == 0.0 ? 0 : (var160 < 0.0 ? -1 : 1);
            if (var75 < 0) {
               break label62;
            }
         } else {
            double var139 = var9;
            double var148 = 0.0;
            double var161;
            int var140 = (var161 = var139 - var148) == 0.0 ? 0 : (var161 < 0.0 ? -1 : 1);
            if (var140 < 0) {
               break label62;
            }
         }

         if (var9 < 0.1) {
            MinecraftClient var141 = MINECRAFTCLIENT;
            ClientPlayerEntity var142 = var141.player;
            Vec3d var143 = var142.getVelocity();
            Vec3d var138 = var143;
            MinecraftClient var144 = MINECRAFTCLIENT;
            ClientPlayerEntity var145 = var144.player;
            Vec3d var146 = var138;
            double var147 = var146.x;
            Vec3d var134 = var138;
            double var149 = var134.y;
            double var135 = 2.5;
            MinecraftClient var136 = MINECRAFTCLIENT;
            ClientPlayerEntity var154 = var136.player;
            int var155 = var154.age;
            byte var137 = 3;
            int var156 = var155 % var137;
            byte var159 = 1;
            int var157 = var156 + var159;
            double var158 = var157;
            double var151 = var135 * var158;
            double var150 = var149 + var151;
            Vec3d var152 = var138;
            double var153 = var152.z;
            var145.setVelocity(var147, var150, var153);
         }
      }

      boolean var101 = MINECRAFTCLIENT.player.isOnGround();
      this.flag = var101;
   }

   private void execute60() {
      if (!MINECRAFTCLIENT.player.isTouchingWater()) {
         if (!MINECRAFTCLIENT.player.isOnGround()) {
            this.execute61();
            if (!MINECRAFTCLIENT.player.isFallFlying()) {
               this.execute62();
            } else {
               double var53;
               if (this.vec3d != null) {
                  double var47 = MINECRAFTCLIENT.player.getX();
                  double var92 = this.vec3d.x;
                  double var49 = var47 - var92;
                  double var96 = MINECRAFTCLIENT.player.getZ();
                  double var106 = this.vec3d.z;
                  double var98 = var96 - var106;
                  var53 = Math.hypot(var49, var98) * 72.0;
               } else {
                  var53 = 0.0;
               }

               double var6 = var53;
               double var25 = MINECRAFTCLIENT.player.getY();
               double var67 = this.config11.getValue().floatValue();
               boolean var28;
               if (var25 >= var67) {
                  var28 = true;
               } else {
                  var28 = false;
               }

               boolean var8 = var28;
               double var29 = var6;
               double var74 = this.config10.getValue().floatValue();
               boolean var32;
               if (var29 < var74) {
                  var32 = true;
               } else {
                  var32 = false;
               }

               boolean var9 = var32;
               double var33 = var6;
               double var81 = this.config9.getValue().floatValue();
               boolean var36;
               if (var33 > var81) {
                  var36 = true;
               } else {
                  var36 = false;
               }

               boolean var10 = var36;
               if (!var8) {
                  if (var9) {
                     ElytraRoam var44 = this;
                     float var61 = var44.floatVal;
                     float var89 = 3.0F;
                     float var62 = var61 + var89;
                     var44.floatVal = var62;
                  } else if (var9 || var10) {
                     float var60 = this.floatVal - 3.0F;
                     this.floatVal = var60;
                  }
               } else {
                  ElytraRoam var108 = this;
                  float var109 = var108.floatVal;
                  float var111 = 3.0F;
                  float var110 = var109 + var111;
                  var108.floatVal = var110;
               }

               float var56 = MathHelper.clamp(this.floatVal, -40.0F, 40.0F);
               this.floatVal = var56;
               Manager8 var42 = Managers.manager8;
               float var87 = MINECRAFTCLIENT.player.getYaw();
               float var104 = this.floatVal;
               var42.method691("ElytraRoam", var87, var104);
            }
         }
      }
   }

   private void execute61() {
      ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
      EquipmentSlot var2 = EquipmentSlot.CHEST;
      ItemStack var10 = var9.getEquippedStack(var2);
      Item var39 = Items.ELYTRA;
      if (!var10.isOf(var39)) {
         if (this.config2.getValue()) {
            int var7 = this.method76();
            if (var7 != -1) {
               int var8 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
               if (var7 >= 9) {
                  ClientPlayerInteractionManager var26 = MINECRAFTCLIENT.interactionManager;
                  int var42 = var8;
                  int var3 = var7;
                  SlotActionType var5 = SlotActionType.SWAP;
                  ClientPlayerEntity var64 = MINECRAFTCLIENT.player;
                  var26.clickSlot(var42, var3, 8, var5, var64);
                  ClientPlayerInteractionManager var28 = MINECRAFTCLIENT.interactionManager;
                  int var43 = var8;
                  SlotActionType var59 = SlotActionType.SWAP;
                  ClientPlayerEntity var66 = MINECRAFTCLIENT.player;
                  var28.clickSlot(var43, 6, 8, var59, var66);
               } else {
                  ClientPlayerInteractionManager var38 = MINECRAFTCLIENT.interactionManager;
                  int var48 = var8;
                  int var58 = var7;
                  SlotActionType var63 = SlotActionType.SWAP;
                  ClientPlayerEntity var74 = MINECRAFTCLIENT.player;
                  var38.clickSlot(var48, 6, var58, var63, var74);
               }

               this.execute62();
               if (var7 >= 9) {
                  ClientPlayerInteractionManager var34 = MINECRAFTCLIENT.interactionManager;
                  int var46 = var8;
                  SlotActionType var61 = SlotActionType.SWAP;
                  ClientPlayerEntity var70 = MINECRAFTCLIENT.player;
                  var34.clickSlot(var46, 6, 8, var61, var70);
                  ClientPlayerInteractionManager var36 = MINECRAFTCLIENT.interactionManager;
                  int var47 = var8;
                  int var52 = var7;
                  SlotActionType var62 = SlotActionType.SWAP;
                  ClientPlayerEntity var72 = MINECRAFTCLIENT.player;
                  var36.clickSlot(var47, var52, 8, var62, var72);
               } else {
                  ClientPlayerInteractionManager var32 = MINECRAFTCLIENT.interactionManager;
                  int var45 = var8;
                  int var55 = var7;
                  SlotActionType var60 = SlotActionType.SWAP;
                  ClientPlayerEntity var68 = MINECRAFTCLIENT.player;
                  var32.clickSlot(var45, 6, var55, var60, var68);
               }
            }
         }
      }
   }

   private void execute62() {
      SingleplayerManager var1 = Managers.singleplayerManager;
      ClientPlayerEntity var7 = MINECRAFTCLIENT.player;
      Mode var4 = Mode.START_FALL_FLYING;
      ClientCommandC2SPacket var2 = new ClientCommandC2SPacket(var7, var4);
      var1.setValue612(var2);
      MINECRAFTCLIENT.player.startFallFlying();
   }

   private int method76() {
      PlayerInventory var3 = MINECRAFTCLIENT.player.getInventory();

      for (int var4 = 0; var4 < 36; var4++) {
         PlayerInventory var10 = var3;
         int var15 = var4;
         if (var10.getStack(var15).getItem() instanceof ElytraItem) {
            return var4;
         }
      }

      return -1;
   }
}
