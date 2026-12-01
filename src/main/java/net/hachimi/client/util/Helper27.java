package net.hachimi.client.util;

import java.util.List;
import java.util.Objects;
import net.hachimi.client.api.UsernameInterface;
import net.hachimi.client.init.Managers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;

public class Helper27 extends AlwaysSelectedEntryListWidget<FaceHelper> {
   private String string;

   public Helper27(MinecraftClient var1, int var2, int var3, int var4, int var5) {
      super(var1, var2, var3, var4, var5);
   }

   public void execute465() {
      this.clearEntries();
      List<UsernameInterface> var5 = Managers.normalAccountFileManager.getList522();
      if (!var5.isEmpty()) {
         for (UsernameInterface var7 : var5) {
            UsernameInterface var4 = var7;
            FaceHelper var24 = new FaceHelper(var4);
            int var21 = this.addEntry(var24);
         }

         FaceHelper var23 = this.getEntry(0);
         this.setSelected(var23);
      }
   }

   protected void method466(DrawContext var1, int var2, int var3, float var4) {
      List<FaceHelper> var16 = this.children();
      if (this.string != null && !this.string.isEmpty()) {
         var16 = var16.stream().filter(var1x -> {
            String var6 = var1x.getUsernameInterface464().string().toLowerCase();
            String var9x = this.string.toLowerCase();
            return var6.contains(var9x);
         }).toList();
      }

      int var17 = this.getRowLeft();
      int var18 = this.getRowWidth();
      int var19 = this.itemHeight - 4;
      int var20 = var16.size();
      int var21 = 0;

      while (true) {
         int var47 = var21;
         int var80 = var20;
         if (var47 >= var80) {
            return;
         }

         int var81 = var21;
         int var22 = this.getRowTop(var81);
         int var82 = var21;
         int var52 = this.getRowBottom(var82);
         int var84 = this.getY();
         if (var52 >= var84) {
            int var53 = var22;
            int var86 = this.getBottom();
            if (var53 <= var86) {
               List var54 = var16;
               int var87 = var21;
               FaceHelper var24 = (FaceHelper)var54.get(var87);
               Entry var58 = this.getHoveredEntry();
               FaceHelper var88 = var24;
               boolean var25 = Objects.equals(var58, var88);
               FaceHelper var60 = var24;
               int var7 = var21;
               int var8 = var22;
               int var9 = var17;
               int var10 = var18;
               int var11 = var19;
               boolean var14 = var25;
               var60.drawBorder(var1, var7, var8, var9, var10, var11, var2, var3, var14, var4);
               Entry var62 = this.getSelectedOrNull();
               FaceHelper var90 = var24;
               if (Objects.equals(var62, var90)) {
                  int var77;
                  if (this.isFocused()) {
                     var77 = -1;
                  } else {
                     var77 = -8355712;
                  }

                  int var26 = var77;
                  int var96 = var22;
                  int var98 = var18;
                  int var100 = var19;
                  int var102 = var26;
                  this.drawSelectionHighlight(var1, var96, var98, var100, var102, -16777216);
               }

               boolean var76;
               if (this.client.getSession() != null) {
                  String var73 = this.client.getSession().getUsername();
                  String var94 = var24.getUsernameInterface464().string();
                  if (var73.equalsIgnoreCase(var94)) {
                     var76 = true;
                  } else {
                     var76 = false;
                  }
               } else {
                  var76 = false;
               }

               boolean var110 = var76;
               FaceHelper var75 = var24;
               int var97 = var21;
               int var99 = var22;
               int var101 = var17;
               int var103 = var18;
               int var105 = var19;
               boolean var108 = var110;
               var75.render(var1, var97, var99, var101, var103, var105, var2, var3, var108, var4);
            }
         }

         var21++;
      }
   }

   public boolean method467(double var1, double var3, int var5) {
      this.updateScrollingState(var1, var3, var5);
      FaceHelper var12 = this.getEntryAtPosition(var1, var3);
      if (var12 != null) {
         FaceHelper var27 = var12;
         this.setSelected(var27);
      }

      return this.getSelectedOrNull() != null ? this.getSelectedOrNull().mouseClicked(var1, var3, var5) : true;
   }

   public void setValue468(String var1) {
      this.string = var1;
   }
}
