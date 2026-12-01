package net.hachimi.client.impl.module.hud;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.LEFTMIDDLEEnum;
import net.hachimi.client.api.enums.LENGTHALPHABETICALEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LeftRightEnum;
import net.hachimi.client.api.enums.TopBottomEnum;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.module.HUD;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper122;
import net.hachimi.client.util.Helper85;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.DrawContext;

public class Modules extends Hud {
   Config<LENGTHALPHABETICALEnum> config13;
   Config<Boolean> config14;
   Config<LINEARSINEINEnum> config15;
   Config<LeftRightEnum> config16;
   Config<TopBottomEnum> config17;
   private List<Toggle> z;
   private float y;
   private float x;
   private boolean w;
   private boolean v;

   public Modules() {
      super("Modules", "");
      LENGTHALPHABETICALEnum var64 = LENGTHALPHABETICALEnum.LENGTH;
      LENGTHALPHABETICALEnum[] var75 = LENGTHALPHABETICALEnum.values();
      EnumConfig var38 = new EnumConfig<>("Ordering", "The ordering of the arraylist", var64, var75);
      Config var23 = this.register(var38);
      this.config13 = var23;
      Boolean var68 = false;
      BooleanConfig var39 = new BooleanConfig("BoundOnly", "Hide unbind modules", var68);
      Config var25 = this.register(var39);
      this.config14 = var25;
      LINEARSINEINEnum var70 = LINEARSINEINEnum.QUART_OUT;
      LINEARSINEINEnum[] var77 = LINEARSINEINEnum.values();
      EnumConfig var40 = new EnumConfig<>("Easing", "", var70, var77);
      Config var27 = this.register(var40);
      this.config15 = var27;
      LeftRightEnum var72 = LeftRightEnum.Auto;
      LeftRightEnum[] var78 = LeftRightEnum.values();
      EnumConfig var41 = new EnumConfig<>("X-Location", "", var72, var78);
      Config var29 = this.register(var41);
      this.config16 = var29;
      TopBottomEnum var74 = TopBottomEnum.Auto;
      TopBottomEnum[] var79 = TopBottomEnum.values();
      EnumConfig var42 = new EnumConfig<>("Y-Location", "", var74, var79);
      Config var31 = this.register(var42);
      this.config17 = var31;
      this.execute52();
      Config var16 = this.config1;
      Float var33 = 2.0F;
      var16.setValue(var33);
      Config var18 = this.config2;
      Float var35 = 1.0F;
      var18.setValue(var35);
      Config var20 = this.config6;
      LEFTMIDDLEEnum var36 = LEFTMIDDLEEnum.RIGHT;
      var20.setValue(var36);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var11 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var11 == var3) {
         Stream<Module> var14 = Managers.manager2.getList530().stream();
         Class<Toggle> var48 = Toggle.class;
         Object var95 = Objects.requireNonNull(var48);
         Stream<Module> var15 = var14.filter(var48::isInstance);
         Class<Toggle> var50 = Toggle.class;
         Object var96 = Objects.requireNonNull(var50);
         List<Toggle> var8 = var15.map(var50::cast).filter(Modules::method880).toList();

         for (Toggle var123 : var8) {
            if (var123.isFlag84()) {
               if (this.config14.getValue()) {
                  if (var123.getToJsonHelper98().method76() != -1) {
                     Toggle var47 = var123;
                     Modules var93 = this;
                     Toggle var105 = var123;
                     String var94 = var93.method876(var105);
                     var47.string2 = var94;
                  }
               } else {
                  Toggle var124 = var123;
                  Modules var125 = this;
                  Toggle var127 = var123;
                  String var126 = var125.method876(var127);
                  var124.string2 = var126;
               }
            }
         }

         Modules var23 = this;

         Modules var28;
         boolean var77;
         label66: {
            label65: {
               var23.z = switch ((LENGTHALPHABETICALEnum)this.config13.getValue()) {
                  case LENGTH -> Helper85.method1844(var8.stream(), Modules::method909).toList();
                  case ALPHABETICAL -> Helper85.method1844(var8.stream(), Modules::method910).toList();
                  default -> {
                     Object var4 = null;
                     Object var5 = null;
                     MatchException var58 = new MatchException((String)var4, (Throwable)var5);
                     throw var58;
                  }
               };
               LeftRightEnum var122 = this.config16.getValue();
               var28 = this;
               LeftRightEnum var63 = var122;
               LeftRightEnum var98 = LeftRightEnum.Right;
               if (var63 != var98) {
                  LeftRightEnum var64 = var122;
                  LeftRightEnum var99 = LeftRightEnum.Auto;
                  if (var64 != var99) {
                     break label65;
                  }

                  LEFTMIDDLEEnum var66 = this.getLEFTMIDDLEEnum904();
                  LEFTMIDDLEEnum var100 = LEFTMIDDLEEnum.RIGHT;
                  if (var66 != var100) {
                     LEFTMIDDLEEnum var68 = this.getLEFTMIDDLEEnum904();
                     LEFTMIDDLEEnum var101 = LEFTMIDDLEEnum.RIGHT_OFFSET;
                     if (var68 != var101) {
                        if (!this.getString89().isEmpty()) {
                           var77 = false;
                           break label66;
                        }

                        double var74 = this.method137();
                        double var111 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0;
                        if (var74 > var111) {
                           var77 = true;
                           break label66;
                        }
                        break label65;
                     }
                  }
               }

               var77 = true;
               break label66;
            }

            var77 = false;
         }

         Modules var33;
         boolean var88;
         var28.w = var77;
         TopBottomEnum var10 = this.config17.getValue();
         var33 = this;
         TopBottomEnum var78 = var10;
         TopBottomEnum var102 = TopBottomEnum.Bottom;
         label52:
         if (var78 != var102) {
            TopBottomEnum var79 = var10;
            TopBottomEnum var103 = TopBottomEnum.Auto;
            if (var79 == var103 && this.getString89().isEmpty()) {
               double var85 = this.method363();
               double var118 = MINECRAFTCLIENT.getWindow().getScaledHeight() / 2.0;
               if (var85 > var118) {
                  var88 = true;
                  break label52;
               }
            }

            var88 = false;
         } else {
            var88 = true;
         }

         var33.v = var88;
      }
   }

   @Override
   public void setValue869(DrawContext var1) {
      if (this.z != null) {
         LINEARSINEINEnum var9 = this.config15.getValue();
         double var10 = this.method137();
         double var12 = this.method363();
         if (this.v) {
            double var36 = var12;
            float var132 = this.x;
            float var160 = Helper12.method76();
            double var134 = var132 - var160;
            var12 = var36 + var134;
         }

         for (Toggle var15 : this.z) {
            double var186;
            String var188;
            float var189;
            Helper122 var190;
            byte var191;
            label59: {
               label58: {
                  if (var15.isFlag84()) {
                     if (!this.config14.getValue()) {
                        Toggle var193 = var15;
                        Helper122 var194 = var193.helper1221;
                        double var203 = 1.0;
                        long var207 = 300L;
                        LINEARSINEINEnum var192 = var9;
                        double var195 = var194.method2055(var203, var207, var192);
                        var186 = var195;
                        double var196 = var186;
                        double var205 = 0.0;
                        double var210;
                        int var197 = (var210 = var196 - var205) == 0.0 ? 0 : (var210 < 0.0 ? -1 : 1);
                        if (var197 <= 0) {
                           continue;
                        }
                        break label58;
                     }

                     if (var15.getToJsonHelper98().method76() != -1) {
                        Toggle var58 = var15;
                        Helper122 var59 = var58.helper1221;
                        double var116 = 1.0;
                        long var161 = 300L;
                        LINEARSINEINEnum var8 = var9;
                        double var60 = var59.method2055(var116, var161, var8);
                        var186 = var60;
                        double var62 = var186;
                        double var136 = 0.0;
                        double var211;
                        int var64 = (var211 = var62 - var136) == 0.0 ? 0 : (var211 < 0.0 ? -1 : 1);
                        if (var64 <= 0) {
                           continue;
                        }
                        break label58;
                     }

                     Toggle var101 = var15;
                     Helper122 var102 = var101.helper1221;
                     double var130 = 0.0;
                     long var168 = 300L;
                     LINEARSINEINEnum var185 = var9;
                     double var103 = var102.method2055(var130, var168, var185);
                     var186 = var103;
                     double var105 = var186;
                     double var158 = 0.0;
                     double var212;
                     int var107 = (var212 = var105 - var158) == 0.0 ? 0 : (var212 < 0.0 ? -1 : 1);
                     if (var107 <= 0) {
                        continue;
                     }
                  } else {
                     Toggle var198 = var15;
                     Helper122 var199 = var198.helper1221;
                     double var204 = 0.0;
                     long var208 = 300L;
                     LINEARSINEINEnum var209 = var9;
                     double var200 = var199.method2055(var204, var208, var209);
                     var186 = var200;
                     double var201 = var186;
                     double var206 = 0.0;
                     double var213;
                     int var202 = (var213 = var201 - var206) == 0.0 ? 0 : (var213 < 0.0 ? -1 : 1);
                     if (var202 <= 0) {
                        continue;
                     }
                  }

                  var188 = var15.string2;
                  var189 = Helper12.method71(var188);
                  var190 = var15.helper122;
                  var191 = 0;
                  break label59;
               }

               var188 = var15.string2;
               var189 = Helper12.method71(var188);
               var190 = var15.helper122;
               var191 = 1;
            }

            Helper122 var73 = var190;
            float var118 = var189;
            float var139 = var191;
            double var120 = var118 * var139;
            LINEARSINEINEnum var180 = var9;
            double var16 = var73.method2055(var120, 300L, var180);
            int var77;
            if (HUD.getHUDModule472() != null) {
               HUD var100 = HUD.getHUDModule472();
               double var128 = var12;
               var77 = var100.method802(var128);
            } else {
               var77 = -1;
            }

            int var78 = var77;
            float var126 = (float)Math.clamp(var186, 0.0, 1.0);
            int var19 = Helper116.method1983(var78, var126);
            float var99;
            if (this.w) {
               double var93 = var10;
               double var154 = this.y;
               double var95 = var93 + var154;
               double var156 = var16;
               var99 = (float)(var95 - var156);
            } else {
               double var82 = var10;
               double var141 = var189;
               double var84 = var82 - var141;
               double var143 = var16;
               var99 = (float)(var84 + var143);
            }

            float var20 = var99;
            String var145 = var188;
            float var167 = var20;
            float var171 = (float)var12 + 1.0F;
            int var184 = var19;
            this.method195(var1, var145, var167, var171, var184);
            double var89 = var12;
            double var146 = var186;
            double var173 = Helper12.method76();
            double var148 = var146 * var173;
            byte var179;
            if (this.v) {
               var179 = -1;
            } else {
               var179 = 1;
            }

            double var177 = var179;
            double var150 = var148 * var177;
            var12 = var89 + var150;
         }
      }
   }

   @Override
   public void execute59() {
      if (this.z != null) {
         LINEARSINEINEnum var8 = this.config15.getValue();
         float var9 = 0.0F;
         float var10 = 0.0F;

         for (Toggle var12 : this.z) {
            double var60;
            if (var12.isFlag84()) {
               if (this.config14.getValue()) {
                  if (var12.getToJsonHelper98().method76() == -1) {
                     var60 = 0.0;
                  } else {
                     var60 = 1.0;
                  }
               } else {
                  var60 = 1.0;
               }
            } else {
               var60 = 0.0;
            }

            double var13 = var60;
            Helper122 var46 = var12.helper1221;
            double var64 = var13;
            LINEARSINEINEnum var7 = var8;
            double var15 = var46.method2055(var64, 300L, var7);
            if (!(var15 <= 0.0)) {
               float var52 = var10;
               float var68 = (float)var15;
               float var72 = Helper12.method76();
               float var69 = var68 * var72;
               var10 = var52 + var69;
               float var17 = Helper12.method71(var12.string2);
               float var58 = var9;
               float var70 = var17;
               var9 = Math.max(var58, var70);
            }
         }

         float var2 = var9;
         this.y = var2;
         float var62 = var10;
         this.x = var62;
      }
   }

   @Override
   public void onDisable() {
      Object var2 = null;
      this.z = (List<Toggle>)var2;
   }

   private String method876(Module var1) {
      String var7 = var1.getModuleData();
      String var27;
      if (var7 != null) {
         if (var7.equals("ARRAYLIST_INFO")) {
            var27 = "";
         } else {
            var27 = var7;
         }
      } else {
         var27 = "";
      }

      String var8 = this.method387(var27);
      if (var8.isEmpty()) {
         return var1.getName();
      }

      String var21;
      if (this.w) {
         String var19 = var1.getName();
         String var24 = var8;
         var21 = var19 + " " + var24;
      } else {
         String var20 = var8;
         String var26 = var1.getName();
         var21 = var20 + " §r" + var26;
      }

      return var21;
   }

   private String method387(String var1) {
      String var5;
      if (!var1.isEmpty()) {
         var5 = "§7[§f" + var1 + "§7]";
      } else {
         var5 = "";
      }

      return var5;
   }

   @Override
   public float method366() {
      float var3 = this.y;
      float var5 = super.method366();
      return var3 + var5;
   }

   @Override
   public float method429() {
      float var3 = this.x;
      float var5 = super.method429();
      return var3 + var5;
   }

   static Integer method909(Toggle var0) {
      return -Helper12.method71(var0.string2);
   }

   static String method910(Toggle var0) {
      return var0.string2;
   }

   static boolean method880(Toggle var0) {
      boolean var3;
      if (!var0.isHidden()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
