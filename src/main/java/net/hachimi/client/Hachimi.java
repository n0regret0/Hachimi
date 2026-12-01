package net.hachimi.client;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.hachimi.client.api.Identifiable;
import net.hachimi.client.api.ShutdownHook;
import net.hachimi.client.api.config.ClientConfiguration;
import net.hachimi.client.init.Managers;
import net.hachimi.client.init.Modules;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Environment(EnvType.CLIENT)
public class Hachimi implements ClientModInitializer {
   private static final Logger LOGGER = LogManager.getLogger("Hachimi");
   public static ClientConfiguration CONFIG;
   public static ShutdownHook SHUTDOWN;
   public static Executor EXECUTOR;

   public static void init() {
      info("This build of Hachimi is on Git hash {} and was compiled on {}", "null", "11/27/2026 03:35");
      info("Starting preInit ...");
      EXECUTOR = Executors.newFixedThreadPool(1);
      info("Starting init ...");
      Modules.execute59();
      Managers.execute1794();
      info("Starting postInit ...");
      CONFIG = new ClientConfiguration();
      Managers.execute1795();
      SHUTDOWN = new ShutdownHook();
      Runtime.getRuntime().addShutdownHook(SHUTDOWN);
      CONFIG.execute53();
   }

   @Override
   public void onInitializeClient() {
      init();
   }

   public static boolean isMouseTweaksPresent() {
      return FabricLoader.getInstance().getModContainer("mousetweaks").isPresent();
   }

   public static boolean isImmediatelyFastPresent() {
      return FabricLoader.getInstance().getModContainer("immediatelyfast").isPresent();
   }

   public static boolean isIasPresent() {
      return FabricLoader.getInstance().getModContainer("ias").isPresent();
   }

   public static void info(String var0) {
      LOGGER.info(var0);
   }

   public static void info(String var0, Object... var1) {
      LOGGER.info(var0, var1);
   }

   public static void info(Identifiable var0, String var1) {
      LOGGER.info(String.format("[%s] %s", var0.getId(), var1));
   }

   public static void info(Identifiable var0, String var1, Object... var2) {
      LOGGER.info(String.format("[%s] %s", var0.getId(), var1), var2);
   }

   public static void error(String var0) {
      LOGGER.error(var0);
   }

   public static void error(String var0, Object... var1) {
      LOGGER.error(var0, var1);
   }

   public static void error(Identifiable var0, String var1) {
      LOGGER.error(String.format("[%s] %s", var0.getId(), var1));
   }

   public static void error(Identifiable var0, String var1, Object... var2) {
      LOGGER.error(String.format("[%s] %s", var0.getId(), var1), var2);
   }
}
