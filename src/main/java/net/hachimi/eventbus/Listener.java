package net.hachimi.eventbus;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Invokable;
import net.hachimi.eventbus.event.Event;

public class Listener implements Comparable<Listener> {
   private static final Map<Method, MethodHandle> FACTORY_CACHE = new ConcurrentHashMap<>();
   private static final Lookup LOOKUP = MethodHandles.lookup();
   private final Method method;
   private final Object subscriber;
   private final boolean receiveCanceled;
   private final int priority;
   private Invokable<Object> invoker;

   public Listener(Method var1, Object var2, boolean var3, int var4) {
      this.method = var1;
      this.subscriber = var2;
      this.receiveCanceled = var3;
      this.priority = var4;

      try {
         MethodHandle factory = FACTORY_CACHE.get(var1);
         if (factory == null) {
            Lookup var5 = MethodHandles.privateLookupIn(var1.getDeclaringClass(), LOOKUP);
            MethodType var6 = MethodType.methodType(Invokable.class);
            CallSite var7 = LambdaMetafactory.metafactory(
               var5,
               "invoke",
               var6.appendParameterTypes(var1.getDeclaringClass()),
               MethodType.methodType(void.class, Object.class),
               var5.unreflect(var1),
               MethodType.methodType(void.class, var1.getParameterTypes()[0])
            );
            factory = var7.getTarget();
            FACTORY_CACHE.put(var1, factory);
         }
         this.invoker = (Invokable<Object>)factory.invoke(var2);
      } catch (Throwable var8) {
         Hachimi.error("Failed to build invoker for {}!", var1.getName());
         var8.printStackTrace();
      }
   }

   public void invokeSubscriber(Event var1) {
      if (var1 != null && this.invoker != null) {
         this.invoker.invoke(var1);
      }
   }

   public int compareTo(Listener var1) {
      return Integer.compare(var1.getPriority(), this.getPriority());
   }

   public Method getMethod() {
      return this.method;
   }

   public Object getSubscriber() {
      return this.subscriber;
   }

   public boolean isReceiveCanceled() {
      return this.receiveCanceled;
   }

   public int getPriority() {
      return this.priority;
   }
}
