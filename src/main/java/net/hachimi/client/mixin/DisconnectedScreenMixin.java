package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(DisconnectedScreen.class)
public abstract class DisconnectedScreenMixin extends ScreenMixin implements Interface30 {
}
