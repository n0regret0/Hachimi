package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.mixin.CustomPayloadC2SPacketAccessor;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.CustomPayload.Id;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;

public class FakeVanilla extends Toggle {
   private static FakeVanilla fakeVanillaModule;

   public FakeVanilla() {
      super("FakeVanilla", "Makes servers think you're on vanilla", COMBATMISCEnum.EXPLOITS);
      fakeVanillaModule = this;
      this.setHidden(true);
   }

   public static FakeVanilla getFakeVanillaModule1264() {
      return fakeVanillaModule;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof CustomPayloadC2SPacket var7) {
            Id var18 = var7.payload().getId();
            Id var3 = BrandCustomPayload.ID;
            if (var18.equals(var3)) {
               CustomPayloadC2SPacketAccessor var21 = (CustomPayloadC2SPacketAccessor)(Object)var7;
               BrandCustomPayload var22 = new BrandCustomPayload("vanilla");
               var21.hookSetData(var22);
            }
         }
      }
   }
}
