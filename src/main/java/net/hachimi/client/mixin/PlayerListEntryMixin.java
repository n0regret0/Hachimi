package net.hachimi.client.mixin;

import com.mojang.authlib.GameProfile;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.PlayerListEntryGetSkinTexturesEvent;
import net.hachimi.client.impl.event.PlayerListEntryInitEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListEntry.class)
public class PlayerListEntryMixin implements Interface30 {
   @Shadow
   @Final
   private GameProfile profile;
   @Unique
   private Identifier capeTexture;
   @Unique
   private boolean capeTextureLoaded;

   @Inject(method = "<init>(Lcom/mojang/authlib/GameProfile;Z)V", at = @At("TAIL"))
   private void hookInit(GameProfile var1, boolean var2, CallbackInfo var3) {
      if (!this.capeTextureLoaded) {
         PlayerListEntryInitEvent var4 = new PlayerListEntryInitEvent(var1, var1x -> this.capeTexture = var1x);
         EventBus.INSTANCE.dispatch(var4);
         this.capeTextureLoaded = true;
      }
   }

   @Inject(method = "getSkinTextures", at = @At("TAIL"), cancellable = true)
   private void hookGetSkinTextures(CallbackInfoReturnable<SkinTextures> var1) {
      PlayerListEntryGetSkinTexturesEvent var2 = new PlayerListEntryGetSkinTexturesEvent(this.profile);
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         Identifier var3 = var2.isFlag84() ? this.capeTexture : null;
         if (var2.getIdentifier75() != null) {
            var3 = var2.getIdentifier75();
         }

         if (var3 != null) {
            SkinTextures var4 = (SkinTextures)var1.getReturnValue();
            SkinTextures var5 = new SkinTextures(var4.texture(), var4.textureUrl(), var3, var3, var4.model(), var4.secure());
            var1.setReturnValue(var5);
         }
      }
   }
}
