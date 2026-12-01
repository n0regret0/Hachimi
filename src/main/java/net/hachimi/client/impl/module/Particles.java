package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.OFFREMOVEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.EmitterParticleOnTickEvent;
import net.hachimi.client.impl.event.ParticleManagerAddEmitterEvent;
import net.hachimi.client.impl.event.ParticleManagerAddParticleEvent;
import net.hachimi.client.impl.event.ParticleManagerOnAddBlockBreakParticEvent;
import net.hachimi.client.impl.event.TotemParticleInitEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;

public class Particles extends Toggle {
   Config<OFFREMOVEEnum> config1;
   Config<Color> config2;
   Config<Integer> config6;
   Config<Integer> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;

   public Particles() {
      super("Particles", "Change the rendering of particles", COMBATMISCEnum.RENDER);
      OFFREMOVEEnum var143 = OFFREMOVEEnum.OFF;
      OFFREMOVEEnum[] var195 = OFFREMOVEEnum.values();
      EnumConfig var57 = new EnumConfig<>("Totem", "Modify totem particle rendering", var143, var195);
      Config var28 = this.register(var57);
      this.config1 = var28;
      Color var146 = new Color(25, 120, 0);
      ColorConfig var58 = new ColorConfig("TotemColor", "Color of the totem particles", var146, false, false, () -> {
         Object var4 = this.config1.getValue();
         OFFREMOVEEnum var2 = OFFREMOVEEnum.COLOR;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var30 = this.register(var58);
      this.config2 = var30;
      Integer var150 = 3;
      Integer var200 = 16;
      Integer var216 = 16;
      NumberConfig var59 = new NumberConfig<>("TotemParticles", "Max totem particles", var150, var200, var216, () -> {
         Object var4 = this.config1.getValue();
         OFFREMOVEEnum var2 = OFFREMOVEEnum.REMOVE;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var32 = this.register(var59);
      this.config6 = var32;
      Integer var154 = 5;
      Integer var203 = 30;
      Integer var218 = 30;
      NumberConfig var60 = new NumberConfig<>("TotemParticleTicks", "Max totem particle ticks", var154, var203, var218, () -> {
         Object var4 = this.config1.getValue();
         OFFREMOVEEnum var2 = OFFREMOVEEnum.REMOVE;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var34 = this.register(var60);
      this.config7 = var34;
      Boolean var158 = true;
      BooleanConfig var61 = new BooleanConfig("Explosions", "Prevents explosion particles from rendering", var158);
      Config var36 = this.register(var61);
      this.config8 = var36;
      Boolean var162 = false;
      BooleanConfig var62 = new BooleanConfig("Firework", "Prevents rendering of firework particles", var162);
      Config var38 = this.register(var62);
      this.config9 = var38;
      Boolean var166 = true;
      BooleanConfig var63 = new BooleanConfig("Effects", "Prevents rendering of potion effect particles", var166);
      Config var40 = this.register(var63);
      this.config10 = var40;
      Boolean var170 = false;
      BooleanConfig var64 = new BooleanConfig("Items", "Prevents rendering of eating particles", var170);
      Config var42 = this.register(var64);
      this.config11 = var42;
      Boolean var174 = true;
      BooleanConfig var65 = new BooleanConfig("BottleSplash", "Prevents rendering of bottle splash particles", var174);
      Config var44 = this.register(var65);
      this.config12 = var44;
      Boolean var178 = true;
      BooleanConfig var66 = new BooleanConfig("Portal", "Prevents rendering of portal particles", var178);
      Config var46 = this.register(var66);
      this.config13 = var46;
      Boolean var182 = false;
      BooleanConfig var67 = new BooleanConfig("Block", "Prevents block particles from rendering", var182);
      Config var48 = this.register(var67);
      this.config14 = var48;
      Boolean var186 = false;
      BooleanConfig var68 = new BooleanConfig("BlockBreak", "Prevents block break particles from rendering", var186);
      Config var50 = this.register(var68);
      this.config15 = var50;
      Boolean var190 = false;
      BooleanConfig var69 = new BooleanConfig("Campfires", "Prevents campfire particles from rendering", var190);
      Config var52 = this.register(var69);
      this.config16 = var52;
      Boolean var194 = false;
      BooleanConfig var70 = new BooleanConfig("CryingObsidian", "Prevents obsidian tear particles from rendering", var194);
      Config var54 = this.register(var70);
      this.config17 = var54;
   }

   @EventListener
   public void onParticleManagerAddParticleEvent(ParticleManagerAddParticleEvent var1) {
      label127: {
         label126: {
            label130: {
               label124: {
                  label131: {
                     label122: {
                        label132: {
                           label120: {
                              label133: {
                                 label118: {
                                    label134: {
                                       label116: {
                                          label135: {
                                             label114: {
                                                label136: {
                                                   if (this.config10.getValue()) {
                                                      ParticleType var9 = var1.getParticleType421();
                                                      ParticleType var3 = ParticleTypes.ENTITY_EFFECT;
                                                      if (var9 == var3) {
                                                         break label127;
                                                      }

                                                      Particles var10 = this;
                                                      Config var11 = var10.config8;
                                                      Object var12 = var11.getValue();
                                                      Boolean var13 = (Boolean)var12;
                                                      boolean var14 = var13;
                                                      if (!var14) {
                                                         break label136;
                                                      }
                                                   } else {
                                                      Particles var87 = this;
                                                      Config var88 = var87.config8;
                                                      Object var89 = var88.getValue();
                                                      Boolean var90 = (Boolean)var89;
                                                      boolean var91 = var90;
                                                      if (!var91) {
                                                         break label136;
                                                      }
                                                   }

                                                   ParticleType var16 = var1.getParticleType421();
                                                   SimpleParticleType var75 = ParticleTypes.EXPLOSION;
                                                   if (var16 == var75) {
                                                      break label127;
                                                   }

                                                   ParticleType var18 = var1.getParticleType421();
                                                   SimpleParticleType var76 = ParticleTypes.EXPLOSION_EMITTER;
                                                   if (var18 == var76) {
                                                      break label127;
                                                   }

                                                   Particles var19 = this;
                                                   Config var20 = var19.config9;
                                                   Object var21 = var20.getValue();
                                                   Boolean var22 = (Boolean)var21;
                                                   boolean var23 = var22;
                                                   if (!var23) {
                                                      break label135;
                                                   }
                                                   break label114;
                                                }

                                                Particles var92 = this;
                                                Config var93 = var92.config9;
                                                Object var94 = var93.getValue();
                                                Boolean var95 = (Boolean)var94;
                                                boolean var96 = var95;
                                                if (!var96) {
                                                   break label135;
                                                }
                                             }

                                             ParticleType var25 = var1.getParticleType421();
                                             SimpleParticleType var77 = ParticleTypes.FIREWORK;
                                             if (var25 == var77) {
                                                break label127;
                                             }

                                             Particles var26 = this;
                                             Config var27 = var26.config11;
                                             Object var28 = var27.getValue();
                                             Boolean var29 = (Boolean)var28;
                                             boolean var30 = var29;
                                             if (!var30) {
                                                break label134;
                                             }
                                             break label116;
                                          }

                                          Particles var97 = this;
                                          Config var98 = var97.config11;
                                          Object var99 = var98.getValue();
                                          Boolean var100 = (Boolean)var99;
                                          boolean var101 = var100;
                                          if (!var101) {
                                             break label134;
                                          }
                                       }

                                       ParticleType var32 = var1.getParticleType421();
                                       ParticleType var78 = ParticleTypes.ITEM;
                                       if (var32 == var78) {
                                          break label127;
                                       }

                                       Particles var33 = this;
                                       Config var34 = var33.config12;
                                       Object var35 = var34.getValue();
                                       Boolean var36 = (Boolean)var35;
                                       boolean var37 = var36;
                                       if (!var37) {
                                          break label133;
                                       }
                                       break label118;
                                    }

                                    Particles var102 = this;
                                    Config var103 = var102.config12;
                                    Object var104 = var103.getValue();
                                    Boolean var105 = (Boolean)var104;
                                    boolean var106 = var105;
                                    if (!var106) {
                                       break label133;
                                    }
                                 }

                                 ParticleType var39 = var1.getParticleType421();
                                 SimpleParticleType var79 = ParticleTypes.EFFECT;
                                 if (var39 == var79) {
                                    break label127;
                                 }

                                 ParticleType var41 = var1.getParticleType421();
                                 SimpleParticleType var80 = ParticleTypes.INSTANT_EFFECT;
                                 if (var41 == var80) {
                                    break label127;
                                 }

                                 Particles var42 = this;
                                 Config var43 = var42.config13;
                                 Object var44 = var43.getValue();
                                 Boolean var45 = (Boolean)var44;
                                 boolean var46 = var45;
                                 if (!var46) {
                                    break label132;
                                 }
                                 break label120;
                              }

                              Particles var107 = this;
                              Config var108 = var107.config13;
                              Object var109 = var108.getValue();
                              Boolean var110 = (Boolean)var109;
                              boolean var111 = var110;
                              if (!var111) {
                                 break label132;
                              }
                           }

                           ParticleType var48 = var1.getParticleType421();
                           SimpleParticleType var81 = ParticleTypes.PORTAL;
                           if (var48 == var81) {
                              break label127;
                           }

                           Particles var49 = this;
                           Config var50 = var49.config14;
                           Object var51 = var50.getValue();
                           Boolean var52 = (Boolean)var51;
                           boolean var53 = var52;
                           if (!var53) {
                              break label131;
                           }
                           break label122;
                        }

                        Particles var112 = this;
                        Config var113 = var112.config14;
                        Object var114 = var113.getValue();
                        Boolean var115 = (Boolean)var114;
                        boolean var116 = var115;
                        if (!var116) {
                           break label131;
                        }
                     }

                     ParticleType var55 = var1.getParticleType421();
                     ParticleType var82 = ParticleTypes.BLOCK;
                     if (var55 == var82) {
                        break label127;
                     }

                     Particles var56 = this;
                     Config var57 = var56.config16;
                     Object var58 = var57.getValue();
                     Boolean var59 = (Boolean)var58;
                     boolean var60 = var59;
                     if (!var60) {
                        break label130;
                     }
                     break label124;
                  }

                  Particles var117 = this;
                  Config var118 = var117.config16;
                  Object var119 = var118.getValue();
                  Boolean var120 = (Boolean)var119;
                  boolean var121 = var120;
                  if (!var121) {
                     break label130;
                  }
               }

               ParticleType var62 = var1.getParticleType421();
               SimpleParticleType var83 = ParticleTypes.CAMPFIRE_COSY_SMOKE;
               if (var62 == var83) {
                  break label127;
               }

               Particles var63 = this;
               Config var64 = var63.config17;
               Object var65 = var64.getValue();
               Boolean var66 = (Boolean)var65;
               boolean var67 = var66;
               if (!var67) {
                  return;
               }
               break label126;
            }

            Particles var122 = this;
            Config var123 = var122.config17;
            Object var124 = var123.getValue();
            Boolean var125 = (Boolean)var124;
            boolean var126 = var125;
            if (!var126) {
               return;
            }
         }

         ParticleType var69 = var1.getParticleType421();
         SimpleParticleType var84 = ParticleTypes.FALLING_OBSIDIAN_TEAR;
         if (var69 != var84) {
            ParticleType var71 = var1.getParticleType421();
            SimpleParticleType var85 = ParticleTypes.DRIPPING_OBSIDIAN_TEAR;
            if (var71 != var85) {
               ParticleType var73 = var1.getParticleType421();
               SimpleParticleType var86 = ParticleTypes.LANDING_OBSIDIAN_TEAR;
               if (var73 == var86) {
                  ParticleManagerAddParticleEvent var127 = var1;
                  var127.cancel();
               }

               return;
            }
         }
      }

      ParticleManagerAddParticleEvent var74 = var1;
      var74.cancel();
   }

   @EventListener
   public void onParticleManagerAddEmitterEvent(ParticleManagerAddEmitterEvent var1) {
      Object var5 = this.config1.getValue();
      OFFREMOVEEnum var3 = OFFREMOVEEnum.REMOVE;
      if (var5 == var3) {
         ParticleType var7 = var1.getParticleType421();
         SimpleParticleType var9 = ParticleTypes.TOTEM_OF_UNDYING;
         if (var7 == var9) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onEmitterParticleOnTickEvent(EmitterParticleOnTickEvent var1) {
      Object var5 = this.config1.getValue();
      OFFREMOVEEnum var3 = OFFREMOVEEnum.REMOVE;
      if (var5 != var3) {
         ParticleEffect var7 = var1.getParticleEffect420();
         SimpleParticleType var11 = ParticleTypes.TOTEM_OF_UNDYING;
         if (var7 == var11) {
            var1.cancel();
            int var16 = this.config6.getValue();
            var1.setValue83(var16);
            int var21 = this.config7.getValue();
            var1.setValue199(var21);
         }
      }
   }

   @EventListener
   public void onTotemParticleInitEvent(TotemParticleInitEvent var1) {
      Object var17 = this.config1.getValue();
      OFFREMOVEEnum var3 = OFFREMOVEEnum.COLOR;
      if (var17 == var3) {
         var1.cancel();
         Color var9 = this.config2.getValue();
         float var10 = var9.getRed() / 255.0F;
         float var11 = var9.getGreen() / 255.0F;
         float var12 = var9.getBlue() / 255.0F;
         if (RANDOM.nextInt(4) == 0) {
            float var13 = var9.getRed() * 0.7F / 255.0F;
            float var14 = var9.getGreen() * 0.7F / 255.0F;
            float var15 = var9.getBlue() * 0.7F / 255.0F;
            float var69 = MathHelper.clamp(var13, 0.0F, 1.0F);
            float var78 = MathHelper.clamp(var14, 0.0F, 1.0F);
            float var90 = MathHelper.clamp(var15, 0.0F, 1.0F);
            Color var65 = new Color(var69, var78, var90);
            var1.setValue354(var65);
         } else {
            float var4 = var10;
            float var71 = RANDOM.nextFloat() * 0.1F;
            float var67 = MathHelper.clamp(var4 + var71, 0.0F, 1.0F);
            float var73 = var11;
            float var82 = RANDOM.nextFloat() * 0.1F;
            float var75 = MathHelper.clamp(var73 + var82, 0.0F, 1.0F);
            float var84 = var12;
            float var94 = RANDOM.nextFloat() * 0.1F;
            float var86 = MathHelper.clamp(var84 + var94, 0.0F, 1.0F);
            Color var58 = new Color(var67, var75, var86);
            var1.setValue354(var58);
         }
      }
   }

   @EventListener
   public void onParticleManagerOnAddBlockBreakParticEvent(ParticleManagerOnAddBlockBreakParticEvent var1) {
      if (this.config15.getValue()) {
         var1.cancel();
      }
   }
}
