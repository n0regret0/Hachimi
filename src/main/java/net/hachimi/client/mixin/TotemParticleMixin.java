package net.hachimi.client.mixin;

import java.awt.Color;
import net.hachimi.client.impl.event.TotemParticleInitEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.particle.TotemParticle;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TotemParticle.class)
public abstract class TotemParticleMixin extends ParticleMixin {
   @Inject(method = "<init>", at = @At("TAIL"))
   private void hookInit(
      ClientWorld var1, double var2, double var4, double var6, double var8, double var10, double var12, SpriteProvider var14, CallbackInfo var15
   ) {
      TotemParticleInitEvent var16 = new TotemParticleInitEvent();
      EventBus.INSTANCE.dispatch(var16);
      if (var16.isCanceled()) {
         Color var17 = var16.getColor368();
         this.setColor(var17.getRed() / 255.0F, var17.getGreen() / 255.0F, var17.getBlue() / 255.0F);
      }
   }
}
