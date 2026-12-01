package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.AbstractBlockAbstractBlockStateOnGetEvent;
import net.hachimi.client.impl.event.BlockCollisionSpliteratorGetCollisioEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockCollisionSpliterator;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BlockCollisionSpliterator.class)
public class BlockCollisionSpliteratorMixin implements Interface30 {
   @Redirect(
      method = "computeNext",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/block/BlockState;getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;"
      )
   )
   private VoxelShape hookGetCollisionShape(BlockState var1, BlockView var2, BlockPos var3, ShapeContext var4) {
      VoxelShape var5 = var1.getCollisionShape(var2, var3, var4);
      if (var2 != MINECRAFTCLIENT.world) {
         return var5;
      }

      AbstractBlockAbstractBlockStateOnGetEvent var6 = new AbstractBlockAbstractBlockStateOnGetEvent(var3, var5);
      EventBus.INSTANCE.dispatch(var6);
      if (var6.isCanceled()) {
         return var6.getVoxelShape431();
      }

      BlockCollisionSpliteratorGetCollisioEvent var7 = new BlockCollisionSpliteratorGetCollisioEvent(var5, var3, var1);
      EventBus.INSTANCE.dispatch(var7);
      return var7.isCanceled() ? var7.getVoxelShape431() : var5;
   }
}
