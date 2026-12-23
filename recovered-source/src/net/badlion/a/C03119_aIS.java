/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02744_aBO
public class C03119_aIS {
    private static final Logger LOGGER = LogManager.getLogger(C03119_aIS.class);
    public transient UUID uuid;
    public String name = "Unknown";
    public String profileId;
    public N04113_k generalStats = new N04113_k();
    public N04128_z playerStats = new N04128_z();
    public N04126_x playerSkills = new N04126_x();
    public N04111_i dungeonStats = new N04111_i();
    public N04099_A slayerStats = new N04099_A();
    public N04121_s overallStats = new N04121_s();
    public N04115_m inventoryStats = new N04115_m();
    public N04107_e collectionStats = new N04107_e();
    public N04124_v petsStats = new N04124_v();
    public N04108_f crimsonIsleStats = new N04108_f();
    public N04100_B thaumaturgyStats = new N04100_B();
    public N04104_b bestiaryStats = new N04104_b();
    public N04117_o levelingStats = new N04117_o();
    public N04119_q miningStats = new N04119_q();
    public List<String> missingData = new ArrayList<String>();

    @C02744_aBO
    public static class N04119_q {
        public N04125_w heartOfTheMountain = new N04125_w();
        public double mithrilPowder = 0.0;
        public double totalMithrilPowder = 0.0;
        public double gemstonePowder = 0.0;
        public double totalGemstonePowder = 0.0;
        public double glacitePowder = 0.0;
        public double totalGlacitePowder = 0.0;
        public Map<String, Object> treePerks = new LinkedHashMap<String, Object>();
        public JsonObject crystals = new JsonObject();
        public long nucleusRuns = 0L;
    }

    @C02744_aBO
    public static class N04117_o {
        public long totalExperience = 0L;
        public long totalLevel = 0L;
        public long highestPetScore = 0L;
        public long miningFiestaOresMined = 0L;
        public long fishingFestivalSharksKilled = 0L;
        public LinkedHashMap<String, Long> tasks = new LinkedHashMap();
    }

    @C02744_aBO
    public static class N04103_a {
        public String name = "";
        public long level = 0L;
        public long totalKills = 0L;
        public long killsToNextLevel = 0L;
        public double progress = 0.0;
    }

    @C02744_aBO
    public static class N04104_b {
        public long totalLevel = 0L;
        public long milestone = 0L;
        public Map<String, List<N04103_a>> entries = new LinkedHashMap<String, List<N04103_a>>();
    }

    @C02744_aBO
    public static class N04102_D {
        public double health = 0.0;
        public double defense = 0.0;
        public double walkSpeed = 0.0;
        public double strength = 0.0;
        public double criticalDamage = 0.0;
        public double criticalChance = 0.0;
        public double attackSpeed = 0.0;
        public double intelligence = 0.0;
    }

    @C02744_aBO
    public static class N04100_B {
        public String selectedPower = null;
        public int bagUpgradesPurchased = 0;
        public Map<String, Boolean> unlockedPowers = new HashMap<String, Boolean>();
        public List<N04102_D> tuning = new ArrayList<N04102_D>();
    }

    @C02744_aBO
    public static class N04101_C {
        public int bronzeCount = 0;
        public int silverCount = 0;
        public int goldCount = 0;
        public int diamondCount = 0;
    }

    @C02744_aBO
    public static class N04116_n {
        public int basicCompletions = 0;
        public int hotCompletions = 0;
        public int burningCompletions = 0;
        public int fieryCompletions = 0;
        public int infernalCompletions = 0;
    }

    @C02744_aBO
    public static class N04109_g {
        public int forcePoints = 0;
        public int staminaPoints = 0;
        public int masteryPoints = 0;
        public int disciplinePoints = 0;
        public int swiftnessPoints = 0;
        public int controlPoints = 0;
        public int tenacityPoints = 0;
    }

    @C02744_aBO
    public static class N04108_f {
        public String selectedFaction = null;
        public double magesReputation = 0.0;
        public double barbarianReputation = 0.0;
        public N04109_g dojoStats = new N04109_g();
        public N04116_n kuudraStats = new N04116_n();
        public Map<String, N04101_C> trophyFish = new HashMap<String, N04101_C>();
        public long bladeSoulKills = 0L;
        public long mageOutlawKills = 0L;
        public long barbarianDukeKills = 0L;
        public long magmaBossKills = 0L;
        public long ashfangKills = 0L;
    }

    @C02744_aBO
    public static class N04123_u {
        public String display = "";
        public String name = "";
        public String lore = "";
        public String texture = "";
        public boolean active = false;
        public int rarity = 0;
        public int level = 0;
        public double nextLevelProgress = 0.0;
        public double maxLevelProgress = 0.0;
        public double totalExperience = 0.0;
        public double currentLevelExperience = 0.0;
        public double requiredLevelExperience = 0.0;
        public double requiredMaxExperience = 0.0;
    }

