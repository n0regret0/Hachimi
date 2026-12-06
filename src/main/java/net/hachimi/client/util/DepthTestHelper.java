package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.RenderPhase.DepthTest;

public class DepthTestHelper extends DepthTest {
   public DepthTestHelper() {
      super("depth_test", 514);
   }

   @Override
   public void startDrawing() {
      RenderSystem.enableDepthTest();
      RenderSystem.depthMask(true);
      RenderSystem.depthFunc(514);
   }

   @Override
   public void endDrawing() {
      RenderSystem.disableDepthTest();
      RenderSystem.depthMask(false);
      RenderSystem.depthFunc(515);
   }
}
