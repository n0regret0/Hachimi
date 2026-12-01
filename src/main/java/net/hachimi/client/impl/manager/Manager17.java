package net.hachimi.client.impl.manager;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.init.Managers;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;

public class Manager17 implements Interface30 {
   private PlayerEntity playerEntity;

   public PlayerEntity method578(float var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player == null) {
            return null;
         }

         PlayerEntity var5 = null;
         double var6 = 1.7976931348623157E308;

         for (PlayerEntity var9 : MINECRAFTCLIENT.world.getPlayers()) {
            PlayerEntity var29 = var9;
            ClientPlayerEntity var49 = MINECRAFTCLIENT.player;
            if (var29 != var49 && var9.isAlive() && !var9.isRemoved()) {
               MsgManager var34 = Managers.msgManager;
               String var52 = var9.getName().getString();
               if (!var34.method56(var52)) {
                  ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
                  PlayerEntity var53 = var9;
                  double var10 = var37.squaredDistanceTo(var53);
                  double var40 = var10;
                  double var55 = MathHelper.square(var1);
                  if (!(var40 > var55)) {
                     double var43 = var10;
                     double var57 = var6;
                     if (var43 < var57) {
                        var5 = var9;
                        var6 = var10;
                     }
                  }
               }
            }
         }

         return var5;
      } else {
         return null;
      }
   }

   public PlayerEntity method579(float var1) {
      PlayerEntity var5 = this.method578(var1);
      this.playerEntity = var5;
      return var5;
   }

   public void execute51() {
      Object var2 = null;
      this.playerEntity = (PlayerEntity)var2;
   }

   public boolean isFlag84() {
      boolean var9;
      if (this.playerEntity != null && this.playerEntity.isAlive() && !this.playerEntity.isRemoved()) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public PlayerEntity getPlayerEntity580() {
      return this.playerEntity;
   }
}
