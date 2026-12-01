package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.NEVERLOSECSSEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;

public class Hitmarker extends Toggle {
   private final Config<Boolean> config1;
   private final Config<Float> config2;
   private final Config<Float> config6;
   private final Config<Float> config7;
   private final Config<Color> config8;
   private final Config<Color> config9;
   private final Config<Boolean> config10;
   private final Config<NEVERLOSECSSEnum> config11;
   private final Config<Float> config12;
   private final Config<Boolean> config13;
   private final Config<Boolean> config14;
   private final Config<Boolean> config15;
   private final Config<Boolean> config16;
   private long longVal;
   private int intVal;
   private boolean flag;

   public Hitmarker() {
      super("Hitmarker", "Displays a hitmarker when you hit an entity", COMBATMISCEnum.RENDER);
      Boolean var143 = true;
      BooleanConfig var62 = new BooleanConfig("Draw", "Render the hitmarker on screen", var143);
      Config var31 = this.register(var62);
      this.config1 = var31;
      Float var147 = 0.1F;
      Float var191 = 3.0F;
      Float var212 = 10.0F;
      NumberConfig var63 = new NumberConfig<>("Length", "Length of each arm", var147, var191, var212, () -> this.config1.getValue());
      Config var33 = this.register(var63);
      this.config2 = var33;
      Float var151 = 0.5F;
      Float var194 = 1.0F;
      Float var214 = 3.0F;
      NumberConfig var64 = new NumberConfig<>("Time", "How long the marker stays visible", var151, var194, var214, () -> this.config1.getValue());
      Config var35 = this.register(var64);
      this.config6 = var35;
      Float var155 = 0.5F;
      Float var197 = 0.5F;
      Float var216 = 3.0F;
      NumberConfig var65 = new NumberConfig<>("FadeTime", "Fade-out duration at the end", var155, var197, var216, () -> this.config1.getValue());
      Config var37 = this.register(var65);
      this.config7 = var37;
      Color var158 = new Color(255, 255, 255, 200);
      ColorConfig var66 = new ColorConfig("Color", "Hitmarker line color", var158, true, false, () -> this.config1.getValue());
      Config var39 = this.register(var66);
      this.config8 = var39;
      Color var161 = new Color(0, 0, 0, 200);
      ColorConfig var67 = new ColorConfig("OutlineColor", "Hitmarker outline color", var161, true, false, () -> this.config1.getValue());
      Config var41 = this.register(var67);
      this.config9 = var41;
      Boolean var165 = false;
      BooleanConfig var68 = new BooleanConfig("Sound", "Play a sound on hit", var165);
      Config var43 = this.register(var68);
      this.config10 = var43;
      NEVERLOSECSSEnum var168 = NEVERLOSECSSEnum.NEVERLOSE;
      NEVERLOSECSSEnum[] var204 = NEVERLOSECSSEnum.values();
      EnumConfig var69 = new EnumConfig<>("SoundType", "Which hitmarker sound to play", var168, var204, () -> this.config10.getValue());
      Config var45 = this.register(var69);
      this.config11 = var45;
      Float var172 = 0.0F;
      Float var207 = 0.5F;
      Float var224 = 1.0F;
      NumberConfig var70 = new NumberConfig<>("Volume", "Sound volume", var172, var207, var224, () -> this.config10.getValue());
      Config var47 = this.register(var70);
      this.config12 = var47;
      Boolean var176 = true;
      BooleanConfig var71 = new BooleanConfig("Players", "Trigger on player hits", var176);
      Config var49 = this.register(var71);
      this.config13 = var49;
      Boolean var180 = false;
      BooleanConfig var72 = new BooleanConfig("Hostiles", "Trigger on hostile mob hits", var180);
      Config var51 = this.register(var72);
      this.config14 = var51;
      Boolean var184 = false;
      BooleanConfig var73 = new BooleanConfig("Animals", "Trigger on animal hits", var184);
      Config var53 = this.register(var73);
      this.config15 = var53;
      Boolean var188 = false;
      BooleanConfig var74 = new BooleanConfig("Crystals", "Trigger on end crystal hits", var188);
      Config var55 = this.register(var74);
      this.config16 = var55;
      this.longVal = -1L;
      this.intVal = 255;
      this.flag = false;
   }

