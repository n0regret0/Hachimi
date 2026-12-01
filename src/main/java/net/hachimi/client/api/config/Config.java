package net.hachimi.client.api.config;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.hachimi.client.api.Identifiable;
import net.hachimi.client.api.ToJsonInterface;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.util.RegisterHelper;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class Config<T> implements Identifiable, ToJsonInterface<T> {
   private final String name;
   private final String desc;
   protected T value;
   private final T defaultValue;
   private RegisterHelper container;
   private Supplier<Boolean> visible;
   protected final Animation configAnimation;

   public Config(String var1, String var2, T var3) {
      LINEARSINEINEnum var8 = LINEARSINEINEnum.LINEAR;
      Animation var5 = new Animation(false, 200.0F, var8);
      this.configAnimation = var5;
      if (var3 == null) {
         NullPointerException var15 = new NullPointerException("Null values not supported");
         throw var15;
      }

      this.name = var1;
      this.desc = var2;
      this.value = (T)var3;
      this.defaultValue = (T)var3;
   }

   public Config(String var1, String var2, T var3, Supplier<Boolean> var4) {
      this(var1, var2, (T)var3);
      this.visible = var4;
   }

   @Internal
   public Config(String var1, String var2) {
      LINEARSINEINEnum var7 = LINEARSINEINEnum.LINEAR;
      Animation var4 = new Animation(false, 200.0F, var7);
      this.configAnimation = var4;
      this.name = var1;
      this.desc = var2;
      Object var14 = null;
      this.defaultValue = (T)var14;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var4 = var1;
      JsonObject var5 = var4;
      String var13 = this.getName();
      var5.addProperty("name", var13);
      JsonObject var6 = var4;
      String var16 = this.getId();
      var6.addProperty("id", var16);
      return var4;
   }

   @Override
   public T fromJson(JsonObject var1) {
      return (T)(var1.has("value") ? var1.get("value").getAsByte() : null);
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return this.name.equalsIgnoreCase("TWO_B_TWO_T") ? "2b2t" : this.name;
   }

   @Override
   public String getId() {
      Object[] var9 = new Object[2];
      String var13 = this.container.getName().toLowerCase();
      var9[0] = var13;
      String var16 = this.name.toLowerCase();
      var9[1] = var16;
      return String.format("%s-%s-config", var9);
   }

   public String getDescription() {
      return this.desc;
   }

   public T getValue() {
      return this.value;
   }

   public void setValue(T var1) {
      if (var1 == null) {
         NullPointerException var15 = new NullPointerException("Null values not supported!");
         throw var15;
      }

      BlockListConfigAddEvent var7 = new BlockListConfigAddEvent(this);
      BlockListConfigAddEvent var6 = var7;
      BlockListConfigAddEvent var8 = var6;
      StageEvent.EventStage var16 = StageEvent.EventStage.PRE;
      var8.setStage(var16);
      EventBus var9 = EventBus.INSTANCE;
      BlockListConfigAddEvent var17 = var6;
      boolean var10 = var9.dispatch(var17);
      this.value = (T)var1;
      BlockListConfigAddEvent var12 = var6;
      StageEvent.EventStage var19 = StageEvent.EventStage.POST;
      var12.setStage(var19);
      EventBus var13 = EventBus.INSTANCE;
      BlockListConfigAddEvent var20 = var6;
      boolean var14 = var13.dispatch(var20);
   }

   public RegisterHelper getContainer() {
      return this.container;
   }

   public void setContainer(RegisterHelper var1) {
      this.container = var1;
   }

   public Animation getAnimation() {
      return this.configAnimation;
   }

   public void setVisible(boolean var1) {
      this.visible = () -> var1;
   }

   public void setVisible(Supplier<Boolean> var1) {
      this.visible = var1;
   }

   public boolean isVisible() {
      return this.visible != null ? this.visible.get() : true;
   }

   public void resetValue() {
      Object var3 = this.defaultValue;
      this.setValue((T)var3);
   }
}
