/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import net.badlion.a.C04268_amS;
import net.badlion.a.C04450_app;
import net.badlion.a.C04451_apq;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04614_asu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06469_i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.commons.lang3.ArrayUtils;

public class C06468_h {
    private static final String bAa = "https://assets.badlion.net/mods/gemstone_stats.json";
    public static final Pattern bAb = Pattern.compile(".*EVENT (?<name>.*) (\u00a7r)?\u00a7e\u00a7lRUNNING FOR (?<time>.*)?\u00a7r");
    public static final Pattern bAc = Pattern.compile(".*EVENT (?<name>.*) (\u00a7r)?\u00a7e\u00a7lACTIVE IN (?<location>.*) (\u00a7r)?\u00a7e\u00a7lfor (?<time>.*)\u00a7r");
    public static final TreeSet<Integer> bAd = new TreeSet<Integer>(Arrays.asList(0, 100, 500, 1500, 5000, 15000, 50000, 150000, 500000, 1000000));
    private static final C04617_asx[] bAe = new C04617_asx[]{C04617_asx.DWARVEN_MINES, C04617_asx.THE_LIFT, C04617_asx.THE_FORGE, C04617_asx.FORGE_BASIN, C04617_asx.PALACE_BRIDGE, C04617_asx.ROYAL_PALACE, C04617_asx.ARISTOCRAT_PASSAGE, C04617_asx.HANGING_COURT, C04617_asx.DIVANS_GATEWAY, C04617_asx.FAR_RESERVE, C04617_asx.GOBLIN_BURROWS, C04617_asx.MINERS_GUILD, C04617_asx.GREAT_ICE_WALL, C04617_asx.THE_MIST, C04617_asx.C_AND_C_MINECARTS_CO, C04617_asx.GRAND_LIBRARY, C04617_asx.BARRACKS_OF_HEROES, C04617_asx.DWARVEN_VILLAGE, C04617_asx.ROYAL_QUARTERS, C04617_asx.LAVA_SPRINGS, C04617_asx.CLIFFSIDE_VEINS, C04617_asx.RAMPARTS_QUARRY, C04617_asx.UPPER_MINES, C04617_asx.ROYAL_MINES, C04617_asx.GATES_TO_MINES};
    private static final C04617_asx[] bAf = new C04617_asx[]{C04617_asx.JUNGLE, C04617_asx.JUNGLE_TEMPLE, C04617_asx.MITHRIL_DEPOSITS, C04617_asx.MINES_OF_DIVAN, C04617_asx.GOBLIN_HOLDOUT, C04617_asx.GOBLIN_QUEEN_DEN, C04617_asx.PRECURSOR_REMNANTS, C04617_asx.LOST_PRECURSOR_CITY, C04617_asx.CRYSTAL_NUCLEUS, C04617_asx.MAGMA_FIELDS, C04617_asx.KHAZAD_DUM, C04617_asx.FAIRY_GROTTO, C04617_asx.DRAGONS_LAIR, C04617_asx.CRYSTAL_HOLLOWS};
    private static final String[] bAg = new String[]{"RUBY", "AMBER", "SAPPHIRE", "JADE", "AMETHYST", "TOPAZ", "JASPER", "AQUAMARINE", "CITRINE", "ONYX", "PERIDOT", "AQUAMARINE", "GLACITE", "TUNGSTEN", "UMBER"};
    private final List<C04268_amS> bnZ = new ArrayList<C04268_amS>();
    private Map<C04450_app, Map<C04451_apq, List<String>>> bAh = new HashMap<C04450_app, Map<C04451_apq, List<String>>>();

    public C06468_h() {
        C07068_t.c(bAa, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                return;
            }
            this.bAh = (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C06469_i(this).getType());
        });
    }

    public void W(List<C04268_amS> list) {
        if (C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isCrystalHollows()) {
            return;
        }
        this.bnZ.removeIf(c04268_amS -> c04268_amS.aOA() > 1000L);
        this.bnZ.addAll(list);
        for (C04268_amS c04268_amS2 : this.bnZ) {
            if (c04268_amS2.aOz() < 1 || c04268_amS2.aOy() == null) continue;
            String string = c04268_amS2.aOy().getString("id");
            block11: for (C04614_asu c04614_asu : DwarvenMinesData.CRYSTAL_HOLLOW_GEMSTONES) {
                if (!c04614_asu.getSkyblockID().equals(string)) continue;
                if (c04614_asu.getExtraId() != null) {
                    switch (string) {
                        case "RUNE": {
                            Object object = c04268_amS2.aOy().en("runes");
                            Set<String> set = object.adz();
                            if (!set.isEmpty() && c04614_asu.getExtraId().equals(set.iterator().next())) break;
                            continue block11;
                        }
                        case "ENCHANTED_BOOK": {
                            Set<String> set;
                            Object object = c04268_amS2.aOy().en("enchantments");
                            if (object == null || (set = object.adz()).size() != 1) break;
                            String string2 = set.iterator().next();
                            if ((string2 = string2 + ";" + object.ek(string2)).equals(c04614_asu.getExtraId())) break;
                            continue block11;
                        }
                        case "POTION": {
                            String string2;
                            Set<String> set;
                            Object object = c04268_amS2.aOy().n("effects", 10);
                            if (object == null || object.adB() != 1 || (string2 = (set = object.cY(0)).getString("effect") + ";" + set.ek("level")).equals(c04614_asu.getExtraId())) break;
                            continue block11;
                        }
                    }
                }
                Object object = C04600_asg.aRU().aRS();
                ((DwarvenMinesData)object).c(c04614_asu);
                if (!C04600_asg.bat()) continue;
                DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().fM(true);
                dwarvenMinesData.c(c04614_asu);
            }
        }
    }

    public static boolean hT(String string) {
        C04617_asx[] c04617_asxArray = (C04617_asx[])ArrayUtils.addAll((Object[])bAe, (Object[])bAf);
        return Arrays.stream(c04617_asxArray).anyMatch(c04617_asx -> string.startsWith(c04617_asx.getScoreboardName()));
    }

    public static boolean hU(String string) {
        return Arrays.stream(bAg).anyMatch(string2 -> string.toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT)));
    }

    public Map<C04450_app, Map<C04451_apq, List<String>>> aPh() {
        return this.bAh;
    }
}

