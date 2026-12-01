package net.hachimi.client.impl.gui.screen;

import net.hachimi.client.api.UsernameInterface;
import net.hachimi.client.impl.manager.NormalAccountFileManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.FaceHelper;
import net.hachimi.client.util.Helper27;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.client.session.Session;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;

public class AccountSelectorScreen extends Screen {
   private final Screen screen;
   private Helper27 helper27;
   private TextFieldWidget textFieldWidget;

   public AccountSelectorScreen(Screen var1) {
      super(Text.of("Account Selector"));
      this.screen = var1;
   }

   @Override
   protected void init() {
      MinecraftClient var131 = this.client;
      int var176 = this.width;
      int var196 = this.height - 64 - 32;
      Helper27 var2 = new Helper27(var131, var176, var196, 32, 25);
      this.helper27 = var2;
      this.clearChildren();
      Helper27 var14 = this.helper27;
      int var38 = this.width;
      int var84 = this.height - 64 - 32;
      var14.setDimensionsAndPosition(var38, var84, 0, 32);
      this.helper27.execute465();
      Helper27 var18 = this.helper27;
      Object var39 = null;
      var18.setValue468((String)var39);
      TextRenderer var180 = this.client.textRenderer;
      Text var208 = Text.of("Search...");
      TextFieldWidget var85 = new TextFieldWidget(var180, 135, 20, var208);
      this.textFieldWidget = var85;
      Element var20 = this.addDrawableChild(var85);
      TextFieldWidget var22 = this.textFieldWidget;
      int var43 = this.width / 2;
      int var90 = this.textFieldWidget.getWidth() / 2;
      int var44 = var43 - var90;
      var22.setPosition(var44, 4);
      TextFieldWidget var24 = this.textFieldWidget;
      Text var47 = Text.of("Search...");
      var24.setPlaceholder(var47);
      byte var10 = 110;
      byte var11 = 20;
      Builder var51 = ButtonWidget.builder(Text.of("Add"), var1 -> {
         MinecraftClient var5 = this.client;
         AddOrCreateAnAltAccountScreen var3 = new AddOrCreateAnAltAccountScreen(this);
         var5.setScreen(var3);
      });
      int var99 = this.width / 2 + 2;
      int var143 = this.helper27.getHeight() + 40;
      ButtonWidget var53 = var51.dimensions(var99, var143, 110, 20).build();
      Element var28 = this.addDrawableChild(var53);
      Builder var57 = ButtonWidget.builder(Text.of("Login"), var1 -> {
         FaceHelper var4 = this.helper27.getSelectedOrNull();
         if (var4 != null) {
            Session var5 = var4.getUsernameInterface464().getSession34();
            if (var5 != null) {
               NormalAccountFileManager var14x = Managers.normalAccountFileManager;
               Session var3 = var5;
               var14x.setValue538(var3);
            }
         }
      });
      int var107 = this.width / 2 - 110 - 2;
      int var151 = this.helper27.getHeight() + 40;
      ButtonWidget var59 = var57.dimensions(var107, var151, 110, 20).build();
      Element var30 = this.addDrawableChild(var59);
      Builder var63 = ButtonWidget.builder(Text.of("Back"), var1 -> {
         MinecraftClient var4 = this.client;
         Screen var5 = this.screen;
         var4.setScreen(var5);
      });
      int var115 = this.width / 2 - 110 - 2;
      int var161 = this.helper27.getHeight() + 40 + 20 + 2;
      ButtonWidget var65 = var63.dimensions(var115, var161, 110, 20).build();
      Element var32 = this.addDrawableChild(var65);
      Builder var69 = ButtonWidget.builder(Text.of("Delete"), var1 -> {
         FaceHelper var12 = this.helper27.getSelectedOrNull();
         if (var12 != null) {
            if (InputUtil.isKeyPressed(this.client.getWindow().getHandle(), 340)) {
               NormalAccountFileManager var25 = Managers.normalAccountFileManager;
               UsernameInterface var29 = var12.getUsernameInterface464();
               var25.setValue537(var29);
               this.client.setScreen(this);
            } else {
               MinecraftClient var24x = this.client;
               FaceHelper var6 = var12;
               Text var34x = Text.of("Delete account?");
               Text var39x = Text.of("Are you sure you would like to delete " + var12.getUsernameInterface464().string() + "?");
               Text var42 = Text.of("Yes");
               Text var45 = Text.of("No");
               ConfirmScreen var3 = new ConfirmScreen(var2x -> {
                  if (var2x) {
                     NormalAccountFileManager var5 = Managers.normalAccountFileManager;
                     UsernameInterface var8 = var6.getUsernameInterface464();
                     var5.setValue537(var8);
                  }

                  this.client.setScreen(this);
               }, var34x, var39x, var42, var45);
               var24x.setScreen(var3);
            }
         }
      });
      int var122 = this.width / 2 + 2;
      int var170 = this.helper27.getHeight() + 40 + 20 + 2;
      ButtonWidget var71 = var69.dimensions(var122, var170, 110, 20).build();
      Element var34 = this.addDrawableChild(var71);
      String var80;
      if (Managers.normalAccountFileManager.isFlag84()) {
         var80 = "Decrypt";
      } else {
         var80 = "Encrypt";
      }

      Builder var76 = ButtonWidget.builder(Text.of(var80), var1 -> {
         if (!Managers.normalAccountFileManager.isFlag84()) {
            MinecraftClient var7 = this.client;
            AccountEncryptionScreen var3 = new AccountEncryptionScreen(this);
            var7.setScreen(var3);
         }
      });
      int var129 = this.width - 110 - 4;
      ButtonWidget var78 = var76.dimensions(var129, 6, 110, 20).build();
      Element var36 = this.addDrawableChild(var78);
   }

   @Override
   public void onDisplayed() {
      if (this.helper27 != null) {
         this.helper27.execute465();
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      this.helper27.render(var1, var2, var3, var4);
      TextRenderer var32 = this.client.textRenderer;
      Text var39 = Text.of(this.getString463());
      int var15 = var1.drawTextWithShadow(var32, var39, 2, 2, 11184810);
      if (this.textFieldWidget.isSelected()) {
         String var11 = this.textFieldWidget.getText();
         if (var11 == null) {
            AccountSelectorScreen var40 = this;
            Helper27 var41 = var40.helper27;
            Object var42 = null;
            var41.setValue468((String)var42);
            return;
         }

         if (var11.isEmpty()) {
            AccountSelectorScreen var27 = this;
            Helper27 var28 = var27.helper27;
            Object var35 = null;
            var28.setValue468((String)var35);
            return;
         }

         Helper27 var26 = this.helper27;
         String var34 = var11.replaceAll("\\s*", "");
         var26.setValue468(var34);
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var13 = this.helper27.method467(var1, var3, var5);
      return super.mouseClicked(var1, var3, var5);
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      boolean var13 = this.helper27.mouseReleased(var1, var3, var5);
      return super.mouseReleased(var1, var3, var5);
   }

   private String getString463() {
      String var9;
      if (NormalAccountFileManager.CONTENTTYPEHELPER.getString22().isEmpty()) {
         var9 = "Logged in as " + this.client.getSession().getUsername();
      } else {
         var9 = NormalAccountFileManager.CONTENTTYPEHELPER.getString22();
      }

      return var9;
   }
}
