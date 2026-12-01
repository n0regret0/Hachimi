package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.util.Helper112;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

public class StrictDirection extends BlockPlacer {
   protected List<BlockPos> list;
   protected Config<Boolean> config2;
   protected Config<Boolean> config6;
   protected Config<Boolean> config7;

   public StrictDirection(String var1, String var2, COMBATMISCEnum var3) {
      super(var1, var2, var3);
      ArrayList var17 = new ArrayList();
      this.list = var17;
      Boolean var53 = false;
      BooleanConfig var26 = new BooleanConfig("StrictDirection", "Places on visible sides only", var53);
      Config var19 = this.register(var26);
      this.config2 = var19;
      Boolean var57 = false;
      BooleanConfig var27 = new BooleanConfig("Rotate", "Rotates to block before placing", var57);
      Config var21 = this.register(var27);
      this.config6 = var21;
      Boolean var61 = false;
      BooleanConfig var28 = new BooleanConfig("StopMotion", "Stops movement before placing", var61);
      Config var23 = this.register(var28);
      this.config7 = var23;
      Config[] var25 = new Config[3];
      Config var38 = this.config2;
      var25[0] = var38;
      Config var40 = this.config6;
      var25[1] = var40;
      Config var42 = this.config7;
      var25[2] = var42;
      this.register(var25);
   }

   public StrictDirection(String var1, String var2, COMBATMISCEnum var3, int var4) {
      super(var1, var2, var3, var4);
      ArrayList var18 = new ArrayList();
      this.list = var18;
      Boolean var55 = false;
      BooleanConfig var27 = new BooleanConfig("StrictDirection", "Places on visible sides only", var55);
      Config var20 = this.register(var27);
      this.config2 = var20;
      Boolean var59 = false;
      BooleanConfig var28 = new BooleanConfig("Rotate", "Rotates to block before placing", var59);
      Config var22 = this.register(var28);
      this.config6 = var22;
      Boolean var63 = false;
      BooleanConfig var29 = new BooleanConfig("StopMotion", "Stops movement before placing", var63);
      Config var24 = this.register(var29);
      this.config7 = var24;
      Config[] var26 = new Config[3];
      Config var40 = this.config2;
      var26[0] = var40;
      Config var42 = this.config6;
      var26[1] = var42;
      Config var44 = this.config7;
      var26[2] = var44;
      this.register(var26);
   }

   protected Helper112 method745(Predicate<ItemStack> var1, ScreenHotbarEnum var2) {
      Helper112 var3 = new Helper112(var1, var2);
      return var3.getHelper1121968();
   }

   protected Helper112 method746(Block var1, ScreenHotbarEnum var2) {
      Item var7 = var1.asItem();
      Helper112 var3 = new Helper112(var7, var2);
      return var3.getHelper1121968();
   }

   protected int method747(Predicate<ItemStack> var1) {
      ScreenHotbarEnum var4 = ScreenHotbarEnum.Hotbar;
      Helper112 var2 = new Helper112(var1, var4);
      Helper112 var5 = var2.getHelper1121968();
      int var10;
      if (var5.isFlag84()) {
         var10 = var5.method76();
      } else {
         var10 = -1;
      }

      return var10;
   }

   protected int method748(Predicate<ItemStack> var1, ScreenHotbarEnum var2) {
      Helper112 var3 = new Helper112(var1, var2);
      Helper112 var6 = var3.getHelper1121968();
      int var11;
      if (var6.isFlag84()) {
         var11 = var6.method76();
      } else {
         var11 = -1;
      }

      return var11;
   }

   protected int method749(Block var1) {
      ScreenHotbarEnum var4 = ScreenHotbarEnum.Hotbar;
      Helper112 var2 = new Helper112(var1x -> {
         Item var5x = var1x.getItem();
         boolean var13;
         if (var5x instanceof BlockItem && ((BlockItem)var5x).getBlock() == var1) {
            var13 = true;
         } else {
            var13 = false;
         }

         return var13;
      }, var4);
      Helper112 var5 = var2.getHelper1121968();
      int var10;
      if (var5.isFlag84()) {
         var10 = var5.method76();
      } else {
         var10 = -1;
      }

      return var10;
   }

   protected int method750(Block var1, ScreenHotbarEnum var2) {
      Helper112 var3 = new Helper112(var1x -> {
         Item var5 = var1x.getItem();
         boolean var13;
         if (var5 instanceof BlockItem && ((BlockItem)var5).getBlock() == var1) {
            var13 = true;
         } else {
            var13 = false;
         }

         return var13;
      }, var2);
      Helper112 var6 = var3.getHelper1121968();
      int var11;
      if (var6.isFlag84()) {
         var11 = var6.method76();
      } else {
         var11 = -1;
      }

      return var11;
   }
}
