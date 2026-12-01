package net.hachimi.client.util;


import java.nio.ByteBuffer;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Base64.Encoder;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class SHA256Helper {
   private static final String STRING = "";
   private static final String STRING1 = "";

   private SHA256Helper() {
   }

   public static String method2021(String var0) {
      try {
         Cipher var7 = Cipher.getInstance("AES/CBC/PKCS5Padding");
         MessageDigest var16 = MessageDigest.getInstance("SHA-256");
         Charset var40 = StandardCharsets.UTF_8;
         byte[] var32 = "liyiwocaonimanimadabirenrenchazuochachayouchachachadenimabikaihuanimadabi".getBytes(var40);
         byte[] var8 = Arrays.copyOf(var16.digest(var32), 16);
         byte[] var41 = var8;
         SecretKeySpec var19 = new SecretKeySpec(var41, "AES");
         SecretKeySpec var9 = var19;
         byte[] var43 = new byte[16];
         IvParameterSpec var20 = new IvParameterSpec(var43);
         IvParameterSpec var10 = var20;
         Cipher var21 = var7;
         SecretKeySpec var44 = var9;
         IvParameterSpec var48 = var10;
         var21.init(1, var44, var48);
         Cipher var22 = var7;
         Charset var45 = StandardCharsets.UTF_8;
         byte[] var36 = var0.getBytes(var45);
         byte[] var11 = var22.doFinal(var36);
         Encoder var24 = Base64.getEncoder();
         byte[] var37 = var11;
         return "#version 150//HachimiShader" + var24.encodeToString(var37);
      } catch (Exception var50) {
         return var0;
      }
   }

   public static void method2022(int var0, List<String> var1, CallbackInfo var2) {
      StringBuilder sb = new StringBuilder();
      for (String s : var1) {
         sb.append(s);
      }
      String full = sb.toString();
      int idx = full.indexOf("//HachimiShader");
      if (idx == -1) {
         return;
      }
      var2.cancel();
      try {
         Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
         byte[] digest = MessageDigest.getInstance("SHA-256")
            .digest("liyiwocaonimanimadabirenrenchazuochachayouchachachadenimabikaihuanimadabi".getBytes(StandardCharsets.UTF_8));
         cipher.init(2, new SecretKeySpec(Arrays.copyOf(digest, 16), "AES"), new IvParameterSpec(new byte[16]));
         byte[] decoded = cipher.doFinal(Base64.getDecoder().decode(full.substring(idx + "//HachimiShader".length()).trim()));
         ByteBuffer buf = MemoryUtil.memAlloc(decoded.length + 1);
         try {
            buf.put(decoded);
            buf.put((byte) 0);
            buf.flip();
            try (MemoryStack stack = MemoryStack.stackPush()) {
               PointerBuffer ptr = stack.mallocPointer(1);
               ptr.put(buf);
               GL20C.nglShaderSource(var0, 1, ptr.address0(), 0L);
            }
         } finally {
            MemoryUtil.memFree(buf);
         }
      } catch (Exception ignored) {
      }
   }
}
