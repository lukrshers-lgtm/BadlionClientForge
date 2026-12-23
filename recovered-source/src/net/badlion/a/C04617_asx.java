/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04447_apm;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04618_asy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum C04617_asx {
    NONE("None"),
    ISLAND("Your Island"),
    THE_GARDEN("The Garden"),
    GUEST_ISLAND("'s Island", true),
    ARCHERY_RANGE("Archery Range"),
    AUCTION_HOUSE("Auction House"),
    BANK("Bank"),
    BAZAAR("Bazaar Alley"),
    BLACKSMITH("Blacksmith"),
    CANVAS_ROOM("Canvas Room"),
    COAL_MINE("Coal Mine"),
    COLOSSEUM("Colosseum"),
    COLOSSEUM_ARENA("Colosseum Arena"),
    COMMUNITY_CENTER("Community Center"),
    DUEL_ZONE("Duel Zone"),
    FARM("Farm"),
    FARMHOUSE("Farmhouse"),
    FASHION_SHOP("Fashion Shop"),
    FISHERMANS_HUT("Fisherman's Hut"),
    FLOWER_HOUSE("Flower House"),
    FOREST("Forest"),
    GRAVEYARD("Graveyard"),
    HEXATORUM("Hexatorum"),
    UNINCORPORATED("Unincorporated"),
    LIBRARY("Library"),
    MOUNTAIN("Mountain"),
    MUSEUM("Museum"),
    PLAYER_MUSEUM("'s Museum", true),
    REGALIA_ROOM("Regalia Room"),
    RUINS("Ruins"),
    SHENS_AUCTION("Shen's Auction"),
    TAVERN("Tavern"),
    VILLAGE("Village"),
    WILDERNESS("Wilderness"),
    WIZARD_TOWER("Wizard Tower"),
    THAUMATURGIST("Thaumaturgist"),
    WEAPONSMITH("Weaponsmith"),
    ARTISTS_ABODE("Artist's Abode"),
    FISHING_OUTPOST("Fishing Outpost"),
    BIRCH_PARK("Birch Park"),
    SPRUCE_WOODS("Spruce Woods"),
    SAVANNA_WOODLAND("Savanna Woodland"),
    DARK_THICKET("Dark Thicket"),
    JUNGLE_ISLAND("Jungle Island"),
    MELODYS_PLATEAU("Melody's Plateau"),
    GOLD_MINE("Gold Mine"),
    DEEP_CAVERNS("Deep Caverns"),
    GUNPOWDER_MINES("Gunpowder Mines"),
    LAPIS_QUARRY("Lapis Quarry"),
    PIGMAN_DEN("Pigmen's Den"),
    SLIMEHILL("Slimehill"),
    DIAMOND_RESERVE("Diamond Reserve"),
    OBSIDIAN_SANCTUARY("Obsidian Sanctuary"),
    DWARVEN_MINES("Dwarven Mines"),
    THE_LIFT("The Lift"),
    THE_FORGE("The Forge"),
    FORGE_BASIN("Forge Basin"),
    PALACE_BRIDGE("Palace Bridge"),
    ROYAL_PALACE("Royal Palace"),
    ARISTOCRAT_PASSAGE("Aristocrat Passage"),
    HANGING_COURT("Hanging Court"),
    DIVANS_GATEWAY("Divan's Gateway"),
    FAR_RESERVE("Far Reserve"),
    GOBLIN_BURROWS("Goblin Burrows"),
    MINERS_GUILD("Miner's Guild"),
    GREAT_ICE_WALL("Great Ice Wall"),
    THE_MIST("The Mist"),
    C_AND_C_MINECARTS_CO("CC Minecarts Co."),
    GRAND_LIBRARY("Grand Library"),
    BARRACKS_OF_HEROES("Barracks of Heroes"),
    DWARVEN_VILLAGE("Dwarven Village"),
    DWARVEN_TAVERN("Dwarven Tavern"),
    ROYAL_QUARTERS("Royal Quarters"),
    LAVA_SPRINGS("Lava Springs"),
    CLIFFSIDE_VEINS("Cliffside Veins"),
    RAMPARTS_QUARRY("Rampart's Quarry"),
    UPPER_MINES("Upper Mines"),
    ROYAL_MINES("Royal Mines"),
    GATES_TO_MINES("Gates to the Mines"),
    JUNGLE("Jungle"),
    JUNGLE_TEMPLE("Jungle Temple"),
    MITHRIL_DEPOSITS("Mithril Deposits"),
    MINES_OF_DIVAN("Mines of Divan"),
    GOBLIN_HOLDOUT("Goblin Holdout"),
    GOBLIN_QUEEN_DEN("Goblin Queen's Den"),
    PRECURSOR_REMNANTS("Precursor Remnants"),
    LOST_PRECURSOR_CITY("Lost Precursor City"),
    CRYSTAL_NUCLEUS("Crystal Nucleus"),
    MAGMA_FIELDS("Magma Fields"),
    KHAZAD_DUM("Khazaddm"),
    FAIRY_GROTTO("Fairy Grotto"),
    DRAGONS_LAIR("Dragon's Lair"),
    CRYSTAL_HOLLOWS("Crystal Hollows"),
    GLACITE_TUNNELS("Glacite Tunnels"),
    GLACITE_LAKE("Great Glacite Lake"),
    DWARVEN_BASE_CAMP("Dwarven Base Camp"),
    GLACITE_MINESHAFT("Glacite Mineshafts"),
    THE_BARN("The Barn"),
    MUSHROOM_DESERT("Mushroom Desert"),
    DESERT_SETTLEMENT("Desert Settlement"),
    OASIS("Oasis"),
    TREASURE_HUNTER_CAMP("Treasure Hunter Camp"),
    MUSHROOM_GORGE("Mushroom Gorge"),
    GLOWING_MUSHROOM_CAVE("Glowing Mushroom Cave"),
    OVERGROWN_MUSHROOM_CAVE("Overgrown Mushroom Cave"),
    JAKES_HOUSE("Jake's House"),
    DESERT_MOUNTAINS("Desert Mountains"),
    SHEPHERDS_KEEP("Shepherds Keep"),
    TRAPPERS_DEN("Trappers Den"),
    SPIDERS_DEN("Spider's Den"),
    ARACHNES_BURROW("Arachne's Burrow"),
    ARACHNES_SANCTUARY("Arachne's Sanctuary"),
    GRANDMAS_HOUSE("Grandma's House"),
    ARCHAEOLOGISTS_CAMP("Archaeologist's Camp"),
    GRAVEL_MINE("Gravel Mines"),
    SPIDER_MOUND("Spider Mound"),
    BLAZING_FORTRESS("Blazing Fortress"),
    CRIMSON_ISLE("Crimson Isle"),
    STRONGHOLD("Stronghold"),
    CRIMSON_FIELDS("Crimson Fields"),
    BLAZING_VOLCANO("Blazing Volcano"),
    MYSTIC_MARSH("Mystic Marsh"),
    CRIMSON_COMMUNITY_CENTER("Community Center"),
    SCARLETON("Scarleton"),
    SCARLETON_BLACKSMITH("Scarleton Blacksmith"),
    SCARLETON_PLAZA("Scarleton Plaza"),
    SCARLETON_BANK("Scarleton Bank"),
    SCARLETON_MINION_SHOP("Scarleton Minion Shop"),
    SCARLETON_AUCTION_HOUSE("Scarleton Auction House"),
    SCARLETON_BAZAAR("Scarleton Bazaar"),
    THRONE_ROOM("Throne Room"),
    MAGE_COUNCIL("Mage Council"),
    CATHEDRAL("Cathedral"),
    IGRUPANS_HOUSE("Igrupan's House"),
    IGRUPANS_CHICKEN_COOP("Igrupan's Chicken Coop"),
    THE_WASTELAND("The Wasteland"),
    MAGE_OUTPOST("Mage Outpost"),
    DOJO("Dojo"),
    DOJO_ARENA("Dojo Arena"),
    DRAGONTAIL("Dragontail"),
    DRAGONTAIL_TOWNSQUARE("Dragontail Townsquare"),
    DRAGONTAIL_BAZAAR("Dragontail Bazaar"),
    DRAGONTAIL_AUCTION_HOUSE("Dragontail Auction Hous"),
    DRAGONTAIL_BANK("Dragontail Bank"),
    DRAGONTAIL_BLACKSMITH("Dragontail Blacksmith"),
    MINION_SHOP("Minion Shop"),
    THE_BASTION("The Bastion"),
    RUINS_OF_ASHFANG("Ruins of Ashfang"),
    BARBARIAN_OUTPOST("Barbarian Outpost"),
    BURNING_DESERT("Burning Desert"),
    CHIEFS_HUT("Chief's Hut"),
    FORGOTTEN_SKULL("Forgotten Skull"),
    THE_DUKEDOM("The Dukedom"),
    PLHLEGBLAST_POOL("Plhlegblast Pool"),
    MAGMA_CHAMBER("Magma Chamber"),
    ODGERS_HUT("Odger's Hut"),
    COURTYARD("Courtyard"),
    SMOLDERING_TOMB("Smoldering Tomb"),
    AURAS_LAB("Aura's Lab"),
    KUUDRAS_HOLLOW("Kuudra's Hollow"),
    THE_END("The End"),
    DRAGONS_NEST("Dragon's Nest"),
    VOID_SEPULTURE("Void Sepulture"),
    VOID_SLATE("Void Slate"),
    ZEALOT_BRUISER_HIDEOUT("Zealot Bruiser Hideout"),
    JERRY_POND("Jerry Pond"),
    JERRYS_WORKSHOP("Jerry's Workshop"),
    EINARYS_EMPORIUM("Einary's Emporium"),
    SHERRYS_SHOWROOM("Sherry's Showroom"),
    SUNKEN_JERRY_POND("Sunken Jerry Pond"),
    REFLECTIVE_POND("Reflective Pond"),
    MOUNT_JERRY("Mount Jerry"),
    GLACIAL_CAVE("Glacial Cave"),
    HOT_SPRINGS("Hot Springs"),
    TERRYS_SHACK("Terry's Shack"),
    GARYS_SHACK("Gary's Shack"),
    DUNGEON_HUB("Dungeon Hub"),
    DUNGEON("Dungeon"),
    OTHERSIDE("Rift Otherside"),
    WYLD_WOODS("Rift Wyld Woods"),
    RIFT_WIZARD_TOWER("Rift Wizard Tower"),
    RIFT_BASTION("Rift The Bastion"),
    ENIGMA_CRIB("Rift Enigma's Crib"),
    SHIFTED_TAVERN("Rift Shifted Tavern"),
    PUMPGROTTO("Rift Pumpgrotto"),
    BROKEN_CAGE("Rift Broken Cage"),
    RIFT_GALLERY_ENTRANCE("Rift Rift Gallery Entrance"),
    RIFT_GALLERY("Rift Rift Gallery"),
    BLACK_LAGOON("Rift Black Lagoon"),
    LAGOON_CAVE("Rift Lagoon Cave"),
    LAGOON_HUT("Rift Lagoon Hut"),
    LEECHES_LAIR("Rift Leeches Lair"),
    WEST_VILLAGE("Rift West Village"),
    MIRROR_VERSE("Rift Mirrorverse"),
    INFESTED_HOUSE("Rift Infested House"),
    CAKE_HOUSE("Rift Cake House"),
    DOLPHIN_TRAINER("Rift Dolphin Trainer"),
    RIFT_AROUND_COLOSSEUM("Rift Around Colosseum"),
    DREADFARM("Rift DreadFarm"),
    GREAT_BEANSTALK("Rift Great Beanstalk"),
    VILLAGE_PLAZA("Rift Village Plaza"),
    EMPTY_BANK("Rift Empty Bank"),
    BARRY_CENTER("Rift Barry Center"),
    BARRY_HQ("Rift Barry HQ"),
    TAYLORS("Rift Taylor's"),
    LONELY_TARRACE("Rift Lonely Terrace"),
    DEJA_VU_ALLEY("Rift Dj Vu Alley"),
    BARRIER_STREET("Rift Barrier Street"),
    HALF_EATEN_CAVE("Rift Half-Eaten Cave"),
    BOOK_IN_A_BOOK("Rift Book in a Book"),
    MURDER_HOUSE("Rift Murder House"),
    RIFT_YOUR_ISLAND("Rift Your Island"),
    LIVING_CAVE("Rift Living Cave"),
    LIVING_STILLNESS("Rift Living Stillness"),
    RIFT_COLOSSEUM("Rift Colosseum"),
    STILLGORE_CHATEAU("Rift Stillgore Chteau"),
    OUBLIETTE("Rift Oubliette"),
    PHOTON_PATHWAY("Rift Photon Pathway"),
    FAIRYLOSPHER_TOWER("Rift Fairylosopher Tower"),
    RIFT_MOUNTAINTOP("Rift The Mountaintop"),
    WIZARDMAN_BUREAU("Rift Wizardman Bureau"),
    TRIAL_GROUNDS("Rift Trial Grounds"),
    CONTINUUM("Rift Continuum"),
    TIME_CHAMBER("Rift Time Chamber"),
    TIME_TORN_ISLES("Rift TimeTorn Isles"),
    WALK_OF_FAME("Rift Walk of Fame"),
    ROSES_END("Rift Rose's End"),
    BACKWATER_BAYOU("Backwater Bayou"),
    TANGLEBURGS_PATH("Tangleburg's Path"),
    TANGLEBURG("Tangleburg"),
    EVERGREEN_PLATEAU("Evergreen Plateau"),
    NORTH_REACHES("North Reaches"),
    RED_HOUSE("Red House"),
    MURKWATER_LOCH("Murkwater Loch"),
    NORTH_WETLANDS("North Wetlands"),
    WYRMGROVE_TOMB("Wyrmgrove Tomb"),
    TOMB_FLOODWAY("Tomb Floodway"),
    SOUTH_WETLANDS("South Wetlands"),
    MOONGLADE_MARSH("Moonglade Marsh"),
    MOONGLADES_EDGE("Moonglade's Edge"),
    TRANQUIL_PASS("Tranquil Pass"),
    TRANQUILITY_SANCTUM("Tranquility Sanctum"),
    WESTBOUND_WETLANDS("Westbound Wetlands"),
    WEST_REACHES("West Reaches"),
    VERDANT_SUMMIT("Verdant Summit"),
    MURKWATER_OUTPOST("Murkwater Outpost"),
    SOUTH_REACHES("South Reaches"),
    MURKWATER_SHALLOWS("Murkwater Shallows"),
    MURKWATER_DEPTHS("Murkwater Depths"),
    ANCIENT_RUINS("Ancient Ruins"),
    FOREST_TEMPLE("Forest Temple"),
    DRIPTOAD_PASS("Driptoad Pass"),
    REEFGUARD_PASS("Reefguard Pass"),
    DROWNED_RELIQUARY("Drowned Reliquary"),
    KELPWOVEN_TUNNELS("Kelpwoven Tunnels"),
    JADE_DRAGONS_LAIR("Dragon's Lair");

    private static final Logger LOGGER;
    private static final Set<String> SKYBLOCK_NAMES;
    private static final Pattern SLAYER_SCOREBOARD_PATTERN;
    public static final Pattern ALPHA_NUMERIC_PATTERN;
    private static boolean isGuesting;
    private static C04617_asx currentLocation;
    private static N05870_b currentIsland;
    private static String profileName;
    private static boolean inTheRift;
    private static long lastSlayerAlert;
    private final String scoreboardName;
    private final boolean playerRelative;

    private C04617_asx(String string2) {
        this(string2, false);
    }

    private C04617_asx(String string2, boolean bl) {
        this.scoreboardName = string2;
        this.playerRelative = bl;
    }

    public static boolean isOnGalatea() {
        return C04083_ait.bhB.iA("Area").map(c04447_apm -> "Galatea".equals(c04447_apm.getValue())).orElse(false);
    }

    public String getScoreboardName() {
        return this.scoreboardName;
    }

    public boolean isDwarvenMines() {
        if (this.isCrystalHollows()) {
            return true;
        }
        return this == DWARVEN_MINES || this == THE_LIFT || this == THE_FORGE || this == FORGE_BASIN || this == PALACE_BRIDGE || this == ROYAL_PALACE || this == ARISTOCRAT_PASSAGE || this == HANGING_COURT || this == DIVANS_GATEWAY || this == FAR_RESERVE || this == GOBLIN_BURROWS || this == MINERS_GUILD || this == GREAT_ICE_WALL || this == THE_MIST || this == C_AND_C_MINECARTS_CO || this == GRAND_LIBRARY || this == BARRACKS_OF_HEROES || this == DWARVEN_VILLAGE || this == DWARVEN_TAVERN || this == ROYAL_QUARTERS || this == LAVA_SPRINGS || this == CLIFFSIDE_VEINS || this == RAMPARTS_QUARRY || this == UPPER_MINES || this == ROYAL_MINES || this == GATES_TO_MINES || this == GLACITE_TUNNELS || this == GLACITE_LAKE || this == DWARVEN_BASE_CAMP;
    }

    public boolean isCrystalHollows() {
        return this == JUNGLE || this == JUNGLE_TEMPLE || this == MITHRIL_DEPOSITS || this == MINES_OF_DIVAN || this == GOBLIN_HOLDOUT || this == GOBLIN_QUEEN_DEN || this == PRECURSOR_REMNANTS || this == LOST_PRECURSOR_CITY || this == CRYSTAL_NUCLEUS || this == MAGMA_FIELDS || this == KHAZAD_DUM || this == FAIRY_GROTTO || this == DRAGONS_LAIR || this == CRYSTAL_HOLLOWS;
    }

    public boolean isGlaciteMineshaftsArea() {
        return this == GLACITE_TUNNELS || this == DWARVEN_BASE_CAMP || this == GLACITE_MINESHAFT || this == GLACITE_LAKE;
    }

    public boolean isInSpidersDen() {
        return this == SPIDERS_DEN || this == ARACHNES_BURROW || this == ARACHNES_SANCTUARY || this == GRANDMAS_HOUSE || this == GRAVEL_MINE || this == SPIDER_MOUND || this == ARCHAEOLOGISTS_CAMP;
    }

    public boolean isInEnd() {
        return this == THE_END || this == DRAGONS_NEST || this == VOID_SEPULTURE || this == VOID_SLATE || this == ZEALOT_BRUISER_HIDEOUT;
    }

    public boolean isInHub() {
        return this == ARCHERY_RANGE || this == AUCTION_HOUSE || this == BANK || this == BAZAAR || this == BLACKSMITH || this == CANVAS_ROOM || this == COAL_MINE || this == COLOSSEUM || this == COLOSSEUM_ARENA || this == COMMUNITY_CENTER || this == DUEL_ZONE || this == FARM || this == FARMHOUSE || this == FASHION_SHOP || this == FISHERMANS_HUT || this == FLOWER_HOUSE || this == FOREST || this == GRAVEYARD || this == HEXATORUM || this == UNINCORPORATED || this == LIBRARY || this == MOUNTAIN || this == MUSEUM || this == PLAYER_MUSEUM || this == REGALIA_ROOM || this == RUINS || this == SHENS_AUCTION || this == TAVERN || this == VILLAGE || this == WILDERNESS || this == WIZARD_TOWER || this == THAUMATURGIST || this == WEAPONSMITH || this == FISHING_OUTPOST || this == ARTISTS_ABODE;
    }

    public boolean isInNether() {
        return this == BLAZING_FORTRESS || this == CRIMSON_ISLE || this == STRONGHOLD || this == CRIMSON_FIELDS || this == BLAZING_VOLCANO || this == MYSTIC_MARSH || this == CRIMSON_COMMUNITY_CENTER || this == SCARLETON || this == SCARLETON_BLACKSMITH || this == SCARLETON_PLAZA || this == SCARLETON_BANK || this == SCARLETON_MINION_SHOP || this == SCARLETON_AUCTION_HOUSE || this == SCARLETON_BAZAAR || this == THRONE_ROOM || this == MAGE_COUNCIL || this == CATHEDRAL || this == IGRUPANS_HOUSE || this == IGRUPANS_CHICKEN_COOP || this == THE_WASTELAND || this == MAGE_OUTPOST || this == DOJO || this == DOJO_ARENA || this == DRAGONTAIL || this == DRAGONTAIL_TOWNSQUARE || this == DRAGONTAIL_BAZAAR || this == DRAGONTAIL_AUCTION_HOUSE || this == DRAGONTAIL_BANK || this == DRAGONTAIL_BLACKSMITH || this == MINION_SHOP || this == THE_BASTION || this == RUINS_OF_ASHFANG || this == BARBARIAN_OUTPOST || this == BURNING_DESERT || this == CHIEFS_HUT || this == FORGOTTEN_SKULL || this == THE_DUKEDOM || this == PLHLEGBLAST_POOL || this == MAGMA_CHAMBER || this == ODGERS_HUT || this == COURTYARD || this == SMOLDERING_TOMB || this == AURAS_LAB;
    }

    public boolean isInCrystalHollows() {
        return this == JUNGLE || this == JUNGLE_TEMPLE || this == MITHRIL_DEPOSITS || this == MINES_OF_DIVAN || this == GOBLIN_HOLDOUT || this == GOBLIN_QUEEN_DEN || this == PRECURSOR_REMNANTS || this == LOST_PRECURSOR_CITY || this == CRYSTAL_NUCLEUS || this == MAGMA_FIELDS || this == KHAZAD_DUM || this == FAIRY_GROTTO || this == DRAGONS_LAIR || this == CRYSTAL_HOLLOWS;
    }

    public N05869_a getRiftArea() {
        for (N05869_a n05869_a : N05869_a.values()) {
            if (!n05869_a.containsLocation(this)) continue;
            return n05869_a;
        }
        return null;
    }

    public N05870_b getIsland() {
        for (N05870_b n05870_b : N05870_b.values()) {
            if (!n05870_b.containsLocation(this)) continue;
            return n05870_b;
        }
        return null;
    }

    public static boolean isInTheRift() {
        return C04617_asx.isOnSkyblock() && inTheRift;
    }

    public static N05869_a getCurrentRiftArea() {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx != null) {
            return c04617_asx.getRiftArea();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static void updateLocation() {
        boolean bl = false;
        boolean bl2 = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string = C04083_ait.bhB.iA("Area").map(C04447_apm::getValue).orElse("");
        if (c02374_UQ != null) {
            C02515_Wz c02515_Wz = c02374_UQ.Zc();
            C02514_Wy c02514_Wy = c02515_Wz.dr(1);
            if (c02514_Wy != null) {
                N05870_b[] n05870_bArray = C02489_WZ.getTextWithoutFormattingCodes(c02514_Wy.getDisplayName());
                int n = 0;
                if (n05870_bArray != null) {
                    for (String object2 : SKYBLOCK_NAMES) {
                        if (!n05870_bArray.startsWith(object2)) continue;
                        n = n05870_bArray.contains("GUEST") ? 1 : 0;
                        break;
                    }
                }
                isGuesting = n;
                List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    Object object;
                    String string2;
                    String string3;
                    C02513_Wx c02513_Wx = (C02513_Wx)iterator.next();
                    String string4 = c02513_Wx.getPlayerName();
                    if (string4 == null || string4.startsWith("#")) continue;
                    C02464_WA c02464_WA = c02515_Wz.eq(string4);
                    String string5 = c02464_WA == null ? string4 : (string3 = c02464_WA.bd(bl2 ? "" : string4));
                    String string6 = C02489_WZ.getTextWithoutFormattingCodes(c02464_WA == null ? string4 : c02464_WA.bd(bl2 ? "" : c02513_Wx.agi()));
                    String string7 = ALPHA_NUMERIC_PATTERN.matcher(string6).replaceAll("");
                    String string8 = ALPHA_NUMERIC_PATTERN.matcher(string3).replaceAll("");
                    if (string6.contains("\u23e3")) {
                        inTheRift = false;
                    }
                    if (string6.contains("\u0444")) {
                        inTheRift = true;
                    }
                    if (string6.contains("\u23e3") || string6.contains("\u0444")) {
                        string2 = string7.trim();
                        if (inTheRift) {
                            string2 = "Rift " + string2;
                        }
                        if (string2.startsWith("The Catacombs")) {
                            C04083_ait.bhE.hw(string2);
                        } else if (string2.startsWith("Kuudra's Hollow")) {
                            currentLocation = KUUDRAS_HOLLOW;
                            bl = true;
                        } else if (C04083_ait.bhE.aJf() != null) {
                            C04083_ait.bhE.aIJ();
                            object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                            ((C04083_ait)object).aCM().aTs();
                        }
                        if (!C04617_asx.isInDungeon() && C04083_ait.bhE.aJv()) {
                            C04083_ait.bhE.fn(false);
                            C04083_ait.bhE.aIP();
                        }
                        for (C04617_asx c04617_asx : C04617_asx.values()) {
                            void var21_26;
                            void var21_31;
                            if ((c04617_asx.playerRelative || !string2.equalsIgnoreCase(c04617_asx.scoreboardName)) && (!c04617_asx.playerRelative || !string2.endsWith(c04617_asx.scoreboardName))) continue;
                            if (c04617_asx == NONE) {
                                if (string.equals("Hub")) {
                                    C04617_asx c04617_asx2 = VILLAGE;
                                }
                                if (string.equals("Spider's Den")) {
                                    C04617_asx c04617_asx3 = SPIDERS_DEN;
                                }
                            }
                            if (var21_31 == COMMUNITY_CENTER && string.equals("Crimson Isle")) {
                                C04617_asx c04617_asx4 = CRIMSON_COMMUNITY_CENTER;
                            }
                            if (currentLocation != null) {
                                if (currentLocation.isDwarvenMines() && !var21_26.isDwarvenMines()) {
                                    DwarvenMinesScoreboard dwarvenMinesScoreboard = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDc();
                                    dwarvenMinesScoreboard.aXZ();
                                }
                                if (currentLocation == THE_MIST && var21_26 != THE_MIST) {
                                    C04600_asg.aRU().fM(true).aOQ();
                                } else if (currentLocation.isCrystalHollows() && !var21_26.isCrystalHollows()) {
                                    C04600_asg.aRU().fM(true).aOV();
                                }
                            }
                            if (var21_26.isCrystalHollows()) {
                                C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDh().h((C04617_asx)var21_26);
                            }
                            currentLocation = var21_26;
                            bl = true;
                            break;
                        }
                        if (string2.startsWith("Plot") || string2.startsWith("The Garden")) {
                            currentLocation = THE_GARDEN;
                            bl = true;
                            break;
                        }
                    }
                    if (string7.contains("Cleared: ")) {
                        C04083_ait.bhE.hu(string7);
                        string2 = C04083_ait.bhE.aJc();
                        if (string2 != null && !string2.equals(C04617_asx.getServerId())) {
                            C04083_ait.bhE.aEP();
                            object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                            if (((C04083_ait)object).enableTerminalSolver.getValue().booleanValue()) {
                                ((C04083_ait)object).aCL().reset();
                            }
                        }
                        C04083_ait.bhE.hA(C04617_asx.getServerId());
                    }
                    if (string7.endsWith("Combat XP") || string7.endsWith("Kills")) {
                        C04617_asx.parseSlayerProgress(string7);
                    }
                    if (!C04617_asx.isInDungeon()) continue;
                    try {
                        C04083_ait.bhE.hz(string8);
                    }
                    catch (NumberFormatException numberFormatException) {
                        LOGGER.error("Failed to update a dungeon player from the line " + string7 + ".", (Throwable)numberFormatException);
                    }
                }
            }
            currentIsland = null;
            for (N05870_b n05870_b : N05870_b.values()) {
                if (!n05870_b.matches(string)) continue;
                currentIsland = n05870_b;
                break;
            }
            if (C04617_asx.isInDungeon()) {
                currentIsland = N05870_b.DUNGEON;
            }
            if (currentLocation == KUUDRAS_HOLLOW) {
                currentIsland = N05870_b.KUUDRA;
            }
            if (currentIsland == null && bl && C04617_asx.getCurrentLocation() != null) {
                currentIsland = C04617_asx.getCurrentLocation().getIsland();
            }
        }
        if (!bl) {
            currentLocation = null;
        }
    }

    public static boolean isOnSkyblock() {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        return c03255_aKw.atB() && c03255_aKw.bEc() != null && c03255_aKw.bEc().bEl() != null && c03255_aKw.bEc().bEl().equalsIgnoreCase("SKYBLOCK");
    }

    public static N05870_b getCurrentIsland() {
        return currentIsland;
    }

    public static C04617_asx getCurrentLocation() {
        return currentLocation;
    }

    public static String getServerId() {
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEc();
        if (n04287_b == null) {
            return null;
        }
        return n04287_b.getServer();
    }

    public static boolean isInDungeon() {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        if (c03255_aKw.atB()) {
            C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
            return n04287_b != null && n04287_b.getMode() != null && n04287_b.getMode().equalsIgnoreCase("dungeon");
        }
        return false;
    }

    public static String getProfileName() {
        return profileName;
    }

    public static void setProfileName(String string) {
        profileName = string;
    }

    public static boolean isGuesting() {
        return isGuesting;
    }

    public static void parseSlayerProgress(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.bossApproachAlert.isFalse() || System.currentTimeMillis() - lastSlayerAlert < 10000L) {
            return;
        }
        Matcher matcher = SLAYER_SCOREBOARD_PATTERN.matcher(string);
        if (matcher.find()) {
            float f2;
            String string2 = matcher.group("progress");
            String string3 = matcher.group("total");
            float f3 = Float.parseFloat(C04569_asB.kc(string2));
            float f4 = Float.parseFloat(C04569_asB.kc(string3));
            if (string2.contains("k")) {
                f3 *= 1000.0f;
            }
            if (string3.contains("k")) {
                f4 *= 1000.0f;
            }
            if ((double)(f2 = f3 / f4) > 0.85) {
                lastSlayerAlert = System.currentTimeMillis();
                C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
                C04083_ait.bhb.a(C06479_u.N07948_a.BOSS_APPROACH_ALERT, System.currentTimeMillis());
            }
        }
    }

    static {
        LOGGER = LogManager.getLogger(C04617_asx.class);
        SKYBLOCK_NAMES = new C04618_asy();
        SLAYER_SCOREBOARD_PATTERN = Pattern.compile("(?<progress>[0-9k]*)/(?<total>[0-9k]*) (?:Kills|Combat XP)$");
        ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
        isGuesting = false;
        currentLocation = null;
        currentIsland = null;
        profileName = null;
        inTheRift = false;
        lastSlayerAlert = -1L;
    }

    public static enum N05870_b {
        PRIVATE_ISLAND("Private Island", c04617_asx -> c04617_asx == ISLAND),
        GARDEN("Garden", c04617_asx -> c04617_asx == THE_GARDEN),
        HUB("Hub", C04617_asx::isInHub),
        FARMING_ISLANDS("The Farming Islands", c04617_asx -> c04617_asx == THE_BARN || c04617_asx == MUSHROOM_DESERT || c04617_asx == DESERT_SETTLEMENT || c04617_asx == OASIS || c04617_asx == TREASURE_HUNTER_CAMP || c04617_asx == MUSHROOM_GORGE || c04617_asx == GLOWING_MUSHROOM_CAVE || c04617_asx == OVERGROWN_MUSHROOM_CAVE || c04617_asx == JAKES_HOUSE || c04617_asx == DESERT_MOUNTAINS || c04617_asx == SHEPHERDS_KEEP || c04617_asx == TRAPPERS_DEN),
        THE_PARK("The Park", c04617_asx -> c04617_asx == BIRCH_PARK || c04617_asx == SPRUCE_WOODS || c04617_asx == SAVANNA_WOODLAND || c04617_asx == DARK_THICKET || c04617_asx == JUNGLE_ISLAND || c04617_asx == MELODYS_PLATEAU),
        SPIDERS_DEN("Spider's Den", C04617_asx::isInSpidersDen),
        THE_END("The End", C04617_asx::isInEnd),
        CRIMSON_ISLE("Crimson Isle", C04617_asx::isInNether),
        GOLD_MINE("Gold Mine", c04617_asx -> c04617_asx == GOLD_MINE),
        DEEP_CAVERNS("Deep Caverns", c04617_asx -> c04617_asx == DEEP_CAVERNS || c04617_asx == GUNPOWDER_MINES || c04617_asx == LAPIS_QUARRY || c04617_asx == PIGMAN_DEN || c04617_asx == SLIMEHILL || c04617_asx == DIAMOND_RESERVE || c04617_asx == OBSIDIAN_SANCTUARY),
        DWARVEN_MINES("Dwarven Mines", c04617_asx -> c04617_asx.isDwarvenMines() && !c04617_asx.isCrystalHollows()),
        CRYSTAL_HOLLOWS("Crystal Hollows", C04617_asx::isInCrystalHollows),
        WINTER_ISLAND("Jerry's Workshop", c04617_asx -> c04617_asx == JERRYS_WORKSHOP || c04617_asx == JERRY_POND || c04617_asx == EINARYS_EMPORIUM || c04617_asx == SHERRYS_SHOWROOM || c04617_asx == SUNKEN_JERRY_POND || c04617_asx == REFLECTIVE_POND || c04617_asx == MOUNT_JERRY || c04617_asx == GLACIAL_CAVE || c04617_asx == HOT_SPRINGS || c04617_asx == TERRYS_SHACK || c04617_asx == GARYS_SHACK),
        DUNGEON_HUB("Dungeon Hub", c04617_asx -> c04617_asx == DUNGEON_HUB),
        DUNGEON("Dungeons", c04617_asx -> c04617_asx == DUNGEON),
        RIFT("The Rift", c04617_asx -> c04617_asx.getRiftArea() != null),
        KUUDRA("Kuudra's Hollow", c04617_asx -> c04617_asx == KUUDRAS_HOLLOW),
        GLACIAL_MINESHAFT("Mineshaft", c04617_asx -> c04617_asx == GLACITE_MINESHAFT),
        BACKWATER_BAYOU("Backwater Bayou", c04617_asx -> c04617_asx == BACKWATER_BAYOU),
        GALATEA("Galatea", c04617_asx -> c04617_asx == TANGLEBURGS_PATH || c04617_asx == TANGLEBURG || c04617_asx == EVERGREEN_PLATEAU || c04617_asx == NORTH_REACHES || c04617_asx == RED_HOUSE || c04617_asx == MURKWATER_LOCH || c04617_asx == NORTH_WETLANDS || c04617_asx == WYRMGROVE_TOMB || c04617_asx == TOMB_FLOODWAY || c04617_asx == SOUTH_WETLANDS || c04617_asx == MOONGLADE_MARSH || c04617_asx == MOONGLADES_EDGE || c04617_asx == TRANQUIL_PASS || c04617_asx == TRANQUILITY_SANCTUM || c04617_asx == WESTBOUND_WETLANDS || c04617_asx == WEST_REACHES || c04617_asx == VERDANT_SUMMIT || c04617_asx == MURKWATER_OUTPOST || c04617_asx == SOUTH_REACHES || c04617_asx == MURKWATER_SHALLOWS || c04617_asx == MURKWATER_DEPTHS || c04617_asx == ANCIENT_RUINS || c04617_asx == FOREST_TEMPLE || c04617_asx == DRIPTOAD_PASS || c04617_asx == REEFGUARD_PASS || c04617_asx == DROWNED_RELIQUARY || c04617_asx == KELPWOVEN_TUNNELS || c04617_asx == JADE_DRAGONS_LAIR);

        private final String area;
        private final Function<C04617_asx, Boolean> isArea;

        private N05870_b(String string2, Function<C04617_asx, Boolean> function) {
            this.area = string2;
            this.isArea = function;
        }

        public boolean containsLocation(C04617_asx c04617_asx) {
            return this.isArea.apply(c04617_asx);
        }

        public boolean matches(String string) {
            return this.area.equals(string);
        }

        public String getTablistName() {
            return this.area;
        }
    }

    public static enum N05869_a {
        WYLD_WOODS("Wyld Woods", WYLD_WOODS, RIFT_WIZARD_TOWER, RIFT_BASTION, ENIGMA_CRIB, SHIFTED_TAVERN, PUMPGROTTO, BROKEN_CAGE, RIFT_GALLERY_ENTRANCE, RIFT_GALLERY),
        BLACK_LAGOON("Black Lagoon", BLACK_LAGOON, LAGOON_CAVE, LAGOON_HUT, LEECHES_LAIR),
        WEST_VILLAGE("West Village", WEST_VILLAGE, MIRROR_VERSE, INFESTED_HOUSE, CAKE_HOUSE, DOLPHIN_TRAINER, RIFT_AROUND_COLOSSEUM),
        DREADFARM("Dreadfarm", DREADFARM, GREAT_BEANSTALK),
        VILLAGE_PLAZA("Village Plaza", VILLAGE_PLAZA, EMPTY_BANK, BARRY_CENTER, BARRY_HQ, TAYLORS, LONELY_TARRACE, DEJA_VU_ALLEY, BARRIER_STREET, HALF_EATEN_CAVE, BOOK_IN_A_BOOK, MURDER_HOUSE, RIFT_YOUR_ISLAND),
        LIVING_CAVE("Living Cave", LIVING_CAVE, LIVING_STILLNESS),
        COLOSSEUM("Colosseum", RIFT_COLOSSEUM),
        STILLGORE_CHATEAU("Stillgore Ch\u00e2teau", STILLGORE_CHATEAU, OUBLIETTE, PHOTON_PATHWAY, FAIRYLOSPHER_TOWER),
        MOUNTAINTOP("Mountaintop", RIFT_MOUNTAINTOP, WIZARDMAN_BUREAU, TRIAL_GROUNDS, CONTINUUM, TIME_CHAMBER, TIME_TORN_ISLES, WALK_OF_FAME, ROSES_END);

        private final String ingameName;
        private final Set<C04617_asx> locations;

        private N05869_a(String string2, C04617_asx ... c04617_asxArray) {
            this.ingameName = string2;
            this.locations = new HashSet<C04617_asx>();
            this.locations.addAll(Arrays.asList(c04617_asxArray));
        }

        public boolean containsLocation(C04617_asx c04617_asx) {
            return this.locations.contains((Object)c04617_asx);
        }

        public String getIngameName() {
            return this.ingameName;
        }
    }
}

