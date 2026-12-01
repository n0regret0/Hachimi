package net.hachimi.client.util;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.model.Data35;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public class Helper140 {
   public static final List<Data35> LIST;

   public static Vec3d method2147(Entity var0, int var1) {
      Object var4 = null;
      return method2148(var0, var1, (List<Vec3d>)var4);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Vec3d method2148(Entity var0, int var1, List<Vec3d> var2) {
      if (var1 <= 0) {
         return Vec3d.ZERO;
      }

      label159: {
         LivingEntity var210;
         try {
            if (!(var0 instanceof LivingEntity)) {
               break label159;
            }
            var210 = (LivingEntity)var0;
         } catch (Exception var230) {
            return Vec3d.ZERO;
         }

         Iterator var14;
         try {
            var14 = LIST.iterator();
         } catch (Exception var221) {
            return Vec3d.ZERO;
         }

         while (true) {
            try {
               if (!var14.hasNext()) {
                  break;
               }

               Data35 var15 = (Data35)var14.next();
               if (var15.entity().equals(var0) && var15.intVal() == var1) {
                  Vec3d var122 = var15.vec3d();
                  Vec3d var147 = var0.getPos();
                  if (var122.equals(var147)) {
                     return var15.vec3d1();
                  }
               }
            } catch (Exception var229) {
               return Vec3d.ZERO;
            }
         }

         double var16;
         double var20;
         Helper141 var22;
         label137: {
            double var18;
            double var211;
            label161: {
               label135: {
                  label165: {
                     try {
                        double var42 = var0.getX();
                        double var148 = var0.prevX;
                        var211 = var42 - var148;
                        double var47 = var0.getY();
                        double var151 = var0.prevY;
                        var16 = var47 - var151;
                        double var52 = var0.getZ();
                        double var154 = var0.prevZ;
                        var18 = var52 - var154;
                        if (var211 != 0.0) {
                           break label165;
                        }

                        if (var16 == 0.0 && var18 == 0.0) {
                           return Vec3d.ZERO;
                        }
                     } catch (Exception var228) {
                        return Vec3d.ZERO;
                     }

                     try {
                        double var66 = var211;
                        double var162 = var211;
                        double var68 = var66 * var162;
                        double var164 = var18;
                        double var6 = var18;
                        double var166 = var164 * var6;
                        double var70 = var68 + var166;
                        double var72 = Math.sqrt(var70);
                        var20 = var72;
                        LivingEntity var168 = var210;
                        Helper141 var74 = new Helper141(var168);
                        var22 = var74;
                        Entity var75 = var0;
                        boolean var76 = var75.isOnGround();
                        if (var76) {
                           break label161;
                        }
                        break label135;
                     } catch (Exception var227) {
                        return Vec3d.ZERO;
                     }
                  }

                  try {
                     double var234 = var211;
                     double var246 = var211;
                     double var235 = var234 * var246;
                     double var247 = var18;
                     double var232 = var18;
                     double var248 = var247 * var232;
                     double var236 = var235 + var248;
                     double var237 = Math.sqrt(var236);
                     var20 = var237;
                     LivingEntity var249 = var210;
                     Helper141 var238 = new Helper141(var249);
                     var22 = var238;
                     Entity var239 = var0;
                     boolean var240 = var239.isOnGround();
                     if (var240) {
                        break label161;
                     }
                  } catch (Exception var226) {
                     return Vec3d.ZERO;
                  }
               }

               try {
                  if (var16 >= 1.0) {
                     Helper141 var80 = var22;
                     Entity var128 = var0;
                     double var129 = var128.getX();
                     Entity var5 = var0;
                     double var185 = var5.getY();
                     Entity var8 = var0;
                     double var198 = var8.getZ();
                     var80.setPosition(var129, var185, var198);
                     Helper141 var81 = var22;
                     double var131 = var211;
                     double var187 = 0.0;
                     double var200 = var18;
                     var81.setVelocity(var131, var187, var200);
                     break label137;
                  }
               } catch (Exception var225) {
                  return Vec3d.ZERO;
               }

               try {
                  Helper141 var111 = var22;
                  double var140 = var0.prevX;
                  double var191 = var0.prevY;
                  double var205 = var0.prevZ;
                  var111.setPosition(var140, var191, var205);
                  Helper141 var112 = var22;
                  double var142 = var211;
                  double var193 = var16;
                  double var207 = var18;
                  var112.setVelocity(var142, var193, var207);
                  break label137;
               } catch (Exception var220) {
                  return Vec3d.ZERO;
               }
            }

            try {
               Helper141 var241 = var22;
               Entity var243 = var0;
               double var244 = var243.getX();
               Entity var231 = var0;
               double var250 = var231.getY();
               Entity var233 = var0;
               double var252 = var233.getZ();
               var241.setPosition(var244, var250, var252);
               Helper141 var242 = var22;
               double var245 = var211;
               double var251 = 0.0;
               double var253 = var18;
               var242.setVelocity(var245, var251, var253);
            } catch (Exception var219) {
               return Vec3d.ZERO;
            }
         }

         int var23;
         try {
            var22.flag = true;
            var23 = 0;
         } catch (Exception var218) {
            return Vec3d.ZERO;
         }

         while (true) {
            try {
               int var84 = var23;
               int var135 = var1 + 1;
               if (var84 >= var135) {
                  break;
               }

               var22.execute2149();
               if (var2 != null) {
                  Vec3d var137 = var22.getPos();
                  boolean var88 = var2.add(var137);
               }
            } catch (Exception var224) {
               return Vec3d.ZERO;
            }

            try {
               var23++;
            } catch (Exception var217) {
               return Vec3d.ZERO;
            }
         }

         double var126;
         double var213;
         label167: {
            try {
               double var90 = var22.getX();
               double var173 = var0.getX();
               var213 = var90 - var173;
               if (var16 == 0.0 && !var0.isOnGround()) {
                  var126 = 0.0;
                  break label167;
               }
            } catch (Exception var223) {
               return Vec3d.ZERO;
            }

            try {
               double var109 = var22.getY();
               double var183 = var0.getY();
               var126 = var109 - var183;
            } catch (Exception var216) {
               return Vec3d.ZERO;
            }
         }

         try {
            double var24 = var126;
            double var100 = var22.getZ();
            double var178 = var0.getZ();
            double var26 = var100 - var178;
            double var180 = var213;
            double var195 = var24;
            double var9 = var26;
            Vec3d var104 = new Vec3d(var180, var195, var9);
            Vec3d var28 = var104;
            List var105 = LIST;
            Vec3d var203 = var0.getPos();
            Vec3d var209 = var28;
            double var11 = var20;
            Data35 var138 = new Data35(var0, var1, var203, var209, var11);
            boolean var106 = var105.add(var138);
            return var28;
         } catch (Exception var215) {
            return Vec3d.ZERO;
         }
      }

      try {
         return Vec3d.ZERO;
      } catch (Exception var222) {
         return Vec3d.ZERO;
      }
   }

   static {
      CopyOnWriteArrayList var7 = new CopyOnWriteArrayList();
      LIST = var7;
   }
}
