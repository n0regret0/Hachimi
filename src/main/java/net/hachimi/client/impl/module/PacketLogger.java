package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.model.Data20;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;

public class PacketLogger extends Toggle {
   private final List<Data20> list;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;
   Config<Boolean> config18;
   Config<Boolean> config19;
   Config<Boolean> config20;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;

   public PacketLogger() {
      super("PacketLogger", "Logs client packets", COMBATMISCEnum.MISC);
      CopyOnWriteArrayList var32 = new CopyOnWriteArrayList();
      this.list = var32;
      Boolean var206 = false;
      BooleanConfig var77 = new BooleanConfig("Log", "Adds packets to the logs", var206);
      Config var34 = this.register(var77);
      this.config1 = var34;
      Boolean var210 = false;
      BooleanConfig var78 = new BooleanConfig("LogChat", "Logs packets in the chats", var210);
      Config var36 = this.register(var78);
      this.config2 = var36;
      Boolean var214 = true;
      BooleanConfig var79 = new BooleanConfig("LogDisconnect", "Logs packets on client disconnect", var214);
      Config var38 = this.register(var79);
      this.config6 = var38;
      Boolean var218 = false;
      BooleanConfig var80 = new BooleanConfig("PlayerMoveFull", "Logs PlayerMoveC2SPacket", var218);
      Config var40 = this.register(var80);
      this.config7 = var40;
      Boolean var222 = false;
      BooleanConfig var81 = new BooleanConfig("PlayerMoveLook", "Logs PlayerMoveC2SPacket", var222);
      Config var42 = this.register(var81);
      this.config8 = var42;
      Boolean var226 = false;
      BooleanConfig var82 = new BooleanConfig("PlayerMovePosition", "Logs PlayerMoveC2SPacket", var226);
      Config var44 = this.register(var82);
      this.config9 = var44;
      Boolean var230 = false;
      BooleanConfig var83 = new BooleanConfig("PlayerMoveGround", "Logs PlayerMoveC2SPacket", var230);
      Config var46 = this.register(var83);
      this.config10 = var46;
      Boolean var234 = false;
      BooleanConfig var84 = new BooleanConfig("VehicleMove", "Logs VehicleMoveC2SPacket", var234);
      Config var48 = this.register(var84);
      this.config11 = var48;
      Boolean var238 = false;
      BooleanConfig var85 = new BooleanConfig("PlayerAction", "Logs PlayerActionC2SPacket", var238);
      Config var50 = this.register(var85);
      this.config12 = var50;
      Boolean var242 = false;
      BooleanConfig var86 = new BooleanConfig("UpdateSelectedSlot", "Logs UpdateSelectedSlotC2SPacket", var242);
      Config var52 = this.register(var86);
      this.config13 = var52;
      Boolean var246 = false;
      BooleanConfig var87 = new BooleanConfig("ClickSlot", "Logs ClickSlotC2SPacket", var246);
      Config var54 = this.register(var87);
      this.config14 = var54;
      Boolean var250 = false;
      BooleanConfig var88 = new BooleanConfig("PickInventory", "Logs PickFromInventoryC2SPacket", var250);
      Config var56 = this.register(var88);
      this.config15 = var56;
      Boolean var254 = false;
      BooleanConfig var89 = new BooleanConfig("HandSwing", "Logs HandSwingC2SPacket", var254);
      Config var58 = this.register(var89);
      this.config16 = var58;
      Boolean var258 = false;
      BooleanConfig var90 = new BooleanConfig("InteractEntity", "Logs PlayerInteractEntityC2SPacket", var258);
      Config var60 = this.register(var90);
      this.config17 = var60;
      Boolean var262 = false;
      BooleanConfig var91 = new BooleanConfig("InteractBlock", "Logs PlayerInteractBlockC2SPacket", var262);
      Config var62 = this.register(var91);
      this.config18 = var62;
      Boolean var266 = false;
      BooleanConfig var92 = new BooleanConfig("InteractItem", "Logs PlayerInteractItemC2SPacket", var266);
      Config var64 = this.register(var92);
      this.config19 = var64;
      Boolean var270 = false;
      BooleanConfig var93 = new BooleanConfig("ClientCommand", "Logs ClientCommandC2SPacket", var270);
      Config var66 = this.register(var93);
      this.config20 = var66;
      Boolean var274 = false;
      BooleanConfig var94 = new BooleanConfig("ClientStatus", "Logs ClientStatusC2SPacket", var274);
      Config var68 = this.register(var94);
      this.z = var68;
      Boolean var278 = false;
      BooleanConfig var95 = new BooleanConfig("CloseScreen", "Logs CloseHandledScreenC2SPacket", var278);
      Config var70 = this.register(var95);
      this.y = var70;
      Boolean var282 = false;
      BooleanConfig var96 = new BooleanConfig("TeleportConfirm", "Logs TeleportConfirmC2SPacket", var282);
      Config var72 = this.register(var96);
      this.x = var72;
      Boolean var286 = false;
      BooleanConfig var97 = new BooleanConfig("Pong", "Logs CommonPongC2SPacket", var286);
      Config var74 = this.register(var97);
      this.w = var74;
   }

