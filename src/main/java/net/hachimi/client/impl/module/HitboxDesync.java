package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public class HitboxDesync extends Toggle {
   private static HitboxDesync hitboxDesyncModule;
   private static final double DOUBLEVAL = Double.longBitsToDouble(4602678819172646912L);
   private static final double DOUBLEVAL1 = Double.longBitsToDouble(4596374138859474279L);

   public HitboxDesync() {
      super("HitboxDesync", "Desynchronises your hitbox to confuse crystal auras", COMBATMISCEnum.EXPLOITS);
      hitboxDesyncModule = this;
   }

   public static HitboxDesync getHitboxDesyncModule1267() {
      return hitboxDesyncModule;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var18 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var18 == var3) {
         if (MINECRAFTCLIENT.world != null) {
            if (MINECRAFTCLIENT.player != null) {
               Direction var8 = MINECRAFTCLIENT.player.getHorizontalFacing();
               Vec3d var31 = Vec3d.of(BlockPos.ofFloored(MINECRAFTCLIENT.player.getBoundingBox().getCenter()));
               double var62 = DOUBLEVAL;
               double var6 = DOUBLEVAL;
               Vec3d var33 = var31.add(var62, 0.0, var6);
               Vector3f var77 = var8.getUnitVector();
               Vec3d var64 = new Vec3d(var77);
               double var69 = DOUBLEVAL1;
               Vec3d var65 = var64.multiply(var69);
               Vec3d var66 = var33.add(var65);
               Direction var71 = var8;
               Vec3d var11 = this.method1268(var66, var71);
               double var60;
               if (var11.x == 0.0) {
                  var60 = MINECRAFTCLIENT.player.getX();
               } else {
                  var60 = var11.x;
               }

               double var12 = var60;
               double var14 = MINECRAFTCLIENT.player.getY();
               double var53;
               if (var11.z == 0.0) {
                  var53 = MINECRAFTCLIENT.player.getZ();
               } else {
                  var53 = var11.z;
               }

               double var16 = var53;
               ClientPlayerEntity var56 = MINECRAFTCLIENT.player;
               double var67 = var12;
               double var78 = var14;
               double var80 = var16;
               var56.setPosition(var67, var78, var80);
               this.execute53();
            }
         }
      }
   }

   private Vec3d method1268(Vec3d var1, Direction var2) {
      float var8 = Math.abs(var2.getUnitVector().x());
      float var9 = Math.abs(var2.getUnitVector().y());
      float var10 = Math.abs(var2.getUnitVector().z());
      double var23 = var1.x;
      double var27 = var8;
      double var25 = var23 * var27;
      double var30 = var1.y;
      double var34 = var9;
      double var32 = var30 * var34;
      double var37 = var1.z;
      double var41 = var10;
      double var39 = var37 * var41;
      return new Vec3d(var25, var32, var39);
   }
}
