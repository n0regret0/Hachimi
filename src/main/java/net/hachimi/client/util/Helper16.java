package net.hachimi.client.util;

import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.RenderPhaseAccessor;
import net.minecraft.client.render.RenderPhase.Lightmap;

public class Helper16 extends Lightmap {
   public Helper16() {
      super(false);
      ((RenderPhaseAccessor)(Object)this).hookSetBeginAction(() -> Managers.closeManager.execute52());
      ((RenderPhaseAccessor)(Object)this).hookSetEndAction(() -> Managers.closeManager.execute51());
   }
}
