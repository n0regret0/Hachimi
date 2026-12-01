package net.hachimi.client.impl.module;

import com.google.common.collect.Maps;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.EnumSet;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientWorldAddEntityEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.ServerPlayerEntityMoveToWorldEvent;
import net.hachimi.client.impl.manager.LastDeathManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper139;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.ToJsonHelper2;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Action;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Waypoints extends Toggle {
   private static Waypoints waypointsModule;
   private final Map<UUID, PlayerEntity> map;
   private final Map<UUID, PlayerEntity> map1;
   private final DecimalFormat decimalFormat;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<LinesSidesEnum> config7;
   Config<Color> config8;
   Config<Color> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;

   public Waypoints() {
      super("Waypoints", "Renders a waypoint at marked locations", COMBATMISCEnum.RENDER);
      ConcurrentMap var26 = Maps.newConcurrentMap();
      this.map = var26;
      ConcurrentMap var27 = Maps.newConcurrentMap();
      this.map1 = var27;
      DecimalFormat var28 = new DecimalFormat("0.0");
      this.decimalFormat = var28;
      Boolean var102 = false;
      BooleanConfig var47 = new BooleanConfig("LogoutPoints", "Marks the position of player logouts", var102);
      Config var30 = this.register(var47);
      this.config2 = var30;
      Boolean var106 = false;
      BooleanConfig var48 = new BooleanConfig("3C3U", "If you are playing 3c3u.org, enable this.", var106, () -> this.config2.getValue());
      Config var32 = this.register(var48);
      this.config6 = var32;
      LinesSidesEnum var109 = LinesSidesEnum.Both;
      LinesSidesEnum[] var132 = LinesSidesEnum.values();
      EnumConfig var49 = new EnumConfig<>("Shape", "How the shapes are rendered.", var109, var132, () -> this.config2.getValue());
      Config var34 = this.register(var49);
      this.config7 = var34;
      Color var112 = new Color(0, 0, 0, 70);
      ColorConfig var50 = new ColorConfig("Side", "Color of side", var112, () -> this.config2.getValue());
      Config var36 = this.register(var50);
      this.config8 = var36;
      Color var115 = new Color(0, 0, 0, 100);
      ColorConfig var51 = new ColorConfig("Line", "Color of line", var115, () -> this.config2.getValue());
      Config var38 = this.register(var51);
      this.config9 = var38;
      Boolean var119 = false;
      BooleanConfig var52 = new BooleanConfig("DeathPoints", "Marks the position of player deaths", var119);
      Config var40 = this.register(var52);
      this.config10 = var40;
      Boolean var123 = true;
      BooleanConfig var53 = new BooleanConfig("Coords", "Shows the coordinates of the waypoint", var123);
      Config var42 = this.register(var53);
      this.config11 = var42;
      Boolean var127 = true;
      BooleanConfig var54 = new BooleanConfig("Distance", "Shows the distance to the waypoint", var127);
      Config var44 = this.register(var54);
      this.config12 = var44;
      waypointsModule = this;
   }

   public static Waypoints getWaypointsModule1787() {
      return waypointsModule;
   }

   @Override
   public void onDisable() {
      Managers.lastDeathManager.execute731();
      this.map.clear();
      this.map1.clear();
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.onDisable();
   }

   @EventListener
   public void onServerPlayerEntityMoveToWorldEvent(ServerPlayerEntityMoveToWorldEvent var1) {
      this.onDisable();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config2.getValue()) {
            Packet var5 = var1.getPacket417();
            if (var5 instanceof BundleS2CPacket) {
               for (Packet var30 : ((BundleS2CPacket)var5).getPackets()) {
                  this.setValue612(var30);
               }
            } else {
               Packet var29 = var1.getPacket417();
               this.setValue612(var29);
            }
         }
      }
   }

   public void setValue612(Packet<?> var1) {
      if (var1 instanceof PlayerListS2CPacket var5) {
         EnumSet var16 = var5.getActions();
         Action var3 = Action.ADD_PLAYER;
         if (var16.contains(var3)) {
            if (this.config6.getValue()) {
               return;
            }

            for (Entry var8 : var5.getPlayerAdditionEntries()) {
               for (UUID var10 : this.map1.keySet()) {
                  UUID var40 = var10;
                  UUID var81 = var8.profile().getId();
                  if (var40.equals(var81)) {
                     Map var43 = this.map1;
                     UUID var82 = var10;
                     Object var44 = var43.remove(var82);
                  }
               }
            }

            this.map.clear();
            return;
         }

         Packet var47 = var1;
         boolean var48 = var47 instanceof PlayerRemoveS2CPacket;
         if (!var48) {
            return;
         }
      } else {
         Packet var90 = var1;
         boolean var91 = var90 instanceof PlayerRemoveS2CPacket;
         if (!var91) {
            return;
         }
      }

      for (UUID var87 : ((PlayerRemoveS2CPacket)var1).profileIds()) {
         for (UUID var89 : this.map.keySet()) {
            UUID var70 = var89;
            UUID var83 = var87;
            if (var70.equals(var83)) {
               Map var73 = this.map;
               UUID var84 = var89;
               PlayerEntity var11 = (PlayerEntity)var73.get(var84);
               Map var77 = this.map1;
               UUID var85 = var89;
               PlayerEntity var4 = var11;
               Object var78 = var77.putIfAbsent(var85, var4);
            }
         }
      }

      this.map.clear();
   }

   @EventListener
   public void onClientWorldAddEntityEvent(ClientWorldAddEntityEvent var1) {
      if (this.config6.getValue() && var1.getEntity350() instanceof PlayerEntity var4) {
         for (UUID var6 : this.map1.keySet()) {
            UUID var26 = var6;
            UUID var34 = var4.getGameProfile().getId();
            if (var26.equals(var34)) {
               Map var29 = this.map1;
               UUID var35 = var6;
               Object var30 = var29.remove(var35);
               this.map.clear();
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var7 == var3) {
         if (MINECRAFTCLIENT.world != null) {
            for (PlayerEntity var6 : MINECRAFTCLIENT.world.getPlayers()) {
               if (var6 != null) {
                  PlayerEntity var20 = var6;
                  ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
                  if (!var20.equals(var26)) {
                     Map var23 = this.map;
                     UUID var29 = var6.getGameProfile().getId();
                     PlayerEntity var4 = var6;
                     Object var24 = var23.put(var29, var4);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      if (var1.getLivingEntity372() instanceof ClientPlayerEntity && this.config10.getValue()) {
         String var25;
         if (MINECRAFTCLIENT.isInSingleplayer()) {
            var25 = "Singleplayer";
         } else {
            var25 = Managers.singleplayerManager.getString81();
         }

         String var10 = var25;
         boolean var22 = Managers.lastDeathManager.isFlag727();
         LastDeathManager var23 = Managers.lastDeathManager;
         String var29 = var10;
         int var30 = Helper139.method76();
         double var32 = MINECRAFTCLIENT.player.getX();
         double var35 = MINECRAFTCLIENT.player.getY();
         double var38 = MINECRAFTCLIENT.player.getZ();
         ToJsonHelper2 var3 = new ToJsonHelper2("Last Death", var29, var30, var32, var35, var38);
         var23.setValue724(var3);
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (var1.helper6 != null) {
            for (ToJsonHelper2 var71 : Managers.lastDeathManager.getList732()) {
               String var52;
               if (MINECRAFTCLIENT.isInSingleplayer()) {
                  var52 = "Singleplayer";
               } else {
                  var52 = Managers.singleplayerManager.getString81();
               }

               String var72 = var52;
               String var47 = var71.getString81();
               String var55 = var72;
               if (var47.equalsIgnoreCase(var55)) {
                  int var49 = Helper139.method76();
                  int var57 = var71.method76();
                  if (var49 == var57) {
                     Vec3d var62 = var71.getVec3d349();
                     String var67 = var71.getName();
                     this.method1788(var1, var62, var67, false);
                  }
               }
            }

            if (this.config2.getValue()) {
               for (UUID var8 : this.map1.keySet()) {
                  Map var35 = this.map1;
                  UUID var3 = var8;
                  PlayerEntity var9 = (PlayerEntity)var35.get(var3);
                  if (var9 != null) {
                     Vec3d var59 = var9.getPos();
                     String var65 = var9.getName().getString() + "'s Logout";
                     boolean var68 = var9.isCrawling();
                     this.method1788(var1, var59, var65, var68);
                  }
               }
            }
         }
      }
   }

   private void method1788(GameRendererRenderWorldEvent2 var1, Vec3d var2, String var3, boolean var4) {
      Box var44;
      if (var4) {
         var44 = EntityDimensions.changing(0.6F, 0.6F).withEyeHeight(0.4F).getBoxAt(var2);
      } else {
         var44 = EntityDimensions.fixed(0.6F, 2.2F).getBoxAt(var2);
      }

      Box var14 = var44;
      double var22 = var14.maxX;
      double var60 = var14.minX;
      double var15 = (var22 - var60) / 2.0;
      Helper6 var29 = var1.helper6;
      Box var46 = var14;
      Color var67 = this.config8.getValue();
      Color var86 = this.config9.getValue();
      LinesSidesEnum var93 = this.config7.getValue();
      var29.method121(var46, var67, var86, var93);
      int var17 = (int)Math.sqrt(MINECRAFTCLIENT.player.squaredDistanceTo(var2));
      String var37 = var3;
      String var56;
      if (this.config11.getValue()) {
         Object[] var70 = new Object[3];
         DecimalFormat var105 = this.decimalFormat;
         double var114 = var2.getX();
         String var106 = var105.format(var114);
         var70[0] = var106;
         DecimalFormat var108 = this.decimalFormat;
         double var117 = var2.getY();
         String var109 = var108.format(var117);
         var70[1] = var109;
         DecimalFormat var111 = this.decimalFormat;
         double var120 = var2.getZ();
         String var112 = var111.format(var120);
         var70[2] = var112;
         var56 = String.format(" XYZ %s %s %s", var70);
      } else {
         var56 = "";
      }

      String var83;
      if (this.config12.getValue()) {
         Object[] var90 = new Object[1];
         Integer var123 = var17;
         var90[0] = var123;
         var83 = String.format(" %sm", var90);
      } else {
         var83 = "";
      }

      String var135 = var83;
      String var136 = var56;
      String var137 = var37;
      String var18 = "§7" + var137 + var136 + var135;
      MatrixStack var40 = var1.getMatrixStack135();
      String var55 = var18;
      double var79 = var14.minX;
      double var98 = var15;
      double var81 = var79 + var98;
      double var103 = var14.maxY + 0.4;
      double var127 = var14.minZ;
      double var12 = var15;
      double var129 = var127 + var12;
      Helper12.method197(var40, var55, var81, var103, var129, -1);
   }
}
