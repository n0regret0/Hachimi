package net.hachimi.client.impl.module;

import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerInteraEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerInteraEvent2;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.math.BlockPos;

public class NoInteract extends Toggle {
   private static NoInteract noInteractModule;
   Config<List<Block>> config1;
   Config<Boolean> config2;

   public NoInteract() {
      super("NoInteract", "Prevents player from interacting with certain objects", COMBATMISCEnum.PLAYER);
      Block[] var34 = new Block[0];
      BlockListConfig var19 = new BlockListConfig("Blacklist", "Valid block blacklist", var34);
      Config var14 = this.register(var19);
      this.config1 = var14;
      Boolean var38 = true;
      BooleanConfig var20 = new BooleanConfig("Border", "Prevents interacting with the world border", var38);
      Config var16 = this.register(var20);
      this.config2 = var16;
      noInteractModule = this;
   }

   public static NoInteract getNoInteractModule1520() {
      return noInteractModule;
   }

   @EventListener
   public void onClientPlayerInteractionManagerInteraEvent(ClientPlayerInteractionManagerInteraEvent var1) {
      if (MINECRAFTCLIENT.world != null) {
         BlockPos var4 = var1.getBlockHitResult411().getBlockPos();
         ClientWorld var11 = MINECRAFTCLIENT.world;
         BlockPos var3 = var4;
         BlockState var5 = var11.getBlockState(var3);
         BlockListConfig var15 = (BlockListConfig)this.config1;
         Block var19 = var5.getBlock();
         if (var15.contains(var19)) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         Packet var4 = var1.getPacket417();
         if (var4 instanceof PlayerInteractBlockC2SPacket) {
            BlockPos var6 = ((PlayerInteractBlockC2SPacket)var4).getBlockHitResult().getBlockPos();
            ClientWorld var21 = MINECRAFTCLIENT.world;
            BlockPos var3 = var6;
            BlockState var7 = var21.getBlockState(var3);
            BlockListConfig var25 = (BlockListConfig)this.config1;
            Block var29 = var7.getBlock();
            if (var25.contains(var29)) {
               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerInteractionManagerInteraEvent2(ClientPlayerInteractionManagerInteraEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && this.config2.getValue() && !(MINECRAFTCLIENT.player.getMainHandStack().getItem() instanceof BlockItem)) {
         var1.cancel();
      }
   }
}
