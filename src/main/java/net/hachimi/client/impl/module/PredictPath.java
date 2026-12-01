package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.Helper140;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class PredictPath extends Toggle {
   private static final Map<PlayerEntity, Vec3d> MAP;
   private static final Map<PlayerEntity, Vec3d> MAP1;
   private static final Map<PlayerEntity, List<Vec3d>> MAP2;
   Config<Integer> config6;

   public PredictPath() {
      super("PredictPath", "", COMBATMISCEnum.RENDER);
      Integer var20 = 0;
      Integer var21 = 4;
      Integer var22 = 10;
      NumberConfig var15 = new NumberConfig<>("v", "", var20, var21, var22);
      Config var13 = this.register(var15);
      this.config6 = var13;
   }

   @Override
   public void onDisable() {
      MAP.clear();
      MAP1.clear();
      MAP2.clear();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.world != null) {
         StageEvent.EventStage var13 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var13 == var3) {
            for (PlayerEntity var6 : MINECRAFTCLIENT.world.getPlayers()) {
               Map<PlayerEntity, List<Vec3d>> var23 = MAP2;
               PlayerEntity var41 = var6;
               ArrayList<Vec3d> var4 = new ArrayList<>();
               List<Vec3d> var7 = var23.getOrDefault(var41, var4);
               var7.clear();
               Map<PlayerEntity, List<Vec3d>> var27 = MAP2;
               PlayerEntity var42 = var6;
               List<Vec3d> var52 = var7;
               Object var28 = var27.put(var42, var52);
               PlayerEntity var29 = var6;
               int var47 = this.config6.getValue();
               List<Vec3d> var53 = var7;
               Vec3d var8 = Helper140.method2148(var29, var47, var53);
               Vec3d var32 = var6.getPos();
               Vec3d var48 = var8;
               Vec3d var9 = var32.add(var48);
               Map<PlayerEntity, Vec3d> var34 = MAP1;
               PlayerEntity var49 = var6;
               Vec3d var54 = var9;
               Vec3d var10 = var34.getOrDefault(var49, var54);
               Map<PlayerEntity, Vec3d> var37 = MAP1;
               PlayerEntity var50 = var6;
               Vec3d var56 = var6.getPos();
               Vec3d var59 = var8;
               Vec3d var57 = var56.add(var59);
               Object var38 = var37.put(var50, var57);
               Map<PlayerEntity, Vec3d> var39 = MAP;
               PlayerEntity var51 = var6;
               Vec3d var58 = var10;
               Object var40 = var39.put(var51, var58);
            }
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.helper6 != null) {
            float var23 = var1.method137();

            for (PlayerEntity var25 : MINECRAFTCLIENT.world.getPlayers()) {
               Map var51 = MAP1;
               PlayerEntity var3 = var25;
               Vec3d var26 = (Vec3d)var51.get(var3);
               Map var54 = MAP;
               PlayerEntity var83 = var25;
               Vec3d var27 = (Vec3d)var54.get(var83);
               if (var26 != null && var27 != null) {
                  double var95 = var25.prevX;
                  double var119 = var25.getX();
                  double var165 = var25.prevX;
                  double var121 = var119 - var165;
                  double var168 = var23;
                  double var123 = var121 * var168;
                  double var97 = var95 + var123;
                  double var126 = var25.prevY;
                  double var171 = var25.getY();
                  double var223 = var25.prevY;
                  double var173 = var171 - var223;
                  double var226 = var23;
                  double var175 = var173 * var226;
                  double var128 = var126 + var175;
                  double var178 = var25.prevZ;
                  double var229 = var25.getZ();
                  double var262 = var25.prevZ;
                  double var231 = var229 - var262;
                  double var265 = var23;
                  double var233 = var231 * var265;
                  double var180 = var178 + var233;
                  Vec3d var59 = new Vec3d(var97, var128, var180);
                  Vec3d var28 = var59;
                  double var100 = var27.getX();
                  double var131 = var26.getX();
                  double var183 = var27.getX();
                  double var133 = var131 - var183;
                  double var186 = var23;
                  double var135 = var133 * var186;
                  double var102 = var100 + var135;
                  double var138 = var27.getY();
                  double var189 = var26.getY();
                  double var236 = var27.getY();
                  double var191 = var189 - var236;
                  double var239 = var23;
                  double var193 = var191 * var239;
                  double var140 = var138 + var193;
                  double var196 = var27.getZ();
                  double var242 = var26.getZ();
                  double var268 = var27.getZ();
                  double var244 = var242 - var268;
                  double var271 = var23;
                  double var246 = var244 * var271;
                  double var198 = var196 + var246;
                  Vec3d var60 = new Vec3d(var102, var140, var198);
                  Vec3d var29 = var60;
                  Color var30 = Settings.getSettingsModule836().method840(100);
                  Helper6 var64 = var1.helper6;
                  double var88 = var29.getX() - 0.1;
                  double var114 = var29.getY() + 0.2;
                  double var159 = var29.getZ() - 0.1;
                  double var217 = var29.getX() + 0.1;
                  double var256 = var29.getY();
                  double var275 = var29.getZ() + 0.1;
                  Color var280 = var30;
                  Color var20 = var30;
                  LinesSidesEnum var21 = LinesSidesEnum.Both;
                  var64.method117(var88, var114, var159, var217, var256, var275, var280, var20, var21, 0);
                  double var105 = var25.getX();
                  double var143 = var25.prevX;
                  double var107 = var105 - var143;
                  double var147 = var23 - 1.0F;
                  double var109 = var107 * var147;
                  double var150 = var25.getY();
                  double var201 = var25.prevY;
                  double var152 = var150 - var201;
                  double var205 = var23 - 1.0F;
                  double var154 = var152 * var205;
                  double var208 = var25.getZ();
                  double var249 = var25.prevZ;
                  double var210 = var208 - var249;
                  double var253 = var23 - 1.0F;
                  double var212 = var210 * var253;
                  Vec3d var65 = new Vec3d(var109, var154, var212);
                  Vec3d var31 = var65;
                  Vec3d var32 = var28;
                  Map<PlayerEntity, List<Vec3d>> var67 = MAP2;
                  PlayerEntity var90 = var25;
                  List<Vec3d> var33 = var67.get(var90);
                  if (var33 != null) {
                     for (Vec3d var78 : var33) {
                        Vec3d var91 = var31;
                        Vec3d var36 = var78.add(var91);
                        Helper6 var81 = var1.helper6;
                        double var93 = var32.x;
                        double var117 = var32.y;
                        double var163 = var32.z;
                        double var221 = var36.x;
                        double var260 = var36.y;
                        double var278 = var36.z;
                        Color var281 = Color.red;
                        var81.method104(var93, var117, var163, var221, var260, var278, var281, 2.0);
                        var32 = var36;
                     }
                  }
               }
            }
         }
      }
   }

   static {
      HashMap var0 = new HashMap();
      MAP = var0;
      HashMap var1 = new HashMap();
      MAP1 = var1;
      HashMap var2 = new HashMap();
      MAP2 = var2;
   }
}
