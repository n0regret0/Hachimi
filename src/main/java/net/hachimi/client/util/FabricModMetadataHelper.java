package net.hachimi.client.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.fabric.api.resource.ModResourcePack;
import net.fabricmc.fabric.impl.resource.loader.ModNioResourcePack;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackInfo;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourcePack.ResultConsumer;
import net.minecraft.resource.metadata.ResourceMetadataReader;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public class FabricModMetadataHelper implements ResourcePack, ModResourcePack {
   public static final Set<String> SET;
   private final ModNioResourcePack modNioResourcePack;

   public FabricModMetadataHelper(ModNioResourcePack var1) {
      this.modNioResourcePack = var1;
   }

   @Nullable
   @Override
   public InputSupplier<InputStream> openRoot(String... var1) {
      return this.modNioResourcePack.openRoot(var1);
   }

   @Nullable
   @Override
   public InputSupplier<InputStream> open(ResourceType var1, Identifier var2) {
      Object[] var22 = new Object[1];
      String var26 = var2.getPath();
      var22[0] = var26;
      String var23 = String.format("assets/hachimiclient/%s", var22);
      InputStream var9 = (InputStream)this.method2061(var23);
      return var9 != null ? () -> var9 : this.modNioResourcePack.open(var1, var2);
   }

   private Object method2061(String var1) {
      InputStream var6 = this.getClass().getClassLoader().getResourceAsStream(var1);
      if (var6 == null) {
         if (var1.startsWith("assets/")) {
            ClassLoader var15 = this.getClass().getClassLoader();
            String var28 = var1.substring(7);
            var6 = var15.getResourceAsStream(var28);
         }

         if (var6 == null && !var1.startsWith("/")) {
            ClassLoader var22 = this.getClass().getClassLoader();
            String var32 = "/" + var1;
            var6 = var22.getResourceAsStream(var32);
         }
      }

      return var6;
   }

   @Override
   public void findResources(ResourceType var1, String var2, String var3, ResultConsumer var4) {
      if (var3.equals("sounds")) {
         for (String var12 : SET) {
            Object[] var40 = new Object[1];
            String var9 = var12;
            var40[0] = var9;
            String var41 = String.format("assets/hachimiclient/sounds/%s", var40);
            InputStream var14 = (InputStream)this.method2061(var41);
            if (var14 != null) {
               Object[] var52 = new Object[1];
               String var10 = var12;
               var52[0] = var10;
               String var45 = String.format("sounds/%s", var52);
               Identifier var46 = Identifier.of("hachimi", var45);
               var4.accept(var46, () -> var14);
            }
         }

         FabricModMetadataHelper var61 = this;
         ModNioResourcePack var62 = var61.modNioResourcePack;
         ResourceType var63 = var1;
         String var64 = var2;
         String var65 = var3;
         ResultConsumer var66 = var4;
         var62.findResources(var63, var64, var65, var66);
      } else {
         FabricModMetadataHelper var35 = this;
         ModNioResourcePack var36 = var35.modNioResourcePack;
         ResourceType var47 = var1;
         String var55 = var2;
         String var58 = var3;
         ResultConsumer var60 = var4;
         var36.findResources(var47, var55, var58, var60);
      }
   }

   @Override
   public Set<String> getNamespaces(ResourceType var1) {
      return this.modNioResourcePack.getNamespaces(var1);
   }

   @Nullable
   @Override
   public <T> T parseMetadata(ResourceMetadataReader<T> var1) throws IOException {
      return this.modNioResourcePack.parseMetadata(var1);
   }

   @Override
   public ResourcePackInfo getInfo() {
      return this.modNioResourcePack.getInfo();
   }

   @Override
   public ModMetadata getFabricModMetadata() {
      return this.modNioResourcePack.getFabricModMetadata();
   }

   @Override
   public ModResourcePack createOverlay(String var1) {
      return this.modNioResourcePack.createOverlay(var1);
   }

   @Override
   public void close() {
      this.modNioResourcePack.close();
   }

   static {
      HashSet var0 = new HashSet();
      SET = var0;
   }
}
