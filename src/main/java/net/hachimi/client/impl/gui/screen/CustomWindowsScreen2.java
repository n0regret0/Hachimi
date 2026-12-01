package net.hachimi.client.impl.gui.screen;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.model.IndexData2;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.util.Helper12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.MathHelper;

public class CustomWindowsScreen2 extends Screen {
   private final Screen parent;
   private final ItemListConfig config;
   private final ArrayList<IndexData2> selectedEntries;
   private final ArrayList<IndexData2> allEntries;
   private float winX;
   private float winY;
   private float winWidth;
   private float winHeight;
   private float dragOffsetX;
   private float dragOffsetY;
   private float targetScroll;
   private float currentScroll;
   private float totalContentHeight;
   private boolean draggingWindow;
   private boolean hoveredWindow;
   private boolean resizingWindow;
   private boolean draggingScrollbar;
   private boolean allTab;
   private boolean searching;
   private String searchText;

   public CustomWindowsScreen2(Screen var1, ItemListConfig var2) {
      super(Text.of("CustomWindows"));
      ArrayList var40 = new ArrayList();
      this.selectedEntries = var40;
      ArrayList var41 = new ArrayList();
      this.allEntries = var41;
      this.winWidth = 200.0F;
      this.winHeight = 300.0F;
      this.allTab = true;
      this.searching = false;
      this.searchText = "Search";
      this.parent = var1;
      this.config = var2;
      MinecraftClient var10 = MinecraftClient.getInstance();
      float var55 = var10.getWindow().getScaledWidth() / 2.0F - 100.0F;
      this.winX = var55;
      float var61 = var10.getWindow().getScaledHeight() / 2.0F - 150.0F;
      this.winY = var61;
      this.rebuildSelectedEntries();
      int var11 = 0;

      for (Item var13 : Registries.ITEM) {
         ArrayList var36 = this.allEntries;
         int var69 = var11;
         float var71 = var11 * 20;
         Item var72 = var13;
         String var73 = var13.getTranslationKey();
         IndexData2 var62 = new IndexData2(var69, var71, var72, var73);
         boolean var37 = var36.add(var62);
         var11++;
      }
   }

