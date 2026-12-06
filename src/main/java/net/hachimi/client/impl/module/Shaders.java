package net.hachimi.client.impl.module;


import com.mojang.blaze3d.platform.TextureUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.file.Path;
import java.util.Optional;
import net.hachimi.client.Hachimi;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import com.mojang.blaze3d.platform.GlStateManager;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.Interface6;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.CustomBloomEnum;
import net.hachimi.client.api.enums.DEFAULTGRADIENTEnum2;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.EndCrystalEntityRendererRenderEvent;
import net.hachimi.client.impl.event.EntityRendererRenderLabelIfPresentEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorld2Event;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent;
import net.hachimi.client.impl.event.HeldItemRendererRenderFirstPersonIteEvent2;
import net.hachimi.client.impl.event.ItemEntityRendererRenderEvent;
import net.hachimi.client.impl.event.LivingEntityRendererRenderEvent;
import net.hachimi.client.impl.event.MinecraftClient2HasOutlineEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.ShaderTargetManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.GameRendererAccessor;
import net.hachimi.client.mixin.WorldRendererAccessor;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper88;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class Shaders extends Toggle {
   private static Shaders shadersModule;
   public Config<Float> config1;
   public Config<Boolean> config2;
   public Config<CustomBloomEnum> config6;
   public Config<Boolean> config7;
   public Config<Float> config8;
   public Config<Boolean> config9;
   public Config<Integer> config10;
   public Config<Integer> config11;
   public Config<Boolean> config12;
   public Config<Boolean> config13;
   public Config<Float> config14;
   public Config<DEFAULTGRADIENTEnum2> config15;
   public Config<Float> config16;
   public Config<Boolean> config17;
   public Config<Integer> config18;
   public Config<Color> config19;
   public Config<Float> config20;
   public Config<Float> z;
   public Config<Float> y;
   public Config<Boolean> x;
   public Config<Boolean> w;
   public Config<Float> v;
   public Config<Float> u;
   public Config<Boolean> t;
   public Config<Color> s;
   public Config<Boolean> r;
   public Config<Color> q;
   public Config<Boolean> p;
   public Config<Boolean> o;
   public Config<Color> n;
   public Config<Boolean> m;
   public Config<Color> l;
   public Config<Boolean> k;
   public Config<Color> j;
   public Config<Boolean> i;
   public Config<Color> h;
   public Config<Boolean> g;
   public Config<Color> f;
   public Config<Boolean> e;
   public Config<Color> d;
   public Config<Boolean> c;
   public Config<Color> b;
   public Config<Boolean> a;
   public Config<Color> config21;
   public Config<Boolean> config22;
   public Config<Color> config23;
   private final Interface31 interface31;
   private float floatVal;
   private int intVal;
   public static boolean flag;

   public static Shaders getShadersModule1734() {
      return shadersModule;
   }

   public Shaders() {
      super("Shaders", "Renders shaders over entities", COMBATMISCEnum.RENDER);
      Float var435 = 0.0F;
      Float var603 = 50.0F;
      Float var695 = 200.0F;
      NumberConfig var156 = new NumberConfig<>("RenderDistance", "The shader render range", var435, var603, var695);
      Config var62 = this.register(var156);
      this.config1 = var62;
      Boolean var439 = true;
      BooleanConfig var157 = new BooleanConfig("Texture", "Renders the entity model texture", var439);
      Config var64 = this.register(var157);
      this.config2 = var64;
      CustomBloomEnum var442 = CustomBloomEnum.Default;
      CustomBloomEnum[] var606 = CustomBloomEnum.values();
      EnumConfig var158 = new EnumConfig<>("Outline", "Adds an outline around the shader", var442, var606);
      Config var66 = this.register(var158);
      this.config6 = var66;
      Boolean var446 = true;
      BooleanConfig var159 = new BooleanConfig("SyncColor", "Use fill color", var446, () -> {
         Object var4 = this.getConfig1578().getValue();
         CustomBloomEnum var2 = CustomBloomEnum.Off;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var68 = this.register(var159);
      this.config7 = var68;
      Float var450 = 0.1F;
      Float var612 = 1.5F;
      Float var697 = 10.0F;
      NumberConfig var160 = new NumberConfig<>("Width", "The outline width", var450, var612, var697, () -> {
         Object var4 = this.getConfig1578().getValue();
         CustomBloomEnum var2 = CustomBloomEnum.Custom;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var70 = this.register(var160);
      this.config8 = var70;
      Boolean var454 = false;
      BooleanConfig var161 = new BooleanConfig("FastOutline", "Faster outline calculations", var454, () -> {
         Object var4 = this.getConfig1578().getValue();
         CustomBloomEnum var2 = CustomBloomEnum.Custom;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var72 = this.register(var161);
      this.config9 = var72;
      Integer var458 = 2;
      Integer var618 = 10;
      Integer var699 = 32;
      NumberConfig var162 = new NumberConfig<>("Quality", "The outline pixel quality", var458, var618, var699, () -> {
         boolean var11;
         if (this.getConfig1735().getValue()) {
            Object var9 = this.getConfig1578().getValue();
            CustomBloomEnum var2 = CustomBloomEnum.Custom;
            if (var9 == var2) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var74 = this.register(var162);
      this.config10 = var74;
      Integer var462 = 2;
      Integer var621 = 4;
      Integer var701 = 32;
      NumberConfig var163 = new NumberConfig<>("Steps", "The number of steps for finding edges", var462, var621, var701, () -> {
         boolean var10;
         if (this.getConfig1735().getValue()) {
            Object var9 = this.getConfig1578().getValue();
            CustomBloomEnum var2 = CustomBloomEnum.Custom;
            if (var9 == var2) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var76 = this.register(var163);
      this.config11 = var76;
      Boolean var466 = false;
      BooleanConfig var164 = new BooleanConfig("Glow", "Glow outline", var466, () -> {
         Object var4 = this.getConfig1578().getValue();
         CustomBloomEnum var2 = CustomBloomEnum.Custom;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var78 = this.register(var164);
      this.config12 = var78;
      Boolean var470 = false;
      BooleanConfig var165 = new BooleanConfig("Inner", "Inner glow", var470, () -> {
         if (this.getConfig1736().getValue()) {
            Object var9 = this.getConfig1578().getValue();
            CustomBloomEnum var2 = CustomBloomEnum.Custom;
            if (var9 == var2) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var10 = false;
         return var10;
      });
      Config var80 = this.register(var165);
      this.config13 = var80;
      Float var474 = 0.1F;
      Float var630 = 1.0F;
      Float var703 = 3.0F;
      NumberConfig var166 = new NumberConfig<>("GlowFactor", "The glow radius", var474, var630, var703, () -> {
         boolean var10;
         if (this.getConfig1736().getValue()) {
            Object var9 = this.getConfig1578().getValue();
            CustomBloomEnum var2 = CustomBloomEnum.Custom;
            if (var9 == var2) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var82 = this.register(var166);
      this.config14 = var82;
      DEFAULTGRADIENTEnum2 var477 = DEFAULTGRADIENTEnum2.DEFAULT;
      DEFAULTGRADIENTEnum2[] var632 = DEFAULTGRADIENTEnum2.values();
      EnumConfig var167 = new EnumConfig<>("Fill", "The shader mode", var477, var632);
      Config var84 = this.register(var167);
      this.config15 = var84;
      Float var481 = 0.01F;
      Float var635 = 1.5F;
      Float var705 = 10.0F;
      NumberConfig var168 = new NumberConfig<>("Speed", "The gradient speed factor", var481, var635, var705);
      Config var86 = this.register(var168);
      this.config16 = var86;
      Boolean var485 = false;
      BooleanConfig var169 = new BooleanConfig("Dots", "Hacker esp", var485);
      Config var88 = this.register(var169);
      this.config17 = var88;
      Integer var489 = 5;
      Integer var639 = 8;
      Integer var707 = 16;
      NumberConfig var170 = new NumberConfig<>("DotRadius", "Width between the dots", var489, var639, var707, () -> this.getConfig1737().getValue());
      Config var90 = this.register(var170);
      this.config18 = var90;
      Color var492 = new Color(255, 255, 255);
      ColorConfig var171 = new ColorConfig("FillColor", "The gradient color of the shader", var492, true, false, () -> {
         Object var4 = this.getConfig1738().getValue();
         DEFAULTGRADIENTEnum2 var2 = DEFAULTGRADIENTEnum2.GRADIENT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var92 = this.register(var171);
      this.config19 = var92;
      Float var496 = 0.1F;
      Float var644 = 1.0F;
      Float var711 = 2.0F;
      NumberConfig var172 = new NumberConfig<>("Factor", "The gradient factor", var496, var644, var711, () -> {
         Object var4 = this.getConfig1738().getValue();
         DEFAULTGRADIENTEnum2 var2 = DEFAULTGRADIENTEnum2.GRADIENT;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.getConfig1738().getValue();
            DEFAULTGRADIENTEnum2 var10 = DEFAULTGRADIENTEnum2.RAINBOW;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var94 = this.register(var172);
      this.config20 = var94;
      Float var500 = 0.0F;
      Float var647 = 1.0F;
      Float var713 = 1.0F;
      NumberConfig var173 = new NumberConfig<>("Saturation", "Rainbow saturation", var500, var647, var713, () -> {
         Object var4 = this.getConfig1738().getValue();
         DEFAULTGRADIENTEnum2 var2 = DEFAULTGRADIENTEnum2.RAINBOW;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var96 = this.register(var173);
      this.z = var96;
      Float var504 = 0.0F;
      Float var650 = 1.0F;
      Float var715 = 1.0F;
      NumberConfig var174 = new NumberConfig<>("Brightness", "Rainbow brightness", var504, var650, var715, () -> {
         Object var4 = this.getConfig1738().getValue();
         DEFAULTGRADIENTEnum2 var2 = DEFAULTGRADIENTEnum2.RAINBOW;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var98 = this.register(var174);
      this.y = var98;
      Boolean var508 = false;
      BooleanConfig var175 = new BooleanConfig("Image", "Image shader", var508);
      Config var100 = this.register(var175);
      this.x = var100;
      Boolean var512 = true;
      BooleanConfig var176 = new BooleanConfig("Mix", "Mixes the image with the shader colors", var512, () -> this.getConfig1739().getValue());
      Config var102 = this.register(var176);
      this.w = var102;
      Float var516 = 0.0F;
      Float var657 = 0.5F;
      Float var717 = 1.0F;
      NumberConfig var177 = new NumberConfig<>("MixFactor", "The mix image factor", var516, var657, var717, () -> {
         boolean var12;
         if (this.getConfig1740().getValue() && this.getConfig1739().getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var104 = this.register(var177);
      this.v = var104;
      Float var520 = 0.0F;
      Float var660 = 0.35F;
      Float var719 = 1.0F;
      NumberConfig var178 = new NumberConfig<>("Opacity", "The transparency of the fill", var520, var660, var719);
      Config var106 = this.register(var178);
      this.u = var106;
      Boolean var524 = true;
      BooleanConfig var179 = new BooleanConfig("Hands", "Render shaders on first-person hands", var524);
      Config var108 = this.register(var179);
      this.t = var108;
      Color var527 = new Color(0, 100, 255);
      ColorConfig var180 = new ColorConfig("HandsColor", "The color of the shader", var527, false, () -> this.getConfig1741().getValue());
      Config var110 = this.register(var180);
      this.s = var110;
      Boolean var531 = true;
      BooleanConfig var181 = new BooleanConfig("Self", "Render shaders on the player", var531);
      Config var112 = this.register(var181);
      this.r = var112;
      Color var534 = new Color(200, 60, 60);
      ColorConfig var182 = new ColorConfig("SelfColor", "The render color for self", var534, false, () -> this.getConfig1742().getValue());
      Config var114 = this.register(var182);
      this.q = var114;
      Boolean var538 = true;
      BooleanConfig var183 = new BooleanConfig("Players", "Render shaders on other players", var538);
      Config var116 = this.register(var183);
      this.p = var116;
      Boolean var542 = true;
      BooleanConfig var184 = new BooleanConfig("FriendsColor", "Render shaders on friends", var542);
      Config var118 = this.register(var184);
      this.o = var118;
      Color var545 = new Color(200, 60, 60);
      ColorConfig var185 = new ColorConfig("PlayersColor", "The render color for players", var545, false, () -> this.getConfig1743().getValue());
      Config var120 = this.register(var185);
      this.n = var120;
      Boolean var549 = true;
      BooleanConfig var186 = new BooleanConfig("Monsters", "Render shaders on monsters", var549);
      Config var122 = this.register(var186);
      this.m = var122;
      Color var552 = new Color(200, 60, 60);
      ColorConfig var187 = new ColorConfig("MonstersColor", "The render color for monsters", var552, false, () -> this.getConfig1744().getValue());
      Config var124 = this.register(var187);
      this.l = var124;
      Boolean var556 = true;
      BooleanConfig var188 = new BooleanConfig("Animals", "Render shaders on animals", var556);
      Config var126 = this.register(var188);
      this.k = var126;
      Color var559 = new Color(0, 200, 0);
      ColorConfig var189 = new ColorConfig("AnimalsColor", "The render color for animals", var559, false, () -> this.getConfig1745().getValue());
      Config var128 = this.register(var189);
      this.j = var128;
      Boolean var563 = true;
      BooleanConfig var190 = new BooleanConfig("Items", "Render shaders on items", var563);
      Config var130 = this.register(var190);
      this.i = var130;
      Color var566 = new Color(200, 100, 0);
      ColorConfig var191 = new ColorConfig("ItemsColor", "The render color for items", var566, false, () -> this.getConfig1746().getValue());
      Config var132 = this.register(var191);
      this.h = var132;
      Boolean var570 = true;
      BooleanConfig var192 = new BooleanConfig("Crystals", "Render shaders on crystals", var570);
      Config var134 = this.register(var192);
      this.g = var134;
      Color var573 = new Color(200, 100, 200);
      ColorConfig var193 = new ColorConfig("CrystalsColor", "The render color for end crystals", var573, false, () -> this.getConfig1747().getValue());
      Config var136 = this.register(var193);
      this.f = var136;
      Boolean var577 = true;
      BooleanConfig var194 = new BooleanConfig("Projectiles", "Render shaders on projectiles", var577);
      Config var138 = this.register(var194);
      this.e = var138;
      Color var580 = new Color(200, 100, 200);
      ColorConfig var195 = new ColorConfig("ProjectilesColor", "The render color for projectiles", var580, false, () -> this.getConfig1748().getValue());
      Config var140 = this.register(var195);
      this.d = var140;
      Boolean var584 = false;
      BooleanConfig var196 = new BooleanConfig("Chests", "Render chests through walls", var584);
      Config var142 = this.register(var196);
      this.c = var142;
      Color var587 = new Color(200, 200, 101);
      ColorConfig var197 = new ColorConfig("ChestsColor", "The render color for chests", var587, false, false, () -> this.getConfig1749().getValue());
      Config var144 = this.register(var197);
      this.b = var144;
      Boolean var591 = false;
      BooleanConfig var198 = new BooleanConfig("EnderChests", "Render ender chests through walls", var591);
      Config var146 = this.register(var198);
      this.a = var146;
      Color var594 = new Color(155, 0, 200);
      ColorConfig var199 = new ColorConfig("EnderChestsColor", "The render color for ender chests", var594, false, false, () -> this.getConfig1750().getValue());
      Config var148 = this.register(var199);
      this.config21 = var148;
      Boolean var598 = false;
      BooleanConfig var200 = new BooleanConfig("Shulkers", "Render shulkers through walls", var598);
      Config var150 = this.register(var200);
      this.config22 = var150;
      Color var601 = new Color(200, 0, 106);
      ColorConfig var201 = new ColorConfig("ShulkersColor", "The render color for shulkers", var601, false, false, () -> this.getConfig1751().getValue());
      Config var152 = this.register(var201);
      this.config23 = var152;
      Helper98 var153 = new Helper98();
      this.interface31 = var153;
      shadersModule = this;
   }

   private Config<CustomBloomEnum> getConfig1578() {
      return this.config6;
   }

   private Config<Boolean> getConfig1735() {
      return this.config9;
   }

   private Config<Boolean> getConfig1736() {
      return this.config12;
   }

   private Config<Boolean> getConfig1737() {
      return this.config17;
   }

   private Config<DEFAULTGRADIENTEnum2> getConfig1738() {
      return this.config15;
   }

   private Config<Boolean> getConfig1739() {
      return this.x;
   }

   private Config<Boolean> getConfig1740() {
      return this.w;
   }

   private Config<Boolean> getConfig1741() {
      return this.t;
   }

   private Config<Boolean> getConfig1742() {
      return this.r;
   }

   private Config<Boolean> getConfig1743() {
      return this.p;
   }

   private Config<Boolean> getConfig1744() {
      return this.m;
   }

   private Config<Boolean> getConfig1745() {
      return this.k;
   }

   private Config<Boolean> getConfig1746() {
      return this.i;
   }

   private Config<Boolean> getConfig1747() {
      return this.g;
   }

   private Config<Boolean> getConfig1748() {
      return this.e;
   }

   private Config<Boolean> getConfig1749() {
      return this.c;
   }

   private Config<Boolean> getConfig1750() {
      return this.a;
   }

   private Config<Boolean> getConfig1751() {
      return this.config22;
   }

   @Override
   protected void execute54() {
      if (this.x.getValue()) {
         this.execute59();
      }

      flag = false;
   }

   @Override
   protected void onDisable() {
      flag = false;
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Config var6 = var1.getConfig97();
         Config var15 = this.x;
         if (var6 == var15 && this.x.getValue()) {
            StageEvent.EventStage var13 = var1.getStage();
            StageEvent.EventStage var16 = StageEvent.EventStage.POST;
            if (var13 == var16) {
               this.execute59();
            }
         }
      }
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      if (this.x.getValue()) {
         this.execute59();
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent(GameRendererRenderWorldEvent var1) {
      if (!(this.config1.getValue() <= 0.0F)) {
         Interface6 var7 = Managers.shaderTargetManager.getInterface6338();
         if (var7 != null) {
            ShaderTargetManager var16 = Managers.shaderTargetManager;
            Interface6 var17 = var7;
            Interface6 var5 = var7;
            var16.method334(var17, () -> {
               var5.method262("sobel", 1);
               float var25 = this.u.getValue();
               var5.method266("color", 1.0F, 1.0F, 1.0F, var25);
               float var15 = var1.method137();
               this.method1753(var15, var5);
            }, () -> {
               float var5x = var1.method137();
               MatrixStack var6 = var1.getMatrixStack135();
               this.method1754(var5x, var6);
            });
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorld2Event(GameRendererRenderWorld2Event var1) {
      if (this.t.getValue()) {
         Interface6 var7 = Managers.shaderTargetManager.getInterface6338();
         if (var7 != null) {
            ShaderTargetManager var15 = Managers.shaderTargetManager;
            Interface6 var3 = var7;
            Interface6 var5 = var7;
            var15.method334(var3, () -> {
               GlStateManager._activeTexture(33985);
               GlStateManager._bindTexture(this.intVal);
               Color var9 = this.s.getValue();
               var5.method262("sobel", 0);
               float var29 = var9.getRed() / 255.0F;
               float var36 = var9.getGreen() / 255.0F;
               float var40 = var9.getBlue() / 255.0F;
               float var45 = this.u.getValue();
               var5.method266("color", var29, var36, var40, var45);
               float var23 = var1.method137();
               this.method1753(var23, var5);
            }, () -> {
               flag = true;
               GameRendererAccessor var7x = (GameRendererAccessor)(Object)MINECRAFTCLIENT.gameRenderer;
               Camera var10 = MINECRAFTCLIENT.gameRenderer.getCamera();
               float var11 = var1.method137();
               Matrix4f var14 = var1.getMatrixStack135().peek().getPositionMatrix();
               var7x.hookRenderHand(var10, var11, var14);
               flag = false;
            });
         }
      }
   }

   private void method1753(float var1, Interface6 var2) {
      GlStateManager._activeTexture(33985);
      GlStateManager._bindTexture(this.intVal);
      float var10 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      float var11 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      float var116 = var10;
      float var223 = var11;
      var2.method264("resolution", var116, var223);
      float var225 = var10;
      float var119 = 1.0F / var225;
      float var7 = var11;
      float var227 = 1.0F / var7;
      var2.method264("texelSize", var119, var227);
      CustomBloomEnum var12 = this.config6.getValue();
      int var122 = var12.method1760();
      var2.method262("samples", var122);
      int var125 = var12.method1761();
      var2.method262("steps", var125);
      String var71 = "fastOutline";
      byte var220;
      if (var12.isFlag1759()) {
         var220 = 1;
      } else {
         var220 = 0;
      }

      var2.method262(var71, var220);
      float var62;
      if (var12.isFlag1758()) {
         float var61;
         if (var12.isFlag1759()) {
            var61 = 0.3F;
         } else {
            var61 = 1.0F;
         }

         float var73 = var12.method1765();
         var62 = Math.max(var61, var73);
      } else {
         var62 = 0.0F;
      }

      float var130 = var62;
      var2.method263("radius", var130);
      Interface6 var39 = var2;
      String var77 = "glow";
      byte var221;
      if (var12.isFlag1762()) {
         var221 = 1;
      } else {
         var221 = 0;
      }

      var39.method262(var77, var221);
      Interface6 var40 = var2;
      String var79 = "inner";
      byte var137;
      if (var12.isFlag1763()) {
         var137 = 1;
      } else {
         var137 = 0;
      }

      var40.method262(var79, var137);
      float var140 = var12.method1764();
      var2.method263("glowRadius", var140);
      float var143 = this.floatVal;
      var2.method263("time", var143);
      int var149 = this.config15.getValue().method1757();
      var2.method262("mode", var149);
      Interface6 var44 = var2;
      String var87 = "image";
      byte var156;
      if (this.x.getValue()) {
         var156 = 1;
      } else {
         var156 = 0;
      }

      var44.method262(var87, var156);
      Interface6 var45 = var2;
      String var89 = "syncColor";
      byte var163;
      if (this.config7.getValue()) {
         var163 = 1;
      } else {
         var163 = 0;
      }

      var45.method262(var89, var163);
      Interface6 var46 = var2;
      String var91 = "dots";
      byte var170;
      if (this.config17.getValue()) {
         var170 = 1;
      } else {
         var170 = 0;
      }

      var46.method262(var91, var170);
      int var176 = this.config18.getValue();
      var2.method262("dotRadius", var176);
      var2.method262("imageTexture", 1);
      Color var14 = this.config19.getValue();
      float var183 = var14.getRed() / 255.0F;
      float var247 = var14.getGreen() / 255.0F;
      float var257 = var14.getBlue() / 255.0F;
      float var261 = var14.getAlpha() / 255.0F;
      var2.method266("color2", var183, var247, var257, var261);
      float var189 = this.config20.getValue();
      var2.method263("factor", var189);
      Interface6 var55 = var2;
      String var101 = "mixColor";
      byte var222;
      if (this.w.getValue()) {
         var222 = 1;
      } else {
         var222 = 0;
      }

      var55.method262(var101, var222);
      float var201 = this.v.getValue();
      var2.method263("mixFactor", var201);
      float var207 = this.z.getValue();
      var2.method263("saturation", var207);
      float var213 = this.y.getValue();
      var2.method263("brightness", var213);
      var2.setValue260(var1);
      float var114 = (float)this.interface31.method1914() / 5.0F;
      float var219 = this.config16.getValue();
      float var115 = var114 * var219;
      this.floatVal = var115;
   }

   @EventListener
   public void onEntityRendererRenderLabelIfPresentEvent(EntityRendererRenderLabelIfPresentEvent var1) {
      if (var1.getEntity350() instanceof PlayerEntity && flag) {
         var1.cancel();
      }
   }

   @EventListener
   public void onEndCrystalEntityRendererRenderEvent(EndCrystalEntityRendererRenderEvent var1) {
      if (MINECRAFTCLIENT.player != null && !this.config2.getValue() && this.g.getValue() && !flag) {
         ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
         EndCrystalEntity var23 = var1.endCrystalEntity;
         double var19 = var18.squaredDistanceTo(var23);
         double var26 = ((NumberConfig)this.config1).getValueSq();
         if (var19 <= var26) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onLivingEntityRendererRenderEvent(LivingEntityRendererRenderEvent var1) {
      if (MINECRAFTCLIENT.player != null && !this.config2.getValue()) {
         LivingEntity var20 = var1.livingEntity;
         if (this.method576(var20) && !flag) {
            ClientPlayerEntity var15 = MINECRAFTCLIENT.player;
            LivingEntity var22 = var1.livingEntity;
            double var16 = var15.squaredDistanceTo(var22);
            double var25 = ((NumberConfig)this.config1).getValueSq();
            if (var16 > var25) {
               return;
            }

            var1.cancel();
            return;
         }
      }
   }

   @EventListener
   public void onItemEntityRendererRenderEvent(ItemEntityRendererRenderEvent var1) {
      if (MINECRAFTCLIENT.player != null && !this.config2.getValue() && this.i.getValue() && !flag) {
         ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
         ItemEntity var23 = var1.getItemEntity426();
         double var19 = var18.squaredDistanceTo(var23);
         double var26 = ((NumberConfig)this.config1).getValueSq();
         if (var19 <= var26) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onHeldItemRendererRenderFirstPersonIteEvent2(HeldItemRendererRenderFirstPersonIteEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && !this.config2.getValue() && this.t.getValue()) {
         if (!flag) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onMinecraftClient2HasOutlineEvent(MinecraftClient2HasOutlineEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Entity var14 = var1.getEntity350();
         if (this.method576(var14)) {
            ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
            Entity var16 = var1.getEntity350();
            double var10 = var9.squaredDistanceTo(var16);
            double var19 = ((NumberConfig)this.config1).getValueSq();
            if (var10 <= var19) {
               var1.cancel();
            }
         }
      }
   }

   private void method1754(float var1, MatrixStack var2) {
      var2.push();
      flag = true;

      for (Entity var11 : MINECRAFTCLIENT.world.getEntities()) {
         if (NoRender.getNoRenderModule1687().isFlag84()) {
            NoRender var38 = NoRender.getNoRenderModule1687();
            Entity var4 = var11;
            if (var38.method576(var4)) {
               continue;
            }

            Entity var40 = var11;
            Box var41 = var40.getBoundingBox();
            boolean var42 = Helper12.method180(var41);
            if (!var42) {
               continue;
            }
         } else {
            Entity var265 = var11;
            Box var266 = var265.getBoundingBox();
            boolean var267 = Helper12.method180(var266);
            if (!var267) {
               continue;
            }
         }

         Entity var135 = var11;
         if (this.method576(var135)) {
            Vec3d var48;
            if (Freecam.getFreecamModule1504().isFlag84()) {
               var48 = Freecam.getFreecamModule1504().getVec3d349();
            } else {
               var48 = MINECRAFTCLIENT.player.getPos();
            }

            Vec3d var49 = var48;
            Vec3d var137 = var11.getPos();
            double var50 = var49.squaredDistanceTo(var137);
            double var170 = ((NumberConfig)this.config1).getValueSq();
            if (!(var50 > var170)) {
               Entity var138 = var11;
               Color var13 = this.method1648(var138);
               ShaderTargetManager var55 = Managers.shaderTargetManager;
               Immediate var143 = ((WorldRendererAccessor)(Object)MINECRAFTCLIENT.worldRenderer).hookGetBufferBuilders().getEntityVertexConsumers();
               Color var187;
               if (var13 != null) {
                  var187 = var13;
               } else {
                  var187 = new Color(255, 255, 255);
               }

               VertexConsumerProvider var14 = var55.method335(var143, var187);
               Vec3d var15 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
               double var62 = var1;
               double var174 = var11.lastRenderX;
               double var215 = var11.getX();
               double var16 = MathHelper.lerp(var62, var174, var215);
               double var67 = var1;
               double var177 = var11.lastRenderY;
               double var218 = var11.getY();
               double var18 = MathHelper.lerp(var67, var177, var218);
               double var72 = var1;
               double var180 = var11.lastRenderZ;
               double var221 = var11.getZ();
               double var20 = MathHelper.lerp(var72, var180, var221);
               float var145 = var11.prevYaw;
               float var183 = var11.getYaw();
               float var22 = MathHelper.lerp(var1, var145, var183);
               EntityRenderDispatcher var79 = MINECRAFTCLIENT.getEntityRenderDispatcher();
               Entity var146 = var11;
               EntityRenderer var23 = var79.getRenderer(var146);
               EntityRenderDispatcher var82 = MINECRAFTCLIENT.getEntityRenderDispatcher();
               Entity var147 = var11;
               int var24 = var82.getLight(var147, var1);
               EntityRenderer var84 = var23;
               Entity var148 = var11;
               Vec3d var25 = var84.getPositionOffset(var148, var1);
               var2.push();
               double var149 = var16;
               double var192 = var15.x;
               double var151 = var149 - var192;
               double var195 = var25.x;
               double var153 = var151 + var195;
               double var197 = var18;
               double var227 = var15.y;
               double var199 = var197 - var227;
               double var230 = var25.y;
               double var201 = var199 + var230;
               double var232 = var20;
               double var251 = var15.z;
               double var234 = var232 - var251;
               double var254 = var25.z;
               double var236 = var234 + var254;
               var2.translate(var153, var201, var236);
               EntityRenderer var88 = var23;
               Entity var155 = var11;
               float var186 = var22;
               VertexConsumerProvider var238 = var14;
               int var249 = var24;
               var88.render(var155, var186, var1, var2, var238, var249);
               var2.pop();
            }
         }
      }

      Iterator var259;
      if (!this.a.getValue() && !this.c.getValue()) {
         if (!this.config22.getValue()) {
            ShaderTargetManager var270 = Managers.shaderTargetManager;
            OutlineVertexConsumerProvider var271 = var270.method337();
            var271.draw();
            boolean var272 = false;
            flag = var272;
            MatrixStack var273 = var2;
            var273.pop();
            return;
         }

         List var268 = Helper134.getList522();
         Iterator var269 = var268.iterator();
         var259 = var269;
      } else {
         List var107 = Helper134.getList522();
         Iterator var108 = var107.iterator();
         var259 = var108;
      }

      while (var259.hasNext()) {
         BlockEntity var260 = (BlockEntity)var259.next();
         BlockEntity var156 = var260;
         if (this.method1756(var156)) {
            BlockEntity var157 = var260;
            Color var261 = this.method1755(var157);
            ShaderTargetManager var118 = Managers.shaderTargetManager;
            Immediate var160 = MINECRAFTCLIENT.getBufferBuilders().getEntityVertexConsumers();
            Color var190;
            if (var261 != null) {
               var190 = var261;
            } else {
               var190 = new Color(255, 255, 255);
            }

            VertexConsumerProvider var262 = var118.method335(var160, var190);
            Vec3d var263 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
            BlockPos var264 = var260.getPos();
            var2.push();
            double var163 = var264.getX();
            double var205 = var263.x;
            double var165 = var163 - var205;
            double var209 = var264.getY();
            double var240 = var263.y;
            double var211 = var209 - var240;
            double var244 = var264.getZ();
            double var257 = var263.z;
            double var246 = var244 - var257;
            var2.translate(var165, var211, var246);
            BlockEntityRenderDispatcher var129 = MINECRAFTCLIENT.getBlockEntityRenderDispatcher();
            BlockEntity var167 = var260;
            VertexConsumerProvider var224 = var262;
            var129.render(var167, var1, var2, var224);
            var2.pop();
         }
      }

      ShaderTargetManager var131 = Managers.shaderTargetManager;
      OutlineVertexConsumerProvider var132 = var131.method337();
      var132.draw();
      boolean var133 = false;
      flag = var133;
      MatrixStack var134 = var2;
      var134.pop();
   }

   private void execute59() {
      ByteBuffer byteBuffer = null;
      try {
         for (String ext : new String[]{"png", "jpg"}) {
            Path path = Hachimi.CONFIG.getPath66();
            File file = path.resolve("shader." + ext).toFile();
            if (file.exists()) {
               try (FileInputStream fis = new FileInputStream(file)) {
                  byteBuffer = TextureUtil.readResource(fis);
               }
               break;
            }
            Optional<Resource> optional = MINECRAFTCLIENT.getResourceManager().getResource(Identifier.of("hachimiclient", "shaders/shader." + ext));
            if (optional.isPresent()) {
               try (java.io.InputStream is = optional.get().getInputStream()) {
                  if (is != null) {
                     byteBuffer = TextureUtil.readResource(is);
                     break;
                  }
               }
            }
         }
         if (byteBuffer == null) {
            return;
         }
         byteBuffer.rewind();
         try (MemoryStack memoryStack = MemoryStack.stackPush()) {
            IntBuffer width = memoryStack.mallocInt(1);
            IntBuffer height = memoryStack.mallocInt(1);
            IntBuffer channels = memoryStack.mallocInt(1);
            STBImage.stbi_set_flip_vertically_on_load(true);
            ByteBuffer image = null;
            try {
               image = STBImage.stbi_load_from_memory(byteBuffer, width, height, channels, 3);
            } finally {
               STBImage.stbi_set_flip_vertically_on_load(false);
            }
            if (image == null) {
               return;
            }
            try {
               if (this.intVal != 0) {
                  GlStateManager._deleteTexture(this.intVal);
               }
               this.intVal = GlStateManager._genTexture();
               GlStateManager._activeTexture(33984);
               GlStateManager._bindTexture(this.intVal);
               GlStateManager._pixelStore(3312, 0);
               GlStateManager._pixelStore(3313, 0);
               GlStateManager._pixelStore(3314, 0);
               GlStateManager._pixelStore(32878, 0);
               GlStateManager._pixelStore(3315, 0);
               GlStateManager._pixelStore(3316, 0);
               GlStateManager._pixelStore(32877, 0);
               GlStateManager._pixelStore(3317, 1);
               GlStateManager._texParameter(3553, 10242, 10497);
               GlStateManager._texParameter(3553, 10243, 10497);
               GlStateManager._texParameter(3553, 10241, 9728);
               GlStateManager._texParameter(3553, 10240, 9728);
               image.rewind();
               GL32C.glTexImage2D(3553, 0, 6407, width.get(0), height.get(0), 0, 6407, 5121, image);
               GlStateManager._pixelStore(3317, 4);
            } finally {
               STBImage.stbi_image_free(image);
            }
         }
      } catch (IOException ex) {
         ex.printStackTrace();
      } finally {
         if (byteBuffer != null) {
            org.lwjgl.system.MemoryUtil.memFree(byteBuffer);
         }
      }
   }

   public Color method1648(Entity var1) {
      if (var1 instanceof PlayerEntity var4) {
         ClientPlayerEntity var61 = MINECRAFTCLIENT.player;
         if (var1 == var61) {
            return this.q.getValue();
         }

         if (this.o.getValue()) {
            MsgManager var49 = Managers.msgManager;
            String var64 = var4.getName().getString();
            if (var49.method56(var64)) {
               return Socials.getSocialsModule843().getColor368();
            }

            Shaders var71 = this;
            Config var72 = var71.n;
            Object var73 = var72.getValue();
            return (Color)var73;
         } else {
            Shaders var53 = this;
            Config var54 = var53.n;
            Object var55 = var54.getValue();
            return (Color)var55;
         }
      } else {
         if (Helper88.method576(var1)) {
            return this.l.getValue();
         }

         if (!Helper88.method937(var1)) {
            if (Helper88.method938(var1)) {
               Shaders var68 = this;
               Config var69 = var68.j;
               Object var70 = var69.getValue();
               return (Color)var70;
            }

            if (var1 instanceof EndCrystalEntity) {
               return this.f.getValue();
            }

            if (var1 instanceof ItemEntity) {
               return this.h.getValue();
            }

            if (!(var1 instanceof ExperienceBottleEntity)) {
               if (var1 instanceof EnderPearlEntity) {
                  Shaders var65 = this;
                  Config var66 = var65.d;
                  Object var67 = var66.getValue();
                  return (Color)var67;
               } else {
                  return null;
               }
            } else {
               Shaders var25 = this;
               Config var26 = var25.d;
               Object var27 = var26.getValue();
               return (Color)var27;
            }
         } else {
            Shaders var33 = this;
            Config var34 = var33.j;
            Object var35 = var34.getValue();
            return (Color)var35;
         }
      }
   }

   public Color method1755(BlockEntity var1) {
      if (var1 instanceof ChestBlockEntity) {
         return this.b.getValue();
      } else if (var1 instanceof EnderChestBlockEntity) {
         return this.config21.getValue();
      } else {
         return var1 instanceof ShulkerBoxBlockEntity ? this.config23.getValue() : null;
      }
   }

   public boolean method576(Entity var1) {
      if (var1 instanceof PlayerEntity) {
         if (this.p.getValue()) {
            if (this.getConfig1742().getValue()) {
               if (!MINECRAFTCLIENT.options.getPerspective().isFirstPerson() || Freecam.getFreecamModule1504().isFlag84()) {
                  return true;
               }

               Entity var68 = var1;
               MinecraftClient var67 = MINECRAFTCLIENT;
               ClientPlayerEntity var79 = var67.player;
               if (var68 != var79) {
                  return true;
               }
            } else {
               Entity var21 = var1;
               MinecraftClient var3 = MINECRAFTCLIENT;
               ClientPlayerEntity var66 = var3.player;
               if (var21 != var66) {
                  return true;
               }
            }
         }

         return false;
      } else {
         label104: {
            label112: {
               label102: {
                  label113: {
                     label100: {
                        label114: {
                           label98: {
                              label115: {
                                 if (Helper88.method576(var1)) {
                                    if (this.m.getValue()) {
                                       return true;
                                    }

                                    Entity var30 = var1;
                                    boolean var31 = Helper88.method938(var30);
                                    if (!var31) {
                                       break label115;
                                    }
                                 } else {
                                    Entity var69 = var1;
                                    boolean var70 = Helper88.method938(var69);
                                    if (!var70) {
                                       break label115;
                                    }
                                 }

                                 if (this.k.getValue()) {
                                    return true;
                                 }

                                 Entity var37 = var1;
                                 boolean var38 = var37 instanceof EndCrystalEntity;
                                 if (!var38) {
                                    break label114;
                                 }
                                 break label98;
                              }

                              Entity var71 = var1;
                              boolean var72 = var71 instanceof EndCrystalEntity;
                              if (!var72) {
                                 break label114;
                              }
                           }

                           if (this.g.getValue()) {
                              return true;
                           }

                           Entity var44 = var1;
                           boolean var45 = var44 instanceof ItemEntity;
                           if (!var45) {
                              break label113;
                           }
                           break label100;
                        }

                        Entity var73 = var1;
                        boolean var74 = var73 instanceof ItemEntity;
                        if (!var74) {
                           break label113;
                        }
                     }

                     if (this.i.getValue()) {
                        return true;
                     }

                     Entity var51 = var1;
                     boolean var52 = var51 instanceof ExperienceBottleEntity;
                     if (!var52) {
                        break label112;
                     }
                     break label102;
                  }

                  Entity var75 = var1;
                  boolean var76 = var75 instanceof ExperienceBottleEntity;
                  if (!var76) {
                     break label112;
                  }
               }

               if (this.e.getValue()) {
                  return true;
               }

               Entity var58 = var1;
               boolean var59 = var58 instanceof EnderPearlEntity;
               if (!var59) {
                  return false;
               }
               break label104;
            }

            Entity var77 = var1;
            boolean var78 = var77 instanceof EnderPearlEntity;
            if (!var78) {
               return false;
            }
         }

         boolean var65;
         if (this.e.getValue()) {
            var65 = true;
         } else {
            var65 = false;
         }

         return var65;
      }
   }

   private boolean method1756(BlockEntity var1) {
      label35: {
         label40: {
            if (var1 instanceof ChestBlockEntity) {
               if (this.c.getValue()) {
                  return true;
               }

               BlockEntity var9 = var1;
               boolean var10 = var9 instanceof EnderChestBlockEntity;
               if (!var10) {
                  break label40;
               }
            } else {
               BlockEntity var24 = var1;
               boolean var25 = var24 instanceof EnderChestBlockEntity;
               if (!var25) {
                  break label40;
               }
            }

            if (this.a.getValue()) {
               return true;
            }

            BlockEntity var16 = var1;
            boolean var17 = var16 instanceof ShulkerBoxBlockEntity;
            if (!var17) {
               return false;
            }
            break label35;
         }

         BlockEntity var26 = var1;
         boolean var27 = var26 instanceof ShulkerBoxBlockEntity;
         if (!var27) {
            return false;
         }
      }

      boolean var23;
      if (this.config22.getValue()) {
         var23 = true;
      } else {
         var23 = false;
      }

      return var23;
   }
}
