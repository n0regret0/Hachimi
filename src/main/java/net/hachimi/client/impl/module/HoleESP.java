package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.HashMap;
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
import net.hachimi.client.api.enums.OBSIDIANOBSIDIANBEDROCKEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.EqualsHelper;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper70;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Box;

public class HoleESP extends Toggle {
   private static HoleESP holeESPModule;
   private final Map<EqualsHelper, Animation> map;
   Config<Float> config1;
   Config<LinesSidesEnum> config2;
   Config<Boolean> config6;
   Config<Float> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Color> config14;
   Config<Color> config15;
   Config<Color> config16;
   Config<Color> config17;
   Config<Color> config18;
   Config<Color> config19;
   Config<Color> z;
   Config<Color> y;
   Config<Integer> x;

   public HoleESP() {
      super("HoleESP", "Displays nearby blast resistant holes", COMBATMISCEnum.RENDER);
      HashMap var35 = new HashMap();
      this.map = var35;
      Float var193 = 3.0F;
      Float var258 = 5.0F;
      Float var294 = 25.0F;
      NumberConfig var76 = new NumberConfig<>("Range", "Range to display holes", var193, var258, var294);
      Config var37 = this.register(var76);
      this.config1 = var37;
      LinesSidesEnum var196 = LinesSidesEnum.Both;
      LinesSidesEnum[] var260 = LinesSidesEnum.values();
      EnumConfig var77 = new EnumConfig<>("Shape", "Box rendering mode", var196, var260);
      Config var39 = this.register(var77);
      this.config2 = var39;
      Boolean var200 = false;
      BooleanConfig var78 = new BooleanConfig("Cross", "Renders a cross on the floor of the hole", var200);
      Config var41 = this.register(var78);
      this.config6 = var41;
      Float var204 = -1.0F;
      Float var264 = 1.0F;
      Float var296 = 2.0F;
      NumberConfig var79 = new NumberConfig<>("Size", "Render height of holes", var204, var264, var296);
      Config var43 = this.register(var79);
      this.config7 = var43;
      Boolean var208 = false;
      BooleanConfig var80 = new BooleanConfig("IgnoreSelf", "Ignores the hole the player is standing in", var208);
      Config var45 = this.register(var80);
      this.config8 = var45;
      Boolean var212 = true;
      BooleanConfig var81 = new BooleanConfig("Obsidian", "Displays obsidian holes", var212);
      Config var47 = this.register(var81);
      this.config9 = var47;
      Boolean var216 = true;
      BooleanConfig var82 = new BooleanConfig("Obsidian-Bedrock", "Displays mixed obsidian and bedrock holes", var216);
      Config var49 = this.register(var82);
      this.config10 = var49;
      Boolean var220 = false;
      BooleanConfig var83 = new BooleanConfig(
         "Double", "Displays double holes where the player can stand in the middle of two blocks to block explosion damage", var220
      );
      Config var51 = this.register(var83);
      this.config11 = var51;
      Boolean var224 = false;
      BooleanConfig var84 = new BooleanConfig(
         "Quad", "Displays quad holes where the player can stand in the middle of four blocks to block explosion damage", var224
      );
      Config var53 = this.register(var84);
      this.config12 = var53;
      Boolean var228 = false;
      BooleanConfig var85 = new BooleanConfig("Void", "Displays void holes in the world", var228);
      Config var55 = this.register(var85);
      this.config13 = var55;
      Color var231 = new Color(255, 0, 0, 80);
      ColorConfig var86 = new ColorConfig("ObsidianColor", "The color for rendering obsidian holes", var231, () -> this.config9.getValue());
      Config var57 = this.register(var86);
      this.config14 = var57;
      Color var234 = new Color(255, 255, 0, 80);
      ColorConfig var87 = new ColorConfig("Obsidian-BedrockColor", "The color for rendering mixed holes", var234, () -> this.config10.getValue());
      Config var59 = this.register(var87);
      this.config15 = var59;
      Color var237 = new Color(0, 255, 0, 80);
      ColorConfig var88 = new ColorConfig("BedrockColor", "The color for rendering bedrock holes", var237);
      Config var61 = this.register(var88);
      this.config16 = var61;
      Color var240 = new Color(255, 0, 0, 140);
      ColorConfig var89 = new ColorConfig("VoidColor", "The color for rendering bedrock holes", var240, () -> this.config13.getValue());
      Config var63 = this.register(var89);
      this.config17 = var63;
      Color var243 = new Color(255, 0, 0, 80);
      ColorConfig var90 = new ColorConfig("ObsidianBottom", "The color for rendering obsidian holes", var243, () -> this.config9.getValue());
      Config var65 = this.register(var90);
      this.config18 = var65;
      Color var246 = new Color(255, 255, 0, 80);
      ColorConfig var91 = new ColorConfig("Obsidian-BedrockBottom", "The color for rendering mixed holes", var246, () -> this.config10.getValue());
      Config var67 = this.register(var91);
      this.config19 = var67;
      Color var249 = new Color(0, 255, 0, 80);
      ColorConfig var92 = new ColorConfig("BedrockBottom", "The color for rendering bedrock holes", var249);
      Config var69 = this.register(var92);
      this.z = var69;
      Color var252 = new Color(255, 0, 0, 140);
      ColorConfig var93 = new ColorConfig("VoidBottom", "The color for rendering bedrock holes", var252, () -> this.config13.getValue());
      Config var71 = this.register(var93);
      this.y = var71;
      Integer var256 = 0;
      Integer var293 = 300;
      Integer var306 = 1000;
      NumberConfig var94 = new NumberConfig<>("Fade-Time", "Timer for the fade", var256, var293, var306);
      Config var73 = this.register(var94);
      this.x = var73;
      holeESPModule = this;
   }

