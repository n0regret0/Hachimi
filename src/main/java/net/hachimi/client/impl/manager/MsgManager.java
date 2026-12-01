package net.hachimi.client.impl.manager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.FRIENDEnum;
import net.hachimi.client.impl.module.Socials;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class MsgManager implements Interface30 {
   private final ConcurrentMap<String, FRIENDEnum> concurrentMap;

   public MsgManager() {
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      this.concurrentMap = var2;
   }

   public boolean method565(String var1, FRIENDEnum var2) {
      boolean var7;
      if (this.concurrentMap.get(var1) == var2) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   public boolean method56(String var1) {
      if (!Socials.getSocialsModule843().isFlag86()) {
         return false;
      }

      FRIENDEnum var4 = FRIENDEnum.FRIEND;
      return this.method565(var1, var4);
   }

   public boolean method58(String var1) {
      FRIENDEnum var4 = FRIENDEnum.FRIEND;
      return this.method565(var1, var4);
   }

   public boolean method566(PlayerEntity var1) {
      if (var1 != null) {
         if (!Socials.getSocialsModule843().isFlag86()) {
            return false;
         }

         String var11 = var1.getGameProfile().getName();
         FRIENDEnum var4 = FRIENDEnum.FRIEND;
         return this.method565(var11, var4);
      } else {
         return false;
      }
   }

   public boolean method567(Text var1) {
      if (!Socials.getSocialsModule843().isFlag86()) {
         return false;
      }

      boolean var10;
      if (var1 != null) {
         String var11 = var1.getString();
         FRIENDEnum var4 = FRIENDEnum.FRIEND;
         if (this.method565(var11, var4)) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public void method568(String var1, FRIENDEnum var2) {
      label17: {
         if (MINECRAFTCLIENT.player != null) {
            String var23 = MINECRAFTCLIENT.player.getDisplayName().getString();
            if (var1.equals(var23)) {
               return;
            }

            MsgManager var10 = this;
            ConcurrentMap var11 = var10.concurrentMap;
            String var24 = var1;
            Object var12 = var11.get(var24);
            FRIENDEnum var13 = (FRIENDEnum)var12;
            FRIENDEnum var6 = var13;
            FRIENDEnum var14 = var6;
            if (var14 != null) {
               break label17;
            }
         } else {
            MsgManager var26 = this;
            ConcurrentMap var27 = var26.concurrentMap;
            String var31 = var1;
            Object var28 = var27.get(var31);
            FRIENDEnum var29 = (FRIENDEnum)var28;
            FRIENDEnum var25 = var29;
            FRIENDEnum var30 = var25;
            if (var30 != null) {
               break label17;
            }
         }

         Object var20 = this.concurrentMap.put(var1, var2);
         return;
      }

      Object var17 = this.concurrentMap.replace(var1, var2);
   }

   public void setValue55(String var1) {
      FRIENDEnum var4 = FRIENDEnum.FRIEND;
      this.method568(var1, var4);
      if (Socials.getSocialsModule843().isFlag87()) {
         if (MINECRAFTCLIENT.world == null) {
            return;
         }

         Iterator var7 = MINECRAFTCLIENT.player.networkHandler.getPlayerList().iterator();

         while (var7.hasNext()) {
            String[] var11 = ((PlayerListEntry)var7.next()).getProfile().getName().split(" ");
            int var12 = var11.length;
            int var13 = 0;

            while (true) {
               int var39 = var13;
               int var48 = var12;
               if (var39 >= var48) {
                  break;
               }

               String[] var40 = var11;
               int var49 = var13;
               if (var40[var49].equals(var1)) {
                  HachimiHelper2.setValue1315("msg " + var1 + " I just added you as a friend on Hachimi!");
                  break;
               }

               var13++;
            }
         }
      }
   }

   public void setValue390(Text var1) {
      String var4 = var1.getString();
      this.setValue55(var4);
   }

   public FRIENDEnum method569(String var1) {
      return this.concurrentMap.remove(var1);
   }

   public FRIENDEnum method570(Text var1) {
      ConcurrentMap var4 = this.concurrentMap;
      String var7 = var1.getString();
      return (FRIENDEnum)var4.remove(var7);
   }

   public Collection<String> method571(FRIENDEnum var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = var2;

      for (Entry var5 : this.concurrentMap.entrySet()) {
         if (var5.getValue() == var1) {
            ArrayList var17 = var3;
            String var23 = (String)var5.getKey();
            boolean var18 = var17.add(var23);
         }
      }

      return var3;
   }

   public Collection<String> getCollection564() {
      FRIENDEnum var2 = FRIENDEnum.FRIEND;
      return this.method571(var2);
   }
}
