package net.hachimi.client.impl.module;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.GameRendererShouldRenderBlockOutlineEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public class BlockHighlight extends Toggle {
   private final Map<Box, Animation> map;
   Config<LinesSidesEnum> config1;
   Config<Boolean> config2;
   Config<Float> config6;
   Config<Color> config7;
   Config<Color> config8;
   Config<Boolean> config9;
   Config<Integer> config10;
   private double doubleVal;

   public BlockHighlight() {
      super("BlockHighlight", "Highlights the block the player is facing", COMBATMISCEnum.RENDER);
      HashMap var22 = new HashMap();
      this.map = var22;
      LinesSidesEnum var83 = LinesSidesEnum.Lines;
      LinesSidesEnum[] var106 = LinesSidesEnum.values();
      EnumConfig var39 = new EnumConfig<>("Shape", "Box rendering mode", var83, var106);
      Config var24 = this.register(var39);
      this.config1 = var24;
      Boolean var87 = false;
      BooleanConfig var40 = new BooleanConfig("Debug-Entities", "Highlights entity bounding boxes for debug purposes", var87);
      Config var26 = this.register(var40);
      this.config2 = var26;
      Float var91 = 1.0F;
      Float var110 = 1.0F;
      Float var117 = 5.0F;
      NumberConfig var41 = new NumberConfig<>("Width", "The line width of the highlight", var91, var110, var117);
      Config var28 = this.register(var41);
      this.config6 = var28;
      Color var94 = new Color(255, 0, 0, 60);
      ColorConfig var42 = new ColorConfig("Side", "The color of the sides", var94);
      Config var30 = this.register(var42);
      this.config7 = var30;
      Color var97 = new Color(255, 0, 0, 255);
      ColorConfig var43 = new ColorConfig("Line", "The color of the lines", var97);
      Config var32 = this.register(var43);
      this.config8 = var32;
      Boolean var101 = false;
      BooleanConfig var44 = new BooleanConfig("Fade", "Fades the block highlight", var101);
      Config var34 = this.register(var44);
      this.config9 = var34;
      Integer var105 = 0;
      Integer var116 = 200;
      Integer var121 = 1000;
      NumberConfig var45 = new NumberConfig<>("Fade-Time", "Timer for the fade", var105, var116, var121);
      Config var36 = this.register(var45);
      this.config10 = var36;
   }

   @Override
   public String getModuleData() {
      if (MINECRAFTCLIENT.world == null) {
         return super.getModuleData();
      }

      if (MINECRAFTCLIENT.crosshairTarget instanceof BlockHitResult var6) {
         ClientWorld var18 = MINECRAFTCLIENT.world;
         BlockPos var25 = var6.getBlockPos();
         if (var18.getBlockState(var25).isAir()) {
            return super.getModuleData();
         }

         String var33 = "0.0";
         DecimalFormat var30 = new DecimalFormat(var33);
         BlockHighlight var31 = this;
         double var32 = var31.doubleVal;
         return var30.format(var32);
      } else {
         String var29 = "0.0";
         DecimalFormat var23 = new DecimalFormat(var29);
         BlockHighlight var26 = this;
         double var27 = var26.doubleVal;
         return var23.format(var27);
      }
   }

   @Override
   public void onDisable() {
      this.map.clear();
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.helper6 != null) {
            if (!this.config9.getValue() && !this.map.isEmpty()) {
               this.map.clear();
            }

            Box var14 = null;
            HitResult var15 = MINECRAFTCLIENT.crosshairTarget;
            Iterator var16;
            if (var15 != null) {
               label74: {
                  Vec3d var265 = Managers.manager7.getVec3d374();
                  if (this.config2.getValue()) {
                     Type var106 = var15.getType();
                     Type var156 = Type.ENTITY;
                     if (var106 == var156) {
                        var14 = ((EntityHitResult)var15).getEntity().getBoundingBox();
                        Vec3d var157 = var265;
                        Vec3d var182 = var15.getPos();
                        double var158 = var157.distanceTo(var182);
                        this.doubleVal = var158;
                        if (this.config9.getValue()) {
                           Map var119 = this.map;
                           Box var160 = var14;
                           float var224 = this.config10.getValue().intValue();
                           Animation var183 = new Animation(true, var224);
                           Object var120 = var119.put(var160, var183);
                        }
                        break label74;
                     }

                     HitResult var129 = var15;
                     Type var130 = var129.getType();
                     Type var162 = Type.BLOCK;
                     if (var130 != var162) {
                        break label74;
                     }
                  } else {
                     HitResult var275 = var15;
                     Type var276 = var275.getType();
                     Type var277 = Type.BLOCK;
                     if (var276 != var277) {
                        break label74;
                     }
                  }

                  BlockPos var267 = ((BlockHitResult)var15).getBlockPos();
                  ClientWorld var135 = MINECRAFTCLIENT.world;
                  BlockPos var163 = var267;
                  BlockState var137 = var135.getBlockState(var163);
                  ClientWorld var165 = MINECRAFTCLIENT.world;
                  BlockPos var188 = var267;
                  VoxelShape var269 = var137.getOutlineShape(var165, var188);
                  if (var269.isEmpty()) {
                     return;
                  }

                  Box var270 = var269.getBoundingBox();
                  double var191 = var267.getX();
                  double var211 = var270.minX;
                  double var193 = var191 + var211;
                  double var215 = var267.getY();
                  double var231 = var270.minY;
                  double var217 = var215 + var231;
                  double var235 = var267.getZ();
                  double var239 = var270.minZ;
                  double var237 = var235 + var239;
                  double var243 = var267.getX();
                  double var247 = var270.maxX;
                  double var245 = var243 + var247;
                  double var251 = var267.getY();
                  double var255 = var270.maxY;
                  double var253 = var251 + var255;
                  double var259 = var267.getZ();
                  double var263 = var270.maxZ;
                  double var261 = var259 + var263;
                  Box var143 = new Box(var193, var217, var237, var245, var253, var261);
                  var14 = var143;
                  Vec3d var166 = var265;
                  Vec3d var196 = var15.getPos();
                  double var167 = var166.distanceTo(var196);
                  this.doubleVal = var167;
                  if (this.config9.getValue()) {
                     Map var151 = this.map;
                     Box var169 = var14;
                     float var230 = this.config10.getValue().intValue();
                     Animation var197 = new Animation(true, var230);
                     Object var152 = var151.put(var169, var197);
                  }
               }

               if (!this.config9.getValue()) {
                  if (var14 != null) {
                     Helper6 var128 = var1.helper6;
                     Box var161 = var14;
                     Color var187 = this.config7.getValue();
                     Color var201 = this.config8.getValue();
                     LinesSidesEnum var209 = this.config1.getValue();
                     var128.method121(var161, var187, var201, var209);
                  }

                  return;
               }

               BlockHighlight var45 = this;
               Map var46 = var45.map;
               Set var47 = var46.entrySet();
               Iterator var48 = var47.iterator();
               var16 = var48;
            } else {
               if (!this.config9.getValue()) {
                  return;
               }

               BlockHighlight var271 = this;
               Map var272 = var271.map;
               Set var273 = var272.entrySet();
               Iterator var274 = var273.iterator();
               var16 = var274;
            }

            while (var16.hasNext()) {
               Entry var17 = (Entry)var16.next();
               Box var18 = (Box)var17.getKey();
               ((Animation)var17.getValue()).setValue2027(false);
               if (!(((Animation)var17.getValue()).method2029() < 0.009999999776482582)) {
                  double var71 = this.config7.getValue().getAlpha();
                  double var173 = ((Animation)var17.getValue()).method2029();
                  int var19 = (int)(var71 * var173);
                  double var81 = this.config8.getValue().getAlpha();
                  double var178 = ((Animation)var17.getValue()).method2029();
                  int var20 = (int)(var81 * var178);
                  Color var89 = this.config7.getValue();
                  int var153 = var19;
                  Color var21 = Helper116.method1985(var89, var153);
                  Color var94 = this.config8.getValue();
                  int var154 = var20;
                  Color var22 = Helper116.method1985(var94, var154);
                  Helper6 var97 = var1.helper6;
                  Box var155 = var18;
                  Color var180 = var21;
                  Color var6 = var22;
                  LinesSidesEnum var204 = this.config1.getValue();
                  var97.method121(var155, var180, var6, var204);
               }
            }
         }
      }
   }

   @EventListener
   public void onGameRendererShouldRenderBlockOutlineEvent(GameRendererShouldRenderBlockOutlineEvent var1) {
      var1.cancel();
   }
}
