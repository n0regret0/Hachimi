package net.hachimi.client.impl.manager;

import com.mojang.blaze3d.platform.GlStateManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.impl.gui.screen.HUDScreen;
import net.hachimi.client.impl.module.HUD;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;

public class RadiusManager implements Interface30 {
   private final Map<String, Hud> map;
   private static final String a = "Error in hash";

   public RadiusManager() {
      LinkedHashMap var2 = new LinkedHashMap();
      Map var5 = Collections.synchronizedMap(var2);
      this.map = var5;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onInGameHudRenderEvent(InGameHudRenderEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!MINECRAFTCLIENT.options.hudHidden) {
            if (!(MINECRAFTCLIENT.currentScreen instanceof HUDScreen) && HUD.getHUDModule472() != null && HUD.getHUDModule472().isFlag84()) {
               DrawContext var19 = var1.getDrawContext386();
               float var20 = var1.method137();
               this.method519(var19, var20, false);
            }
         }
      }
   }

   public void method519(DrawContext var1, float var2, boolean var3) {
      boolean var8 = false;

      for (Hud var10 : this.map.values()) {
         if (var10.isFlag84()) {
            var10.execute59();
            if (var10.isFlag415() && var10.isFlag87()) {
               var8 = true;
            }
         }
      }

      if (var8 && Managers.shaderTargetManager != null) {
         float var60;
         if (HUD.getHUDModule472() != null) {
            var60 = HUD.getHUDModule472().method137();
         } else {
            var60 = 8.0F;
         }

         float var61 = var60;
         method524(() -> this.setValue523(var1), var61, var2);
      }

      for (Hud var70 : this.map.values()) {
         if (var70.isFlag84()) {
            if (var70.isFlag415()) {
               if (!var70.isFlag87()) {
                  var70.setValue871(var1);
               }

               var1.getMatrices().push();
               var1.getMatrices().translate(2.0F, 2.0F, 0.0F);
               var70.setValue869(var1);
               var1.getMatrices().pop();
            } else {
               var70.setValue869(var1);
            }

            if (var3) {
               var70.setValue523(var1);
            }
         }
      }
   }

   public void setValue520(Hud var1) {
      Map var5 = this.map;
      String var7 = var1.getId();
      Object var6 = var5.put(var7, var1);
   }

   public Hud method521(String var1) {
      if (var1 != null) {
         if (var1.isEmpty()) {
            return null;
         }

         Hud var4 = this.map.get(var1);
         if (var4 != null) {
            return var4;
         }

         for (Hud var6 : this.map.values()) {
            if (var6.getName().equalsIgnoreCase(var1)) {
               return var6;
            }

            if (var6.getId().equalsIgnoreCase(var1)) {
               return var6;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public List<Hud> getList522() {
      Collection var4 = this.map.values();
      return new ArrayList<>(var4);
   }

   void setValue523(DrawContext var1) {
      for (Hud var5 : this.map.values()) {
         if (var5.isFlag84() && var5.isFlag415() && var5.isFlag87()) {
            var5.setValue871(var1);
         }
      }
   }

   public static void method524(Runnable var0, float var1, float var2) {
      try {
         Managers.shaderTargetManager.execute51();
         Interface6 var9 = Managers.shaderTargetManager.getInterface6347();
         if (var9 != null) {
            Framebuffer var10 = MINECRAFTCLIENT.getFramebuffer();
            ShaderTargetManager var17 = Managers.shaderTargetManager;
            Interface6 var4 = var9;
            Framebuffer var5 = var10;
            Interface6 var6 = var9;
            var17.method334(var4, () -> {
               GlStateManager._activeTexture(33985);
               GlStateManager._bindTexture(var5.getColorAttachment());
               var6.method263("radius", var1);
               float var31 = MINECRAFTCLIENT.getWindow().getScaledWidth();
               float var24 = 1.0F / var31;
               float var37 = MINECRAFTCLIENT.getWindow().getScaledHeight();
               float var33 = 1.0F / var37;
               var6.method264("texelSize", var24, var33);
               var6.method262("imageTexture", 1);
               var6.setValue260(var2);
            }, var0);
            return;
         }
      } catch (Throwable var22) {
      }

      var0.run();
   }
}
