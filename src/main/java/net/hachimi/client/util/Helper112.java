package net.hachimi.client.util;

import java.util.function.Predicate;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public class Helper112 implements Interface30 {
   public ItemStack itemStack;
   public Item item;
   public ScreenHotbarEnum screenHotbarEnum;
   public Predicate<ItemStack> predicate;
   public Slot slot;
   public int intVal = -1;
   public int intVal1 = -1;

   public Helper112(Predicate<ItemStack> var1, ScreenHotbarEnum var2) {
      this.screenHotbarEnum = var2;
      this.predicate = var1;
   }

   public Helper112(Item var1, ScreenHotbarEnum var2) {
      this.item = var1;
      this.screenHotbarEnum = var2;
   }

   public Helper112 getHelper1121968() {
      int[] var1 = Helper113.ARRAY;
      int var9 = this.screenHotbarEnum.ordinal();
      switch (var1[var9]) {
         case 1:
            int var15 = this.method853();
            this.intVal1 = var15;
            break;
         case 2:
            int var11 = this.method398();
            this.intVal = var11;
            break;
         case 3:
            Slot var13 = this.getSlot1970();
            this.slot = var13;
      }

      return this;
   }

   public Helper112 getHelper1121969() {
      return this.getHelper1121968();
   }

   public boolean isFlag84() {
      int[] var1 = Helper113.ARRAY;
      int var15 = this.screenHotbarEnum.ordinal();

      return switch (var1[var15]) {
         case 1 -> {
            if (this.intVal1 != -1) {
               yield true;
            } else {
               yield false;
            }
         }
         case 2 -> {
            if (this.intVal != -1) {
               yield true;
            } else {
               yield false;
            }
         }
         case 3 -> {
            if (this.slot != null) {
               yield true;
            } else {
               yield false;
            }
         }
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var13 = new MatchException((String)var3, (Throwable)var4);
            throw var13;
         }
      };
   }

   public int method76() {
      int[] var1 = Helper113.ARRAY;
      int var13 = this.screenHotbarEnum.ordinal();

      return switch (var1[var13]) {
         case 1 -> this.intVal1;
         case 2 -> this.intVal;
         case 3 -> this.slot.id;
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var9 = new MatchException((String)var3, (Throwable)var4);
            throw var9;
         }
      };
   }

   public int method77() {
      return this.method76();
   }

   public int method396() {
      int var3 = this.method76();
      int var9;
      if (var3 < 9) {
         ScreenHotbarEnum var7 = this.screenHotbarEnum;
         ScreenHotbarEnum var10 = ScreenHotbarEnum.Screen;
         if (var7 != var10) {
            var9 = var3 + 36;
         } else {
            var9 = var3;
         }
      } else {
         var9 = var3;
      }

      return var9;
   }

   public int method397() {
      return this.method396();
   }

   public void setValue83(int var1) {
      int var5 = this.method76();
      if (var5 != -1) {
         ScreenHotbarEnum var9 = this.screenHotbarEnum;
         int var11 = var5;
         boolean var10 = var9.swapTo(var11, var1);
      }
   }

   public void setValue199(int var1) {
      int var5 = this.method76();
      if (var5 != -1) {
         ScreenHotbarEnum var9 = this.screenHotbarEnum;
         int var10 = var5;
         var9.swapBack(var10, var1);
      }
   }

   public int method398() {
      PlayerInventory var3 = MINECRAFTCLIENT.player.getInventory();
      int var4 = 0;

      while (var4 < 9) {
         PlayerInventory var11 = var3;
         int var25 = var4;
         ItemStack var5 = var11.getStack(var25);
         if (this.predicate == null) {
            Item var16 = var5.getItem();
            Item var27 = this.item;
            if (var16.equals(var27)) {
               ItemStack var28 = var5;
               this.itemStack = var28;
               return var4;
            }

            var4++;
         } else {
            Predicate var21 = this.predicate;
            ItemStack var29 = var5;
            if (var21.test(var29)) {
               ItemStack var30 = var5;
               this.itemStack = var30;
               return var4;
            }

            var4++;
         }
      }

      return -1;
   }

   public Slot getSlot1970() {
      for (Slot var4 : MINECRAFTCLIENT.player.currentScreenHandler.slots) {
         ItemStack var5 = var4.getStack();
         if (this.predicate == null) {
            Item var21 = var5.getItem();
            Item var30 = this.item;
            if (var21.equals(var30)) {
               ItemStack var31 = var5;
               this.itemStack = var31;
               return var4;
            }
         } else {
            Predicate var26 = this.predicate;
            ItemStack var32 = var5;
            if (var26.test(var32)) {
               ItemStack var33 = var5;
               this.itemStack = var33;
               return var4;
            }
         }
      }

      return null;
   }

   public int method853() {
      PlayerInventory var3 = MINECRAFTCLIENT.player.getInventory();
      int var4 = 0;

      while (var4 < 36) {
         PlayerInventory var10 = var3;
         int var25 = var4;
         ItemStack var5 = var10.getStack(var25);
         if (this.predicate == null) {
            Item var15 = var5.getItem();
            Item var27 = this.item;
            if (var15.equals(var27)) {
               ItemStack var28 = var5;
               this.itemStack = var28;
               return var4;
            }

            var4++;
         } else {
            Predicate var20 = this.predicate;
            ItemStack var29 = var5;
            if (var20.test(var29)) {
               ItemStack var30 = var5;
               this.itemStack = var30;
               return var4;
            }

            var4++;
         }
      }

      return -1;
   }
}
