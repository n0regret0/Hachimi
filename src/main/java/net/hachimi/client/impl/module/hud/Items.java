package net.hachimi.client.impl.module.hud;

import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.util.Helper12;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public class Items extends Hud {
   private static final int INTVAL = 114514;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Boolean> u;
   Config<Boolean> t;
   Config<Boolean> s;
   Config<Boolean> r;
   Config<Boolean> q;
   Config<Boolean> p;
   Config<Integer> o;
   float n;
   int m;
   int l;
   final ItemStack k;
   final ItemStack j;
   final ItemStack i;
   final ItemStack h;
   final ItemStack g;
   final ItemStack f;
   final ItemStack e;
   final ItemStack d;
   final ItemStack c;
   final ItemStack b;
   final ItemStack a;
   final ItemStack itemStack;
   final ItemStack itemStack17;
   final ItemStack itemStack18;

   public Items() {
      super("Items", "");
      Boolean var181 = true;
      BooleanConfig var88 = new BooleanConfig("HideEmpty", "", var181);
      Config var42 = this.register(var88);
      this.config13 = var42;
      Boolean var184 = true;
      BooleanConfig var89 = new BooleanConfig("Crystal", "", var184);
      Config var44 = this.register(var89);
      this.config14 = var44;
      Boolean var187 = true;
      BooleanConfig var90 = new BooleanConfig("XP", "", var187);
      Config var46 = this.register(var90);
      this.config15 = var46;
      Boolean var190 = true;
      BooleanConfig var91 = new BooleanConfig("Pearl", "", var190);
      Config var48 = this.register(var91);
      this.config16 = var48;
      Boolean var193 = true;
      BooleanConfig var92 = new BooleanConfig("Obsidian", "", var193);
      Config var50 = this.register(var92);
      this.z = var50;
      Boolean var196 = true;
      BooleanConfig var93 = new BooleanConfig("E-GApple", "", var196);
      Config var52 = this.register(var93);
      this.y = var52;
      Boolean var199 = true;
      BooleanConfig var94 = new BooleanConfig("GApple", "", var199);
      Config var54 = this.register(var94);
      this.x = var54;
      Boolean var202 = true;
      BooleanConfig var95 = new BooleanConfig("Totem", "", var202);
      Config var56 = this.register(var95);
      this.w = var56;
      Boolean var205 = true;
      BooleanConfig var96 = new BooleanConfig("Web", "", var205);
      Config var58 = this.register(var96);
      this.v = var58;
      Boolean var208 = true;
      BooleanConfig var97 = new BooleanConfig("Anchor", "", var208);
      Config var60 = this.register(var97);
      this.u = var60;
      Boolean var211 = true;
      BooleanConfig var98 = new BooleanConfig("Glowstone", "", var211);
      Config var62 = this.register(var98);
      this.t = var62;
      Boolean var214 = true;
      BooleanConfig var99 = new BooleanConfig("Piston", "", var214);
      Config var64 = this.register(var99);
      this.s = var64;
      Boolean var217 = true;
      BooleanConfig var100 = new BooleanConfig("RedStone", "", var217);
      Config var66 = this.register(var100);
      this.r = var66;
      Boolean var220 = true;
      BooleanConfig var101 = new BooleanConfig("EnderChest", "", var220);
      Config var68 = this.register(var101);
      this.q = var68;
      Boolean var223 = true;
      BooleanConfig var102 = new BooleanConfig("Firework", "", var223);
      Config var70 = this.register(var102);
      this.p = var70;
      Integer var226 = 0;
      Integer var227 = 18;
      Integer var228 = 30;
      NumberConfig var103 = new NumberConfig<>("Offset", "", var226, var227, var228);
      Config var72 = this.register(var103);
      this.o = var72;
      Item var104 = net.minecraft.item.Items.END_CRYSTAL;
      ItemStack var73 = new ItemStack(var104);
      this.k = var73;
      Item var105 = net.minecraft.item.Items.EXPERIENCE_BOTTLE;
      ItemStack var74 = new ItemStack(var105);
      this.j = var74;
      Item var106 = net.minecraft.item.Items.ENDER_PEARL;
      ItemStack var75 = new ItemStack(var106);
      this.i = var75;
      Item var107 = net.minecraft.item.Items.OBSIDIAN;
      ItemStack var76 = new ItemStack(var107);
      this.h = var76;
      Item var108 = net.minecraft.item.Items.ENCHANTED_GOLDEN_APPLE;
      ItemStack var77 = new ItemStack(var108);
      this.g = var77;
      Item var109 = net.minecraft.item.Items.GOLDEN_APPLE;
      ItemStack var78 = new ItemStack(var109);
      this.f = var78;
      Item var110 = net.minecraft.item.Items.TOTEM_OF_UNDYING;
      ItemStack var79 = new ItemStack(var110);
      this.e = var79;
      Item var111 = net.minecraft.item.Items.COBWEB;
      ItemStack var80 = new ItemStack(var111);
      this.d = var80;
      Item var112 = net.minecraft.item.Items.RESPAWN_ANCHOR;
      ItemStack var81 = new ItemStack(var112);
      this.c = var81;
      Item var113 = net.minecraft.item.Items.GLOWSTONE;
      ItemStack var82 = new ItemStack(var113);
      this.b = var82;
      Item var114 = net.minecraft.item.Items.PISTON;
      ItemStack var83 = new ItemStack(var114);
      this.a = var83;
      Item var115 = net.minecraft.item.Items.REDSTONE_BLOCK;
      ItemStack var84 = new ItemStack(var115);
      this.itemStack = var84;
      Item var116 = net.minecraft.item.Items.ENDER_CHEST;
      ItemStack var85 = new ItemStack(var116);
      this.itemStack17 = var85;
      Item var117 = net.minecraft.item.Items.FIREWORK_ROCKET;
      ItemStack var86 = new ItemStack(var117);
      this.itemStack18 = var86;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         this.n = 0.0F;
         if (this.config14.getValue()) {
            ItemStack var15 = this.k;
            Item var4 = net.minecraft.item.Items.END_CRYSTAL;
            int var128 = this.method907(var4);
            var15.setCount(var128);
         }

         if (this.config15.getValue()) {
            ItemStack var22 = this.j;
            Item var162 = net.minecraft.item.Items.EXPERIENCE_BOTTLE;
            int var130 = this.method907(var162);
            var22.setCount(var130);
         }

         if (this.config16.getValue()) {
            ItemStack var29 = this.i;
            Item var163 = net.minecraft.item.Items.ENDER_PEARL;
            int var132 = this.method907(var163);
            var29.setCount(var132);
         }

         if (this.z.getValue()) {
            ItemStack var36 = this.h;
            Item var164 = net.minecraft.item.Items.OBSIDIAN;
            int var134 = this.method907(var164);
            var36.setCount(var134);
         }

         if (this.y.getValue()) {
            ItemStack var43 = this.g;
            Item var165 = net.minecraft.item.Items.ENCHANTED_GOLDEN_APPLE;
            int var136 = this.method907(var165);
            var43.setCount(var136);
         }

         if (this.x.getValue()) {
            ItemStack var50 = this.f;
            Item var166 = net.minecraft.item.Items.GOLDEN_APPLE;
            int var138 = this.method907(var166);
            var50.setCount(var138);
         }

         if (this.w.getValue()) {
            ItemStack var57 = this.e;
            Item var167 = net.minecraft.item.Items.TOTEM_OF_UNDYING;
            int var140 = this.method907(var167);
            var57.setCount(var140);
         }

         if (this.v.getValue()) {
            ItemStack var64 = this.d;
            Item var168 = net.minecraft.item.Items.COBWEB;
            int var142 = this.method907(var168);
            var64.setCount(var142);
         }

         if (this.u.getValue()) {
            ItemStack var71 = this.c;
            Item var169 = net.minecraft.item.Items.RESPAWN_ANCHOR;
            int var144 = this.method907(var169);
            var71.setCount(var144);
         }

         if (this.t.getValue()) {
            ItemStack var78 = this.b;
            Item var170 = net.minecraft.item.Items.GLOWSTONE;
            int var146 = this.method907(var170);
            var78.setCount(var146);
         }

         if (this.s.getValue()) {
            int var6 = this.method398();
            if (var6 == 0) {
               if (!this.config13.getValue()) {
                  float var160 = this.n;
                  float var192 = this.o.getValue().intValue();
                  float var161 = var160 + var192;
                  this.n = var161;
                  var6 = 114514;
               }
            } else {
               float var147 = this.n;
               float var176 = this.o.getValue().intValue();
               float var148 = var147 + var176;
               this.n = var148;
            }

            ItemStack var89 = this.a;
            int var149 = var6;
            var89.setCount(var149);
         }

         if (this.r.getValue()) {
            ItemStack var96 = this.itemStack;
            Item var177 = net.minecraft.item.Items.REDSTONE_BLOCK;
            int var151 = this.method907(var177);
            var96.setCount(var151);
         }

         if (this.q.getValue()) {
            ItemStack var103 = this.itemStack17;
            Item var178 = net.minecraft.item.Items.ENDER_CHEST;
            int var153 = this.method907(var178);
            var103.setCount(var153);
         }

         if (this.p.getValue()) {
            ItemStack var110 = this.itemStack18;
            Item var179 = net.minecraft.item.Items.FIREWORK_ROCKET;
            int var155 = this.method907(var179);
            var110.setCount(var155);
         }

         if (this.n > 16.0F && this.o.getValue() > 16) {
            float var158 = this.n;
            float var186 = this.o.getValue() - 16;
            float var159 = var158 - var186;
            this.n = var159;
         }
      }
   }

   @Override
   public void execute59() {
   }

   @Override
   public void setValue869(DrawContext var1) {
      float var90 = this.method137();
      float var128 = this.o.getValue().intValue();
      int var92 = (int)(var90 - var128);
      this.m = var92;
      int var95 = (int)this.method363();
      this.l = var95;
      if (this.config14.getValue()) {
         ItemStack var97 = this.k;
         this.method908(var97, var1);
      }

      if (this.config15.getValue()) {
         ItemStack var99 = this.j;
         this.method908(var99, var1);
      }

      if (this.config16.getValue()) {
         ItemStack var101 = this.i;
         this.method908(var101, var1);
      }

      if (this.z.getValue()) {
         ItemStack var103 = this.h;
         this.method908(var103, var1);
      }

      if (this.y.getValue()) {
         ItemStack var105 = this.g;
         this.method908(var105, var1);
      }

      if (this.x.getValue()) {
         ItemStack var107 = this.f;
         this.method908(var107, var1);
      }

      if (this.w.getValue()) {
         ItemStack var109 = this.e;
         this.method908(var109, var1);
      }

      if (this.v.getValue()) {
         ItemStack var111 = this.d;
         this.method908(var111, var1);
      }

      if (this.u.getValue()) {
         ItemStack var113 = this.c;
         this.method908(var113, var1);
      }

      if (this.t.getValue()) {
         ItemStack var115 = this.b;
         this.method908(var115, var1);
      }

      if (this.s.getValue()) {
         ItemStack var117 = this.a;
         this.method908(var117, var1);
      }

      if (this.r.getValue()) {
         ItemStack var119 = this.itemStack;
         this.method908(var119, var1);
      }

      if (this.q.getValue()) {
         ItemStack var121 = this.itemStack17;
         this.method908(var121, var1);
      }

      if (this.p.getValue()) {
         ItemStack var123 = this.itemStack18;
         this.method908(var123, var1);
      }
   }

   @Override
   public float method366() {
      float var3 = this.n;
      float var5 = super.method366();
      return var3 + var5;
   }

   @Override
   public float method429() {
      float var4 = super.method429();
      return 16.0F + var4;
   }

   public int method906(Item var1) {
      int var4 = 0;
      Iterator var5 = MINECRAFTCLIENT.player.playerScreenHandler.slots.iterator();

      while (var5.hasNext()) {
         ItemStack var7 = ((Slot)var5.next()).getStack();
         if (var7.getItem() == var1) {
            int var22 = var4;
            int var26 = var7.getCount();
            var4 = var22 + var26;
         }
      }

      return var4;
   }

   private int method398() {
      int var3 = 0;
      Iterator var4 = MINECRAFTCLIENT.player.playerScreenHandler.slots.iterator();

      while (var4.hasNext()) {
         ItemStack var6 = ((Slot)var4.next()).getStack();
         Item var22 = var6.getItem();
         Item var27 = net.minecraft.item.Items.PISTON;
         if (var22 != var27) {
            Item var24 = var6.getItem();
            Item var28 = net.minecraft.item.Items.STICKY_PISTON;
            if (var24 == var28) {
               int var25 = var3;
               ItemStack var29 = var6;
               int var30 = var29.getCount();
               int var26 = var25 + var30;
               var3 = var26;
            }
         } else {
            int var31 = var3;
            ItemStack var33 = var6;
            int var34 = var33.getCount();
            int var32 = var31 + var34;
            var3 = var32;
         }
      }

      return Math.max(var3, 0);
   }

   private int method907(Item var1) {
      int var5 = this.method906(var1);
      if (var5 == 0) {
         if (this.config13.getValue()) {
            return var5;
         }

         float var18 = this.n;
         float var26 = this.o.getValue().intValue();
         float var19 = var18 + var26;
         this.n = var19;
         return 114514;
      } else {
         float var20 = this.n;
         float var32 = this.o.getValue().intValue();
         float var21 = var20 + var32;
         this.n = var21;
         return var5;
      }
   }

   private void method908(ItemStack var1, DrawContext var2) {
      if (var1.getCount() != 0) {
         int var25 = this.m;
         int var35 = this.o.getValue();
         int var26 = var25 + var35;
         this.m = var26;
         if (var1.getCount() == 114514) {
            int var37 = this.m;
            int var42 = this.l;
            var2.drawItem(var1, var37, var42);
         } else {
            int var39 = this.m;
            int var44 = this.l;
            var2.drawItem(var1, var39, var44);
            var2.getMatrices().push();
            var2.getMatrices().translate(0.0F, 0.0F, 200.0F);
            String var8 = String.valueOf(var1.getCount());
            String var41 = var8;
            int var48 = this.m + 17;
            int var52 = Helper12.method71(var8);
            float var50 = var48 - var52;
            float var56 = this.l + 9;
            this.method195(var2, var41, var50, var56, -1);
            var2.getMatrices().pop();
         }
      }
   }
}
