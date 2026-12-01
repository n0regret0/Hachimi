package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.module.Hud;
import net.hachimi.client.util.Helper104;
import net.hachimi.client.util.Helper12;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class Totem extends Hud {
   public Totem() {
      super("Totem", "");
   }

   @Override
   public void execute59() {
   }

   @Override
   public void setValue869(DrawContext var1) {
      int var7 = (int)this.method137();
      int var8 = (int)this.method363();
      Item var3 = Items.TOTEM_OF_UNDYING;
      ItemStack var16 = new ItemStack(var3);
      ItemStack var24 = var16;
      int var27 = var7;
      int var4 = var8;
      var1.drawItem(var24, var27, var4);
      String var10 = String.valueOf(Helper104.method906(Items.TOTEM_OF_UNDYING));
      var1.getMatrices().translate(0.0F, 0.0F, 200.0F);
      String var29 = var10;
      int var32 = var7 + 17;
      int var36 = Helper12.method71(var10);
      float var34 = var32 - var36;
      float var39 = var8 + 9;
      this.method195(var1, var29, var34, var39, -1);
   }

   @Override
   public float method366() {
      float var4 = super.method366();
      return 16.0F + var4;
   }

   @Override
   public float method429() {
      float var4 = super.method429();
      return 16.0F + var4;
   }
}
