package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

@Cancelable
public class HandledScreenRenderHookEvent extends StageEvent {
   public final DrawContext drawContext;
   private final ItemStack itemStack;
   private final int intVal;
   private final int intVal1;

   public HandledScreenRenderHookEvent(DrawContext var1, ItemStack var2, int var3, int var4) {
      this.drawContext = var1;
      this.itemStack = var2;
      this.intVal = var3;
      this.intVal1 = var4;
   }

   public DrawContext getDrawContext386() {
      return this.drawContext;
   }

   public ItemStack getItemStack370() {
      return this.itemStack;
   }

   public int method76() {
      return this.intVal;
   }

   public int method77() {
      return this.intVal1;
   }
}
