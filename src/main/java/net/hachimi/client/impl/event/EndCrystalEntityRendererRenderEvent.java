package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.EndCrystalEntity;

@Cancelable
public class EndCrystalEntityRendererRenderEvent extends Event {
   public final EndCrystalEntity endCrystalEntity;
   public final float floatVal;
   public final float floatVal1;
   public final MatrixStack matrixStack;
   public final int intVal;
   public final ModelPart modelPart;
   public final ModelPart modelPart2;
   public float floatVal3 = 1.0F;
   public float floatVal4 = 1.0F;
   public boolean flag = true;
   public float floatVal5 = 0.0F;

   public EndCrystalEntityRendererRenderEvent(EndCrystalEntity var1, float var2, float var3, MatrixStack var4, int var5, ModelPart var6, ModelPart var7) {
      this.endCrystalEntity = var1;
      this.floatVal = var2;
      this.floatVal1 = var3;
      this.matrixStack = var4;
      this.intVal = var5;
      this.modelPart = var6;
      this.modelPart2 = var7;
   }

   public float method137() {
      return this.floatVal3;
   }

   public float method363() {
      return this.floatVal4;
   }

   public boolean isFlag84() {
      return this.flag;
   }

   public void setValue358(float var1) {
      this.floatVal3 = var1;
   }

   public void setValue364(float var1) {
      this.floatVal4 = var1;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }

   public float method366() {
      return this.floatVal5;
   }

   public void setValue425(float var1) {
      this.floatVal5 = var1;
   }
}
