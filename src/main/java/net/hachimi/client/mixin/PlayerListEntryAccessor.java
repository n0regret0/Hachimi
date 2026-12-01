package net.hachimi.client.mixin;

import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(PlayerListEntry.class)
public interface PlayerListEntryAccessor {
   @Invoker("setDisplayName")
   void invokeSetDisplayName(Text var1);
}
