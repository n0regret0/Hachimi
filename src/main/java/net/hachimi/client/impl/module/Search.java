package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnChunkDataEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.ClientWorldSetBlockStateEvent;
import net.hachimi.client.impl.event.ClientWorldUnloadBlockEntitiesEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.ServerPlayerEntityMoveToWorldEvent;
import net.hachimi.client.util.Helper118;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.ColorHelper.Argb;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class Search extends Toggle {
   private final Map<BlockPos, BlockState> map;
   private final ExecutorService executorService;
   private boolean flag;
   Config<List<Block>> config1;
   Config<Boolean> config2;
   Config<Float> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   private static final String a = "This module may cause lag when loading new chunks";

   public Search() {
      super("Search", "Highlights specified blocks in the world", COMBATMISCEnum.RENDER);
      ConcurrentHashMap var20 = new ConcurrentHashMap();
      this.map = var20;
      ExecutorService var21 = Executors.newSingleThreadExecutor();
      this.executorService = var21;
      Block[] var75 = new Block[26];
      Block var10 = Blocks.NETHER_PORTAL;
      var75[0] = var10;
      Block var130 = Blocks.END_PORTAL;
      var75[1] = var130;
      Block var131 = Blocks.ENDER_CHEST;
      var75[2] = var131;
      Block var132 = Blocks.CHEST;
      var75[3] = var132;
      Block var133 = Blocks.TRAPPED_CHEST;
      var75[4] = var133;
      Block var134 = Blocks.DISPENSER;
      var75[5] = var134;
      Block var135 = Blocks.DROPPER;
      var75[6] = var135;
      Block var136 = Blocks.SHULKER_BOX;
      var75[7] = var136;
      Block var137 = Blocks.BLACK_SHULKER_BOX;
      var75[8] = var137;
      Block var138 = Blocks.BLUE_SHULKER_BOX;
      var75[9] = var138;
      Block var139 = Blocks.LIGHT_BLUE_SHULKER_BOX;
      var75[10] = var139;
      Block var140 = Blocks.GREEN_SHULKER_BOX;
      var75[11] = var140;
      Block var141 = Blocks.CYAN_SHULKER_BOX;
      var75[12] = var141;
      Block var142 = Blocks.BROWN_SHULKER_BOX;
      var75[13] = var142;
      Block var143 = Blocks.GRAY_SHULKER_BOX;
      var75[14] = var143;
      Block var144 = Blocks.LIGHT_GRAY_SHULKER_BOX;
      var75[15] = var144;
      Block var145 = Blocks.LIME_SHULKER_BOX;
      var75[16] = var145;
      Block var146 = Blocks.MAGENTA_SHULKER_BOX;
      var75[17] = var146;
      Block var147 = Blocks.ORANGE_SHULKER_BOX;
      var75[18] = var147;
      Block var148 = Blocks.PINK_SHULKER_BOX;
      var75[19] = var148;
      Block var149 = Blocks.PURPLE_SHULKER_BOX;
      var75[20] = var149;
      Block var150 = Blocks.RED_SHULKER_BOX;
      var75[21] = var150;
      Block var151 = Blocks.WHITE_SHULKER_BOX;
      var75[22] = var151;
      Block var152 = Blocks.YELLOW_SHULKER_BOX;
      var75[23] = var152;
      Block var153 = Blocks.SPAWNER;
      var75[24] = var153;
      Block var154 = Blocks.END_PORTAL_FRAME;
      var75[25] = var154;
      BlockListConfig var36 = new BlockListConfig("Blocks", "Valid search blocks", var75);
      Config var23 = this.register(var36);
      this.config1 = var23;
      Boolean var79 = false;
      BooleanConfig var37 = new BooleanConfig("Tracers", "Draws tracers to highlighted blocks", var79);
      Config var25 = this.register(var37);
      this.config2 = var25;
      Float var83 = 1.0F;
      Float var99 = 1.0F;
      Float var129 = 5.0F;
      NumberConfig var38 = new NumberConfig<>("Width", "The line width of the tracer", var83, var99, var129, () -> this.config2.getValue());
      Config var27 = this.register(var38);
      this.config6 = var27;
      Boolean var87 = true;
      BooleanConfig var39 = new BooleanConfig("Fill", "Fills the render", var87);
      Config var29 = this.register(var39);
      this.config7 = var29;
      Boolean var91 = false;
      BooleanConfig var40 = new BooleanConfig("SoftReload", "Reloads without clearing the renders", var91);
      Config var31 = this.register(var40);
      this.config8 = var31;
      Boolean var95 = true;
      BooleanConfig var41 = new BooleanConfig("Asynchronous", "Performs calculations on separate threads", var95);
      Config var33 = this.register(var41);
      this.config9 = var33;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.getNetworkHandler() != null) {
            if (this.config9.getValue()) {
               Future var13 = this.executorService.submit(this::execute59);
            } else {
               this.execute59();
            }
         }
      }
   }

   private void execute59() {
      for (WorldChunk var7 : Helper134.getList2103()) {
         int var8 = var7.getPos().getStartX();
         int var9 = var7.getPos().getStartZ();
         int var10 = var7.getBottomY();

         while (true) {
            int var29 = var10;
            int var52 = var7.getTopY();
            if (var29 >= var52) {
               break;
            }

            int var11 = var8;

            while (true) {
               int var31 = var11;
               int var54 = var8 + 16;
               if (var31 >= var54) {
                  var10++;
                  break;
               }

               int var12 = var9;

               while (true) {
                  int var33 = var12;
                  int var56 = var9 + 16;
                  if (var33 >= var56) {
                     var11++;
                     break;
                  }

                  int var68 = var11;
                  int var4 = var10;
                  int var5 = var12;
                  BlockPos var34 = new BlockPos(var68, var4, var5);
                  BlockPos var13 = var34;
                  WorldChunk var35 = var7;
                  BlockPos var57 = var13;
                  BlockState var14 = var35.getBlockState(var57);
                  if (!var14.isAir()) {
                     BlockState var58 = var14;
                     if (this.method940(var58)) {
                        Map var42 = this.map;
                        BlockPos var59 = var13;
                        if (!var42.containsKey(var59)) {
                           Map var45 = this.map;
                           BlockPos var60 = var13;
                           BlockState var69 = var14;
                           Object var46 = var45.put(var60, var69);
                        }
                     }
                  }

                  var12++;
               }
            }
         }
      }

      MINECRAFTCLIENT.executeSync(() -> Helper118.setValue85(this.config8.getValue()));
      if (!this.flag) {
         String var65 = Formatting.RED + a;
         this.setValue55(var65);
         this.flag = true;
      }
   }

   @Override
   public String getModuleData() {
      return String.valueOf(this.map.size());
   }

   @Override
   public void onDisable() {
      this.map.clear();
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.map.clear();
   }

   @EventListener
   public void onServerPlayerEntityMoveToWorldEvent(ServerPlayerEntityMoveToWorldEvent var1) {
      this.map.clear();
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnChunkDataEvent(ClientPlayNetworkHandlerOnChunkDataEvent var1) {
      Chunk var7 = var1.getChunk434();
      if (var7 != null) {
         int var8 = var7.getPos().getStartX();
         int var9 = var7.getPos().getStartZ();
         int var10 = var7.getBottomY();

         while (true) {
            int var25 = var10;
            int var43 = var7.getTopY();
            if (var25 >= var43) {
               return;
            }

            int var11 = var8;

            while (true) {
               int var27 = var11;
               int var45 = var8 + 16;
               if (var27 >= var45) {
                  var10++;
                  break;
               }

               int var12 = var9;

               while (true) {
                  int var29 = var12;
                  int var47 = var9 + 16;
                  if (var29 >= var47) {
                     var11++;
                     break;
                  }

                  int var53 = var11;
                  int var5 = var10;
                  int var6 = var12;
                  BlockPos var30 = new BlockPos(var53, var5, var6);
                  BlockPos var13 = var30;
                  Chunk var31 = var7;
                  BlockPos var48 = var13;
                  BlockState var14 = var31.getBlockState(var48);
                  if (!var14.isAir()) {
                     BlockState var49 = var14;
                     if (this.method940(var49)) {
                        Map var38 = this.map;
                        BlockPos var50 = var13;
                        if (!var38.containsKey(var50)) {
                           Map var41 = this.map;
                           BlockPos var51 = var13;
                           BlockState var54 = var14;
                           Object var42 = var41.put(var51, var54);
                        }
                     }
                  }

                  var12++;
               }
            }
         }
      }
   }

   @EventListener
   public void onClientWorldUnloadBlockEntitiesEvent(ClientWorldUnloadBlockEntitiesEvent var1) {
      boolean var6 = this.map.entrySet().removeIf(var1x -> {
         BlockPos var6x = var1x.getKey();
         return var1.method438(var6x);
      });
   }

   @EventListener
   public void onClientWorldSetBlockStateEvent(ClientWorldSetBlockStateEvent var1) {
      BlockState var12 = var1.getBlockState377();
      if (this.method940(var12)) {
         Map var10 = this.map;
         BlockPos var16 = var1.getBlockPos406();
         BlockState var17 = var1.getBlockState377();
         Object var11 = var10.putIfAbsent(var16, var17);
      } else {
         Map var7 = this.map;
         BlockPos var14 = var1.getBlockPos406();
         Object var8 = var7.remove(var14);
      }
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      Config var4 = var1.getConfig97();
      Config var9 = this.config1;
      if (var4 == var9) {
         StageEvent.EventStage var6 = var1.getStage();
         StageEvent.EventStage var10 = StageEvent.EventStage.POST;
         if (var6 == var10) {
            this.execute53();
            this.execute52();
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.getCameraEntity() instanceof PlayerEntity var20) {
         if (var1.helper6 != null) {
            LinesSidesEnum var120;
            label49: {
               label58: {
                  if (!this.config2.getValue()) {
                     Search var332 = this;
                     Config var333 = var332.config7;
                     Object var334 = var333.getValue();
                     Boolean var335 = (Boolean)var334;
                     boolean var336 = var335;
                     if (var336) {
                        break label58;
                     }
                  } else {
                     Vector3f var42 = new Vector3f(0.0F, 0.0F, 1.0F);
                     Vector3f var320 = var42;
                     if (MINECRAFTCLIENT.options.getBobView().getValue() && !Freecam.getFreecamModule1504().isFlag84()) {
                        MatrixStack var51 = new MatrixStack();
                        MatrixStack var22 = var51;
                        float var23 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                        float var56 = var20.horizontalSpeed;
                        float var123 = var20.prevHorizontalSpeed;
                        float var24 = var56 - var123;
                        float var59 = var20.horizontalSpeed;
                        float var124 = var24;
                        float var177 = var23;
                        float var125 = var124 * var177;
                        float var25 = var59 + var125;
                        float var61 = var23;
                        float var127 = var20.prevStrideDistance;
                        float var179 = var20.strideDistance;
                        float var26 = MathHelper.lerp(var61, var127, var179);
                        MatrixStack var63 = var22;
                        float var130 = MathHelper.sin(var25 * 3.1415927F);
                        float var181 = var26;
                        double var136 = -(var130 * var181) * 0.5;
                        float var219 = MathHelper.cos(var25 * 3.1415927F);
                        float var239 = var26;
                        double var222 = Math.abs(var219 * var239);
                        var63.translate(var136, var222, 0.0);
                        MatrixStack var64 = var22;
                        RotationAxis var138 = RotationAxis.POSITIVE_Z;
                        float var184 = MathHelper.sin(var25 * 3.1415927F);
                        float var225 = var26;
                        float var186 = var184 * var225 * 3.0F;
                        Quaternionf var139 = var138.rotationDegrees(var186);
                        var64.multiply(var139);
                        MatrixStack var65 = var22;
                        RotationAxis var140 = RotationAxis.POSITIVE_X;
                        float var190 = MathHelper.cos(var25 * 3.1415927F - 0.2F);
                        float var229 = var26;
                        float var193 = Math.abs(var190 * var229) * 5.0F;
                        Quaternionf var141 = var140.rotationDegrees(var193);
                        var65.multiply(var141);
                        Vector3f var66 = var320;
                        Matrix4f var145 = var22.peek().getPositionMatrix().invert();
                        Vector3f var67 = var66.mulPosition(var145);
                     }

                     double var196 = var320.x;
                     double var242 = var320.y;
                     double var258 = var320.z;
                     Vec3d var68 = new Vec3d(var196, var242, var258);
                     float var154 = (float)Math.toRadians(MINECRAFTCLIENT.gameRenderer.getCamera().getPitch());
                     Vec3d var69 = var68.rotateX(var154);
                     float var163 = (float)Math.toRadians(MINECRAFTCLIENT.gameRenderer.getCamera().getYaw());
                     Vec3d var70 = var69.rotateY(var163);
                     Vec3d var167 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
                     Vec3d var322 = var70.add(var167);

                     for (Entry var327 : this.map.entrySet()) {
                        BlockPos var329 = (BlockPos)var327.getKey();
                        BlockPos var173 = var329;
                        BlockState var214 = (BlockState)var327.getValue();
                        Color var331 = this.method1733(var173, var214, 255);
                        Helper6 var119 = var1.helper6;
                        double var175 = var322.x;
                        double var236 = var322.y;
                        double var255 = var322.z;
                        double var272 = var329.getX() + 0.5;
                        double var286 = var329.getY() + 0.5;
                        double var300 = var329.getZ() + 0.5;
                        Color var310 = var331;
                        double var318 = this.config6.getValue().floatValue();
                        var119.method104(var175, var236, var255, var272, var286, var300, var310, var318);
                     }

                     Search var78 = this;
                     Config var79 = var78.config7;
                     Object var80 = var79.getValue();
                     Boolean var81 = (Boolean)var80;
                     boolean var82 = var81;
                     if (var82) {
                        break label58;
                     }
                  }

                  var120 = LinesSidesEnum.Lines;
                  break label49;
               }

               var120 = LinesSidesEnum.Both;
            }

            LinesSidesEnum var321 = var120;

            for (Entry var325 : this.map.entrySet()) {
               BlockPos var326 = (BlockPos)var325.getKey();
               BlockState var97 = (BlockState)var325.getValue();
               ClientWorld var169 = MINECRAFTCLIENT.world;
               BlockPos var198 = var326;
               VoxelShape var328 = var97.getOutlineShape(var169, var198);
               if (!var328.isEmpty()) {
                  Box var330 = var328.getBoundingBox();
                  double var201 = var326.getX();
                  double var245 = var330.minX;
                  double var203 = var201 + var245;
                  double var249 = var326.getY();
                  double var261 = var330.minY;
                  double var251 = var249 + var261;
                  double var265 = var326.getZ();
                  double var274 = var330.minZ;
                  double var267 = var265 + var274;
                  double var278 = var326.getX();
                  double var288 = var330.maxX;
                  double var280 = var278 + var288;
                  double var292 = var326.getY();
                  double var302 = var330.maxY;
                  double var294 = var292 + var302;
                  double var306 = var326.getZ();
                  double var311 = var330.maxZ;
                  double var308 = var306 + var311;
                  Box var103 = new Box(var203, var251, var267, var280, var294, var308);
                  Box var27 = var103;
                  BlockPos var170 = var326;
                  BlockState var207 = (BlockState)var325.getValue();
                  Color var28 = this.method1733(var170, var207, 40);
                  BlockPos var171 = var326;
                  BlockState var210 = (BlockState)var325.getValue();
                  Color var29 = this.method1733(var171, var210, 145);
                  Helper6 var109 = var1.helper6;
                  Box var172 = var27;
                  Color var211 = var28;
                  Color var233 = var29;
                  LinesSidesEnum var253 = var321;
                  var109.method121(var172, var211, var233, var253);
               }
            }
         }
      }
   }

   private Color method1733(BlockPos var1, BlockState var2, int var3) {
      ClientWorld var26 = MINECRAFTCLIENT.world;
      int var10 = var2.getMapColor(var26, var1).color;
      Block var17 = var2.getBlock();
      Block var27 = Blocks.NETHER_PORTAL;
      if (var17 == var27) {
         var10 = -7141377;
      }

      int var11 = Argb.getRed(var10);
      int var12 = Argb.getGreen(var10);
      int var13 = Argb.getBlue(var10);
      int var28 = var11;
      int var7 = var12;
      int var8 = var13;
      return new Color(var28, var7, var8, var3);
   }

   private boolean method940(BlockState var1) {
      BlockListConfig var5 = (BlockListConfig)this.config1;
      Block var7 = var1.getBlock();
      return var5.contains(var7);
   }
}
