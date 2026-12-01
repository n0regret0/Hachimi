package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

@Cancelable
public class InGameHudSelectedSlotXEvent extends Event {
   private final DrawContext drawContext;
   private final Identifier identifier;
   private int intVal;
   private final int intVal1;
   private final int intVal2;
   private final int intVal3;
   private final int intVal4;

   public InGameHudSelectedSlotXEvent(DrawContext var1, Identifier var2, int var3, int var4, int var5, int var6, int var7) {
      this.drawContext = var1;
      this.identifier = var2;
      this.intVal = var3;
      this.intVal1 = var4;
      this.intVal2 = var5;
      this.intVal3 = var6;
      this.intVal4 = var7;
   }

   public DrawContext getDrawContext386() {
      return this.drawContext;
   }

   public Identifier getIdentifier75() {
      return this.identifier;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }

   public int method77() {
      return this.intVal1;
   }

   public int method396() {
      return this.intVal2;
   }

   public int method397() {
      return this.intVal3;
   }

   public int method398() {
      return this.intVal4;
   }
}
