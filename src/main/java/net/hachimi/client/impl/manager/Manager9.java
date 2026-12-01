package net.hachimi.client.impl.manager;

import java.util.Arrays;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.model.Data6;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;

public class Manager9 implements Interface30 {
   private Data6 data6;
   private final int[] array;
   private int intVal;
   private boolean flag;
   private final Helper98 helper98;

   public Manager9() {
      int[] var8 = new int[4];
      this.array = var8;
      Helper98 var9 = new Helper98();
      this.helper98 = var9;
      EventBus.INSTANCE.subscribe(this);
      Arrays.fill(this.array, -1);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof CommonPingS2CPacket var9) {
         if (this.intVal > 3) {
            return;
         }

         int var52 = var9.getParameter();
         int[] var29 = this.array;
         int var36 = this.intVal;
         int var40 = var52;
         var29[var36] = var40;
         int var38 = this.intVal + 1;
         this.intVal = var38;
         if (this.intVal == 4) {
            this.execute51();
         }
      } else if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var10) {
         double var44 = var10.getX();
         double var47 = var10.getY();
         double var49 = var10.getZ();
         Vec3d var4 = new Vec3d(var44, var47, var49);
         long var42 = System.currentTimeMillis();
         int var46 = var10.getTeleportId();
         Data6 var3 = new Data6(var4, var42, var46);
         this.data6 = var3;
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      Arrays.fill(this.array, -1);
      this.intVal = 0;
      this.flag = false;
   }

   private void execute51() {
      for (int var4 = 0; var4 < 4; var4++) {
         int[] var7 = this.array;
         int var12 = var4;
         int var8 = var7[var12];
         int var14 = -var4;
         if (var8 != var14) {
            Manager9 var9 = this;
            boolean var15 = true;
            var9.flag = var15;
            String var11 = "Server is running GrimAC.";
            Hachimi.info(var11);
            return;
         }
      }

      Manager9 var16 = this;
      boolean var18 = true;
      var16.flag = var18;
      String var17 = "Server is running GrimAC.";
      Hachimi.info(var17);
   }

   public boolean isFlag84() {
      return this.flag;
   }

   public boolean isFlag86() {
      AntiCheat var4 = AntiCheat.getAntiCheatModule756();
      float var7;
      if (var4 != null) {
         var7 = var4.method137();
      } else {
         var7 = 0.0F;
      }

      float var5 = var7;
      Helper98 var9 = this.helper98;
      Float var13 = var5 * 50.0F;
      return var9.method1912(var13);
   }

   public void execute52() {
      this.helper98.execute1919();
   }

   public boolean method348(long var1) {
      boolean var12;
      if (this.data6 != null && this.data6.method535() >= var1) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }
}
