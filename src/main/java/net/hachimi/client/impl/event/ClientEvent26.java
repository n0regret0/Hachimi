package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public class ClientEvent26 extends Event {
   private static final ClientEvent26 CLIENTEVENT26;
   public BlockPos blockPos;
   public Block block;

   public static ClientEvent26 method2080(BlockPos var0, Block var1) {
      CLIENTEVENT26.blockPos = var0;
      CLIENTEVENT26.block = var1;
      return CLIENTEVENT26;
   }

   static {
      ClientEvent26 var0 = new ClientEvent26();
      CLIENTEVENT26 = var0;
   }
}
