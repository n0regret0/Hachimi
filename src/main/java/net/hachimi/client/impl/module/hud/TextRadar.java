package net.hachimi.client.impl.module.hud;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.LEFTMIDDLEEnum;
import net.hachimi.client.api.enums.LeftRightEnum;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.impl.manager.Manager13;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.module.PotionTracker;
import net.hachimi.client.impl.module.Socials;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Formatting;
import net.minecraft.util.Pair;

public class TextRadar extends Hud {
   private static TextRadar textRadarModule;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> z;
   Config<Color> y;
   Config<Boolean> x;
   Config<LeftRightEnum> w;
   final List<List<Pair<String, Integer>>> v;
   int u;

   public TextRadar() {
      super("TextRadar", "");
      Boolean var80 = false;
      BooleanConfig var39 = new BooleanConfig("Red", "", var80);
      Config var22 = this.register(var39);
      this.config13 = var22;
      Boolean var83 = false;
      BooleanConfig var40 = new BooleanConfig("Self", "", var83);
      Config var24 = this.register(var40);
      this.config14 = var24;
      Boolean var86 = true;
      BooleanConfig var41 = new BooleanConfig("Health", "", var86);
      Config var26 = this.register(var41);
      this.config15 = var26;
      Boolean var89 = true;
      BooleanConfig var42 = new BooleanConfig("Pops", "", var89);
      Config var28 = this.register(var42);
      this.config16 = var28;
      Boolean var92 = true;
      BooleanConfig var43 = new BooleanConfig("Distance", "", var92);
      Config var30 = this.register(var43);
      this.z = var30;
      Color var95 = new Color(16777215);
      ColorConfig var44 = new ColorConfig("Color", "The color for player", var95, false, false);
      Config var32 = this.register(var44);
      this.y = var32;
      Boolean var99 = false;
      BooleanConfig var45 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var99);
      Config var34 = this.register(var45);
      this.x = var34;
      LeftRightEnum var101 = LeftRightEnum.Auto;
      LeftRightEnum[] var104 = LeftRightEnum.values();
      EnumConfig var46 = new EnumConfig<>("X-Location", "", var101, var104);
      Config var36 = this.register(var46);
      this.w = var36;
      ArrayList var37 = new ArrayList();
      this.v = var37;
      textRadarModule = this;
   }

   @Override
   public void setValue869(DrawContext var1) {
      float var9;
      float var10;
      float var11;
      Iterator<List<Pair<String, Integer>>> var12;
      label64: {
         float var149;
         Iterator<List<Pair<String, Integer>>> var150;
         label56: {
            label55: {
               var9 = this.method363();
               var10 = this.method137();
               var11 = Helper12.method71(" ");
               Object var28 = this.w.getValue();
               LeftRightEnum var101 = LeftRightEnum.Right;
               if (var28 != var101) {
                  Object var31 = this.w.getValue();
                  LeftRightEnum var102 = LeftRightEnum.Auto;
                  if (var31 != var102) {
                     break label55;
                  }

                  LEFTMIDDLEEnum var33 = this.getLEFTMIDDLEEnum904();
                  LEFTMIDDLEEnum var103 = LEFTMIDDLEEnum.RIGHT;
                  if (var33 != var103) {
                     LEFTMIDDLEEnum var35 = this.getLEFTMIDDLEEnum904();
                     LEFTMIDDLEEnum var104 = LEFTMIDDLEEnum.RIGHT_OFFSET;
                     if (var35 != var104) {
                        if (!this.getString89().isEmpty()) {
                           TextRadar var43 = this;
                           List<List<Pair<String, Integer>>> var44 = var43.v;
                           Iterator<List<Pair<String, Integer>>> var45 = var44.iterator();
                           var12 = var45;
                           break label64;
                        }

                        double var40 = var10;
                        double var123 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0;
                        if (var40 > var123) {
                           float var160 = var10;
                           TextRadar var165 = this;
                           int var166 = var165.u;
                           float var167 = var166;
                           float var161 = var160 + var167;
                           var149 = var161;
                           TextRadar var162 = this;
                           List<List<Pair<String, Integer>>> var163 = var162.v;
                           Iterator<List<Pair<String, Integer>>> var164 = var163.iterator();
                           var150 = var164;
                           break label56;
                        }
                        break label55;
                     }
                  }
               }

               float var71 = var10;
               TextRadar var110 = this;
               int var111 = var110.u;
               float var112 = var111;
               float var72 = var71 + var112;
               var149 = var72;
               TextRadar var73 = this;
               List<List<Pair<String, Integer>>> var74 = var73.v;
               Iterator<List<Pair<String, Integer>>> var75 = var74.iterator();
               var150 = var75;
               break label56;
            }

            TextRadar var157 = this;
            List<List<Pair<String, Integer>>> var158 = var157.v;
            Iterator<List<Pair<String, Integer>>> var159 = var158.iterator();
            var12 = var159;
            break label64;
         }

         while (var150.hasNext()) {
            List<Pair<String, Integer>> var151 = var150.next();
            float var152 = 0.0F;

            for (Pair var154 : var151) {
               String var155 = ((String)var154.getLeft()).trim();
               float var156 = Helper12.method71(var155);
               String var127 = var155;
               float var130 = var149;
               float var136 = var156;
               float var131 = var130 - var136;
               float var137 = var152;
               float var132 = var131 - var137;
               float var139 = var9 + 1.0F;
               int var148 = (Integer)var154.getRight();
               this.method195(var1, var127, var132, var139, var148);
               float var97 = var152;
               float var114 = var156;
               float var128 = var11;
               float var115 = var114 + var128;
               var152 = var97 + var115;
            }

            float var99 = var9;
            float var117 = Helper12.method76();
            var9 = var99 + var117;
         }

         return;
      }

      while (var12.hasNext()) {
         List<Pair<String, Integer>> var13 = var12.next();
         float var14 = 0.0F;

         for (Pair var16 : var13) {
            String var17 = ((String)var16.getLeft()).trim();
            float var18 = Helper12.method71(var17);
            String var125 = var17;
            float var5 = var10;
            float var133 = var14;
            float var129 = var5 + var133;
            float var135 = var9 + 1.0F;
            int var143 = (Integer)var16.getRight();
            this.method195(var1, var125, var129, var135, var143);
            float var67 = var14;
            float var106 = var18;
            float var126 = var11;
            float var107 = var106 + var126;
            var14 = var67 + var107;
         }

         float var69 = var9;
         float var109 = Helper12.method76();
         var9 = var69 + var109;
      }
   }

   @Override
   public void execute59() {
      this.v.clear();
      this.u = 0;
      List var248 = MINECRAFTCLIENT.world.getPlayers();
      ArrayList var23 = new ArrayList(var248);
      ArrayList var7 = var23;
      ArrayList var24 = var7;
      Comparator var184 = Comparator.comparingDouble(TextRadar::method920);
      var24.sort(var184);
      Iterator var8 = var7.iterator();

      while (true) {
         PlayerEntity var9;
         ArrayList var10;
         StringBuilder var11;
         while (true) {
            if (!var8.hasNext()) {
               return;
            }

            label82: {
               label126: {
                  var9 = (PlayerEntity)var8.next();
                  if (this.x.getValue()) {
                     if (method917(var9)) {
                        continue;
                     }

                     PlayerEntity var39 = var9;
                     MinecraftClient var185 = MINECRAFTCLIENT;
                     ClientPlayerEntity var186 = var185.player;
                     if (var39 != var186) {
                        break label126;
                     }
                  } else {
                     PlayerEntity var300 = var9;
                     MinecraftClient var313 = MINECRAFTCLIENT;
                     ClientPlayerEntity var314 = var313.player;
                     if (var300 != var314) {
                        break label126;
                     }
                  }

                  if (!this.config14.getValue()) {
                     continue;
                  }

                  ArrayList var45 = new ArrayList();
                  var10 = var45;
                  TextRadar var46 = this;
                  List var47 = var46.v;
                  ArrayList var187 = var10;
                  boolean var48 = var47.add(var187);
                  StringBuilder var49 = new StringBuilder();
                  var11 = var49;
                  TextRadar var50 = this;
                  Config var51 = var50.config15;
                  Object var52 = var51.getValue();
                  Boolean var53 = (Boolean)var52;
                  boolean var54 = var53;
                  if (!var54) {
                     break;
                  }
                  break label82;
               }

               ArrayList var301 = new ArrayList();
               var10 = var301;
               TextRadar var302 = this;
               List var303 = var302.v;
               ArrayList var315 = var10;
               boolean var304 = var303.add(var315);
               StringBuilder var305 = new StringBuilder();
               var11 = var305;
               TextRadar var306 = this;
               Config var307 = var306.config15;
               Object var308 = var307.getValue();
               Boolean var309 = (Boolean)var308;
               boolean var310 = var309;
               if (!var310) {
                  break;
               }
            }

            Formatting var12 = method918(var9);
            StringBuilder var57 = var11;
            Formatting var188 = var12;
            StringBuilder var58 = var57.append(var188);
            float var60 = var9.getHealth();
            float var190 = var9.getAbsorptionAmount();
            double var13 = var60 + var190;
            StringBuilder var64 = var11;
            DecimalFormat var191 = DECIMALFORMAT;
            double var249 = var13;
            String var192 = var191.format(var249);
            StringBuilder var65 = var64.append(var192);
            StringBuilder var67 = var11.append(" ");
            break;
         }

         StringBuilder var68 = var11;
         Formatting var195 = Formatting.RESET;
         StringBuilder var69 = var68.append(var195);
         StringBuilder var70 = var11;
         String var198 = var9.getName().getString();
         StringBuilder var71 = var70.append(var198);
         if (this.z.getValue()) {
            StringBuilder var78 = var11.append(" ");
            StringBuilder var79 = var11;
            Formatting var201 = Formatting.WHITE;
            StringBuilder var80 = var79.append(var201);
            ClientPlayerEntity var82 = MINECRAFTCLIENT.player;
            PlayerEntity var202 = var9;
            double var291 = var82.distanceTo(var202);
            StringBuilder var86 = var11;
            DecimalFormat var203 = DECIMALFORMAT;
            double var253 = var291;
            String var204 = var203.format(var253);
            StringBuilder var87 = var86.append(var204);
            StringBuilder var89 = var11.append("m");
         }

         if (this.config16.getValue()) {
            int var182;
            if (Managers.manager13 != null) {
               Manager13 var181 = Managers.manager13;
               PlayerEntity var246 = var9;
               var182 = var181.method582(var246);
            } else {
               var182 = 0;
            }

            int var293 = var182;
            if (var293 > 0) {
               StringBuilder var98 = var11.append(" ");
               StringBuilder var99 = var11;
               int var257 = var293;
               Formatting var210 = this.method919(var257);
               StringBuilder var100 = var99.append(var210);
               StringBuilder var102 = var11.append("-");
               StringBuilder var103 = var11;
               int var213 = var293;
               StringBuilder var104 = var103.append(var213);
            }
         }

         int var180;
         label95: {
            if (Managers.msgManager != null) {
               MsgManager var106 = Managers.msgManager;
               String var216 = var9.getName().getString();
               if (var106.method56(var216) && Socials.getSocialsModule843() != null) {
                  var180 = Socials.getSocialsModule843().getColor368().getRGB();
                  break label95;
               }
            }

            var180 = this.y.getValue().getRGB();
         }

         int var294 = var180;
         ArrayList var111 = var10;
         String var278 = var11.toString();
         Integer var284 = var294;
         Pair var217 = new Pair<>(var278, var284);
         boolean var112 = var111.add(var217);
         PotionTracker var295 = PotionTracker.getPotionTrackerModule1336();
         if (var295 != null && var295.isFlag415()) {
            Map var118 = var295.getMap1309();
            PlayerEntity var218 = var9;
            List<StatusEffectInstance> var15 = (List<StatusEffectInstance>)var118.get(var218);
            if (var15 != null && !var15.isEmpty()) {
               HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var124 = new HashMap<>();
               HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var16 = var124;

               for (StatusEffectInstance var297 : var15) {
                  RegistryEntry<StatusEffect> var298 = var297.getEffectType();
                  HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var164 = var16;
                  RegistryEntry<StatusEffect> var238 = var298;
                  StatusEffectInstance var299 = var164.get(var238);
                  if (var299 != null) {
                     int var169 = var297.getAmplifier();
                     int var240 = var299.getAmplifier();
                     if (var169 < var240) {
                        continue;
                     }

                     int var171 = var297.getAmplifier();
                     int var242 = var299.getAmplifier();
                     if (var171 == var242) {
                        int var173 = var297.getDuration();
                        int var244 = var299.getDuration();
                        if (var173 >= var244) {
                           HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var311 = var16;
                           RegistryEntry<StatusEffect> var316 = var298;
                           StatusEffectInstance var317 = var297;
                           Object var312 = var311.put(var316, var317);
                        }
                        continue;
                     }
                  }

                  HashMap<RegistryEntry<StatusEffect>, StatusEffectInstance> var174 = var16;
                  RegistryEntry<StatusEffect> var245 = var298;
                  StatusEffectInstance var272 = var297;
                  Object var175 = var174.put(var245, var272);
               }

               for (StatusEffectInstance var18 : var16.values()) {
                  StringBuilder var137 = new StringBuilder();
                  StringBuilder var19 = var137;
                  StatusEffect var20 = var18.getEffectType().value();
                  StringBuilder var143 = var19.append(" ");
                  StringBuilder var144 = var19;
                  String var223 = var20.getName().getString();
                  StringBuilder var145 = var144.append(var223);
                  StringBuilder var147 = var19.append(" ");
                  StringBuilder var148 = var19;
                  int var228 = var18.getAmplifier() + 1;
                  StringBuilder var149 = var148.append(var228);
                  StringBuilder var151 = var19.append(" §7");
                  StringBuilder var152 = var19;
                  DecimalFormat var231 = DECIMALFORMAT;
                  double var267 = var18.getDuration() / 20.0;
                  String var232 = var231.format(var267);
                  StringBuilder var153 = var152.append(var232);
                  StringBuilder var154 = var11;
                  StringBuilder var233 = var19;
                  StringBuilder var155 = var154.append(var233);
                  ArrayList var156 = var10;
                  String var283 = var19.toString();
                  Integer var290 = Helper116.method1984(var20.getColor(), 255);
                  Pair var234 = new Pair<>(var283, var290);
                  boolean var157 = var156.add(var234);
               }
            }
         }

         int var236 = this.u;
         int var271 = Helper12.method71(var11.toString());
         int var237 = Math.max(var236, var271);
         this.u = var237;
      }
   }

   @Override
   public float method366() {
      float var4 = this.u;
      float var6 = super.method366();
      return var4 + var6;
   }

   @Override
   public float method429() {
      int var4 = this.v.size();
      int var2 = Helper12.method76();
      float var6 = var4 * var2;
      float var9 = super.method429();
      return var6 + var9;
   }

   public static boolean method917(LivingEntity var0) {
      for (ItemStack var3 : var0.getArmorItems()) {
         if (var3 != null && !var3.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public static Formatting method918(PlayerEntity var0) {
      float var7 = var0.getHealth();
      float var31 = var0.getAbsorptionAmount();
      double var5 = var7 + var31;
      if (var5 > 18.0) {
         return Formatting.GREEN;
      }

      if (var5 > 16.0) {
         return Formatting.DARK_GREEN;
      }

      if (var5 > 12.0) {
         return Formatting.YELLOW;
      }

      if (var5 > 8.0) {
         return Formatting.GOLD;
      }

      Formatting var28;
      if (var5 > 4.0) {
         var28 = Formatting.RED;
      } else {
         var28 = Formatting.DARK_RED;
      }

      return var28;
   }

   public Formatting method919(int var1) {
      if (textRadarModule != null) {
         if (textRadarModule.config13.getValue()) {
            return Formatting.RED;
         }

         int var10 = var1;
         byte var3 = 10;
         if (var10 > var3) {
            return Formatting.DARK_RED;
         }
      } else {
         int var21 = var1;
         byte var20 = 10;
         if (var21 > var20) {
            return Formatting.DARK_RED;
         }
      }

      if (var1 > 8) {
         return Formatting.RED;
      }

      if (var1 > 6) {
         return Formatting.GOLD;
      }

      if (var1 > 4) {
         return Formatting.YELLOW;
      }

      Formatting var19;
      if (var1 > 2) {
         var19 = Formatting.DARK_GREEN;
      } else {
         var19 = Formatting.GREEN;
      }

      return var19;
   }

   static double method920(AbstractClientPlayerEntity var0) {
      return MINECRAFTCLIENT.player.distanceTo(var0);
   }
}