   @Override
   public void execute54() {
      Hachimi.info("PacketLogger enabled ..");
   }

   @Override
   public void onDisable() {
      Hachimi.info("PacketLogger disabled ..");
   }

   private void method1320(Packet<?> var1, String var2, Object... var3) {
      String var9 = String.format(var2, var3);
      if (this.config1.getValue()) {
         Hachimi.info(var9);
      }

      if (this.config2.getValue()) {
         String var26 = var9;
         this.setValue55(var26);
      }

      List var24 = this.list;
      long var7 = System.currentTimeMillis();
      Data20 var27 = new Data20(var1, var7);
      boolean var25 = var24.add(var27);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         boolean var7 = this.list.removeIf(PacketLogger::method1321);
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      if (this.config6.getValue()) {
         HashMap<Identifier, Integer> var14 = new HashMap<>();
         HashMap<Identifier, Integer> var5 = var14;
         Iterator var6 = this.list.iterator();

         while (var6.hasNext()) {
            Identifier var8 = ((Data20)var6.next()).packet().getPacketId().id();
            HashMap<Identifier, Integer> var27 = var5;
            Identifier var50 = var8;
            if (var27.containsKey(var50)) {
               HashMap<Identifier, Integer> var29 = var5;
               Identifier var51 = var8;
               HashMap<Identifier, Integer> var3 = var5;
               Identifier var4 = var8;
               Integer var62 = var3.get(var4) + 1;
               Object var30 = var29.replace(var51, var62);
            } else {
               HashMap<Identifier, Integer> var31 = var5;
               Identifier var52 = var8;
               Integer var64 = 1;
               Object var32 = var31.put(var52, var64);
            }
         }

         ArrayList var33 = new ArrayList();
         ArrayList var70 = var33;

         for (Entry<Identifier, Integer> var72 : var5.entrySet()) {
            Identifier var9 = (Identifier)var72.getKey();
            ArrayList var45 = var70;
            String var54 = var9.toShortTranslationKey();
            String var67 = String.valueOf(var72.getValue());
            String var55 = var54 + ": " + var67;
            boolean var46 = var45.add(var55);
         }

         ArrayList var57 = var70;
         Hachimi.info(String.join(",", var57));
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof Full var9 && this.config7.getValue()) {
         StringBuilder var21 = new StringBuilder();
         StringBuilder var10 = var21;
         StringBuilder var23 = var10.append("PlayerMove Full - ");
         if (var9.changesPosition()) {
            StringBuilder var27 = var10.append("x: ");
            double var292 = var9.getX(0.0);
            StringBuilder var29 = var27.append(var292).append(", y: ");
            double var297 = var9.getY(0.0);
            StringBuilder var31 = var29.append(var297).append(", z: ");
            double var302 = var9.getZ(0.0);
            StringBuilder var33 = var31.append(var302).append(" ");
         }

         if (var9.changesLook()) {
            StringBuilder var37 = var10.append("yaw: ");
            float var309 = var9.getYaw(0.0F);
            StringBuilder var39 = var37.append(var309).append(", pitch: ");
            float var313 = var9.getPitch(0.0F);
            StringBuilder var41 = var39.append(var313).append(" ");
         }

         StringBuilder var43 = var10.append(" onground: ");
         boolean var319 = var9.isOnGround();
         StringBuilder var44 = var43.append(var319);
         Full var320 = var9;
         String var394 = var10.toString();
         Object[] var456 = new Object[0];
         this.method1320(var320, var394, var456);
      }

      if (var1.getPacket417() instanceof PositionAndOnGround var643 && this.config9.getValue()) {
         StringBuilder var57 = new StringBuilder();
         StringBuilder var660 = var57;
         StringBuilder var59 = var660.append("PlayerMove PosGround - ");
         if (var643.changesPosition()) {
            StringBuilder var63 = var660.append("x: ");
            double var326 = var643.getX(0.0);
            StringBuilder var65 = var63.append(var326).append(", y: ");
            double var331 = var643.getY(0.0);
            StringBuilder var67 = var65.append(var331).append(", z: ");
            double var336 = var643.getZ(0.0);
            StringBuilder var69 = var67.append(var336).append(" ");
         }

         StringBuilder var71 = var660.append(" onground: ");
         boolean var343 = var643.isOnGround();
         StringBuilder var72 = var71.append(var343);
         PositionAndOnGround var344 = var643;
         String var408 = var660.toString();
         Object[] var464 = new Object[0];
         this.method1320(var344, var408, var464);
      }

      if (var1.getPacket417() instanceof LookAndOnGround var644 && this.config8.getValue()) {
         StringBuilder var85 = new StringBuilder();
         StringBuilder var661 = var85;
         StringBuilder var87 = var661.append("PlayerMove LookGround - ");
         if (var644.changesLook()) {
            StringBuilder var91 = var661.append("yaw: ");
            float var350 = var644.getYaw(0.0F);
            StringBuilder var93 = var91.append(var350).append(", pitch: ");
            float var354 = var644.getPitch(0.0F);
            StringBuilder var95 = var93.append(var354).append(" ");
         }

         StringBuilder var97 = var661.append(" onground: ");
         boolean var360 = var644.isOnGround();
         StringBuilder var98 = var97.append(var360);
         LookAndOnGround var361 = var644;
         String var417 = var661.toString();
         Object[] var471 = new Object[0];
         this.method1320(var361, var417, var471);
      }

      if (var1.getPacket417() instanceof OnGroundOnly var645 && this.config10.getValue()) {
         String var662 = "PlayerMove Ground - onground: " + var645.isOnGround();
         OnGroundOnly var362 = var645;
         String var418 = var662;
         Object[] var473 = new Object[0];
         this.method1320(var362, var418, var473);
      }

      if (var1.getPacket417() instanceof VehicleMoveC2SPacket var646 && this.config11.getValue()) {
         VehicleMoveC2SPacket var363 = var646;
         Object[] var476 = new Object[5];
         Double var554 = var646.getX();
         var476[0] = var554;
         Double var558 = var646.getY();
         var476[1] = var558;
         Double var562 = var646.getZ();
         var476[2] = var562;
         Float var565 = var646.getYaw();
         var476[3] = var565;
         Float var568 = var646.getPitch();
         var476[4] = var568;
         this.method1320(var363, "VehicleMove - x: %s, y: %s, z: %s, yaw: %s, pitch: %s", var476);
      }

      if (var1.getPacket417() instanceof PlayerActionC2SPacket var647 && this.config12.getValue()) {
         PlayerActionC2SPacket var364 = var647;
         Object[] var479 = new Object[3];
         String var571 = var647.getAction().name();
         var479[0] = var571;
         String var574 = var647.getDirection().name();
         var479[1] = var574;
         String var577 = var647.getPos().toShortString();
         var479[2] = var577;
         this.method1320(var364, "PlayerAction - action: %s, direction: %s, pos: %s", var479);
      }

      if (var1.getPacket417() instanceof UpdateSelectedSlotC2SPacket var648 && this.config13.getValue()) {
         UpdateSelectedSlotC2SPacket var365 = var648;
         Object[] var482 = new Object[1];
         Integer var580 = var648.getSelectedSlot();
         var482[0] = var580;
         this.method1320(var365, "UpdateSlot - slot: %d", var482);
      }

      if (var1.getPacket417() instanceof HandSwingC2SPacket var649 && this.config16.getValue()) {
         HandSwingC2SPacket var366 = var649;
         Object[] var485 = new Object[1];
         String var583 = var649.getHand().name();
         var485[0] = var583;
         this.method1320(var366, "HandSwing - hand: %s", var485);
      }

      if (var1.getPacket417() instanceof CommonPongC2SPacket var650 && this.w.getValue()) {
         CommonPongC2SPacket var367 = var650;
         Object[] var488 = new Object[1];
         Integer var586 = var650.getParameter();
         var488[0] = var586;
         this.method1320(var367, "Pong - %d", var488);
      }

      if (var1.getPacket417() instanceof PlayerInteractEntityC2SPacket var651 && MINECRAFTCLIENT.world != null && this.config17.getValue()) {
         PlayerInteractEntityC2SPacket var368 = var651;
         Object[] var491 = new Object[0];
         this.method1320(var368, "InteractEntity", var491);
      }

      if (var1.getPacket417() instanceof PlayerInteractBlockC2SPacket var652 && this.config18.getValue()) {
         BlockHitResult var663 = var652.getBlockHitResult();
         PlayerInteractBlockC2SPacket var369 = var652;
         Object[] var494 = new Object[3];
         String var589 = var663.getBlockPos().toShortString();
         var494[0] = var589;
         String var592 = var663.getSide().name();
         var494[1] = var592;
         String var595 = var652.getHand().name();
         var494[2] = var595;
         this.method1320(var369, "InteractBlock - pos: %s, dir: %s, hand: %s", var494);
      }

      if (var1.getPacket417() instanceof PlayerInteractItemC2SPacket var653 && this.config19.getValue()) {
         PlayerInteractItemC2SPacket var370 = var653;
         Object[] var497 = new Object[1];
         String var598 = var653.getHand().name();
         var497[0] = var598;
         this.method1320(var370, "InteractItem - hand: %s", var497);
      }

      if (var1.getPacket417() instanceof CloseHandledScreenC2SPacket var654 && this.y.getValue()) {
         CloseHandledScreenC2SPacket var371 = var654;
         Object[] var500 = new Object[1];
         Integer var601 = var654.getSyncId();
         var500[0] = var601;
         this.method1320(var371, "CloseScreen - id: %s", var500);
      }

      if (var1.getPacket417() instanceof ClientCommandC2SPacket var655 && this.config20.getValue()) {
         ClientCommandC2SPacket var372 = var655;
         Object[] var503 = new Object[1];
         String var604 = var655.getMode().name();
         var503[0] = var604;
         this.method1320(var372, "ClientCommand - mode: %s", var503);
      }

      if (var1.getPacket417() instanceof ClientStatusC2SPacket var656 && this.z.getValue()) {
         ClientStatusC2SPacket var373 = var656;
         Object[] var506 = new Object[1];
         String var607 = var656.getMode().name();
         var506[0] = var607;
         this.method1320(var373, "ClientStatus - mode: %s", var506);
      }

      if (var1.getPacket417() instanceof ClickSlotC2SPacket var657 && this.config14.getValue()) {
         ClickSlotC2SPacket var374 = var657;
         Object[] var509 = new Object[4];
         String var610 = var657.getActionType().name();
         var509[0] = var610;
         Integer var613 = var657.getSlot();
         var509[1] = var613;
         Integer var616 = var657.getButton();
         var509[2] = var616;
         Integer var619 = var657.getSyncId();
         var509[3] = var619;
         this.method1320(var374, "ClickSlot - type: %s, slot: %s, button: %s, id: %s", var509);
      }

      if (var1.getPacket417() instanceof PickFromInventoryC2SPacket var658 && this.config15.getValue()) {
         PickFromInventoryC2SPacket var375 = var658;
         Object[] var512 = new Object[1];
         Integer var622 = var658.getSlot();
         var512[0] = var622;
         this.method1320(var375, "PickInventory - slot: %s", var512);
      }

      if (var1.getPacket417() instanceof TeleportConfirmC2SPacket var659 && this.x.getValue()) {
         TeleportConfirmC2SPacket var376 = var659;
         Object[] var515 = new Object[1];
         Integer var625 = var659.getTeleportId();
         var515[0] = var625;
         this.method1320(var376, "TeleportConfirm - id: %s", var515);
      }
   }

   static boolean method1321(Data20 var0) {
      long var1 = System.currentTimeMillis();
      long var8 = var0.method1322();
      boolean var7;
      if (var1 - var8 > 3000L) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }
}