   @Override
   protected void init() {
      float var8 = this.width / 2.0F;
      float var17 = this.winWidth / 2.0F;
      float var9 = var8 - var17;
      this.winX = var9;
      float var13 = this.height / 2.0F;
      float var21 = this.winHeight / 2.0F;
      float var14 = var13 - var21;
      this.winY = var14;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (this.client != null && this.client.player == null) {
         this.renderBackground(var1, var2, var3, var4);
      }

      if (this.draggingWindow) {
         float var221 = var2;
         float var390 = this.dragOffsetX;
         float var222 = var221 - var390;
         this.winX = var222;
         float var224 = var3;
         float var392 = this.dragOffsetY;
         float var225 = var224 - var392;
         this.winY = var225;
      } else if (this.resizingWindow) {
         float var580 = var2;
         float var744 = this.dragOffsetX;
         float var581 = var580 - var744;
         float var386 = Math.max(130.0F, var581);
         this.winWidth = var386;
         float var583 = var3;
         float var746 = this.dragOffsetY;
         float var584 = var583 - var746;
         float var388 = Math.max(100.0F, var584);
         this.winHeight = var388;
      }

      float var227 = this.currentScroll;
      float var394 = this.targetScroll;
      float var228 = lerpScroll(var227, var394);
      this.currentScroll = var228;
      Color var43 = new Color(-983868581, true);
      Color var17 = var43;
      RenderSystem.enableBlend();
      MatrixStack var45 = var1.getMatrices();
      float var230 = this.winX;
      float var397 = this.winY;
      float var588 = this.winWidth + 10.0F;
      float var749 = this.winHeight;
      CustomWindowsScreen.drawFilledRect(var45, var230, var397, var588, var749, -1072689136);
      MatrixStack var47 = var1.getMatrices();
      float var233 = this.winX + 0.5F;
      float var400 = this.winY;
      float var591 = this.winWidth + 9.0F;
      Color var888 = new Color(1593835520, true);
      CustomWindowsScreen.drawFilledRect(var47, var233, var400, var591, 16.0F, var888);
      Color var214;
      if (Settings.getSettingsModule836() != null) {
         var214 = Settings.getSettingsModule836().getColor368();
      } else {
         var214 = new Color(181, 156, 255);
      }

      Color var18 = var214;
      int var403 = var18.getRed();
      int var594 = var18.getGreen();
      int var754 = var18.getBlue();
      Color var49 = new Color(var403, var594, var754, 0);
      Color var19 = var49;
      MatrixStack var51 = var1.getMatrices();
      float var236 = this.winX + 2.0F;
      float var407 = this.winY + 16.0F;
      float var598 = this.winX + 2.0F;
      float var758 = this.winWidth / 2.0F;
      float var600 = var598 + var758 - 2.0F;
      float var762 = this.winY + 16.5F;
      Color var892 = var19;
      Color var955 = var18;
      CustomWindowsScreen.drawHorizontalGradient(var51, var236, var407, var600, var762, var892, var955);
      MatrixStack var53 = var1.getMatrices();
      float var239 = this.winX + 2.0F;
      float var411 = this.winWidth / 2.0F;
      float var241 = var239 + var411 - 2.0F;
      float var415 = this.winY + 16.0F;
      float var605 = this.winX + 2.0F;
      float var765 = this.winWidth;
      float var607 = var605 + var765 - 4.0F;
      float var769 = this.winY + 16.5F;
      Color var894 = var18;
      Color var956 = var19;
      CustomWindowsScreen.drawHorizontalGradient(var53, var241, var415, var607, var769, var894, var956);
      float var419 = this.winX + 4.0F;
      float var612 = this.winY + 5.5F;
      Helper12.method195(var1, "Items", var419, var612, -1);
      double var56 = var2;
      double var421 = var3;
      float var773 = this.winX;
      float var896 = this.winWidth;
      double var776 = var773 + var896 - 4.0F;
      double var960 = this.winY + 3.0F;
      boolean var20 = CustomWindowsScreen.isHovered(var56, var421, var776, var960, 10.0, 10.0);
      MatrixStack var60 = var1.getMatrices();
      float var245 = this.winX;
      float var424 = this.winWidth;
      float var247 = var245 + var424 - 4.0F;
      float var428 = this.winY + 3.0F;
      float var614 = 10.0F;
      float var778 = 10.0F;
      Color var952;
      if (var20) {
         var952 = new Color(-982026377, true);
      } else {
         var952 = new Color(-984131753, true);
      }

      Color var962 = var17;
      CustomWindowsScreen.drawBorderedRect(var60, var247, var428, var614, var778, var952, var962);
      float var212;
      if (this.totalContentHeight > 0.0F) {
         float var211 = this.winHeight - 35.0F;
         float var384 = this.totalContentHeight;
         var212 = var211 / var384;
      } else {
         var212 = 1.0F;
      }

      float var21 = var212;
      double var65 = var2;
      double var430 = var3;
      float var780 = this.winX;
      float var900 = this.winWidth;
      double var782 = var780 + var900;
      double var966 = this.winY + 19.0F;
      double var1037 = this.winHeight - 34.0F;
      boolean var22 = CustomWindowsScreen.isHovered(var65, var430, var782, var966, 6.0, var1037);
      MatrixStack var69 = var1.getMatrices();
      float var250 = this.winX;
      float var433 = this.winWidth;
      float var251 = var250 + var433;
      float var436 = this.winY + 19.0F;
      float var616 = 6.0F;
      float var786 = this.winHeight - 34.0F;
      Color var903;
      if (var22) {
         var903 = new Color(1595085587, true);
      } else {
         var903 = new Color(1593835520, true);
      }

      Color var968 = var17;
      CustomWindowsScreen.drawBorderedRect(var69, var251, var436, var616, var786, var903, var968);
      MatrixStack var71 = var1.getMatrices();
      float var253 = this.winX;
      float var438 = this.winWidth;
      float var254 = var253 + var438;
      float var441 = this.winY + 19.0F;
      float var619 = this.targetScroll;
      float var787 = var21;
      float var620 = var619 * var787;
      float var442 = var441 - var620;
      float var623 = this.winY + 19.0F;
      float var443 = Math.max(var442, var623);
      float var791 = this.winHeight - 34.0F;
      float var905 = var21;
      float var792 = var791 * var905;
      float var908 = this.winHeight - 34.0F;
      float var793 = Math.min(var792, var908);
      Color var909 = new Color(-1590611663, true);
      CustomWindowsScreen.drawFilledRect(var71, var254, var443, 6.0F, var793, var909);
      MatrixStack var73 = var1.getMatrices();
      float var256 = this.winX;
      float var445 = this.winWidth;
      float var258 = var256 + var445 - 2.0F;
      float var449 = this.winY + 5.0F;
      float var627 = this.winX;
      float var795 = this.winWidth;
      float var629 = var627 + var795 + 4.0F;
      float var799 = this.winY + 11.0F;
      CustomWindowsScreen.drawLine(var73, var258, var449, var629, var799, -1);
      MatrixStack var75 = var1.getMatrices();
      float var260 = this.winX;
      float var451 = this.winWidth;
      float var262 = var260 + var451 - 2.0F;
      float var455 = this.winY + 11.0F;
      float var632 = this.winX;
      float var801 = this.winWidth;
      float var634 = var632 + var801 + 4.0F;
      float var805 = this.winY + 5.0F;
      CustomWindowsScreen.drawLine(var75, var262, var455, var634, var805, -1);
      RenderSystem.disableBlend();
      if (this.draggingScrollbar && this.totalContentHeight > 0.0F) {
         float var82 = var3;
         float var265 = this.winY;
         float var84 = var82 - var265 - 19.0F;
         float var269 = this.winHeight - 34.0F;
         float var270 = var84 / var269;
         float var458 = this.totalContentHeight;
         float var271 = var270 * var458;
         this.targetScroll = var271;
         float var273 = this.targetScroll;
         float var636 = this.totalContentHeight;
         float var808 = this.winHeight - 40.0F;
         float var637 = var636 - var808;
         float var460 = Math.max(0.0F, var637);
         float var274 = MathHelper.clamp(var273, var460, 0.0F);
         this.targetScroll = var274;
      }

      double var276 = var2;
      double var640 = var3;
      double var917 = this.winX;
      double var1000 = this.winY;
      double var1032 = this.winWidth;
      double var1045 = this.winHeight;
      boolean var278 = CustomWindowsScreen.isHovered(var276, var640, var917, var1000, var1032, var1045);
      this.hoveredWindow = var278;
      MatrixStack var90 = var1.getMatrices();
      float var280 = this.winX;
      float var462 = this.winWidth;
      float var281 = var280 + var462;
      float var464 = this.winY;
      float var643 = this.winHeight;
      float var466 = var464 + var643 - 3.0F;
      float var646 = this.winX;
      float var810 = this.winWidth;
      float var648 = var646 + var810 + 7.0F;
      float var813 = this.winY;
      float var920 = this.winHeight;
      float var815 = var813 + var920 - 10.0F;
      int var923 = var17.getRGB();
      CustomWindowsScreen.drawLine(var90, var281, var466, var648, var815, var923);
      MatrixStack var92 = var1.getMatrices();
      float var283 = this.winX;
      float var468 = this.winWidth;
      float var285 = var283 + var468 + 5.0F;
      float var471 = this.winY;
      float var650 = this.winHeight;
      float var473 = var471 + var650 - 3.0F;
      float var653 = this.winX;
      float var817 = this.winWidth;
      float var655 = var653 + var817 + 7.0F;
      float var820 = this.winY;
      float var925 = this.winHeight;
      float var822 = var820 + var925 - 5.0F;
      int var928 = var17.getRGB();
      CustomWindowsScreen.drawLine(var92, var285, var473, var655, var822, var928);
      double var94 = var2;
      double var475 = var3;
      float var824 = this.winX;
      float var930 = this.winWidth;
      double var827 = var824 + var930 - 90.0F;
      double var973 = this.winY + 3.0F;
      boolean var1047 = CustomWindowsScreen.isHovered(var94, var475, var827, var973, 70.0, 10.0);
      MatrixStack var98 = var1.getMatrices();
      float var287 = this.winX;
      float var478 = this.winWidth;
      float var289 = var287 + var478 - 90.0F;
      float var482 = this.winY + 3.0F;
      float var657 = 70.0F;
      float var829 = 10.0F;
      Color var953;
      if (var1047) {
         var953 = new Color(-981236861, true);
      } else {
         var953 = new Color(-984131753, true);
      }

      CustomWindowsScreen.drawFilledRect(var98, var289, var482, var657, var829, var953);
      String var291 = this.searchText;
      float var484 = this.winX;
      float var659 = this.winWidth;
      float var486 = var484 + var659 - 86.0F;
      float var663 = this.winY + 5.0F;
      Color var831 = new Color(14013909);
      int var832 = var831.getRGB();
      Helper12.method195(var1, var291, var486, var663, var832);
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      int var219;
      if (this.allTab) {
         Color var103 = new Color(14013909);
         var219 = var103.getRGB();
      } else {
         var219 = Color.GRAY.getRGB();
      }

      int var24 = var219;
      int var107;
      if (this.allTab) {
         var107 = Color.GRAY.getRGB();
      } else {
         Color var207 = new Color(12434877);
         var107 = var207.getRGB();
      }

      int var25 = var107;
      Tessellator var108 = Tessellator.getInstance();
      DrawMode var292 = DrawMode.DEBUG_LINE_STRIP;
      VertexFormat var488 = VertexFormats.POSITION_COLOR;
      BufferBuilder var26 = var108.begin(var292, var488);
      BufferBuilder var110 = var26;
      float var295 = this.winX + 1.5F;
      float var492 = this.winY + 29.0F;
      VertexConsumer var111 = var110.vertex(var295, var492, 0.0F);
      int var297 = Color.DARK_GRAY.getRGB();
      VertexConsumer var112 = var111.color(var297);
      BufferBuilder var113 = var26;
      float var300 = this.winX + 8.0F;
      float var496 = this.winY + 29.0F;
      VertexConsumer var114 = var113.vertex(var300, var496, 0.0F);
      int var301 = var24;
      VertexConsumer var115 = var114.color(var301);
      BufferBuilder var116 = var26;
      float var304 = this.winX + 8.0F;
      float var500 = this.winY + 19.0F;
      VertexConsumer var117 = var116.vertex(var304, var500, 0.0F);
      int var305 = var24;
      VertexConsumer var118 = var117.color(var305);
      BufferBuilder var119 = var26;
      float var308 = this.winX + 48.0F;
      float var504 = this.winY + 19.0F;
      VertexConsumer var120 = var119.vertex(var308, var504, 0.0F);
      int var309 = var24;
      VertexConsumer var121 = var120.color(var309);
      BufferBuilder var122 = var26;
      float var312 = this.winX + 54.0F;
      float var508 = this.winY + 29.0F;
      VertexConsumer var123 = var122.vertex(var312, var508, 0.0F);
      int var313 = var24;
      VertexConsumer var124 = var123.color(var313);
      BufferBuilder var125 = var26;
      float var316 = this.winX + 52.0F;
      float var512 = this.winY + 25.0F;
      VertexConsumer var126 = var125.vertex(var316, var512, 0.0F);
      int var317 = var25;
      VertexConsumer var127 = var126.color(var317);
      BufferBuilder var128 = var26;
      float var320 = this.winX + 52.0F;
      float var516 = this.winY + 19.0F;
      VertexConsumer var129 = var128.vertex(var320, var516, 0.0F);
      int var321 = var25;
      VertexConsumer var130 = var129.color(var321);
      BufferBuilder var131 = var26;
      float var324 = this.winX + 92.0F;
      float var520 = this.winY + 19.0F;
      VertexConsumer var132 = var131.vertex(var324, var520, 0.0F);
      int var325 = var25;
      VertexConsumer var133 = var132.color(var325);
      BufferBuilder var134 = var26;
      float var328 = this.winX + 100.0F;
      float var524 = this.winY + 29.0F;
      VertexConsumer var135 = var134.vertex(var328, var524, 0.0F);
      int var330 = Color.GRAY.getRGB();
      VertexConsumer var136 = var135.color(var330);
      BufferBuilder var137 = var26;
      float var332 = this.winX;
      float var526 = this.winWidth;
      float var334 = var332 + var526 - 1.0F;
      float var530 = this.winY + 29.0F;
      VertexConsumer var138 = var137.vertex(var334, var530, 0.0F);
      int var336 = Color.DARK_GRAY.getRGB();
      VertexConsumer var139 = var138.color(var336);
      BufferRenderer.drawWithGlobalProgram(var26.end());
      float var534 = this.winX + 25.0F;
      float var688 = this.winY + 22.0F;
      int var834 = var24;
      Helper12.method195(var1, "All", var534, var688, var834);
      float var538 = this.winX + 58.0F;
      float var693 = this.winY + 22.0F;
      int var836 = var25;
      Helper12.method195(var1, "Selected", var538, var693, var836);
      if (!this.allTab && this.selectedEntries.isEmpty()) {
         float var541 = this.winX;
         float var696 = this.winWidth / 2.0F;
         float var542 = var541 + var696;
         float var700 = Helper12.method71("It's empty here yet") / 2.0F;
         float var543 = var542 - var700;
         float var702 = this.winY;
         float var841 = this.winHeight / 2.0F;
         float var703 = var702 + var841;
         Color var842 = new Color(12434877);
         int var843 = var842.getRGB();
         Helper12.method195(var1, "It's empty here yet", var543, var703, var843);
      }

      int var345 = (int)this.winX;
      int var547 = (int)(this.winY + 30.0F);
      float var706 = this.winX;
      float var845 = this.winWidth;
      int var708 = (int)(var706 + var845);
      float var847 = this.winY;
      float var935 = this.winHeight;
      int var850 = (int)(var847 + var935 - 1.0F);
      var1.enableScissor(var345, var547, var708, var850);
      ArrayList<IndexData2> var206;
      if (this.allTab) {
         var206 = this.allEntries;
      } else {
         var206 = this.selectedEntries;
      }

      ArrayList<IndexData2> var1048 = var206;

      for (IndexData2 var29 : var1048) {
         float var164 = var29.offset();
         float var347 = this.winY;
         float var166 = var164 + var347 + 25.0F;
         float var350 = this.currentScroll;
         float var167 = var166 + var350;
         float var352 = this.winY;
         float var549 = this.winHeight;
         float var353 = var352 + var549;
         if (!(var167 > var353)) {
            float var170 = var29.offset();
            float var355 = this.currentScroll;
            float var171 = var170 + var355;
            float var357 = this.winY;
            float var173 = var171 + var357 + 10.0F;
            float var360 = this.winY;
            if (!(var173 < var360)) {
               var1.getMatrices().push();
               MatrixStack var178 = var1.getMatrices();
               float var363 = this.winX + 6.0F;
               float var552 = var29.offset();
               float var710 = this.winY;
               float var554 = var552 + var710 + 32.0F;
               float var713 = this.currentScroll;
               float var555 = var554 + var713;
               var178.translate(var363, var555, 0.0F);
               ItemStack var364 = var29.item().getDefaultStack();
               var1.drawItem(var364, 0, 0);
               var1.getMatrices().pop();
               String var366 = var29.translationKey();
               Object[] var558 = new Object[0];
               String var367 = I18n.translate(var366, var558);
               float var561 = this.winX + 26.0F;
               float var718 = var29.offset();
               float var852 = this.winY;
               float var720 = var718 + var852 + 38.0F;
               float var855 = this.currentScroll;
               float var721 = var720 + var855;
               Color var856 = new Color(12434877);
               int var857 = var856.getRGB();
               Helper12.method195(var1, var367, var561, var721, var857);
               double var187 = var2;
               double var563 = var3;
               float var859 = this.winX;
               float var938 = this.winWidth;
               double var862 = var859 + var938 - 20.0F;
               float var979 = var29.offset();
               float var1005 = this.winY;
               float var981 = var979 + var1005 + 35.0F;
               float var1008 = this.currentScroll;
               double var983 = var981 + var1008;
               boolean var31 = CustomWindowsScreen.isHovered(var187, var563, var862, var983, 11.0, 11.0);
               MatrixStack var191 = var1.getMatrices();
               float var369 = this.winX;
               float var566 = this.winWidth;
               float var371 = var369 + var566 - 20.0F;
               float var569 = var29.offset();
               float var723 = this.winY;
               float var571 = var569 + var723 + 35.0F;
               float var726 = this.currentScroll;
               float var572 = var571 + var726;
               float var727 = 11.0F;
               float var864 = 11.0F;
               Color var954;
               if (var31) {
                  var954 = new Color(-981828998, true);
               } else {
                  var954 = new Color(-984131753, true);
               }

               CustomWindowsScreen.drawFilledRect(var191, var371, var572, var727, var864, var954);
               boolean var32 = this.selectedEntries.stream().anyMatch(var1x -> {
                  String var4x = var1x.translationKey();
                  String var6 = var29.translationKey();
                  return Objects.equals(var4x, var6);
               });
               if (this.allTab && !var32) {
                  TextRenderer var377 = this.textRenderer;
                  float var739 = this.winX;
                  float var880 = this.winWidth;
                  int var742 = (int)(var739 + var880 - 17.0F);
                  float var883 = var29.offset();
                  float var947 = this.winY;
                  float var885 = var883 + var947 + 37.0F;
                  float var950 = this.currentScroll;
                  int var887 = (int)(var885 + var950);
                  int var202 = var1.drawText(var377, "+", var742, var887, -1, true);
               } else {
                  TextRenderer var375 = this.textRenderer;
                  float var730 = this.winX;
                  float var867 = this.winWidth;
                  int var736 = (int)(var730 + var867 - 16.5);
                  float var869 = var29.offset();
                  float var944 = this.winY;
                  double var873 = var869 + var944 + 37.5;
                  double var989 = this.currentScroll;
                  int var877 = (int)(var873 + var989);
                  int var200 = var1.drawText(var375, "-", var736, var877, -1, true);
               }
            }
         }
      }

      float var381 = var1048.size() * 20.0F;
      this.totalContentHeight = var381;
      var1.disableScissor();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      float var203 = this.winX;
      float var244 = this.winWidth;
      double var206 = var203 + var244 - 4.0F;
      double var261 = this.winY + 3.0F;
      if (CustomWindowsScreen.isHovered(var1, var3, var206, var261, 10.0, 10.0)) {
         this.close();
         return true;
      }

      double var210 = this.winX;
      double var265 = this.winY;
      double var315 = this.winWidth - 92.0F;
      if (CustomWindowsScreen.isHovered(var1, var3, var210, var265, var315, 10.0)) {
         this.draggingWindow = true;
         double var179 = this.winX;
         float var107 = (int)(var1 - var179);
         this.dragOffsetX = var107;
         double var183 = this.winY;
         float var113 = (int)(var3 - var183);
         this.dragOffsetY = var113;
      } else {
         float var235 = this.winX;
         float var256 = this.winWidth;
         double var237 = var235 + var256;
         float var290 = this.winY;
         float var309 = this.winHeight;
         double var293 = var290 + var309 - 10.0F;
         if (CustomWindowsScreen.isHovered(var1, var3, var237, var293, 10.0, 10.0)) {
            double var189 = this.winWidth;
            float var141 = (int)(var1 - var189);
            this.dragOffsetX = var141;
            double var193 = this.winHeight;
            float var147 = (int)(var3 - var193);
            this.dragOffsetY = var147;
            this.resizingWindow = true;
         } else {
            float var240 = this.winX;
            float var258 = this.winWidth;
            double var242 = var240 + var258;
            double var298 = this.winY + 19.0F;
            double var344 = this.winHeight - 34.0F;
            if (CustomWindowsScreen.isHovered(var1, var3, var242, var298, 6.0, var344)) {
               double var197 = this.winWidth;
               float var154 = (int)(var1 - var197);
               this.dragOffsetX = var154;
               double var201 = this.winHeight;
               float var160 = (int)(var3 - var201);
               this.dragOffsetY = var160;
               this.draggingScrollbar = true;
            }
         }
      }

      double var215 = this.winX + 8.0F;
      double var270 = this.winY + 19.0F;
      if (CustomWindowsScreen.isHovered(var1, var3, var215, var270, 52.0, 19.0)) {
         this.allTab = true;
         this.resetScroll();
      }

      double var220 = this.winX + 54.0F;
      double var275 = this.winY + 19.0F;
      if (CustomWindowsScreen.isHovered(var1, var3, var220, var275, 70.0, 19.0)) {
         this.allTab = false;
         this.resetScroll();
      }

      float var223 = this.winX;
      float var249 = this.winWidth;
      double var226 = var223 + var249 - 90.0F;
      double var280 = this.winY + 3.0F;
      if (CustomWindowsScreen.isHovered(var1, var3, var226, var280, 70.0, 10.0)) {
         this.searching = true;
         this.searchText = "";
      }

      ArrayList<IndexData2> var101;
      if (this.allTab) {
         var101 = this.allEntries;
      } else {
         var101 = this.selectedEntries;
      }

      for (IndexData2 var23 : Lists.newArrayList(var101)) {
         float var62 = var23.offset();
         float var121 = this.winY;
         float var66 = (int)(var62 + var121 + 50.0F);
         float var124 = this.currentScroll;
         float var67 = var66 + var124;
         float var126 = this.winY;
         float var171 = this.winHeight;
         float var127 = var126 + var171;
         if (!(var67 > var127)) {
            float var229 = this.winX;
            float var253 = this.winWidth;
            double var232 = var229 + var253 - 20.0F;
            float var283 = var23.offset();
            float var304 = this.winY;
            float var285 = var283 + var304 + 35.0F;
            float var307 = this.currentScroll;
            double var287 = var285 + var307;
            if (CustomWindowsScreen.isHovered(var1, var3, var232, var287, 11.0, 11.0)) {
               boolean var24 = this.selectedEntries.stream().anyMatch(var1x -> {
                  String var4 = var1x.translationKey();
                  String var6 = var23.translationKey();
                  return Objects.equals(var4, var6);
               });
               if (this.allTab && !var24) {
                  ItemListConfig var83 = this.config;
                  Item var133 = var23.item();
                  if (!var83.contains(var133)) {
                     ItemListConfig var86 = this.config;
                     Item var135 = var23.item();
                     var86.add(var135);
                     this.rebuildSelectedEntries();
                  }
               } else {
                  ItemListConfig var80 = this.config;
                  Item var131 = var23.item();
                  var80.remove(var131);
                  this.rebuildSelectedEntries();
               }
            }
         }
      }

      return super.mouseClicked(var1, var3, var5);
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      this.draggingWindow = false;
      this.resizingWindow = false;
      this.draggingScrollbar = false;
      return super.mouseReleased(var1, var3, var5);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.hoveredWindow) {
         int var17 = (int)(var7 * 5.0);
         float var28 = this.targetScroll;
         float var37 = var17 * 2;
         float var29 = var28 + var37;
         this.targetScroll = var29;
         float var31 = this.targetScroll;
         float var41 = this.totalContentHeight;
         float var47 = this.winHeight - 40.0F;
         float var42 = var41 - var47;
         float var39 = Math.max(0.0F, var42);
         float var32 = MathHelper.clamp(var31, var39, 0.0F);
         this.targetScroll = var32;
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      CustomWindowsScreen2 var44;
      boolean var63;
      label48: {
         label53: {
            long var8 = MinecraftClient.getInstance().getWindow().getHandle();
            if (var1 != 70) {
               CustomWindowsScreen2 var64 = this;
               boolean var65 = var64.searching;
               if (var65) {
                  break label53;
               }
            } else {
               label52: {
                  label44: {
                     if (!InputUtil.isKeyPressed(var8, 341)) {
                        if (!InputUtil.isKeyPressed(var8, 345)) {
                           CustomWindowsScreen2 var20 = this;
                           boolean var21 = var20.searching;
                           if (var21) {
                              break label53;
                           }
                           break label52;
                        }

                        var44 = this;
                        CustomWindowsScreen2 var61 = this;
                        boolean var62 = var61.searching;
                        if (!var62) {
                           break label44;
                        }
                     } else {
                        var44 = this;
                        CustomWindowsScreen2 var66 = this;
                        boolean var67 = var66.searching;
                        if (!var67) {
                           break label44;
                        }
                     }

                     var63 = false;
                     break label48;
                  }

                  var63 = true;
                  break label48;
               }
            }

            if (var1 == 256) {
               this.close();
               return true;
            }

            return super.keyPressed(var1, var2, var3);
         }

         switch (var1) {
            case 32:
               String var58 = this.searchText + " ";
               this.searchText = var58;
               this.rebuildFilteredEntries();
               return true;
            case 256:
               this.searching = false;
               this.searchText = "Search";
               this.rebuildFilteredEntries();
               return true;
            case 259:
               String var48 = trimLastChar(this.searchText);
               this.searchText = var48;
               this.rebuildFilteredEntries();
               if (Objects.equals(this.searchText, "")) {
                  this.searching = false;
                  this.searchText = "Search";
               }

               return true;
            default:
               return true;
         }
      }

      var44.searching = var63;
      return true;
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      if (StringHelper.isValidChar(var1)) {
         if (this.searching) {
            String var15 = this.searchText + var1;
            this.searchText = var15;
            this.rebuildFilteredEntries();
            return true;
         } else {
            CustomWindowsScreen2 var18 = this;
            char var19 = var1;
            int var20 = var2;
            return var18.charTyped(var19, var20);
         }
      } else {
         CustomWindowsScreen2 var12 = this;
         char var16 = var1;
         int var17 = var2;
         return var12.charTyped(var16, var17);
      }
   }

