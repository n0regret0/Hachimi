package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.VANILLANORMALEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.manager.Manager10;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper103;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.Vec2f;

public class FastSwim extends Toggle {
   Config<VANILLANORMALEnum> config1;
   Config<Float> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Float> config9;
   Config<Boolean> config10;

   public FastSwim() {
      super("FastSwim", "Move faster in liquids", COMBATMISCEnum.MOVEMENT);
      VANILLANORMALEnum var79 = VANILLANORMALEnum.VANILLA;
      VANILLANORMALEnum[] var104 = VANILLANORMALEnum.values();
      EnumConfig var35 = new EnumConfig<>("Mode", "The mode for swimming", var79, var104);
      Config var20 = this.register(var35);
      this.config1 = var20;
      Float var83 = 0.1F;
      Float var107 = 1.0F;
      Float var117 = 10.0F;
      NumberConfig var36 = new NumberConfig<>("WaterSpeed", "Base speed for moving through water", var83, var107, var117);
      Config var22 = this.register(var36);
      this.config2 = var22;
      Float var87 = 0.1F;
      Float var110 = 1.0F;
      Float var119 = 10.0F;
      NumberConfig var37 = new NumberConfig<>("LavaSpeed", "Base speed for moving through lava", var87, var110, var119);
      Config var24 = this.register(var37);
      this.config6 = var24;
      Boolean var91 = true;
      BooleanConfig var38 = new BooleanConfig("Vertical", "Allows moving vertically", var91);
      Config var26 = this.register(var38);
      this.config7 = var26;
      Boolean var95 = false;
      BooleanConfig var39 = new BooleanConfig("Elytra", "Applies elytra speed when moving through liquids", var95);
      Config var28 = this.register(var39);
      this.config8 = var28;
      Float var99 = 0.1F;
      Float var115 = 1.0F;
      Float var121 = 10.0F;
      NumberConfig var40 = new NumberConfig<>("ElytraSpeed", "Base speed for moving through lava", var99, var115, var121, () -> this.config8.getValue());
      Config var30 = this.register(var40);
      this.config9 = var30;
      Boolean var103 = false;
      BooleanConfig var41 = new BooleanConfig("DepthStrider", "Prefers depth strider", var103);
      Config var32 = this.register(var41);
      this.config10 = var32;
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      Float var58;
      label75: {
         label74: {
            label73: {
               label78: {
                  label71: {
                     label79: {
                        if (!this.config10.getValue()) {
                           ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
                           EquipmentSlot var3 = EquipmentSlot.FEET;
                           ItemStack var14 = var13.getEquippedStack(var3);
                           RegistryKey var91 = Enchantments.DEPTH_STRIDER;
                           if (Helper103.method1935(var14, var91) > 0) {
                              return;
                           }

                           MinecraftClient var16 = MINECRAFTCLIENT;
                           ClientPlayerEntity var17 = var16.player;
                           TagKey var92 = FluidTags.WATER;
                           boolean var18 = var17.isSubmergedIn(var92);
                           if (var18) {
                              break label79;
                           }
                        } else {
                           MinecraftClient var193 = MINECRAFTCLIENT;
                           ClientPlayerEntity var194 = var193.player;
                           TagKey var205 = FluidTags.WATER;
                           boolean var195 = var194.isSubmergedIn(var205);
                           if (var195) {
                              break label79;
                           }
                        }

                        ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
                        TagKey var93 = FluidTags.LAVA;
                        if (!var20.isSubmergedIn(var93)) {
                           return;
                        }

                        ClientPlayerEntityMoveEvent var22 = var1;
                        var22.cancel();
                        MinecraftClient var23 = MINECRAFTCLIENT;
                        ClientPlayerEntity var24 = var23.player;
                        EquipmentSlot var94 = EquipmentSlot.CHEST;
                        ItemStack var25 = var24.getEquippedStack(var94);
                        Item var26 = var25.getItem();
                        boolean var27 = var26 instanceof ElytraItem;
                        if (!var27) {
                           break label78;
                        }
                        break label71;
                     }

                     ClientPlayerEntityMoveEvent var196 = var1;
                     var196.cancel();
                     MinecraftClient var197 = MINECRAFTCLIENT;
                     ClientPlayerEntity var198 = var197.player;
                     EquipmentSlot var206 = EquipmentSlot.CHEST;
                     ItemStack var199 = var198.getEquippedStack(var206);
                     Item var200 = var199.getItem();
                     boolean var201 = var200 instanceof ElytraItem;
                     if (!var201) {
                        break label78;
                     }
                  }

                  if (this.config8.getValue()) {
                     double var96 = var1.method138();
                     double var170 = this.config9.getValue().floatValue();
                     double var98 = var96 * var170;
                     var1.setValue359(var98);
                     double var101 = var1.method140();
                     double var177 = this.config9.getValue().floatValue();
                     double var103 = var101 * var177;
                     var1.setValue361(var103);
                     if (this.config7.getValue()) {
                        if (MINECRAFTCLIENT.options.jumpKey.isPressed()) {
                           double var118 = var1.method139() + 0.16;
                           var1.setValue360(var118);
                           Manager10 var51 = Managers.manager10;
                           double var123 = var1.method139() + 0.16;
                           var51.setValue360(var123);
                        } else if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
                           double var108 = var1.method139() - 0.12;
                           var1.setValue360(var108);
                           Manager10 var49 = Managers.manager10;
                           double var113 = var1.method139() - 0.12;
                           var49.setValue360(var113);
                        }
                     }

                     return;
                  }

                  MinecraftClient var52 = MINECRAFTCLIENT;
                  ClientPlayerEntity var53 = var52.player;
                  TagKey var125 = FluidTags.WATER;
                  boolean var54 = var53.isSubmergedIn(var125);
                  if (var54) {
                     break label74;
                  }
                  break label73;
               }

               MinecraftClient var202 = MINECRAFTCLIENT;
               ClientPlayerEntity var203 = var202.player;
               TagKey var207 = FluidTags.WATER;
               boolean var204 = var203.isSubmergedIn(var207);
               if (var204) {
                  break label74;
               }
            }

            var58 = this.config6.getValue();
            break label75;
         }

         var58 = this.config2.getValue();
      }

      float var6 = var58;
      switch ((VANILLANORMALEnum)this.config1.getValue()) {
         case VANILLA:
            double var127 = var1.method138();
            double var188 = var6;
            double var129 = var127 * var188;
            var1.setValue359(var129);
            double var132 = var1.method140();
            double var191 = var6;
            double var134 = var132 * var191;
            var1.setValue361(var134);
            break;
         case NORMAL:
            Speed var84 = Speed.getSpeedModule1430();
            float var157 = var6 / 10.0F;
            Vec2f var7 = var84.method1436(var157);
            double var160 = var7.x;
            var1.setValue359(var160);
            double var164 = var7.y;
            var1.setValue361(var164);
      }

      if (this.config7.getValue()) {
         if (MINECRAFTCLIENT.options.jumpKey.isPressed()) {
            double var149 = var1.method139() + 0.16;
            var1.setValue360(var149);
            Manager10 var83 = Managers.manager10;
            double var154 = var1.method139() + 0.16;
            var83.setValue360(var154);
         } else if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
            double var139 = var1.method139() - 0.12;
            var1.setValue360(var139);
            Manager10 var81 = Managers.manager10;
            double var144 = var1.method139() - 0.12;
            var81.setValue360(var144);
         }
      }
   }
}
