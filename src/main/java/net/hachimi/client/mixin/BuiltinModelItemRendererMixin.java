package net.hachimi.client.mixin;

import com.google.common.collect.Maps;
import java.util.Map;
import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.block.SkullBlock.SkullType;
import net.minecraft.block.SkullBlock.Type;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.item.BuiltinModelItemRenderer;
import net.minecraft.client.texture.PlayerSkinProvider;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BuiltinModelItemRenderer.class)
public class BuiltinModelItemRendererMixin {
   @Unique
   private static final Map<SkullType, Identifier> TEXTURES = Util.make(Maps.newHashMap(), var0 -> {
      var0.put(Type.SKELETON, Identifier.of("textures/entity/skeleton/skeleton.png"));
      var0.put(Type.WITHER_SKELETON, Identifier.of("textures/entity/skeleton/wither_skeleton.png"));
      var0.put(Type.ZOMBIE, Identifier.of("textures/entity/zombie/zombie.png"));
      var0.put(Type.CREEPER, Identifier.of("textures/entity/creeper/creeper.png"));
      var0.put(Type.DRAGON, Identifier.of("textures/entity/enderdragon/dragon.png"));
      var0.put(Type.PIGLIN, Identifier.of("textures/entity/piglin/piglin.png"));
      var0.put(Type.PLAYER, DefaultSkinHelper.getTexture());
   });

   @Redirect(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/block/entity/SkullBlockEntityRenderer;getRenderLayer(Lnet/minecraft/block/SkullBlock$SkullType;Lnet/minecraft/component/type/ProfileComponent;)Lnet/minecraft/client/render/RenderLayer;"
      )
   )
   public RenderLayer hookGetRenderLayer(SkullType var1, ProfileComponent var2) {
      Identifier var3 = TEXTURES.get(var1);
      if (var1 == Type.PLAYER && var2 != null) {
         PlayerSkinProvider var4 = MinecraftClient.getInstance().getSkinProvider();
         return TextSeeThroughHelper.BIFUNCTION.apply(var4.getSkinTextures(var2.gameProfile()).texture(), true);
      } else {
         return TextSeeThroughHelper.BIFUNCTION7.apply(var3, true);
      }
   }
}