   @Override
   public void close() {
      ClickGuiScreen.MOUSE_LEFT_HOLD = false;
      ClickGuiScreen.MOUSE_LEFT_CLICK = false;
      if (this.client != null) {
         MinecraftClient var7 = this.client;
         Screen var8 = this.parent;
         var7.setScreen(var8);
      }
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   private void rebuildSelectedEntries() {
      this.selectedEntries.clear();
      List var7 = (List)this.config.getValue();
      int var8 = 0;

      for (Item var10 : Registries.ITEM) {
         List var24 = var7;
         Item var2 = var10;
         if (var24.contains(var2)) {
            ArrayList var27 = this.selectedEntries;
            int var3 = var8;
            float var31 = var8 * 20;
            Item var32 = var10;
            String var33 = var10.getTranslationKey();
            IndexData2 var29 = new IndexData2(var3, var31, var32, var33);
            boolean var28 = var27.add(var29);
            var8++;
         }
      }
   }

   private void rebuildFilteredEntries() {
      this.allEntries.clear();
      this.resetScroll();
      int var8 = 0;

      for (Item var10 : Registries.ITEM) {
         if (!this.searchText.equals("Search") && !this.searchText.isEmpty()) {
            String var31 = var10.getTranslationKey();
            String var44 = this.searchText;
            if (var31.contains(var44)) {
               CustomWindowsScreen2 var57 = this;
               ArrayList var58 = var57.allEntries;
               int var61 = var8;
               int var54 = var8;
               byte var55 = 20;
               int var62 = var54 * var55;
               float var63 = var62;
               Item var64 = var10;
               Item var56 = var10;
               String var65 = var56.getTranslationKey();
               IndexData2 var60 = new IndexData2(var61, var63, var64, var65);
               boolean var59 = var58.add(var60);
               var8++;
               continue;
            }

            String var37 = var10.getName().getString().toLowerCase();
            String var47 = this.searchText.toLowerCase();
            if (!var37.contains(var47)) {
               continue;
            }
         }

         CustomWindowsScreen2 var39 = this;
         ArrayList var40 = var39.allEntries;
         int var49 = var8;
         int var5 = var8;
         byte var6 = 20;
         int var50 = var5 * var6;
         float var51 = var50;
         Item var52 = var10;
         Item var7 = var10;
         String var53 = var7.getTranslationKey();
         IndexData2 var48 = new IndexData2(var49, var51, var52, var53);
         boolean var41 = var40.add(var48);
         var8++;
      }
   }

   private void resetScroll() {
      this.currentScroll = 0.0F;
      this.targetScroll = 0.0F;
   }

   private static String trimLastChar(String var0) {
      if (var0 != null) {
         if (!var0.isEmpty()) {
            int var11 = var0.length() - 1;
            return var0.substring(0, var11);
         } else {
            return "";
         }
      } else {
         return "";
      }
   }

   private static float getFrameDelta() {
      int var2 = MinecraftClient.getInstance().getCurrentFps();
      float var6;
      if (var2 > 5) {
         float var8 = var2;
         var6 = 1.0F / var8;
      } else {
         var6 = 0.016F;
      }

      return var6;
   }

   private static float lerpScroll(float var0, float var1) {
      float var5 = MathHelper.clamp(getFrameDelta() * 12.0F, 0.0F, 1.0F);
      float var13 = var5;
      float var10 = (1.0F - var13) * var0;
      float var16 = var5 * var1;
      return var10 + var16;
   }
}