    @C02744_aBO
    public static class N04124_v {
        public List<N04123_u> pets = new ArrayList<N04123_u>();
    }

    @C02744_aBO
    public static class N04120_r {
        public String skin = "";
        public String name = "";
        public int level = 0;
        public double progress = 0.0;
        public boolean maxed = false;
    }

    @C02744_aBO
    public static class N04105_c {
        public String item = "";
        public long amount = 0L;
        public int level = 0;
        public double progress = 0.0;
        public boolean maxed = false;
    }

    @C02744_aBO
    public static class N04106_d {
        public String name = "";
        public String item = "";
        public List<N04105_c> collections = new ArrayList<N04105_c>();
        public List<N04120_r> minions = new ArrayList<N04120_r>();
    }

    @C02744_aBO
    public static class N04107_e {
        public List<N04106_d> categories = new ArrayList<N04106_d>();
    }

    @C02744_aBO
    public static class N04122_t {
        public Map<Integer, N04114_l> inventories = new HashMap<Integer, N04114_l>();

        public N04122_t(N04114_l n04114_l) {
            this.inventories.put(0, n04114_l);
        }

        public N04122_t() {
        }
    }

    @C02744_aBO
    public static class N04114_l {
        public String data = "H4sIAAAAAAAAAONiYOBkYMxkAAMAxgK6Gw0AAAA=";
        private transient boolean parsed = false;
        private transient C02425_VO nbt;

        public C02425_VO bzD() {
            if (this.parsed) {
                return this.nbt;
            }
            try {
                this.nbt = C05125_db.minecraft.Vq().f(new ByteArrayInputStream(Base64.decodeBase64((String)this.data)));
            }
            catch (IOException iOException) {
                LOGGER.warn("Failed to parse inventory info: " + iOException.getMessage());
            }
            this.parsed = true;
            return this.nbt;
        }
    }

    @C02744_aBO
    public static class N04115_m {
        public N04114_l inventory = new N04114_l();
        public N04114_l equipment = new N04114_l();
        public N04114_l enderChest = new N04114_l();
        public N04114_l accessory = new N04114_l();
        public N04114_l wardrobe = new N04114_l();
        public N04114_l fishingBag = new N04114_l();
        public N04114_l potionBag = new N04114_l();
        public N04114_l weapons = new N04114_l();
        public N04114_l rods = new N04114_l();
        public N04114_l armor = new N04114_l();
        public List<N04114_l> backpacks = new ArrayList<N04114_l>();
        public int arrows = 0;
        public int greenCandies = 0;
        public int purpleCandies = 0;
        public Map<String, Integer> arrowTypes = new HashMap<String, Integer>();
    }

    @C02744_aBO
    public static class N04121_s {
        public double bankBalance = 0.0;
        public double coinPurse = 0.0;
        public int fairySouls = 0;
        public double averageSkillLevel = 0.0;
        public double averageSlayerLevel = 0.0;
        public int auctionBids = 0;
        public double highestBid = 0.0;
        public int auctionsWon = 0;
        public int auctionsCreated = 0;
        public double goldSpent = 0.0;
        public double goldEarned = 0.0;
        public int oresMined = 0;
        public int seaCreaturesKilled = 0;
        public int itemsFished = 0;
        public int treasureFished = 0;
        public int largeTreasures = 0;
        public Map<String, Double> topKills = new LinkedHashMap<String, Double>();
        public Map<String, Double> topDeaths = new LinkedHashMap<String, Double>();
        public int jacobContests = 0;
        public int uniqueGoldMedals = 0;
        public int currentGold = 0;
        public int currentSilver = 0;
        public int currentBronze = 0;
        public Map<String, Integer> topCrops = new LinkedHashMap<String, Integer>();
    }

    @C02744_aBO
    public static class N04099_A {
        public List<Integer> zombieSlayerExperienceTable = new ArrayList<Integer>();
        public List<Integer> spiderSlayerExperienceTable = new ArrayList<Integer>();
        public List<Integer> svenSlayerExperienceTable = new ArrayList<Integer>();
        public int zombieKilled1 = 0;
        public int zombieKilled2 = 0;
        public int zombieKilled3 = 0;
        public int zombieKilled4 = 0;
        public int zombieKilled5 = 0;
        public int spiderKilled1 = 0;
        public int spiderKilled2 = 0;
        public int spiderKilled3 = 0;
        public int spiderKilled4 = 0;
        public int wolfKilled1 = 0;
        public int wolfKilled2 = 0;
        public int wolfKilled3 = 0;
        public int wolfKilled4 = 0;
        public int endermanKilled1 = 0;
        public int endermanKilled2 = 0;
        public int endermanKilled3 = 0;
        public int endermanKilled4 = 0;
        public int blazeKilled1 = 0;
        public int blazeKilled2 = 0;
        public int blazeKilled3 = 0;
        public int blazeKilled4 = 0;
    }

