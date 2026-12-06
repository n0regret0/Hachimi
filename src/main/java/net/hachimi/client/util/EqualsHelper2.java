package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class EqualsHelper2 implements Interface30 {
   private final BlockPos blockPos;
   private final Direction direction;
   private int intVal;
   private float floatVal;
   private float floatVal1;

   public EqualsHelper2(BlockPos var1, Direction var2) {
      this.blockPos = var1;
      this.direction = var2;
   }

   public static EqualsHelper2 getEqualsHelper21527() {
      BlockPos var1 = BlockPos.ORIGIN;
      Direction var2 = Direction.UP;
      return new EqualsHelper2(var1, var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }
      if (var1 instanceof EqualsHelper2 var2) {
         return java.util.Objects.equals(var2.getBlockPos406(), this.blockPos);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return java.util.Objects.hashCode(this.blockPos);
   }

   public void execute51() {
      this.intVal = 0;
   }

   public void execute52() {
      int var4 = this.intVal + 1;
      this.intVal = var4;
   }

   public void setValue358(float var1) {
      float var6 = this.floatVal;
      this.floatVal1 = var6;
      float var8 = this.floatVal + var1;
      this.floatVal = var8;
   }

   public void method682(float var1, float var2) {
      this.floatVal = var1;
      this.floatVal1 = var2;
   }

   public EqualsHelper2 getEqualsHelper22095() {
      BlockPos var9 = this.blockPos;
      Direction var12 = this.direction;
      EqualsHelper2 var1 = new EqualsHelper2(var9, var12);
      EqualsHelper2 var4 = var1;
      EqualsHelper2 var5 = var4;
      float var8 = this.floatVal;
      float var11 = this.floatVal1;
      var5.method682(var8, var11);
      return var4;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public Direction getDirection407() {
      return this.direction;
   }

   public int method76() {
      return this.intVal;
   }

   public float method137() {
      return this.floatVal;
   }

   public float method363() {
      return this.floatVal1;
   }

   public BlockState getBlockState377() {
      ClientWorld var3 = MINECRAFTCLIENT.world;
      BlockPos var5 = this.blockPos;
      return var3.getBlockState(var5);
   }

   public int method77() {
      return method1489(this.getBlockState377());
   }

   public static int method1488(BlockState var0) {
      int var3 = method1489(var0);
      int var9;
      if (var3 != -1) {
         var9 = var3;
      } else {
         var9 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
      }

      return var9;
   }

   public static int method1489(BlockState var0) {
      float var3 = 1.0E-45F;
      int var4 = -1;
      PlayerInventory var5 = MINECRAFTCLIENT.player.getInventory();

      for (int var6 = 0; var6 < 9; var6++) {
         PlayerInventory var16 = var5;
         int var35 = var6;
         ItemStack var7 = var16.getStack(var35);
         if (!var7.isEmpty()) {
            ItemStack var20 = var7;
            RegistryKey var36 = Enchantments.EFFICIENCY;
            int var8 = Helper103.method1935(var20, var36);
            float var9 = var7.getMiningSpeedMultiplier(var0);
            float var25 = var8;
            float var38 = var9;
            float var26 = var25 + var38;
            float var39 = var3;
            if (var26 > var39 && var9 > 1.0F) {
               float var31 = var8;
               float var41 = var9;
               var3 = var31 + var41;
               var4 = var6;
            }
         }
      }

      return var4;
   }
}
