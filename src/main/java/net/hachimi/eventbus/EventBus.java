package net.hachimi.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.Event;

public class EventBus implements EventHandler {
   public static final EventBus INSTANCE = new EventBus();
   private final Set<Object> subscribers = Collections.synchronizedSet(new HashSet<>());
   private final Map<Object, PriorityQueue<Listener>> listeners = new ConcurrentHashMap<>();

   @Override
   public void subscribe(Object var1) {
      if (!this.subscribers.contains(var1)) {
         this.subscribers.add(var1);

         for (Method var5 : var1.getClass().getMethods()) {
            var5.trySetAccessible();
            if (var5.isAnnotationPresent(EventListener.class)) {
               EventListener var7 = var5.getAnnotation(EventListener.class);
               Class[] var6;
               if (var5.getReturnType() == void.class && (var6 = var5.getParameterTypes()).length == 1) {
                  this.listeners.computeIfAbsent(var6[0], var0 -> new PriorityQueue<>()).add(new Listener(var5, var1, var7.receiveCanceled(), var7.priority()));
               }
            }
         }
      }
   }

   @Override
   public void unsubscribe(Object var1) {
      if (this.subscribers.remove(var1)) {
         this.listeners.values().forEach(var1x -> var1x.removeIf(var1xx -> var1xx.getSubscriber() == var1));
         this.listeners.entrySet().removeIf(var0 -> var0.getValue().isEmpty());
      }
   }

   @Override
   public boolean dispatch(Event var1) {
      if (var1 == null) {
         return false;
      }

      PriorityQueue<Listener> var2 = this.listeners.get(var1.getClass());
      if (var2 != null && !var2.isEmpty()) {
         for (Listener var4 : new ArrayList<>(var2)) {
            if (!var1.isCanceled() || var4.isReceiveCanceled()) {
               var4.invokeSubscriber(var1);
            }
         }

         return var1.isCanceled();
      } else {
         return false;
      }
   }
}
