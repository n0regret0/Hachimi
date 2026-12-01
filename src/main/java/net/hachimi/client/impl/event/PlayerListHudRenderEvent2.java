package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

@Cancelable
public class PlayerListHudRenderEvent2 extends ClientEvent12 {
   private final Text text;
   private final DrawContext drawContext;
   private final TextRenderer textRenderer;
   private final double doubleVal;
   private final double doubleVal1;
   private final int intVal;

   public PlayerListHudRenderEvent2(Text var1, DrawContext var2, TextRenderer var3, double var4, double var6, int var8) {
      this.drawContext = var2;
      this.textRenderer = var3;
      this.text = var1;
      this.doubleVal = var4;
      this.doubleVal1 = var6;
      this.intVal = var8;
   }

   public DrawContext getDrawContext386() {
      return this.drawContext;
   }

   public MatrixStack getMatrixStack135() {
      return this.drawContext.getMatrices();
   }

   public TextRenderer getTextRenderer394() {
      return this.textRenderer;
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }

   public int method76() {
      return this.intVal;
   }

   public Text getText391() {
      return this.text;
   }
}
