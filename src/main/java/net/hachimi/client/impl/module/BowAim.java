package net.hachimi.client.impl.module;

import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class BowAim extends BlockPlacer {
   private static BowAim bowAimModule;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Float> config10;
   private float[] array;

   public BowAim() {
      super("BowAim", "Helps aiming with bows, crossbows and tridents", COMBATMISCEnum.COMBAT);
      Boolean var73 = true;
      BooleanConfig var34 = new BooleanConfig("Players", "Target players", var73);
      Config var20 = this.register(var34);
      this.config2 = var20;
      Boolean var77 = false;
      BooleanConfig var35 = new BooleanConfig("IgnoreNakeds", "Skip unarmored players", var77);
      Config var22 = this.register(var35);
      this.config6 = var22;
      Boolean var81 = false;
      BooleanConfig var36 = new BooleanConfig("Animals", "Target animals", var81);
      Config var24 = this.register(var36);
      this.config7 = var24;
      Boolean var85 = false;
      BooleanConfig var37 = new BooleanConfig("Hostiles", "Target hostiles", var85);
      Config var26 = this.register(var37);
      this.config8 = var26;
      Boolean var89 = false;
      BooleanConfig var38 = new BooleanConfig("Neutrals", "Target neutrals", var89);
      Config var28 = this.register(var38);
      this.config9 = var28;
      Float var93 = 1.0F;
      Float var100 = 100.0F;
      Float var101 = 200.0F;
      NumberConfig var39 = new NumberConfig<>("Range", "Search range for targets", var93, var100, var101);
      Config var30 = this.register(var39);
      this.config10 = var30;
      Object var31 = null;
      this.array = (float[])var31;
      bowAimModule = this;
   }

   public static BowAim getBowAimModule1174() {
      return bowAimModule;
   }

   @Override
   public void onDisable() {
      Object var2 = null;
      this.array = (float[])var2;
      Managers.manager8.setValue685(this);
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            ItemStack var5 = MINECRAFTCLIENT.player.getMainHandStack();
            Item var6 = var5.getItem();
            boolean var67;
            if (!(var6 instanceof RangedWeaponItem)) {
               if (var6 instanceof TridentItem) {
                  var67 = true;
               } else {
                  var67 = false;
               }
            } else {
               var67 = true;
            }

            if (!var67) {
               Object var81 = null;
               this.array = (float[])var81;
            } else {
               boolean var8 = MINECRAFTCLIENT.player.isUsingItem();
               if (CrossbowItem.isCharged(var5)) {
                  var8 = true;
               }

               if (!var8) {
                  Object var3 = null;
                  this.array = (float[])var3;
               } else if (this.isFlag764()) {
                  Object var68 = null;
                  this.array = (float[])var68;
               } else {
                  Entity var9 = this.getEntity350();
                  if (var9 != null) {
                     if (var9 instanceof EndermanEntity) {
                        BowAim var83 = this;
                        Object var85 = null;
                        var83.array = (float[])var85;
                     } else {
                        Box var64;
                        if (var9 instanceof PlayerEntity) {
                           Entity var79 = var9;
                           var64 = this.method1176(var79, 5);
                        } else {
                           var64 = var9.getBoundingBox();
                        }

                        Vec3d var69 = var64.getCenter();
                        if (!this.method1017(var69)) {
                           Object var70 = null;
                           this.array = (float[])var70;
                        } else {
                           float[] var12 = method1175(var9, true, 2.0F);
                           if (var12 == null || Float.isNaN(var12[0])) {
                              BowAim var82 = this;
                              Object var84 = null;
                              var82.array = (float[])var84;
                           } else if (Float.isNaN(var12[1])) {
                              BowAim var62 = this;
                              Object var78 = null;
                              var62.array = (float[])var78;
                           } else {
                              float[] var74 = var12;
                              this.array = var74;
                              float var61 = var12[0];
                              float var77 = var12[1];
                              Helper110.method755(var61, var77);
                           }
                        }
                     }
                  } else {
                     BowAim var65 = this;
                     Object var80 = null;
                     var65.array = (float[])var80;
                  }
               }
            }
         }
      }
   }

   public static float[] method1175(Entity var0, boolean var1, float var2) {
      if (MINECRAFTCLIENT.player == null) {
         return null;
      }

      double var176;
      if (var1) {
         double var172 = var0.getX();
         double var273 = var0.prevX;
         double var174 = var172 - var273;
         double var276 = var2;
         var176 = var174 * var276;
      } else {
         var176 = 0.0;
      }

      double var15 = var176;
      double var169;
      if (var1) {
         double var165 = var0.getY();
         double var267 = var0.prevY;
         double var167 = var165 - var267;
         double var270 = var2;
         var169 = var167 * var270;
      } else {
         var169 = 0.0;
      }

      double var17 = var169;
      double var178;
      if (var1) {
         double var51 = var0.getZ();
         double var186 = var0.prevZ;
         double var53 = var51 - var186;
         double var189 = var2;
         var178 = var53 * var189;
      } else {
         var178 = 0.0;
      }

      double var19 = var178;
      double var162;
      if (var1) {
         double var58 = MINECRAFTCLIENT.player.getX();
         double var193 = MINECRAFTCLIENT.player.prevX;
         var162 = var58 - var193;
      } else {
         var162 = 0.0;
      }

      double var21 = var162;
      double var160;
      if (var1) {
         double var63 = MINECRAFTCLIENT.player.getZ();
         double var197 = MINECRAFTCLIENT.player.prevZ;
         var160 = var63 - var197;
      } else {
         var160 = 0.0;
      }

      double var23 = var160;
      double var66 = var0.getX();
      double var199 = var15;
      double var68 = var66 + var199;
      double var203 = MINECRAFTCLIENT.player.getX();
      double var7 = var21;
      double var205 = var203 + var7;
      double var25 = var68 - var205;
      double var74 = var0.getBoundingBox().minY;
      double var207 = var17;
      double var76 = var74 + var207;
      EntityPose var278 = var0.getPose();
      double var211 = var0.getEyeHeight(var278);
      double var80 = var76 + var211 - 0.18;
      double var218 = MINECRAFTCLIENT.player.getBoundingBox().minY;
      double var291;
      if (var1) {
         double var289 = MINECRAFTCLIENT.player.getY();
         double var305 = MINECRAFTCLIENT.player.prevY;
         var291 = var289 - var305;
      } else {
         var291 = 0.0;
      }

      double var220 = var218 + var291;
      double var82 = var80 - var220;
      ClientPlayerEntity var223 = MINECRAFTCLIENT.player;
      EntityPose var281 = MINECRAFTCLIENT.player.getPose();
      double var225 = var223.getEyeHeight(var281);
      double var27 = var82 - var225;
      double var87 = var0.getZ();
      double var227 = var19;
      double var89 = var87 + var227;
      double var231 = MINECRAFTCLIENT.player.getZ();
      double var293 = var23;
      double var233 = var231 + var293;
      double var29 = var89 - var233;
      double var93 = var25;
      double var235 = var29;
      double var31 = Math.hypot(var93, var235);
      float var33 = MINECRAFTCLIENT.player.getItemUseTime() / 20.0F;
      ClientPlayerEntity var103 = MINECRAFTCLIENT.player;
      Item var180 = Items.CROSSBOW;
      if (var103.isHolding(var180)) {
         var33 = 1.0F;
      }

      float var106 = var33;
      float var181 = var33;
      float var107 = var106 * var181;
      float var183 = var33 * 2.0F;
      float var34 = (var107 + var183) / 3.0F;
      if (var34 > 1.0F) {
         var34 = 1.0F;
      }

      double var35 = 0.05;
      double var37 = var34;
      double var118 = var37;
      double var238 = var37;
      double var120 = var118 * var238;
      double var240 = var37;
      double var122 = var120 * var240;
      double var242 = var37;
      double var124 = var122 * var242;
      double var307 = var31;
      double var11 = var31;
      double var309 = var307 * var11;
      double var297 = 0.05 * var309;
      double var317 = var27;
      double var313 = 2.0 * var317;
      double var319 = var37;
      double var13 = var37;
      double var321 = var319 * var13;
      double var315 = var313 * var321;
      double var299 = var297 + var315;
      double var246 = 0.05 * var299;
      double var39 = var124 - var246;
      if (var39 < 0.0) {
         return null;
      }

      double var132 = var37;
      double var250 = var37;
      double var134 = var132 * var250;
      double var254 = Math.sqrt(var39);
      double var136 = var134 - var254;
      double var301 = var31;
      double var258 = 0.05 * var301;
      double var41 = Math.atan(var136 / var258);
      double var142 = var29;
      double var260 = var25;
      float var43 = (float)(Math.toDegrees(Math.atan2(var142, var260)) - 90.0);
      float var44 = (float)(-Math.toDegrees(var41));
      float[] var159 = new float[2];
      float var283 = MathHelper.wrapDegrees(var43);
      var159[0] = var283;
      float var285 = MathHelper.clamp(var44, -90.0F, 90.0F);
      var159[1] = var285;
      return var159;
   }

   private Entity getEntity350() {
      Entity var4 = null;
      double var5 = 1.7976931348623157E308;
      float var7 = this.config10.getValue();

      for (Entity var9 : MINECRAFTCLIENT.world.getEntities()) {
         if (var9 != null) {
            Entity var30 = var9;
            ClientPlayerEntity var51 = MINECRAFTCLIENT.player;
            if (var30 != var51 && var9.isAlive()) {
               MsgManager var33 = Managers.msgManager;
               String var54 = var9.getName().getString();
               if (!var33.method56(var54)) {
                  Entity var55 = var9;
                  if (this.method576(var55)) {
                     ClientPlayerEntity var38 = MINECRAFTCLIENT.player;
                     Entity var56 = var9;
                     double var10 = var38.distanceTo(var56);
                     double var42 = var10;
                     double var57 = var7;
                     if (!(var42 > var57)) {
                        double var45 = var10;
                        double var59 = var5;
                        if (var45 < var59) {
                           var5 = var10;
                           var4 = var9;
                        }
                     }
                  }
               }
            }
         }
      }

      return var4;
   }

   private boolean method576(Entity var1) {
      if (!(var1 instanceof PlayerEntity var3)) {
         return false;
      } else {
         if (!this.config2.getValue()) {
            return false;
         }

         if (!this.config6.getValue()) {
            return true;
         }

         boolean var4 = false;
         Iterator var5 = var3.getArmorItems().iterator();

         while (true) {
            if (var5.hasNext()) {
               if (((ItemStack)var5.next()).isEmpty()) {
                  continue;
               }

               var4 = true;
               boolean var33 = var4;
               if (!var33) {
                  break;
               }
            } else {
               boolean var37 = var4;
               if (!var37) {
                  break;
               }
            }

            return true;
         }

         return false;
      }
   }

   private boolean isFlag764() {
      int var3 = 0;

      while (true) {
         int var9 = var3;
         int var41 = MINECRAFTCLIENT.player.getInventory().size();
         if (var9 >= var41) {
            return false;
         }

         PlayerInventory var13 = MINECRAFTCLIENT.player.getInventory();
         int var42 = var3;
         ItemStack var4 = var13.getStack(var42);
         if (!(var4.getItem() instanceof ArrowItem)) {
            var3++;
         } else {
            ItemStack var18 = var4;
            ComponentType<PotionContentsComponent> var43 = DataComponentTypes.POTION_CONTENTS;
            PotionContentsComponent var5 = var18.get(var43);
            if (var5 != null) {
               Iterator var6 = var5.getEffects().iterator();

               while (var6.hasNext()) {
                  RegistryEntry var8 = ((StatusEffectInstance)var6.next()).getEffectType();
                  if (((StatusEffect)var8.value()).isBeneficial()) {
                     RegistryEntry var36 = var8;
                     RegistryEntry var44 = StatusEffects.SLOW_FALLING;
                     if (var36 != var44) {
                        RegistryEntry var37 = var8;
                        RegistryEntry var45 = StatusEffects.JUMP_BOOST;
                        if (var37 != var45) {
                           return true;
                        }
                     }
                  }
               }
            }

            var3++;
         }
      }
   }

   private Box method1176(Entity var1, int var2) {
      double var17 = var1.getX();
      double var40 = var1.prevX;
      double var19 = var17 - var40;
      double var43 = var2;
      double var11 = var19 * var43;
      double var24 = var1.getY();
      double var46 = var1.prevY;
      double var26 = var24 - var46;
      double var49 = var2;
      double var13 = var26 * var49;
      double var31 = var1.getZ();
      double var52 = var1.prevZ;
      double var33 = var31 - var52;
      double var55 = var2;
      double var15 = var33 * var55;
      Box var38 = var1.getBoundingBox();
      double var4 = var11;
      double var7 = var13;
      double var9 = var15;
      return var38.offset(var4, var7, var9);
   }

   private boolean method1017(Vec3d var1) {
      ClientWorld var10 = MINECRAFTCLIENT.world;
      Vec3d var18 = MINECRAFTCLIENT.player.getEyePos();
      ShapeType var6 = ShapeType.COLLIDER;
      FluidHandling var7 = FluidHandling.NONE;
      ClientPlayerEntity var19 = MINECRAFTCLIENT.player;
      RaycastContext var3 = new RaycastContext(var18, var1, var6, var7, var19);
      BlockHitResult var9 = var10.raycast(var3);
      boolean var15;
      if (var9 != null) {
         Type var14 = var9.getType();
         Type var16 = Type.MISS;
         if (var14 == var16) {
            var15 = true;
         } else {
            var15 = false;
         }
      } else {
         var15 = true;
      }

      return var15;
   }

   public float[] method1110() {
      return this.array;
   }
}
