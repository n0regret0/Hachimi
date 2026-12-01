package net.hachimi.client.impl.module;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.IDLEPLACINGEnum;
import net.hachimi.client.api.enums.NoneEarlyEnum;
import net.hachimi.client.api.model.Data25;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper4;
import net.hachimi.client.util.Helper5;
import net.hachimi.client.util.Helper64;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class ChestStealer extends Toggle {
   private static ChestStealer chestStealerModule;
   Config<Boolean> config1;
   Config<NoneEarlyEnum> config2;
   Config<Boolean> config6;
   Config<List<Item>> config7;
   Config<Float> config8;
   Config<Integer> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Integer> config13;
   Config<Integer> config14;
   Config<Boolean> config15;
   private final Map<Integer, Helper5> map;
   private final Deque<Data25> deque;
   private boolean flag;
   private boolean flag16;
   private long longVal;
   private IDLEPLACINGEnum z;
   private BlockPos y;
   private int x;

   public ChestStealer() {
      super("ChestStealer", "Automatically gears from shulker boxes using the loaded kit", COMBATMISCEnum.PLAYER);
      Boolean var143 = false;
      BooleanConfig var68 = new BooleanConfig("Kit", "Stealing items according to the kit", var143);
      Config var34 = this.register(var68);
      this.config1 = var34;
      NoneEarlyEnum var146 = NoneEarlyEnum.None;
      NoneEarlyEnum[] var188 = NoneEarlyEnum.values();
      EnumConfig var69 = new EnumConfig<>("Sort", "Sort your inventory", var146, var188, () -> this.config1.getValue());
      Config var36 = this.register(var69);
      this.config2 = var36;
      Boolean var150 = true;
      BooleanConfig var70 = new BooleanConfig("PutIn", "Put items in chests according to the kit", var150, () -> this.config1.getValue());
      Config var38 = this.register(var70);
      this.config6 = var38;
      Item[] var154 = new Item[1];
      Item var10 = Items.SHULKER_BOX;
      var154[0] = var10;
      ItemListConfig var71 = new ItemListConfig("Items", "Items to steal", var154);
      Config var40 = this.register(var71);
      this.config7 = var40;
      Float var158 = 0.0F;
      Float var195 = 0.15F;
      Float var212 = 2.0F;
      NumberConfig var72 = new NumberConfig<>("Delay", "The item steal delay", var158, var195, var212);
      Config var42 = this.register(var72);
      this.config8 = var42;
      Integer var162 = 1;
      Integer var198 = 5;
      Integer var214 = 27;
      NumberConfig var73 = new NumberConfig<>("Shift", "The item steal shift", var162, var198, var214);
      Config var44 = this.register(var73);
      this.config9 = var44;
      Boolean var166 = false;
      BooleanConfig var74 = new BooleanConfig("Place", "Automatically place shulker box if no open container", var166);
      Config var46 = this.register(var74);
      this.config10 = var46;
      Boolean var170 = true;
      BooleanConfig var75 = new BooleanConfig("Close", "Close shulker box after gearing", var170);
      Config var48 = this.register(var75);
      this.config11 = var48;
      Boolean var174 = true;
      BooleanConfig var76 = new BooleanConfig("Instant", "Execute all moves in a single tick (homovore-style)", var174);
      Config var50 = this.register(var76);
      this.config12 = var50;
      Integer var178 = 1;
      Integer var204 = 50;
      Integer var216 = 1000;
      NumberConfig var77 = new NumberConfig<>("Speed", "Delay between clicks in ms (only when Instant is off)", var178, var204, var216);
      Config var52 = this.register(var77);
      this.config13 = var52;
      Integer var182 = 1;
      Integer var207 = 3;
      Integer var218 = 20;
      NumberConfig var78 = new NumberConfig<>("MovesPerTick", "Moves per tick (only when Instant is off)", var182, var207, var218);
      Config var54 = this.register(var78);
      this.config14 = var54;
      Boolean var186 = true;
      BooleanConfig var79 = new BooleanConfig("TopUp", "Fill stacks to max count after placing items", var186);
      Config var56 = this.register(var79);
      this.config15 = var56;
      HashMap var57 = new HashMap();
      this.map = var57;
      ArrayDeque var58 = new ArrayDeque();
      this.deque = var58;
      this.flag = false;
      this.flag16 = false;
      this.longVal = 0L;
      IDLEPLACINGEnum var63 = IDLEPLACINGEnum.IDLE;
      this.z = var63;
      Object var64 = null;
      this.y = (BlockPos)var64;
      this.x = 0;
      chestStealerModule = this;
   }

   public static ChestStealer getChestStealerModule1493() {
      return chestStealerModule;
   }

   @Override
   public void execute54() {
      this.execute60();
      if (this.map.isEmpty()) {
         this.execute53();
      } else {
         this.deque.clear();
         this.flag = false;
         this.flag16 = false;
         ChestStealer var11 = this;
         IDLEPLACINGEnum var21;
         if (this.config10.getValue()) {
            var21 = IDLEPLACINGEnum.PLACING;
         } else {
            var21 = IDLEPLACINGEnum.IDLE;
         }

         var11.z = var21;
         Object var22 = null;
         this.y = (BlockPos)var22;
         this.longVal = 0L;
         this.x = 0;
      }
   }

   @Override
   public void onDisable() {
      this.map.clear();
      this.deque.clear();
      this.flag = false;
      this.flag16 = false;
      IDLEPLACINGEnum var11 = IDLEPLACINGEnum.IDLE;
      this.z = var11;
      Object var12 = null;
      this.y = (BlockPos)var12;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.map.isEmpty()) {
               if (!this.config10.getValue()) {
                  if (!(MINECRAFTCLIENT.currentScreen instanceof ShulkerBoxScreen)) {
                     if (this.flag16) {
                        this.flag = false;
                        this.deque.clear();
                        this.flag16 = false;
                     }
                  } else if (!this.flag16) {
                     this.flag16 = true;
                     boolean var23 = this.isFlag87();
                  }
               } else {
                  this.execute59();
               }
            }
         }
      }
   }

   private void execute59() {
      IDLEPLACINGEnum var13 = this.z;
      IDLEPLACINGEnum var2 = IDLEPLACINGEnum.DONE;
      if (var13 != var2) {
         IDLEPLACINGEnum var15 = this.z;
         IDLEPLACINGEnum var93 = IDLEPLACINGEnum.PLACING;
         if (var15 == var93) {
            if (MINECRAFTCLIENT.currentScreen instanceof ShulkerBoxScreen) {
               IDLEPLACINGEnum var125 = IDLEPLACINGEnum.GEARING;
               this.z = var125;
               this.x = 0;
               this.flag = false;
            } else {
               int var142 = this.method76();
               if (var142 == -1) {
                  HachimiHelper2.setValue55("§cNo shulkerbox found in inventory.");
                  this.execute53();
               } else {
                  BlockPos var8 = this.getBlockPos406();
                  if (var8 != null) {
                     int var9 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
                     if (var142 >= 9) {
                        int var10 = var142 + 9;
                        ClientPlayerInteractionManager var70 = MINECRAFTCLIENT.interactionManager;
                        int var115 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                        int var128 = var10;
                        int var4 = var9;
                        SlotActionType var5 = SlotActionType.SWAP;
                        ClientPlayerEntity var138 = MINECRAFTCLIENT.player;
                        var70.clickSlot(var115, var128, var4, var5, var138);
                        var142 = var9;
                     }

                     Manager6 var72 = Managers.manager6;
                     int var116 = var142;
                     var72.setValue83(var116);
                     Direction var143 = Direction.UP;
                     Vec3d var11 = Vec3d.ofCenter(var8.down()).add(0.0, 0.5, 0.0);
                     Vec3d var129 = var11;
                     Direction var134 = var143;
                     BlockPos var137 = var8.down();
                     BlockHitResult var78 = new BlockHitResult(var129, var134, var137, false);
                     BlockHitResult var12 = var78;
                     ClientPlayerInteractionManager var80 = MINECRAFTCLIENT.interactionManager;
                     ClientPlayerEntity var120 = MINECRAFTCLIENT.player;
                     Hand var130 = Hand.MAIN_HAND;
                     BlockHitResult var135 = var12;
                     if (var80.interactBlock(var120, var130, var135).isAccepted()) {
                        ClientPlayerEntity var84 = MINECRAFTCLIENT.player;
                        Hand var121 = Hand.MAIN_HAND;
                        var84.swingHand(var121);
                        BlockPos var122 = var8;
                        this.y = var122;
                        IDLEPLACINGEnum var123 = IDLEPLACINGEnum.OPENING;
                        this.z = var123;
                     }
                  }
               }
            }
         } else {
            IDLEPLACINGEnum var17 = this.z;
            IDLEPLACINGEnum var94 = IDLEPLACINGEnum.OPENING;
            if (var17 == var94) {
               if (MINECRAFTCLIENT.currentScreen instanceof ShulkerBoxScreen) {
                  IDLEPLACINGEnum var103 = IDLEPLACINGEnum.GEARING;
                  this.z = var103;
                  this.x = 0;
                  this.flag = false;
               } else if (this.y == null) {
                  IDLEPLACINGEnum var108 = IDLEPLACINGEnum.PLACING;
                  this.z = var108;
               } else {
                  BlockPos var107 = this.y;
                  this.setValue943(var107);
               }
            } else {
               IDLEPLACINGEnum var19 = this.z;
               IDLEPLACINGEnum var95 = IDLEPLACINGEnum.GEARING;
               if (var19 == var95) {
                  if (!(MINECRAFTCLIENT.currentScreen instanceof ShulkerBoxScreen)) {
                     this.flag16 = false;
                     this.flag = false;
                     this.deque.clear();
                     IDLEPLACINGEnum var98 = IDLEPLACINGEnum.OPENING;
                     this.z = var98;
                     return;
                  }

                  if (this.x < 3) {
                     int var102 = this.x + 1;
                     this.x = var102;
                     return;
                  }

                  if (this.isFlag87()) {
                     if (this.config11.getValue()) {
                        MINECRAFTCLIENT.currentScreen.close();
                     }

                     IDLEPLACINGEnum var100 = IDLEPLACINGEnum.DONE;
                     this.z = var100;
                     this.execute53();
                  }
               }
            }
         }
      }
   }

   private boolean isFlag87() {
      ScreenHandler var4 = MINECRAFTCLIENT.player.currentScreenHandler;
      if (var4 != null) {
         if (var4.slots.size() < 45) {
            return false;
         }

         if (!(MINECRAFTCLIENT.currentScreen instanceof ShulkerBoxScreen)) {
            return false;
         }

         if (!this.flag) {
            this.deque.clear();
            ScreenHandler var63 = var4;
            this.setValue1494(var63);
            this.flag = true;
         }

         if (this.deque.isEmpty()) {
            return true;
         }

         if (!this.config12.getValue()) {
            long var5 = System.currentTimeMillis();
            long var40 = var5;
            long var77 = this.longVal;
            long var42 = var40 - var77;
            long var84 = this.config13.getValue().intValue();
            if (var42 < var84) {
               return false;
            }

            long var69 = var5;
            this.longVal = var69;
            int var7 = this.config14.getValue();
            int var8 = 0;

            while (true) {
               int var52 = var8;
               int var71 = var7;
               if (var52 >= var71) {
                  ChestStealer var90 = this;
                  Deque var91 = var90.deque;
                  return var91.isEmpty();
               }

               if (this.deque.isEmpty()) {
                  ChestStealer var57 = this;
                  Deque var58 = var57.deque;
                  return var58.isEmpty();
               }

               Data25 var75 = this.deque.poll();
               ScreenHandler var86 = var4;
               this.method1495(var75, var86);
               var8++;
            }
         } else {
            ChestStealer var33 = this;
            Deque var34 = var33.deque;
            boolean var35 = var34.isEmpty();
            if (!var35) {
               do {
                  Data25 var68 = this.deque.poll();
                  ScreenHandler var3 = var4;
                  this.method1495(var68, var3);
                  var33 = this;
                  var34 = var33.deque;
                  var35 = var34.isEmpty();
               } while (!var35);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private void setValue1494(ScreenHandler var1) {
      int var113 = var1.slots.size() - 36;
      int var8 = Math.max(0, var113);
      int var5 = var8;
      Helper64 var22 = new Helper64(var1, var5);
      Helper64 var9 = var22;
      HashMap<Integer, ItemStack> var23 = new HashMap<>();
      HashMap<Integer, ItemStack> var10 = var23;

      for (Entry var12 : this.map.entrySet()) {
         int var13 = (Integer)var12.getKey();
         Item var15 = ((Helper5)var12.getValue()).getItem80();
         if (var15 != null) {
            PlayerInventory var45 = MINECRAFTCLIENT.player.getInventory();
            int var114 = var13;
            ItemStack var16 = var45.getStack(var114);
            int var17;
            if (!var16.isEmpty()) {
               Item var50 = var16.getItem();
               Item var115 = var15;
               if (var50 == var115) {
                  continue;
               }

               Helper64 var51 = var9;
               Item var116 = var15;
               int var52 = var51.method1499(var116);
               var17 = var52;
               int var53 = var17;
               byte var117 = -1;
               if (var53 == var117) {
                  continue;
               }
            } else {
               Helper64 var158 = var9;
               Item var162 = var15;
               int var159 = var158.method1499(var162);
               var17 = var159;
               int var160 = var17;
               byte var163 = -1;
               if (var160 == var163) {
                  continue;
               }
            }

            HashMap<Integer, ItemStack> var54 = var10;
            Integer var119 = var13;
            int var145 = var17;
            ItemStack var139 = var1.getSlot(var145).getStack();
            Object var55 = var54.put(var119, var139);
            Deque var57 = this.deque;
            int var146 = var17;
            int var6 = var13;
            Data25 var120 = new Data25(var146, var6, false);
            boolean var58 = var57.add(var120);
            Helper64 var59 = var9;
            int var121 = var17;
            var59.setValue1501(var121);
         }
      }

      if (this.config15.getValue()) {
         for (Entry var152 : this.map.entrySet()) {
            int var153 = (Integer)var152.getKey();
            Helper5 var154 = (Helper5)var152.getValue();
            Item var155 = var154.getItem80();
            if (var155 != null) {
               HashMap<Integer, ItemStack> var84 = var10;
               Integer var123 = var153;
               PlayerInventory var142 = MINECRAFTCLIENT.player.getInventory();
               int var147 = var153;
               ItemStack var143 = var142.getStack(var147);
               ItemStack var156 = var84.getOrDefault(var123, var143);
               if (!var156.isEmpty()) {
                  Item var90 = var156.getItem();
                  Item var124 = var155;
                  if (var90 == var124 && var156.isStackable()) {
                     int var94 = var154.intVal;
                     int var126 = var156.getMaxCount();
                     int var95 = Math.min(var94, var126);
                     int var128 = var156.getCount();
                     int var157 = var95 - var128;
                     if (var157 > 0) {
                        int var98 = var157;
                        if (var98 > 0) {
                           while (true) {
                              Helper64 var99 = var9;
                              Item var129 = var155;
                              int var100 = var99.method1499(var129);
                              int var18 = var100;
                              if (var100 == -1) {
                                 break;
                              }

                              Helper64 var101 = var9;
                              int var131 = var18;
                              int var19 = var101.method1498(var131);
                              Deque var104 = this.deque;
                              int var148 = var18;
                              int var149 = var153;
                              Data25 var132 = new Data25(var148, var149, true);
                              boolean var105 = var104.add(var132);
                              int var106 = var157;
                              int var133 = var19;
                              int var20 = Math.min(var106, var133);
                              Helper64 var108 = var9;
                              int var134 = var18;
                              int var144 = var20;
                              var108.method1500(var134, var144);
                              int var109 = var157;
                              int var135 = var20;
                              var157 = var109 - var135;
                              var98 = var157;
                              if (var98 <= 0) {
                                 break;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void method1495(Data25 var1, ScreenHandler var2) {
      int var33 = var2.slots.size() - 36;
      int var8 = Math.max(0, var33);
      int var9 = var2.syncId;
      if (!var1.flag()) {
         if (var1.intVal1() <= 8) {
            int var35 = var9;
            int var42 = var1.intVal();
            int var48 = var1.intVal1();
            SlotActionType var7 = SlotActionType.SWAP;
            this.method1497(var35, var42, var48, var7);
            return;
         }

         Data25 var20 = var1;
         int var21 = var20.intVal1();
         int var36 = var8;
         int var22 = method1496(var21, var36);
         int var10 = var22;
         ScreenHandler var23 = var2;
         int var37 = var10;
         Slot var24 = var23.getSlot(var37);
         ItemStack var25 = var24.getStack();
         boolean var26 = var25.isEmpty();
         boolean var11 = var26;
         ChestStealer var27 = this;
         int var38 = var9;
         Data25 var43 = var1;
         int var44 = var43.intVal();
         byte var49 = 0;
         SlotActionType var52 = SlotActionType.PICKUP;
         var27.method1497(var38, var44, var49, var52);
         ChestStealer var28 = this;
         int var39 = var9;
         int var45 = var10;
         byte var50 = 0;
         SlotActionType var53 = SlotActionType.PICKUP;
         var28.method1497(var39, var45, var50, var53);
         boolean var29 = var11;
         if (var29) {
            return;
         }
      } else {
         Data25 var57 = var1;
         int var58 = var57.intVal1();
         int var67 = var8;
         int var59 = method1496(var58, var67);
         int var55 = var59;
         ScreenHandler var60 = var2;
         int var68 = var55;
         Slot var61 = var60.getSlot(var68);
         ItemStack var62 = var61.getStack();
         boolean var63 = var62.isEmpty();
         boolean var56 = var63;
         ChestStealer var64 = this;
         int var69 = var9;
         Data25 var71 = var1;
         int var72 = var71.intVal();
         byte var74 = 0;
         SlotActionType var76 = SlotActionType.PICKUP;
         var64.method1497(var69, var72, var74, var76);
         ChestStealer var65 = this;
         int var70 = var9;
         int var73 = var55;
         byte var75 = 0;
         SlotActionType var77 = SlotActionType.PICKUP;
         var65.method1497(var70, var73, var75, var77);
         boolean var66 = var56;
         if (var66) {
            return;
         }
      }

      int var40 = var9;
      int var47 = var1.intVal();
      SlotActionType var54 = SlotActionType.PICKUP;
      this.method1497(var40, var47, 0, var54);
   }

   private static int method1496(int var0, int var1) {
      int var6;
      if (var0 <= 8) {
         var6 = var1 + 27 + var0;
      } else {
         int var10 = var0 - 9;
         var6 = var1 + var10;
      }

      return var6;
   }

   private void method1497(int var1, int var2, int var3, SlotActionType var4) {
      ClientPlayerInteractionManager var11 = MINECRAFTCLIENT.interactionManager;
      ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
      var11.clickSlot(var1, var2, var3, var4, var12);
   }

   public void execute60() {
      Helper4 var5 = Managers.manager.getHelper4555();
      if (var5 == null) {
         Kit var6 = Kit.getKitModule1308();
         if (var6 != null && var6.isFlag87()) {
            HashMap var18 = new HashMap();
            HashMap var7 = var18;

            for (Entry var9 : var6.getMap1312().entrySet()) {
               ItemStack var10 = (ItemStack)var9.getValue();
               if (!var10.isEmpty()) {
                  DefaultedRegistry var33 = Registries.ITEM;
                  Item var71 = var10.getItem();
                  Identifier var11 = var33.getId(var71);
                  HashMap var35 = var7;
                  Integer var74 = (Integer)var9.getKey();
                  String var93 = var11.toString();
                  int var95 = var10.getCount();
                  Helper5 var2 = new Helper5(var93, var95);
                  Object var36 = var35.put(var74, var2);
               }
            }

            Helper4 var37;
            String var84;
            if (var6.getString1313() != null) {
               var84 = var6.getString1313();
            } else {
               var84 = "loaded";
            }

            HashMap var92 = var7;
            var37 = new Helper4(var84, var92);
            var5 = var37;
         }
      }

      if (var5 == null) {
         HachimiHelper2.setValue55("§cNo kit loaded. Use §7.kit load <name>§c first.");
         this.map.clear();
      } else {
         this.map.clear();

         for (Entry var97 : var5.map.entrySet()) {
            if ((Integer)var97.getKey() >= 0 && (Integer)var97.getKey() < 36) {
               Map var59 = this.map;
               Integer var78 = (Integer)var97.getKey();
               Helper5 var87 = (Helper5)var97.getValue();
               Object var60 = var59.put(var78, var87);
            }
         }

         if (this.map.isEmpty()) {
            HachimiHelper2.setValue55("§cLoaded kit has no items.");
         }
      }
   }

   private void setValue943(BlockPos var1) {
      Vec3d var7 = Vec3d.ofCenter(var1);
      Vec3d var3 = var7;
      Direction var4 = Direction.UP;
      BlockHitResult var10 = new BlockHitResult(var3, var4, var1, false);
      BlockHitResult var8 = var10;
      ClientPlayerInteractionManager var12 = MINECRAFTCLIENT.interactionManager;
      ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
      Hand var19 = Hand.MAIN_HAND;
      BlockHitResult var20 = var8;
      ActionResult var13 = var12.interactBlock(var17, var19, var20);
      ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
      Hand var18 = Hand.MAIN_HAND;
      var15.swingHand(var18);
   }

   private BlockPos getBlockPos406() {
      BlockPos var5 = MINECRAFTCLIENT.player.getBlockPos();

      for (byte var6 = 0; var6 >= -1; var6 += -1) {
         for (int var7 = -1; var7 <= 1; var7++) {
            int var8 = -1;

            while (var8 <= 1) {
               BlockPos var19 = var5;
               int var31 = var7;
               byte var3 = var6;
               int var4 = var8;
               BlockPos var9 = var19.add(var31, var3, var4);
               ClientWorld var22 = MINECRAFTCLIENT.world;
               BlockPos var32 = var9;
               if (var22.getBlockState(var32).isReplaceable()) {
                  ClientWorld var26 = MINECRAFTCLIENT.world;
                  BlockPos var34 = var9.down();
                  if (!var26.isAir(var34)) {
                     return var9;
                  }

                  var8++;
               } else {
                  var8++;
               }
            }
         }
      }

      return null;
   }

   private int method76() {
      int var3 = 0;

      while (var3 < 36) {
         PlayerInventory var11 = MINECRAFTCLIENT.player.getInventory();
         int var25 = var3;
         ItemStack var4 = var11.getStack(var25);
         if (!var4.isEmpty()) {
            Item var6 = var4.getItem();
            if (var6 instanceof BlockItem && ((BlockItem)var6).getBlock() instanceof ShulkerBoxBlock) {
               return var3;
            }

            var3++;
         } else {
            var3++;
         }
      }

      return -1;
   }
}