   @Override
   public void onDisable() {
      this.map.clear();
   }

   public static HoleESP getHoleESPModule1655() {
      return holeESPModule;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.helper6 != null) {
            for (EqualsHelper var9 : Managers.errorInHashManager3.getSet63()) {
               Set var136 = this.map.keySet();
               EqualsHelper var4 = var9;
               if (!this.method1657(var136, var4)) {
                  float var183 = this.x.getValue().intValue();
                  Animation var30 = new Animation(false, var183);
                  Animation var10 = var30;
                  Map var32 = this.map;
                  EqualsHelper var137 = var9;
                  Animation var156 = var10;
                  Object var33 = var32.put(var137, var156);
               }
            }

            for (Entry var190 : this.map.entrySet()) {
               EqualsHelper var191 = (EqualsHelper)var190.getKey();
               EqualsHelper var46 = var191;
               ClientPlayerEntity var139 = MINECRAFTCLIENT.player;
               double var49 = var46.method586(var139);
               double var160 = ((NumberConfig)this.config1).getValueSq();
               if (var49 > var160) {
                  ((Animation)var190.getValue()).setValue2027(false);
               } else {
                  label110: {
                     label109: {
                        label108: {
                           label107: {
                              label124: {
                                 label105: {
                                    label125: {
                                       label103: {
                                          label126: {
                                             label101: {
                                                label100: {
                                                   label127: {
                                                      if (this.config8.getValue()) {
                                                         Box var59 = MINECRAFTCLIENT.player.getBoundingBox();
                                                         Box var141 = var191.method597(0.5);
                                                         if (var59.intersects(var141)) {
                                                            ((Animation)var190.getValue()).setValue2027(false);
                                                            break label110;
                                                         }

                                                         EqualsHelper var89 = var191;
                                                         boolean var90 = var89.isFlag589();
                                                         if (var90) {
                                                            break label127;
                                                         }
                                                      } else {
                                                         EqualsHelper var192 = var191;
                                                         boolean var193 = var192.isFlag589();
                                                         if (var193) {
                                                            break label127;
                                                         }
                                                      }

                                                      if (!var191.isFlag590()) {
                                                         EqualsHelper var98 = var191;
                                                         boolean var99 = var98.isFlag591();
                                                         if (!var99) {
                                                            break label126;
                                                         }
                                                         break label101;
                                                      }

                                                      HoleESP var93 = this;
                                                      Config var94 = var93.config11;
                                                      Object var95 = var94.getValue();
                                                      Boolean var96 = (Boolean)var95;
                                                      boolean var97 = var96;
                                                      if (!var97) {
                                                         break label108;
                                                      }
                                                      break label100;
                                                   }

                                                   HoleESP var194 = this;
                                                   Config var195 = var194.config11;
                                                   Object var196 = var195.getValue();
                                                   Boolean var197 = (Boolean)var196;
                                                   boolean var198 = var197;
                                                   if (!var198) {
                                                      break label108;
                                                   }
                                                }

                                                EqualsHelper var199 = var191;
                                                boolean var200 = var199.isFlag591();
                                                if (!var200) {
                                                   break label126;
                                                }
                                             }

                                             if (!this.config12.getValue()) {
                                                break label108;
                                             }

                                             EqualsHelper var105 = var191;
                                             OBSIDIANOBSIDIANBEDROCKEnum var106 = var105.method592();
                                             OBSIDIANOBSIDIANBEDROCKEnum var148 = OBSIDIANOBSIDIANBEDROCKEnum.VOID;
                                             if (var106 != var148) {
                                                break label125;
                                             }
                                             break label103;
                                          }

                                          EqualsHelper var201 = var191;
                                          OBSIDIANOBSIDIANBEDROCKEnum var202 = var201.method592();
                                          OBSIDIANOBSIDIANBEDROCKEnum var210 = OBSIDIANOBSIDIANBEDROCKEnum.VOID;
                                          if (var202 != var210) {
                                             break label125;
                                          }
                                       }

                                       if (!this.config13.getValue()) {
                                          break label108;
                                       }

                                       EqualsHelper var112 = var191;
                                       OBSIDIANOBSIDIANBEDROCKEnum var113 = var112.method592();
                                       OBSIDIANOBSIDIANBEDROCKEnum var149 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN;
                                       if (var113 != var149) {
                                          break label124;
                                       }
                                       break label105;
                                    }

                                    EqualsHelper var203 = var191;
                                    OBSIDIANOBSIDIANBEDROCKEnum var204 = var203.method592();
                                    OBSIDIANOBSIDIANBEDROCKEnum var211 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN;
                                    if (var204 != var211) {
                                       break label124;
                                    }
                                 }

                                 if (!this.config9.getValue()) {
                                    break label108;
                                 }

                                 EqualsHelper var119 = var191;
                                 OBSIDIANOBSIDIANBEDROCKEnum var120 = var119.method592();
                                 OBSIDIANOBSIDIANBEDROCKEnum var150 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK;
                                 if (var120 != var150) {
                                    break label109;
                                 }
                                 break label107;
                              }

                              EqualsHelper var205 = var191;
                              OBSIDIANOBSIDIANBEDROCKEnum var206 = var205.method592();
                              OBSIDIANOBSIDIANBEDROCKEnum var212 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK;
                              if (var206 != var212) {
                                 break label109;
                              }
                           }

                           if (!this.config10.getValue()) {
                              Entry var129 = var190;
                              Object var130 = var129.getValue();
                              Animation var131 = (Animation)var130;
                              boolean var153 = false;
                              var131.setValue2027(var153);
                              break label110;
                           }
                           break label109;
                        }

                        Entry var207 = var190;
                        Object var208 = var207.getValue();
                        Animation var209 = (Animation)var208;
                        boolean var213 = false;
                        var209.setValue2027(var213);
                        break label110;
                     }

                     Animation var128 = (Animation)var190.getValue();
                     Set var178 = Managers.errorInHashManager3.getSet63();
                     EqualsHelper var186 = var191;
                     boolean var152 = this.method1657(var178, var186);
                     var128.setValue2027(var152);
                  }
               }

               if (!(((Animation)var190.getValue()).method2029() < 0.009999999776482582)) {
                  OBSIDIANOBSIDIANBEDROCKEnum var144 = var191.method592();
                  Color var13 = this.method1658(var144);
                  OBSIDIANOBSIDIANBEDROCKEnum var146 = var191.method592();
                  Color var14 = this.method1659(var146);
                  double var76 = var13.getAlpha();
                  double var169 = ((Animation)var190.getValue()).method2029();
                  int var15 = (int)(var76 * var169);
                  double var83 = var14.getAlpha();
                  double var174 = ((Animation)var190.getValue()).method2029();
                  int var16 = (int)(var83 * var174);
                  EqualsHelper var176 = var191;
                  Color var184 = var13;
                  int var6 = var15;
                  Color var185 = Helper116.method1985(var184, var6);
                  Color var187 = var14;
                  int var7 = var16;
                  Color var188 = Helper116.method1985(var187, var7);
                  this.method1656(var1, var176, var185, var188);
               }
            }
         }
      }
   }

   private void method1656(GameRendererRenderWorldEvent2 var1, EqualsHelper var2, Color var3, Color var4) {
      double var32 = this.config7.getValue().floatValue();
      Box var15 = var2.method597(var32);
      Helper6 var18 = var1.helper6;
      Box var34 = var15;
      LinesSidesEnum var43 = this.config2.getValue();
      var18.method122(var34, var43, var3, var4);
      if (this.config6.getValue()) {
         Helper6 var25 = var1.helper6;
         double var36 = var15.maxX;
         double var45 = var15.minY;
         double var50 = var15.minZ;
         double var55 = var15.minX;
         double var60 = var15.minY;
         double var65 = var15.maxZ;
         var25.method102(var36, var45, var50, var55, var60, var65, var4);
         Helper6 var27 = var1.helper6;
         double var39 = var15.minX;
         double var48 = var15.minY;
         double var53 = var15.minZ;
         double var58 = var15.maxX;
         double var63 = var15.minY;
         double var68 = var15.maxZ;
         var27.method102(var39, var48, var53, var58, var63, var68, var4);
      }
   }

   private boolean method1657(Set<EqualsHelper> var1, EqualsHelper var2) {
      return var1.stream().anyMatch(var1x -> {
         boolean var4 = var1x.isFlag589();
         boolean var17 = var2.isFlag589();
         if (var4 == var17) {
            boolean var6 = var1x.isFlag590();
            boolean var19 = var2.isFlag590();
            if (var6 == var19) {
               boolean var8 = var1x.isFlag591();
               boolean var21 = var2.isFlag591();
               if (var8 == var21) {
                  boolean var10 = var1x.isFlag587();
                  boolean var23 = var2.isFlag587();
                  if (var10 != var23) {
                     return false;
                  }

                  OBSIDIANOBSIDIANBEDROCKEnum var12 = var2.method592();
                  OBSIDIANOBSIDIANBEDROCKEnum var25 = var1x.method592();
                  if (var12 != var25) {
                     return false;
                  }

                  return var2.equals(var1x);
               }
            }
         }

         return false;
      });
   }

   private Color method1658(OBSIDIANOBSIDIANBEDROCKEnum var1) {
      int[] var2 = Helper70.ARRAY;
      int var21 = var1.ordinal();

      return switch (var2[var21]) {
         case 1 -> (Color)this.config14.getValue();
         case 2 -> (Color)this.config15.getValue();
         case 3 -> (Color)this.config16.getValue();
         case 4 -> (Color)this.config17.getValue();
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var10 = new MatchException((String)var4, (Throwable)var5);
            throw var10;
         }
      };
   }

   private Color method1659(OBSIDIANOBSIDIANBEDROCKEnum var1) {
      int[] var2 = Helper70.ARRAY;
      int var21 = var1.ordinal();

      return switch (var2[var21]) {
         case 1 -> (Color)this.config18.getValue();
         case 2 -> (Color)this.config19.getValue();
         case 3 -> (Color)this.z.getValue();
         case 4 -> (Color)this.y.getValue();
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var13 = new MatchException((String)var4, (Throwable)var5);
            throw var13;
         }
      };
   }

   public double method138() {
      return this.config1.getValue().floatValue();
   }
}
