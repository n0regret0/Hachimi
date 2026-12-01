package net.hachimi.client.impl.module;

import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.IGNORETARGETEnum;
import net.hachimi.client.api.module.Toggle;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

public class GhostHand extends Toggle {
   private static GhostHand ghostHandModule;
   Config<IGNORETARGETEnum> config1;
   Config<List<Block>> config2;
   Config<List<Block>> config6;

   public static GhostHand getGhostHandModule1514() {
      return ghostHandModule;
   }

   public GhostHand() {
      super("GhostHand", "Interact with blocks through walls (bypass reach/collision check)", COMBATMISCEnum.PLAYER);
      IGNORETARGETEnum var42 = IGNORETARGETEnum.IGNORE;
      IGNORETARGETEnum[] var49 = IGNORETARGETEnum.values();
      EnumConfig var22 = new EnumConfig<>("Mode", "Block filter mode", var42, var49);
      Config var15 = this.register(var22);
      this.config1 = var15;
      Block var45 = Blocks.CHEST;
      BlockListConfig var23 = new BlockListConfig("TargetList", "Only allow interacting with these blocks (Target mode)", var45, () -> {
         Object var4 = this.config1.getValue();
         IGNORETARGETEnum var2 = IGNORETARGETEnum.TARGET;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var17 = this.register(var23);
      this.config2 = var17;
      Block var48 = Blocks.BEDROCK;
      BlockListConfig var24 = new BlockListConfig("IgnoreList", "Block these blocks from GhostHand (Ignore mode)", var48, () -> {
         Object var4 = this.config1.getValue();
         IGNORETARGETEnum var2 = IGNORETARGETEnum.IGNORE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var19 = this.register(var24);
      this.config6 = var19;
      ghostHandModule = this;
   }

   public boolean method1212(Block var1) {
      return switch ((IGNORETARGETEnum)this.config1.getValue()) {
         case IGNORE -> this.config6.getValue().contains(var1);
         case TARGET -> {
            if (!this.config2.getValue().contains(var1)) {
               yield true;
            } else {
               yield false;
            }
         }
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var15 = new MatchException((String)var4, (Throwable)var5);
            throw var15;
         }
      };
   }
}
