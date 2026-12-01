package net.hachimi.client.impl.module;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;

public class AntiAFK extends Rotation {
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<String> config10;
   Config<Float> config11;
   private final Interface31 interface31;
   private final Interface31 interface3112;
   private static final String a = "r [Hachimi] ";

   public AntiAFK() {
      super("AntiAFK", "Prevents the player from being kicked for AFK", COMBATMISCEnum.MISC);
      Float var92 = 5.0F;
      Float var122 = 20.0F;
      Float var135 = 120.0F;
      NumberConfig var41 = new NumberConfig<>("AFKTime", "The time before attempting actions", var92, var122, var135);
      Config var22 = this.register(var41);
      this.config1 = var22;
      Boolean var96 = true;
      BooleanConfig var42 = new BooleanConfig("Message", "Messages in chat to prevent AFK kick", var96);
      Config var24 = this.register(var42);
      this.config2 = var24;
      Boolean var100 = true;
      BooleanConfig var43 = new BooleanConfig("TabComplete", "Uses tab complete in chat to prevent AFK kick", var100);
      Config var26 = this.register(var43);
      this.config6 = var26;
      Boolean var104 = true;
      BooleanConfig var44 = new BooleanConfig("Rotate", "Rotates the player to prevent AFK kick", var104);
      Config var28 = this.register(var44);
      this.config7 = var28;
      Boolean var108 = true;
      BooleanConfig var45 = new BooleanConfig("Jump", "Jumps to prevent AFK kick", var108);
      Config var30 = this.register(var45);
      this.config8 = var30;
      Boolean var112 = false;
      BooleanConfig var46 = new BooleanConfig("AutoReply", "Replies to players messaging you in chat", var112);
      Config var32 = this.register(var46);
      this.config9 = var32;
      StringConfig var47 = new StringConfig("Reply", "The reply message for AutoReply", "I am currently AFK.", () -> this.config9.getValue());
      Config var34 = this.register(var47);
      this.config10 = var34;
      Float var120 = 5.0F;
      Float var134 = 100.0F;
      Float var138 = 1000.0F;
      NumberConfig var48 = new NumberConfig<>("Delay", "The delay between actions", var120, var134, var138);
      Config var36 = this.register(var48);
      this.config11 = var36;
      Helper98 var37 = new Helper98();
      this.interface31 = var37;
      Helper98 var38 = new Helper98();
      this.interface3112 = var38;
   }

   @Override
   public void execute54() {
      this.interface31.execute1919();
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.interface31.execute1919();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      KeyBinding[] var7 = MINECRAFTCLIENT.options.allKeys;
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         int var16 = var9;
         int var3 = var8;
         if (var16 < var3) {
            KeyBinding[] var17 = var7;
            int var44 = var9;
            if (!var17[var44].isPressed()) {
               var9++;
               continue;
            }

            this.interface31.execute1919();
            AntiAFK var23 = this;
            Interface31 var24 = var23.interface31;
            AntiAFK var45 = this;
            Config var46 = var45.config1;
            Object var47 = var46.getValue();
            Float var48 = (Float)var47;
            float var49 = var48;
            float var4 = 1000.0F;
            float var50 = var49 * var4;
            Float var51 = var50;
            boolean var25 = var24.method1912(var51);
            if (!var25) {
               break;
            }
         } else {
            AntiAFK var77 = this;
            Interface31 var78 = var77.interface31;
            AntiAFK var80 = this;
            Config var81 = var80.config1;
            Object var82 = var81.getValue();
            Float var83 = (Float)var82;
            float var84 = var83;
            float var76 = 1000.0F;
            float var85 = var84 * var76;
            Float var86 = var85;
            boolean var79 = var78.method1912(var86);
            if (!var79) {
               break;
            }
         }

         Interface31 var27 = this.interface3112;
         Number var55 = this.config11.getValue();
         if (var27.method1912(var55)) {
            if (this.config8.getValue()) {
               MINECRAFTCLIENT.player.jump();
            }

            if (this.config7.getValue()) {
               AntiAFK var41 = this;
               float var58 = MINECRAFTCLIENT.player.getYaw();
               float var61 = RANDOM.nextFloat(90.0F);
               float var72;
               if (RANDOM.nextBoolean()) {
                  var72 = 1.0F;
               } else {
                  var72 = -1.0F;
               }

               float var62 = var61 * var72;
               float var59 = var58 + var62;
               float var65 = MINECRAFTCLIENT.player.getPitch();
               float var70 = RANDOM.nextFloat(90.0F);
               float var75;
               if (RANDOM.nextBoolean()) {
                  var75 = 1.0F;
               } else {
                  var75 = -1.0F;
               }

               float var71 = var70 * var75;
               float var66 = var65 + var71;
               var41.method755(var59, var66);
            }

            this.interface3112.execute1919();
         }
         break;
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof ChatMessageS2CPacket var6 && this.config9.getValue() && var6.body().content().split(" ")[1].startsWith("whispers:")) {
         HachimiHelper2.setValue1315(a + this.config10.getValue());
      }
   }
}
