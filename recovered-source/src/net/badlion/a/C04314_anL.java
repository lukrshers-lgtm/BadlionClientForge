/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03258_aKz;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04311_anI;
import net.badlion.a.C04317_anO;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04324_anV;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04602_asi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05214_fK;
import net.badlion.a.C05218_fO;
import net.badlion.a.C05240_fk;
import net.badlion.clientcommon.event.Event;

public class C04314_anL
extends C04054_aiQ {
    public static final C03119_aIS.N04124_v bBR = new C03119_aIS.N04124_v();
    public static final Pattern bBS = Pattern.compile("\u00a77Pet Exp Boost: \u00a7a\\+(?<expBonus>[0-9]*)%");
    public static final int[][] bBT = new int[][]{{100, 175, 275, 440, 660}, {110, 190, 300, 490, 730}, {120, 210, 330, 540, 800}, {130, 230, 360, 600, 880}, {145, 250, 400, 660, 960}, {160, 275, 440, 730, 1050}, {175, 300, 490, 800, 1150}, {190, 330, 540, 880, 1260}, {210, 360, 600, 960, 1380}, {230, 400, 660, 1050, 1510}, {250, 440, 730, 1150, 1650}, {275, 490, 800, 1260, 1800}, {300, 540, 880, 1380, 1960}, {330, 600, 960, 1510, 2130}, {360, 660, 1050, 1650, 2310}, {400, 730, 1150, 1800, 2500}, {440, 800, 1260, 1960, 2700}, {490, 880, 1380, 2130, 2920}, {540, 960, 1510, 2310, 3160}, {600, 1050, 1650, 2500, 3420}, {660, 1150, 1800, 2700, 3700}, {730, 1260, 1960, 2920, 4000}, {800, 1380, 2130, 3160, 4350}, {880, 1510, 2310, 3420, 4750}, {960, 1650, 2500, 3700, 5200}, {1050, 1800, 2700, 4000, 5700}, {1150, 1960, 2920, 4350, 6300}, {1260, 2130, 3160, 4750, 7000}, {1380, 2310, 3420, 5200, 7800}, {1510, 2500, 3700, 5700, 8700}, {1650, 2700, 4000, 6300, 9700}, {1800, 2920, 4350, 7000, 10800}, {1960, 3160, 4750, 7800, 12000}, {2130, 3420, 5200, 8700, 13300}, {2310, 3700, 5700, 9700, 14700}, {2500, 4000, 6300, 10800, 16200}, {2700, 4350, 7000, 12000, 17800}, {2920, 4750, 7800, 13300, 19500}, {3160, 5200, 8700, 14700, 21300}, {3420, 5700, 9700, 16200, 23200}, {3700, 6300, 10800, 17800, 25200}, {4000, 7000, 12000, 19500, 27400}, {4350, 7800, 13300, 21300, 29800}, {4750, 8700, 14700, 23200, 32400}, {5200, 9700, 16200, 25200, 35200}, {5700, 10800, 17800, 27400, 38200}, {6300, 12000, 19500, 29800, 41400}, {7000, 13300, 21300, 32400, 44800}, {7800, 14700, 23200, 35200, 48400}, {8700, 16200, 25200, 38200, 52200}, {9700, 17800, 27400, 41400, 56200}, {10800, 19500, 29800, 44800, 60400}, {12000, 21300, 32400, 48400, 64800}, {13300, 23200, 35200, 52200, 69400}, {14700, 25200, 38200, 56200, 74200}, {16200, 27400, 41400, 60400, 79200}, {17800, 29800, 44800, 64800, 84700}, {19500, 32400, 48400, 69400, 90700}, {21300, 35200, 52200, 74200, 97200}, {23200, 38200, 56200, 79200, 104200}, {25200, 41400, 60400, 84700, 111700}, {27400, 44800, 64800, 90700, 119700}, {29800, 48400, 69400, 97200, 128200}, {32400, 52200, 74200, 104200, 137200}, {35200, 56200, 79200, 111700, 146700}, {38200, 60400, 84700, 119700, 156700}, {41400, 64800, 90700, 128200, 167700}, {44800, 69400, 97200, 137200, 179700}, {48400, 74200, 104200, 146700, 192700}, {52200, 79200, 111700, 156700, 206700}, {56200, 84700, 119700, 167700, 221700}, {60400, 90700, 128200, 179700, 237700}, {64800, 97200, 137200, 192700, 254700}, {69400, 104200, 146700, 206700, 272700}, {74200, 111700, 156700, 221700, 291700}, {79200, 119700, 167700, 237700, 311700}, {84700, 128200, 179700, 254700, 333700}, {90700, 137200, 192700, 272700, 357700}, {97200, 146700, 206700, 291700, 383700}, {104200, 156700, 221700, 311700, 411700}, {111700, 167700, 237700, 333700, 441700}, {119700, 179700, 254700, 357700, 476700}, {128200, 192700, 272700, 383700, 516700}, {137200, 206700, 291700, 411700, 561700}, {146700, 221700, 311700, 441700, 611700}, {156700, 237700, 333700, 476700, 666700}, {167700, 254700, 357700, 516700, 726700}, {179700, 272700, 383700, 561700, 791700}, {192700, 291700, 411700, 611700, 861700}, {206700, 311700, 441700, 666700, 936700}, {221700, 333700, 476700, 726700, 1016700}, {237700, 357700, 516700, 791700, 1101700}, {254700, 383700, 561700, 861700, 1191700}, {272700, 411700, 611700, 936700, 1286700}, {291700, 441700, 666700, 1016700, 1386700}, {311700, 476700, 726700, 1101700, 1496700}, {333700, 516700, 791700, 1191700, 1616700}, {357700, 561700, 861700, 1286700, 1746700}, {383700, 611700, 936700, 1386700, 1886700}};
    private static final int[][] bBU = new int[][]{{5555, 5555, 5555, 5555, 5555}, {1886700, 1886700, 1886700, 1886700, 1886700}};
    private C04318_anP bBV;
    private UUID bBW;
    private final Map<String, Set<C04318_anP>> bBX = new HashMap<String, Set<C04318_anP>>();
    private final Map<String, Float> bBY = new HashMap<String, Float>();
    private boolean bBZ;
    private long bCa;
    @C04045_aiH
    private final C04170_aka.N05315_a bCb = new C04170_aka.N05315_a().b(Pattern.compile("(?:\u00a7r)?\u00a7cAutopet \u00a7eequipped your \u00a77\\[Lvl (?<petLevel>([0-9]*))\\] (?<petRarity>(\u00a7[0-9a-z]))(?<petName>([a-zA-z -_]*))(?:(\u00a7[0-9a-z])? \u2726)?\u00a7e! \u00a7a\u00a7lVIEW RULE")).a((c04171_akb, matcher) -> this.a(Integer.parseInt(matcher.group("petLevel")), matcher.group("petRarity"), matcher.group("petName")));
    @C04045_aiH
    private final C04170_aka.N05315_a bCc = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "You despawned your").a(() -> C04083_ait.bhK.aQg().isPresent()).a((c04171_akb, matcher) -> this.c((C04318_anP)null));
    @C04045_aiH
    private final C04170_aka.N05315_a bCd = new C04170_aka.N05315_a().aHX().a(() -> this.aQg().isPresent()).b(Pattern.compile("Your (?<pet>[a-zA-Z0-9]+) leveled up to level (?<newLevel>[0-9]+)!")).a((c04171_akb, matcher) -> {
        try {
            C04318_anP c04318_anP = this.aQg().get();
            int n = Integer.parseInt(matcher.group("newLevel"));
            String string = matcher.group("pet");
            if (C02489_WZ.getTextWithoutFormattingCodes(c04318_anP.fH(false)).equals(string) && c04318_anP.aQA() == n - 1) {
                c04318_anP.di(C04314_anL.a(n, c04318_anP.aQI()));
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    });

    @C04049_aiL(aDU=5)
    private void Cz() {
        if (this.aQf()) {
            this.bBX.clear();
            this.bBY.clear();
            this.bBW = C05125_db.minecraft.lT().getPlayerUUID();
            this.a(this.bBX, this.bBY);
        }
    }

    private void a(Map<String, Set<C04318_anP>> map, Map<String, Float> map2) {
        C04083_ait.bgX.a("petdisplay-load", (C04324_anV c04324_anV) -> c04324_anV.allProfiles.forEach(n05496_a -> {
            Set set = new C03258_aKz((JsonElement)n05496_a.thePlayer).mN("pets_data").mN("pets").asList().stream().filter(c03258_aKz -> c03258_aKz.bEo().isPresent()).map(c03258_aKz -> (N05484_b)C05125_db.iR.fromJson((JsonElement)c03258_aKz.bEo().get(), N05484_b.class)).map(n05484_b -> {
                try {
                    return C04318_anP.a(n05484_b, null);
                }
                catch (C04311_anI c04311_anI) {
                    return null;
                }
            }).filter(Objects::nonNull).collect(Collectors.toSet());
            map.put(n05496_a.cuteName, set);
            if (n05496_a.selected) {
                for (C04318_anP c04318_anP : set) {
                    if (!c04318_anP.isActive()) continue;
                    this.b(c04318_anP);
                }
            }
            new C03258_aKz((JsonElement)n05496_a.thePlayer).mN("inventory").mN("bag_contents").mN("talisman_bag").bEo().ifPresent(jsonObject -> {
                C03119_aIS.N04114_l n04114_l = (C03119_aIS.N04114_l)C05125_db.iR.fromJson((JsonElement)jsonObject, C03119_aIS.N04114_l.class);
                float f2 = C04314_anL.b(n04114_l);
                map2.put(n05496_a.cuteName, Float.valueOf(1.0f + f2));
            });
        }));
    }

    private static float b(C03119_aIS.N04114_l n04114_l) {
        if (n04114_l.bzD() == null || !n04114_l.bzD().ej("i")) {
            return 0.0f;
        }
        C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
        int n = c02426_VP.adB();
        for (int i = 0; i < n; ++i) {
            C02425_VO c02425_VO = c02426_VP.cY(i);
            if (!c02425_VO.ej("tag") || !c02425_VO.en("tag").ej("display")) continue;
            C02426_VP c02426_VP2 = c02425_VO.en("tag").en("display").n("Lore", 8);
            for (int j = 0; j < c02426_VP2.adB(); ++j) {
                Matcher matcher = bBS.matcher(c02426_VP2.cZ(j));
                if (!matcher.matches()) continue;
                return Float.parseFloat(matcher.group("expBonus")) / 100.0f;
            }
        }
        return 0.0f;
    }

    private boolean aQf() {
        return !Objects.equals(this.bBW, C05125_db.minecraft.lT().getPlayerUUID());
    }

    public static N05483_a a(float f2, C04574_asG c04574_asG, int n) {
        int n2;
        int n3;
        int n4 = c04574_asG.ordinal();
        if (n4 >= 5) {
            n4 = 4;
        }
        int n5 = 0;
        for (n3 = 0; n3 < n; ++n3) {
            n2 = C04314_anL.bv(n4, n3);
            if ((float)(n5 + n2) > f2) {
                int n6 = (int)(f2 - (float)n5);
                if (n3 + 1 >= n) {
                    n2 = 0;
                }
                return new N05483_a(n3 + 1, n6, n2);
            }
            n5 += n2;
        }
        n2 = (int)f2 - n5;
        return new N05483_a(n3, n2, 0);
    }

    public static float a(int n, C04574_asG c04574_asG) {
        int n2 = c04574_asG.ordinal();
        if (n2 >= 5) {
            n2 = 4;
        }
        int n3 = 0;
        int n4 = 0;
        while (n4 + 1 < n) {
            int n5 = C04314_anL.bv(n2, n4);
            n3 += n5;
            ++n4;
        }
        return n3;
    }

    private static int bv(int n, int n2) {
        if (n2 < bBT.length) {
            return bBT[n2][n];
        }
        int n3 = n2 - bBT.length;
        if (n3 > bBU.length - 1) {
            n3 = bBU.length - 1;
        }
        return bBU[n3][n];
    }

    public void b(C04318_anP c04318_anP) {
        if (System.currentTimeMillis() < this.bCa) {
            return;
        }
        this.bBV = c04318_anP;
        C04054_aiQ.getSkyblockAddons().aDw().aUd();
    }

    public void a(int n, String string, String string2) {
        for (C04318_anP c04318_anP : this.aQh()) {
            if (c04318_anP.aQA() != n || !c04318_anP.aQz().getColorCode().toString().equals(string) || !c04318_anP.getDisplayName().equals(string2)) continue;
            this.c(c04318_anP);
            break;
        }
    }

    @C04045_aiH
    private void b(C05218_fO c05218_fO) {
        if (!c05218_fO.lH()) {
            return;
        }
        C04115_ajY c04115_ajY = c05218_fO.lI().bav();
        if (c04115_ajY == C04115_ajY.TAMING || c04115_ajY == C04115_ajY.DUNGEONEERING || c04115_ajY == C04115_ajY.RUNECRAFTING || c04115_ajY == C04115_ajY.CARPENTRY || c04115_ajY == C04115_ajY.SOCIAL) {
            return;
        }
        C04318_anP c04318_anP = this.aQg().orElse(null);
        if (c04318_anP == null) {
            return;
        }
        float f2 = this.c(c05218_fO);
        if (!this.bBZ) {
            c04318_anP.di(c04318_anP.aQB() + f2);
        }
        if (c04115_ajY == C04115_ajY.ALCHEMY) {
            C04083_ait.bhg.g(C04115_ajY.TAMING).b(f2 / 40.0f, C04602_asi.N05846_c.TAMING);
        } else {
            C04083_ait.bhg.g(C04115_ajY.TAMING).b(f2 / 4.0f, C04602_asi.N05846_c.TAMING);
        }
    }

    private float c(C05218_fO c05218_fO) {
        C04115_ajY c04115_ajY = c05218_fO.lI().bav();
        C04318_anP c04318_anP = this.aQg().orElse(null);
        if (c04318_anP == null || !c04318_anP.aQC().d(c05218_fO.lI().bav())) {
            return 0.0f;
        }
        float f2 = 1.0f + (float)C04083_ait.bhg.g(C04115_ajY.TAMING).getLevel() / 100.0f;
        float f3 = (float)c05218_fO.lJ() * f2;
        if (c04318_anP.aQD().equalsIgnoreCase(c04115_ajY.name()) || c04318_anP.aQD().equals("All")) {
            f3 *= 1.0f + c04318_anP.aQE();
        }
        if (c04115_ajY == C04115_ajY.MINING || c04115_ajY == C04115_ajY.FISHING) {
            f3 *= 1.5f;
        }
        if (!c04318_anP.aQC().e(c04115_ajY)) {
            switch (c04115_ajY) {
                case ALCHEMY: 
                case ENCHANTING: {
                    f3 /= 12.0f;
                    break;
                }
                default: {
                    f3 /= 3.0f;
                }
            }
        }
        f3 *= c04318_anP.aQC().aQx();
        if (C04083_ait.bhM.a(C04301_amz.N05468_c.PET_EXP_BUFF)) {
            f3 *= 1.35f;
        }
        return f3 *= this.aQi();
    }

    public Optional<C04318_anP> aQg() {
        return Optional.ofNullable(this.bBV);
    }

    public Set<C04318_anP> aQh() {
        String string2 = C04083_ait.bhB.getProfileName();
        if (string2 == null) {
            return new HashSet<C04318_anP>();
        }
        return this.bBX.computeIfAbsent(string2, string -> new HashSet());
    }

    public float aQi() {
        String string = C04083_ait.bhB.getProfileName();
        if (string == null) {
            return 1.0f;
        }
        return this.bBY.getOrDefault(string, Float.valueOf(1.0f)).floatValue();
    }

    public void aQj() {
        this.b((C04318_anP)this.aQh().stream().filter(C04318_anP::isActive).findFirst().orElse(null));
    }

    public void gd(int n) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || n == -999) {
            return;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
        C02444_Vh c02444_Vh = c02437_Va.cJ(n);
        if (c02444_Vh.isEmpty() || c02444_Vh.aaO() == null) {
            return;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!optional.isPresent()) {
            return;
        }
        C02425_VO c02425_VO = optional.get();
        if (!c02425_VO.ej("petInfo") || !c02425_VO.getString("petInfo").contains("uniqueId")) {
            return;
        }
        String string = c02425_VO.getString("petInfo");
        if (string == null || string.isEmpty()) {
            return;
        }
        N05484_b n05484_b = null;
        try {
            n05484_b = (N05484_b)C05125_db.iR.fromJson(string, N05484_b.class);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (n05484_b == null) {
            return;
        }
        if (n05484_b.active) {
            this.b((C04318_anP)null);
        }
    }

    @C04049_aiL(aDU=20, aDS=true)
    private void aQk() {
        C04317_anO.aQt();
    }

    @C04049_aiL(aDU=20)
    private void aQl() {
        this.aQm();
        this.aQn();
    }

    private void aQm() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return;
        }
        String string = c02374_UQ.getName();
        List<C02367_UJ> list = c02599_Yd.e(c02374_UQ.lO() - 5.0, c02374_UQ.lP() - 5.0, c02374_UQ.lQ() - 5.0, c02374_UQ.lO() + 5.0, c02374_UQ.lP() + 5.0, c02374_UQ.lQ() + 5.0);
        for (C02367_UJ c02367_UJ : list) {
            String string2;
            if (!c02367_UJ.WP() || !c02367_UJ.WQ() || !(string2 = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR())).contains("] " + string + "'s ")) continue;
            String[] stringArray = string2.split("'s ");
            String string3 = stringArray[stringArray.length - 1];
            if (this.bBV != null && C02489_WZ.getTextWithoutFormattingCodes(this.bBV.fH(false)).equals(string3)) {
                return;
            }
            for (C04318_anP c04318_anP : C04083_ait.bhK.aQh()) {
                if (!C02489_WZ.getTextWithoutFormattingCodes(c04318_anP.fH(false)).equals(string3)) continue;
                C04083_ait.bhK.b(c04318_anP);
                return;
            }
        }
    }

    private void aQn() {
        this.bBZ = false;
        C04083_ait.bhB.iA("Pet").ifPresent(c04447_apm -> {
            for (String string : c04447_apm.aSM()) {
                Object object;
                String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
                if (string2.contains("No pet selected")) {
                    this.b((C04318_anP)null);
                    continue;
                }
                if (string2.startsWith(" [Lvl ")) {
                    try {
                        object = string.split("] ");
                        String string3 = string2.split("] ")[0].replace(" [Lvl ", "");
                        int n = Integer.parseInt(string3);
                        String string4 = object[((String[])object).length - 1];
                        String string5 = C02489_WZ.getTextWithoutFormattingCodes(string4);
                        C04317_anO c04317_anO = C04317_anO.ij(string5).orElse(null);
                        if (c04317_anO == null) {
                            return;
                        }
                        C04574_asG c04574_asG = C04574_asG.getRarityColorFromString(string4);
                        C04318_anP c04318_anP = null;
                        if (this.bBV != null && this.bBV.aQC() == c04317_anO && this.bBV.aQz() == c04574_asG) {
                            c04318_anP = this.bBV;
                        } else {
                            for (C04318_anP c04318_anP2 : C04083_ait.bhK.aQh()) {
                                if (c04318_anP2.aQC() != c04317_anO || c04318_anP2.aQA() > n || c04318_anP2.aQz() != c04574_asG) continue;
                                c04318_anP = c04318_anP2;
                            }
                        }
                        if (c04318_anP == null) {
                            return;
                        }
                        this.b(c04318_anP);
                        if (c04318_anP.aQA() == n) continue;
                        c04318_anP.di(C04314_anL.a(n, c04318_anP.aQI()));
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        return;
                    }
                }
                if (!string2.contains(" XP")) continue;
                object = string2.startsWith(" +") ? string2.replace(" +", "").replace(" XP", "").replace(",", "") : string2.split("/")[0].replace(",", "").trim();
                if (this.bBV == null) continue;
                try {
                    double d2 = Double.parseDouble((String)object);
                    double d3 = (double)C04314_anL.a(this.bBV.aQA(), this.bBV.aQI()) + d2;
                    this.bBV.di((float)d3);
                    this.bBZ = true;
                }
                catch (NumberFormatException numberFormatException) {}
            }
        });
    }

    public static N05484_b T(C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty() || c02444_Vh.aaO() == null) {
            return null;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!(optional.isPresent() && optional.get().ej("petInfo") && optional.get().getString("petInfo").contains("uniqueId"))) {
            return null;
        }
        String string = optional.get().getString("petInfo");
        if (string == null || string.isEmpty()) {
            return null;
        }
        N05484_b n05484_b = null;
        try {
            n05484_b = (N05484_b)C05125_db.iR.fromJson(string, N05484_b.class);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return n05484_b;
    }

    private void b(C02444_Vh c02444_Vh, boolean bl) {
        N05484_b n05484_b = C04314_anL.T(c02444_Vh);
        if (n05484_b == null) {
            return;
        }
        String string = n05484_b.uniqueId;
        C04318_anP c04318_anP = null;
        for (C04318_anP c04318_anP2 : C04083_ait.bhK.aQh()) {
            if (!string.equals(c04318_anP2.aQF())) continue;
            c04318_anP = c04318_anP2;
            break;
        }
        if (c04318_anP == null) {
            try {
                c04318_anP = C04318_anP.a(n05484_b, c02444_Vh);
            }
            catch (C04311_anI c04311_anI) {
                return;
            }
            this.aQh().add(c04318_anP);
        } else {
            c04318_anP.b(n05484_b, c02444_Vh);
        }
        if (!bl && n05484_b.active) {
            this.b(c04318_anP);
        }
        if (bl) {
            if (n05484_b.active) {
                this.c((C04318_anP)null);
            } else {
                this.c(c04318_anP);
            }
        }
    }

    private void c(C04318_anP c04318_anP) {
        this.a(c04318_anP, 2000L);
    }

    private void a(C04318_anP c04318_anP, long l) {
        this.bCa = 0L;
        this.b(c04318_anP);
        this.bCa = System.currentTimeMillis() + l;
    }

    @C04045_aiH
    private void c(C05240_fk c05240_fk) {
        this.b(c05240_fk);
    }

    @C04045_aiH
    private void d(C05214_fK c05214_fK) {
        this.b(c05214_fK);
    }

    private void b(Event event) {
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws == null) {
            return;
        }
        C02437_Va c02437_Va = c02508_Ws.afQ();
        if (c02437_Va == null) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        if (!string.contains("Pets")) {
            return;
        }
        if (event instanceof C05240_fk) {
            C05240_fk c05240_fk = (C05240_fk)event;
            C02448_Vl c02448_Vl = c05240_fk.kS();
            if (c02448_Vl == null || c05240_fk.kR() != C02606_Yk.PICKUP) {
                return;
            }
            C02444_Vh c02444_Vh = c02437_Va.cJ(c02448_Vl.abt());
            this.b(c02444_Vh, true);
        } else {
            C05214_fK c05214_fK = (C05214_fK)event;
            this.b(c05214_fK.lB(), false);
        }
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04317_anO.isLoaded();
    }

    @C02744_aBO
    public static class N05484_b {
        public String uniqueId;
        public UUID uuid;
        public String type;
        public float exp;
        public boolean active;
        public String heldItem;
        public String skin;
        public String tier;
    }

    public static class N05483_a {
        private final int level;
        private final int bCf;
        private final int bCg;

        public N05483_a(int n, int n2, int n3) {
            this.level = n;
            this.bCf = n2;
            this.bCg = n3;
        }

        public int getLevel() {
            return this.level;
        }

        public int aQo() {
            return this.bCf;
        }

        public int aQp() {
            return this.bCg;
        }

        public double aQq() {
            return (double)this.bCf / (double)this.bCg;
        }
    }
}

