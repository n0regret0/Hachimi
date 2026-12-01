package net.hachimi.client.impl.manager;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import net.hachimi.client.api.Interface30;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class HachimiclientManager implements Interface30 {
   private static final Set<String> SET;
   public static final SoundEvent SOUNDEVENT = method735("gui_click");
   public static final SoundEvent SOUNDEVENT1 = method735("enable");
   public static final SoundEvent SOUNDEVENT2 = method735("disable");
   public static final SoundEvent SOUNDEVENT3 = method735("add_entity");
   public static final SoundEvent SOUNDEVENT4 = method735("twitter");
   public static final SoundEvent SOUNDEVENT5 = method735("ios");
   public static final SoundEvent SOUNDEVENT6 = method735("discord");
   public static final SoundEvent SOUNDEVENT7 = method735("steam");
   public static final SoundEvent SOUNDEVENT8 = method735("neverlose");
   public static final SoundEvent SOUNDEVENT9 = method735("css");
   public static final SoundEvent SOUNDEVENT10 = method735("cod");
   public static final SoundEvent SOUNDEVENT11 = method735("quake");

   public static SoundEvent method734(String var0) {
      Identifier var4 = Identifier.of("hachimiclient", var0);
      Registry var7 = Registries.SOUND_EVENT;
      Identifier var15 = var4;
      if (var7.containsId(var15)) {
         Registry var11 = Registries.SOUND_EVENT;
         Identifier var16 = var4;
         return (SoundEvent)var11.get(var16);
      } else {
         return method735(var0);
      }
   }

   private static SoundEvent method735(String var0) {
      setValue55(var0 + ".ogg");
      Identifier var4 = Identifier.of("hachimiclient", var0);
      Registry var9 = Registries.SOUND_EVENT;
      Identifier var13 = var4;
      SoundEvent var15 = SoundEvent.of(var4);
      return Registry.register(var9, var13, var15);
   }

   private static void setValue55(String var0) {
      boolean var3 = SET.add(var0);
   }

   private static InputStream method736(String var0) {
      try {
         return HachimiclientManager.class.getClassLoader().getResourceAsStream(var0);
      } catch (Exception var6) {
         return null;
      }
   }

   public void setValue737(SoundEvent var1) {
      this.method738(var1, 2.0F, 1.0F);
   }

   public void method738(SoundEvent var1, float var2, float var3) {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.executeSync(() -> MINECRAFTCLIENT.player.playSound(var1, var2, var3));
      }
   }

   public static Set<String> getSet63() {
      Set var1 = SET;
      return new HashSet<>(var1);
   }

   static {
      HashSet var7 = new HashSet();
      SET = var7;
   }
}
