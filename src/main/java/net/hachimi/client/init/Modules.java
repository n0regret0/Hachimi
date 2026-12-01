package net.hachimi.client.init;

import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.util.Helper73;
import net.hachimi.client.util.Helper75;
import net.hachimi.client.util.Helper77;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public class Modules extends Toggle {
   private static Modules modules;
   private static final int INTVAL = 2013;
   public static final SimpleParticleType SIMPLEPARTICLETYPE = FabricParticleTypes.simple();
   public static final SimpleParticleType SIMPLEPARTICLETYPE1 = FabricParticleTypes.simple();
   public static final SimpleParticleType SIMPLEPARTICLETYPE2 = FabricParticleTypes.simple();
   private static boolean flag;
   public final Config<Boolean> config6 = this.register(new BooleanConfig("MaceShockwave", "Renders shockwave ring on mace smash", true));
   public final Config<Float> config7 = this.register(new NumberConfig<>("MaceShockwaveSize", "Scale multiplier for shockwave ring", 0.1F, 1.0F, 3.0F));
   public final Config<Float> config8 = this.register(new NumberConfig<>("MaceShockwaveOpacity", "Initial opacity of the shockwave ring", 0.0F, 1.0F, 1.0F));
   public final Config<Boolean> config9 = this.register(new BooleanConfig("MaceSpark", "Spawns spark particles on mace smash", true));
   public final Config<Boolean> config10 = this.register(new BooleanConfig("MaceFlash", "Spawns flash burst particle on mace smash", true));
   public final Config<Boolean> config11 = this.register(new BooleanConfig("DoubleWave", "Spawns a second inner shockwave ring", true));
   public final Config<Integer> config12 = this.register(new NumberConfig<>("SparkCount", "Number of spark pairs to spawn", 0, 1, 8));
   public final Config<Float> config13 = this.register(new NumberConfig<>("SparkSpread", "Spread radius multiplier for sparks", 0.1F, 1.0F, 2.5F));

   public Modules() {
      super("MaceEffect", "Renders custom shockwave, spark, and flash effects on Mace slam", COMBATMISCEnum.RENDER);
      modules = this;
   }

   public static Modules getModules1665() {
      return modules;
   }

   public static void execute59() {
      if (!flag) {
         flag = true;
         Registry.register(Registries.PARTICLE_TYPE, Identifier.of("hachimiclient", "mace_smash"), SIMPLEPARTICLETYPE);
         Registry.register(Registries.PARTICLE_TYPE, Identifier.of("hachimiclient", "mace_flick"), SIMPLEPARTICLETYPE1);
         Registry.register(Registries.PARTICLE_TYPE, Identifier.of("hachimiclient", "mace_flash"), SIMPLEPARTICLETYPE2);
         ParticleFactoryRegistry var0 = ParticleFactoryRegistry.getInstance();
         var0.register(SIMPLEPARTICLETYPE, Helper77::new);
         var0.register(SIMPLEPARTICLETYPE1, Helper75::new);
         var0.register(SIMPLEPARTICLETYPE2, Helper73::new);
      }
   }

   public static void setValue362(Vec3d var0) {
      if (modules != null && modules.isFlag84() && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         modules.setValue1445(var0);
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !var1.isCanceled()) {
         if (var1.getPacket417() instanceof WorldEventS2CPacket var2 && var2.getEventId() == 2013) {
            setValue362(Vec3d.ofCenter(var2.getPos()).add(0.0, 0.5, 0.0));
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !var1.isCanceled()) {
         if (MINECRAFTCLIENT.player.getMainHandStack().isOf(Items.MACE)) {
            Packet var2 = var1.getPacket417();
            if (var2 instanceof PlayerInteractEntityC2SPacket
               && var2 instanceof EntityInterface var3
               && var3.getType() == INTERACTATTACKEnum.ATTACK
               && var3.getEntity() instanceof PlayerEntity var4
               && this.isFlag87()) {
               setValue362(var4.getPos());
            }
         }
      }
   }

   private boolean isFlag87() {
      return MINECRAFTCLIENT.player.fallDistance > 1.5F
         && !MINECRAFTCLIENT.player.isOnGround()
         && !MINECRAFTCLIENT.player.getAbilities().flying
         && !MINECRAFTCLIENT.player.isFallFlying()
         && !MINECRAFTCLIENT.player.isClimbing()
         && !MINECRAFTCLIENT.player.isTouchingWater()
         && !MINECRAFTCLIENT.player.isSubmergedInWater()
         && !MINECRAFTCLIENT.player.isInLava()
         && !MINECRAFTCLIENT.player.hasVehicle();
   }

   private void setValue1445(Vec3d var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (this.config6.getValue()) {
            MINECRAFTCLIENT.world
               .addParticle(SIMPLEPARTICLETYPE, var1.x, var1.y, var1.z, 0.8, this.config8.getValue().floatValue(), 1.5 * this.config7.getValue().floatValue());
            if (this.config11.getValue()) {
               MINECRAFTCLIENT.world
                  .addParticle(
                     SIMPLEPARTICLETYPE, var1.x, var1.y, var1.z, 0.4, this.config8.getValue().floatValue(), 0.35 * this.config7.getValue().floatValue()
                  );
            }
         }

         if (this.config9.getValue()) {
            this.setValue1666(var1);
         }

         if (this.config10.getValue()) {
            MINECRAFTCLIENT.world.addParticle(SIMPLEPARTICLETYPE2, var1.x, var1.y, var1.z, 0.0, 0.0, 0.0);
         }
      }
   }

   private void setValue1666(Vec3d var1) {
      int var2 = this.config12.getValue();
      double var3 = this.config13.getValue().floatValue();

      for (int var5 = 0; var5 < var2; var5++) {
         Vec3d var6 = new Vec3d(this.method1667(-0.6, 0.6) * var3, this.method1667(-1.2, 1.2) * var3, this.method1667(-0.6, 0.6) * var3);
         double var7 = var1.x + var6.x;
         double var9 = var1.y + var6.y + 0.9;
         double var11 = var1.z + var6.z;
         MINECRAFTCLIENT.world.addParticle(SIMPLEPARTICLETYPE1, var7, var9, var11, 0.5, 0.0, 0.0);
         MINECRAFTCLIENT.world.addParticle(SIMPLEPARTICLETYPE1, var7, var9, var11, 0.2, 0.0, 0.0);
      }
   }

   private double method1667(double var1, double var3) {
      return var1 + MINECRAFTCLIENT.world.random.nextDouble() * (var3 - var1);
   }
}
