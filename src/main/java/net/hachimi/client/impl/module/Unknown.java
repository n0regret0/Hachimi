package net.hachimi.client.impl.module;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.init.Managers;
import net.minecraft.command.CommandSource;

public class Unknown extends Toggle {
   private final String[] array;
   private final String[] array1;
   private static final String a = "Error in hash";

   public Unknown(String var1, COMBATMISCEnum var2, String[] var3, String[] var4) {
      super(var1, "", var2);
      String[] var16;
      if (var3 != null) {
         var16 = var3;
      } else {
         var16 = new String[0];
      }

      this.array = var16;
      String[] var14;
      if (var4 != null) {
         var14 = var4;
      } else {
         var14 = new String[0];
      }

      this.array1 = var14;
   }

   @Override
   protected void execute54() {
      String[] var3 = this.array;
      this.setValue833(var3);
   }

   @Override
   protected void onDisable() {
      String[] var3 = this.array1;
      this.setValue833(var3);
   }

   private void setValue833(String[] var1) {
      if (var1 != null) {
         if (Managers.errorInHashManager2 != null) {
            String[] var6 = var1;
            int var7 = var6.length;
            int var8 = 0;

            while (true) {
               int var17 = var8;
               int var3 = var7;
               if (var17 >= var3) {
                  return;
               }

               String[] var18 = var6;
               int var32 = var8;
               String var9 = var18[var32];
               if (var9 != null) {
                  String var10 = var9.trim();
                  if (!var10.isEmpty() && !var10.startsWith("#")) {
                     try {
                        CommandDispatcher var28 = Managers.errorInHashManager2.getCommandDispatcher404();
                        CommandDispatcher var36 = Managers.errorInHashManager2.getCommandDispatcher404();
                        String var38 = var10;
                        CommandSource var40 = Managers.errorInHashManager2.getCommandSource401();
                        ParseResults var37 = var36.parse(var38, var40);
                        int var29 = var28.execute(var37);
                     } catch (Exception var41) {
                        var41.printStackTrace();
                     }
                  }
               }

               var8++;
            }
         }
      }
   }
}
