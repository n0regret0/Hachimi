package net.hachimi.client.impl.module;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.model.Data22;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.HandledScreenRenderHookEvent;
import net.hachimi.client.mixin.ContainerComponentAccessor;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.ItemsHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector2d;

public class Tooltips extends Toggle {
   private static final ItemStack[] ARRAY = new ItemStack[27];
   public static Tooltips tooltipsModule;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   public Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   private static final int INTVAL = 2;
   private static final int INTVAL13 = 20;
   private static final int INTVAL14 = 18;
   private final Vector2d vector2d;
   private int intVal;
   private int intVal15;
   private int intVal16;
   private int z;
   private int y;
   private int x;
   private float w;
   private static final int v;
   private final ObjectList<Data22> u;

   public Tooltips() {
      super("Tooltips", "Renders detailed tooltips showing items", COMBATMISCEnum.MISC);
      Boolean var102 = true;
      BooleanConfig var45 = new BooleanConfig("Shulkers", "Renders all the contents of shulkers in tooltips", var102);
      Config var23 = this.register(var45);
      this.config1 = var23;
      Boolean var106 = true;
      BooleanConfig var46 = new BooleanConfig("ShulkersIcon", "Draw the first item in the Shulker Box on the Shulker Box", var106);
      Config var25 = this.register(var46);
      this.config2 = var25;
      Boolean var110 = true;
      BooleanConfig var47 = new BooleanConfig("Multi", " ", var110, () -> this.config2.getValue());
      Config var27 = this.register(var47);
      this.config6 = var27;
      Boolean var114 = true;
      BooleanConfig var48 = new BooleanConfig("ShulkersPeek", "Peek the shulkerbox when you middle click", var114);
      Config var29 = this.register(var48);
      this.config7 = var29;
      Boolean var118 = false;
      BooleanConfig var49 = new BooleanConfig("Maps", "Renders a preview of maps in tooltips", var118);
      Config var31 = this.register(var49);
      this.config8 = var31;
      Boolean var122 = true;
      BooleanConfig var50 = new BooleanConfig("ShulkerScreen", "Renders all the contents of shulkers on screen", var122);
      Config var33 = this.register(var50);
      this.config9 = var33;
      Boolean var126 = true;
      BooleanConfig var51 = new BooleanConfig("Compact", "Compact shulkers items", var126, () -> this.config9.getValue());
      Config var35 = this.register(var51);
      this.config10 = var35;
      Boolean var130 = true;
      BooleanConfig var52 = new BooleanConfig("AllowRightSide", "When the left side is full, render on the right side", var130, () -> this.config9.getValue());
      Config var37 = this.register(var52);
      this.config11 = var37;
      Boolean var134 = true;
      BooleanConfig var53 = new BooleanConfig("Tooltips", "Render item info when you hovering", var134, () -> this.config9.getValue());
      Config var39 = this.register(var53);
      this.config12 = var39;
      Vector2d var40 = new Vector2d();
      this.vector2d = var40;
      ObjectArrayList var41 = new ObjectArrayList();
      ObjectList var42 = ObjectLists.synchronize(var41);
      this.u = var42;
      tooltipsModule = this;
   }

   public static Tooltips getTooltipsModule1347() {
      return tooltipsModule;
   }

