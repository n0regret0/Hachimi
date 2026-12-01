package net.hachimi.client.impl.gui.screen;

import java.awt.Color;
import java.util.Objects;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.UsernameInterface;
import net.hachimi.client.api.model.Data3;
import net.hachimi.client.impl.manager.NormalAccountFileManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.TokenHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.client.session.Session;
import net.minecraft.text.Text;

public class AddOrCreateAnAltAccountScreen extends Screen {
   private final Screen screen;
   private TextFieldWidget textFieldWidget;
   private TextFieldWidget textFieldWidget1;
   private static final String a = "Error in hash";

   public AddOrCreateAnAltAccountScreen(Screen var1) {
      super(Text.of("Add or Create an Alt Account"));
      this.screen = var1;
   }

   @Override
   protected void init() {
      this.clearChildren();
      TextRenderer var99 = this.client.textRenderer;
      int var116 = this.width / 2 - 75;
      int var128 = this.height / 2 - 30;
      Text var141 = Text.of("");
      TextFieldWidget var3 = new TextFieldWidget(var99, var116, var128, 150, 20, var141);
      this.textFieldWidget = var3;
      Element var11 = this.addDrawableChild(var3);
      TextFieldWidget var13 = this.textFieldWidget;
      Text var26 = Text.of("Email or Username...");
      var13.setPlaceholder(var26);
      TextRenderer var102 = this.client.textRenderer;
      int var120 = this.width / 2 - 75;
      int var134 = this.height / 2 - 5;
      Text var143 = Text.of("");
      TextFieldWidget var50 = new TextFieldWidget(var102, var120, var134, 150, 20, var143);
      this.textFieldWidget1 = var50;
      Element var15 = this.addDrawableChild(var50);
      TextFieldWidget var17 = this.textFieldWidget1;
      Text var30 = Text.of("Password (Optional)");
      var17.setPlaceholder(var30);
      Builder var34 = ButtonWidget.builder(Text.of("Add"), var1 -> {
         String var6 = this.textFieldWidget.getText();
         if (var6.length() >= 3) {
            String var7 = this.textFieldWidget1.getText();
            UsernameInterface var18;
            if (!var7.isEmpty()) {
               String var4 = var6;
               String var5 = var7;
               var18 = new TokenHelper(var4, var5);
            } else {
               String var25 = var6;
               var18 = new Data3(var25);
            }

            UsernameInterface var8 = var18;
            NormalAccountFileManager var19x = Managers.normalAccountFileManager;
            UsernameInterface var22 = var8;
            var19x.setValue536(var22);
            MinecraftClient var21x = this.client;
            Screen var24 = this.screen;
            var21x.setScreen(var24);
         }
      });
      int var58 = this.width / 2 - 72;
      int var81 = this.height / 2 + 20;
      ButtonWidget var36 = var34.dimensions(var58, var81, 145, 20).build();
      Element var19 = this.addDrawableChild(var36);
      Builder var40 = ButtonWidget.builder(Text.of("Browser..."), var1 -> {
         try {
            NormalAccountFileManager.CONTENTTYPEHELPER.setValue7(var1x -> Hachimi.EXECUTOR.execute(() -> {
               TokenHelper var2x = new TokenHelper(var1x);
               TokenHelper var5 = var2x;
               Session var6 = var5.getSession34();
               if (var6 != null) {
                  NormalAccountFileManager var11x = Managers.normalAccountFileManager;
                  Session var17x = var6;
                  var11x.setValue538(var17x);
                  NormalAccountFileManager var12 = Managers.normalAccountFileManager;
                  TokenHelper var18 = var5;
                  var12.setValue536(var18);
                  MinecraftClient var14 = this.client;
                  Screen var20 = this.screen;
                  var14.setScreen(var20);
               } else {
                  NormalAccountFileManager.CONTENTTYPEHELPER.setValue21("Could not login to account");
               }
            }));
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      });
      int var65 = this.width / 2 - 72;
      int var89 = this.height / 2 + 20 + 22;
      ButtonWidget var42 = var40.dimensions(var65, var89, 145, 20).build();
      Element var21 = this.addDrawableChild(var42);
      Builder var46 = ButtonWidget.builder(Text.of("Go Back"), var1 -> {
         MinecraftClient var4 = this.client;
         Screen var5 = this.screen;
         var4.setScreen(var5);
      });
      int var72 = this.width / 2 - 72;
      int var97 = this.height / 2 + 20 + 44;
      ButtonWidget var48 = var46.dimensions(var72, var97, 145, 20).build();
      Element var23 = this.addDrawableChild(var48);
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      TextRenderer var17 = this.client.textRenderer;
      String var22 = "*";
      int var29 = this.textFieldWidget.getX() - 10;
      int var38 = this.textFieldWidget.getY();
      int var49 = this.textFieldWidget.getHeight() / 2;
      int var39 = var38 + var49;
      Object var53 = Objects.requireNonNull(this.client.textRenderer);
      int var55 = 9 / 2;
      int var40 = var39 - var55;
      Color var64;
      if (this.textFieldWidget.getText().length() >= 3) {
         var64 = Color.green;
      } else {
         var64 = Color.red;
      }

      int var60 = var64.getRGB();
      int var13 = var1.drawTextWithShadow(var17, var22, var29, var40, var60);
      TextRenderer var20 = this.client.textRenderer;
      int var33 = this.width / 2;
      int var46 = this.height / 2 - 120;
      var1.drawCenteredTextWithShadow(var20, "Add an Account", var33, var46, -1);
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (var1 == 256) {
         MinecraftClient var11 = this.client;
         Screen var15 = this.screen;
         var11.setScreen(var15);
         return true;
      } else {
         return super.keyPressed(var1, var2, var3);
      }
   }
}
