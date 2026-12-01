package net.hachimi.client.util;

import net.hachimi.client.api.MouseClickedInterface;
import net.minecraft.client.gui.DrawContext;

public class MouseClickedHelper extends StringScaledHelper implements MouseClickedInterface {
   protected float px;
   protected float py;
   protected float fheight;

   public MouseClickedHelper(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4) {
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
   }

   @Override
   public void charTyped(char var1, int var2) {
   }
}
