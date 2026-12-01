package net.hachimi.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Invoker("syncSelectedSlot")
   void hookSyncSelectedSlot();

   @Invoker("interactBlockInternal")
   ActionResult hookInteractBlockInternal(ClientPlayerEntity var1, Hand var2, BlockHitResult var3);

   @Accessor("currentBreakingProgress")
   float hookGetCurrentBreakingProgress();

   @Accessor("currentBreakingProgress")
   void hookSetCurrentBreakingProgress(float var1);

   @Accessor("currentBreakingPos")
   BlockPos hookGetCurrentBreakingPos();

   @Accessor("lastSelectedSlot")
   void setLastSelectedSlot(int var1);
}
