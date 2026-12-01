package net.hachimi.client.util;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.EntityListConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ParseHelper implements ArgumentType<Object> {
   public static ParseHelper getParseHelper45() {
      return new ParseHelper();
   }

   public static Object method46(CommandContext<?> var0, String var1) {
      Class<Object> var4 = Object.class;
      return var0.getArgument(var1, var4);
   }

   @Override
   public Object parse(StringReader var1) throws CommandSyntaxException {
      String var6 = var1.readString();
      DefaultedRegistry var11 = Registries.ITEM;
      String var45 = var6;
      Identifier var32 = Identifier.of("minecraft", var45);
      Item var7 = (Item)var11.get(var32);
      Item var14 = var7;
      Item var33 = Items.AIR;
      if (var14 != var33) {
         return var7;
      }

      DefaultedRegistry var16 = Registries.BLOCK;
      String var47 = var6;
      Identifier var36 = Identifier.of("minecraft", var47);
      Block var8 = (Block)var16.get(var36);
      Block var19 = var8;
      Block var37 = Blocks.AIR;
      if (var19 != var37) {
         return var8;
      }

      DefaultedRegistry var21 = Registries.ENTITY_TYPE;
      String var49 = var6;
      Identifier var40 = Identifier.of("minecraft", var49);
      EntityType var9 = (EntityType)var21.get(var40);
      if (!var6.equalsIgnoreCase("pig")) {
         EntityType var26 = var9;
         EntityType var43 = EntityType.PIG;
         if (var26 != var43) {
            return var9;
         }

         DynamicCommandExceptionType var28 = CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherParseException();
         Object var51 = null;
         throw var28.createWithContext(var1, var51);
      } else {
         return var9;
      }
   }

   @Override
   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      label69: {
         label66: {
            Config var7;
            label70: {
               label64: {
                  label71: {
                     var7 = ListSuggestionsHelper2.method44(var1, "setting");
                     String var8 = StringArgumentType.getString(var1, "value");
                     if (!var8.equalsIgnoreCase("add")) {
                        if (!var8.equalsIgnoreCase("remove") && !var8.equalsIgnoreCase("del")) {
                           return var2.buildFuture();
                        }

                        Config var22 = var7;
                        boolean var23 = var22 instanceof ItemListConfig;
                        if (!var23) {
                           break label71;
                        }
                     } else {
                        Config var90 = var7;
                        boolean var91 = var90 instanceof ItemListConfig;
                        if (!var91) {
                           break label71;
                        }
                     }

                     for (Item var10 : Registries.ITEM) {
                        DefaultedRegistry var66 = Registries.ITEM;
                        Item var79 = var10;
                        String var68 = var66.getId(var79).getPath();
                        SuggestionsBuilder var32 = var2.suggest(var68);
                     }

                     Config var33 = var7;
                     boolean var34 = var33 instanceof BlockListConfig;
                     if (!var34) {
                        break label70;
                     }
                     break label64;
                  }

                  Config var92 = var7;
                  boolean var93 = var92 instanceof BlockListConfig;
                  if (!var93) {
                     break label70;
                  }
               }

               for (Block var88 : Registries.BLOCK) {
                  DefaultedRegistry var69 = Registries.BLOCK;
                  Block var80 = var88;
                  String var71 = var69.getId(var80).getPath();
                  SuggestionsBuilder var43 = var2.suggest(var71);
               }

               Config var44 = var7;
               boolean var45 = var44 instanceof EntityListConfig;
               if (!var45) {
                  break label69;
               }
               break label66;
            }

            Config var94 = var7;
            boolean var95 = var94 instanceof EntityListConfig;
            if (!var95) {
               break label69;
            }
         }

         for (EntityType var89 : Registries.ENTITY_TYPE) {
            DefaultedRegistry var72 = Registries.ENTITY_TYPE;
            EntityType var81 = var89;
            String var74 = var72.getId(var81).getPath();
            SuggestionsBuilder var54 = var2.suggest(var74);
         }

         SuggestionsBuilder var55 = var2;
         return var55.buildFuture();
      }

      SuggestionsBuilder var96 = var2;
      return var96.buildFuture();
   }
}
