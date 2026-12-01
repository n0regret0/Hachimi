package net.hachimi.client.impl.gui.screen;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.model.IndexData;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.util.Helper12;
import net.minecraft.block.Block;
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
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;

public class CustomWindowsScreen extends Screen {
   private final Screen parent;
   private final BlockListConfig config;
   private final ArrayList<IndexData> selectedEntries;
   private final ArrayList<IndexData> allEntries;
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

   public CustomWindowsScreen(Screen var1, BlockListConfig var2) {
      super(Text.of("CustomWindows"));
      ArrayList var41 = new ArrayList();
      this.selectedEntries = var41;
      ArrayList var42 = new ArrayList();
      this.allEntries = var42;
      this.winWidth = 200.0F;
      this.winHeight = 300.0F;
      this.allTab = true;
      this.searching = false;
      this.searchText = "Search";
      this.parent = var1;
      this.config = var2;
      MinecraftClient var11 = MinecraftClient.getInstance();
      float var56 = var11.getWindow().getScaledWidth() / 2.0F - 100.0F;
      this.winX = var56;
      float var62 = var11.getWindow().getScaledHeight() / 2.0F - 150.0F;
      this.winY = var62;
      this.rebuildSelectedEntries();
      int var12 = 0;

      for (Block var14 : Registries.BLOCK) {
         ArrayList var37 = this.allEntries;
         int var70 = var12;
         float var72 = var12 * 20;
         Block var73 = var14;
         Item var74 = var14.asItem();
         String var75 = var14.getTranslationKey();
         IndexData var63 = new IndexData(var70, var72, var73, var74, var75);
         boolean var38 = var37.add(var63);
         var12++;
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
         float var384 = var2;
         float var582 = this.dragOffsetX;
         float var385 = var384 - var582;
         this.winX = var385;
         float var387 = var3;
         float var584 = this.dragOffsetY;
         float var388 = var387 - var584;
         this.winY = var388;
      } else if (this.resizingWindow) {
         float var390 = var2;
         float var586 = this.dragOffsetX;
         float var391 = var390 - var586;
         float var221 = Math.max(130.0F, var391);
         this.winWidth = var221;
         float var393 = var3;
         float var588 = this.dragOffsetY;
         float var394 = var393 - var588;
         float var223 = Math.max(100.0F, var394);
         this.winHeight = var223;
      }

      float var225 = this.currentScroll;
      float var396 = this.targetScroll;
      float var226 = lerpScroll(var225, var396);
      this.currentScroll = var226;
      Color var45 = new Color(-983868581, true);
      Color var17 = var45;
      RenderSystem.enableBlend();
      MatrixStack var47 = var1.getMatrices();
      float var228 = this.winX;
      float var399 = this.winY;
      float var592 = this.winWidth + 10.0F;
      float var749 = this.winHeight;
      drawFilledRect(var47, var228, var399, var592, var749, -1072689136);
      MatrixStack var49 = var1.getMatrices();
      float var231 = this.winX + 0.5F;
      float var402 = this.winY;
      float var595 = this.winWidth + 9.0F;
      Color var888 = new Color(1593835520, true);
      drawFilledRect(var49, var231, var402, var595, 16.0F, var888);
      Color var217;
      if (Settings.getSettingsModule836() != null) {
         var217 = Settings.getSettingsModule836().getColor368();
      } else {
         var217 = new Color(181, 156, 255);
      }

      Color var18 = var217;
      int var405 = var18.getRed();
      int var598 = var18.getGreen();
      int var754 = var18.getBlue();
      Color var51 = new Color(var405, var598, var754, 0);
      Color var19 = var51;
      MatrixStack var53 = var1.getMatrices();
      float var234 = this.winX + 2.0F;
      float var409 = this.winY + 16.0F;
      float var602 = this.winX + 2.0F;
      float var758 = this.winWidth / 2.0F;
      float var604 = var602 + var758 - 2.0F;
      float var762 = this.winY + 16.5F;
      Color var892 = var19;
      Color var955 = var18;
      drawHorizontalGradient(var53, var234, var409, var604, var762, var892, var955);
      MatrixStack var55 = var1.getMatrices();
      float var237 = this.winX + 2.0F;
      float var413 = this.winWidth / 2.0F;
      float var239 = var237 + var413 - 2.0F;
      float var417 = this.winY + 16.0F;
      float var609 = this.winX + 2.0F;
      float var765 = this.winWidth;
      float var611 = var609 + var765 - 4.0F;
      float var769 = this.winY + 16.5F;
      Color var894 = var18;
      Color var956 = var19;
      drawHorizontalGradient(var55, var239, var417, var611, var769, var894, var956);
      float var421 = this.winX + 4.0F;
      float var616 = this.winY + 5.5F;
      Helper12.method195(var1, "Items", var421, var616, -1);
      double var58 = var2;
      double var423 = var3;
      float var773 = this.winX;
      float var896 = this.winWidth;
      double var776 = var773 + var896 - 4.0F;
      double var960 = this.winY + 3.0F;
      boolean var20 = isHovered(var58, var423, var776, var960, 10.0, 10.0);
      MatrixStack var62 = var1.getMatrices();
      float var243 = this.winX;
      float var426 = this.winWidth;
      float var245 = var243 + var426 - 4.0F;
      float var430 = this.winY + 3.0F;
      float var618 = 10.0F;
      float var778 = 10.0F;
      Color var954;
      if (var20) {
         var954 = new Color(-982026377, true);
      } else {
         var954 = new Color(-984131753, true);
      }

      Color var962 = var17;
      drawBorderedRect(var62, var245, var430, var618, var778, var954, var962);
      float var66;
      if (this.totalContentHeight > 0.0F) {
         float var215 = this.winHeight - 35.0F;
         float var382 = this.totalContentHeight;
         var66 = var215 / var382;
      } else {
         var66 = 1.0F;
      }

      float var21 = var66;
      double var68 = var2;
      double var432 = var3;
      float var780 = this.winX;
      float var900 = this.winWidth;
      double var782 = var780 + var900;
      double var966 = this.winY + 19.0F;
      double var1037 = this.winHeight - 34.0F;
      boolean var22 = isHovered(var68, var432, var782, var966, 6.0, var1037);
      MatrixStack var72 = var1.getMatrices();
      float var248 = this.winX;
      float var435 = this.winWidth;
      float var249 = var248 + var435;
      float var438 = this.winY + 19.0F;
      float var620 = 6.0F;
      float var786 = this.winHeight - 34.0F;
      Color var903;
      if (var22) {
         var903 = new Color(1595085587, true);
      } else {
         var903 = new Color(1593835520, true);
      }

      Color var968 = var17;
      drawBorderedRect(var72, var249, var438, var620, var786, var903, var968);
      MatrixStack var74 = var1.getMatrices();
      float var251 = this.winX;
      float var440 = this.winWidth;
      float var252 = var251 + var440;
      float var443 = this.winY + 19.0F;
      float var623 = this.targetScroll;
      float var787 = var21;
      float var624 = var623 * var787;
      float var444 = var443 - var624;
      float var627 = this.winY + 19.0F;
      float var445 = Math.max(var444, var627);
      float var791 = this.winHeight - 34.0F;
      float var905 = var21;
      float var792 = var791 * var905;
      float var908 = this.winHeight - 34.0F;
      float var793 = Math.min(var792, var908);
      Color var909 = new Color(-1590611663, true);
      drawFilledRect(var74, var252, var445, 6.0F, var793, var909);
      MatrixStack var76 = var1.getMatrices();
      float var254 = this.winX;
      float var447 = this.winWidth;
      float var256 = var254 + var447 - 2.0F;
      float var451 = this.winY + 5.0F;
      float var631 = this.winX;
      float var795 = this.winWidth;
      float var633 = var631 + var795 + 4.0F;
      float var799 = this.winY + 11.0F;
      drawLine(var76, var256, var451, var633, var799, -1);
      MatrixStack var78 = var1.getMatrices();
      float var258 = this.winX;
      float var453 = this.winWidth;
      float var260 = var258 + var453 - 2.0F;
      float var457 = this.winY + 11.0F;
      float var636 = this.winX;
      float var801 = this.winWidth;
      float var638 = var636 + var801 + 4.0F;
      float var805 = this.winY + 5.0F;
      drawLine(var78, var260, var457, var638, var805, -1);
      RenderSystem.disableBlend();
      if (this.draggingScrollbar && this.totalContentHeight > 0.0F) {
         float var85 = var3;
         float var263 = this.winY;
         float var87 = var85 - var263 - 19.0F;
         float var267 = this.winHeight - 34.0F;
         float var268 = var87 / var267;
         float var460 = this.totalContentHeight;
         float var269 = var268 * var460;
         this.targetScroll = var269;
         float var271 = this.targetScroll;
         float var640 = this.totalContentHeight;
         float var808 = this.winHeight - 40.0F;
         float var641 = var640 - var808;
         float var462 = Math.max(0.0F, var641);
         float var272 = MathHelper.clamp(var271, var462, 0.0F);
         this.targetScroll = var272;
      }

      double var274 = var2;
      double var644 = var3;
      double var917 = this.winX;
      double var1000 = this.winY;
      double var1032 = this.winWidth;
      double var1045 = this.winHeight;
      boolean var276 = isHovered(var274, var644, var917, var1000, var1032, var1045);
      this.hoveredWindow = var276;
      MatrixStack var93 = var1.getMatrices();
      float var278 = this.winX;
      float var464 = this.winWidth;
      float var279 = var278 + var464;
      float var466 = this.winY;
      float var647 = this.winHeight;
      float var468 = var466 + var647 - 3.0F;
      float var650 = this.winX;
      float var810 = this.winWidth;
      float var652 = var650 + var810 + 7.0F;
      float var813 = this.winY;
      float var920 = this.winHeight;
      float var815 = var813 + var920 - 10.0F;
      int var923 = var17.getRGB();
      drawLine(var93, var279, var468, var652, var815, var923);
      MatrixStack var95 = var1.getMatrices();
      float var281 = this.winX;
      float var470 = this.winWidth;
      float var283 = var281 + var470 + 5.0F;
      float var473 = this.winY;
      float var654 = this.winHeight;
      float var475 = var473 + var654 - 3.0F;
      float var657 = this.winX;
      float var817 = this.winWidth;
      float var659 = var657 + var817 + 7.0F;
      float var820 = this.winY;
      float var925 = this.winHeight;
      float var822 = var820 + var925 - 5.0F;
      int var928 = var17.getRGB();
      drawLine(var95, var283, var475, var659, var822, var928);
      double var97 = var2;
      double var477 = var3;
      float var824 = this.winX;
      float var930 = this.winWidth;
      double var827 = var824 + var930 - 90.0F;
      double var973 = this.winY + 3.0F;
      boolean var1047 = isHovered(var97, var477, var827, var973, 70.0, 10.0);
      MatrixStack var101 = var1.getMatrices();
      float var285 = this.winX;
      float var480 = this.winWidth;
      float var287 = var285 + var480 - 90.0F;
      float var484 = this.winY + 3.0F;
      float var661 = 70.0F;
      float var829 = 10.0F;
      Color var953;
      if (var1047) {
         var953 = new Color(-981236861, true);
      } else {
         var953 = new Color(-984131753, true);
      }

      drawFilledRect(var101, var287, var484, var661, var829, var953);
      String var289 = this.searchText;
      float var486 = this.winX;
      float var663 = this.winWidth;
      float var488 = var486 + var663 - 86.0F;
      float var667 = this.winY + 5.0F;
      Color var831 = new Color(14013909);
      int var832 = var831.getRGB();
      Helper12.method195(var1, var289, var488, var667, var832);
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      int var212;
      if (this.allTab) {
         Color var211 = new Color(14013909);
         var212 = var211.getRGB();
      } else {
         var212 = Color.GRAY.getRGB();
      }

      int var24 = var212;
      int var210;
      if (this.allTab) {
         var210 = Color.GRAY.getRGB();
      } else {
         Color var109 = new Color(12434877);
         var210 = var109.getRGB();
      }

      int var25 = var210;
      Tessellator var110 = Tessellator.getInstance();
      DrawMode var290 = DrawMode.DEBUG_LINE_STRIP;
      VertexFormat var490 = VertexFormats.POSITION_COLOR;
      BufferBuilder var26 = var110.begin(var290, var490);
      BufferBuilder var112 = var26;
      float var293 = this.winX + 1.5F;
      float var494 = this.winY + 29.0F;
      VertexConsumer var113 = var112.vertex(var293, var494, 0.0F);
      int var295 = Color.DARK_GRAY.getRGB();
      VertexConsumer var114 = var113.color(var295);
      BufferBuilder var115 = var26;
      float var298 = this.winX + 8.0F;
      float var498 = this.winY + 29.0F;
      VertexConsumer var116 = var115.vertex(var298, var498, 0.0F);
      int var299 = var24;
      VertexConsumer var117 = var116.color(var299);
      BufferBuilder var118 = var26;
      float var302 = this.winX + 8.0F;
      float var502 = this.winY + 19.0F;
      VertexConsumer var119 = var118.vertex(var302, var502, 0.0F);
      int var303 = var24;
      VertexConsumer var120 = var119.color(var303);
      BufferBuilder var121 = var26;
      float var306 = this.winX + 48.0F;
      float var506 = this.winY + 19.0F;
      VertexConsumer var122 = var121.vertex(var306, var506, 0.0F);
      int var307 = var24;
      VertexConsumer var123 = var122.color(var307);
      BufferBuilder var124 = var26;
      float var310 = this.winX + 54.0F;
      float var510 = this.winY + 29.0F;
      VertexConsumer var125 = var124.vertex(var310, var510, 0.0F);
      int var311 = var24;
      VertexConsumer var126 = var125.color(var311);
      BufferBuilder var127 = var26;
      float var314 = this.winX + 52.0F;
      float var514 = this.winY + 25.0F;
      VertexConsumer var128 = var127.vertex(var314, var514, 0.0F);
      int var315 = var25;
      VertexConsumer var129 = var128.color(var315);
      BufferBuilder var130 = var26;
      float var318 = this.winX + 52.0F;
      float var518 = this.winY + 19.0F;
      VertexConsumer var131 = var130.vertex(var318, var518, 0.0F);
      int var319 = var25;
      VertexConsumer var132 = var131.color(var319);
      BufferBuilder var133 = var26;
      float var322 = this.winX + 92.0F;
      float var522 = this.winY + 19.0F;
      VertexConsumer var134 = var133.vertex(var322, var522, 0.0F);
      int var323 = var25;
      VertexConsumer var135 = var134.color(var323);
      BufferBuilder var136 = var26;
      float var326 = this.winX + 100.0F;
      float var526 = this.winY + 29.0F;
      VertexConsumer var137 = var136.vertex(var326, var526, 0.0F);
      int var328 = Color.GRAY.getRGB();
      VertexConsumer var138 = var137.color(var328);
      BufferBuilder var139 = var26;
      float var330 = this.winX;
      float var528 = this.winWidth;
      float var332 = var330 + var528 - 1.0F;
      float var532 = this.winY + 29.0F;
      VertexConsumer var140 = var139.vertex(var332, var532, 0.0F);
      int var334 = Color.DARK_GRAY.getRGB();
      VertexConsumer var141 = var140.color(var334);
      BufferRenderer.drawWithGlobalProgram(var26.end());
      float var536 = this.winX + 25.0F;
      float var692 = this.winY + 22.0F;
      int var834 = var24;
      Helper12.method195(var1, "All", var536, var692, var834);
      float var540 = this.winX + 58.0F;
      float var697 = this.winY + 22.0F;
      int var836 = var25;
      Helper12.method195(var1, "Selected", var540, var697, var836);
      if (!this.allTab && this.selectedEntries.isEmpty()) {
         float var543 = this.winX;
         float var700 = this.winWidth / 2.0F;
         float var544 = var543 + var700;
         float var704 = Helper12.method71("It's empty here yet") / 2.0F;
         float var545 = var544 - var704;
         float var706 = this.winY;
         float var841 = this.winHeight / 2.0F;
         float var707 = var706 + var841;
         Color var842 = new Color(12434877);
         int var843 = var842.getRGB();
         Helper12.method195(var1, "It's empty here yet", var545, var707, var843);
      }

      int var343 = (int)this.winX;
      int var549 = (int)(this.winY + 30.0F);
      float var710 = this.winX;
      float var845 = this.winWidth;
      int var712 = (int)(var710 + var845);
      float var847 = this.winY;
      float var935 = this.winHeight;
      int var850 = (int)(var847 + var935 - 1.0F);
      var1.enableScissor(var343, var549, var712, var850);
      ArrayList<IndexData> var208;
      if (this.allTab) {
         var208 = this.allEntries;
      } else {
         var208 = this.selectedEntries;
      }

      ArrayList<IndexData> var1048 = var208;

      for (IndexData var29 : var1048) {
         float var168 = var29.offset();
         float var349 = this.winY;
         float var170 = var168 + var349 + 25.0F;
         float var352 = this.currentScroll;
         float var171 = var170 + var352;
         float var354 = this.winY;
         float var552 = this.winHeight;
         float var355 = var354 + var552;
         if (!(var171 > var355)) {
            float var174 = var29.offset();
            float var357 = this.currentScroll;
            float var175 = var174 + var357;
            float var359 = this.winY;
            float var177 = var175 + var359 + 10.0F;
            float var362 = this.winY;
            if (!(var177 < var362)) {
               var1.getMatrices().push();
               MatrixStack var182 = var1.getMatrices();
               float var365 = this.winX + 6.0F;
               float var555 = var29.offset();
               float var714 = this.winY;
               float var557 = var555 + var714 + 32.0F;
               float var717 = this.currentScroll;
               float var558 = var557 + var717;
               var182.translate(var365, var558, 0.0F);
               ItemStack var366 = var29.item().getDefaultStack();
               var1.drawItem(var366, 0, 0);
               var1.getMatrices().pop();
               String var368 = var29.translationKey();
               Object[] var561 = new Object[0];
               String var369 = I18n.translate(var368, var561);
               float var564 = this.winX + 26.0F;
               float var722 = var29.offset();
               float var852 = this.winY;
               float var724 = var722 + var852 + 38.0F;
               float var855 = this.currentScroll;
               float var725 = var724 + var855;
               Color var856 = new Color(12434877);
               int var857 = var856.getRGB();
               Helper12.method195(var1, var369, var564, var725, var857);
               double var191 = var2;
               double var566 = var3;
               float var859 = this.winX;
               float var938 = this.winWidth;
               double var862 = var859 + var938 - 20.0F;
               float var979 = var29.offset();
               float var1005 = this.winY;
               float var981 = var979 + var1005 + 35.0F;
               float var1008 = this.currentScroll;
               double var983 = var981 + var1008;
               boolean var31 = isHovered(var191, var566, var862, var983, 11.0, 11.0);
               MatrixStack var195 = var1.getMatrices();
               float var371 = this.winX;
               float var569 = this.winWidth;
               float var373 = var371 + var569 - 20.0F;
               float var572 = var29.offset();
               float var727 = this.winY;
               float var574 = var572 + var727 + 35.0F;
               float var730 = this.currentScroll;
               float var575 = var574 + var730;
               float var731 = 11.0F;
               float var864 = 11.0F;
               Color var952;
               if (var31) {
                  var952 = new Color(-981828998, true);
               } else {
                  var952 = new Color(-984131753, true);
               }

               drawFilledRect(var195, var373, var575, var731, var864, var952);
               boolean var32 = this.selectedEntries.stream().anyMatch(var1x -> {
                  String var4x = var1x.translationKey();
                  String var6 = var29.translationKey();
                  return Objects.equals(var4x, var6);
               });
               if (this.allTab && !var32) {
                  TextRenderer var377 = this.textRenderer;
                  float var734 = this.winX;
                  float var867 = this.winWidth;
                  int var737 = (int)(var734 + var867 - 17.0F);
                  float var870 = var29.offset();
                  float var942 = this.winY;
                  float var872 = var870 + var942 + 37.0F;
                  float var945 = this.currentScroll;
                  int var874 = (int)(var872 + var945);
                  int var204 = var1.drawText(var377, "+", var737, var874, -1, true);
               } else {
                  TextRenderer var379 = this.textRenderer;
                  float var740 = this.winX;
                  float var877 = this.winWidth;
                  int var746 = (int)(var740 + var877 - 16.5);
                  float var879 = var29.offset();
                  float var950 = this.winY;
                  double var883 = var879 + var950 + 37.5;
                  double var990 = this.currentScroll;
                  int var887 = (int)(var883 + var990);
                  int var206 = var1.drawText(var379, "-", var746, var887, -1, true);
               }
            }
         }
      }

      float var347 = var1048.size() * 20.0F;
      this.totalContentHeight = var347;
      var1.disableScissor();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      float var215 = this.winX;
      float var256 = this.winWidth;
      double var218 = var215 + var256 - 4.0F;
      double var273 = this.winY + 3.0F;
      if (isHovered(var1, var3, var218, var273, 10.0, 10.0)) {
         this.close();
         return true;
      }

      double var222 = this.winX;
      double var277 = this.winY;
      double var327 = this.winWidth - 92.0F;
      if (isHovered(var1, var3, var222, var277, var327, 10.0)) {
         this.draggingWindow = true;
         double var209 = this.winX;
         float var167 = (int)(var1 - var209);
         this.dragOffsetX = var167;
         double var213 = this.winY;
         float var173 = (int)(var3 - var213);
         this.dragOffsetY = var173;
      } else {
         float var225 = this.winX;
         float var259 = this.winWidth;
         double var227 = var225 + var259;
         float var280 = this.winY;
         float var313 = this.winHeight;
         double var283 = var280 + var313 - 10.0F;
         if (isHovered(var1, var3, var227, var283, 10.0, 10.0)) {
            double var191 = this.winWidth;
            float var121 = (int)(var1 - var191);
            this.dragOffsetX = var121;
            double var195 = this.winHeight;
            float var127 = (int)(var3 - var195);
            this.dragOffsetY = var127;
            this.resizingWindow = true;
         } else {
            float var252 = this.winX;
            float var270 = this.winWidth;
            double var254 = var252 + var270;
            double var310 = this.winY + 19.0F;
            double var356 = this.winHeight - 34.0F;
            if (isHovered(var1, var3, var254, var310, 6.0, var356)) {
               double var201 = this.winWidth;
               float var153 = (int)(var1 - var201);
               this.dragOffsetX = var153;
               double var205 = this.winHeight;
               float var159 = (int)(var3 - var205);
               this.dragOffsetY = var159;
               this.draggingScrollbar = true;
            }
         }
      }

      double var232 = this.winX + 8.0F;
      double var288 = this.winY + 19.0F;
      if (isHovered(var1, var3, var232, var288, 52.0, 19.0)) {
         this.allTab = true;
         this.resetScroll();
      }

      double var237 = this.winX + 54.0F;
      double var293 = this.winY + 19.0F;
      if (isHovered(var1, var3, var237, var293, 70.0, 19.0)) {
         this.allTab = false;
         this.resetScroll();
      }

      float var240 = this.winX;
      float var263 = this.winWidth;
      double var243 = var240 + var263 - 90.0F;
      double var298 = this.winY + 3.0F;
      if (isHovered(var1, var3, var243, var298, 70.0, 10.0)) {
         this.searching = true;
         this.searchText = "";
      }

      ArrayList<IndexData> var106;
      if (this.allTab) {
         var106 = this.allEntries;
      } else {
         var106 = this.selectedEntries;
      }

      for (IndexData var24 : Lists.newArrayList(var106)) {
         float var65 = var24.offset();
         float var134 = this.winY;
         float var69 = (int)(var65 + var134 + 50.0F);
         float var137 = this.currentScroll;
         float var70 = var69 + var137;
         float var139 = this.winY;
         float var185 = this.winHeight;
         float var140 = var139 + var185;
         if (!(var70 > var140)) {
            float var246 = this.winX;
            float var266 = this.winWidth;
            double var249 = var246 + var266 - 20.0F;
            float var301 = var24.offset();
            float var319 = this.winY;
            float var303 = var301 + var319 + 35.0F;
            float var322 = this.currentScroll;
            double var305 = var303 + var322;
            if (isHovered(var1, var3, var249, var305, 11.0, 11.0)) {
               boolean var25 = this.selectedEntries.stream().anyMatch(var1x -> {
                  String var4 = var1x.translationKey();
                  String var6 = var24.translationKey();
                  return Objects.equals(var4, var6);
               });
               Block var85;
               if (var24.block() != null) {
                  var85 = var24.block();
               } else {
                  Item var28 = var24.item();
                  if (var28 instanceof BlockItem) {
                     var85 = ((BlockItem)var28).getBlock();
                  } else {
                     var85 = null;
                  }
               }

               Block var26 = var85;
               if (var26 != null) {
                  if (this.allTab) {
                     if (!var25) {
                        BlockListConfig var91 = this.config;
                        Block var143 = var26;
                        if (!var91.contains(var143)) {
                           BlockListConfig var94 = this.config;
                           Block var144 = var26;
                           var94.add(var144);
                           this.rebuildSelectedEntries();
                        }
                     } else {
                        CustomWindowsScreen var96 = this;
                        BlockListConfig var97 = var96.config;
                        Block var145 = var26;
                        var97.remove(var145);
                        CustomWindowsScreen var98 = this;
                        var98.rebuildSelectedEntries();
                     }
                  } else {
                     CustomWindowsScreen var358 = this;
                     BlockListConfig var359 = var358.config;
                     Block var361 = var26;
                     var359.remove(var361);
                     CustomWindowsScreen var360 = this;
                     var360.rebuildSelectedEntries();
                  }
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
      CustomWindowsScreen var44;
      boolean var63;
      label48: {
         label53: {
            long var8 = MinecraftClient.getInstance().getWindow().getHandle();
            if (var1 != 70) {
               CustomWindowsScreen var64 = this;
               boolean var65 = var64.searching;
               if (var65) {
                  break label53;
               }
            } else {
               label52: {
                  label44: {
                     if (!InputUtil.isKeyPressed(var8, 341)) {
                        if (!InputUtil.isKeyPressed(var8, 345)) {
                           CustomWindowsScreen var20 = this;
                           boolean var21 = var20.searching;
                           if (var21) {
                              break label53;
                           }
                           break label52;
                        }

                        var44 = this;
                        CustomWindowsScreen var61 = this;
                        boolean var62 = var61.searching;
                        if (!var62) {
                           break label44;
                        }
                     } else {
                        var44 = this;
                        CustomWindowsScreen var66 = this;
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
               String var50 = this.searchText + " ";
               this.searchText = var50;
               this.rebuildFilteredEntries();
               return true;
            case 256:
               this.searching = false;
               this.searchText = "Search";
               this.rebuildFilteredEntries();
               return true;
            case 259:
               String var53 = trimLastChar(this.searchText);
               this.searchText = var53;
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
            CustomWindowsScreen var18 = this;
            char var19 = var1;
            int var20 = var2;
            return var18.charTyped(var19, var20);
         }
      } else {
         CustomWindowsScreen var12 = this;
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
      List var8 = (List)this.config.getValue();
      int var9 = 0;

      for (Block var11 : Registries.BLOCK) {
         List var25 = var8;
         Block var2 = var11;
         if (var25.contains(var2)) {
            ArrayList var28 = this.selectedEntries;
            int var3 = var9;
            float var32 = var9 * 20;
            Block var33 = var11;
            Item var34 = var11.asItem();
            String var35 = var11.getTranslationKey();
            IndexData var30 = new IndexData(var3, var32, var33, var34, var35);
            boolean var29 = var28.add(var30);
            var9++;
         }
      }
   }

   private void rebuildFilteredEntries() {
      this.allEntries.clear();
      this.resetScroll();
      int var9 = 0;

      for (Block var11 : Registries.BLOCK) {
         if (!this.searchText.equals("Search")) {
            if (!this.searchText.isEmpty()) {
               String var32 = var11.getTranslationKey();
               String var45 = this.searchText;
               if (!var32.contains(var45)) {
                  String var38 = var11.getName().getString().toLowerCase();
                  String var48 = this.searchText.toLowerCase();
                  if (!var38.contains(var48)) {
                     continue;
                  }
               }
            }

            CustomWindowsScreen var40 = this;
            ArrayList var41 = var40.allEntries;
            int var50 = var9;
            int var5 = var9;
            byte var6 = 20;
            int var51 = var5 * var6;
            float var52 = var51;
            Block var53 = var11;
            Block var7 = var11;
            Item var54 = var7.asItem();
            Block var8 = var11;
            String var55 = var8.getTranslationKey();
            IndexData var49 = new IndexData(var50, var52, var53, var54, var55);
            boolean var42 = var41.add(var49);
            var9++;
         } else {
            CustomWindowsScreen var60 = this;
            ArrayList var61 = var60.allEntries;
            int var64 = var9;
            int var56 = var9;
            byte var57 = 20;
            int var65 = var56 * var57;
            float var66 = var65;
            Block var67 = var11;
            Block var58 = var11;
            Item var68 = var58.asItem();
            Block var59 = var11;
            String var69 = var59.getTranslationKey();
            IndexData var63 = new IndexData(var64, var66, var67, var68, var69);
            boolean var62 = var61.add(var63);
            var9++;
         }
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

   public static boolean isHovered(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (var0 >= var4) {
         if (!(var0 - var8 <= var4)) {
            return false;
         }

         if (var2 >= var6 && var2 - var10 <= var6) {
            return true;
         }
      }

      return false;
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

   public static void drawLine(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      Matrix4f var11 = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var16 = Tessellator.getInstance();
      DrawMode var7 = DrawMode.DEBUG_LINES;
      VertexFormat var8 = VertexFormats.POSITION_COLOR;
      BufferBuilder var12 = var16.begin(var7, var8);
      BufferBuilder var18 = var12;
      Matrix4f var26 = var11;
      VertexConsumer var20 = var18.vertex(var26, var1, var2, 0.0F).color(var5);
      BufferBuilder var21 = var12;
      Matrix4f var28 = var11;
      VertexConsumer var23 = var21.vertex(var28, var3, var4, 0.0F).color(var5);
      BufferRenderer.drawWithGlobalProgram(var12.end());
      RenderSystem.disableBlend();
   }

   public static void drawFilledRect(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      Matrix4f var11 = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      Tessellator var16 = Tessellator.getInstance();
      DrawMode var7 = DrawMode.QUADS;
      VertexFormat var8 = VertexFormats.POSITION_COLOR;
      BufferBuilder var12 = var16.begin(var7, var8);
      BufferBuilder var18 = var12;
      Matrix4f var32 = var11;
      float var46 = var2 + var4;
      VertexConsumer var20 = var18.vertex(var32, var1, var46, 0.0F).color(var5);
      BufferBuilder var21 = var12;
      Matrix4f var34 = var11;
      float var42 = var1 + var3;
      float var49 = var2 + var4;
      VertexConsumer var23 = var21.vertex(var34, var42, var49, 0.0F).color(var5);
      BufferBuilder var24 = var12;
      Matrix4f var36 = var11;
      float var44 = var1 + var3;
      VertexConsumer var26 = var24.vertex(var36, var44, var2, 0.0F).color(var5);
      BufferBuilder var27 = var12;
      Matrix4f var38 = var11;
      VertexConsumer var29 = var27.vertex(var38, var1, var2, 0.0F).color(var5);
      BufferRenderer.drawWithGlobalProgram(var12.end());
      RenderSystem.disableBlend();
   }

   public static void drawFilledRect(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5) {
      int var12 = var5.getRGB();
      drawFilledRect(var0, var1, var2, var3, var4, var12);
   }

   public static void drawBorderedRect(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Matrix4f var12 = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      int var13 = var5.getRGB();
      Tessellator var22 = Tessellator.getInstance();
      DrawMode var8 = DrawMode.QUADS;
      VertexFormat var9 = VertexFormats.POSITION_COLOR;
      BufferBuilder var14 = var22.begin(var8, var9);
      BufferBuilder var24 = var14;
      Matrix4f var59 = var12;
      float var92 = var2 + var4;
      VertexConsumer var25 = var24.vertex(var59, var1, var92, 0.0F);
      int var60 = var13;
      VertexConsumer var26 = var25.color(var60);
      BufferBuilder var27 = var14;
      Matrix4f var61 = var12;
      float var80 = var1 + var3;
      float var95 = var2 + var4;
      VertexConsumer var28 = var27.vertex(var61, var80, var95, 0.0F);
      int var62 = var13;
      VertexConsumer var29 = var28.color(var62);
      BufferBuilder var30 = var14;
      Matrix4f var63 = var12;
      float var82 = var1 + var3;
      VertexConsumer var31 = var30.vertex(var63, var82, var2, 0.0F);
      int var64 = var13;
      VertexConsumer var32 = var31.color(var64);
      BufferBuilder var33 = var14;
      Matrix4f var65 = var12;
      VertexConsumer var34 = var33.vertex(var65, var1, var2, 0.0F);
      int var66 = var13;
      VertexConsumer var35 = var34.color(var66);
      BufferRenderer.drawWithGlobalProgram(var14.end());
      int var15 = var6.getRGB();
      Tessellator var40 = Tessellator.getInstance();
      DrawMode var67 = DrawMode.DEBUG_LINE_STRIP;
      VertexFormat var84 = VertexFormats.POSITION_COLOR;
      BufferBuilder var16 = var40.begin(var67, var84);
      BufferBuilder var42 = var16;
      Matrix4f var68 = var12;
      float var100 = var2 + var4;
      VertexConsumer var43 = var42.vertex(var68, var1, var100, 0.0F);
      int var69 = var15;
      VertexConsumer var44 = var43.color(var69);
      BufferBuilder var45 = var16;
      Matrix4f var70 = var12;
      float var87 = var1 + var3;
      float var103 = var2 + var4;
      VertexConsumer var46 = var45.vertex(var70, var87, var103, 0.0F);
      int var71 = var15;
      VertexConsumer var47 = var46.color(var71);
      BufferBuilder var48 = var16;
      Matrix4f var72 = var12;
      float var89 = var1 + var3;
      VertexConsumer var49 = var48.vertex(var72, var89, var2, 0.0F);
      int var73 = var15;
      VertexConsumer var50 = var49.color(var73);
      BufferBuilder var51 = var16;
      Matrix4f var74 = var12;
      VertexConsumer var52 = var51.vertex(var74, var1, var2, 0.0F);
      int var75 = var15;
      VertexConsumer var53 = var52.color(var75);
      BufferBuilder var54 = var16;
      Matrix4f var76 = var12;
      float var108 = var2 + var4;
      VertexConsumer var55 = var54.vertex(var76, var1, var108, 0.0F);
      int var77 = var15;
      VertexConsumer var56 = var55.color(var77);
      BufferRenderer.drawWithGlobalProgram(var16.end());
      RenderSystem.disableBlend();
   }

   public static void drawHorizontalGradient(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Matrix4f var12 = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      int var13 = var5.getRGB();
      int var14 = var6.getRGB();
      Tessellator var23 = Tessellator.getInstance();
      DrawMode var8 = DrawMode.QUADS;
      VertexFormat var9 = VertexFormats.POSITION_COLOR;
      BufferBuilder var15 = var23.begin(var8, var9);
      BufferBuilder var25 = var15;
      Matrix4f var39 = var12;
      VertexConsumer var26 = var25.vertex(var39, var1, var2, 0.0F);
      int var40 = var13;
      VertexConsumer var27 = var26.color(var40);
      BufferBuilder var28 = var15;
      Matrix4f var41 = var12;
      VertexConsumer var29 = var28.vertex(var41, var1, var4, 0.0F);
      int var42 = var13;
      VertexConsumer var30 = var29.color(var42);
      BufferBuilder var31 = var15;
      Matrix4f var43 = var12;
      VertexConsumer var32 = var31.vertex(var43, var3, var4, 0.0F);
      int var44 = var14;
      VertexConsumer var33 = var32.color(var44);
      BufferBuilder var34 = var15;
      Matrix4f var45 = var12;
      VertexConsumer var35 = var34.vertex(var45, var3, var2, 0.0F);
      int var46 = var14;
      VertexConsumer var36 = var35.color(var46);
      BufferRenderer.drawWithGlobalProgram(var15.end());
      RenderSystem.disableBlend();
   }
}
