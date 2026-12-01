package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.TWITTERIOSEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ChatHudAddMessageEvent2;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.sound.SoundEvent;

public class PMSound extends Toggle {
   private static PMSound pMSoundModule;
   Config<TWITTERIOSEnum> config1;

   public PMSound() {
      super("PMSound", "Plays a sound for private messages", COMBATMISCEnum.MISC);
      TWITTERIOSEnum var24 = TWITTERIOSEnum.TWITTER;
      TWITTERIOSEnum[] var25 = TWITTERIOSEnum.values();
      EnumConfig var16 = new EnumConfig<>("Sounds", "The sound to play for PM", var24, var25);
      Config var13 = this.register(var16);
      this.config1 = var13;
      pMSoundModule = this;
   }

   public static PMSound getPMSoundModule1318() {
      return pMSoundModule;
   }

   @EventListener
   public void onChatHudAddMessageEvent2(ChatHudAddMessageEvent2 var1) {
      String var7 = var1.getText391().getString();
      if (!var7.startsWith("<")) {
         HachimiclientManager var16;
         SoundEvent var27;
         label44: {
            label43: {
               label42: {
                  label41: {
                     label40: {
                        if (!var7.contains("whispers:")) {
                           if (!var7.contains("says:")) {
                              return;
                           }

                           var16 = Managers.hachimiclientManager;
                           PMSound var22 = this;
                           Config var23 = var22.config1;
                           Object var24 = var23.getValue();
                           TWITTERIOSEnum var25 = (TWITTERIOSEnum)var24;
                           int var26 = var25.ordinal();
                           switch (var26) {
                              case 0:
                                 break label42;
                              case 1:
                                 break label41;
                              case 2:
                                 break label40;
                              case 3:
                                 break;
                              default:
                                 break label43;
                           }
                        } else {
                           var16 = Managers.hachimiclientManager;
                           PMSound var34 = this;
                           Config var35 = var34.config1;
                           Object var36 = var35.getValue();
                           TWITTERIOSEnum var37 = (TWITTERIOSEnum)var36;
                           int var38 = var37.ordinal();
                           switch (var38) {
                              case 0:
                                 break label42;
                              case 1:
                                 break label41;
                              case 2:
                                 break label40;
                              case 3:
                                 break;
                              default:
                                 break label43;
                           }
                        }

                        var27 = HachimiclientManager.SOUNDEVENT7;
                        break label44;
                     }

                     var27 = HachimiclientManager.SOUNDEVENT6;
                     break label44;
                  }

                  var27 = HachimiclientManager.SOUNDEVENT5;
                  break label44;
               }

               var27 = HachimiclientManager.SOUNDEVENT4;
               break label44;
            }

            Object var33 = null;
            Object var6 = null;
            MatchException var28 = new MatchException((String)var33, (Throwable)var6);
            throw var28;
         }

         var16.setValue737(var27);
      }
   }

   public TWITTERIOSEnum getTWITTERIOSEnum1319() {
      return this.config1.getValue();
   }
}
