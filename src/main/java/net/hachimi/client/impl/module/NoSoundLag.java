package net.hachimi.client.impl.module;

import java.util.Set;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class NoSoundLag extends Toggle {
   private static final Set<SoundEvent> SET;

   public NoSoundLag() {
      super("NoSoundLag", "Prevents sound effects from lagging the game", COMBATMISCEnum.MISC);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Packet var28;
      if (var1.getPacket417() instanceof PlaySoundFromEntityS2CPacket var4) {
         Set var12 = SET;
         Object var24 = var4.getSound().value();
         if (var12.contains(var24)) {
            ClientConnectionChannelRead0Event var22 = var1;
            var22.cancel();
            return;
         }

         ClientConnectionChannelRead0Event var14 = var1;
         Packet var15 = var14.getPacket417();
         var28 = var15;
         Packet var16 = var28;
         boolean var17 = var16 instanceof PlaySoundS2CPacket;
         if (!var17) {
            return;
         }
      } else {
         ClientConnectionChannelRead0Event var29 = var1;
         Packet var30 = var29.getPacket417();
         var28 = var30;
         Packet var31 = var28;
         boolean var32 = var31 instanceof PlaySoundS2CPacket;
         if (!var32) {
            return;
         }
      }

      PlaySoundS2CPacket var5 = (PlaySoundS2CPacket)var28;
      Set var20 = SET;
      Object var27 = var5.getSound().value();
      if (var20.contains(var27)) {
         ClientConnectionChannelRead0Event var33 = var1;
         var33.cancel();
      }
   }

   static {
      SoundEvent var9 = SoundEvents.ITEM_ARMOR_EQUIP_GENERIC.value();
      SoundEvent var12 = SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA.value();
      SoundEvent var14 = SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE.value();
      SoundEvent var16 = SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND.value();
      SoundEvent var18 = SoundEvents.ITEM_ARMOR_EQUIP_IRON.value();
      SoundEvent var20 = SoundEvents.ITEM_ARMOR_EQUIP_GOLD.value();
      SoundEvent var22 = SoundEvents.ITEM_ARMOR_EQUIP_CHAIN.value();
      SoundEvent var24 = SoundEvents.ITEM_ARMOR_EQUIP_LEATHER.value();
      SET = Set.of(var9, var12, var14, var16, var18, var20, var22, var24);
   }
}
