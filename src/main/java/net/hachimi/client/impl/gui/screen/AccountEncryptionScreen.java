package net.hachimi.client.impl.gui.screen;

import java.util.Objects;
import net.hachimi.client.init.Managers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class AccountEncryptionScreen extends Screen {
   private static final String STRING = "!@#$%^&*()_+-={}[]\\|'\";:/?.>,<`";
   private static final String[] ARRAY;
   private final Screen screen;
   private TextFieldWidget textFieldWidget;

   public AccountEncryptionScreen(Screen var1) {
      super(Text.of("Account Encryption"));
      this.screen = var1;
   }

   @Override
   protected void init() {
      this.clearChildren();
      TextRenderer var68 = this.client.textRenderer;
      MutableText var6 = Text.empty();
      TextFieldWidget var2 = new TextFieldWidget(var68, 145, 20, var6);
      this.textFieldWidget = var2;
      TextFieldWidget var9 = this.textFieldWidget;
      Text var20 = Text.of("Enter Password...");
      var9.setPlaceholder(var20);
      TextFieldWidget var11 = this.textFieldWidget;
      int var23 = this.width / 2;
      int var45 = this.textFieldWidget.getWidth() / 2;
      int var24 = var23 - var45;
      int var49 = this.height / 2 - 60;
      var11.setPosition(var24, var49);
      TextFieldWidget var26 = this.textFieldWidget;
      Element var13 = this.addDrawableChild(var26);
      Builder var30 = ButtonWidget.builder(Text.of("Encrypt"), var0 -> {});
      int var55 = this.width / 2 - 72;
      int var79 = this.textFieldWidget.getY() + 90;
      Builder var31 = var30.dimensions(var55, var79, 145, 20);
      Tooltip var59 = Tooltip.of(Text.of("This will require you to enter a password every time you enter the account manager the first time!"));
      ButtonWidget var33 = var31.tooltip(var59).build();
      Element var15 = this.addDrawableChild(var33);
      Builder var37 = ButtonWidget.builder(Text.of("Go Back"), var1 -> {
         MinecraftClient var4 = this.client;
         Screen var5 = this.screen;
         var4.setScreen(var5);
      });
      int var66 = this.width / 2 - 72;
      int var87 = this.textFieldWidget.getY() + 112;
      ButtonWidget var39 = var37.dimensions(var66, var87, 145, 20).build();
      Element var17 = this.addDrawableChild(var39);
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      TextRenderer var28 = this.client.textRenderer;
      String var44 = "Encrypt Accounts (" + Managers.normalAccountFileManager.getList522().size() + ")";
      int var56 = this.width / 2;
      int var78 = this.height / 2 - 125;
      var1.drawCenteredTextWithShadow(var28, var44, var56, var78, -1);
      TextRenderer var31 = this.client.textRenderer;
      String var59 = this.textFieldWidget.getText();
      Formatting var47;
      if (this.method462(var59)) {
         var47 = Formatting.GREEN;
      } else {
         var47 = Formatting.RED;
      }

      String var49 = var47 + "*";
      int var62 = this.width / 2;
      int var83 = this.textFieldWidget.getWidth() / 2;
      int var64 = var62 - var83 - 6;
      int var88 = this.textFieldWidget.getY() + 10;
      Object var111 = Objects.requireNonNull(this.client.textRenderer);
      int var113 = 9 / 2;
      int var89 = var88 - var113;
      int var17 = var1.drawTextWithShadow(var31, var49, var64, var89, -1);
      TextRenderer var34 = this.client.textRenderer;
      int var69 = this.textFieldWidget.getX() + 1;
      int var94 = this.textFieldWidget.getY();
      int var117 = this.textFieldWidget.getHeight();
      int var96 = var94 + var117 + 10;
      int var19 = var1.drawTextWithShadow(var34, "Minimum Requirements:", var69, var96, -1);
      int var13 = 0;

      while (true) {
         int var21 = var13;
         int var36 = ARRAY.length;
         if (var21 >= var36) {
            return;
         }

         String[] var22 = ARRAY;
         int var37 = var13;
         String var14 = var22[var37];
         TextRenderer var40 = this.client.textRenderer;
         String var53 = "- " + var14;
         int var73 = this.textFieldWidget.getX() + 6;
         int var100 = this.textFieldWidget.getY();
         int var122 = this.textFieldWidget.getHeight();
         int var102 = var100 + var122 + 10;
         Object var126 = Objects.requireNonNull(this.textRenderer);
         int var128 = 9 + 2;
         int var12 = var13;
         int var133 = 1 + var12;
         int var129 = var128 * var133;
         int var103 = var102 + var129;
         int var25 = var1.drawTextWithShadow(var40, var53, var73, var103, -1);
         var13++;
      }
   }

   private boolean method462(String var1) {
      if (var1.length() < 8) {
         return false;
      }

      boolean var5 = false;
      boolean var6 = false;
      boolean var7 = false;
      char[] var9 = var1.toCharArray();
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         int var24 = var11;
         int var41 = var10;
         if (var24 >= var41) {
            if (var5) {
               if (!var6) {
                  return false;
               }

               if (var7) {
                  return true;
               }
            }

            return false;
         }

         char[] var25 = var9;
         int var42 = var11;
         char var12 = var25[var42];
         if (Character.isUpperCase(var12)) {
            var5 = true;
         }

         char var44 = var12;
         if ("!@#$%^&*()_+-={}[]\\|'\";:/?.>,<`".indexOf(var44) != -1) {
            var7 = true;
         }

         if (var12 >= '0' && var12 <= '9') {
            var6 = true;
         }

         var11++;
      }
   }

   static {
      String[] var12 = new String[]{"8+ Characters", "A Special Character", "A Number", "An Uppercase Letter"};
      ARRAY = var12;
   }
}
