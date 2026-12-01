package net.hachimi.client.util;

import net.minecraft.client.render.RenderPhase.DepthTest;
import org.lwjgl.opengl.GL11;

public class DepthTestHelper extends DepthTest {
   public DepthTestHelper() {
      super("depth_test", 519);
   }

   @Override
   public void startDrawing() {
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDepthFunc(514);
   }

   @Override
   public void endDrawing() {
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      GL11.glDepthFunc(515);
      GL11.glDepthFunc(519);
   }
}
