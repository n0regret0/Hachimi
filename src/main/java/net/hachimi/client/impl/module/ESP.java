package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BOXGLOWEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.EntityGetTeamColorValueEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2HasOutlineEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper88;
import net.hachimi.client.util.Helper9;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;

public class ESP extends Toggle {
   private static ESP eSPModule;
   Config<Float> config1;
   Config<BOXGLOWEnum> config2;
   Config<LinesSidesEnum> config6;
   Config<Float> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Color> config10;
   Config<Color> config11;
   Config<Boolean> config12;
   Config<Color> config13;
   Config<Color> config14;
   Config<Boolean> config15;
   Config<Color> config16;
   Config<Color> config17;
   Config<Boolean> config18;
   Config<Color> config19;
   Config<Color> config20;
   Config<Boolean> z;
   Config<Color> y;
   Config<Color> x;
   Config<Boolean> w;
   Config<Color> v;
   Config<Color> u;

   public ESP() {
      super("ESP", "See entities and objects through walls", COMBATMISCEnum.RENDER);
      Float var227 = 10.0F;
      Float var303 = 50.0F;
      Float var342 = 200.0F;
      NumberConfig var86 = new NumberConfig<>("Range", "The ESP render range", var227, var303, var342);
      Config var39 = this.register(var86);
      this.config1 = var39;
      BOXGLOWEnum var230 = BOXGLOWEnum.BOX;
      BOXGLOWEnum[] var305 = BOXGLOWEnum.values();
      EnumConfig var87 = new EnumConfig<>("Mode", "ESP rendering mode", var230, var305);
      Config var41 = this.register(var87);
      this.config2 = var41;
      LinesSidesEnum var233 = LinesSidesEnum.Lines;
      LinesSidesEnum[] var307 = LinesSidesEnum.values();
      EnumConfig var88 = new EnumConfig<>("Shape", "Box rendering mode", var233, var307);
      Config var43 = this.register(var88);
      this.config6 = var43;
      Float var237 = 0.1F;
      Float var310 = 2.0F;
      Float var344 = 5.0F;
      NumberConfig var89 = new NumberConfig<>("Width", "ESP rendering line width", var237, var310, var344, () -> {
         Object var4 = this.config2.getValue();
         BOXGLOWEnum var2 = BOXGLOWEnum.BOX;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var45 = this.register(var89);
      this.config7 = var45;
      Boolean var241 = true;
      BooleanConfig var90 = new BooleanConfig("Players", "Render players through walls", var241);
      Config var47 = this.register(var90);
      this.config8 = var47;
      Boolean var245 = true;
      BooleanConfig var91 = new BooleanConfig("Self", "Render self through walls", var245);
      Config var49 = this.register(var91);
      this.config9 = var49;
      Color var248 = new Color(200, 60, 60);
      ColorConfig var92 = new ColorConfig("PlayersBox", "The render color for players", var248, true, () -> {
         boolean var12;
         if (!this.config8.getValue()) {
            if (this.config9.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = true;
         }

         return var12;
      });
      Config var51 = this.register(var92);
      this.config10 = var51;
      Color var251 = new Color(200, 60, 60, 60);
      ColorConfig var93 = new ColorConfig("PlayersFill", "The render color for players", var251, true, () -> {
         boolean var12;
         if (!this.config8.getValue()) {
            if (this.config9.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = true;
         }

         return var12;
      });
      Config var53 = this.register(var93);
      this.config11 = var53;
      Boolean var255 = true;
      BooleanConfig var94 = new BooleanConfig("Monsters", "Render monsters through walls", var255);
      Config var55 = this.register(var94);
      this.config12 = var55;
      Color var258 = new Color(200, 60, 60);
      ColorConfig var95 = new ColorConfig("MonstersBox", "The render color for monsters", var258, true, () -> this.config12.getValue());
      Config var57 = this.register(var95);
      this.config13 = var57;
      Color var261 = new Color(200, 60, 60, 60);
      ColorConfig var96 = new ColorConfig("MonstersFill", "The render color for monsters", var261, true, () -> this.config12.getValue());
      Config var59 = this.register(var96);
      this.config14 = var59;
      Boolean var265 = true;
      BooleanConfig var97 = new BooleanConfig("Animals", "Render animals through walls", var265);
      Config var61 = this.register(var97);
      this.config15 = var61;
      Color var268 = new Color(0, 200, 0);
      ColorConfig var98 = new ColorConfig("AnimalsBox", "The render color for animals", var268, true, () -> this.config15.getValue());
      Config var63 = this.register(var98);
      this.config16 = var63;
      Color var271 = new Color(0, 200, 0, 60);
      ColorConfig var99 = new ColorConfig("AnimalsFill", "The render color for animals", var271, true, () -> this.config15.getValue());
      Config var65 = this.register(var99);
      this.config17 = var65;
      Boolean var275 = false;
      BooleanConfig var100 = new BooleanConfig("Vehicles", "Render vehicles through walls", var275);
      Config var67 = this.register(var100);
      this.config18 = var67;
      Color var278 = new Color(200, 100, 0);
      ColorConfig var101 = new ColorConfig("VehiclesBox", "The render color for vehicles", var278, true, () -> this.config18.getValue());
      Config var69 = this.register(var101);
      this.config19 = var69;
      Color var281 = new Color(200, 100, 0, 60);
      ColorConfig var102 = new ColorConfig("VehiclesFill", "The render color for vehicles", var281, true, () -> this.config18.getValue());
      Config var71 = this.register(var102);
      this.config20 = var71;
      Boolean var285 = false;
      BooleanConfig var103 = new BooleanConfig("Items", "Render dropped items through walls", var285);
      Config var73 = this.register(var103);
      this.z = var73;
      Color var288 = new Color(200, 100, 0);
      ColorConfig var104 = new ColorConfig("ItemsBox", "The render color for items", var288, true, () -> this.z.getValue());
      Config var75 = this.register(var104);
      this.y = var75;
      Color var291 = new Color(200, 100, 0, 60);
      ColorConfig var105 = new ColorConfig("ItemsFill", "The render color for items", var291, true, () -> this.z.getValue());
      Config var77 = this.register(var105);
      this.x = var77;
      Boolean var295 = false;
      BooleanConfig var106 = new BooleanConfig("EndCrystals", "Render end crystals through walls", var295);
      Config var79 = this.register(var106);
      this.w = var79;
      Color var298 = new Color(200, 100, 200);
      ColorConfig var107 = new ColorConfig("EndCrystalsBox", "The render color for end crystals", var298, true, () -> this.w.getValue());
      Config var81 = this.register(var107);
      this.v = var81;
      Color var301 = new Color(200, 100, 200, 60);
      ColorConfig var108 = new ColorConfig("EndCrystalsFill", "The render color for end crystals", var301, true, () -> this.w.getValue());
      Config var83 = this.register(var108);
      this.u = var83;
      eSPModule = this;
   }

   public static ESP getESPModule1645() {
      return eSPModule;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.world != null && MINECRAFTCLIENT.player != null && var1.helper6 != null) {
         Object var19 = this.config2.getValue();
         BOXGLOWEnum var3 = BOXGLOWEnum.BOX;
         if (var19 == var3) {
            for (Entity var8 : MINECRAFTCLIENT.world.getEntities()) {
               Entity var29 = var8;
               ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
               if (var29 != var46) {
                  ClientPlayerEntity var31 = MINECRAFTCLIENT.player;
                  Entity var47 = var8;
                  double var32 = var31.squaredDistanceTo(var47);
                  double var54 = ((NumberConfig)this.config1).getValueSq();
                  if (var32 <= var54) {
                     Entity var48 = var8;
                     if (this.method576(var48)) {
                        Entity var49 = var8;
                        Color var9 = this.method1648(var49);
                        Entity var50 = var8;
                        Color var10 = this.method1649(var50);
                        Box var11 = Helper9.method133(var8);
                        Helper6 var44 = var1.helper6;
                        Box var51 = var11;
                        Color var56 = var10;
                        Color var5 = var9;
                        LinesSidesEnum var59 = this.config6.getValue();
                        var44.method121(var51, var56, var5, var59);
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2HasOutlineEvent(MinecraftClient2HasOutlineEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var8 = this.config2.getValue();
         BOXGLOWEnum var3 = BOXGLOWEnum.GLOW;
         if (var8 == var3) {
            Entity var18 = var1.getEntity350();
            if (this.method576(var18)) {
               ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
               Entity var20 = var1.getEntity350();
               double var13 = var12.squaredDistanceTo(var20);
               double var23 = ((NumberConfig)this.config1).getValueSq();
               if (var13 > var23) {
                  return;
               }

               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onEntityGetTeamColorValueEvent(EntityGetTeamColorValueEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var9 = this.config2.getValue();
         BOXGLOWEnum var3 = BOXGLOWEnum.GLOW;
         if (var9 == var3) {
            Entity var23 = var1.getEntity350();
            if (this.method576(var23)) {
               ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
               Entity var25 = var1.getEntity350();
               double var14 = var13.squaredDistanceTo(var25);
               double var32 = ((NumberConfig)this.config1).getValueSq();
               if (var14 > var32) {
                  return;
               }

               var1.cancel();
               Entity var27 = var1.getEntity350();
               Color var5 = this.method1648(var27);
               if (var5 != null) {
                  int var29 = var5.getRGB();
                  var1.setValue83(var29);
               }
            }
         }
      }
   }

   public Color method1648(Entity var1) {
      if (var1 instanceof PlayerEntity var4) {
         MsgManager var8 = Managers.msgManager;
         Text var48 = var4.getName();
         Color var13;
         if (var8.method567(var48)) {
            var13 = Socials.getSocialsModule843().getColor368();
         } else {
            var13 = this.config10.getValue();
         }

         return var13;
      } else {
         if (Helper88.method576(var1)) {
            return this.config13.getValue();
         }

         if (!Helper88.method937(var1)) {
            if (Helper88.method938(var1)) {
               ESP var49 = this;
               Config var50 = var49.config16;
               Object var51 = var50.getValue();
               return (Color)var51;
            } else if (Helper88.method1878(var1)) {
               return this.config19.getValue();
            } else if (var1 instanceof EndCrystalEntity) {
               return this.v.getValue();
            } else {
               return var1 instanceof ItemEntity ? this.y.getValue() : null;
            }
         } else {
            ESP var44 = this;
            Config var45 = var44.config16;
            Object var46 = var45.getValue();
            return (Color)var46;
         }
      }
   }

   public Color method1649(Entity var1) {
      if (var1 instanceof PlayerEntity var4) {
         MsgManager var41 = Managers.msgManager;
         Text var48 = var4.getName();
         Color var47;
         if (var41.method567(var48)) {
            var47 = Socials.getSocialsModule843().getColor368();
         } else {
            var47 = this.config11.getValue();
         }

         return var47;
      } else {
         if (Helper88.method576(var1)) {
            return this.config14.getValue();
         }

         if (!Helper88.method937(var1)) {
            if (Helper88.method938(var1)) {
               ESP var49 = this;
               Config var50 = var49.config17;
               Object var51 = var50.getValue();
               return (Color)var51;
            } else if (Helper88.method1878(var1)) {
               return this.config20.getValue();
            } else if (var1 instanceof EndCrystalEntity) {
               return this.u.getValue();
            } else {
               return var1 instanceof ItemEntity ? this.x.getValue() : null;
            }
         } else {
            ESP var35 = this;
            Config var36 = var35.config17;
            Object var37 = var36.getValue();
            return (Color)var37;
         }
      }
   }

   public boolean method576(Entity var1) {
      label89: {
         label94: {
            label87: {
               label95: {
                  label85: {
                     label84: {
                        label96: {
                           label82: {
                              label97: {
                                 if (var1 instanceof PlayerEntity) {
                                    if (this.config8.getValue()) {
                                       boolean var54;
                                       if (!this.config9.getValue()) {
                                          ClientPlayerEntity var55 = MINECRAFTCLIENT.player;
                                          if (var1 != var55) {
                                             var54 = true;
                                          } else {
                                             var54 = false;
                                          }
                                       } else {
                                          var54 = true;
                                       }

                                       return var54;
                                    }

                                    Entity var10 = var1;
                                    boolean var11 = Helper88.method576(var10);
                                    if (!var11) {
                                       break label97;
                                    }
                                 } else {
                                    Entity var56 = var1;
                                    boolean var57 = Helper88.method576(var56);
                                    if (!var57) {
                                       break label97;
                                    }
                                 }

                                 if (this.config12.getValue()) {
                                    return true;
                                 }

                                 Entity var17 = var1;
                                 boolean var18 = Helper88.method937(var17);
                                 if (var18) {
                                    break label96;
                                 }
                                 break label82;
                              }

                              Entity var58 = var1;
                              boolean var59 = Helper88.method937(var58);
                              if (var59) {
                                 break label96;
                              }
                           }

                           if (!Helper88.method938(var1)) {
                              Entity var26 = var1;
                              boolean var27 = Helper88.method1878(var26);
                              if (!var27) {
                                 break label95;
                              }
                              break label85;
                           }

                           ESP var21 = this;
                           Config var22 = var21.config15;
                           Object var23 = var22.getValue();
                           Boolean var24 = (Boolean)var23;
                           boolean var25 = var24;
                           if (var25) {
                              return true;
                           }
                           break label84;
                        }

                        ESP var60 = this;
                        Config var61 = var60.config15;
                        Object var62 = var61.getValue();
                        Boolean var63 = (Boolean)var62;
                        boolean var64 = var63;
                        if (var64) {
                           return true;
                        }
                     }

                     Entity var65 = var1;
                     boolean var66 = Helper88.method1878(var65);
                     if (!var66) {
                        break label95;
                     }
                  }

                  if (this.config18.getValue()) {
                     return true;
                  }

                  Entity var33 = var1;
                  boolean var34 = var33 instanceof EndCrystalEntity;
                  if (!var34) {
                     break label94;
                  }
                  break label87;
               }

               Entity var67 = var1;
               boolean var68 = var67 instanceof EndCrystalEntity;
               if (!var68) {
                  break label94;
               }
            }

            if (this.w.getValue()) {
               return true;
            }

            Entity var40 = var1;
            boolean var41 = var40 instanceof ItemEntity;
            if (!var41) {
               return false;
            }
            break label89;
         }

         Entity var69 = var1;
         boolean var70 = var69 instanceof ItemEntity;
         if (!var70) {
            return false;
         }
      }

      boolean var47;
      if (this.z.getValue()) {
         var47 = true;
      } else {
         var47 = false;
      }

      return var47;
   }
}
