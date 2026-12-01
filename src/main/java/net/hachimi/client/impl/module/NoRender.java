package net.hachimi.client.impl.module;

import com.google.common.collect.Lists;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EntityListConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.CLEARLIQUIDVISIONEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.FASTREMOVEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ArmorFeatureRendererRenderArmorEvent;
import net.hachimi.client.impl.event.BackgroundRendererApplyFogEvent;
import net.hachimi.client.impl.event.BackgroundRendererOnGetFogModifierEvent;
import net.hachimi.client.impl.event.BossBarHudRenderEvent;
import net.hachimi.client.impl.event.ChunkSkyLightProviderRecalculateLeveEvent;
import net.hachimi.client.impl.event.EnchantingTableBlockEntityRendererReEvent;
import net.hachimi.client.impl.event.EntityDoesRenderOnFireEvent;
import net.hachimi.client.impl.event.FireworkRocketEntityRendererRenderEvent;
import net.hachimi.client.impl.event.FireworkRocketEntityTickEvent;
import net.hachimi.client.impl.event.GameRendererLerpNauseaEvent;
import net.hachimi.client.impl.event.GameRendererShowFloatingItemEvent;
import net.hachimi.client.impl.event.GameRendererTiltViewWhenHurtEvent;
import net.hachimi.client.impl.event.InGameHudRenderOverlayEvent;
import net.hachimi.client.impl.event.InGameHudRenderOverlayEvent2;
import net.hachimi.client.impl.event.InGameHudRenderPortalOverlayEvent;
import net.hachimi.client.impl.event.InGameHudRenderSpyglassOverlayEvent;
import net.hachimi.client.impl.event.InGameOverlayRendererRenderFireOverlEvent;
import net.hachimi.client.impl.event.InGameOverlayRendererRenderFireOverlEvent2;
import net.hachimi.client.impl.event.InGameOverlayRendererRenderUnderwateEvent;
import net.hachimi.client.impl.event.ItemEntityRendererRenderEvent;
import net.hachimi.client.impl.event.ItemEntityTickEvent;
import net.hachimi.client.impl.event.ItemFrameEntityRendererRedirectIsEmpEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.SignBlockEntityRendererRenderTextEvent;
import net.hachimi.client.impl.event.ToastManagerDrawEvent;
import net.hachimi.client.impl.event.WitherSkullEntityRendererRenderEvent;
import net.hachimi.client.impl.event.WorldRenderer2RenderEntityEvent;
import net.hachimi.client.impl.event.WorldRenderer2RenderWorldBorderEvent;
import net.hachimi.client.mixin.FireworkRocketEntityAccessor;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;

public class NoRender extends Toggle {
   private static NoRender noRenderModule;
   public Config<FASTREMOVEEnum> config1;
   public Config<Boolean> config2;
   public Config<Boolean> config6;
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
   Config<Boolean> config19;
   Config<Boolean> config20;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Boolean> u;
   Config<List<EntityType>> t;
   Config<Boolean> s;
   Config<Boolean> r;
   Config<Boolean> q;
   Config<Boolean> p;
   Config<Boolean> o;
   Config<Boolean> n;
   Config<CLEARLIQUIDVISIONEnum> m;
   Config<Boolean> l;
   Config<Boolean> k;
   Config<Boolean> j;
   Config<Boolean> i;
   Config<Boolean> h;

