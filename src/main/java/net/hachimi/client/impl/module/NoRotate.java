package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnPlayerPosiEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper40;
import net.hachimi.eventbus.annotation.EventListener;

public class NoRotate extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   private float[] array;

   public NoRotate() {
      super("NoRotate", "Prevents server from forcing rotations", COMBATMISCEnum.PLAYER);
      Boolean var33 = false;
      BooleanConfig var18 = new BooleanConfig("ApplyRotate", "Apply server rotate silent", var33);
      Config var13 = this.register(var18);
      this.config1 = var13;
      Boolean var37 = false;
      BooleanConfig var19 = new BooleanConfig("PositionAdjust", "Adjusts outgoing rotation packets", var37);
      Config var15 = this.register(var19);
      this.config2 = var15;
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnPlayerPosiEvent(ClientPlayNetworkHandlerOnPlayerPosiEvent var1) {
      float[] var26 = new float[2];
      float var30 = var1.method137();
      var26[0] = var30;
      float var32 = var1.method363();
      var26[1] = var32;
      this.array = var26;
      var1.cancel();
      if (this.config2.getValue()) {
         float var6 = Managers.manager8.method366();
         float var7 = Managers.manager8.method687();
         if (Managers.manager8.isFlag87()) {
            var6 = Managers.manager8.method137();
            var7 = Managers.manager8.method363();
         }

         float var27 = var6;
         var1.setValue358(var27);
         float var28 = var7;
         var1.setValue364(var28);
      }
   }

   @EventListener(priority = -99999)
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (this.config1.getValue() && this.array != null) {
         Manager8 var14 = Managers.manager8;
         float var18 = this.array[0];
         float var21 = this.array[1];
         Helper40 var3 = new Helper40(114514, var18, var21);
         var14.setValue681(var3);
         Object var16 = null;
         this.array = (float[])var16;
      }
   }
}
