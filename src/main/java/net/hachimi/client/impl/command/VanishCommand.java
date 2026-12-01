package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.mixin.EntityAccessor;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;

public class VanishCommand extends Command {
   private Entity entity;
   private static final String a = "Invalid usage! Usage: ";

   public VanishCommand() {
      super("Vanish", "Desyncs the riding entity", literal("vanish"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var19 = StringArgumentType.string();
      RequiredArgumentBuilder var14 = argument("mount", var19);
      String[] var21 = new String[]{"mount", "remount"};
      SuggestionProvider var22 = suggest(var21);
      ArgumentBuilder var16 = var14.suggests(var22).executes(var1x -> {
         String var6 = StringArgumentType.getString(var1x, "mount");
         if (var6.equalsIgnoreCase("dismount")) {
            if (MINECRAFTCLIENT.player.isRiding() && MINECRAFTCLIENT.player.getVehicle() != null) {
               if (this.entity != null) {
                  HachimiHelper2.setValue1848("Entity vanished, must remount before mounting!");
                  return 0;
               }

               Entity var57 = MINECRAFTCLIENT.player.getVehicle();
               this.entity = var57;
               MINECRAFTCLIENT.player.dismountVehicle();
               ClientWorld var42 = MINECRAFTCLIENT.world;
               int var60 = this.entity.getId();
               RemovalReason var66 = RemovalReason.DISCARDED;
               var42.removeEntity(var60, var66);
            }
         } else if (var6.equalsIgnoreCase("remount")) {
            if (this.entity == null) {
               HachimiHelper2.setValue1848("No vanished entity!");
               return 0;
            }

            ((EntityAccessor)(Object)this.entity).hookUnsetRemoved();
            ClientWorld var18 = MINECRAFTCLIENT.world;
            Entity var49 = this.entity;
            var18.addEntity(var49);
            ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
            Entity var51 = this.entity;
            boolean var21x = var20.startRiding(var51, true);
            Object var52 = null;
            this.entity = (Entity)var52;
         }

         return 1;
      });
      ArgumentBuilder var12 = ((LiteralArgumentBuilder)var1.then(var16)).executes(var1x -> {
         HachimiHelper2.setValue1848(a + this.getUsage());
         return 1;
      });
   }
}
