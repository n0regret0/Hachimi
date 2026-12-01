package net.hachimi.client.impl.manager;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerSyncSeEvent;
import net.hachimi.client.impl.event.ItemUsageContextGetStackEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.Replenish;
import net.hachimi.client.impl.module.SpeedMine;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.BundlePacketAccessor;
import net.hachimi.client.mixin.ClientPlayerInteractionManagerAccessor;
import net.hachimi.client.util.Helper38;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;

public class Manager6 implements Interface30 {
   private final List<Helper38> list;
   private int intVal;
   private Object object;

   public Manager6() {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.list = var2;
      this.intVal = -1;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.execute51();
   }

   @EventListener
   public void onClientPlayerInteractionManagerSyncSeEvent(ClientPlayerInteractionManagerSyncSeEvent var1) {
      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null && var3.isFlag84() && var3.isFlag779()) {
         var1.cancel();
      }
   }

   @EventListener(priority = -9999)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      Packet var5 = var1.getPacket417();
      if (var5 instanceof UpdateSelectedSlotC2SPacket) {
         int var23 = ((UpdateSelectedSlotC2SPacket)var5).getSelectedSlot();
         if (!PlayerInventory.isValidHotbarIndex(var23)) {
            ClientConnectionSendImmediatelyEvent var24 = var1;
            boolean var25 = true;
            var24.setCanceled(var25);
            return;
         }

         int var16 = this.intVal;
         int var3 = var23;
         if (var16 == var3 && AntiCheat.getAntiCheatModule756().isFlag771()) {
            ClientConnectionSendImmediatelyEvent var20 = var1;
            boolean var22 = true;
            var20.setCanceled(var22);
            return;
         }

         int var21 = var23;
         this.intVal = var21;
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Packet var7 = var1.getPacket417();
      if (var7 instanceof UpdateSelectedSlotS2CPacket) {
         int var85 = ((UpdateSelectedSlotS2CPacket)var7).getSlot();
         this.intVal = var85;
      }

      if (!Replenish.getReplenishModule1544().isFlag87()) {
         if (AntiCheat.getAntiCheatModule756().isFlag771()) {
            if (var1.getPacket417() instanceof BundleS2CPacket var106) {
               ArrayList var27 = new ArrayList();
               ArrayList var109 = var27;

               for (Packet var9 : var106.getPackets()) {
                  if (!(var9 instanceof ScreenHandlerSlotUpdateS2CPacket)) {
                     ArrayList var38 = var109;
                     Packet var86 = var9;
                     boolean var39 = var38.add(var86);
                  }
               }

               BundlePacketAccessor var41 = (BundlePacketAccessor)(Object)var106;
               ArrayList var87 = var109;
               var41.setIterable(var87);
            }

            if (MINECRAFTCLIENT.player != null) {
               if (var1.getPacket417() instanceof ScreenHandlerSlotUpdateS2CPacket var107) {
                  int var53 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                  int var91 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
                  if (var53 == var91) {
                     int var111 = var107.getSlot() - 36;
                     if (var111 < 0) {
                        return;
                     }

                     if (var111 > 8) {
                        return;
                     }

                     if (var107.getStack().isEmpty()) {
                        return;
                     }

                     for (Helper38 var113 : this.list) {
                        ItemStack var10;
                        label68: {
                           int var71 = var113.method639();
                           int var94 = var111;
                           if (var71 != var94) {
                              int var73 = var113.method638();
                              int var95 = var111;
                              if (var73 != var95) {
                                 continue;
                              }

                              Helper38 var74 = var113;
                              int var96 = var111;
                              ItemStack var75 = var74.method637(var96);
                              var10 = var75;
                              ItemStack var76 = var10;
                              boolean var77 = var76.isEmpty();
                              if (!var77) {
                                 break label68;
                              }
                           } else {
                              Helper38 var114 = var113;
                              int var118 = var111;
                              ItemStack var115 = var114.method637(var118);
                              var10 = var115;
                              ItemStack var116 = var10;
                              boolean var117 = var116.isEmpty();
                              if (!var117) {
                                 break label68;
                              }
                           }

                           int var78 = var111;
                           int var98 = var113.method638();
                           if (var78 == var98) {
                              ItemStack var100 = var107.getStack();
                              Helper38 var4 = var113;
                              int var105 = var113.method639();
                              ItemStack var102 = var4.method637(var105);
                              if (this.method634(var100, var102)) {
                                 var1.cancel();
                                 break;
                              }
                           }
                           continue;
                        }

                        ItemStack var101 = var10;
                        ItemStack var104 = var107.getStack();
                        if (!this.method634(var101, var104)) {
                           var1.cancel();
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onItemUsageContextGetStackEvent(ItemUsageContextGetStackEvent var1) {
      if (MINECRAFTCLIENT.player != null && this.isFlag84()) {
         ItemStack var4 = this.getItemStack370();
         if (var4 != null) {
            var1.cancel();
            ItemStack var3 = var4;
            var1.setValue413(var3);
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      LivingEntity var4 = var1.getLivingEntity372();
      ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
      if (var4 == var6) {
         this.execute53();
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      ClientPlayerEntity var4 = MINECRAFTCLIENT.player;
      Object var12 = this.object;
      if (var4 != var12) {
         ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
         this.object = var14;
         this.list.clear();
         Manager6 var8 = this;
         int var21;
         if (MINECRAFTCLIENT.player != null) {
            var21 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         } else {
            var21 = -1;
         }

         var8.intVal = var21;
      }

      boolean var11 = this.list.removeIf(Helper38::isFlag636);
   }

   public void execute51() {
      this.intVal = -1;
   }

   public void execute52() {
      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null && var3.isFlag84()) {
         if (var3.isFlag779()) {
            return;
         }

         MinecraftClient var30 = MINECRAFTCLIENT;
         ClientPlayerEntity var31 = var30.player;
         if (var31 == null) {
            return;
         }
      } else {
         MinecraftClient var9 = MINECRAFTCLIENT;
         ClientPlayerEntity var10 = var9.player;
         if (var10 == null) {
            return;
         }
      }

      int var12 = this.intVal;
      int var21 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
      if (var12 != var21) {
         int var25 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         this.setValue625(var25);
         if (MINECRAFTCLIENT.interactionManager != null) {
            ClientPlayerInteractionManagerAccessor var18 = (ClientPlayerInteractionManagerAccessor)(Object)MINECRAFTCLIENT.interactionManager;
            int var29 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
            var18.setLastSelectedSlot(var29);
         }
      }
   }

   public void setValue83(int var1) {
      int var8 = this.intVal;
      if (var8 != var1 && PlayerInventory.isValidHotbarIndex(var1)) {
         this.setValue625(var1);
         if (MINECRAFTCLIENT.player != null) {
            ItemStack[] var9 = new ItemStack[9];

            for (int var10 = 0; var10 < 9; var10++) {
               ItemStack[] var22 = var9;
               int var28 = var10;
               PlayerInventory var31 = MINECRAFTCLIENT.player.getInventory();
               int var5 = var10;
               ItemStack var32 = var31.getStack(var5);
               var22[var28] = var32;
            }

            List var24 = this.list;
            ItemStack[] var33 = var9;
            int var6 = var8;
            Helper38 var29 = new Helper38(var33, var6, var1);
            boolean var25 = var24.add(var29);
         }
      }
   }

   public void setValue199(int var1) {
      if (PlayerInventory.isValidHotbarIndex(var1)) {
         ClientPlayerInteractionManager var10 = MINECRAFTCLIENT.interactionManager;
         int var13 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
         int var14 = var1 + 36;
         int var16 = this.intVal;
         SlotActionType var6 = SlotActionType.SWAP;
         ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
         var10.clickSlot(var13, var14, var16, var6, var17);
      }
   }

   public void setValue624(int var1) {
      if (MINECRAFTCLIENT.player.getInventory().selectedSlot != var1 && PlayerInventory.isValidHotbarIndex(var1)) {
         MINECRAFTCLIENT.player.getInventory().selectedSlot = var1;
         this.setValue625(var1);
      }
   }

   public void setValue625(int var1) {
      if (PlayerInventory.isValidHotbarIndex(var1)) {
         SingleplayerManager var6 = Managers.singleplayerManager;
         UpdateSelectedSlotC2SPacket var3 = new UpdateSelectedSlotC2SPacket(var1);
         var6.setValue612(var3);
         this.intVal = var1;
      }
   }

   public void execute53() {
      if (MINECRAFTCLIENT.player != null) {
         if (this.isFlag84()) {
            int var20 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
            this.setValue83(var20);
            Iterator var3 = this.list.iterator();

            while (var3.hasNext()) {
               ((Helper38)var3.next()).execute635();
            }
         }
      }
   }

   public boolean isFlag84() {
      boolean var8;
      if (MINECRAFTCLIENT.player != null) {
         int var7 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         int var9 = this.intVal;
         if (var7 != var9) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public void method203(int var1, int var2) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            if (var1 < 9) {
               var1 += 36;
            } else if (var1 == 40) {
               var1 = 45;
            }

            ClientPlayerInteractionManager var16 = MINECRAFTCLIENT.interactionManager;
            int var5 = var1;
            SlotActionType var7 = SlotActionType.SWAP;
            ClientPlayerEntity var19 = MINECRAFTCLIENT.player;
            var16.clickSlot(0, var5, var2, var7, var19);
         }
      }
   }

   public void execute54() {
      SingleplayerManager var1 = Managers.singleplayerManager;
      int var6 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
      CloseHandledScreenC2SPacket var2 = new CloseHandledScreenC2SPacket(var6);
      var1.setValue612(var2);
   }

   public int method626(int var1) {
      SlotActionType var5 = SlotActionType.PICKUP;
      return this.method629(var1, 0, var5);
   }

   public void setValue627(int var1) {
      SlotActionType var5 = SlotActionType.QUICK_MOVE;
      int var6 = this.method629(var1, 0, var5);
   }

   public void setValue628(int var1) {
      SlotActionType var5 = SlotActionType.THROW;
      int var6 = this.method629(var1, 0, var5);
   }

   public int method76() {
      for (int var3 = 9; var3 < 36; var3++) {
         PlayerInventory var9 = MINECRAFTCLIENT.player.getInventory();
         int var14 = var3;
         if (var9.getStack(var14).isEmpty()) {
            return var3;
         }
      }

      return -1;
   }

   public int method629(int var1, int var2, SlotActionType var3) {
      if (var1 < 0) {
         return -1;
      }

      ScreenHandler var14 = MINECRAFTCLIENT.player.currentScreenHandler;
      DefaultedList<Slot> var15 = var14.slots;
      int var16 = var15.size();
      ArrayList var17 = Lists.newArrayListWithCapacity(var16);

      for (Slot var79 : var15) {
         ArrayList var54 = var17;
         ItemStack var67 = var79.getStack().copy();
         boolean var55 = var54.add(var67);
      }

      ScreenHandler var35 = var14;
      ClientPlayerEntity var73 = MINECRAFTCLIENT.player;
      var35.onSlotClick(var1, var2, var3, var73);
      Int2ObjectOpenHashMap var36 = new Int2ObjectOpenHashMap();
      Int2ObjectOpenHashMap var78 = var36;
      int var19 = 0;

      while (true) {
         int var38 = var19;
         int var57 = var16;
         if (var38 >= var57) {
            ClientPlayNetworkHandler var48 = MINECRAFTCLIENT.player.networkHandler;
            int var72 = var14.syncId;
            int var75 = var14.getRevision();
            ItemStack var77 = var14.getCursorStack().copy();
            Int2ObjectOpenHashMap var13 = var78;
            ClickSlotC2SPacket var64 = new ClickSlotC2SPacket(var72, var75, var1, var2, var3, var77, var13);
            var48.sendPacket(var64);
            return var14.getRevision();
         }

         ArrayList var39 = var17;
         int var58 = var19;
         ItemStack var42 = (ItemStack)var39.get(var58);
         DefaultedList var59 = var15;
         int var68 = var19;
         ItemStack var62 = ((Slot)var59.get(var68)).getStack();
         ItemStack var20 = var62;
         if (!ItemStack.areEqual(var42, var62)) {
            Int2ObjectOpenHashMap var44 = var78;
            int var63 = var19;
            ItemStack var70 = var20.copy();
            Object var45 = var44.put(var63, var70);
         }

         var19++;
      }
   }

   public int method630(int var1, int var2, SlotActionType var3) {
      if (var1 < 0) {
         return -1;
      }

      ScreenHandler var14 = MINECRAFTCLIENT.player.currentScreenHandler;
      DefaultedList<Slot> var15 = var14.slots;
      int var16 = var15.size();
      ArrayList var17 = Lists.newArrayListWithCapacity(var16);

      for (Slot var19 : var15) {
         ArrayList var39 = var17;
         ItemStack var57 = var19.getStack().copy();
         boolean var40 = var39.add(var57);
      }

      Int2ObjectOpenHashMap var41 = new Int2ObjectOpenHashMap();
      Int2ObjectOpenHashMap var72 = var41;
      int var73 = 0;

      while (true) {
         int var43 = var73;
         int var58 = var16;
         if (var43 >= var58) {
            ClientPlayNetworkHandler var53 = MINECRAFTCLIENT.player.networkHandler;
            int var68 = var14.syncId;
            int var69 = var14.getRevision();
            ItemStack var71 = var14.getCursorStack().copy();
            Int2ObjectOpenHashMap var13 = var72;
            ClickSlotC2SPacket var65 = new ClickSlotC2SPacket(var68, var69, var1, var2, var3, var71, var13);
            var53.sendPacket(var65);
            return var14.getRevision();
         }

         ArrayList var44 = var17;
         int var59 = var73;
         ItemStack var47 = (ItemStack)var44.get(var59);
         DefaultedList var60 = var15;
         int var6 = var73;
         ItemStack var63 = ((Slot)var60.get(var6)).getStack();
         ItemStack var20 = var63;
         if (!ItemStack.areEqual(var47, var63)) {
            Int2ObjectOpenHashMap var49 = var72;
            int var64 = var73;
            ItemStack var67 = var20.copy();
            Object var50 = var49.put(var64, var67);
         }

         var73++;
      }
   }

   public int method77() {
      int var10;
      if (this.intVal != -1) {
         var10 = this.intVal;
      } else if (MINECRAFTCLIENT.player != null) {
         var10 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
      } else {
         var10 = 0;
      }

      return var10;
   }

   public int method396() {
      return this.method77();
   }

   public int method397() {
      return MINECRAFTCLIENT.player.getInventory().selectedSlot;
   }

   public ItemStack getItemStack370() {
      if (MINECRAFTCLIENT.player != null) {
         if (this.method77() != -1) {
            PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
            int var12 = this.method77();
            return var8.getStack(var12);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public ItemStack getItemStack631() {
      if (MINECRAFTCLIENT.player != null) {
         if (this.method77() != -1) {
            PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
            int var16 = this.method77();
            return var8.getStack(var16);
         }

         MinecraftClient var10 = MINECRAFTCLIENT;
         ClientPlayerEntity var11 = var10.player;
         if (var11 != null) {
            return MINECRAFTCLIENT.player.getMainHandStack();
         }
      } else {
         MinecraftClient var17 = MINECRAFTCLIENT;
         ClientPlayerEntity var18 = var17.player;
         if (var18 != null) {
            return MINECRAFTCLIENT.player.getMainHandStack();
         }
      }

      return ItemStack.EMPTY;
   }

   public void setValue632(int var1) {
      this.setValue83(var1);
   }

   public void method633(int var1, int var2) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.interactionManager != null) {
            ClientPlayerInteractionManager var13 = MINECRAFTCLIENT.interactionManager;
            int var16 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
            SlotActionType var7 = SlotActionType.SWAP;
            ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
            var13.clickSlot(var16, var1, var2, var7, var17);
         }
      }
   }

   private boolean method634(ItemStack var1, ItemStack var2) {
      return ItemStack.areItemsAndComponentsEqual(var1, var2);
   }
}
