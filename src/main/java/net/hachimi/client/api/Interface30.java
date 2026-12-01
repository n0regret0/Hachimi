package net.hachimi.client.api;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;

public interface Interface30 {
   MinecraftClient MINECRAFTCLIENT = MinecraftClient.getInstance();
   Random RANDOM = ThreadLocalRandom.current();
}