   @Override
   public void onDisable() {
      this.longVal = -1L;
      this.intVal = 255;
      this.flag = false;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof EntityInterface var4) {
               INTERACTATTACKEnum var16 = var4.getType();
               INTERACTATTACKEnum var3 = INTERACTATTACKEnum.ATTACK;
               if (var16 == var3) {
                  Entity var33 = var4.getEntity();
                  if (var33 != null) {
                     Entity var20 = var33;
                     ClientPlayerEntity var27 = MINECRAFTCLIENT.player;
                     if (var20 != var27) {
                        Entity var28 = var33;
                        if (this.method576(var28)) {
                           long var29 = System.currentTimeMillis();
                           this.longVal = var29;
                           this.intVal = 255;
                           this.flag = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onInGameHudRenderEvent(InGameHudRenderEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.longVal != -1L) {
            if (this.flag) {
               this.flag = false;
               if (this.config10.getValue()) {
                  HachimiclientManager var35 = Managers.hachimiclientManager;
                  SoundEvent var97 = this.config11.getValue().getSoundEvent1654();
                  float var124 = this.config12.getValue();
                  var35.method738(var97, var124, 1.0F);
               }
            }

            long var36 = System.currentTimeMillis();
            long var126 = this.longVal;
            long var10 = var36 - var126;
            float var12 = this.config6.getValue() * 1000.0F;
            float var48 = (float)var10;
            float var99 = var12;
            if (var48 > var99) {
               this.longVal = -1L;
            } else {
               long var102 = var10;
               float var140 = var12;
               this.method1652(var102, var140);
               if (this.intVal > 0) {
                  if (this.config1.getValue()) {
                     DrawContext var13 = var1.getDrawContext386();
                     float var14 = var13.getScaledWindowWidth() / 2.0F;
                     float var15 = var13.getScaledWindowHeight() / 2.0F;
                     float var110 = this.config2.getValue();
                     float var16 = 2.0F + var110;
                     int var75 = this.config8.getValue().getRGB();
                     int var112 = this.intVal;
                     int var17 = Helper116.method1984(var75, var112);
                     int var81 = this.config9.getValue().getRGB();
                     int var114 = this.intVal;
                     int var18 = Helper116.method1984(var81, var114);

                     for (int var19 = 0; var19 < 2; var19++) {
                        int var92;
                        if (var19 == 0) {
                           var92 = var18;
                        } else {
                           var92 = var17;
                        }

                        int var20 = var92;
                        float var87;
                        if (var19 == 0) {
                           var87 = 1.0F;
                        } else {
                           var87 = 0.0F;
                        }

                        float var21 = var87;
                        DrawContext var88 = var13;
                        int var116 = var20;
                        float var128 = var14;
                        float var141 = var16;
                        float var129 = var128 - var141;
                        float var142 = var21;
                        float var130 = var129 - var142;
                        float var143 = var15;
                        float var7 = var16;
                        float var144 = var143 - var7;
                        float var161 = var21;
                        float var145 = var144 - var161;
                        float var163 = var14 - 2.0F;
                        float var180 = var21;
                        float var164 = var163 + var180;
                        float var182 = var15 - 2.0F;
                        float var199 = var21;
                        float var183 = var182 + var199;
                        method1653(var88, var116, var130, var145, var164, var183);
                        DrawContext var89 = var13;
                        int var117 = var20;
                        float var132 = var14 + 2.0F;
                        float var147 = var21;
                        float var133 = var132 - var147;
                        float var148 = var15;
                        float var165 = var16;
                        float var149 = var148 - var165;
                        float var166 = var21;
                        float var150 = var149 - var166;
                        float var167 = var14;
                        float var184 = var16;
                        float var168 = var167 + var184;
                        float var185 = var21;
                        float var169 = var168 + var185;
                        float var187 = var15 - 2.0F;
                        float var201 = var21;
                        float var188 = var187 + var201;
                        method1653(var89, var117, var133, var150, var169, var188);
                        DrawContext var90 = var13;
                        int var118 = var20;
                        float var134 = var14;
                        float var151 = var16;
                        float var135 = var134 - var151;
                        float var152 = var21;
                        float var136 = var135 - var152;
                        float var154 = var15 + 2.0F;
                        float var171 = var21;
                        float var155 = var154 - var171;
                        float var173 = var14 - 2.0F;
                        float var190 = var21;
                        float var174 = var173 + var190;
                        float var191 = var15;
                        float var202 = var16;
                        float var192 = var191 + var202;
                        float var203 = var21;
                        float var193 = var192 + var203;
                        method1653(var90, var118, var136, var155, var174, var193);
                        DrawContext var91 = var13;
                        int var119 = var20;
                        float var138 = var14 + 2.0F;
                        float var157 = var21;
                        float var139 = var138 - var157;
                        float var159 = var15 + 2.0F;
                        float var176 = var21;
                        float var160 = var159 - var176;
                        float var177 = var14;
                        float var194 = var16;
                        float var178 = var177 + var194;
                        float var195 = var21;
                        float var179 = var178 + var195;
                        float var196 = var15;
                        float var204 = var16;
                        float var197 = var196 + var204;
                        float var205 = var21;
                        float var198 = var197 + var205;
                        method1653(var91, var119, var139, var160, var179, var198);
                     }
                  }
               }
            }
         }
      }
   }

   private void method1652(long var1, float var3) {
      float var8 = this.config7.getValue() * 1000.0F;
      float var30 = var8;
      float var9 = var3 - var30;
      float var20 = (float)var1;
      float var31 = var9;
      if (var20 < var31) {
         this.intVal = 255;
      } else {
         float var24 = (float)var1;
         float var32 = var9;
         float var25 = var24 - var32;
         float var33 = var8;
         float var6 = var25 / var33;
         int var37 = (int)((1.0F - var6) * 255.0F);
         this.intVal = var37;
         int var44 = this.intVal;
         int var43 = Math.min(255, var44);
         int var39 = Math.max(0, var43);
         this.intVal = var39;
      }
   }

   private boolean method576(Entity var1) {
      label75: {
         label49: {
            label48: {
               if (this.config13.getValue()) {
                  if (var1 instanceof PlayerEntity) {
                     return true;
                  }

                  Hitmarker var9 = this;
                  Config var10 = var9.config14;
                  Object var11 = var10.getValue();
                  Boolean var12 = (Boolean)var11;
                  boolean var13 = var12;
                  if (!var13) {
                     break label48;
                  }
               } else {
                  Hitmarker var33 = this;
                  Config var34 = var33.config14;
                  Object var35 = var34.getValue();
                  Boolean var36 = (Boolean)var35;
                  boolean var37 = var36;
                  if (!var37) {
                     break label48;
                  }
               }

               if (var1 instanceof MobEntity) {
                  if (!(var1 instanceof AnimalEntity)) {
                     return true;
                  }

                  Hitmarker var18 = this;
                  Config var19 = var18.config15;
                  Object var20 = var19.getValue();
                  Boolean var21 = (Boolean)var20;
                  boolean var22 = var21;
                  if (!var22) {
                     break label75;
                  }
                  break label49;
               }
            }

            Hitmarker var38 = this;
            Config var39 = var38.config15;
            Object var40 = var39.getValue();
            Boolean var41 = (Boolean)var40;
            boolean var42 = var41;
            if (!var42) {
               break label75;
            }
         }

         if (var1 instanceof AnimalEntity) {
            return true;
         }

         Hitmarker var25 = this;
         Config var26 = var25.config16;
         Object var27 = var26.getValue();
         Boolean var28 = (Boolean)var27;
         boolean var29 = var28;
         if (!var29) {
            return false;
         }

         return var1 instanceof EndCrystalEntity;
      }

      Hitmarker var43 = this;
      Config var44 = var43.config16;
      Object var45 = var44.getValue();
      Boolean var46 = (Boolean)var45;
      boolean var47 = var46;
      return !var47 ? false : var1 instanceof EndCrystalEntity;
   }

   private static void method1653(DrawContext var0, int var1, float var2, float var3, float var4, float var5) {
      float var15 = var4 - var2;
      float var16 = var5 - var3;
      float var26 = Math.abs(var15);
      float var49 = Math.abs(var16);
      int var17 = (int)Math.ceil(Math.max(var26, var49));
      if (var17 <= 0) {
         MatrixStack var46 = var0.getMatrices();
         double var61 = var2;
         double var67 = var3;
         Helper12.method181(var46, var61, var67, 1.0, 1.0, var1);
      } else {
         int var18 = 0;

         while (true) {
            int var35 = var18;
            int var50 = var17;
            if (var35 > var50) {
               return;
            }

            float var37 = var18;
            float var52 = var17;
            float var19 = var37 / var52;
            float var53 = var15;
            float var8 = var19;
            float var54 = var53 * var8;
            float var20 = var2 + var54;
            float var55 = var16;
            float var63 = var19;
            float var56 = var55 * var63;
            float var21 = var3 + var56;
            MatrixStack var44 = var0.getMatrices();
            double var58 = var20;
            double var64 = var21;
            Helper12.method181(var44, var58, var64, 1.0, 1.0, var1);
            var18++;
         }
      }
   }
}
