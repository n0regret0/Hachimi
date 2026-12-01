package net.hachimi.client.util;

public class MessageHelper extends Exception {
   private final String string;

   public MessageHelper(String var1) {
      this.string = var1;
   }

   @Override
   public String getMessage() {
      return this.string;
   }
}
