package net.hachimi.client.impl.module;

import java.util.List;
import java.util.Random;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.BotCustomEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class AutoEZ extends Toggle {
   private static AutoEZ autoEZModule;
   private final Config<Boolean> config1;
   private final Config<BotCustomEnum> config2;
   private final Config<String> config6;
   private final Config<Float> config7;
   private final Config<Long> config8;
   private static final List<String> LIST;
   private static final List<String> LIST9 = List.of(
      "呐呐~杂鱼哥哥不会这样就被捉弄的不会说话了吧♡",
      "嘻嘻~杂鱼哥哥不会以为竖个大拇哥就能欺负我了吧~不会吧♡不会吧♡",
      "杂鱼哥哥怎么可能欺负得了别人呢~只能欺负自己哦♡~",
      "哥哥真是好欺负啊♡嘻嘻~",
      "哎♡~杂鱼说话就是无趣唉~",
      "呐呐~杂鱼哥哥发这个是想教育我吗~嘻嘻~怎么可能啊♡",
      "什么嘛~废柴哥哥会想这种事情啊~唔呃",
      "把你肮脏的目光拿开啦~很恶心哦♡",
      "咱的期待就是被你这样的笨蛋破坏了~♡"
   );
   private static final String STRING10 = "";
   private final Random random;

   public AutoEZ() {
      super("AutoEZ", "Automatically sends a chat message when a nearby player dies", COMBATMISCEnum.MISC);
      Boolean var64 = true;
      BooleanConfig var31 = new BooleanConfig("Notify", "Show a client-side notification when a message is sent", var64);
      Config var19 = this.register(var31);
      this.config1 = var19;
      BotCustomEnum var67 = BotCustomEnum.Bot;
      BotCustomEnum[] var82 = BotCustomEnum.values();
      EnumConfig var32 = new EnumConfig<>("Type", "Message type to send", var67, var82);
      Config var21 = this.register(var32);
      this.config2 = var21;
      StringConfig var33 = new StringConfig("Message", "Custom message — use %player% as placeholder for the victim's name", "EZ thk ngu %player%", () -> {
         Object var4 = this.config2.getValue();
         BotCustomEnum var2 = BotCustomEnum.Custom;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var23 = this.register(var33);
      this.config6 = var23;
      Float var75 = 0.0F;
      Float var89 = 10.0F;
      Float var95 = 100.0F;
      NumberConfig var34 = new NumberConfig<>("Range", "Maximum distance to the dead player (0 = unlimited)", var75, var89, var95);
      Config var25 = this.register(var34);
      this.config7 = var25;
      Long var80 = 0L;
      Long var93 = 3L;
      Long var98 = 20L;
      NumberConfig var35 = new NumberConfig<>("Random", "Append N random characters after the message (0 = disabled)", var80, var93, var98);
      Config var27 = this.register(var35);
      this.config8 = var27;
      Random var28 = new Random();
      this.random = var28;
      autoEZModule = this;
   }

   public static AutoEZ getAutoEZModule1289() {
      return autoEZModule;
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      LivingEntity var4 = var1.getLivingEntity372();
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var4 instanceof PlayerEntity var5) {
               PlayerEntity var18 = var5;
               ClientPlayerEntity var49 = MINECRAFTCLIENT.player;
               if (var18 != var49) {
                  String var8;
                  label47: {
                     label46: {
                        label57: {
                           float var6;
                           if (Managers.msgManager != null) {
                              MsgManager var20 = Managers.msgManager;
                              Text var51 = var5.getName();
                              if (var20.method567(var51)) {
                                 return;
                              }

                              AutoEZ var22 = this;
                              Config var23 = var22.config7;
                              Object var24 = var23.getValue();
                              Float var25 = (Float)var24;
                              float var26 = var25;
                              var6 = var26;
                              float var27 = var6;
                              float var52 = 0.0F;
                              float var93;
                              int var28 = (var93 = var27 - var52) == 0.0F ? 0 : (var93 < 0.0F ? -1 : 1);
                              if (var28 <= 0) {
                                 break label57;
                              }
                           } else {
                              AutoEZ var68 = this;
                              Config var69 = var68.config7;
                              Object var70 = var69.getValue();
                              Float var71 = (Float)var70;
                              float var72 = var71;
                              var6 = var72;
                              float var73 = var6;
                              float var82 = 0.0F;
                              float var94;
                              int var74 = (var94 = var73 - var82) == 0.0F ? 0 : (var94 < 0.0F ? -1 : 1);
                              if (var74 <= 0) {
                                 break label57;
                              }
                           }

                           ClientPlayerEntity var30 = MINECRAFTCLIENT.player;
                           PlayerEntity var53 = var5;
                           float var31 = var30.distanceTo(var53);
                           float var54 = var6;
                           if (var31 > var54) {
                              return;
                           }

                           AutoEZ var33 = this;
                           AutoEZ var55 = this;
                           Config var56 = var55.config8;
                           Object var57 = var56.getValue();
                           Long var58 = (Long)var57;
                           long var59 = var58;
                           int var61 = (int)var59;
                           String var34 = var33.method1290(var61);
                           String var7 = var34;
                           AutoEZ var35 = this;
                           PlayerEntity var62 = var5;
                           Text var63 = var62.getName();
                           String var64 = var63.getString();
                           String var36 = var35.method387(var64);
                           String var65 = var7;
                           String var37 = var36 + var65;
                           var8 = var37;
                           MinecraftClient var38 = MINECRAFTCLIENT;
                           ClientPlayNetworkHandler var39 = var38.getNetworkHandler();
                           if (var39 == null) {
                              break label47;
                           }
                           break label46;
                        }

                        AutoEZ var75 = this;
                        AutoEZ var83 = this;
                        Config var84 = var83.config8;
                        Object var85 = var84.getValue();
                        Long var86 = (Long)var85;
                        long var87 = var86;
                        int var88 = (int)var87;
                        String var76 = var75.method1290(var88);
                        String var67 = var76;
                        AutoEZ var77 = this;
                        PlayerEntity var89 = var5;
                        Text var90 = var89.getName();
                        String var91 = var90.getString();
                        String var78 = var77.method387(var91);
                        String var92 = var67;
                        String var79 = var78 + var92;
                        var8 = var79;
                        MinecraftClient var80 = MINECRAFTCLIENT;
                        ClientPlayNetworkHandler var81 = var80.getNetworkHandler();
                        if (var81 == null) {
                           break label47;
                        }
                     }

                     ClientPlayNetworkHandler var41 = MINECRAFTCLIENT.getNetworkHandler();
                     String var66 = var8;
                     var41.sendChatMessage(var66);
                  }

                  if (this.config1.getValue()) {
                     HachimiHelper2.setValue55("AutoEZ → " + var8);
                  }
               }
            }
         }
      }
   }

   private String method387(String var1) {
      return switch ((BotCustomEnum)this.config2.getValue()) {
         case Bot -> {
            List var18 = LIST;
            Random var28 = this.random;
            int var36 = LIST.size();
            int var29 = var28.nextInt(var36);
            yield (String)var18.get(var29) + " " + var1;
         }
         case Custom -> this.config6.getValue().replace("%player%", var1);
         case AutoSex -> {
            List var10 = LIST9;
            Random var22 = this.random;
            int var31 = LIST9.size();
            int var23 = var22.nextInt(var31);
            yield (String)var10.get(var23) + " " + var1;
         }
         default -> {
            Object var32 = null;
            Object var5 = null;
            MatchException var13 = new MatchException((String)var32, (Throwable)var5);
            throw var13;
         }
      };
   }

   private String method1290(int var1) {
      if (var1 <= 0) {
         return "";
      }

      int var24 = var1 + 1;
      StringBuilder var10 = new StringBuilder(var24);
      StringBuilder var7 = var10;
      StringBuilder var12 = var7.append((char)32);

      for (int var8 = 0; var8 < var1; var8++) {
         StringBuilder var15 = var7;
         Random var27 = this.random;
         int var32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".length();
         int var28 = var27.nextInt(var32);
         char var23 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(var28);
         StringBuilder var16 = var15.append(var23);
      }

      return var7.toString();
   }

   static {
      String[] var17 = new String[]{
         "鼠标明天到，触摸板打的",
         "转人工",
         "收徒",
         "不收徒",
         "有真人吗",
         "墨镜上车",
         "素材局",
         "不接单",
         "接单",
         "征婚",
         "4399?",
         "暂时不考虑打职业",
         "bot?",
         "叫你家大人来打",
         "假肢上门安装",
         "浪费我的网费",
         "不收残疾人",
         "下课",
         "自己找差距",
         "不接代",
         "代+",
         "这样的治好了也流口水",
         "人机",
         "人机怎么调难度啊",
         "只收不被0封的",
         "Bot吗这是",
         "领养",
         "纳亲",
         "正视差距",
         "近亲繁殖?",
         "我玩的是新手教程?",
         "来调灵敏度的",
         "来调参数的",
         "小号",
         "不是本人别加",
         "下次记得晚点玩",
         "随便玩玩,不带妹",
         "扣1上车"
      };
      LIST = List.of(var17);
   }
}
