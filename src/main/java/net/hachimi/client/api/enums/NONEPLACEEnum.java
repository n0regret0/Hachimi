package net.hachimi.client.api.enums;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.module.ElytraFly;
import net.hachimi.client.impl.module.FakeFly;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public enum NONEPLACEEnum implements Interface30 {
   NONE,
   PLACE,
   BREAK,
   NORMAL,
   PACKET,
   GRIM;

   public boolean isFlag84() {
      NONEPLACEEnum var2 = GRIM;
      if (this != var2) {
         NONEPLACEEnum var19 = NONE;
         boolean var5;
         if (this != var19) {
            NONEPLACEEnum var20 = PACKET;
            if (this != var20) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = false;
         }

         return var5;
      } else {
         label72: {
            if (FakeFly.getFakeFlyModule1383() != null) {
               if (FakeFly.getFakeFlyModule1383().isFlag84()) {
                  return false;
               }

               ElytraFly var9 = ElytraFly.getElytraFlyModule1374();
               if (var9 == null) {
                  break label72;
               }
            } else {
               ElytraFly var21 = ElytraFly.getElytraFlyModule1374();
               if (var21 == null) {
                  break label72;
               }
            }

            if (ElytraFly.getElytraFlyModule1374().isFlag84()) {
               return false;
            }

            MinecraftClient var12 = MINECRAFTCLIENT;
            ClientPlayerEntity var13 = var12.player;
            if (var13 == null) {
               return true;
            }

            return !MINECRAFTCLIENT.player.isFallFlying();
         }

         MinecraftClient var22 = MINECRAFTCLIENT;
         ClientPlayerEntity var23 = var22.player;
         return var23 == null ? true : !MINECRAFTCLIENT.player.isFallFlying();
      }
   }

   public boolean isFlag86() {
      NONEPLACEEnum var2 = GRIM;
      if (this != var2) {
         NONEPLACEEnum var19 = PLACE;
         boolean var18;
         if (this != var19) {
            NONEPLACEEnum var20 = NORMAL;
            if (this == var20) {
               var18 = true;
            } else {
               var18 = false;
            }
         } else {
            var18 = true;
         }

         return var18;
      } else {
         label46: {
            label52: {
               if (FakeFly.getFakeFlyModule1383() != null) {
                  if (FakeFly.getFakeFlyModule1383().isFlag84()) {
                     return false;
                  }

                  ElytraFly var7 = ElytraFly.getElytraFlyModule1374();
                  if (var7 == null) {
                     break label52;
                  }
               } else {
                  ElytraFly var21 = ElytraFly.getElytraFlyModule1374();
                  if (var21 == null) {
                     break label52;
                  }
               }

               if (ElytraFly.getElytraFlyModule1374().isFlag84()) {
                  return false;
               }

               MinecraftClient var10 = MINECRAFTCLIENT;
               ClientPlayerEntity var11 = var10.player;
               if (var11 == null) {
                  return true;
               }
               break label46;
            }

            MinecraftClient var22 = MINECRAFTCLIENT;
            ClientPlayerEntity var23 = var22.player;
            if (var23 == null) {
               return true;
            }
         }

         boolean var17;
         if (!MINECRAFTCLIENT.player.isFallFlying()) {
            var17 = true;
         } else {
            var17 = false;
         }

         return var17;
      }
   }

   public boolean isFlag87() {
      NONEPLACEEnum var2 = GRIM;
      if (this != var2) {
         NONEPLACEEnum var19 = BREAK;
         boolean var5;
         if (this != var19) {
            NONEPLACEEnum var20 = NORMAL;
            if (this == var20) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = true;
         }

         return var5;
      } else {
         label46: {
            label52: {
               if (FakeFly.getFakeFlyModule1383() != null) {
                  if (FakeFly.getFakeFlyModule1383().isFlag84()) {
                     return false;
                  }

                  ElytraFly var10 = ElytraFly.getElytraFlyModule1374();
                  if (var10 == null) {
                     break label52;
                  }
               } else {
                  ElytraFly var21 = ElytraFly.getElytraFlyModule1374();
                  if (var21 == null) {
                     break label52;
                  }
               }

               if (ElytraFly.getElytraFlyModule1374().isFlag84()) {
                  return false;
               }

               MinecraftClient var13 = MINECRAFTCLIENT;
               ClientPlayerEntity var14 = var13.player;
               if (var14 == null) {
                  return true;
               }
               break label46;
            }

            MinecraftClient var22 = MINECRAFTCLIENT;
            ClientPlayerEntity var23 = var22.player;
            if (var23 == null) {
               return true;
            }
         }

         boolean var18;
         if (!MINECRAFTCLIENT.player.isFallFlying()) {
            var18 = true;
         } else {
            var18 = false;
         }

         return var18;
      }
   }

   public boolean isFlag415() {
      NONEPLACEEnum var2 = GRIM;
      if (this != var2) {
         NONEPLACEEnum var13 = PACKET;
         boolean var12;
         if (this == var13) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      } else {
         if (FakeFly.getFakeFlyModule1383() != null) {
            if (FakeFly.getFakeFlyModule1383().isFlag84()) {
               return true;
            }

            ElytraFly var8 = ElytraFly.getElytraFlyModule1374();
            if (var8 == null) {
               return false;
            }
         } else {
            ElytraFly var14 = ElytraFly.getElytraFlyModule1374();
            if (var14 == null) {
               return false;
            }
         }

         boolean var11;
         if (ElytraFly.getElytraFlyModule1374().isFlag84()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      }
   }
}
