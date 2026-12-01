package net.hachimi.client.util;

import java.util.Comparator;
import java.util.function.Function;
import java.util.stream.Stream;
import net.hachimi.client.api.model.Data33;

public class Helper85 {
   public static <T, U extends Comparable<? super U>> Stream<T> method1844(Stream<T> var0, Function<? super T, ? extends U> var1) {
      Stream<Data33<T, U>> var4 = var0.map(var1x -> {
         Comparable var6 = (Comparable)var1.apply(var1x);
         Comparable var5 = var6;
         return new Data33<>(var1x, (U)var5);
      });
      Comparator<Data33<T, U>> var9 = Comparator.comparing(Data33::comparable);
      return var4.sorted(var9).map(Data33::object);
   }
}
