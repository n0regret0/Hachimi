package net.hachimi.client.api.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper40;

public class Rotation extends Toggle {
   private final int intVal;

   public Rotation(String var1, String var2, COMBATMISCEnum var3) {
      super(var1, var2, var3);
      this.intVal = 100;
   }

   public Rotation(String var1, String var2, COMBATMISCEnum var3, int var4) {
      super(var1, var2, var3);
      this.intVal = var4;
   }

   protected void method682(float var1, float var2) {
      Manager8 var3 = Managers.manager8;
      int var8 = this.method76();
      Helper40 var4 = new Helper40(var8, var1, var2);
      var3.setValue681(var4);
   }

   protected void method683(float var1, float var2) {
      Helper110.method755(var1, var2);
   }

   protected void method755(float var1, float var2) {
      Managers.manager8.method682(var1, var2);
   }

   protected boolean isFlag87() {
      Manager8 var1 = Managers.manager8;
      int var4 = this.method76();
      return var1.method686(var4);
   }

   protected void execute59() {
      Managers.manager8.setValue685(this);
   }

   public int method76() {
      return this.intVal;
   }
}
