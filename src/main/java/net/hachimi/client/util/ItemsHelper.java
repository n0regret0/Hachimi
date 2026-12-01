package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Arrays;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.mixin.ContainerComponentAccessor;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.BookScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.gui.screen.ingame.BookScreen.Contents;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;

public class ItemsHelper extends ShulkerBoxScreen implements Interface30 {
   private final Identifier identifier;
   private final ItemStack[] array;
   private final ItemStack itemStack;

   public ItemsHelper(ItemStack var1, ItemStack[] var2) {
      super(new ShulkerBoxScreenHandler(Hachimi.isMouseTweaksPresent() ? 999 : 0, MINECRAFTCLIENT.player.getInventory(), new SimpleInventory(var2)), MINECRAFTCLIENT.player.getInventory(), var1.getName());
      Identifier var14 = Identifier.of("textures/gui/container/shulker_box.png");
      this.identifier = var14;
      this.array = var2;
      this.itemStack = var1;
   }

   public static Color method497(ItemStack var0) {
      Item var3 = var0.getItem();
      if (var3 instanceof BlockItem) {
         Block var5 = ((BlockItem)var3).getBlock();
         if (var5 instanceof ShulkerBoxBlock) {
            DyeColor var7 = ((ShulkerBoxBlock)var5).getColor();
            if (var7 == null) {
               return Color.WHITE;
            }

            int var25 = var7.getEntityColor();
            return new Color(var25);
         } else {
            return Color.WHITE;
         }
      } else {
         return Color.WHITE;
      }
   }

   public static boolean method498(ItemStack var0, ItemStack[] var1) {
      if (!method499(var0)) {
         Item var6 = var0.getItem();
         if (var6 instanceof BlockItem) {
            if (!(((BlockItem)var6).getBlock() instanceof ShulkerBoxBlock)) {
               return false;
            }

            ItemStack var26 = var0;
            ItemStack[] var23 = var1;
            method500(var26, var23);
            MinecraftClient var27 = MINECRAFTCLIENT;
            ItemStack var24 = var0;
            ItemStack[] var25 = var1;
            ItemsHelper var28 = new ItemsHelper(var24, var25);
            var27.setScreen(var28);
            return true;
         } else {
            return false;
         }
      } else {
         ItemStack var19 = var0;
         ItemStack[] var3 = var1;
         method500(var19, var3);
         MinecraftClient var20 = MINECRAFTCLIENT;
         ItemStack var4 = var0;
         ItemStack[] var5 = var1;
         ItemsHelper var22 = new ItemsHelper(var4, var5);
         var20.setScreen(var22);
         return true;
      }
   }

   public static boolean method499(ItemStack var0) {
      ComponentType<ContainerComponent> var2 = DataComponentTypes.CONTAINER;
      ContainerComponent var5 = var0.get(var2);
      NbtCompound var6;
      if (var5 != null) {
         if (!((ContainerComponentAccessor)(Object)var5).getStacks().isEmpty()) {
            return true;
         }

         ItemStack var14 = var0;
         ComponentType var23 = DataComponentTypes.BLOCK_ENTITY_DATA;
         NbtComponent var3 = NbtComponent.DEFAULT;
         Object var15 = var14.getOrDefault(var23, var3);
         NbtComponent var16 = (NbtComponent)var15;
         NbtCompound var17 = var16.getNbt();
         var6 = var17;
         NbtCompound var18 = var6;
         if (var18 == null) {
            return false;
         }
      } else {
         ItemStack var25 = var0;
         ComponentType var30 = DataComponentTypes.BLOCK_ENTITY_DATA;
         NbtComponent var24 = NbtComponent.DEFAULT;
         Object var26 = var25.getOrDefault(var30, var24);
         NbtComponent var27 = (NbtComponent)var26;
         NbtCompound var28 = var27.getNbt();
         var6 = var28;
         NbtCompound var29 = var6;
         if (var29 == null) {
            return false;
         }
      }

      return var6.contains("Items", 9);
   }

