package net.hachimi.client.impl.module;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BothNameEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.model.Data29;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientWorldPlaySoundEvent;
import net.hachimi.client.impl.event.EntityRendererRenderLabelIfPresentEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.UsernameManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.ItemRendererAccessor;
import net.hachimi.client.mixin.TextRendererAccessor;
import net.hachimi.client.util.CloseHelper;
import net.hachimi.client.util.HachimiclientHelper2;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper89;
import net.hachimi.client.util.Helper9;
import net.hachimi.client.util.TextSeeThroughHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumers;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.item.BuiltinModelItemRenderer;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

public class Nametags extends Toggle {
   private static Nametags nametagsModule;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;
   Config<Boolean> config18;
   Config<BothNameEnum> config19;
   Config<Float> config20;
   Config<Float> z;
   Config<Boolean> y;
   Config<Float> x;
   Config<Float> w;
   Config<Float> v;
   Config<Boolean> u;
   Config<Float> t;
   Config<Float> s;
   Config<Boolean> r;
   Config<Boolean> q;
   private static final Set<String> p;
   private static final Identifier o = Identifier.of("hachimiclient", "textures/white.png");
   private final Map<Data29, Long> n;

   private boolean method566(PlayerEntity var1) {
      boolean var10;
      if (this.r.getValue()) {
         Set var8 = p;
         String var13 = var1.getName().getString().toLowerCase();
         if (var8.contains(var13)) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public Nametags() {
      super("Nametags", "Renders info on player nametags", COMBATMISCEnum.RENDER);
      Boolean var263 = true;
      BooleanConfig var98 = new BooleanConfig("Armor", "Displays the player's armor", var263);
      Config var42 = this.register(var98);
      this.config1 = var42;
      Boolean var267 = true;
      BooleanConfig var99 = new BooleanConfig("Items", "Displays the player's held items", var267);
      Config var44 = this.register(var99);
      this.config2 = var44;
      Boolean var271 = true;
      BooleanConfig var100 = new BooleanConfig("Enchantments", "Displays a list of the item's enchantments", var271);
      Config var46 = this.register(var100);
      this.config6 = var46;
      Boolean var275 = true;
      BooleanConfig var101 = new BooleanConfig("Durability", "Displays item durability", var275);
      Config var48 = this.register(var101);
      this.config7 = var48;
      Boolean var279 = false;
      BooleanConfig var102 = new BooleanConfig("ItemName", "Displays the player's current held item name", var279);
      Config var50 = this.register(var102);
      this.config8 = var50;
      Boolean var283 = false;
      BooleanConfig var103 = new BooleanConfig("EntityId", "Displays the player's entity id", var283);
      Config var52 = this.register(var103);
      this.config9 = var52;
      Boolean var287 = false;
      BooleanConfig var104 = new BooleanConfig("Gamemode", "Displays the player's gamemode", var287);
      Config var54 = this.register(var104);
      this.config10 = var54;
      Boolean var291 = true;
      BooleanConfig var105 = new BooleanConfig("Ping", "Displays the player's server connection ping", var291);
      Config var56 = this.register(var105);
      this.config11 = var56;
      Boolean var295 = true;
      BooleanConfig var106 = new BooleanConfig("Health", "Displays the player's current health", var295);
      Config var58 = this.register(var106);
      this.config12 = var58;
      Boolean var299 = false;
      BooleanConfig var107 = new BooleanConfig("Totems", "Displays the player's popped totem count", var299);
      Config var60 = this.register(var107);
      this.config13 = var60;
      Boolean var303 = true;
      BooleanConfig var108 = new BooleanConfig("Invisibles", "Renders nametags on invisible players", var303);
      Config var62 = this.register(var108);
      this.config14 = var62;
      Boolean var307 = true;
      BooleanConfig var109 = new BooleanConfig("Background", "Renders a background behind the nametag", var307);
      Config var64 = this.register(var109);
      this.config15 = var64;
      Boolean var311 = false;
      BooleanConfig var110 = new BooleanConfig("Border", "Renders a border around the nametag", var311);
      Config var66 = this.register(var110);
      this.config16 = var66;
      Boolean var315 = false;
      BooleanConfig var111 = new BooleanConfig("Pearls", "Renders nametags on thrown ender pearls", var315);
      Config var68 = this.register(var111);
      this.config17 = var68;
      Boolean var319 = false;
      BooleanConfig var112 = new BooleanConfig("DroppedItems", "Renders nametags on dropped items", var319);
      Config var70 = this.register(var112);
      this.config18 = var70;
      BothNameEnum var322 = BothNameEnum.Both;
      BothNameEnum[] var382 = BothNameEnum.values();
      EnumConfig var113 = new EnumConfig<>("ItemsTag", "Dropped items tag", var322, var382, () -> this.config18.getValue());
      Config var72 = this.register(var113);
      this.config19 = var72;
      Float var326 = 0.0F;
      Float var385 = 100.0F;
      Float var410 = 500.0F;
      NumberConfig var114 = new NumberConfig<>("ItemsRange", "Render nametags on items in range", var326, var385, var410, () -> this.config18.getValue());
      Config var74 = this.register(var114);
      this.config20 = var74;
      Float var330 = 0.0F;
      Float var388 = 90.0F;
      Float var412 = 500.0F;
      NumberConfig var115 = new NumberConfig<>("FadeStart", "Fade start range", var330, var388, var412);
      Config var76 = this.register(var115);
      this.z = var76;
      Boolean var334 = false;
      BooleanConfig var116 = new BooleanConfig("Sounds", "Renders nametags on sounds", var334);
      Config var78 = this.register(var116);
      this.y = var78;
      Float var338 = 0.0F;
      Float var392 = 1.0F;
      Float var414 = 3.0F;
      NumberConfig var117 = new NumberConfig<>("Scale", "Scale of text", var338, var392, var414);
      Config var80 = this.register(var117);
      this.x = var80;
      Float var342 = -3.0F;
      Float var395 = 0.0F;
      Float var416 = 3.0F;
      NumberConfig var118 = new NumberConfig<>("Height", "Nametag offset", var342, var395, var416);
      Config var82 = this.register(var118);
      this.w = var82;
      Float var346 = 0.0F;
      Float var398 = 1.0F;
      Float var418 = 3.0F;
      NumberConfig var119 = new NumberConfig<>("WorldTextScale", "Scale of text", var346, var398, var418);
      Config var84 = this.register(var119);
      this.v = var84;
      Boolean var350 = true;
      BooleanConfig var120 = new BooleanConfig("Factor", "Scale by distance factor", var350);
      Config var86 = this.register(var120);
      this.u = var86;
      Float var354 = 0.0F;
      Float var402 = 1.0F;
      Float var420 = 5.0F;
      NumberConfig var121 = new NumberConfig<>("Scaling", "Distance scaling factor", var354, var402, var420, () -> this.u.getValue());
      Config var88 = this.register(var121);
      this.t = var88;
      Float var358 = 0.0F;
      Float var405 = 10.0F;
      Float var422 = 100.0F;
      NumberConfig var122 = new NumberConfig<>("Distance", "Start scaling at distance", var358, var405, var422, () -> this.u.getValue());
      Config var90 = this.register(var122);
      this.s = var90;
      Boolean var362 = true;
      BooleanConfig var123 = new BooleanConfig("OnlineUsers", "Show Hachimi icon on known users", var362);
      Config var92 = this.register(var123);
      this.r = var92;
      Boolean var366 = false;
      BooleanConfig var124 = new BooleanConfig("Tamed", "Show owner nametag on tamed entities", var366);
      Config var94 = this.register(var124);
      this.q = var94;
      HashMap var95 = new HashMap();
      this.n = var95;
      nametagsModule = this;
   }

   public static Nametags getNametagsModule1670() {
      return nametagsModule;
   }

   @Override
   public void onDisable() {
      this.n.clear();
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.gameRenderer != null) {
         if (MINECRAFTCLIENT.getCameraEntity() != null) {
            Helper10.execute142();
            Entity var56 = MINECRAFTCLIENT.getCameraEntity();
            float var350 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
            Vec3d var16 = Helper9.method127(var56, var350);
            Camera var17 = MINECRAFTCLIENT.gameRenderer.getCamera();
            Vec3d var18 = var17.getPos();

            for (Entity var548 : MINECRAFTCLIENT.world.getEntities()) {
               if (Helper12.method180(var548.getBoundingBox())) {
                  if (var548 instanceof PlayerEntity var549) {
                     PlayerEntity var262 = var549;
                     ClientPlayerEntity var394 = MINECRAFTCLIENT.player;
                     if (var262 == var394) {
                        if (!Freecam.getFreecamModule1504().isFlag84()) {
                           continue;
                        }

                        PlayerEntity var265 = var549;
                        boolean var266 = var265.isAlive();
                        if (!var266) {
                           continue;
                        }
                     } else {
                        PlayerEntity var588 = var549;
                        boolean var589 = var588.isAlive();
                        if (!var589) {
                           continue;
                        }
                     }

                     float var348;
                     String var556;
                     boolean var562;
                     double var568;
                     double var574;
                     double var579;
                     label115: {
                        label114: {
                           if (!this.config14.getValue()) {
                              if (var549.isInvisible()) {
                                 continue;
                              }

                              Nametags var274 = this;
                              PlayerEntity var395 = var549;
                              String var275 = var274.method1337(var395);
                              var556 = var275;
                              Nametags var276 = this;
                              PlayerEntity var396 = var549;
                              boolean var277 = var276.method566(var396);
                              var562 = var277;
                              PlayerEntity var278 = var549;
                              MinecraftClient var397 = MINECRAFTCLIENT;
                              RenderTickCounter var398 = var397.getRenderTickCounter();
                              boolean var470 = true;
                              float var399 = var398.getTickDelta(var470);
                              Vec3d var279 = Helper9.method127(var278, var399);
                              Vec3d var565 = var279;
                              PlayerEntity var280 = var549;
                              double var281 = var280.getX();
                              Vec3d var471 = var565;
                              double var472 = var471.getX();
                              double var283 = var281 - var472;
                              var568 = var283;
                              PlayerEntity var285 = var549;
                              double var286 = var285.getY();
                              Vec3d var474 = var565;
                              double var475 = var474.getY();
                              double var288 = var286 - var475;
                              var574 = var288;
                              PlayerEntity var290 = var549;
                              double var291 = var290.getZ();
                              Vec3d var477 = var565;
                              double var478 = var477.getZ();
                              double var293 = var291 - var478;
                              var579 = var293;
                              Font var295 = Font.getFontModule796();
                              boolean var296 = var295.isFlag84();
                              if (var296) {
                                 break label114;
                              }
                           } else {
                              Nametags var590 = this;
                              PlayerEntity var607 = var549;
                              String var591 = var590.method1337(var607);
                              var556 = var591;
                              Nametags var592 = this;
                              PlayerEntity var608 = var549;
                              boolean var593 = var592.method566(var608);
                              var562 = var593;
                              PlayerEntity var594 = var549;
                              MinecraftClient var609 = MINECRAFTCLIENT;
                              RenderTickCounter var610 = var609.getRenderTickCounter();
                              boolean var612 = true;
                              float var611 = var610.getTickDelta(var612);
                              Vec3d var595 = Helper9.method127(var594, var611);
                              Vec3d var619 = var595;
                              PlayerEntity var596 = var549;
                              double var597 = var596.getX();
                              Vec3d var613 = var619;
                              double var614 = var613.getX();
                              double var598 = var597 - var614;
                              var568 = var598;
                              PlayerEntity var599 = var549;
                              double var600 = var599.getY();
                              Vec3d var615 = var619;
                              double var616 = var615.getY();
                              double var601 = var600 - var616;
                              var574 = var601;
                              PlayerEntity var602 = var549;
                              double var603 = var602.getZ();
                              Vec3d var617 = var619;
                              double var618 = var617.getZ();
                              double var604 = var603 - var618;
                              var579 = var604;
                              Font var605 = Font.getFontModule796();
                              boolean var606 = var605.isFlag84();
                              if (var606) {
                                 break label114;
                              }
                           }

                           TextRenderer var346 = MINECRAFTCLIENT.textRenderer;
                           String var412 = var556;
                           var348 = var346.getWidth(var412);
                           break label115;
                        }

                        CloseHelper var297 = HachimiclientHelper2.closeHelper1;
                        String var400 = var556;
                        var348 = var297.method450(var400);
                     }

                     float var298 = var348;
                     byte var402;
                     if (var562) {
                        var402 = 10;
                     } else {
                        var402 = 0;
                     }

                     float var403 = var402;
                     float var42 = (int)(var298 + var403) / 2.0F;
                     double var305 = var18.getX();
                     double var481 = var16.getX();
                     double var307 = var305 - var481;
                     double var483 = var568;
                     double var43 = var307 - var483;
                     double var312 = var18.getY();
                     double var486 = var16.getY();
                     double var314 = var312 - var486;
                     double var488 = var574;
                     double var45 = var314 - var488;
                     double var319 = var18.getZ();
                     double var491 = var16.getZ();
                     double var321 = var319 - var491;
                     double var493 = var579;
                     double var47 = var321 - var493;
                     double var325 = var43;
                     double var495 = var43;
                     double var327 = var325 * var495;
                     double var497 = var45;
                     double var6 = var45;
                     double var499 = var497 * var6;
                     double var329 = var327 + var499;
                     double var501 = var47;
                     double var526 = var47;
                     double var503 = var501 * var526;
                     double var49 = Math.sqrt(var329 + var503);
                     if (!(var49 > 4096.0)) {
                        float var409 = this.t.getValue();
                        float var509 = (float)var49;
                        float var410 = var409 * var509;
                        float var51 = 0.0018F + var410;
                        if (var49 <= 8.0) {
                           var51 = 0.0245F;
                        }

                        String var411 = var556;
                        float var512 = var42;
                        PlayerEntity var525 = var549;
                        double var528 = var568;
                        double var9 = var574;
                        double var545 = var579;
                        Camera var13 = var17;
                        float var14 = var51;
                        boolean var15 = var562;
                        this.method1673(var411, var512, var525, var528, var9, var545, var13, var14, var15);
                     }
                  } else {
                     label144: {
                        label155: {
                           label142: {
                              label156: {
                                 label140: {
                                    if (var548 instanceof AbstractHorseEntity var550) {
                                       if (var550.getOwnerUuid() == null) {
                                          Entity var582 = var548;
                                          boolean var583 = var582 instanceof TameableEntity;
                                          if (!var583) {
                                             break label156;
                                          }
                                          break label140;
                                       }

                                       if (this.q.getValue()) {
                                          UsernameManager var234 = Managers.usernameManager;
                                          UUID var387 = var550.getOwnerUuid();
                                          String var555 = var234.method606(var387);
                                          if (var555 != null) {
                                             Entity var237 = var548;
                                             float var390 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                                             Vec3d var561 = Helper9.method127(var237, var390);
                                             double var240 = var548.getX();
                                             double var456 = var561.getX();
                                             double var563 = var240 - var456;
                                             double var245 = var548.getY();
                                             double var460 = var548.getHeight();
                                             double var249 = var245 + var460 + 0.4300000071525574;
                                             double var465 = var561.getY();
                                             double var570 = var249 - var465;
                                             double var254 = var548.getZ();
                                             double var468 = var561.getZ();
                                             double var576 = var254 - var468;
                                             String var259 = "Owner: " + var555;
                                             double var391 = var563;
                                             double var523 = var570;
                                             double var538 = var576;
                                             Helper12.method178(var259, var391, var523, var538, -1);
                                          }
                                          continue;
                                       }
                                    }

                                    Entity var127 = var548;
                                    boolean var128 = var127 instanceof TameableEntity;
                                    if (!var128) {
                                       break label156;
                                    }
                                 }

                                 TameableEntity var552 = (TameableEntity)var548;
                                 if (var552.getOwnerUuid() != null && this.q.getValue()) {
                                    UsernameManager var138 = Managers.usernameManager;
                                    UUID var365 = var552.getOwnerUuid();
                                    String var26 = var138.method606(var365);
                                    if (var26 != null) {
                                       Entity var141 = var548;
                                       float var368 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                                       Vec3d var27 = Helper9.method127(var141, var368);
                                       double var144 = var548.getX();
                                       double var419 = var27.getX();
                                       double var28 = var144 - var419;
                                       double var149 = var548.getY();
                                       double var423 = var548.getHeight();
                                       double var153 = var149 + var423 + 0.4300000071525574;
                                       double var428 = var27.getY();
                                       double var32 = var153 - var428;
                                       double var158 = var548.getZ();
                                       double var431 = var27.getZ();
                                       double var36 = var158 - var431;
                                       String var163 = "Owner: " + var26;
                                       double var369 = var28;
                                       double var517 = var32;
                                       double var532 = var36;
                                       Helper12.method178(var163, var369, var517, var532, -1);
                                    }
                                    continue;
                                 }

                                 Entity var164 = var548;
                                 boolean var165 = var164 instanceof ItemEntity;
                                 if (!var165) {
                                    break label155;
                                 }
                                 break label142;
                              }

                              Entity var584 = var548;
                              boolean var585 = var584 instanceof ItemEntity;
                              if (!var585) {
                                 break label155;
                              }
                           }

                           ItemEntity var24 = (ItemEntity)var548;
                           if (this.config18.getValue()) {
                              ItemEntity var173 = var24;
                              float var373 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                              Vec3d var553 = Helper9.method127(var173, var373);
                              double var176 = var24.getX();
                              double var435 = var553.getX();
                              double var557 = var176 - var435;
                              double var181 = var24.getY();
                              double var438 = var553.getY();
                              double var30 = var181 - var438;
                              double var186 = var24.getZ();
                              double var441 = var553.getZ();
                              double var34 = var186 - var441;
                              ItemStack var38 = var24.getStack();
                              String var194 = var38.getName().getString();
                              String var376;
                              if (var38.getCount() > 1) {
                                 var376 = " x" + var38.getCount();
                              } else {
                                 var376 = "";
                              }

                              String var196 = var194 + var376;
                              double var377 = var557;
                              double var519 = var30;
                              double var534 = var34;
                              Helper12.method178(var196, var377, var519, var534, -1);
                              continue;
                           }

                           Entity var197 = var548;
                           boolean var198 = var197 instanceof EnderPearlEntity;
                           if (!var198) {
                              continue;
                           }
                           break label144;
                        }

                        Entity var586 = var548;
                        boolean var587 = var586 instanceof EnderPearlEntity;
                        if (!var587) {
                           continue;
                        }
                     }

                     EnderPearlEntity var25 = (EnderPearlEntity)var548;
                     if (this.config17.getValue() && var25.getOwner() != null) {
                        EnderPearlEntity var208 = var25;
                        float var383 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
                        Vec3d var554 = Helper9.method127(var208, var383);
                        double var211 = var25.getX();
                        double var446 = var554.getX();
                        double var559 = var211 - var446;
                        double var216 = var25.getY();
                        double var449 = var554.getY();
                        double var566 = var216 - var449;
                        double var221 = var25.getZ();
                        double var452 = var554.getZ();
                        double var572 = var221 - var452;
                        if (var25.getOwner() instanceof PlayerEntity var581) {
                           String var233 = var581.getName().getString();
                           double var384 = var559;
                           double var521 = var566;
                           double var536 = var572;
                           PlayerEntity var12 = var581;
                           int var543 = this.method1685(var12);
                           Helper12.method178(var233, var384, var521, var536, var543);
                        }
                     }
                  }
               }
            }

            if (!this.y.getValue()) {
               Helper10.execute143();
            } else {
               boolean var77 = this.n.entrySet().removeIf(var0 -> {
                  long var1x = System.currentTimeMillis();
                  long var10 = var0.getValue();
                  boolean var7;
                  if (var1x - var10 > 1000L) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  return var7;
               });

               for (Entry var20 : this.n.entrySet()) {
                  SoundEvent var21 = ((Data29)var20.getKey()).soundEvent();
                  Vec3d var22 = ((Data29)var20.getKey()).vec3d();
                  Stream<String> var104 = Arrays.stream(var21.getId().getPath().replace((char)95, (char)32).replace((char)46, (char)32).split(" ")).filter(var0 -> {
                     boolean var3;
                     if (!var0.isEmpty()) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }).map(var0 -> {
                     String var5 = var0.substring(0, 1).toUpperCase();
                     String var8 = var0.substring(1);
                     return var5 + var8;
                  });
                  Collector<CharSequence, ?, String> var360 = Collectors.joining(" ");
                  String var107 = var104.collect(var360);
                  double var362 = var22.x;
                  double var515 = var22.y;
                  double var530 = var22.z;
                  Helper12.method178(var107, var362, var515, var530, -1);
               }

               Helper10.execute143();
            }
         }
      }
   }

   @EventListener
   public void onEntityRendererRenderLabelIfPresentEvent(EntityRendererRenderLabelIfPresentEvent var1) {
      if (var1.getEntity350() instanceof PlayerEntity) {
         Entity var7 = var1.getEntity350();
         ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
         if (var7 != var9) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onClientWorldPlaySoundEvent(ClientWorldPlaySoundEvent var1) {
      Map var6 = this.n;
      Vec3d var11 = var1.getVec3d349();
      SoundEvent var12 = var1.getSoundEvent435();
      Data29 var3 = new Data29(var11, var12);
      Long var10 = System.currentTimeMillis();
      Object var7 = var6.put(var3, var10);
   }

   private void method1673(String var1, float var2, PlayerEntity var3, double var4, double var6, double var8, Camera var10, float var11, boolean var12) {
      GL11.glDepthFunc(519);
      Vec3d var28 = var10.getPos();
      MatrixStack var38 = new MatrixStack();
      MatrixStack var29 = var38;
      MatrixStack var39 = var29;
      RotationAxis var100 = RotationAxis.POSITIVE_X;
      float var129 = var10.getPitch();
      Quaternionf var101 = var100.rotationDegrees(var129);
      var39.multiply(var101);
      MatrixStack var40 = var29;
      RotationAxis var102 = RotationAxis.POSITIVE_Y;
      float var132 = var10.getYaw() + 180.0F;
      Quaternionf var103 = var102.rotationDegrees(var132);
      var40.multiply(var103);
      MatrixStack var41 = var29;
      double var143 = var28.getX();
      double var106 = var4 - var143;
      double var172 = var3.getHeight();
      double var147 = var6 + var172;
      float var199;
      if (var3.isSneaking()) {
         var199 = 0.4F;
      } else {
         var199 = 0.43F;
      }

      double var176 = var199;
      double var149 = var147 + var176;
      double var179 = var28.getY();
      double var151 = var149 - var179;
      double var205 = var28.getZ();
      double var183 = var8 - var205;
      var41.translate(var106, var151, var183);
      MatrixStack var42 = var29;
      RotationAxis var108 = RotationAxis.POSITIVE_Y;
      float var134 = var10.getYaw();
      Quaternionf var109 = var108.rotationDegrees(var134);
      var42.multiply(var109);
      MatrixStack var43 = var29;
      RotationAxis var110 = RotationAxis.POSITIVE_X;
      float var136 = var10.getPitch();
      Quaternionf var111 = var110.rotationDegrees(var136);
      var43.multiply(var111);
      var29.scale(var11, var11, 1.0F);
      float var46;
      if (var12) {
         var46 = 5.0F;
      } else {
         var46 = 2.5F;
      }

      float var30 = var46;
      if (this.config15.getValue()) {
         double var97;
         if (var12) {
            var97 = var2 - 3.0F;
         } else {
            var97 = var2 - 1.0F;
         }

         double var31 = var97;
         MatrixStack var55 = var29;
         double var114 = var31;
         float var186 = var2 * 2.0F;
         float var200 = var30;
         double var188 = var186 + var200;
         Object var209 = Objects.requireNonNull(MINECRAFTCLIENT.textRenderer);
         double var212 = 9.0F + 1.0F;
         Helper12.method184(var55, var114, -1.0, var188, var212, 0.0, 1426064384);
      }

      if (this.config16.getValue()) {
         double var93;
         if (var12) {
            var93 = var2 - 3.0F;
         } else {
            var93 = var2 - 1.0F;
         }

         double var238 = var93;
         MatrixStack var64 = var29;
         double var117 = var238;
         double var156 = -1.0;
         float var191 = var2 * 2.0F;
         float var202 = var30;
         double var193 = var191 + var202;
         Object var216 = Objects.requireNonNull(MINECRAFTCLIENT.textRenderer);
         double var219 = 9.0F + 1.0F;
         ClientPlayerEntity var232 = MINECRAFTCLIENT.player;
         int var231;
         if (var3 != var232) {
            MsgManager var225 = Managers.msgManager;
            String var235 = var3.getDisplayName().getString();
            if (var225.method56(var235)) {
               var231 = Socials.getSocialsModule843().method76();
            } else {
               Settings var229 = Settings.getSettingsModule836();
               Integer var230 = var229.getInteger841();
               var231 = var230;
            }
         } else {
            Settings var244 = Settings.getSettingsModule836();
            Integer var245 = var244.getInteger841();
            var231 = var245;
         }

         Helper12.method183(var64, var117, var156, var193, var219, var231);
      }

      int var240 = this.method1685(var3);
      MatrixStack var120 = var29;
      this.method1674(var120, var3);
      if (var12) {
         MatrixStack var72 = var29;
         Identifier var121 = o;
         float var159 = var2 + 8.0F;
         float var196 = -0.5F + 8.0F;
         Helper12.method189(var72, var121, var2, var159, -0.5F, var196, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
      }

      Nametags var73 = this;
      MatrixStack var122 = var29;
      String var140 = var1;
      float var162;
      if (var12) {
         var162 = var2 + 10.0F;
      } else {
         var162 = var2;
      }

      int var197 = var240;
      var73.method455(var122, var140, var162, 0.0F, var197);
      String var241 = PotionTracker.method1339(var3);
      if (!var241.isEmpty()) {
         float var99;
         if (Font.getFontModule796().isFlag84()) {
            CloseHelper var90 = HachimiclientHelper2.closeHelper1;
            String var126 = var241;
            var99 = var90.method450(var126);
         } else {
            TextRenderer var81 = MINECRAFTCLIENT.textRenderer;
            String var123 = var241;
            var99 = var81.getWidth(var123);
         }

         float var242 = var99;
         Object var85 = Objects.requireNonNull(MINECRAFTCLIENT.textRenderer);
         int var243 = 9 + 2;
         MatrixStack var125 = var29;
         String var141 = var241;
         float var164 = var242 / 2.0F;
         float var170 = var243;
         this.method455(var125, var141, var164, var170, -1);
      }

      GL11.glDepthFunc(515);
   }

   private void method455(MatrixStack var1, String var2, float var3, float var4, int var5) {
      if (Font.getFontModule796().isFlag84()) {
         CloseHelper var32 = HachimiclientHelper2.closeHelper1;
         double var39 = var3;
         double var47 = var4 + 1.0F;
         var32.method440(var1, var2, var39, var47, var5);
      } else {
         Immediate var17 = MINECRAFTCLIENT.getBufferBuilders().getEntityVertexConsumers();
         TextRendererAccessor var24 = (TextRendererAccessor)(Object)MINECRAFTCLIENT.textRenderer;
         int var41 = TextRenderer.tweakTransparency(var5);
         Matrix4f var50 = var1.peek().getPositionMatrix();
         Immediate var13 = var17;
         TextLayerType var14 = TextLayerType.SEE_THROUGH;
         float var25 = var24.hookDrawLayer(var2, var3, var4, var41, true, var50, var13, var14, 0, 15728880);
         var17.draw();
         TextRendererAccessor var29 = (TextRendererAccessor)(Object)MINECRAFTCLIENT.textRenderer;
         int var43 = TextRenderer.tweakTransparency(var5);
         Matrix4f var53 = var1.peek().getPositionMatrix();
         Immediate var55 = var17;
         TextLayerType var57 = TextLayerType.SEE_THROUGH;
         float var30 = var29.hookDrawLayer(var2, var3, var4, var43, false, var53, var55, var57, 0, 15728880);
         var17.draw();
      }
   }

   private void method1674(MatrixStack var1, PlayerEntity var2) {
      CopyOnWriteArrayList<ItemStack> var3 = new CopyOnWriteArrayList<>();
      CopyOnWriteArrayList<ItemStack> var11 = var3;
      if (!var2.getOffHandStack().isEmpty()) {
         CopyOnWriteArrayList<ItemStack> var24 = var11;
         ItemStack var135 = var2.getOffHandStack();
         boolean var25 = var24.add(var135);
      }

      var2.getInventory().armor.forEach(var1x -> {
         if (!var1x.isEmpty()) {
            boolean var6 = var11.add(var1x);
         }
      });
      if (!var2.getMainHandStack().isEmpty()) {
         CopyOnWriteArrayList<ItemStack> var32 = var11;
         ItemStack var139 = var2.getMainHandStack();
         boolean var33 = var32.add(var139);
      }

      Collections.reverse(var11);
      float var12 = 0.0F;
      int var13 = 0;
      boolean var14 = true;

      for (ItemStack var16 : var11) {
         float var45 = var12;
         float var168;
         if (var14) {
            var168 = 9.0F;
         } else {
            var168 = 8.0F;
         }

         var12 = var45 - var168;
         var14 = false;
         int var51 = var16.getEnchantments().getEnchantments().size();
         int var141 = var13;
         if (var51 > var141) {
            var13 = var16.getEnchantments().getEnchantments().size();
         }
      }

      int var142 = var13;
      float var234 = this.method1683(var142);

      for (ItemStack var17 : var11) {
         label109: {
            float var133;
            label93: {
               label92: {
                  label110: {
                     boolean var18 = var17.getItem() instanceof ArmorItem;
                     if (this.config1.getValue()) {
                        if (var18) {
                           boolean var92 = var18;
                           if (var92) {
                              break label92;
                           }
                           break label110;
                        }

                        Nametags var86 = this;
                        Config var87 = var86.config2;
                        Object var88 = var87.getValue();
                        Boolean var89 = (Boolean)var88;
                        boolean var90 = var89;
                        if (!var90) {
                           break label109;
                        }
                     } else {
                        Nametags var237 = this;
                        Config var238 = var237.config2;
                        Object var239 = var238.getValue();
                        Boolean var240 = (Boolean)var239;
                        boolean var241 = var240;
                        if (!var241) {
                           break label109;
                        }
                     }

                     if (var18) {
                        break label109;
                     }

                     boolean var242 = var18;
                     if (var242) {
                        break label92;
                     }
                  }

                  if (!this.config6.getValue()) {
                     var133 = -18.5F;
                     break label93;
                  }
               }

               var133 = var234;
            }

            float var19 = var133;
            var1.push();
            float var146 = var12;
            float var172 = var19;
            var1.translate(var146, var172, 0.0F);
            var1.translate(8.0F, 8.0F, 0.0F);
            var1.scale(16.0F, 16.0F, 0.0F);
            Matrix4f var149 = new Matrix4f();
            Matrix4f var150 = var149.scaling(1.0F, -1.0F, 1.0E-4F);
            var1.multiplyPositionMatrix(var150);
            ItemStack var151 = var17;
            ModelTransformationMode var176 = ModelTransformationMode.GUI;
            int var214 = OverlayTexture.DEFAULT_UV;
            Immediate var232 = MINECRAFTCLIENT.getBufferBuilders().getEntityVertexConsumers();
            ClientWorld var233 = MINECRAFTCLIENT.world;
            this.method1675(var151, var176, 15, var214, var1, var232, var233, 0);
            MINECRAFTCLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
            var1.pop();
            ItemStack var177 = var17;
            int var194 = (int)var12;
            int var216 = (int)var19;
            this.method1680(var1, var177, var194, var216);
            var1.scale(0.5F, 0.5F, 0.5F);
            Item var111 = var17.getItem();
            Item var154 = Items.ENCHANTED_GOLDEN_APPLE;
            if (var111 == var154) {
               float var129 = var234;
               float var169;
               if (this.config1.getValue()) {
                  var169 = 1.0F;
               } else {
                  var169 = -13.5F;
               }

               float var20 = (var129 + var169) * 2.0F;
               float var206 = (var12 + 2.0F) * 2.0F;
               float var225 = var20;
               this.method455(var1, "God", var206, var225, -3977663);
            } else if (this.config6.getValue()) {
               ItemStack var179 = var17;
               float var197 = var12 + 2.0F;
               float var218 = var234;
               this.method1682(var1, var179, var197, var218);
            }

            var1.scale(2.0F, 2.0F, 2.0F);
         }

         var1.scale(0.5F, 0.5F, 0.5F);
         if (this.config7.getValue()) {
            ItemStack var182 = var17;
            float var201 = var12 + 2.0F;
            float var221 = var234 - 4.5F;
            this.method1681(var1, var182, var201, var221);
         }

         var1.scale(2.0F, 2.0F, 2.0F);
         var12 += 16.0F;
      }

      ItemStack var236 = var2.getMainHandStack();
      if (!var236.isEmpty()) {
         var1.scale(0.5F, 0.5F, 0.5F);
         if (this.config8.getValue()) {
            Nametags var72 = this;
            MatrixStack var144 = var1;
            ItemStack var170 = var236;
            float var186 = 0.0F;
            float var226;
            if (this.config7.getValue()) {
               var226 = var234 - 10.0F;
            } else {
               var226 = var234 - 5.5F;
            }

            var72.method1684(var144, var170, var186, var226);
         }

         var1.scale(2.0F, 2.0F, 2.0F);
      }
   }

   private void method1675(
      ItemStack var1, ModelTransformationMode var2, int var3, int var4, MatrixStack var5, VertexConsumerProvider var6, World var7, int var8
   ) {
      ItemRenderer var20 = MINECRAFTCLIENT.getItemRenderer();
      Object var12 = null;
      BakedModel var18 = var20.getModel(var1, var7, (LivingEntity)var12, var8);
      if (!var1.isEmpty()) {
         boolean var56;
         label40: {
            ModelTransformationMode var57 = ModelTransformationMode.GUI;
            if (var2 != var57) {
               ModelTransformationMode var58 = ModelTransformationMode.GROUND;
               if (var2 != var58) {
                  ModelTransformationMode var59 = ModelTransformationMode.FIXED;
                  if (var2 == var59) {
                     var56 = true;
                  } else {
                     var56 = false;
                  }
                  break label40;
               }
            }

            var56 = true;
         }

         boolean var19 = var56;
         if (var19) {
            Item var60 = Items.TRIDENT;
            if (var1.isOf(var60)) {
               BakedModelManager var33 = MINECRAFTCLIENT.getItemRenderer().getModels().getModelManager();
               ModelIdentifier var63 = ModelIdentifier.ofVanilla("trident", "inventory");
               var18 = var33.getModel(var63);
            } else {
               Item var70 = Items.SPYGLASS;
               if (var1.isOf(var70)) {
                  BakedModelManager var54 = MINECRAFTCLIENT.getItemRenderer().getModels().getModelManager();
                  ModelIdentifier var73 = ModelIdentifier.ofVanilla("spyglass", "inventory");
                  var18 = var54.getModel(var73);
               }
            }
         }

         var18.getTransformation().getTransformation(var2).apply(false, var5);
         var5.translate(-0.5F, -0.5F, 0.0F);
         if (!var18.isBuiltin()) {
            Item var67 = Items.TRIDENT;
            if (var1.isOf(var67)) {
               if (!var19) {
                  MinecraftClient var45 = MINECRAFTCLIENT;
                  ItemRenderer var46 = var45.getItemRenderer();
                  ItemRendererAccessor var47 = (ItemRendererAccessor)(Object)var46;
                  BuiltinModelItemRenderer var48 = var47.hookGetBuiltinModelItemRenderer();
                  ItemStack var69 = var1;
                  ModelTransformationMode var80 = var2;
                  MatrixStack var88 = var5;
                  VertexConsumerProvider var93 = var6;
                  int var95 = var3;
                  int var97 = var4;
                  var48.render(var69, var80, var88, var93, var95, var97);
               } else {
                  Nametags var44 = this;
                  BakedModel var68 = var18;
                  ItemStack var79 = var1;
                  int var87 = var3;
                  int var92 = var4;
                  MatrixStack var14 = var5;
                  VertexConsumerProvider var15 = var6;
                  Function var16 = TextSeeThroughHelper.FUNCTION4;
                  Identifier var17 = SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE;
                  Object var98 = var16.apply(var17);
                  RenderLayer var99 = (RenderLayer)var98;
                  ItemStack var100 = var1;
                  boolean var101 = var100.hasGlint();
                  VertexConsumer var96 = method1679(var15, var99, var101);
                  var44.method1676(var68, var79, var87, var92, var14, var96);
               }
            } else {
               Nametags var106 = this;
               BakedModel var111 = var18;
               ItemStack var113 = var1;
               int var115 = var3;
               int var117 = var4;
               MatrixStack var102 = var5;
               VertexConsumerProvider var103 = var6;
               Function var104 = TextSeeThroughHelper.FUNCTION4;
               Identifier var105 = SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE;
               Object var122 = var104.apply(var105);
               RenderLayer var123 = (RenderLayer)var122;
               ItemStack var124 = var1;
               boolean var125 = var124.hasGlint();
               VertexConsumer var120 = method1679(var103, var123, var125);
               var106.method1676(var111, var113, var115, var117, var102, var120);
            }
         } else {
            MinecraftClient var107 = MINECRAFTCLIENT;
            ItemRenderer var108 = var107.getItemRenderer();
            ItemRendererAccessor var109 = (ItemRendererAccessor)(Object)var108;
            BuiltinModelItemRenderer var110 = var109.hookGetBuiltinModelItemRenderer();
            ItemStack var112 = var1;
            ModelTransformationMode var114 = var2;
            MatrixStack var116 = var5;
            VertexConsumerProvider var118 = var6;
            int var119 = var3;
            int var121 = var4;
            var110.render(var112, var114, var116, var118, var119, var121);
         }
      }
   }

   private void method1676(BakedModel var1, ItemStack var2, int var3, int var4, MatrixStack var5, VertexConsumer var6) {
      Random var14 = Random.create();
      long var15 = 42L;
      Direction[] var17 = Direction.values();
      int var18 = var17.length;
      int var19 = 0;

      while (true) {
         int var27 = var19;
         int var8 = var18;
         if (var27 >= var8) {
            var14.setSeed(42L);
            Object var46 = null;
            Object var49 = null;
            Random var52 = var14;
            List var44 = var1.getQuads((BlockState)var46, (Direction)var49, var52);
            this.method1677(var5, var6, var44, var2, var3, var4);
            return;
         }

         Direction[] var28 = var17;
         int var34 = var19;
         Direction var20 = var28[var34];
         var14.setSeed(42L);
         Object var11 = null;
         Direction var12 = var20;
         Random var13 = var14;
         List var42 = var1.getQuads((BlockState)var11, var12, var13);
         this.method1677(var5, var6, var42, var2, var3, var4);
         var19++;
      }
   }

   private void method1677(MatrixStack var1, VertexConsumer var2, List<BakedQuad> var3, ItemStack var4, int var5, int var6) {
      boolean var58;
      if (!var4.isEmpty()) {
         var58 = true;
      } else {
         var58 = false;
      }

      boolean var16 = var58;
      net.minecraft.client.util.math.MatrixStack.Entry var17 = var1.peek();

      for (BakedQuad var19 : var3) {
         int var20 = -1;
         if (var16 && var19.hasColor()) {
            ItemColors var41 = ((ItemRendererAccessor)(Object)MINECRAFTCLIENT.getItemRenderer()).hookGetItemColors();
            int var68 = var19.getColorIndex();
            var20 = var41.getColor(var4, var68);
         }

         float var21 = (var20 >> 16 & 0xFF) / 255.0F;
         float var22 = (var20 >> 8 & 0xFF) / 255.0F;
         float var23 = (var20 & 0xFF) / 255.0F;
         net.minecraft.client.util.math.MatrixStack.Entry var69 = var17;
         BakedQuad var10 = var19;
         float var11 = var21;
         float var12 = var22;
         float var13 = var23;
         this.method1678(var2, var69, var10, var11, var12, var13, var5, var6);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void method1678(
      VertexConsumer var1, net.minecraft.client.util.math.MatrixStack.Entry var2, BakedQuad var3, float var4, float var5, float var6, int var7, int var8
   ) {
      float[] var35 = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
      float[] var15 = var35;
      int[] var37 = new int[]{var7, var7, var7, var7};
      int[] var16 = var37;
      int[] var17 = var3.getVertexData();
      Matrix4f var18 = var2.getPositionMatrix();
      byte var19 = 8;
      int var20 = var17.length / 8;
      try (MemoryStack var21 = MemoryStack.stackPush()) {
         MemoryStack var47 = var21;
         int var102 = VertexFormats.POSITION_COLOR_TEXTURE_LIGHT_NORMAL.getVertexSizeByte();
         ByteBuffer var22 = var47.malloc(var102);
         IntBuffer var23 = var22.asIntBuffer();
         int var24 = 0;

         while (var24 < var20) {
            IntBuffer var56 = var23.clear();
            IntBuffer var57 = var23;
            int[] var104 = var17;
            int var135 = var24 * 8;
            IntBuffer var58 = var57.put(var104, var135, 8);
            float var30 = var22.getFloat(0);
            float var31 = var22.getFloat(4);
            float var32 = var22.getFloat(8);
            float[] var65 = var15;
            int var108 = var24;
            float var27 = var65[var108] * var4;
            float[] var68 = var15;
            int var110 = var24;
            float var26 = var68[var110] * var5;
            float[] var71 = var15;
            int var112 = var24;
            float var25 = var71[var112] * var6;
            int[] var74 = var16;
            int var114 = var24;
            int var33 = var74[var114];
            float var29 = var22.getFloat(16);
            float var28 = var22.getFloat(20);
            Matrix4f var80 = var18;
            float var149 = var30;
            float var12 = var31;
            float var13 = var32;
            Vector4f var117 = new Vector4f(var149, var12, var13, 1.0F);
            Vector4f var34 = var80.transform(var117);
            float var119 = var34.x();
            float var137 = var34.y();
            float var151 = var34.z();
            VertexConsumer var83 = var1.vertex(var119, var137, var151);
            float var152 = var27;
            float var154 = var26;
            float var155 = var25;
            Color var120 = new Color(var152, var154, var155);
            int var121 = var120.getRGB();
            VertexConsumer var85 = var1.color(var121);
            float var122 = var29;
            float var138 = var28;
            VertexConsumer var87 = var1.texture(var122, var138);
            VertexConsumer var89 = var1.overlay(var8);
            int var124 = var33;
            VertexConsumer var91 = var1.light(var124);
            VertexConsumer var93 = var1.normal(1.0F, 1.0F, 1.0F);
            var24++;
         }
      }
   }

   public static VertexConsumer method1679(VertexConsumerProvider var0, RenderLayer var1, boolean var2) {
      if (var2) {
         RenderLayer var11 = TextSeeThroughHelper.RENDERLAYER;
         VertexConsumer var9 = var0.getBuffer(var11);
         VertexConsumer var13 = var0.getBuffer(var1);
         return VertexConsumers.union(var9, var13);
      } else {
         return var0.getBuffer(var1);
      }
   }

   private void method1680(MatrixStack var1, ItemStack var2, int var3, int var4) {
      var1.push();
      if (var2.getCount() != 1) {
         String var16 = String.valueOf(var2.getCount());
         Immediate var17 = MINECRAFTCLIENT.getBufferBuilders().getEntityVertexConsumers();
         TextRendererAccessor var30 = (TextRendererAccessor)(Object)MINECRAFTCLIENT.textRenderer;
         String var58 = var16;
         int var68 = var3 + 17;
         TextRenderer var80 = MINECRAFTCLIENT.textRenderer;
         String var9 = var16;
         int var81 = var80.getWidth(var9);
         float var70 = var68 - var81;
         float var84 = var4 + 9.0F;
         int var100 = TextRenderer.tweakTransparency(-1);
         Matrix4f var114 = var1.peek().getPositionMatrix();
         Immediate var12 = var17;
         TextLayerType var13 = TextLayerType.SEE_THROUGH;
         float var31 = var30.hookDrawLayer(var58, var70, var84, var100, true, var114, var12, var13, 0, 15728880);
         var17.draw();
         TextRendererAccessor var35 = (TextRendererAccessor)(Object)MINECRAFTCLIENT.textRenderer;
         String var59 = var16;
         int var72 = var3 + 17;
         TextRenderer var87 = MINECRAFTCLIENT.textRenderer;
         String var101 = var16;
         int var88 = var87.getWidth(var101);
         float var74 = var72 - var88;
         float var91 = var4 + 9.0F;
         int var104 = TextRenderer.tweakTransparency(-1);
         Matrix4f var117 = var1.peek().getPositionMatrix();
         Immediate var118 = var17;
         TextLayerType var123 = TextLayerType.SEE_THROUGH;
         float var36 = var35.hookDrawLayer(var59, var74, var91, var104, false, var117, var118, var123, 0, 15728880);
         var17.draw();
      }

      if (var2.isItemBarVisible()) {
         int var130 = (int)Math.clamp(var2.getItemBarStep() * 0.923076923, 0.0, 12.0);
         int var131 = var2.getItemBarColor();
         int var18 = var3 + 3;
         int var19 = var4 + 13;
         double var63 = var18;
         double var93 = var19;
         Helper12.method181(var1, var63, var93, 12.0, 1.0, -16777216);
         double var66 = var18;
         double var96 = var19;
         double var111 = var130;
         int var127 = var131 | 0xFF000000;
         Helper12.method181(var1, var66, var96, var111, 1.0, var127);
      }

      var1.pop();
   }

   private void method1681(MatrixStack var1, ItemStack var2, float var3, float var4) {
      if (var2.isDamageable()) {
         int var14 = var2.getMaxDamage();
         int var15 = var2.getDamage();
         int var22 = var14;
         int var6 = var15;
         float var24 = var22 - var6;
         float var30 = var14;
         String var33 = (int)(var24 / var30 * 100.0F) + "%";
         float var34 = var3 * 2.0F;
         float var36 = var4 * 2.0F;
         int var37 = var14;
         int var11 = var15;
         float var39 = var37 - var11;
         float var45 = var14;
         int var43 = Helper116.method1980(var39 / var45 * 120.0F, 100.0F, 50.0F, 1.0F).getRGB();
         this.method455(var1, var33, var34, var36, var43);
      }
   }

   private void method1682(MatrixStack var1, ItemStack var2, float var3, float var4) {
      if (var2.hasEnchantments()) {
         Set<it.unimi.dsi.fastutil.objects.Object2IntMap.Entry<RegistryEntry<Enchantment>>> var10 = EnchantmentHelper.getEnchantments(var2).getEnchantmentEntries();
         float var11 = 0.0F;

         for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry<RegistryEntry<Enchantment>> var13 : var10) {
            int var14 = var13.getIntValue();
            StringBuilder var32 = new StringBuilder();
            StringBuilder var15 = var32;
            RegistryEntry var35 = (RegistryEntry)var13.getKey();
            int var59 = var14;
            String var16 = Enchantment.getName(var35, var59).getString();
            if (var16.contains("Vanish")) {
               StringBuilder var41 = var15.append("Van");
            } else if (var16.contains("Bind")) {
               StringBuilder var58 = var15.append("Bind");
            } else {
               byte var56;
               if (var14 > 1) {
                  var56 = 2;
               } else {
                  var56 = 3;
               }

               byte var17 = var56;
               int var49 = var16.length();
               byte var69 = var17;
               if (var49 > var69) {
                  String var50 = var16;
                  byte var79 = var17;
                  var16 = var50.substring(0, var79);
               }

               StringBuilder var52 = var15;
               String var71 = var16;
               StringBuilder var53 = var52.append(var71);
               StringBuilder var54 = var15;
               int var72 = var14;
               StringBuilder var55 = var54.append(var72);
            }

            String var77 = var15.toString();
            float var83 = var3 * 2.0F;
            float var9 = var11;
            float var88 = (var4 + var9) * 2.0F;
            this.method455(var1, var77, var83, var88, -1);
            var11 += 4.5F;
         }
      }
   }

   private float method1683(int var1) {
      if (this.config6.getValue()) {
         if (var1 > 3) {
            float var24 = (var1 - 3) * 4.5F;
            return -14.0F - var24;
         }

         Nametags var15 = this;
         Config var16 = var15.config1;
         Object var17 = var16.getValue();
         Boolean var18 = (Boolean)var17;
         boolean var19 = var18;
         if (var19) {
            return -18.0F;
         }
      } else {
         Nametags var25 = this;
         Config var26 = var25.config1;
         Object var27 = var26.getValue();
         Boolean var28 = (Boolean)var27;
         boolean var29 = var28;
         if (var29) {
            return -18.0F;
         }
      }

      return -3.5F;
   }

   private void method1684(MatrixStack var1, ItemStack var2, float var3, float var4) {
      String var11 = var2.getName().getString();
      TextRenderer var16 = MINECRAFTCLIENT.textRenderer;
      String var6 = var11;
      float var12 = var16.getWidth(var6) / 4.0F;
      String var7 = var11;
      float var9 = var12;
      float var24 = (var3 - var9) * 2.0F;
      float var27 = var4 * 2.0F;
      this.method455(var1, var7, var24, var27, -1);
   }

   private String method1337(PlayerEntity var1) {
      String var165 = var1.getName().getString();
      StringBuilder var2 = new StringBuilder(var165);
      StringBuilder var5 = var2;
      StringBuilder var10 = var5.append(" ");
      if (this.config9.getValue()) {
         StringBuilder var17 = var5.append("ID: ");
         StringBuilder var18 = var5;
         int var126 = var1.getId();
         StringBuilder var19 = var18.append(var126);
         StringBuilder var21 = var5.append(" ");
      }

      if (this.config10.getValue()) {
         if (var1.isCreative()) {
            StringBuilder var30 = var5.append("[C] ");
         } else if (var1.isSpectator()) {
            StringBuilder var120 = var5.append("[I] ");
         } else {
            StringBuilder var118 = var5.append("[S] ");
         }
      }

      if (this.config11.getValue() && MINECRAFTCLIENT.getNetworkHandler() != null) {
         ClientPlayNetworkHandler var39 = MINECRAFTCLIENT.getNetworkHandler();
         UUID var133 = var1.getGameProfile().getId();
         PlayerListEntry var6 = var39.getPlayerListEntry(var133);
         if (var6 != null) {
            StringBuilder var42 = var5;
            int var135 = var6.getLatency();
            StringBuilder var43 = var42.append(var135);
            StringBuilder var45 = var5.append("ms ");
         }
      }

      if (this.config12.getValue()) {
         float var52 = var1.getHealth();
         float var139 = var1.getAbsorptionAmount();
         double var196 = var52 + var139;
         Formatting var199;
         if (var196 > 18.0) {
            var199 = Formatting.GREEN;
         } else if (var196 > 16.0) {
            var199 = Formatting.DARK_GREEN;
         } else if (var196 > 12.0) {
            var199 = Formatting.YELLOW;
         } else if (var196 > 8.0) {
            var199 = Formatting.GOLD;
         } else if (var196 > 4.0) {
            var199 = Formatting.RED;
         } else {
            var199 = Formatting.DARK_RED;
         }

         double var175 = var196;
         BigDecimal var63 = new BigDecimal(var175);
         BigDecimal var64 = var63;
         RoundingMode var177 = RoundingMode.HALF_UP;
         BigDecimal var200 = var64.setScale(1, var177);
         StringBuilder var66 = var5;
         Formatting var141 = var199;
         StringBuilder var67 = var66.append(var141);
         StringBuilder var68 = var5;
         double var143 = var200.doubleValue();
         StringBuilder var69 = var68.append(var143);
         StringBuilder var71 = var5.append(" ");
      }

      if (this.config13.getValue()) {
         ClientPlayerEntity var148 = MINECRAFTCLIENT.player;
         if (var1 != var148) {
            int var198 = Managers.manager13.method582(var1);
            if (var198 > 0) {
               Formatting var7 = Formatting.GREEN;
               if (var198 > 1) {
                  var7 = Formatting.DARK_GREEN;
               }

               if (var198 > 2) {
                  var7 = Formatting.YELLOW;
               }

               if (var198 > 3) {
                  var7 = Formatting.GOLD;
               }

               if (var198 > 4) {
                  var7 = Formatting.RED;
               }

               if (var198 > 5) {
                  var7 = Formatting.DARK_RED;
               }

               StringBuilder var92 = var5;
               Formatting var155 = var7;
               StringBuilder var93 = var92.append(var155);
               StringBuilder var94 = var5;
               int var157 = -var198;
               StringBuilder var95 = var94.append(var157);
               StringBuilder var97 = var5.append(" ");
            }
         }
      }

      return var5.toString().trim();
   }

   private int method1685(PlayerEntity var1) {
      ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
      if (var1 == var20) {
         return Settings.getSettingsModule836().method626(255);
      } else {
         MsgManager var4 = Managers.msgManager;
         Text var22 = var1.getName();
         if (var4.method567(var22)) {
            return Socials.getSocialsModule843().method76();
         } else if (var1.isInvisible()) {
            return -56064;
         } else if (var1 instanceof Helper89) {
            return -1113785;
         } else {
            return var1.isSneaking() ? -26368 : -1;
         }
      }
   }

   public float method137() {
      return this.t.getValue();
   }

   static {
      String[] var19 = new String[]{"hachimi", "Chuotontopasia", "haodzzzzzzz", "duymanh156"};
      List var20 = Arrays.asList(var19);
      HashSet var7 = new HashSet(var20);
      p = var7;
   }
}
