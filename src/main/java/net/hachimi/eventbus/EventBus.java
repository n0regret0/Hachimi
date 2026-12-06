package net.hachimi.eventbus;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.Event;

public class EventBus implements EventHandler {
   public static final EventBus INSTANCE = new EventBus();
   private final Object lock = new Object();
   private final Set<Object> subscribers = ConcurrentHashMap.newKeySet();
   private final Map<Object, CopyOnWriteArrayList<Listener>> listeners = new ConcurrentHashMap<>();

   @Override
   public void subscribe(Object var1) {
      if (var1 != null && this.subscribers.add(var1)) {
         for (Method var5 : var1.getClass().getMethods()) {
            var5.trySetAccessible();
            if (var5.isAnnotationPresent(EventListener.class)) {
               EventListener var7 = var5.getAnnotation(EventListener.class);
               Class<?>[] var6;
               if (var5.getReturnType() == void.class && (var6 = var5.getParameterTypes()).length == 1) {
                  CopyOnWriteArrayList<Listener> list = this.listeners.computeIfAbsent(var6[0], var0 -> new CopyOnWriteArrayList<>());
                  synchronized (this.lock) {
                     list.add(new Listener(var5, var1, var7.receiveCanceled(), var7.priority()));
                     list.sort(null);
                  }
               }
            }
         }
      }
   }

   @Override
   public void unsubscribe(Object var1) {
      if (var1 != null && this.subscribers.remove(var1)) {
         synchronized (this.lock) {
            for (CopyOnWriteArrayList<Listener> list : this.listeners.values()) {
               list.removeIf(var1xx -> var1xx.getSubscriber() == var1);
            }
         }
      }
   }

   @Override
   public boolean dispatch(Event var1) {
      if (var1 == null) {
         return false;
      }

      CopyOnWriteArrayList<Listener> var2 = this.listeners.get(var1.getClass());
      if (var2 != null && !var2.isEmpty()) {
         for (Listener var4 : var2) {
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
