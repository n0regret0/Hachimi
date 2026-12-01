package net.hachimi.eventbus.event;

public class StageEvent extends Event {
   private StageEvent.EventStage stage;

   public StageEvent.EventStage getStage() {
      return this.stage;
   }

   public void setStage(StageEvent.EventStage var1) {
      this.stage = var1;
   }

   public enum EventStage {
      PRE,
      POST;
   }
}
