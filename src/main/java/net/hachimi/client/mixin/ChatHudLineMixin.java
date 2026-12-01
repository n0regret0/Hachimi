package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface22;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.gui.hud.ChatHudLine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ChatHudLine.class)
public abstract class ChatHudLineMixin implements Interface22, Interface30 {
   @Unique
   private int id;

   @Override
   public int getId() {
      return this.id;
   }

   @Override
   public void setId(int var1) {
      this.id = var1;
   }
}
