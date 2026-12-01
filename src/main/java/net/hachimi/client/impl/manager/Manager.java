package net.hachimi.client.impl.manager;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.config.file.KitsConfigFile;
import net.hachimi.client.util.Helper4;

public class Manager {
   private final List<Helper4> list;
   private Helper4 helper4;
   private KitsConfigFile kitsConfigFile;

   public Manager() {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.list = var2;
      Object var5 = null;
      this.helper4 = (Helper4)var5;
   }

   public void setValue548(Path var1) {
      KitsConfigFile var3 = new KitsConfigFile(var1, this);
      this.kitsConfigFile = var3;
      this.kitsConfigFile.load();
   }

   public void setValue549(Helper4 var1) {
      boolean var5 = this.list.add(var1);
   }

   public void execute550() {
      this.list.clear();
      Object var2 = null;
      this.helper4 = (Helper4)var2;
   }

   public void setValue551(String var1) {
      boolean var5 = this.list.removeIf(var1x -> var1x.string.equalsIgnoreCase(var1));
   }

   public Helper4 method552(String var1) {
      Optional var7 = this.list.stream().filter(var1x -> var1x.string.equalsIgnoreCase(var1)).findFirst();
      Object var11 = null;
      return (Helper4)var7.orElse(var11);
   }

   public boolean method553(String var1) {
      Helper4 var4 = this.method552(var1);
      if (var4 != null) {
         Helper4 var10 = var4;
         this.setValue554(var10);
         return true;
      } else {
         return false;
      }
   }

   public void setValue554(Helper4 var1) {
      this.helper4 = var1;
   }

   public Helper4 getHelper4555() {
      return this.helper4;
   }

   public List<Helper4> getList556() {
      return this.list;
   }

   public void execute557() {
      if (this.kitsConfigFile != null) {
         this.kitsConfigFile.save();
      }
   }
}
