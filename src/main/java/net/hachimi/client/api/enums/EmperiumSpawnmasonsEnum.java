package net.hachimi.client.api.enums;

public enum EmperiumSpawnmasonsEnum {
   Emperium,
   Spawnmasons,
   Hachimi,
   Mio,
   Nightly("Mionightly"),
   Future,
   Cool,
   Cape,
   Chicken,
   Duck,
   Galaxy,
   Akatsuki,
   Lunar,
   OF,
   Moon,
   Enderman,
   Panda,
   Scenery,
   Heart,
   Purple,
   Sad,
   Shawchi,
   Sunset,
   Steam,
   Sun,
   Reimu,
   Uwu,
   Vape,
   Sad_two,
   Black,
   Pepsi,
   Tetris,
   Cape15thAnniversary("15th Anniversary", "15th_anniversary"),
   Bacon("Bacon", "bacon"),
   Birthday("Birthday", "birthday"),
   Blueprint("Blueprint", "blueprint"),
   Builder("Builder", "builder"),
   Cheapsh0tS("Cheapsh0t S", "cheapsh0t_s"),
   CherryBlossom("Cherry Blossom", "cherry_blossom"),
   Cobalt("Cobalt", "cobalt"),
   Common("Common", "common"),
   Copper("Copper", "copper"),
   Crafter("Crafter", "crafter"),
   Db("Db", "db"),
   FollowerS("Follower S", "follower_s"),
   FounderS("Founder S", "founder_s"),
   Hero("Hero", "hero"),
   Home("Home", "home"),
   Mcc15thYear("Mcc 15th Year", "mcc_15th_year"),
   Menace("Menace", "menace"),
   Migrator("Migrator", "migrator"),
   MillionthCustomer("Millionth Customer", "millionth_customer"),
   Minecon2011("Minecon 2011", "minecon_2011"),
   Minecon2012("Minecon 2012", "minecon_2012"),
   Minecon2013("Minecon 2013", "minecon_2013"),
   Minecon2015("Minecon 2015", "minecon_2015"),
   Minecon2016("Minecon 2016", "minecon_2016"),
   MinecraftExperience("Minecraft Experience", "minecraft_experience"),
   Moderator("Moderator", "moderator"),
   MojangClassic("Mojang Classic", "mojang_classic"),
   MojangOffice("Mojang Office", "mojang_office"),
   MojangStudios("Mojang Studios", "mojang_studios"),
   Mojang("Mojang", "mojang"),
   MoonlightTrail("Moonlight Trail", "moonlight_trail"),
   Oxeye("Oxeye", "oxeye"),
   Pan("Pan", "pan"),
   Prismarine("Prismarine", "prismarine"),
   PurpleHeart("Purple Heart", "purple_heart"),
   RealmsMapmaker("Realms Mapmaker", "realms_mapmaker"),
   ScrollsChampion("Scrolls Champion", "scrolls_champion"),
   Snowman("Snowman", "snowman"),
   Spade("Spade", "spade"),
   TranslatorChinese("Translator Chinese", "translator_chinese"),
   Translator("Translator", "translator"),
   Turtle("Turtle", "turtle"),
   Twisted("Twisted", "twisted"),
   Valentine("Valentine", "valentine"),
   Vanilla("Vanilla", "vanilla"),
   Yearn("Yearn", "yearn"),
   ZombieHorse("Zombie Horse", "zombie_horse"),
   OFF;

   private final String string;
   private final String string1;

   EmperiumSpawnmasonsEnum(String var3, String var4) {
      this.string = var3;
      this.string1 = var4;
   }

   EmperiumSpawnmasonsEnum(String var3) {
      this.string = var3;
      this.string1 = this.name().toLowerCase();
   }

   EmperiumSpawnmasonsEnum() {
      this.string = this.name();
      this.string1 = this.name().toLowerCase();
   }

   public String getString795() {
      return this.string1;
   }

   @Override
   public String toString() {
      return this.string;
   }
}