   public boolean isFlag87() {
      boolean var8;
      if (this.isFlag84() && this.config9.getValue()) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public boolean isFlag415() {
      return this.config2.getValue();
   }

   public boolean isFlag764() {
      return this.config7.getValue();
   }

   public void method1348(DrawContext var1, ItemStack var2, int var3, int var4) {
      if (this.isFlag84() && this.isFlag415()) {
         Item var14 = var2.getItem();
         if (var14 instanceof BlockItem) {
            if (!(((BlockItem)var14).getBlock() instanceof ShulkerBoxBlock)) {
               return;
            }

            ComponentMap var16 = var2.getComponents();
            ComponentMap var47 = var16;
            ComponentType var6 = DataComponentTypes.CONTAINER;
            if (var47.contains(var6)) {
               ComponentMap var49 = var16;
               ComponentType<ContainerComponent> var115 = DataComponentTypes.CONTAINER;
               ContainerComponent var17 = var49.get(var115);
               if (var17 == null) {
                  return;
               }

               DefaultedList<ItemStack> var18 = ((ContainerComponentAccessor)(Object)var17).getStacks();
               ArrayList var56 = new ArrayList();
               ArrayList var19 = var56;
               int var20 = 0;

               for (ItemStack var22 : var18) {
                  if (!var22.isEmpty()) {
                     if (!this.config6.getValue()) {
                        var1.getMatrices().push();
                        var1.getMatrices().scale(0.5F, 0.5F, 1.0F);
                        var1.getMatrices().translate(0.0F, 0.0F, 100.0F);
                        ItemStack var128 = var22;
                        int var137 = var3 * 2 + 17;
                        int var146 = var4 * 2 + 15;
                        var1.drawItem(var128, var137, var146);
                        var1.getMatrices().pop();
                        return;
                     }

                     Item var23 = var22.getItem();
                     ArrayList var74 = var19;
                     Item var116 = var23;
                     if (!var74.contains(var116)) {
                        if (++var20 == 5) {
                           return;
                        }

                        var1.getMatrices().push();
                        MatrixStack var24 = var1.getMatrices();
                        double var104;
                        if (var20 % 2 == 1) {
                           var104 = 0.5;
                        } else {
                           var104 = 8.5;
                        }

                        double var25 = var104;
                        double var84 = var3;
                        double var7 = var25;
                        double var27 = var84 + var7;
                        double var102;
                        if (var20 <= 2) {
                           var102 = -0.5;
                        } else {
                           var102 = 7.5;
                        }

                        double var29 = var102;
                        double var90 = var4;
                        double var129 = var29;
                        double var31 = var90 + var129;
                        MatrixStack var94 = var24;
                        double var121 = var27;
                        double var9 = var31;
                        var94.translate(var121, var9, 100.0);
                        var1.getMatrices().scale(0.5F, 0.5F, 1.0F);
                        ItemStack var124 = var22;
                        var1.drawItem(var124, 0, 0);
                        var1.getMatrices().pop();
                        ArrayList var100 = var19;
                        Item var125 = var23;
                        boolean var101 = var100.add(var125);
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onHandledScreenRenderHookEvent(HandledScreenRenderHookEvent var1) {
      ItemStack var18 = var1.getItemStack370();
      if (!var18.isEmpty()) {
         label52: {
            int var450;
            label46: {
               if (this.config1.getValue()) {
                  if (ItemsHelper.method499(var18)) {
                     ItemStack var125 = var18;
                     ItemStack[] var202 = ARRAY;
                     ItemsHelper.method500(var125, var202);
                     var1.cancel();
                     var1.drawContext.getMatrices().push();
                     var1.drawContext.getMatrices().translate(0.0F, 0.0F, 600.0F);
                     MatrixStack var135 = var1.drawContext.getMatrices();
                     double var208 = var1.method76() + 8.0;
                     double var335 = var1.method77() - 21.0;
                     int var445 = Settings.getSettingsModule836().method626(170);
                     Helper12.method181(var135, var208, var335, 150.0, 13.0, var445);
                     double var140 = var1.method76() + 8.0;
                     double var273 = var1.method77() - 21.0;
                     double var381 = var1.method76() + 158.0;
                     double var426 = var1.method77() - 8.0;
                     Helper12.method193(var140, var273, var381, var426);
                     DrawContext var143 = var1.getDrawContext386();
                     String var212 = var18.getName().getString();
                     float var278 = var1.method76() + 11.0F;
                     float var341 = var1.method77() - 18.0F;
                     Helper12.method195(var143, var212, var278, var341, -1);
                     Helper12.execute51();
                     MatrixStack var146 = var1.drawContext.getMatrices();
                     double var217 = var1.method76() + 8.0;
                     double var348 = var1.method77() - 8.0;
                     Helper12.method181(var146, var217, var348, 150.0, 55.0, 1996488704);
                     var450 = 0;
                     break label46;
                  }

                  Item var20 = var18.getItem();
                  if (var20 instanceof BlockItem) {
                     if (!(((BlockItem)var20).getBlock() instanceof ShulkerBoxBlock)) {
                        Tooltips var454 = this;
                        Config var455 = var454.config8;
                        Object var456 = var455.getValue();
                        Boolean var457 = (Boolean)var456;
                        boolean var458 = var457;
                        if (!var458) {
                           return;
                        }
                        break label52;
                     }

                     ItemStack var41 = var18;
                     ItemStack[] var3 = ARRAY;
                     ItemsHelper.method500(var41, var3);
                     var1.cancel();
                     var1.drawContext.getMatrices().push();
                     var1.drawContext.getMatrices().translate(0.0F, 0.0F, 600.0F);
                     MatrixStack var51 = var1.drawContext.getMatrices();
                     double var153 = var1.method76() + 8.0;
                     double var285 = var1.method77() - 21.0;
                     int var440 = Settings.getSettingsModule836().method626(170);
                     Helper12.method181(var51, var153, var285, 150.0, 13.0, var440);
                     double var56 = var1.method76() + 8.0;
                     double var225 = var1.method77() - 21.0;
                     double var354 = var1.method76() + 158.0;
                     double var409 = var1.method77() - 8.0;
                     Helper12.method193(var56, var225, var354, var409);
                     DrawContext var59 = var1.getDrawContext386();
                     String var157 = var18.getName().getString();
                     float var230 = var1.method76() + 11.0F;
                     float var291 = var1.method77() - 18.0F;
                     Helper12.method195(var59, var157, var230, var291, -1);
                     Helper12.execute51();
                     MatrixStack var62 = var1.drawContext.getMatrices();
                     double var162 = var1.method76() + 8.0;
                     double var298 = var1.method77() - 8.0;
                     Helper12.method181(var62, var162, var298, 150.0, 55.0, 1996488704);
                     DrawContext var65 = var1.drawContext;
                     ItemStack var165 = ARRAY[0];
                     int var234 = var1.method76() + 9;
                     int var303 = var1.method77() - 5;
                     var65.drawItem(var165, var234, var303);
                     DrawContext var67 = var1.drawContext;
                     TextRenderer var167 = MINECRAFTCLIENT.textRenderer;
                     ItemStack var236 = ARRAY[0];
                     int var307 = var1.method76() + 9;
                     int var362 = var1.method77() - 5;
                     var67.drawItemInSlot(var167, var236, var307, var362);
                     var450 = 0 + 1;
                     break label46;
                  }
               }

               Tooltips var84 = this;
               Config var85 = var84.config8;
               Object var86 = var85.getValue();
               Boolean var87 = (Boolean)var86;
               boolean var88 = var87;
               if (!var88) {
                  return;
               }
               break label52;
            }

            while (true) {
               int var68 = var450;
               int var169 = ARRAY.length;
               if (var68 >= var169) {
                  var1.drawContext.getMatrices().pop();
                  return;
               }

               int var70 = var1.method76();
               int var172 = var450 % 9 * 16;
               int var451 = var70 + var172 + 9;
               int var74 = var1.method77();
               int var176 = var450 / 9 * 16;
               int var453 = var74 + var176 - 5;
               DrawContext var78 = var1.drawContext;
               ItemStack[] var178 = ARRAY;
               int var241 = var450;
               ItemStack var179 = var178[var241];
               int var242 = var451;
               int var308 = var453;
               var78.drawItem(var179, var242, var308);
               DrawContext var80 = var1.drawContext;
               TextRenderer var181 = MINECRAFTCLIENT.textRenderer;
               ItemStack[] var243 = ARRAY;
               int var309 = var450;
               ItemStack var244 = var243[var309];
               int var310 = var451;
               int var363 = var453;
               var80.drawItemInSlot(var181, var244, var310, var363);
               var450 += 1;
            }
         }

         if (var18.getItem() instanceof FilledMapItem) {
            var1.cancel();
            var1.drawContext.getMatrices().push();
            var1.drawContext.getMatrices().translate(0.0F, 0.0F, 600.0F);
            MatrixStack var101 = var1.drawContext.getMatrices();
            double var187 = var1.method76() + 8.0;
            double var318 = var1.method77() - 21.0;
            int var443 = Settings.getSettingsModule836().method626(170);
            Helper12.method181(var101, var187, var318, 128.0, 13.0, var443);
            double var106 = var1.method76() + 8.0;
            double var252 = var1.method77() - 21.0;
            double var370 = var1.method76() + 132.0;
            double var417 = var1.method77() - 8.0;
            Helper12.method193(var106, var252, var370, var417);
            DrawContext var109 = var1.getDrawContext386();
            String var191 = var18.getName().getString();
            float var257 = var1.method76() + 11.0F;
            float var324 = var1.method77() - 18.0F;
            Helper12.method195(var109, var191, var257, var324, -1);
            Helper12.execute51();
            MatrixStack var112 = var1.getDrawContext386().getMatrices();
            float var195 = var1.method76() + 8.0F;
            float var262 = var1.method77() - 8.0F;
            var112.translate(var195, var262, 0.0F);
            ItemStack var113 = var18;
            ComponentType<MapIdComponent> var196 = DataComponentTypes.MAP_ID;
            MapIdComponent var449 = var113.get(var196);
            MapIdComponent var116 = var449;
            ClientWorld var198 = MINECRAFTCLIENT.world;
            MapState var452 = FilledMapItem.getMapState(var116, var198);
            if (var452 != null) {
               MapRenderer var121 = MINECRAFTCLIENT.gameRenderer.getMapRenderer();
               MatrixStack var201 = var1.getDrawContext386().getMatrices();
               Immediate var265 = var1.getDrawContext386().getVertexConsumers();
               MapIdComponent var327 = var449;
               MapState var374 = var452;
               var121.draw(var201, var265, var327, var374, true, 1);
            }

            var1.drawContext.getMatrices().pop();
         }
      }
   }

   public void method1350(DrawContext var1, double var2, double var4) {
      this.w = 1.0F;
      this.y = 2;
      int var65;
      if (this.config11.getValue()) {
         var65 = 2;
      } else {
         int var97 = this.intVal15;
         var65 = 2 + var97;
      }

      int var68 = var65 + 9;
      this.x = var68;
      var1.getMatrices().push();
      MatrixStack var26 = var1.getMatrices();
      float var70 = this.w;
      float var99 = this.w;
      var26.scale(var70, var99, 1.0F);
      ObjectListIterator var13 = this.getObjectList1361().iterator();

      while (var13.hasNext()) {
         Data22 var14 = (Data22)var13.next();
         Data22 var71 = var14;
         this.setValue1358(var71);
         float var38 = this.x;
         float var74 = var1.getScaledWindowHeight();
         float var101 = this.w;
         float var75 = var74 / var101;
         if (var38 >= var75) {
            if (this.config11.getValue()) {
               int var103 = this.intVal15;
               int var78 = 2 + var103 + 9;
               this.x = var78;

               while (true) {
                  float var80 = this.w;
                  float var15 = 20.0F * var80;
                  float var83 = var1.getScaledWindowWidth();
                  float var107 = this.z;
                  float var116 = var15;
                  float var108 = var107 * var116;
                  float var85 = var83 - var108 - 2.0F;
                  float var111 = this.w;
                  int var87 = (int)(var85 / var111);
                  this.y = var87;
                  Data22 var112 = var14;
                  this.method1351(var1, var112, var2, var4);
                  if (!var13.hasNext()) {
                     DrawContext var52 = var1;
                     var52.draw();
                     DrawContext var53 = var1;
                     MatrixStack var54 = var53.getMatrices();
                     var54.pop();
                     Tooltips var55 = this;
                     Tooltips var89 = this;
                     int var90 = var89.x;
                     Tooltips var113 = this;
                     int var114 = var113.intVal15;
                     int var91 = var90 - var114;
                     var55.intVal = var91;
                     Tooltips var56 = this;
                     Vector2d var57 = var56.vector2d;
                     double var92 = 0.0;
                     Vector2d var58 = var57.set(var92);
                     return;
                  }

                  var14 = (Data22)var13.next();
                  Data22 var94 = var14;
                  this.setValue1358(var94);
               }
            }

            Tooltips var63 = this;
            DrawContext var95 = var1;
            Data22 var115 = var14;
            double var119 = var2;
            double var121 = var4;
            var63.method1351(var95, var115, var119, var121);
         } else {
            Tooltips var130 = this;
            DrawContext var135 = var1;
            Data22 var138 = var14;
            double var139 = var2;
            double var140 = var4;
            var130.method1351(var135, var138, var139, var140);
         }
      }

      DrawContext var123 = var1;
      var123.draw();
      DrawContext var124 = var1;
      MatrixStack var125 = var124.getMatrices();
      var125.pop();
      Tooltips var126 = this;
      Tooltips var131 = this;
      int var132 = var131.x;
      Tooltips var136 = this;
      int var137 = var136.intVal15;
      int var133 = var132 - var137;
      var126.intVal = var133;
      Tooltips var127 = this;
      Vector2d var128 = var127.vector2d;
      double var134 = 0.0;
      Vector2d var129 = var128.set(var134);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void method1351(DrawContext var1, Data22 var2, double var3, double var5) {
      int var14 = this.z * 18;
      int var15 = this.intVal16 * 20;
      int var29 = var14;
      int var121 = this.z;
      int var89 = 2 * var121;
      int var16 = var29 + var89;
      int var17 = this.y;
      int var18 = this.x;
      int var19 = 0;
      float var38 = this.x;
      float var91 = this.w;
      float var39 = var38 * var91;
      float var94 = var1.getScaledWindowHeight();
      if (var39 < var94) {
         label64: {
            label68: {
               int var122 = var17;
               int var10 = var18;
               int var11 = var16;
               int var160 = var2.intVal();
               this.method1356(var1, var122, var10, var11, var160);
               String var99 = var2.itemStack().getName().getString();
               float var124 = var17;
               float var140 = var18 - 9;
               Helper12.method195(var1, var99, var124, var140, -1);
               Iterator var20 = var2.list().iterator();
               if (var20.hasNext()) {
                  ItemStack var21 = (ItemStack)var20.next();
                  if (var2.flag() && var21.isEmpty()) {
                     Data22 var171 = var2;
                     boolean var173 = var171.flag();
                     if (!var173) {
                        break label64;
                     }
                     break label68;
                  }

                  label60:
                  while (true) {
                     int var67 = var17;
                     int var109 = var19;
                     byte var132 = 9;
                     int var110 = var109 % var132;
                     byte var133 = 20;
                     int var111 = var110 * var133;
                     int var68 = var67 + var111;
                     byte var112 = 2;
                     int var69 = var68 + var112;
                     int var22 = var69;
                     int var70 = var18;
                     int var113 = var19;
                     byte var134 = 9;
                     int var114 = var113 / var134;
                     byte var135 = 18;
                     int var115 = var114 * var135;
                     int var71 = var70 + var115;
                     byte var116 = 2;
                     int var72 = var71 + var116;
                     int var23 = var72;
                     Tooltips var73 = this;
                     DrawContext var117 = var1;
                     ItemStack var136 = var21;
                     int var151 = var22;
                     int var159 = var23;
                     var73.method1354(var117, var136, var151, var159);
                     Tooltips var74 = this;
                     double var118 = var3;
                     double var152 = var5;
                     int var163 = var22;
                     int var167 = var23;
                     boolean var75 = var74.method1360(var118, var152, var163, var167);
                     if (var75) {
                        ItemStack var137 = var21;
                        this.method1355(var1, var137, var3, var5);
                     }

                     while (true) {
                        var19++;
                        if (!var20.hasNext()) {
                           break label60;
                        }

                        var21 = (ItemStack)var20.next();
                        if (var2.flag()) {
                           if (var21.isEmpty()) {
                              int var86 = var19;
                              if (var86 != 0) {
                                 break label64;
                              }

                              Data22 var55 = var2;
                              boolean var56 = var55.flag();
                              if (!var56) {
                                 break label64;
                              }
                              break label68;
                           }
                           break;
                        }

                        var67 = var17;
                        var109 = var19;
                        var132 = 9;
                        var110 = var109 % var132;
                        var133 = 20;
                        var111 = var110 * var133;
                        var68 = var67 + var111;
                        var112 = 2;
                        var69 = var68 + var112;
                        var22 = var69;
                        var70 = var18;
                        var113 = var19;
                        var134 = 9;
                        var114 = var113 / var134;
                        var135 = 18;
                        var115 = var114 * var135;
                        var71 = var70 + var115;
                        var116 = 2;
                        var72 = var71 + var116;
                        var23 = var72;
                        var73 = this;
                        var117 = var1;
                        var136 = var21;
                        var151 = var22;
                        var159 = var23;
                        var73.method1354(var117, var136, var151, var159);
                        var74 = this;
                        var118 = var3;
                        var152 = var5;
                        var163 = var22;
                        var167 = var23;
                        var75 = var74.method1360(var118, var152, var163, var167);
                        if (var75) {
                           ItemStack var199 = var21;
                           this.method1355(var1, var199, var3, var5);
                        }
                     }
                  }
               }

               int var183 = var19;
               if (var183 != 0) {
                  break label64;
               }

               Data22 var170 = var2;
               boolean var172 = var170.flag();
               if (!var172) {
                  break label64;
               }
            }

            ItemStack var101 = var2.itemStack();
            int var126 = var17 + 2;
            int var144 = this.x + 2;
            var1.drawItem(var101, var126, var144);
         }

         if (this.vector2d.lengthSquared() != 0.0) {
            double var104 = this.vector2d.x;
            double var147 = this.vector2d.y;
            float var162 = var16;
            float var166 = var15;
            if (this.method1359(var104, var147, var162, var166)) {
               this.setValue1357(var2);
            }
         }
      }

      int var107 = this.x;
      int var131 = var15 + 2 + 10;
      int var108 = var107 + var131;
      this.x = var108;
   }

   public void method1352(double var1, double var3, int var5) {
      if (var5 == 0) {
         Vector2d var13 = this.vector2d.set(var1, var3);
      }
   }

   public void method1353(Slot var1, double var2) {
      if (var2 != 0.0) {
         if (var1 != null) {
            ItemStack var17 = var1.getStack();
            Item var6 = Items.BUNDLE;
            if (var17.isOf(var6)) {
               return;
            }

            Tooltips var19 = this;
            int var20 = var19.intVal;
            int var21 = -var20;
            float var22 = var21;
            MinecraftClient var26 = MINECRAFTCLIENT;
            Window var27 = var26.getWindow();
            int var28 = var27.getScaledHeight();
            float var29 = var28;
            Tooltips var41 = this;
            float var42 = var41.w;
            float var30 = var29 / var42;
            float var23 = var22 + var30;
            float var31 = 0.0F;
            float var24 = Math.min(var23, var31);
            float var13 = var24;
            Tooltips var25 = this;
            Tooltips var32 = this;
            int var33 = var32.intVal15;
            double var34 = var33;
            double var9 = var2;
            double var43 = Math.ceil(var9);
            double var11 = 10.0;
            double var45 = var43 * var11;
            double var36 = var34 + var45;
            float var47 = var13;
            double var48 = var47;
            double var50 = 0.0;
            double var38 = MathHelper.clamp(var36, var48, var50);
            int var40 = (int)var38;
            var25.intVal15 = var40;
         } else {
            Tooltips var55 = this;
            int var56 = var55.intVal;
            int var57 = -var56;
            float var58 = var57;
            MinecraftClient var62 = MINECRAFTCLIENT;
            Window var63 = var62.getWindow();
            int var64 = var63.getScaledHeight();
            float var65 = var64;
            Tooltips var74 = this;
            float var75 = var74.w;
            float var66 = var65 / var75;
            float var59 = var58 + var66;
            float var67 = 0.0F;
            float var60 = Math.min(var59, var67);
            float var54 = var60;
            Tooltips var61 = this;
            Tooltips var68 = this;
            int var69 = var68.intVal15;
            double var70 = var69;
            double var52 = var2;
            double var76 = Math.ceil(var52);
            double var53 = 10.0;
            double var77 = var76 * var53;
            double var71 = var70 + var77;
            float var78 = var54;
            double var79 = var78;
            double var80 = 0.0;
            double var72 = MathHelper.clamp(var71, var79, var80);
            int var73 = (int)var72;
            var61.intVal15 = var73;
         }
      }
   }

   private void method1354(DrawContext var1, ItemStack var2, int var3, int var4) {
      var1.drawItem(var2, var3, var4);
      if (var2.getCount() > 999) {
         Object[] var24 = new Object[1];
         Float var37 = var2.getCount() / 1000.0F;
         var24[0] = var37;
         String var11 = "%.1fk".formatted(var24);
         TextRenderer var26 = MINECRAFTCLIENT.textRenderer;
         String var39 = var11;
         var1.drawItemInSlot(var26, var2, var3, var4, var39);
      } else {
         TextRenderer var21 = MINECRAFTCLIENT.textRenderer;
         var1.drawItemInSlot(var21, var2, var3, var4);
      }
   }

   private void method1355(DrawContext var1, ItemStack var2, double var3, double var5) {
      if (this.config12.getValue() && !var2.isEmpty()) {
         float var29 = this.w;
         float var13 = 1.0F / var29;
         var1.getMatrices().push();
         MatrixStack var25 = var1.getMatrices();
         float var30 = var13;
         float var9 = var13;
         var25.scale(var30, var9, 1.0F);
         TextRenderer var32 = MINECRAFTCLIENT.textRenderer;
         int var36 = (int)var3;
         int var37 = (int)var5;
         var1.drawItemTooltip(var32, var2, var36, var37);
         var1.getMatrices().pop();
      }
   }

   private void method1356(DrawContext var1, int var2, int var3, int var4, int var5) {
      int var17 = var2 + var4;
      int var27 = this.intVal16 * 18;
      int var23 = var3 + var27 + 4;
      int var29 = v;
      var1.fill(var2, var3, var17, var23, var29);
      int var16 = var3 - 11;
      int var20 = var2 + var4;
      var1.fill(var2, var16, var20, var3, var5);
   }

   private void setValue1357(Data22 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.interactionManager != null) {
         int var8 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
         ClientPlayerInteractionManager var17 = MINECRAFTCLIENT.interactionManager;
         int var3 = var8;
         int var23 = var1.method1366();
         SlotActionType var6 = SlotActionType.PICKUP;
         ClientPlayerEntity var24 = MINECRAFTCLIENT.player;
         var17.clickSlot(var3, var23, 0, var6, var24);
         Vector2d var20 = this.vector2d.set(0.0);
      }
   }

   private void setValue1358(Data22 var1) {
      int var6 = var1.list().size();
      if (var1.flag()) {
         int var37 = 0;
         Iterator var7 = var1.list().iterator();

         while (var7.hasNext() && !((ItemStack)var7.next()).isEmpty()) {
            var37++;
         }

         int var3 = var37;
         var6 = Math.max(1, var3);
      }

      int var33 = (int)Math.ceil(var6 / 9.0F);
      this.intVal16 = var33;
      int var35 = MathHelper.clamp(var6, 1, 9);
      this.z = var35;
   }

   private boolean method1359(double var1, double var3, float var5, float var6) {
      double var31 = this.w;
      double var58 = var1 / var31;
      double var35 = this.w;
      double var60 = var3 / var35;
      double var17 = var58;
      double var39 = this.y;
      boolean var29;
      if (var17 >= var39) {
         double var20 = var58;
         double var45 = this.y + var5;
         if (var20 <= var45) {
            double var23 = var60;
            double var49 = this.x;
            if (var23 >= var49) {
               double var26 = var60;
               double var55 = this.x + var6;
               if (var26 <= var55) {
                  var29 = true;
                  return var29;
               }
            }
         }

         var29 = false;
      } else {
         var29 = false;
      }

      return var29;
   }

   private boolean method1360(double var1, double var3, int var5, int var6) {
      double var31 = this.w;
      double var52 = var1 / var31;
      double var35 = this.w;
      double var54 = var3 / var35;
      double var17 = var52;
      double var38 = var5;
      if (var17 >= var38) {
         double var20 = var52;
         double var42 = var5 + 20;
         if (var20 <= var42) {
            double var23 = var54;
            double var45 = var6;
            if (var23 >= var45) {
               double var26 = var54;
               double var49 = var6 + 18;
               boolean var29;
               if (var26 <= var49) {
                  var29 = true;
               } else {
                  var29 = false;
               }

               return var29;
            }
         }
      }

      return false;
   }

   public void execute59() {
      if (MINECRAFTCLIENT.currentScreen instanceof HandledScreen var4) {
         this.u.clear();

         for (Slot var6 : var4.getScreenHandler().slots) {
            ItemStack var25 = var6.getStack();
            int var31 = var6.id;
            Data22 var7 = Data22.method1362(var25, var31);
            if (var7 != null) {
               ObjectList var29 = this.u;
               Data22 var32 = var7;
               boolean var30 = var29.add(var32);
            }
         }
      }
   }

   public ObjectList<Data22> getObjectList1361() {
      return this.u;
   }

   static {
      Color var6 = new Color(0, 0, 0, 100);
      v = var6.getRGB();
   }
}
