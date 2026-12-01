package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.option.KeyBinding;

public class AutoWalk extends Toggle {
   private static AutoWalk autoWalkModule;
   Config<Boolean> config1;

   public AutoWalk() {
      super("AutoWalk", "Automatically moves forward", COMBATMISCEnum.MOVEMENT);
      Boolean var25 = false;
      BooleanConfig var16 = new BooleanConfig("Lock", "Stops movement when sneaking or jumping", var25);
      Config var13 = this.register(var16);
      this.config1 = var13;
      autoWalkModule = this;
   }

   public static AutoWalk getAutoWalkModule1369() {
      return autoWalkModule;
   }

   @Override
   public void execute54() {
      System.out.println("Baritone has been removed");
   }

   @Override
   public void onDisable() {
      MINECRAFTCLIENT.options.forwardKey.setPressed(false);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         KeyBinding var7;
         boolean var24;
         label22: {
            var7 = MINECRAFTCLIENT.options.forwardKey;
            if (!MINECRAFTCLIENT.options.sneakKey.isPressed()) {
               if (!this.config1.getValue()) {
                  var24 = true;
                  break label22;
               }

               if (MINECRAFTCLIENT.options.jumpKey.isPressed()) {
                  var24 = false;
                  break label22;
               }

               if (MINECRAFTCLIENT.player.isOnGround()) {
                  var24 = true;
                  break label22;
               }
            }

            var24 = false;
         }

         var7.setPressed(var24);
      }
   }
}
