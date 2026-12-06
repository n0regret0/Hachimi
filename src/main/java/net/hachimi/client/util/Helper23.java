package net.hachimi.client.util;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import net.hachimi.client.api.Interface4;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.api.Interface8;
import net.hachimi.client.impl.event.MinecraftClient2OnResolutionChangedEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.Identifier;

public class Helper23 implements Interface8 {
   public static final Helper23 HELPER23;
   private final Set<ToStringHelper<?>> set;

   public Helper23() {
      ReferenceOpenHashSet var2 = new ReferenceOpenHashSet();
      this.set = var2;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onMinecraftClient2OnResolutionChangedEvent(MinecraftClient2OnResolutionChangedEvent var1) {
      int var6 = var1.getWindow352().getFramebufferWidth();
      int var8 = var1.getWindow352().getFramebufferHeight();
      if (var6 > 0 && var8 > 0) {
         this.method289(var6, var8);
      }
   }

   @Override
   public Interface6 method283(Identifier var1) {
      return this.method284(var1, var0 -> {});
   }

   @Override
   public Interface6 method284(Identifier var1, Consumer<Interface6> var2) {
      SamplerHelper2 var3 = new SamplerHelper2(var1, var2);
      SamplerHelper2 var6 = var3;
      Set var8 = this.set;
      SamplerHelper2 var11 = var6;
      boolean var9 = var8.add(var11);
      return var6;
   }

   @Override
   public Interface4 method285(Identifier var1) {
      VertexFormat var4 = VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL;
      return this.method286(var1, var4);
   }

   @Override
   public Interface4 method286(Identifier var1, VertexFormat var2) {
      return this.method287(var1, var2, var0 -> {});
   }

   @Override
   public Interface4 method287(Identifier var1, VertexFormat var2, Consumer<Interface4> var3) {
      SamplerHelper var4 = new SamplerHelper(var1, var2, var3);
      SamplerHelper var8 = var4;
      Set var10 = this.set;
      SamplerHelper var13 = var8;
      boolean var11 = var10.add(var13);
      return var8;
   }

   public void setValue288(ResourceFactory var1) {
      Iterator var4 = this.set.iterator();

      while (var4.hasNext()) {
         ((ToStringHelper)var4.next()).setValue296(var1);
      }
   }

   public void method289(int var1, int var2) {
      this.method290(var1, var2);
   }

   private void method290(int var1, int var2) {
      if (!this.set.isEmpty()) {
         for (ToStringHelper var7 : this.set) {
            if (var7.isFlag299()) {
               var7.method292(var1, var2);
            }
         }
      }
   }

   static {
      Helper23 var0 = new Helper23();
      HELPER23 = var0;
   }
}
