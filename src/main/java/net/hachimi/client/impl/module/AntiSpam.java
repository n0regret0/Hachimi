package net.hachimi.client.impl.module;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.message.MessageBody.Serialized;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;

public class AntiSpam extends Toggle {
   private static final Pattern UNICODE_PATTERN = Pattern.compile("[^\\x00-\\x7F\\u0400-\\u04FF]+", 2);
   Config<Boolean> config1;
   private final Map<UUID, String> map;

   public AntiSpam() {
      super("AntiSpam", "Prevents players from spamming the game chat", COMBATMISCEnum.MISC);
      Boolean var26 = false;
      BooleanConfig var17 = new BooleanConfig("Unicode", "Prevents unicode characters from being rendered in chat", var26);
      Config var13 = this.register(var17);
      this.config1 = var13;
      ConcurrentHashMap var14 = new ConcurrentHashMap();
      this.map = var14;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof ChatMessageS2CPacket var5) {
            label35: {
               UUID var60;
               String var61;
               String var62;
               if (this.config1.getValue()) {
                  String var59 = var5.body().content();
                  if (UNICODE_PATTERN.matcher(var59).find()) {
                     var1.cancel();
                     return;
                  }

                  ChatMessageS2CPacket var31 = var5;
                  UUID var32 = var31.sender();
                  var60 = var32;
                  ChatMessageS2CPacket var33 = var5;
                  Serialized var34 = var33.body();
                  String var35 = var34.content();
                  var61 = var35;
                  AntiSpam var36 = this;
                  Map var37 = var36.map;
                  UUID var53 = var60;
                  Object var38 = var37.get(var53);
                  String var39 = (String)var38;
                  var62 = var39;
                  String var40 = var61;
                  String var54 = var62;
                  boolean var41 = var40.equalsIgnoreCase(var54);
                  if (var41) {
                     break label35;
                  }
               } else {
                  ChatMessageS2CPacket var63 = var5;
                  UUID var64 = var63.sender();
                  var60 = var64;
                  ChatMessageS2CPacket var65 = var5;
                  Serialized var66 = var65.body();
                  String var67 = var66.content();
                  var61 = var67;
                  AntiSpam var68 = this;
                  Map var69 = var68.map;
                  UUID var74 = var60;
                  Object var70 = var69.get(var74);
                  String var71 = (String)var70;
                  var62 = var71;
                  String var72 = var61;
                  String var75 = var62;
                  boolean var73 = var72.equalsIgnoreCase(var75);
                  if (var73) {
                     break label35;
                  }
               }

               if (var62 != null) {
                  Map var44 = this.map;
                  UUID var55 = var60;
                  String var57 = var61;
                  Object var45 = var44.replace(var55, var57);
               } else {
                  Map var47 = this.map;
                  UUID var56 = var60;
                  String var58 = var61;
                  Object var48 = var47.put(var56, var58);
               }

               return;
            }

            var1.cancel();
         }
      }
   }
}
