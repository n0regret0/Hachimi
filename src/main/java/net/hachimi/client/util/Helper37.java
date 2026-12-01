package net.hachimi.client.util;

import java.util.ArrayList;
import net.hachimi.client.impl.manager.HoleTrackerManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;

public class Helper37 implements Runnable {
   private static final Mutable BLOCKPOS_MUTABLE;
   private final HoleTrackerManager holeTrackerManager;

   public Helper37(HoleTrackerManager var1) {
      this.holeTrackerManager = var1;
   }

   @Override
   public void run() {
      Thread var1 = Thread.currentThread();
      boolean var3 = var1.isInterrupted();
      if (!var3) {
         do {
            try {
               this.execute601();
               Thread.sleep(50L);
            } catch (InterruptedException var10) {
               return;
            } catch (Throwable var11) {
            }

            var1 = Thread.currentThread();
            var3 = var1.isInterrupted();
         } while (!var3);
      }
   }

   public void execute601() {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5 != null && var5.player != null) {
         if (var5.world != null) {
            ArrayList<Helper142> var17 = new ArrayList<>();
            ArrayList<Helper142> var6 = var17;
            BlockPos var7 = var5.player.getBlockPos();

            for (int var8 = -16; var8 < 16; var8++) {
               for (int var9 = -16; var9 < 16; var9++) {
                  for (int var10 = -16; var10 < 16; var10++) {
                     Mutable var27 = BLOCKPOS_MUTABLE;
                     int var43 = var7.getX();
                     int var2 = var8;
                     int var44 = var43 + var2;
                     int var52 = var7.getY();
                     int var3 = var9;
                     int var53 = var52 + var3;
                     int var55 = var7.getZ();
                     int var4 = var10;
                     int var56 = var55 + var4;
                     Mutable var28 = var27.set(var44, var53, var56);
                     Mutable var29 = BLOCKPOS_MUTABLE;
                     Direction var46 = (Direction)null;
                     Helper142 var11 = HoleTrackerManager.method602(var29, var46);
                     if (var11 != null && var6.stream().noneMatch(var1 -> {
                        Box var4x = var11.getBox2169();
                        Box var6x = var1.getBox2169();
                        return var4x.intersects(var6x);
                     })) {
                        ArrayList<Helper142> var35 = var6;
                        Helper142 var49 = var11;
                        boolean var36 = var35.add(var49);
                     }
                  }
               }
            }

            HoleTrackerManager var38 = this.holeTrackerManager;
            ArrayList var50 = var6;
            var38.setValue604(var50);
         }
      }
   }

   static {
      Mutable var7 = new Mutable();
      BLOCKPOS_MUTABLE = var7;
   }
}
