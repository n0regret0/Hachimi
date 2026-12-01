package net.hachimi.client.util;

import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.impl.gui.screen.CustomWindowsScreen2;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.sound.SoundEvent;

public class MouseClickedHelper10 extends ConfigHelper<List<?>> {
   private static final String EDIT_LABEL = "[edit]";

   public MouseClickedHelper10(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<List<?>> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var14 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var43 = UI.getUIModule845().method77();
      float var34 = var8 + var43;
      this.setHeight(var34);
      this.x = var2;
      this.y = var3;
      boolean var11 = this.isWithin(var4, var5);
      int var47 = this.getAnimatedButtonColor(true, var11).getRGB();
      this.rect(var1, var47);
      int var25;
      if (UI.isFlag87()) {
         var25 = -16777216;
      } else {
         var25 = -1;
      }

      byte var16 = (byte)var25;
      String var51 = UI.method387(this.config.getDisplayName());
      float var12 = var14;
      float var63 = 2.0F * var12;
      float var56 = var2 + var63;
      float var76 = UI.getUIModule845().method137();
      float var13 = var14;
      float var77 = var76 * var13;
      float var65 = var3 + var77;
      byte var78 = var16;
      this.drawStringScaled(var1, var51, var56, var65, var78);
      float var30 = Helper12.method71("[edit]");
      float var41 = var14;
      float var17 = var30 * var41;
      float var68 = this.width;
      float var79 = var14;
      float var69 = var68 * var79;
      float var59 = var2 + var69;
      float var80 = var14;
      float var71 = 2.0F * var80;
      float var60 = var59 - var71;
      float var72 = var17;
      float var61 = var60 - var72;
      float var82 = UI.getUIModule845().method137();
      float var85 = var14;
      float var83 = var82 * var85;
      float var74 = var3 + var83;
      byte var84 = var16;
      this.drawStringScaled(var1, "§7[edit]", var61, var74, var84);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.isWithin(var1, var3) && var5 == 0) {
         if (UI.getUIModule845().isFlag764()) {
            HachimiclientManager var17 = Managers.hachimiclientManager;
            SoundEvent var20 = HachimiclientManager.SOUNDEVENT;
            var17.setValue737(var20);
         }

         MinecraftClient var12 = MinecraftClient.getInstance();
         MinecraftClient var19 = var12;
         Screen var23 = var12.currentScreen;
         ItemListConfig var25 = (ItemListConfig)this.config;
         CustomWindowsScreen2 var21 = new CustomWindowsScreen2(var23, var25);
         var19.setScreen(var21);
      }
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
