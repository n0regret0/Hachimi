package net.hachimi.client.api.module;

import net.hachimi.client.api.HiddenInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.ToggleConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper122;
import net.hachimi.client.util.ToJsonHelper;
import net.minecraft.sound.SoundEvent;

public class Toggle extends Module implements HiddenInterface {
   private final Animation animation;
   public final Helper122 helper122;
   public final Helper122 helper1221;
   public String string2;
   Config<Boolean> config;
   Config<ToJsonHelper> config3;
   Config<Boolean> config4;
   Config<Boolean> config5;

   public Toggle(String var1, String var2, COMBATMISCEnum var3) {
      super(var1, var2, var3);
      LINEARSINEINEnum var9 = LINEARSINEINEnum.CUBIC_IN_OUT;
      Animation var24 = new Animation(false, 300.0F, var9);
      this.animation = var24;
      Helper122 var25 = new Helper122();
      this.helper122 = var25;
      Helper122 var26 = new Helper122();
      this.helper1221 = var26;
      this.string2 = "";
      Boolean var77 = false;
      ToggleConfig var38 = new ToggleConfig("Enabled", "The module enabled state", var77);
      Config var29 = this.register(var38);
      this.config = var29;
      String var94 = this.getId();
      ToJsonHelper var80 = new ToJsonHelper(var94, -1, () -> this.execute51());
      MacroConfig var39 = new MacroConfig("Keybind", "The keybind to toggle the module", var80);
      Config var31 = this.register(var39);
      this.config3 = var31;
      Boolean var84 = false;
      BooleanConfig var40 = new BooleanConfig("Hidden", "The hidden state of the module in the arraylist", var84, () -> false);
      Config var33 = this.register(var40);
      this.config4 = var33;
      Boolean var88 = true;
      BooleanConfig var41 = new BooleanConfig("Notify", "Notifies you when the module is toggled in chat", var88, () -> false);
      Config var35 = this.register(var41);
      this.config5 = var35;
      Config[] var37 = new Config[4];
      Config var56 = this.config3;
      var37[0] = var56;
      Config var58 = this.config;
      var37[1] = var58;
      Config var60 = this.config4;
      var37[2] = var60;
      Config var62 = this.config5;
      var37[3] = var62;
      this.register(var37);
   }

   public Toggle(String var1, String var2, COMBATMISCEnum var3, Integer var4) {
      this(var1, var2, var3);
      int var11 = var4;
      this.setValue83(var11);
   }

   public Config<Boolean> getConfig97() {
      return this.config4;
   }

   @Override
   public boolean isHidden() {
      return this.config4.getValue();
   }

   @Override
   public void setHidden(boolean var1) {
      Config var4 = this.config4;
      Boolean var5 = var1;
      var4.setValue(var5);
   }

   public void execute51() {
      if (this.isFlag84()) {
         this.execute53();
      } else {
         this.execute52();
      }
   }

   public void execute52() {
      Config var3 = this.config;
      Boolean var16 = true;
      var3.setValue(var16);
      this.execute54();
      if (MINECRAFTCLIENT.world != null) {
         HachimiclientManager var7 = Managers.hachimiclientManager;
         SoundEvent var17 = HachimiclientManager.SOUNDEVENT1;
         var7.setValue737(var17);
         if (this.config5.getValue()) {
            String var15 = "§2[+] §f" + this.getName();
            int var19 = this.hashCode();
            HachimiHelper2.method546(var15, var19);
         }
      }
   }

   public void execute53() {
      Config var3 = this.config;
      Boolean var16 = false;
      var3.setValue(var16);
      this.onDisable();
      if (MINECRAFTCLIENT.world != null) {
         HachimiclientManager var7 = Managers.hachimiclientManager;
         SoundEvent var17 = HachimiclientManager.SOUNDEVENT2;
         var7.setValue737(var17);
         if (this.config5.getValue()) {
            String var15 = "§4[-] §f" + this.getName();
            int var19 = this.hashCode();
            HachimiHelper2.method546(var15, var19);
         }
      }
   }

   protected void execute54() {
   }

   protected void onDisable() {
   }

   public void setValue83(int var1) {
      this.config3.setContainer(this);
      ((MacroConfig)this.config3).setValue(var1);
   }

   @Override
   public boolean isFlag84() {
      return this.config.getValue();
   }

   public void setValue85(boolean var1) {
      if (var1) {
         if (!this.isFlag84()) {
            this.execute52();
         }
      } else if (this.isFlag84()) {
         this.execute53();
      }
   }

   public ToJsonHelper getToJsonHelper98() {
      return this.config3.getValue();
   }

   public void setValue88(boolean var1) {
      Config var4 = this.config5;
      Boolean var5 = var1;
      var4.setValue(var5);
   }

   public boolean isFlag86() {
      return this.config5.getValue();
   }

   public Animation getAnimation99() {
      return this.animation;
   }
}
