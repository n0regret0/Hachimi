package net.hachimi.client.util;

import java.util.Objects;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.UsernameInterface;
import net.hachimi.client.api.model.Data3;
import net.hachimi.client.impl.manager.NormalAccountFileManager;
import net.hachimi.client.init.Managers;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget.Entry;
import net.minecraft.client.session.Session;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class FaceHelper extends Entry<FaceHelper> implements Interface30 {
   private static final Helper102 HELPER102;
   private final UsernameInterface usernameInterface;
   private long longVal = -1L;

   public FaceHelper(UsernameInterface var1) {
      this.usernameInterface = var1;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
      TextRenderer var50 = MINECRAFTCLIENT.textRenderer;
      Text var58 = Text.of(this.usernameInterface.string());
      int var65 = var4 + 20;
      int var75 = var6 / 2;
      int var71 = var3 + var75;
      Object var78 = Objects.requireNonNull(MINECRAFTCLIENT.textRenderer);
      int var80 = 9 / 2;
      int var72 = var71 - var80;
      int var82;
      if (var9) {
         var82 = 5635925;
      } else {
         var82 = -1;
      }

      String var86;
      label48: {
         int var24 = var1.drawTextWithShadow(var50, var58, var65, var72, var82);
         if (!(this.usernameInterface instanceof Data3)) {
            UsernameInterface var22 = this.usernameInterface;
            if (!(var22 instanceof TokenHelper) || ((TokenHelper)var22).getString38() == null) {
               return;
            }

            FaceHelper var36 = this;
            UsernameInterface var37 = var36.usernameInterface;
            String var38 = var37.string();
            String var39 = var38.toLowerCase();
            String var40 = "face_" + var39;
            var86 = var40;
            Helper102 var41 = HELPER102;
            String var51 = var86;
            boolean var42 = var41.method56(var51);
            if (!var42) {
               break label48;
            }
         } else {
            FaceHelper var87 = this;
            UsernameInterface var88 = var87.usernameInterface;
            String var89 = var88.string();
            String var90 = var89.toLowerCase();
            String var91 = "face_" + var90;
            var86 = var91;
            Helper102 var92 = HELPER102;
            String var94 = var86;
            boolean var93 = var92.method56(var94);
            if (!var93) {
               break label48;
            }
         }

         Helper102 var46 = HELPER102;
         String var54 = var86;
         Identifier var23 = var46.method1933(var54);
         if (var23 != null) {
            Identifier var55 = var23;
            int var64 = var4 + 2;
            int var69 = var3 + 2;
            var1.drawTexture(var55, var64, var69, 0.0F, 0.0F, 15, 15, 15, 15);
         }

         return;
      }

      Helper102 var43 = HELPER102;
      String var52 = var86;
      if (!var43.method58(var52)) {
         Helper102 var45 = HELPER102;
         String var53 = var86;
         String var62 = "https://minotar.net/helm/" + this.usernameInterface.string() + "/15";
         var45.method1932(var53, var62, false);
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0) {
         long var15 = System.currentTimeMillis();
         long var38 = this.longVal;
         long var12 = var15 - var38;
         if (var12 > 0L && var12 < 500L) {
            Session var14 = this.usernameInterface.getSession34();
            if (var14 != null) {
               NormalAccountFileManager var29 = Managers.normalAccountFileManager;
               Session var7 = var14;
               var29.setValue538(var7);
            }
         }

         long var34 = System.currentTimeMillis();
         this.longVal = var34;
         return false;
      } else {
         return super.mouseClicked(var1, var3, var5);
      }
   }

   @Override
   public Text getNarration() {
      UsernameInterface var3 = this.usernameInterface;
      if (var3 instanceof TokenHelper) {
         if (((TokenHelper)var3).string() == null) {
            return null;
         }

         FaceHelper var15 = this;
         UsernameInterface var16 = var15.usernameInterface;
         String var17 = var16.string();
         return Text.of(var17);
      } else {
         FaceHelper var11 = this;
         UsernameInterface var12 = var11.usernameInterface;
         String var13 = var12.string();
         return Text.of(var13);
      }
   }

   public UsernameInterface getUsernameInterface464() {
      return this.usernameInterface;
   }

   static {
      Helper102 var7 = new Helper102();
      HELPER102 = var7;
   }
}