   public NoRender() {
      super("NoRender", "Prevents certain game elements from rendering", COMBATMISCEnum.RENDER);
      FASTREMOVEEnum var339 = FASTREMOVEEnum.OFF;
      FASTREMOVEEnum[] var479 = FASTREMOVEEnum.values();
      EnumConfig var121 = new EnumConfig<>("Items", "Prevents dropped items from rendering", var339, var479);
      Config var48 = this.register(var121);
      this.config1 = var48;
      Boolean var343 = false;
      BooleanConfig var122 = new BooleanConfig("CastShadow", "Make a layer of shadow under the texture", var343, () -> {
         Object var4 = this.config1.getValue();
         FASTREMOVEEnum var2 = FASTREMOVEEnum.FAST;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var50 = this.register(var122);
      this.config2 = var50;
      Boolean var347 = false;
      BooleanConfig var123 = new BooleanConfig("SidesOfItems", "Make the texture 3D", var347, () -> {
         Object var4 = this.config1.getValue();
         FASTREMOVEEnum var2 = FASTREMOVEEnum.FAST;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var52 = this.register(var123);
      this.config6 = var52;
      Boolean var351 = false;
      BooleanConfig var124 = new BooleanConfig("Ticks", "Entity ticks", var351, () -> {
         Object var4 = this.config1.getValue();
         FASTREMOVEEnum var2 = FASTREMOVEEnum.FAST;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var54 = this.register(var124);
      this.config7 = var54;
      Boolean var355 = false;
      BooleanConfig var125 = new BooleanConfig("Age", "Increase age", var355, () -> {
         Object var4 = this.config1.getValue();
         FASTREMOVEEnum var2 = FASTREMOVEEnum.FAST;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var56 = this.register(var125);
      this.config8 = var56;
      Boolean var359 = true;
      BooleanConfig var126 = new BooleanConfig("NoHurtCam", "Prevents the hurt camera shake effect from rendering", var359);
      Config var58 = this.register(var126);
      this.config9 = var58;
      Boolean var363 = false;
      BooleanConfig var127 = new BooleanConfig("Armor", "Prevents armor pieces from rendering", var363);
      Config var60 = this.register(var127);
      this.config10 = var60;
      Boolean var367 = false;
      BooleanConfig var128 = new BooleanConfig("ArmorTrim", "Prevents armor pieces from rendering", var367);
      Config var62 = this.register(var128);
      this.config11 = var62;
      Boolean var371 = false;
      BooleanConfig var129 = new BooleanConfig("ArmorGlint", "Prevents armor pieces from rendering", var371);
      Config var64 = this.register(var129);
      this.config12 = var64;
      Boolean var375 = true;
      BooleanConfig var130 = new BooleanConfig("Overlay-Fire", "Prevents the fire Hud overlay from rendering", var375);
      Config var66 = this.register(var130);
      this.config13 = var66;
      Boolean var379 = true;
      BooleanConfig var131 = new BooleanConfig("Overlay-Portal", "Prevents the portal Hud overlay from rendering", var379);
      Config var68 = this.register(var131);
      this.config14 = var68;
      Boolean var383 = true;
      BooleanConfig var132 = new BooleanConfig("Overlay-Water", "Prevents the water Hud overlay from rendering", var383);
      Config var70 = this.register(var132);
      this.config15 = var70;
      Boolean var387 = true;
      BooleanConfig var133 = new BooleanConfig("Overlay-Block", "Prevents the block Hud overlay from rendering", var387);
      Config var72 = this.register(var133);
      this.config16 = var72;
      Boolean var391 = false;
      BooleanConfig var134 = new BooleanConfig("Overlay-Spyglass", "Prevents the spyglass Hud overlay from rendering", var391);
      Config var74 = this.register(var134);
      this.config17 = var74;
      Boolean var395 = true;
      BooleanConfig var135 = new BooleanConfig("Overlay-Pumpkin", "Prevents the pumpkin Hud overlay from rendering", var395);
      Config var76 = this.register(var135);
      this.config18 = var76;
      Boolean var399 = true;
      BooleanConfig var136 = new BooleanConfig("Overlay-BossBar", "Prevents the boss bar Hud overlay from rendering", var399);
      Config var78 = this.register(var136);
      this.config19 = var78;
      Boolean var403 = false;
      BooleanConfig var137 = new BooleanConfig("Nausea", "Prevents nausea effect from rendering (includes portal effect)", var403);
      Config var80 = this.register(var137);
      this.config20 = var80;
      Boolean var407 = false;
      BooleanConfig var138 = new BooleanConfig("Blindness", "Prevents blindness effect from rendering", var407);
      Config var82 = this.register(var138);
      this.z = var82;
      Boolean var411 = false;
      BooleanConfig var139 = new BooleanConfig("Frostbite", "Prevents frostbite effect from rendering", var411);
      Config var84 = this.register(var139);
      this.y = var84;
      Boolean var415 = true;
      BooleanConfig var140 = new BooleanConfig("Skylight", "Prevents skylight from rendering", var415);
      Config var86 = this.register(var140);
      this.x = var86;
      Boolean var419 = false;
      BooleanConfig var141 = new BooleanConfig("WitherSkulls", "Prevents flying wither skulls from rendering", var419);
      Config var88 = this.register(var141);
      this.w = var88;
      Boolean var423 = false;
      BooleanConfig var142 = new BooleanConfig("ItemFrames", "Prevents items on item frames from rendering", var423);
      Config var90 = this.register(var142);
      this.v = var90;
      Boolean var427 = false;
      BooleanConfig var143 = new BooleanConfig("Entities", "Prevents entities from rendering", var427);
      Config var92 = this.register(var143);
      this.u = var92;
      EntityType[] var431 = new EntityType[0];
      EntityListConfig var144 = new EntityListConfig("EntityList", "The render entity list", var431);
      Config var94 = this.register(var144);
      this.t = var94;
      Boolean var435 = false;
      BooleanConfig var145 = new BooleanConfig(
         "TileEntities", "Prevents special tile entity properties from rendering (i.e. enchantment table books or cutting table saws)", var435
      );
      Config var96 = this.register(var145);
      this.s = var96;
      Boolean var439 = false;
      BooleanConfig var146 = new BooleanConfig("SignText", "Prevents the text on signs from rendering", var439);
      Config var98 = this.register(var146);
      this.r = var98;
      Boolean var443 = false;
      BooleanConfig var147 = new BooleanConfig("FireEntities", "Prevents fire from rendering on entities", var443);
      Config var100 = this.register(var147);
      this.q = var100;
      Boolean var447 = true;
      BooleanConfig var148 = new BooleanConfig("Fireworks", "Prevents firework entities from rendering", var447);
      Config var102 = this.register(var148);
      this.p = var102;
      Boolean var451 = false;
      BooleanConfig var149 = new BooleanConfig("Totems", "Prevents totem pop overlay from rendering", var451);
      Config var104 = this.register(var149);
      this.o = var104;
      Boolean var455 = false;
      BooleanConfig var150 = new BooleanConfig("WorldBorder", "Prevents world border from rendering", var455);
      Config var106 = this.register(var150);
      this.n = var106;
      CLEARLIQUIDVISIONEnum var458 = CLEARLIQUIDVISIONEnum.OFF;
      CLEARLIQUIDVISIONEnum[] var518 = CLEARLIQUIDVISIONEnum.values();
      EnumConfig var151 = new EnumConfig<>("Fog", "Prevents fog from rendering in the world", var458, var518);
      Config var108 = this.register(var151);
      this.m = var108;
      Boolean var462 = false;
      BooleanConfig var152 = new BooleanConfig("Tridents", "Prevents tridents from rendering", var462);
      Config var110 = this.register(var152);
      this.l = var110;
      Boolean var466 = false;
      BooleanConfig var153 = new BooleanConfig("Bob", "Prevents items from bobbing when walking", var466);
      Config var112 = this.register(var153);
      this.k = var112;
      Boolean var470 = false;
      BooleanConfig var154 = new BooleanConfig("Scoreboard", "Disable rendering of the scoreboard", var470);
      Config var114 = this.register(var154);
      this.j = var114;
      Boolean var474 = true;
      BooleanConfig var155 = new BooleanConfig("GuiToast", "Prevents advancements from rendering", var474);
      Config var116 = this.register(var155);
      this.i = var116;
      Boolean var478 = false;
      BooleanConfig var156 = new BooleanConfig("TerrainScreen", "Prevents downloading terrain screen from rendering", var478);
      Config var118 = this.register(var156);
      this.h = var118;
      noRenderModule = this;
   }

   public static NoRender getNoRenderModule1687() {
      return noRenderModule;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var7 == var3) {
         Object var10 = this.config1.getValue();
         FASTREMOVEEnum var36 = FASTREMOVEEnum.REMOVE;
         if (var10 == var36) {
            for (Entity var6 : Lists.newArrayList(MINECRAFTCLIENT.world.getEntities())) {
               if (var6 instanceof ItemEntity) {
                  ClientWorld var24 = MINECRAFTCLIENT.world;
                  int var38 = var6.getId();
                  RemovalReason var4 = RemovalReason.DISCARDED;
                  var24.removeEntity(var38, var4);
               }
            }

            NoRender var25 = this;
            Config var26 = var25.h;
            Object var27 = var26.getValue();
            Boolean var28 = (Boolean)var27;
            boolean var29 = var28;
            if (!var29) {
               return;
            }
         } else {
            NoRender var40 = this;
            Config var41 = var40.h;
            Object var42 = var41.getValue();
            Boolean var43 = (Boolean)var42;
            boolean var44 = var43;
            if (!var44) {
               return;
            }
         }

         if (MINECRAFTCLIENT.currentScreen instanceof DownloadingTerrainScreen && !GodMode.getGodModeModule1266().isFlag87()) {
            MinecraftClient var35 = MINECRAFTCLIENT;
            Object var39 = null;
            var35.currentScreen = (Screen)var39;
         }
      }
   }

   @EventListener
   public void onGameRendererTiltViewWhenHurtEvent(GameRendererTiltViewWhenHurtEvent var1) {
      if (this.config9.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onArmorFeatureRendererRenderArmorEvent(ArmorFeatureRendererRenderArmorEvent var1) {
      if (this.config10.getValue() && var1.getLivingEntity372() instanceof PlayerEntity) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameOverlayRendererRenderFireOverlEvent2(InGameOverlayRendererRenderFireOverlEvent2 var1) {
      if (this.config13.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameHudRenderPortalOverlayEvent(InGameHudRenderPortalOverlayEvent var1) {
      if (this.config14.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameOverlayRendererRenderUnderwateEvent(InGameOverlayRendererRenderUnderwateEvent var1) {
      if (this.config15.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameOverlayRendererRenderFireOverlEvent(InGameOverlayRendererRenderFireOverlEvent var1) {
      if (this.config16.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameHudRenderSpyglassOverlayEvent(InGameHudRenderSpyglassOverlayEvent var1) {
      if (this.config17.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameHudRenderOverlayEvent2(InGameHudRenderOverlayEvent2 var1) {
      if (this.config18.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onBossBarHudRenderEvent(BossBarHudRenderEvent var1) {
      if (this.config19.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameHudRenderOverlayEvent(InGameHudRenderOverlayEvent var1) {
      if (this.y.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onGameRendererLerpNauseaEvent(GameRendererLerpNauseaEvent var1) {
      if (this.config20.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onBackgroundRendererOnGetFogModifierEvent(BackgroundRendererOnGetFogModifierEvent var1) {
      if (this.z.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onChunkSkyLightProviderRecalculateLeveEvent(ChunkSkyLightProviderRecalculateLeveEvent var1) {
      if (this.x.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onWitherSkullEntityRendererRenderEvent(WitherSkullEntityRendererRenderEvent var1) {
      if (this.w.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onItemFrameEntityRendererRedirectIsEmpEvent(ItemFrameEntityRendererRedirectIsEmpEvent var1) {
      if (this.v.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onEnchantingTableBlockEntityRendererReEvent(EnchantingTableBlockEntityRendererReEvent var1) {
      if (this.s.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onWorldRenderer2RenderEntityEvent(WorldRenderer2RenderEntityEvent var1) {
      Entity var6 = var1.getEntity350();
      if (this.method576(var6)) {
         var1.cancel();
      }
   }

   @EventListener
   public void onSignBlockEntityRendererRenderTextEvent(SignBlockEntityRendererRenderTextEvent var1) {
      if (this.r.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onFireworkRocketEntityRendererRenderEvent(FireworkRocketEntityRendererRenderEvent var1) {
      if (this.p.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onFireworkRocketEntityTickEvent(FireworkRocketEntityTickEvent var1) {
      if (this.p.getValue() && !((FireworkRocketEntityAccessor)(Object)var1.getFireworkRocketEntity375()).hookWasShotByEntity()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onGameRendererShowFloatingItemEvent(GameRendererShowFloatingItemEvent var1) {
      if (this.o.getValue()) {
         Item var9 = var1.getItem371();
         Item var3 = Items.TOTEM_OF_UNDYING;
         if (var9 == var3) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onWorldRenderer2RenderWorldBorderEvent(WorldRenderer2RenderWorldBorderEvent var1) {
      if (this.n.getValue()) {
         var1.cancel();
      }
   }

   @EventListener(priority = -2147483648)
   public void onBackgroundRendererApplyFogEvent(BackgroundRendererApplyFogEvent var1) {
      Object var6 = this.m.getValue();
      CLEARLIQUIDVISIONEnum var3 = CLEARLIQUIDVISIONEnum.LIQUID_VISION;
      if (var6 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
            TagKey var21 = FluidTags.LAVA;
            if (var10.isSubmergedIn(var21)) {
               var1.cancel();
               float var31 = var1.method137() * 4.0F;
               var1.setValue358(var31);
               float var34 = var1.method137() * 4.25F;
               var1.setValue364(var34);
               return;
            }
         }

         NoRender var12 = this;
         Config var13 = var12.m;
         Object var14 = var13.getValue();
         CLEARLIQUIDVISIONEnum var22 = CLEARLIQUIDVISIONEnum.CLEAR;
         if (var14 != var22) {
            return;
         }
      } else {
         NoRender var35 = this;
         Config var36 = var35.m;
         Object var37 = var36.getValue();
         CLEARLIQUIDVISIONEnum var38 = CLEARLIQUIDVISIONEnum.CLEAR;
         if (var37 != var38) {
            return;
         }
      }

      var1.cancel();
      float var25 = var1.method137() * 4.0F;
      var1.setValue358(var25);
      float var28 = var1.method137() * 4.25F;
      var1.setValue364(var28);
   }

   @EventListener
   public void onItemEntityRendererRenderEvent(ItemEntityRendererRenderEvent var1) {
      Object var5 = this.config1.getValue();
      FASTREMOVEEnum var3 = FASTREMOVEEnum.HIDE;
      if (var5 == var3) {
         var1.cancel();
      }
   }

   @EventListener
   public void onToastManagerDrawEvent(ToastManagerDrawEvent var1) {
      if (this.i.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onEntityDoesRenderOnFireEvent(EntityDoesRenderOnFireEvent var1) {
      if (this.q.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onItemEntityTickEvent(ItemEntityTickEvent var1) {
      Object var5 = this.config1.getValue();
      FASTREMOVEEnum var3 = FASTREMOVEEnum.OFF;
      if (var5 != var3) {
         var1.cancel();
      }
   }

   public boolean method576(Entity var1) {
      boolean var13;
      if (this.u.getValue()) {
         List var11 = this.t.getValue();
         EntityType var14 = var1.getType();
         if (var11.contains(var14)) {
            var13 = true;
         } else {
            var13 = false;
         }
      } else {
         var13 = false;
      }

      return var13;
   }
}
