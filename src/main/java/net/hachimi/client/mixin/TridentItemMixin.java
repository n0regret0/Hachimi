package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.TridentItemOnStoppedUsingEvent;
import net.hachimi.client.impl.event.TridentItemUseEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity.PickupPermission;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TridentItem.class)
public abstract class TridentItemMixin implements Interface30 {
   @Shadow
   public abstract int getMaxUseTime(ItemStack var1, LivingEntity var2);

   @Shadow
   protected static boolean isAboutToBreak(ItemStack var0) {
      return false;
   }

   @Inject(method = "use", at = @At("HEAD"), cancellable = true)
   private void hookUse(World var1, PlayerEntity var2, Hand var3, CallbackInfoReturnable<TypedActionResult<ItemStack>> var4) {
      TridentItemUseEvent var5 = new TridentItemUseEvent();
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
         ItemStack var6 = var2.getStackInHand(var3);
         if (var6.getDamage() >= var6.getMaxDamage() - 1) {
            var4.setReturnValue(TypedActionResult.fail(var6));
            return;
         }

         var2.setCurrentHand(var3);
         var4.setReturnValue(TypedActionResult.consume(var6));
      }
   }

   @Inject(method = "onStoppedUsing", at = @At("HEAD"), cancellable = true)
   private void hookOnStoppedUsing(ItemStack var1, World var2, LivingEntity var3, int var4, CallbackInfo var5) {
      if (var3 instanceof PlayerEntity var6) {
         int var7 = this.getMaxUseTime(var1, var3) - var4;
         TridentItemOnStoppedUsingEvent var8 = new TridentItemOnStoppedUsingEvent();
         EventBus.INSTANCE.dispatch(var8);
         if (var8.isCanceled() || var7 >= 10) {
            TridentItemUseEvent var9 = new TridentItemUseEvent();
            EventBus.INSTANCE.dispatch(var9);
            if (var9.isCanceled()) {
               var5.cancel();
               if (var7 >= 10) {
                  float var10 = EnchantmentHelper.getTridentSpinAttackStrength(var1, var6);
                  if ((!(var10 > 0.0F) || var6.isTouchingWaterOrRain()) && !isAboutToBreak(var1)) {
                     RegistryEntry var11 = EnchantmentHelper.getEffect(var1, EnchantmentEffectComponentTypes.TRIDENT_SOUND)
                        .orElse(SoundEvents.ITEM_TRIDENT_THROW);
                     if (!var2.isClient) {
                        var1.damage(1, var6, LivingEntity.getSlotForHand(var3.getActiveHand()));
                        if (var10 == 0.0F) {
                           TridentEntity var12 = new TridentEntity(var2, var6, var1);
                           var12.setVelocity(var6, var6.getPitch(), var6.getYaw(), 0.0F, 2.5F, 1.0F);
                           if (var6.isInCreativeMode()) {
                              var12.pickupType = PickupPermission.CREATIVE_ONLY;
                           }

                           var2.spawnEntity(var12);
                           var2.playSoundFromEntity((PlayerEntity)null, var12, (SoundEvent)var11.value(), SoundCategory.PLAYERS, 1.0F, 1.0F);
                           if (!var6.isInCreativeMode()) {
                              var6.getInventory().removeOne(var1);
                           }
                        }
                     }

                     var6.incrementStat(Stats.USED.getOrCreateStat((TridentItem)(Object)this));
                     if (var10 > 0.0F) {
                        float var19 = var6.getYaw();
                        float var13 = var6.getPitch();
                        float var14 = -MathHelper.sin(var19 * 0.017453292F) * MathHelper.cos(var13 * 0.017453292F);
                        float var15 = -MathHelper.sin(var13 * 0.017453292F);
                        float var16 = MathHelper.cos(var19 * 0.017453292F) * MathHelper.cos(var13 * 0.017453292F);
                        float var17 = MathHelper.sqrt(var14 * var14 + var15 * var15 + var16 * var16);
                        var14 *= var10 / var17;
                        var15 *= var10 / var17;
                        var16 *= var10 / var17;
                        var6.addVelocity(var14, var15, var16);
                        var6.useRiptide(20, 8.0F, var1);
                        if (var6.isOnGround()) {
                           float var18 = 1.1999999F;
                           var6.move(MovementType.SELF, new Vec3d(0.0, 1.1999999284744263, 0.0));
                        }

                        var2.playSoundFromEntity((PlayerEntity)null, var6, (SoundEvent)var11.value(), SoundCategory.PLAYERS, 1.0F, 1.0F);
                     }
                  }
               }
            }
         }
      }
   }
}
