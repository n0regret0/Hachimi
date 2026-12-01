package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.VANILLANORMALEnum2;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.EntityStepCollisionEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager4;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.EqualsHelper;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class Step extends Toggle {
   Config<VANILLANORMALEnum2> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Float> config8;
   private boolean flag;
   private boolean flag9;
   private int intVal;

   public Step() {
      super("Step", "Allows you to step up blocks without jumping", COMBATMISCEnum.MOVEMENT);
      VANILLANORMALEnum2 var61 = VANILLANORMALEnum2.VANILLA;
      VANILLANORMALEnum2[] var78 = VANILLANORMALEnum2.values();
      EnumConfig var29 = new EnumConfig<>("Mode", "Step mode", var61, var78);
      Config var18 = this.register(var29);
      this.config1 = var18;
      Float var65 = 1.0F;
      Float var81 = 2.0F;
      Float var89 = 4.0F;
      NumberConfig var30 = new NumberConfig<>("Height", "The maximum height for stepping up blocks", var65, var81, var89);
      Config var20 = this.register(var30);
      this.config2 = var20;
      Boolean var69 = false;
      BooleanConfig var31 = new BooleanConfig("SafeDisable", "Disables when you step into a hole", var69);
      Config var22 = this.register(var31);
      this.config6 = var22;
      Boolean var73 = true;
      BooleanConfig var32 = new BooleanConfig("UseTimer", "Slows down packets by applying timer when stepping", var73, () -> {
         Object var4 = this.config1.getValue();
         VANILLANORMALEnum2 var2 = VANILLANORMALEnum2.NORMAL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var24 = this.register(var32);
      this.config7 = var24;
      Float var77 = 0.01F;
      Float var88 = 0.3F;
      Float var91 = 1.0F;
      NumberConfig var33 = new NumberConfig<>("TimerSpeed", "Timer speed while stepping", var77, var88, var91, () -> {
         Object var4 = this.config1.getValue();
         VANILLANORMALEnum2 var2 = VANILLANORMALEnum2.NORMAL;
         boolean var11;
         if (var4 == var2) {
            if (this.config7.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var26 = this.register(var33);
      this.config8 = var26;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void execute54() {
      this.flag = false;
      this.intVal = 0;
   }

   @Override
   public void onDisable() {
      this.flag = false;
      this.intVal = 0;
      this.execute59();
   }

   @EventListener(priority = -100)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            this.flag = false;
            if (this.intVal > 0) {
               BlockPos var21 = MINECRAFTCLIENT.player.getBlockPos();
               if (this.method438(var21)) {
                  if (this.config6.getValue()) {
                     this.execute53();
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onEntityStepCollisionEvent(EntityStepCollisionEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         label76: {
            HoleSnap var19 = HoleSnap.getHoleSnapModule1397();
            if (var19 != null) {
               if (var19.isFlag767()) {
                  return;
               }

               MinecraftClient var32 = MINECRAFTCLIENT;
               ClientPlayerEntity var33 = var32.player;
               boolean var34 = var33.isOnGround();
               if (!var34) {
                  break label76;
               }
            } else {
               MinecraftClient var197 = MINECRAFTCLIENT;
               ClientPlayerEntity var198 = var197.player;
               boolean var199 = var198.isOnGround();
               if (!var199) {
                  break label76;
               }
            }

            if (!(Managers.manager5.method137() > 0.0F)) {
               if (!MINECRAFTCLIENT.player.verticalCollision) {
                  Step var100 = this;
                  var100.execute59();
                  return;
               }

               StageEvent.EventStage var42 = var1.getStage();
               StageEvent.EventStage var101 = StageEvent.EventStage.PRE;
               if (var42 == var101) {
                  float var106 = this.config2.getValue();
                  var1.setValue358(var106);
               }

               StageEvent.EventStage var45 = var1.getStage();
               StageEvent.EventStage var107 = StageEvent.EventStage.POST;
               if (var45 != var107) {
                  return;
               }

               if (var1.method137() <= 0.6) {
                  this.execute59();
                  return;
               }

               Object var55 = this.config1.getValue();
               VANILLANORMALEnum2 var108 = VANILLANORMALEnum2.VANILLA;
               if (var55 == var108) {
                  int var110 = this.intVal + 1;
                  this.intVal = var110;
                  return;
               }

               if (this.config7.getValue() && !this.isFlag415()) {
                  Manager4 var64 = Managers.manager4;
                  float var115 = this.config8.getValue();
                  var64.setValue358(var115);
                  this.flag9 = true;
                  this.flag = true;
               }

               int var119 = this.intVal + 1;
               this.intVal = var119;
               float var22 = var1.method137();
               ArrayList<Double> var70 = new ArrayList<>();
               ArrayList<Double> var23 = var70;
               if (var22 <= 1.0F) {
                  ArrayList<Double> var95 = var23;
                  double var164 = var22;
                  Double var139 = 0.42 * var164;
                  boolean var96 = var95.add(var139);
                  ArrayList<Double> var97 = var23;
                  double var167 = var22;
                  Double var144 = 0.75 * var167;
                  boolean var98 = var97.add(var144);
               } else if (var22 <= 1.5) {
                  ArrayList<Double> var77 = var23;
                  Double var123 = 0.42;
                  Double var151 = 0.75;
                  Double var155 = 1.0;
                  Double var169 = 1.16;
                  Double var173 = 1.23;
                  Double var183 = 1.2;
                  List<Double> var124 = List.of(var123, var151, var155, var169, var173, var183);
                  boolean var78 = var77.addAll(var124);
               } else {
                  float var91 = var22;
                  float var130 = this.config2.getValue();
                  if (var91 <= var130) {
                     ArrayList<Double> var93 = var23;
                     Double var133 = 0.42;
                     Double var154 = 0.78;
                     Double var162 = 0.63;
                     Double var172 = 0.51;
                     Double var182 = 0.9;
                     Double var186 = 1.21;
                     Double var193 = 1.45;
                     Double var194 = 1.43;
                     List<Double> var134 = List.of(var133, var154, var162, var172, var182, var186, var193, var194);
                     boolean var94 = var93.addAll(var134);
                  }
               }

               if (var23.isEmpty()) {
                  return;
               }

               for (double var25 : var23) {
                  SingleplayerManager var90 = Managers.singleplayerManager;
                  double var158 = MINECRAFTCLIENT.player.getX();
                  double var176 = MINECRAFTCLIENT.player.getY();
                  double var14 = var25;
                  double var178 = var176 + var14;
                  double var189 = MINECRAFTCLIENT.player.getZ();
                  boolean var196 = MINECRAFTCLIENT.player.isOnGround();
                  PositionAndOnGround var125 = new PositionAndOnGround(var158, var178, var189, var196);
                  var90.setValue612(var125);
               }

               return;
            }
         }

         Step var200 = this;
         var200.execute59();
      }
   }

   public boolean isFlag87() {
      return this.flag;
   }

   private void execute59() {
      if (this.flag9) {
         Managers.manager4.setValue358(1.0F);
         this.flag9 = false;
      }
   }

   private boolean isFlag415() {
      Box var3 = MINECRAFTCLIENT.player.getBoundingBox();
      ClientWorld var7 = MINECRAFTCLIENT.world;
      Box var2 = var3;
      return var7.getStatesInBox(var2).anyMatch(var0 -> {
         Block var2x = Blocks.COBWEB;
         return var0.isOf(var2x);
      });
   }

   private boolean method438(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var4 = var2;
      Iterator var5 = Managers.errorInHashManager3.getSet63().iterator();

      while (var5.hasNext()) {
         Box var7 = ((EqualsHelper)var5.next()).method597(1.0);
         if (var7 != null) {
            Box var20 = var7;
            Box var25 = var4;
            if (var20.intersects(var25)) {
               return true;
            }
         }
      }

      return false;
   }
}
