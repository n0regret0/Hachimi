package net.hachimi.client.impl.module;

import java.awt.Color;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.UUID;
import java.util.Base64.Encoder;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.model.Data21;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.BlockPos.Mutable;

public class Ping extends Toggle {
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Color> config6;
   Config<String> config7;
   ConcurrentHashMap<String, Data21> concurrentHashMap;

   public Ping() {
      super("Ping", "Mark points for your friends", COMBATMISCEnum.MISC);
      Boolean var74 = true;
      BooleanConfig var36 = new BooleanConfig("Sound", "When someone ping play sound", var74);
      Config var22 = this.register(var36);
      this.config1 = var22;
      Float var78 = 0.0F;
      Float var87 = 10.0F;
      Float var89 = 100.0F;
      NumberConfig var37 = new NumberConfig<>("ExistTime", "Existence time for mark", var78, var87, var89);
      Config var24 = this.register(var37);
      this.config2 = var24;
      Color var81 = getColor368();
      ColorConfig var38 = new ColorConfig("Color", "color", var81);
      Config var26 = this.register(var38);
      this.config6 = var26;
      StringConfig var41 = method1288("EncryptKey", "");
      Config var28 = this.register(var41);
      this.config7 = var28;
      ConcurrentHashMap var29 = new ConcurrentHashMap();
      this.concurrentHashMap = var29;
      ToJsonHelper var71 = method1191(this.getId() + "-ping", () -> this.execute59());
      MacroConfig var30 = new MacroConfig("Ping", "Ping key", var71);
      Config var10 = this.register(var30);
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var19 = Managers.errorInHashManager;
         ToJsonHelper var33 = (ToJsonHelper)var10.getValue();
         var19.setValue561(var33);
      }
   }

   public static SecretKeySpec method1325(String var0) {
      try {
         Charset var2 = StandardCharsets.UTF_8;
         byte[] var4 = var0.getBytes(var2);
         MessageDigest var8 = MessageDigest.getInstance("SHA-256");
         byte[] var15 = var4;
         return method1332(Arrays.copyOf(var8.digest(var15), 16));
      } catch (Exception var18) {
         return null;
      }
   }

   @Override
   public void onDisable() {
      this.concurrentHashMap.clear();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         boolean var8 = this.concurrentHashMap.values().removeIf(this::method1330);
      }
   }

   public void execute59() {
      if (this.isFlag84() && MINECRAFTCLIENT.getCameraEntity() != null && MINECRAFTCLIENT.getNetworkHandler() != null) {
         HitResult var7 = MINECRAFTCLIENT.getCameraEntity().raycast(256.0, 0.0F, false);
         if (var7 instanceof BlockHitResult) {
            BlockPos var9 = ((BlockHitResult)var7).getBlockPos();
            int var10 = var9.getX();
            int var11 = var9.getY();
            int var12 = var9.getZ();
            int var13 = this.config6.getValue().getRGB();
            int var45 = var10;
            int var4 = var11;
            int var48 = var12;
            int var49 = var13;
            int var53 = var49;
            int var54 = var48;
            int var55 = var4;
            int var56 = var45;
            String var46 = "EnemyHere{" + var56 + "," + var55 + "," + var54 + "," + var53 + "}";
            String var14 = this.method1326(var46);
            if (var14 != null) {
               ClientPlayNetworkHandler var44 = MINECRAFTCLIENT.getNetworkHandler();
               String var47 = var14;
               var44.sendChatMessage(var47);
            }
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (!this.concurrentHashMap.isEmpty()) {
         if (var1.helper6 != null) {
            for (Data21 var14 : this.concurrentHashMap.values()) {
               double var34 = var14.getBlockPos1335().getX() + 0.25;
               double var44 = var14.getBlockPos1335().getZ() + 0.25;
               double var54 = var14.getBlockPos1335().getX() + 0.75;
               double var62 = var14.getBlockPos1335().getZ() + 0.75;
               Box var15 = method1333(var34, var44, var54, var62);
               Helper6 var38 = var1.helper6;
               Box var3 = var15;
               Color var47 = var14.color();
               Color var48 = var14.color();
               LinesSidesEnum var56 = LinesSidesEnum.Sides;
               var38.method121(var3, var47, var48, var56);
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof GameMessageS2CPacket var6 && var6.content() != null) {
            MinecraftClient var16 = MINECRAFTCLIENT;
            GameMessageS2CPacket var4 = var6;
            var16.execute(() -> this.setValue1329(var4));
         }

         if (var1.getPacket417() instanceof ChatMessageS2CPacket var35) {
            if (var35.unsignedContent() != null) {
               MinecraftClient var26 = MINECRAFTCLIENT;
               ChatMessageS2CPacket var33 = var35;
               var26.execute(() -> this.setValue1328(var33));
            } else {
               MinecraftClient var25 = MINECRAFTCLIENT;
               ChatMessageS2CPacket var32 = var35;
               var25.execute(() -> this.setValue1327(var32));
            }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void setValue913(String var1) {
      if (var1 != null) {
         String var13;
         try {
            String var169 = method1331(var1).replaceAll("<[^>]*> ", "");
            var13 = this.method387(var169);
            if (var13 == null) {
               return;
            }
         } catch (Exception var332) {
            var332.printStackTrace();
            return;
         }

         String[] var16;
         label189: {
            try {
               if (!var13.contains("EnemyHere")) {
                  return;
               }

               Pattern var46 = Pattern.compile("\\{(.*?)}");
               String var173 = var13;
               Matcher var15 = var46.matcher(var173);
               if (!var15.find()) {
                  return;
               }

               var16 = var15.group(1).split(",");
               if (var16.length == 3) {
                  if (this.config1.getValue()) {
                     ClientWorld var123 = MINECRAFTCLIENT.world;
                     ClientPlayerEntity var197 = MINECRAFTCLIENT.player;
                     BlockPos var228 = MINECRAFTCLIENT.player.getBlockPos();
                     SoundEvent var245 = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
                     SoundCategory var260 = SoundCategory.PLAYERS;
                     var123.playSound(var197, var228, var245, var260, 100.0F, 1.9F);
                  }
                  break label189;
               }
            } catch (Exception var337) {
               var337.printStackTrace();
               return;
            }

            try {
               if (var16.length != 4) {
                  return;
               }

               if (this.config1.getValue()) {
                  ClientWorld var63 = MINECRAFTCLIENT.world;
                  ClientPlayerEntity var180 = MINECRAFTCLIENT.player;
                  BlockPos var217 = MINECRAFTCLIENT.player.getBlockPos();
                  SoundEvent var240 = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
                  SoundCategory var250 = SoundCategory.PLAYERS;
                  var63.playSound(var180, var217, var240, var250, 100.0F, 1.9F);
               }
            } catch (Exception var336) {
               var336.printStackTrace();
               return;
            }

            String var17;
            String var18;
            String var19;
            String var20;
            Matcher var22;
            try {
               var17 = var16[0];
               var18 = var16[1];
               var19 = var16[2];
               var20 = var16[3];
               var22 = Pattern.compile("<(.*?)>").matcher(var1);
               String var187 = var17;
               if (!this.method56(var187)) {
                  return;
               }
            } catch (Exception var335) {
               var335.printStackTrace();
               return;
            }

            double var23;
            try {
               var23 = Double.parseDouble(var17);
               String var188 = var18;
               if (!this.method56(var188)) {
                  return;
               }
            } catch (Exception var331) {
               var331.printStackTrace();
               return;
            }

            double var27;
            try {
               var27 = Double.parseDouble(var18);
               String var189 = var19;
               if (!this.method56(var189)) {
                  return;
               }
            } catch (Exception var334) {
               var334.printStackTrace();
               return;
            }

            double var31;
            try {
               var31 = Double.parseDouble(var19);
               String var190 = var20;
               if (!this.method56(var190)) {
                  return;
               }
            } catch (Exception var327) {
               var327.printStackTrace();
               return;
            }

            double var34;
            try {
               var34 = Double.parseDouble(var20);
               if (var22.find()) {
                  String var307 = var22.group(1);
                  String var223 = var307;
                  double var273 = var23;
                  double var284 = var27;
                  double var290 = var31;
                  Mutable var243 = new Mutable(var273, var284, var290);
                  Color var259 = method840((int)var34);
                  Helper98 var275 = new Helper98();
                  Data21 var111 = new Data21(var223, var243, var259, var275);
                  Data21 var308 = var111;
                  ConcurrentHashMap var113 = this.concurrentHashMap;
                  String var194 = var307;
                  Data21 var224 = var308;
                  Object var114 = var113.put(var194, var224);
                  String var115 = var307;
                  String var195 = var17;
                  String var225 = var18;
                  String var244 = var19;
                  String var318 = var244;
                  String var319 = var225;
                  String var320 = var195;
                  HachimiHelper2.setValue55(var115 + " marked at §r(" + var320 + ", " + var319 + ", " + var318 + ")");
                  return;
               }
            } catch (Exception var326) {
               var326.printStackTrace();
               return;
            }

            try {
               String var36 = UUID.randomUUID().toString();
               double var270 = var23;
               double var9 = var27;
               double var11 = var31;
               Mutable var242 = new Mutable(var270, var9, var11);
               Color var255 = method840((int)var34);
               Helper98 var272 = new Helper98();
               Data21 var101 = new Data21("Unknown", var242, var255, var272);
               Data21 var37 = var101;
               ConcurrentHashMap var103 = this.concurrentHashMap;
               String var191 = var36;
               Data21 var221 = var37;
               Object var104 = var103.put(var191, var221);
               String var105 = var17;
               String var192 = var18;
               String var222 = var19;
               String var321 = var222;
               String var322 = var192;
               String var323 = var105;
               HachimiHelper2.setValue55("Unknown marked at §r(" + var323 + ", " + var322 + ", " + var321 + ")");
            } catch (Exception var324) {
               var324.printStackTrace();
            }

            return;
         }

         String var297;
         String var298;
         String var299;
         Matcher var301;
         try {
            var297 = var16[0];
            var298 = var16[1];
            var299 = var16[2];
            var301 = Pattern.compile("<(.*?)>").matcher(var1);
            String var203 = var297;
            if (!this.method56(var203)) {
               return;
            }
         } catch (Exception var330) {
            var330.printStackTrace();
            return;
         }

         double var302;
         try {
            var302 = Double.parseDouble(var297);
            String var204 = var298;
            if (!this.method56(var204)) {
               return;
            }
         } catch (Exception var333) {
            var333.printStackTrace();
            return;
         }

         double var25;
         try {
            var25 = Double.parseDouble(var298);
            String var205 = var299;
            if (!this.method56(var205)) {
               return;
            }
         } catch (Exception var329) {
            var329.printStackTrace();
            return;
         }

         double var29;
         try {
            var29 = Double.parseDouble(var299);
            if (var301.find()) {
               String var304 = var301.group(1);
               String var234 = var304;
               double var280 = var302;
               double var288 = var25;
               double var294 = var29;
               Mutable var248 = new Mutable(var280, var288, var294);
               Color var269 = this.config6.getValue();
               Helper98 var282 = new Helper98();
               Data21 var162 = new Data21(var234, var248, var269, var282);
               Data21 var306 = var162;
               ConcurrentHashMap var164 = this.concurrentHashMap;
               String var209 = var304;
               Data21 var235 = var306;
               Object var165 = var164.put(var209, var235);
               String var166 = var304;
               String var210 = var297;
               String var236 = var298;
               String var249 = var299;
               String var312 = var249;
               String var313 = var236;
               String var314 = var210;
               HachimiHelper2.setValue55(var166 + " marked at §r(" + var314 + ", " + var313 + ", " + var312 + ")");
               return;
            }
         } catch (Exception var328) {
            var328.printStackTrace();
            return;
         }

         try {
            String var33 = UUID.randomUUID().toString();
            double var277 = var302;
            double var286 = var25;
            double var292 = var29;
            Mutable var247 = new Mutable(var277, var286, var292);
            Color var265 = this.config6.getValue();
            Helper98 var279 = new Helper98();
            Data21 var154 = new Data21("Unknown", var247, var265, var279);
            Data21 var305 = var154;
            ConcurrentHashMap var156 = this.concurrentHashMap;
            String var206 = var33;
            Data21 var232 = var305;
            Object var157 = var156.put(var206, var232);
            String var158 = var297;
            String var207 = var298;
            String var233 = var299;
            String var315 = var233;
            String var316 = var207;
            String var317 = var158;
            HachimiHelper2.setValue55("Unknown marked at §r(" + var317 + ", " + var316 + ", " + var315 + ")");
         } catch (Exception var325) {
            var325.printStackTrace();
         }
      }
   }

   private boolean method56(String var1) {
      return var1.matches("-?\\d+(\\.\\d+)?");
   }

   public String method387(String var1) {
      try {
         Cipher var7 = Cipher.getInstance("AES/CBC/PKCS5Padding");
         SecretKeySpec var8 = method1325(this.config7.getValue());
         byte[] var24 = new byte[16];
         IvParameterSpec var17 = new IvParameterSpec(var24);
         IvParameterSpec var9 = var17;
         Cipher var18 = var7;
         SecretKeySpec var25 = var8;
         IvParameterSpec var5 = var9;
         var18.init(2, var25, var5);
         Cipher var26 = var7;
         byte[] var29 = Base64.getDecoder().decode(var1);
         byte[] var27 = var26.doFinal(var29);
         Charset var30 = StandardCharsets.UTF_8;
         return new String(var27, var30);
      } catch (Exception var32) {
         return null;
      }
   }

   public String method1326(String var1) {
      try {
         Cipher var6 = Cipher.getInstance("AES/CBC/PKCS5Padding");
         SecretKeySpec var7 = method1325(this.config7.getValue());
         byte[] var30 = new byte[16];
         IvParameterSpec var17 = new IvParameterSpec(var30);
         IvParameterSpec var8 = var17;
         Cipher var18 = var6;
         SecretKeySpec var31 = var7;
         IvParameterSpec var5 = var8;
         var18.init(1, var31, var5);
         Cipher var19 = var6;
         Charset var32 = StandardCharsets.UTF_8;
         byte[] var27 = var1.getBytes(var32);
         byte[] var9 = var19.doFinal(var27);
         Encoder var21 = Base64.getEncoder();
         byte[] var28 = var9;
         return var21.encodeToString(var28);
      } catch (Exception var34) {
         return null;
      }
   }

   void setValue1327(ChatMessageS2CPacket var1) {
      String var5 = var1.body().content();
      this.setValue913(var5);
   }

   void setValue1328(ChatMessageS2CPacket var1) {
      String var5 = var1.unsignedContent().getString();
      this.setValue913(var5);
   }

   void setValue1329(GameMessageS2CPacket var1) {
      String var5 = var1.content().getString();
      this.setValue913(var5);
   }

   boolean method1330(Data21 var1) {
      Helper98 var5 = var1.helper98();
      Float var12 = this.config2.getValue() * 1000.0F;
      return var5.method1912(var12);
   }

   public static String method1331(String var0) {
      if (var0 == null) {
         return null;
      }

      char[] var6 = var0.toCharArray();
      char[] var7 = new char[var6.length];
      int var8 = 0;
      int var9 = 0;

      while (true) {
         int var18 = var9;
         int var23 = var6.length;
         if (var18 >= var23) {
            char[] var3 = var7;
            int var5 = var8;
            return new String(var3, 0, var5);
         }

         char[] var20 = var6;
         int var24 = var9;
         if (var20[var24] == 167) {
            var9++;
         } else {
            char[] var22 = var7;
            int var26 = var8++;
            char[] var27 = var6;
            int var29 = var9;
            char var28 = var27[var29];
            var22[var26] = var28;
         }

         var9++;
      }
   }

   private static Color getColor368() {
      return new Color(255, 255, 255, 100);
   }

   private static ToJsonHelper method1191(String var0, Runnable var1) {
      return new ToJsonHelper(var0, -1, var1);
   }

   private static SecretKeySpec method1332(byte[] var0) {
      return new SecretKeySpec(var0, "AES");
   }

   private static StringConfig method1288(String var0, String var1) {
      return new StringConfig(var0, var1, "IDKWTFTHIS");
   }

   private static Box method1333(double var0, double var2, double var4, double var6) {
      return new Box(var0, -60.0, var2, var4, 320.0, var6);
   }

   private static Color method840(int var0) {
      return new Color(var0, true);
   }
}
