package net.hachimi.client.util;

import java.util.ArrayList;
import net.hachimi.client.impl.manager.HoleTrackerManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;

public class Helper37 implements Runnable {
   private final Mutable blockPos = new Mutable();
   private final HoleTrackerManager holeTrackerManager;

   public Helper37(HoleTrackerManager var1) {
      this.holeTrackerManager = var1;
   }

   @Override
   public void run() {
      while (!Thread.currentThread().isInterrupted()) {
         try {
            this.execute601();
         } catch (Throwable ignored) {
         }

         try {
            Thread.sleep(50L);
         } catch (InterruptedException var10) {
            Thread.currentThread().interrupt();
            return;
         }
      }
   }

   public void execute601() {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5 != null && var5.player != null) {
         if (var5.world != null) {
            ArrayList<Helper142> var6 = new ArrayList<>();
            BlockPos var7 = var5.player.getBlockPos();

            for (int var8 = -16; var8 < 16; var8++) {
               for (int var9 = -16; var9 < 16; var9++) {
                  for (int var10 = -16; var10 < 16; var10++) {
                     this.blockPos.set(var7.getX() + var8, var7.getY() + var9, var7.getZ() + var10);
                     Helper142 var11 = HoleTrackerManager.method602(this.blockPos, (Direction)null);
                     if (var11 != null && var6.stream().noneMatch(var1 -> {
                        Box var4x = var11.getBox2169();
                        Box var6x = var1.getBox2169();
                        return var4x.intersects(var6x);
                     })) {
                        var6.add(var11);
                     }
                  }
               }
            }

            this.holeTrackerManager.setValue604(var6);
         }
      }
   }
}
