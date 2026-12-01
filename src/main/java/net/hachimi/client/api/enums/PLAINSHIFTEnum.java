package net.hachimi.client.api.enums;

public enum PLAINSHIFTEnum {
   PLAIN(0.4, 0.75, 1.01, 1.15),
   SHIFT(0.4, 0.75, 1.01, 0.99999999),
   NO_LAG_BACK(0.42, 0.75, 1.0);

   public final double[] jumpOffsets;

   PLAINSHIFTEnum(double... var3) {
      this.jumpOffsets = var3;
   }
}
