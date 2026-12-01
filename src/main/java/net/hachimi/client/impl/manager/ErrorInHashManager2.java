package net.hachimi.client.impl.manager;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.RedirectModifier;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.impl.command.BindCommand;
import net.hachimi.client.impl.command.ClientCommand;
import net.hachimi.client.impl.command.ConfigCommand;
import net.hachimi.client.impl.command.ConnectCommand;
import net.hachimi.client.impl.command.CoordsCommand;
import net.hachimi.client.impl.command.CustomFontCommand;
import net.hachimi.client.impl.command.DisableAllCommand;
import net.hachimi.client.impl.command.DrawnCommand;
import net.hachimi.client.impl.command.FriendCommand;
import net.hachimi.client.impl.command.HClipCommand;
import net.hachimi.client.impl.command.HelpCommand;
import net.hachimi.client.impl.command.HideAllCommand;
import net.hachimi.client.impl.command.HistoryCommand;
import net.hachimi.client.impl.command.KitCommand;
import net.hachimi.client.impl.command.LeaveCommand;
import net.hachimi.client.impl.command.LoadCommand;
import net.hachimi.client.impl.command.MacroCommand;
import net.hachimi.client.impl.command.ModulesCommand;
import net.hachimi.client.impl.command.NbtCommand;
import net.hachimi.client.impl.command.NotifyCommand;
import net.hachimi.client.impl.command.OpenFolderCommand;
import net.hachimi.client.impl.command.PrefixCommand;
import net.hachimi.client.impl.command.QueueCommand;
import net.hachimi.client.impl.command.ReloadSoundCommand;
import net.hachimi.client.impl.command.ResetCommand;
import net.hachimi.client.impl.command.ResetGuiCommand;
import net.hachimi.client.impl.command.SaveCommand;
import net.hachimi.client.impl.command.SkinGrabCommand;
import net.hachimi.client.impl.command.StatsCommand;
import net.hachimi.client.impl.command.ToggleCommand;
import net.hachimi.client.impl.command.VClipCommand;
import net.hachimi.client.impl.command.VanishCommand;
import net.hachimi.client.impl.command.WaypointCommand;
import net.hachimi.client.impl.command.YawCommand;
import net.hachimi.client.impl.event.ChatInputSuggestorRefreshEvent;
import net.hachimi.client.impl.event.ChatScreenSendMessageEvent;
import net.hachimi.client.impl.event.KeyboardOnKeyEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientCommandSource;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.command.CommandSource;

public class ErrorInHashManager2 implements Interface30 {
   private final List<Command> list;
   private String string;
   private int intVal;
   private final CommandDispatcher<CommandSource> commandDispatcher;
   private final CommandSource commandSource;
   private static final String a = "Error in hash";

   public ErrorInHashManager2() {
      ArrayList var2 = new ArrayList();
      this.list = var2;
      this.string = ".";
      this.intVal = 46;
      CommandDispatcher var50 = new CommandDispatcher();
      this.commandDispatcher = var50;
      Object var63 = null;
      MinecraftClient var4 = MINECRAFTCLIENT;
      ClientCommandSource var51 = new ClientCommandSource((ClientPlayNetworkHandler)var63, var4);
      this.commandSource = var51;
      EventBus.INSTANCE.subscribe(this);
      Command[] var54 = new Command[33];
      BindCommand var99 = new BindCommand();
      var54[0] = var99;
      ConfigCommand var100 = new ConfigCommand();
      var54[1] = var100;
      ConnectCommand var101 = new ConnectCommand();
      var54[2] = var101;
      CoordsCommand var102 = new CoordsCommand();
      var54[3] = var102;
      DisableAllCommand var103 = new DisableAllCommand();
      var54[4] = var103;
      DrawnCommand var104 = new DrawnCommand();
      var54[5] = var104;
      CustomFontCommand var105 = new CustomFontCommand();
      var54[6] = var105;
      FriendCommand var106 = new FriendCommand();
      var54[7] = var106;
      HClipCommand var107 = new HClipCommand();
      var54[8] = var107;
      HelpCommand var108 = new HelpCommand();
      var54[9] = var108;
      HideAllCommand var109 = new HideAllCommand();
      var54[10] = var109;
      HistoryCommand var110 = new HistoryCommand();
      var54[11] = var110;
      KitCommand var111 = new KitCommand();
      var54[12] = var111;
      LeaveCommand var112 = new LeaveCommand();
      var54[13] = var112;
      LoadCommand var113 = new LoadCommand();
      var54[14] = var113;
      MacroCommand var114 = new MacroCommand();
      var54[15] = var114;
      ModulesCommand var115 = new ModulesCommand();
      var54[16] = var115;
      NbtCommand var116 = new NbtCommand();
      var54[17] = var116;
      NotifyCommand var117 = new NotifyCommand();
      var54[18] = var117;
      OpenFolderCommand var118 = new OpenFolderCommand();
      var54[19] = var118;
      PrefixCommand var119 = new PrefixCommand();
      var54[20] = var119;
      QueueCommand var120 = new QueueCommand();
      var54[21] = var120;
      ResetCommand var121 = new ResetCommand();
      var54[22] = var121;
      ResetGuiCommand var122 = new ResetGuiCommand();
      var54[23] = var122;
      SaveCommand var123 = new SaveCommand();
      var54[24] = var123;
      ReloadSoundCommand var124 = new ReloadSoundCommand();
      var54[25] = var124;
      SkinGrabCommand var125 = new SkinGrabCommand();
      var54[26] = var125;
      StatsCommand var126 = new StatsCommand();
      var54[27] = var126;
      ToggleCommand var127 = new ToggleCommand();
      var54[28] = var127;
      VanishCommand var128 = new VanishCommand();
      var54[29] = var128;
      VClipCommand var129 = new VClipCommand();
      var54[30] = var129;
      WaypointCommand var130 = new WaypointCommand();
      var54[31] = var130;
      YawCommand var131 = new YawCommand();
      var54[32] = var131;
      this.setValue543(var54);

      for (Module var137 : Managers.manager2.getList530()) {
         Module var98 = var137;
         ClientCommand var60 = new ClientCommand(var98);
         this.setValue544(var60);
      }

      Object[] var57 = new Object[1];
      Integer var135 = this.list.size();
      var57[0] = var135;
      Hachimi.info("Registered {} commands!", var57);

      for (Command var6 : this.list) {
         for (LiteralArgumentBuilder var8 : var6.getCommandBuilders()) {
            Command var39 = var6;
            LiteralArgumentBuilder var58 = var8;
            var39.buildCommand(var58);
            CommandDispatcher var41 = this.commandDispatcher;
            LiteralArgumentBuilder var59 = var8;
            LiteralCommandNode var42 = var41.register(var59);
         }
      }
   }

