package net.hachimi.client.api.enums;

import net.hachimi.client.impl.manager.HachimiclientManager;
import net.minecraft.sound.SoundEvent;

public enum NEVERLOSECSSEnum {
   NEVERLOSE("neverlose"),
   CSS("css"),
   COD("cod"),
   QUAKE("quake"),
   STEAM("steam");

   private final String string;

   NEVERLOSECSSEnum(String var3) {
      this.string = var3;
   }

   public SoundEvent getSoundEvent1654() {
      return HachimiclientManager.method734(this.string);
   }
}
