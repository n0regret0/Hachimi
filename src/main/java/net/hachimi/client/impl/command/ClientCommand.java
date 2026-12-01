package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EntityListConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper2;
import net.hachimi.client.util.ParseHelper;
import net.hachimi.client.util.SPACEHelper;
import net.hachimi.client.util.ToJsonHelper;
import net.minecraft.block.Block;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class ClientCommand extends Command {
   private final Module module;

   public ClientCommand(Module var1) {
      super(var1.getName(), var1.getString81(), literal(var1.getName().toLowerCase()));
      this.module = var1;
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper2 var20 = ListSuggestionsHelper2.method43(this.module);
      RequiredArgumentBuilder var12 = argument("setting", var20);
      StringArgumentType var30 = StringArgumentType.string();
      RequiredArgumentBuilder var26 = argument("value", var30).suggests((var0, var1x) -> {
         Config var6 = ListSuggestionsHelper2.method44(var0, "setting");
         if (var6 instanceof BlockListConfig || var6 instanceof ItemListConfig) {
            SuggestionsBuilder var37x = var1x;
            String var47 = "add";
            SuggestionsBuilder var38 = var37x.suggest(var47);
            SuggestionsBuilder var39x = var1x;
            String var48 = "del";
            SuggestionsBuilder var40 = var39x.suggest(var48);
            SuggestionsBuilder var41 = var1x;
            String var49 = "remove";
            SuggestionsBuilder var42 = var41.suggest(var49);
            SuggestionsBuilder var43 = var1x;
            String var50 = "clear";
            SuggestionsBuilder var44 = var43.suggest(var50);
            SuggestionsBuilder var45 = var1x;
            String var51 = "list";
            SuggestionsBuilder var46 = var45.suggest(var51);
         } else if (var6 instanceof EntityListConfig) {
            SuggestionsBuilder var14 = var1x;
            String var28 = "add";
            SuggestionsBuilder var15x = var14.suggest(var28);
            SuggestionsBuilder var16 = var1x;
            String var30x = "del";
            SuggestionsBuilder var17 = var16.suggest(var30x);
            SuggestionsBuilder var18 = var1x;
            String var32 = "remove";
            SuggestionsBuilder var19 = var18.suggest(var32);
            SuggestionsBuilder var20x = var1x;
            String var34 = "clear";
            SuggestionsBuilder var21 = var20x.suggest(var34);
            SuggestionsBuilder var22 = var1x;
            String var36 = "list";
            SuggestionsBuilder var23 = var22.suggest(var36);
         }

         return var1x.buildFuture();
      }).executes(var1x -> {
         Config var7 = ListSuggestionsHelper2.method44(var1x, "setting");
         String var8 = StringArgumentType.getString(var1x, "value");
         if (var8.equalsIgnoreCase("list")) {
            Config var46 = var7;
            String var60 = var8;
            return this.listItems(var46, var60);
         }

         if (var8.equalsIgnoreCase("reset")) {
            var7.resetValue();
            Object[] var57 = new Object[1];
            String var74 = var7.getName();
            var57[0] = var74;
            HachimiHelper2.method93("§7%s§f was reset to default value", var57);
            return 1;
         }

         if (var8.equalsIgnoreCase("clear")) {
            if (var7 instanceof ItemListConfig) {
               ((ItemListConfig)var7).clear();
            } else if (var7 instanceof BlockListConfig) {
               ((BlockListConfig)var7).clear();
            } else if (var7 instanceof EntityListConfig) {
               ((EntityListConfig)var7).clear();
            }

            Object[] var54 = new Object[1];
            String var72 = var7.getName();
            var54[0] = var72;
            HachimiHelper2.method93("§7%s§f was cleared", var54);
            return 1;
         } else {
            Config var51 = var7;
            String var63 = var8;
            return this.updateValue(var51, var63);
         }
      });
      ParseHelper var39 = ParseHelper.getParseHelper45();
      ArgumentBuilder var37 = argument("list", var39).executes(var1x -> {
         Config var6 = ListSuggestionsHelper2.method44(var1x, "setting");
         if (var6 instanceof BlockListConfig || var6 instanceof ItemListConfig) {
            CommandContext var37x = var1x;
            String var42 = "value";
            String var38 = StringArgumentType.getString(var37x, var42);
            String var35 = var38;
            CommandContext var39x = var1x;
            String var43 = "list";
            Object var40 = ParseHelper.method46(var39x, var43);
            Object var36 = var40;
            ClientCommand var41 = this;
            Config var44 = var6;
            String var45 = var35;
            Object var46 = var36;
            return var41.addDeleteItem(var44, var45, var46);
         } else if (var6 instanceof EntityListConfig) {
            CommandContext var17 = var1x;
            String var25 = "value";
            String var18 = StringArgumentType.getString(var17, var25);
            String var7 = var18;
            CommandContext var19 = var1x;
            String var27x = "list";
            Object var20x = ParseHelper.method46(var19, var27x);
            Object var8 = var20x;
            ClientCommand var21 = this;
            Config var28 = var6;
            String var31 = var7;
            Object var34 = var8;
            return var21.addDeleteItem(var28, var31, var34);
         } else {
            return 0;
         }
      });
      ArgumentBuilder var27 = var26.then(var37);
      ArgumentBuilder var15 = ((RequiredArgumentBuilder)var12.then(var27)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide a value!");
         return 1;
      });
      ArgumentBuilder var10 = ((LiteralArgumentBuilder)var1.then(var15)).executes(var1x -> {
         if (this.module instanceof Toggle var9) {
            var9.execute51();
            String var18 = "%s is now %s";
            Object[] var21 = new Object[2];
            String var24 = "§7" + var9.getName() + "§f";
            var21[0] = var24;
            byte var22 = 1;
            String var29;
            if (var9.isFlag84()) {
               var29 = "§senabled§f";
            } else {
               var29 = "§cdisabled§f";
            }

            var21[var22] = var29;
            HachimiHelper2.method93(var18, var21);
         }

         return 1;
      });
   }

   private int addDeleteItem(Config<?> var1, String var2, Object var3) {
      if (var1 instanceof ItemListConfig) {
         if (!(var3 instanceof Item var8)) {
            HachimiHelper2.setValue1848("Not an item!");
            return 0;
         }

         if (var2.equalsIgnoreCase("add")) {
            ItemListConfig var17 = (ItemListConfig)var1;
            Item var97 = var8;
            var17.add(var97);
            String var20 = var8.getName().getString();
            String var99 = var1.getName();
            HachimiHelper2.setValue55("Added §s" + var20 + "§f to §7" + var99);
         } else if (!var2.equalsIgnoreCase("del")) {
            if (var2.equalsIgnoreCase("remove")) {
               Config var27 = var1;
               ItemListConfig var28 = (ItemListConfig)var27;
               Item var104 = var8;
               var28.remove(var104);
               Item var29 = var8;
               Text var30 = var29.getName();
               String var31 = var30.getString();
               Config var105 = var1;
               String var106 = var105.getName();
               String var32 = "Removed §c" + var31 + "§f from §7" + var106;
               HachimiHelper2.setValue55(var32);
            }
         } else {
            Config var156 = var1;
            ItemListConfig var157 = (ItemListConfig)var156;
            Item var174 = var8;
            var157.remove(var174);
            Item var158 = var8;
            Text var159 = var158.getName();
            String var160 = var159.getString();
            Config var175 = var1;
            String var176 = var175.getName();
            String var161 = "Removed §c" + var160 + "§f from §7" + var176;
            HachimiHelper2.setValue55(var161);
         }
      } else if (var1 instanceof BlockListConfig) {
         if (var3 instanceof Item) {
            var3 = Block.getBlockFromItem((Item)var3);
         }

         if (!(var3 instanceof Block var154)) {
            HachimiHelper2.setValue1848("Not a block!");
            return 0;
         }

         if (var2.equalsIgnoreCase("add")) {
            BlockListConfig var51 = (BlockListConfig)var1;
            Block var110 = var154;
            var51.add(var110);
            String var54 = var154.getName().getString();
            String var112 = var1.getName();
            HachimiHelper2.setValue55("Added §s" + var54 + "§f to §7" + var112);
         } else if (!var2.equalsIgnoreCase("del")) {
            if (var2.equalsIgnoreCase("remove")) {
               Config var60 = var1;
               BlockListConfig var61 = (BlockListConfig)var60;
               Block var117 = var154;
               var61.remove(var117);
               Block var62 = var154;
               MutableText var63 = var62.getName();
               String var64 = var63.getString();
               Config var118 = var1;
               String var119 = var118.getName();
               String var65 = "Removed §c" + var64 + "§f from §7" + var119;
               HachimiHelper2.setValue55(var65);
            }
         } else {
            Config var162 = var1;
            BlockListConfig var163 = (BlockListConfig)var162;
            Block var177 = var154;
            var163.remove(var177);
            Block var164 = var154;
            MutableText var165 = var164.getName();
            String var166 = var165.getString();
            Config var178 = var1;
            String var179 = var178.getName();
            String var167 = "Removed §c" + var166 + "§f from §7" + var179;
            HachimiHelper2.setValue55(var167);
         }
      } else if (var1 instanceof EntityListConfig) {
         if (!(var3 instanceof EntityType var155)) {
            HachimiHelper2.setValue1848("Not an entity type!");
            return 0;
         }

         if (var2.equalsIgnoreCase("add")) {
            EntityListConfig var88 = (EntityListConfig)var1;
            EntityType var130 = var155;
            var88.add(var130);
            String var91 = var155.getName().getString();
            String var132 = var1.getName();
            HachimiHelper2.setValue55("Added §s" + var91 + "§f to §7" + var132);
         } else if (!var2.equalsIgnoreCase("del")) {
            if (var2.equalsIgnoreCase("remove")) {
               Config var81 = var1;
               EntityListConfig var82 = (EntityListConfig)var81;
               EntityType var127 = var155;
               var82.remove(var127);
               EntityType var83 = var155;
               Text var84 = var83.getName();
               String var85 = var84.getString();
               Config var128 = var1;
               String var129 = var128.getName();
               String var86 = "Removed §c" + var85 + "§f from §7" + var129;
               HachimiHelper2.setValue55(var86);
            }
         } else {
            Config var168 = var1;
            EntityListConfig var169 = (EntityListConfig)var168;
            EntityType var180 = var155;
            var169.remove(var180);
            EntityType var170 = var155;
            Text var171 = var170.getName();
            String var172 = var171.getString();
            Config var181 = var1;
            String var182 = var181.getName();
            String var173 = "Removed §c" + var172 + "§f from §7" + var182;
            HachimiHelper2.setValue55(var173);
         }
      }

      return 1;
   }

   private int listItems(Config<?> var1, String var2) {
      if (var1 instanceof ItemListConfig) {
         List<Item> var7 = (List<Item>)var1.getValue();
         if (var2.equalsIgnoreCase("list")) {
            if (var7.isEmpty()) {
               HachimiHelper2.setValue1848("There are no items in the list!");
               return 1;
            }

            ArrayList<String> var22 = new ArrayList<>();
            ArrayList<String> var8 = var22;

            for (Item var10 : var7) {
               ArrayList<String> var34 = var8;
               String var93 = var10.getName().getString();
               boolean var35 = var34.add(var93);
            }

            String var28 = var1.getName();
            ArrayList<String> var114 = var8;
            String var90 = String.join(", ", var114);
            HachimiHelper2.setValue55("§7" + var28 + "§f: " + var90);
         }
      } else if (var1 instanceof BlockListConfig) {
         List<Block> var128 = (List<Block>)var1.getValue();
         if (var2.equalsIgnoreCase("list")) {
            if (var128.isEmpty()) {
               HachimiHelper2.setValue1848("There are no blocks in the list!");
               return 1;
            }

            ArrayList<String> var45 = new ArrayList<>();
            ArrayList<String> var130 = var45;

            for (Block var134 : var128) {
               ArrayList<String> var53 = var130;
               String var98 = var134.getName().getString();
               boolean var54 = var53.add(var98);
            }

            String var56 = var1.getName();
            ArrayList<String> var117 = var130;
            String var101 = String.join(", ", var117);
            HachimiHelper2.setValue55("§7" + var56 + "§f: " + var101);
         }
      } else if (var1 instanceof EntityListConfig) {
         List<EntityType> var129 = (List<EntityType>)var1.getValue();
         if (var2.equalsIgnoreCase("list")) {
            if (var129.isEmpty()) {
               HachimiHelper2.setValue1848("There are no entities in the list!");
               return 1;
            }

            ArrayList<String> var70 = new ArrayList<>();
            ArrayList<String> var131 = var70;

            for (EntityType var135 : var129) {
               ArrayList var78 = var131;
               String var107 = var135.getName().getString();
               boolean var79 = var78.add(var107);
            }

            String var81 = var1.getName();
            ArrayList var121 = var131;
            String var110 = String.join(", ", var121);
            HachimiHelper2.setValue55("§7" + var81 + "§f: " + var110);
         }
      }

      return 1;
   }

   private int updateValue(Config<?> var1, String var2) {
      if (var1 == null) {
         return 0;
      }

      if (var2 == null) {
         return 0;
      }

      try {
         if (var1.getValue() instanceof Integer) {
            Integer var10 = Integer.parseInt(var2);
            double var22 = var10.doubleValue();
            double var219 = ((NumberConfig)var1).getMin().doubleValue();
            if (var22 < var219) {
               HachimiHelper2.setValue1848("Value less than min!");
               return 0;
            }

            double var26 = var10.doubleValue();
            double var224 = ((NumberConfig)var1).getMax().doubleValue();
            if (var26 > var224) {
               HachimiHelper2.setValue1848("Value greater than max!");
               return 0;
            }

            Integer var4 = var10;
            ((Config)var1).setValue(var4);
            Object[] var167 = new Object[2];
            String var282 = var1.getName();
            var167[0] = var282;
            String var284 = var10.toString();
            var167[1] = var284;
            HachimiHelper2.method93("§7%s§f was set to §s%s", var167);
         } else if (var1.getValue() instanceof Float) {
            Float var317 = Float.parseFloat(var2);
            double var124 = var317.doubleValue();
            double var243 = ((NumberConfig)var1).getMin().doubleValue();
            if (var124 < var243) {
               HachimiHelper2.setValue1848("Value less than min!");
               return 0;
            }

            double var128 = var317.doubleValue();
            double var248 = ((NumberConfig)var1).getMax().doubleValue();
            if (var128 > var248) {
               HachimiHelper2.setValue1848("Value greater than max!");
               return 0;
            }

            Float var206 = var317;
            ((Config)var1).setValue(var206);
            Object[] var209 = new Object[2];
            String var304 = var1.getName();
            var209[0] = var304;
            String var306 = var317.toString();
            var209[1] = var306;
            HachimiHelper2.method93("§7%s§f was set to §s%s", var209);
         } else if (var1.getValue() instanceof Double) {
            Double var318 = Double.parseDouble(var2);
            double var148 = var318;
            double var256 = ((NumberConfig)var1).getMin().doubleValue();
            if (var148 < var256) {
               HachimiHelper2.setValue1848("Value less than min!");
               return 0;
            }

            double var155 = var318;
            double var262 = ((NumberConfig)var1).getMax().doubleValue();
            if (var155 > var262) {
               HachimiHelper2.setValue1848("Value greater than max!");
               return 0;
            }

            Double var213 = var318;
            ((Config)var1).setValue(var213);
            Object[] var216 = new Object[2];
            String var308 = var1.getName();
            var216[0] = var308;
            String var310 = var318.toString();
            var216[1] = var310;
            HachimiHelper2.method93("§7%s§f was set to §s%s", var216);
         }
      } catch (NumberFormatException var324) {
         HachimiHelper2.setValue1848("Not a number!");
      }

      if (var1.getValue() instanceof Boolean) {
         Boolean var322 = this.parseBoolean(var2);
         if (var322 == null) {
            HachimiHelper2.setValue1848("Invalid value!");
            return 0;
         }

         Boolean var199 = var322;
         ((Config)var1).setValue(var199);
         String var110 = "§7%s§f was set to §s%s";
         Object[] var202 = new Object[2];
         String var297 = var1.getName();
         var202[0] = var297;
         byte var277 = 1;
         String var301;
         if (var322) {
            var301 = "True";
         } else {
            var301 = "False";
         }

         var202[var277] = var301;
         HachimiHelper2.method93(var110, var202);
      } else if (!(var1.getValue() instanceof Enum)) {
         if (var1.getValue() instanceof ToJsonHelper var316) {
            if (var1.getName().equalsIgnoreCase("Keybind")) {
               HachimiHelper2.setValue1848("Use the 'bind' command to keybind modules!");
               return 0;
            }

            String var271 = var1.getId();
            int var289 = SPACEHelper.method1843(var2);
            Runnable var311 = var316.getRunnable82();
            ToJsonHelper var178 = new ToJsonHelper(var271, var289, var311);
            ((Config)var1).setValue(var178);
            Object[] var181 = new Object[2];
            String var291 = var1.getName();
            var181[0] = var291;
            var181[1] = var2;
            HachimiHelper2.method93("§7%s§f was set to key §s%s", var181);
         } else if (var1.getValue() instanceof String) {
            ((Config)var1).setValue(var2);
         } else if (var1.getValue() instanceof Color) {
            try {
               Color var170 = ((ColorConfig)var1).parseColor(var2);
               ((Config)var1).setValue(var170);
               Object[] var173 = new Object[2];
               String var286 = var1.getName();
               var173[0] = var286;
               var173[1] = var2;
               HachimiHelper2.method93("§7%s§f was set to §s%s", var173);
            } catch (IllegalArgumentException var323) {
               HachimiHelper2.setValue1848("Invalid color!");
            }
         }
      } else {
         String[] var321 = Arrays.stream((Enum[])((Enum)var1.getValue()).getClass().getEnumConstants()).map(Enum::name).toArray(String[]::new);
         int var12 = -1;
         int var13 = 0;

         while (true) {
            int var85 = var13;
            int var186 = var321.length;
            if (var85 < var186) {
               String[] var86 = var321;
               int var187 = var13;
               if (!var86[var187].equalsIgnoreCase(var2)) {
                  var13++;
                  continue;
               }

               var12 = var13;
               int var90 = var12;
               byte var189 = -1;
               if (var90 == var189) {
                  break;
               }
            } else {
               int var325 = var12;
               byte var326 = -1;
               if (var325 == var326) {
                  break;
               }
            }

            Class var97 = ((Enum)var1.getValue()).getClass();
            String[] var191 = var321;
            int var234 = var12;
            String var192 = var191[var234];
            Enum var193 = Enum.valueOf(var97, var192);
            ((Config)var1).setValue(var193);
            Object[] var196 = new Object[2];
            String var294 = var1.getName();
            var196[0] = var294;
            var196[1] = var2;
            HachimiHelper2.method93("§7%s§f was set to mode §s%s", var196);
            return 1;
         }

         HachimiHelper2.setValue1848("Not a valid mode!");
         return 0;
      }

      return 1;
   }

   private Boolean parseBoolean(String var1) {
      if (!var1.equalsIgnoreCase("True")) {
         if (var1.equalsIgnoreCase("On")) {
            boolean var19 = true;
            return var19;
         }

         if (!var1.equalsIgnoreCase("False")) {
            if (var1.equalsIgnoreCase("Off")) {
               boolean var18 = false;
               return var18;
            } else {
               return null;
            }
         } else {
            boolean var14 = false;
            return var14;
         }
      } else {
         boolean var16 = true;
         return var16;
      }
   }
}