   @EventListener(priority = 999)
   public void onChatScreenSendMessageEvent(ChatScreenSendMessageEvent var1) {
      String var6 = var1.getString81().trim();
      String var11 = var6;
      String var23 = this.string;
      if (var11.startsWith(var23)) {
         String var7 = var6.substring(1);
         var1.cancel();
         ChatHud var18 = MINECRAFTCLIENT.inGameHud.getChatHud();
         String var25 = var6;
         var18.addToMessageHistory(var25);

         try {
            CommandDispatcher var20 = this.commandDispatcher;
            CommandDispatcher var27 = this.commandDispatcher;
            String var4 = var7;
            CommandSource var29 = this.commandSource;
            ParseResults var28 = var27.parse(var4, var29);
            int var21 = var20.execute(var28);
         } catch (Exception var30) {
         }
      }
   }

   @EventListener
   public void onKeyboardOnKeyEvent(KeyboardOnKeyEvent var1) {
      if (var1.method77() == 1) {
         int var7 = var1.method76();
         int var13 = this.intVal;
         if (var7 == var13 && MINECRAFTCLIENT.currentScreen == null) {
            var1.cancel();
            MinecraftClient var11 = MINECRAFTCLIENT;
            ChatScreen var14 = new ChatScreen("");
            var11.setScreen(var14);
         }
      }
   }

   @EventListener
   public void onChatInputSuggestorRefreshEvent(ChatInputSuggestorRefreshEvent var1) {
      String var6 = this.string;
      var1.setValue55(var6);
      CommandDispatcher var8 = this.commandDispatcher;
      var1.setValue403(var8);
      CommandSource var10 = this.commandSource;
      var1.setValue402(var10);
   }

   private LiteralArgumentBuilder<Object> method542(String var1, LiteralCommandNode<?> var2) {
      LiteralArgumentBuilder var11 = LiteralArgumentBuilder.literal(var1.toLowerCase());
      Predicate var29 = var2.getRequirement();
      LiteralArgumentBuilder var13 = (LiteralArgumentBuilder)var11.requires(var29);
      CommandNode var31 = var2.getRedirect();
      RedirectModifier var35 = var2.getRedirectModifier();
      boolean var36 = var2.isFork();
      LiteralArgumentBuilder var15 = (LiteralArgumentBuilder)var13.forward(var31, var35, var36);
      com.mojang.brigadier.Command var33 = var2.getCommand();
      LiteralArgumentBuilder var7 = (LiteralArgumentBuilder)var15.executes(var33);

      for (CommandNode var9 : var2.getChildren()) {
         LiteralArgumentBuilder var27 = var7;
         CommandNode var34 = var9;
         ArgumentBuilder var28 = var27.then(var34);
      }

      return var7;
   }

   private void setValue543(Command... var1) {
      int var5 = var1.length;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var3 = var5;
         if (var11 >= var3) {
            return;
         }

         int var15 = var6;
         Command var16 = var1[var15];
         this.setValue544(var16);
         var6++;
      }
   }

   private void setValue544(Command var1) {
      boolean var5 = this.list.add(var1);
   }

   public List<Command> getList522() {
      return this.list;
   }

   public Command method545(String var1) {
      for (Command var5 : this.list) {
         if (var5.getName().equalsIgnoreCase(var1)) {
            return var5;
         }
      }

      return null;
   }

   public String getString81() {
      return this.string;
   }

   public void method546(String var1, int var2) {
      this.string = var1;
      this.intVal = var2;
   }

   public CommandDispatcher<CommandSource> getCommandDispatcher404() {
      return this.commandDispatcher;
   }

   public CommandSource getCommandSource401() {
      return this.commandSource;
   }
}
