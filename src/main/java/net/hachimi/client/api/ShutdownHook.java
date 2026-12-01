package net.hachimi.client.api;

import net.hachimi.client.Hachimi;

public class ShutdownHook extends Thread {
   public ShutdownHook() {
      this.setName("Hachimi-ShutdownHook");
   }

   @Override
   public void run() {
      Hachimi.info("Saving configurations and shutting down!");
      Hachimi.CONFIG.execute51();
      Hachimi.CONFIG.execute59();
      Hachimi.CONFIG.execute61();
   }
}
