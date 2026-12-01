package net.hachimi.client.impl.module;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.NORMALGRAYEnum;
import net.hachimi.client.api.enums.SLIDEFADEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ChatHudAddMessageEvent;
import net.hachimi.client.impl.event.ChatHudAddMessageEvent2;
import net.hachimi.client.impl.event.ChatHudClearEvent;
import net.hachimi.client.impl.event.ChatHudDrawTextWithShadowHookEvent;
import net.hachimi.client.impl.event.ChatHudDrawTextWithShadowHookEvent2;
import net.hachimi.client.impl.event.ChatHudLineVisibleInitEvent;
import net.hachimi.client.impl.event.ChatHudRenderEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper121;
import net.hachimi.client.util.Helper84;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.text.Text;

public class BetterChat extends Toggle {
   Config<Boolean> config1;
   Config<NORMALGRAYEnum> config2;
   Config<SLIDEFADEEnum> config6;
   Config<Integer> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   public final Map<Visible, Helper121> map;

   public BetterChat() {
      super("BetterChat", "Modifications for the chat", COMBATMISCEnum.MISC);
      Boolean var82 = false;
      BooleanConfig var37 = new BooleanConfig("ChatFont", "Uses custom font for chat text", var82);
      Config var21 = this.register(var37);
      this.config1 = var21;
      NORMALGRAYEnum var85 = NORMALGRAYEnum.OFF;
      NORMALGRAYEnum[] var106 = NORMALGRAYEnum.values();
      EnumConfig var38 = new EnumConfig<>("Timestamp", "Shows chat timestamps", var85, var106);
      Config var23 = this.register(var38);
      this.config2 = var23;
      SLIDEFADEEnum var88 = SLIDEFADEEnum.OFF;
      SLIDEFADEEnum[] var108 = SLIDEFADEEnum.values();
      EnumConfig var39 = new EnumConfig<>("Animation", "Animates the chat", var88, var108);
      Config var25 = this.register(var39);
      this.config6 = var25;
      Integer var92 = 0;
      Integer var111 = 200;
      Integer var115 = 1000;
      NumberConfig var40 = new NumberConfig<>("Anim-Time", "Time for the animation", var92, var111, var115, () -> false);
      Config var27 = this.register(var40);
      this.config7 = var27;
      Boolean var96 = false;
      BooleanConfig var41 = new BooleanConfig("NoSignatureIndicator", "Removes the message signature indicator", var96);
      Config var29 = this.register(var41);
      this.config8 = var29;
      Boolean var100 = false;
      BooleanConfig var42 = new BooleanConfig("Infinite", "Makes chat length infinite", var100);
      Config var31 = this.register(var42);
      this.config9 = var31;
      Boolean var104 = false;
      BooleanConfig var43 = new BooleanConfig("KeepChat", "Maintains chat history", var104);
      Config var33 = this.register(var43);
      this.config10 = var33;
      HashMap var34 = new HashMap();
      this.map = var34;
   }

   @EventListener
   public void onChatHudAddMessageEvent2(ChatHudAddMessageEvent2 var1) {
      Object var11 = this.config2.getValue();
      NORMALGRAYEnum var3 = NORMALGRAYEnum.OFF;
      if (var11 != var3) {
         String var7 = Helper84.method1839(var1.getText391());
         String var15 = var7;
         String var31 = HachimiHelper2.getString81();
         if (var15.contains(var31)) {
            return;
         }

         SimpleDateFormat var17 = new SimpleDateFormat("k:mm");
         Date var32 = new Date();
         String var8 = var17.format(var32);

         String var9 = switch ((NORMALGRAYEnum)this.config2.getValue()) {
            case NORMAL -> "<" + var8 + ">§r ";
            case GRAY -> "§8<§7" + var8 + "§8>§r ";
            case COLOR -> "§s<" + var8 + ">§r ";
            case OFF -> "";
            default -> {
               Object var37 = null;
               Object var39 = null;
               MatchException var24 = new MatchException((String)var37, (Throwable)var39);
               throw var24;
            }
         };
         var1.cancel();
         String var33 = var9;
         String var38 = var7;
         Text var35 = Text.of(var33 + var38);
         var1.setValue390(var35);
      }
   }

   @EventListener
   public void onChatHudLineVisibleInitEvent(ChatHudLineVisibleInitEvent var1) {
      Map var11 = this.map;
      Visible var13 = var1.getChatHudLine$Visible389();
      double var14 = var1.method138();
      float var20 = this.config7.getValue().intValue();
      LINEARSINEINEnum var10 = LINEARSINEINEnum.LINEAR;
      Helper121 var4 = new Helper121(false, var14, 0.0, var20, var10);
      Object var12 = var11.put(var13, var4);
   }

   @EventListener
   public void onChatHudDrawTextWithShadowHookEvent2(ChatHudDrawTextWithShadowHookEvent2 var1) {
      Object var7 = this.config6.getValue();
      SLIDEFADEEnum var3 = SLIDEFADEEnum.OFF;
      if (var7 != var3) {
         Helper121 var5 = null;
         if (var1.getChatHudLine$Visible389() != null) {
            Map var12 = this.map;
            Visible var28 = var1.getChatHudLine$Visible389();
            if (var12.containsKey(var28)) {
               Map var15 = this.map;
               Visible var30 = var1.getChatHudLine$Visible389();
               var5 = (Helper121)var15.get(var30);
            }
         }

         if (var5 != null) {
            var5.setValue2046(true);
            var1.cancel();
            Object var23 = this.config6.getValue();
            SLIDEFADEEnum var32 = SLIDEFADEEnum.SLIDE;
            if (var23 == var32) {
               double var41 = var5.method2050();
               var1.setValue359(var41);
            } else {
               double var34 = var5.method2048();
               var1.setValue359(var34);
            }

            ChatHudDrawTextWithShadowHookEvent2 var25 = var1;
            Object var38 = this.config6.getValue();
            SLIDEFADEEnum var4 = SLIDEFADEEnum.SLIDE;
            boolean var39;
            if (var38 == var4) {
               var39 = true;
            } else {
               var39 = false;
            }

            var25.setValue85(var39);
         }
      }
   }

   @EventListener
   public void onChatHudRenderEvent(ChatHudRenderEvent var1) {
      if (this.config8.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onChatHudClearEvent(ChatHudClearEvent var1) {
      if (this.config10.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onChatHudAddMessageEvent(ChatHudAddMessageEvent var1) {
      if (this.config9.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onChatHudDrawTextWithShadowHookEvent(ChatHudDrawTextWithShadowHookEvent var1) {
      if (this.config1.getValue()) {
         var1.cancel();
      }
   }
}
