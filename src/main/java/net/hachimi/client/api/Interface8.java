package net.hachimi.client.api;

import java.util.function.Consumer;
import net.hachimi.client.util.Helper23;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;

public interface Interface8 {
   static Interface8 getInterface8317() {
      return Helper23.HELPER23;
   }

   Interface6 method283(Identifier var1);

   Interface6 method284(Identifier var1, Consumer<Interface6> var2);

   Interface4 method285(Identifier var1);

   Interface4 method286(Identifier var1, VertexFormat var2);

   Interface4 method287(Identifier var1, VertexFormat var2, Consumer<Interface4> var3);
}