   public static void method500(ItemStack var0, ItemStack[] var1) {
      ItemStack var3 = ItemStack.EMPTY;
      Arrays.fill(var1, var3);
      ComponentMap var7 = var0.getComponents();
      ComponentMap var14 = var7;
      ComponentType var50 = DataComponentTypes.CONTAINER;
      if (var14.contains(var50)) {
         ComponentMap var39 = var7;
         ComponentType<ContainerComponent> var65 = DataComponentTypes.CONTAINER;
         ContainerComponent var85 = var39.get(var65);
         if (var85 != null) {
            DefaultedList var86 = ((ContainerComponentAccessor)(Object)var85).getStacks();
            int var87 = 0;

            while (true) {
               int var47 = var87;
               int var67 = var86.size();
               if (var47 >= var67) {
                  break;
               }

               int var48 = var87;
               int var69 = var1.length;
               if (var48 < var69) {
                  int var70 = var87;
                  DefaultedList var77 = var86;
                  int var84 = var87;
                  ItemStack var79 = (ItemStack)var77.get(var84);
                  var1[var70] = var79;
               }

               var87++;
            }
         }
      } else {
         ComponentMap var16 = var7;
         ComponentType var51 = DataComponentTypes.BLOCK_ENTITY_DATA;
         if (var16.contains(var51)) {
            ComponentMap var18 = var7;
            ComponentType<NbtComponent> var52 = DataComponentTypes.BLOCK_ENTITY_DATA;
            NbtComponent var8 = var18.get(var52);
            if (var8 != null && var8.contains("Items")) {
               NbtList var9 = (NbtList)var8.getNbt().get("Items");
               if (var9 != null) {
                  int var10 = 0;

                  while (true) {
                     int var30 = var10;
                     int var58 = var9.size();
                     if (var30 >= var58) {
                        break;
                     }

                     NbtList var31 = var9;
                     int var59 = var10;
                     byte var11 = var31.getCompound(var59).getByte("Slot");
                     if (var11 >= 0) {
                        byte var35 = var11;
                        int var63 = var1.length;
                        if (var35 < var63 && MINECRAFTCLIENT.player != null) {
                           byte var64 = var11;
                           DynamicRegistryManager var75 = MINECRAFTCLIENT.player.getRegistryManager();
                           NbtList var82 = var9;
                           int var6 = var10;
                           NbtCompound var83 = var82.getCompound(var6);
                           ItemStack var76 = ItemStack.fromNbtOrEmpty(var75, var83);
                           var1[var64] = var76;
                        }
                     }

                     var10++;
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 2 && this.focusedSlot != null) {
         if (this.focusedSlot.getStack().isEmpty()) {
            return true;
         }

         if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.currentScreenHandler.getCursorStack().isEmpty()) {
            ItemStack var9 = this.focusedSlot.getStack();
            if (method499(var9)) {
               ItemStack var53 = this.focusedSlot.getStack();
               ItemStack[] var62 = this.array;
               return method498(var53, var62);
            }

            label45: {
               Item var10 = var9.getItem();
               if (var10 instanceof BlockItem) {
                  if (((BlockItem)var10).getBlock() instanceof ShulkerBoxBlock) {
                     ItemStack var41 = this.focusedSlot.getStack();
                     ItemStack[] var57 = this.array;
                     return method498(var41, var57);
                  }

                  ItemStack var43 = var9;
                  ComponentType var58 = DataComponentTypes.WRITTEN_BOOK_CONTENT;
                  Object var44 = var43.get(var58);
                  if (var44 != null) {
                     break label45;
                  }
               } else {
                  ItemStack var65 = var9;
                  ComponentType var69 = DataComponentTypes.WRITTEN_BOOK_CONTENT;
                  Object var66 = var65.get(var69);
                  if (var66 != null) {
                     break label45;
                  }
               }

               ItemStack var45 = var9;
               ComponentType var59 = DataComponentTypes.WRITABLE_BOOK_CONTENT;
               if (var45.get(var59) == null) {
                  return true;
               }

               ItemsHelper var48 = this;
               var48.close();
               MinecraftClient var49 = MINECRAFTCLIENT;
               ItemStack var8 = var9;
               Contents var63 = Contents.create(var8);
               BookScreen var60 = new BookScreen(var63);
               var49.setScreen(var60);
               return true;
            }

            ItemsHelper var67 = this;
            var67.close();
            MinecraftClient var68 = MINECRAFTCLIENT;
            ItemStack var64 = var9;
            Contents var71 = Contents.create(var64);
            BookScreen var70 = new BookScreen(var71);
            var68.setScreen(var70);
            return true;
         }
      }

      return true;
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (var1 != 256) {
         if (!MINECRAFTCLIENT.options.inventoryKey.matchesKey(var1, var2)) {
            return false;
         }

         ItemsHelper var14 = this;
         var14.close();
         return true;
      } else {
         ItemsHelper var12 = this;
         var12.close();
         return true;
      }
   }

   @Override
   public boolean keyReleased(int var1, int var2, int var3) {
      if (var1 == 256) {
         this.close();
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void drawBackground(DrawContext var1, float var2, int var3, int var4) {
      Color var13 = method497(this.itemStack);
      RenderSystem.setShader(GameRenderer::getPositionTexProgram);
      float var22 = var13.getRed() / 255.0F;
      float var36 = var13.getGreen() / 255.0F;
      float var49 = var13.getBlue() / 255.0F;
      float var55 = var13.getAlpha() / 255.0F;
      RenderSystem.setShaderColor(var22, var36, var49, var55);
      int var24 = this.width;
      int var38 = this.backgroundWidth;
      int var14 = (var24 - var38) / 2;
      int var28 = this.height;
      int var41 = this.backgroundHeight;
      int var15 = (var28 - var41) / 2;
      Identifier var44 = this.identifier;
      int var50 = var14;
      int var56 = var15;
      int var59 = this.backgroundWidth;
      int var60 = this.backgroundHeight;
      var1.drawTexture(var44, var50, var56, 0, 0, var59, var60);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