    @C02744_aBO
    public static class N04110_h
    extends N04125_w {
        public boolean selected = false;
    }

    @C02744_aBO
    public static class N04112_j {
        public int bestTime = 0;
        public int bestSTime = 0;
        public int bestSSTime = 0;
    }

    @C02744_aBO
    public static class N04111_i {
        public List<Integer> catacombsExperienceTable = new ArrayList<Integer>();
        public int totalRuns = 0;
        public int totalHighRuns = 0;
        public int totalSecrets = 0;
        public double secretsPerRun = 0.0;
        public int totalMobKills = 0;
        public N04112_j[] floorStats = new N04112_j[]{new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j(), new N04112_j()};
        public int bonzoKills = 0;
        public int scarfKills = 0;
        public int professorKills = 0;
        public int thornKills = 0;
        public int lividKills = 0;
        public int sadanKills = 0;
        public int necronKills = 0;
        public int bonzoMKills = 0;
        public int scarfMKills = 0;
        public int professorMKills = 0;
        public int thornMKills = 0;
        public int lividMKills = 0;
        public int sadanMKills = 0;
        public int necronMKills = 0;
        public N04110_h healer = new N04110_h();
        public N04110_h mage = new N04110_h();
        public N04110_h berserk = new N04110_h();
        public N04110_h archer = new N04110_h();
        public N04110_h tank = new N04110_h();
    }

    @C02744_aBO
    public static class N04125_w {
        public int level = 0;
        public double expPercent = 0.0;
        public double currentExperience = 0.0;
        public double requiredExperience = 0.0;
        public double totalExperience = 0.0;
        public boolean maxed = false;
    }

    @C02744_aBO
    public static class N04126_x {
        public N04125_w runecrafting = new N04125_w();
        public N04125_w combat = new N04125_w();
        public N04125_w mining = new N04125_w();
        public N04125_w alchemy = new N04125_w();
        public N04125_w farming = new N04125_w();
        public N04125_w taming = new N04125_w();
        public N04125_w enchanting = new N04125_w();
        public N04125_w fishing = new N04125_w();
        public N04125_w foraging = new N04125_w();
        public N04125_w carpentry = new N04125_w();
        public N04125_w social = new N04125_w();
        public N04125_w catacombs = new N04125_w();
        public N04125_w zombieSlayer = new N04125_w();
        public N04125_w spiderSlayer = new N04125_w();
        public N04125_w wolfSlayer = new N04125_w();
        public N04125_w endermanSlayer = new N04125_w();
        public N04125_w blazeSlayer = new N04125_w();
    }

    @C02744_aBO
    public static class N04127_y {
        public final float base;
        public float passive = 0.0f;
        public float bonus = 0.0f;
        public float limit = 0.0f;
        public float total = 0.0f;

        public N04127_y(float f2) {
            this.base = f2;
        }
    }

    @C02744_aBO
    public static class N04118_p {
        public int total = 0;
        public int common = 0;
        public int uncommon = 0;
        public int rare = 0;
        public int epic = 0;
        public int legendary = 0;
        public int mythic = 0;
        public int special = 0;
        public int riftPrism = 0;
    }

    @C02744_aBO
    public static class N04128_z {
        public N04127_y health = new N04127_y(100.0f);
        public N04127_y defense = new N04127_y(0.0f);
        public N04127_y strength = new N04127_y(0.0f);
        public N04127_y speed = new N04127_y(100.0f);
        public N04127_y critChance = new N04127_y(30.0f);
        public N04127_y critDamage = new N04127_y(50.0f);
        public N04127_y attackSpeed = new N04127_y(0.0f);
        public N04127_y intelligence = new N04127_y(0.0f);
        public N04127_y seaCreatureChance = new N04127_y(20.0f);
        public N04127_y magicFind = new N04127_y(0.0f);
        public N04127_y petLuck = new N04127_y(0.0f);
        public N04127_y ferocity = new N04127_y(0.0f);
        public N04127_y abilityDamage = new N04127_y(0.0f);
        public N04118_p magicalPower = new N04118_p();
        public double soulflow = 0.0;
    }

    @C02744_aBO
    public static class N04113_k {
        public boolean online = false;
        public long lastLogin = 0L;
        public long lastLogout = 0L;
        public String location = null;
        public double lowestBinNetWorth = 0.0;
        public double averageNetWorth = 0.0;
        public double skyhelperAverageNetworth = 0.0;
        public double skyhelperAverageUnsoulboundedNetworth = 0.0;
        public double skyhelperLowestBinNetworth = 0.0;
        public double skyhelperLowestBinUnsoulboundedNetworth = 0.0;
        public double skyhelperSkyhelperNetworth = 0.0;
        public double skyhelperSkyhelperUnsoulboundedNetworth = 0.0;
    }
}

