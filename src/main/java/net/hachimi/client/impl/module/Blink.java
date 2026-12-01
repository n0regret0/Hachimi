package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.BundlePacketAccessor;
import net.hachimi.client.mixin.ClientWorldAccessor;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper89;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class Blink extends Toggle {
   private static Blink blinkModule;
   private final Queue<Packet<?>> queue;
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Color> config9;
   Config<Integer> config10;
   Config<Integer> config11;
   Config<ToJsonHelper> config12;
   private Helper89 helper89;
   private boolean flag;
   private Vec3d vec3d;
   private float floatVal;
   private float floatVal13;

   public Blink() {
      super("Blink", "Withholds packets from the server, creating clientside lag", COMBATMISCEnum.EXPLOIT);
      LinkedBlockingQueue var26 = new LinkedBlockingQueue();
      this.queue = var26;
      Boolean var106 = false;
      BooleanConfig var51 = new BooleanConfig("Pulse", "Releases packets at intervals", var106);
      Config var28 = this.register(var51);
      this.config1 = var28;
      Float var110 = 0.0F;
      Float var137 = 1.0F;
      Float var148 = 10.0F;
      NumberConfig var52 = new NumberConfig<>("Factor", "The factor for packet intervals", var110, var137, var148, () -> this.config1.getValue());
      Config var30 = this.register(var52);
      this.config2 = var30;
      Boolean var114 = true;
      BooleanConfig var53 = new BooleanConfig("Render", "Renders the serverside player position", var114);
      Config var32 = this.register(var53);
      this.config6 = var32;
      Boolean var118 = true;
      BooleanConfig var54 = new BooleanConfig("PauseModules", "Pause all modules", var118);
      Config var34 = this.register(var54);
      this.config7 = var34;
      Boolean var122 = true;
      BooleanConfig var55 = new BooleanConfig("Indicator", "Just add a indicator on your screen", var122);
      Config var36 = this.register(var55);
      this.config8 = var36;
      Color var125 = new Color(255, 255, 255);
      Config<Boolean> var161 = this.config8;
      Object var170 = Objects.requireNonNull(var161);
      ColorConfig var56 = new ColorConfig("Color", "The color of indicator", var125, true, true, var161::getValue);
      Config var38 = this.register(var56);
      this.config9 = var38;
      Integer var128 = -200;
      Integer var144 = 0;
      Integer var152 = 200;
      Config<Boolean> var164 = this.config8;
      Object var171 = Objects.requireNonNull(var164);
      NumberConfig var57 = new NumberConfig<>("YOffset", "", var128, var144, var152, var164::getValue);
      Config var40 = this.register(var57);
      this.config10 = var40;
      Integer var131 = -200;
      Integer var146 = 0;
      Integer var154 = 200;
      Config<Boolean> var167 = this.config8;
      Object var172 = Objects.requireNonNull(var167);
      NumberConfig var58 = new NumberConfig<>("XOffset", "", var131, var146, var154, var167::getValue);
      Config var42 = this.register(var58);
      this.config11 = var42;
      String var157 = this.getId() + "-cancel";
      ToJsonHelper var134 = new ToJsonHelper(var157, -1, this::execute59);
      MacroConfig var59 = new MacroConfig("Cancel", "Cancel the blink", var134);
      Config var44 = this.register(var59);
      this.config12 = var44;
      blinkModule = this;
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var24 = Managers.errorInHashManager;
         ToJsonHelper var48 = this.config12.getValue();
         var24.setValue561(var48);
      }
   }

   public static Blink getBlinkModule1255() {
      return blinkModule;
   }

   public static boolean isFlag87() {
      boolean var8;
      if (blinkModule == null || !blinkModule.isFlag84()) {
         var8 = false;
      } else if (blinkModule.config7.getValue()) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public void execute59() {
      if (this.isFlag84() && this.vec3d != null && MINECRAFTCLIENT.player != null) {
         this.queue.clear();
         ClientPlayerEntity var11 = MINECRAFTCLIENT.player;
         Vec3d var17 = this.vec3d;
         var11.setPosition(var17);
         ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
         float var19 = this.floatVal;
         var13.setYaw(var19);
         ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
         float var21 = this.floatVal13;
         var15.setPitch(var21);
         this.execute53();
      }
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null && this.config6.getValue()) {
         Vec3d var17 = MINECRAFTCLIENT.player.getPos();
         this.vec3d = var17;
         float var20 = MINECRAFTCLIENT.player.getYaw();
         this.floatVal = var20;
         float var23 = MINECRAFTCLIENT.player.getPitch();
         this.floatVal13 = var23;
         ClientPlayerEntity var25 = MINECRAFTCLIENT.player;
         Helper89 var24 = new Helper89(var25);
         this.helper89 = var24;
         this.helper89.execute51();
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         if (!this.queue.isEmpty()) {
            for (Packet var6 : this.queue) {
               SingleplayerManager var19 = Managers.singleplayerManager;
               Packet var2 = var6;
               var19.setValue612(var2);
            }

            this.queue.clear();
         }

         if (this.helper89 != null) {
            Helper89 var25 = this.helper89;
            UUID var30 = UUID.fromString("8667ba71-b85a-4004-af54-457a9734eed7");
            var25.setUuid(var30);
            this.helper89.execute52();
         }
      }
   }

   @EventListener
   public void onInGameHudRenderEvent(InGameHudRenderEvent var1) {
      if (!MINECRAFTCLIENT.options.hudHidden && this.config8.getValue()) {
         String var7 = "Blinking.. (" + this.queue.size() + ")";
         DrawContext var20 = var1.getDrawContext386();
         String var3 = var7;
         float var24 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0F;
         float var30 = Helper12.method71(var7) / 2.0F;
         float var25 = var24 - var30;
         float var36 = this.config11.getValue().intValue();
         float var26 = var25 + var36;
         float var41 = MINECRAFTCLIENT.getWindow().getScaledHeight() / 2.0F;
         float var46 = Helper12.method76();
         float var42 = var41 + var46;
         float var52 = this.config10.getValue().intValue();
         float var43 = var42 - var52;
         int var57 = this.config9.getValue().getRGB();
         Helper12.method195(var20, var3, var26, var43, var57);
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         Packet var4 = var1.getPacket417();
         if (var4 instanceof EntityVelocityUpdateS2CPacket) {
            int var22 = ((EntityVelocityUpdateS2CPacket)var4).getEntityId();
            int var55 = MINECRAFTCLIENT.player.getId();
            if (var22 != var55) {
               return;
            }

            var1.cancel();
         } else if (var4 instanceof ExplosionS2CPacket var6) {
            var1.cancel();
            MINECRAFTCLIENT.executeSync(() -> setValue1256(var6));
         } else if (var4 instanceof BundleS2CPacket var7) {
            ArrayList var30 = new ArrayList();
            ArrayList var8 = var30;

            for (Packet var10 : var7.getPackets()) {
               if (var10 instanceof ExplosionS2CPacket var11) {
                  MINECRAFTCLIENT.executeSync(() -> setValue1256(var11));
               } else if (!(var10 instanceof EntityVelocityUpdateS2CPacket)) {
                  ArrayList var43 = var8;
                  Packet var56 = var10;
                  boolean var44 = var43.add(var56);
               }
            }

            BundlePacketAccessor var49 = (BundlePacketAccessor)(Object)var7;
            ArrayList var59 = var8;
            var49.setIterable(var59);
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var7 == var3 && this.config1.getValue()) {
         float var16 = this.queue.size();
         float var47 = this.config2.getValue() * 10.0F;
         if (var16 > var47) {
            label30: {
               this.flag = true;
               if (!this.queue.isEmpty()) {
                  for (Packet var6 : this.queue) {
                     SingleplayerManager var30 = Managers.singleplayerManager;
                     Packet var49 = var6;
                     var30.setValue612(var49);
                  }

                  Blink var31 = this;
                  Queue var32 = var31.queue;
                  var32.clear();
                  Blink var33 = this;
                  Helper89 var34 = var33.helper89;
                  if (var34 == null) {
                     break label30;
                  }
               } else {
                  Blink var55 = this;
                  Queue var56 = var55.queue;
                  var56.clear();
                  Blink var57 = this;
                  Helper89 var58 = var57.helper89;
                  if (var58 == null) {
                     break label30;
                  }
               }

               if (MINECRAFTCLIENT.player != null) {
                  Helper89 var38 = this.helper89;
                  ClientPlayerEntity var51 = MINECRAFTCLIENT.player;
                  var38.copyPositionAndRotation(var51);
                  Helper89 var40 = this.helper89;
                  float var54 = MINECRAFTCLIENT.player.headYaw;
                  var40.setHeadYaw(var54);
               }
            }

            this.flag = false;
         }
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.execute53();
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && !MINECRAFTCLIENT.player.isRiding() && !this.flag) {
         Packet var4 = var1.getPacket417();
         if (!(var4 instanceof PlayerMoveC2SPacket)) {
            if (var4 instanceof ClientCommandC2SPacket
               || var4 instanceof HandSwingC2SPacket
               || var4 instanceof PlayerInteractEntityC2SPacket
               || var4 instanceof PlayerInteractBlockC2SPacket) {
               ClientConnectionSendImmediatelyEvent var59 = var1;
               var59.cancel();
               Blink var60 = this;
               Queue var61 = var60.queue;
               Packet var69 = var4;
               boolean var62 = var61.add(var69);
            } else if (var4 instanceof PlayerActionC2SPacket) {
               Action var54 = ((PlayerActionC2SPacket)var4).getAction();
               Action var67 = Action.RELEASE_USE_ITEM;
               if (var54 == var67) {
                  return;
               }

               var1.cancel();
               Queue var57 = this.queue;
               Packet var68 = var4;
               boolean var58 = var57.add(var68);
            } else if (var4 instanceof PlayerInteractItemC2SPacket var6) {
               Hand var33 = var6.getHand();
               Hand var3 = Hand.MAIN_HAND;
               if (var33 == var3) {
                  ComponentMap var49 = Managers.manager6.getItemStack631().getComponents();
                  ComponentType var66 = DataComponentTypes.FOOD;
                  if (var49.contains(var66)) {
                     return;
                  }
               } else {
                  Hand var35 = var6.getHand();
                  Hand var63 = Hand.OFF_HAND;
                  if (var35 == var63) {
                     ComponentMap var40 = MINECRAFTCLIENT.player.getOffHandStack().getComponents();
                     ComponentType var64 = DataComponentTypes.FOOD;
                     if (var40.contains(var64)) {
                        return;
                     }
                  }
               }

               var1.cancel();
               Queue var44 = this.queue;
               Packet var65 = var4;
               boolean var45 = var44.add(var65);
            }
         } else {
            ClientConnectionSendImmediatelyEvent var70 = var1;
            var70.cancel();
            Blink var71 = this;
            Queue var72 = var71.queue;
            Packet var74 = var4;
            boolean var73 = var72.add(var74);
         }
      }
   }

   private static void setValue1256(ExplosionS2CPacket var0) {
      if (MINECRAFTCLIENT.world != null) {
         float var26 = RANDOM.nextFloat();
         float var33 = RANDOM.nextFloat();
         float var28 = (var26 - var33) * 0.2F;
         float var13 = (1.0F + var28) * 0.7F;
         long var14 = RANDOM.nextLong();
         ClientWorldAccessor var25 = (ClientWorldAccessor)(Object)MINECRAFTCLIENT.world;
         double var31 = var0.getX();
         double var35 = var0.getY();
         double var37 = var0.getZ();
         SoundEvent var40 = SoundEvents.ENTITY_GENERIC_EXPLODE.value();
         SoundCategory var7 = SoundCategory.BLOCKS;
         float var9 = var13;
         long var11 = var14;
         var25.hookPlaySound(var31, var35, var37, var40, var7, 4.0F, var9, false, var11);
      }
   }

   public static boolean isFlag415() {
      return isFlag87();
   }
}
