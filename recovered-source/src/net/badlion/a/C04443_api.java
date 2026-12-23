/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04439_ape;
import net.badlion.a.C04440_apf;
import net.badlion.a.C04441_apg;
import net.badlion.a.C04442_aph;
import net.badlion.a.C04446_apl;
import net.badlion.a.C04447_apm;
import net.badlion.a.C04491_aqd;
import net.badlion.a.C04570_asC;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;

public class C04443_api
extends C04054_aiQ {
    public static final String bEW = "HYPIXEL.NET";
    private static final Pattern bEX = Pattern.compile("Cookie Buff(?:\u00a7.)*(?:\\n(\u00a7.)*\u00a77.+)*");
    private static final Pattern bEY = Pattern.compile("(?<firstPart>\u00a7e[A-Za-z ]+)(?<secondPart> \u00a7f[0-9dhms ]+)");
    private static final String bEZ = "[^\\w ]";
    public static Pattern bFa = Pattern.compile("^\\[(?<sbLvl>\\d{1,3})\\] (?:\\[(?<rank>YOUTUBE|ADMIN)\\] )?(?<name>\\w{1,16})(?: (?<emblem>[^\u2600\u2672\u24b7\u127e\u2692])?(?<gamemode>[\u2600\u2672\u24b7])?(?<faction>[\u127e\u2692])?)?(?: \\((?<dungeonClass>\\w+)(?: (?<classLevelRoman>[IVXLC]+))?\\))?(?: (?<guest>\\[\u270c\\]))?$");
    private String profileName;
    private List<C04441_apg> bFb;
    private Map<String, C04447_apm> bFc = new HashMap<String, C04447_apm>();
    @C04045_aiH
    private final C04170_aka.N05315_a bFd = new C04170_aka.N05315_a().aHX().b(Pattern.compile("Your profile was changed to: (?<name>([A-Za-z ]+)).*")).a((c04171_akb, matcher) -> {
        String string = matcher.group("name").trim();
        if (this.profileName == null || !this.profileName.equals(string)) {
            C04083_ait.bhB.iz(string);
        }
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bFe = new C04170_aka.N05315_a().aHX().b(Pattern.compile("You are playing on profile: (?<name>([A-Za-z ]+)).*")).a((c04171_akb, matcher) -> {
        String string = matcher.group("name").trim();
        if (this.profileName == null || !this.profileName.equals(string)) {
            C04083_ait.bhB.iz(string);
        }
    });

    public List<C04441_apg> aSC() {
        return this.bFb;
    }

    @C04049_aiL(aDU=5, aDS=true)
    private void parse() {
        boolean bl = C04617_asx.isOnSkyblock();
        if (!bl && this.bFb != null) {
            this.bFb = null;
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        List<C02419_VI> list = c02417_VG == null ? Collections.emptyList() : c02417_VG.acV();
        C04443_api.ar(list);
        if (!c04083_ait.isEnabled() || !c04083_ait.compactTabList.isTrue()) {
            this.bFb = null;
            return;
        }
        if (!bl) {
            return;
        }
        if (C05125_db.minecraft.UQ() == null) {
            this.bFb = null;
            return;
        }
        if (list.size() < 80) {
            this.bFb = null;
            return;
        }
        list = list.subList(0, 80);
        List<C04439_ape> list2 = this.ap(list);
        list2.add(this.aSD());
        this.aq(list2);
        this.bFb = new LinkedList<C04441_apg>();
        C04441_apg c04441_apg = new C04441_apg();
        this.bFb.add(c04441_apg);
        this.a(list2, c04441_apg);
    }

    private C04439_ape b(List<C04439_ape> list, String string) {
        for (C04439_ape c04439_ape : list) {
            if (!string.equals(c04439_ape.getTitle())) continue;
            return c04439_ape;
        }
        return null;
    }

    public void iz(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.setProfileName(string);
        C04083_ait.bhJ.gR(string);
        C04083_ait.bhK.aQj();
        C04491_aqd.bNk.gR(string);
        c04083_ait.aCB().aUA();
        FairySoulWaypoints.iP(string);
        C04083_ait.bhZ.gR(string);
        if (c04083_ait.enableBaitList.isTrue()) {
            C04083_ait.bhx.aEp();
        }
        c04083_ait.deadCatWaypoints.aRw();
        c04083_ait.enigmaSoulWaypoints.aRw();
    }

    private List<C04439_ape> ap(List<C02419_VI> list) {
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        LinkedList<C04439_ape> linkedList = new LinkedList<C04439_ape>();
        for (int i = 0; i < list.size(); i += 20) {
            String string = C04570_asC.ki(c02505_Wp.a(list.get(i)));
            C04439_ape c04439_ape = this.b(linkedList, string);
            if (c04439_ape == null) {
                c04439_ape = new C04439_ape(string);
                linkedList.add(c04439_ape);
            }
            for (int j = i + 1; j < list.size() && j < i + 20; ++j) {
                c04439_ape.iy(c02505_Wp.a(list.get(j)));
            }
        }
        return linkedList;
    }

    private C04439_ape aSD() {
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        C04439_ape c04439_ape = new C04439_ape("\u00a72\u00a7lOther");
        C02555_Xm c02555_Xm = c02505_Wp.afC();
        String string = c02555_Xm == null ? "" : c02555_Xm.ajr();
        Matcher matcher = bEX.matcher(string);
        if (matcher.matches() && matcher.group().contains("Not active!")) {
            string = matcher.replaceAll("Cookie Buff \n\u00a7r\u00a77Not Active");
        }
        for (String string2 : new ArrayList<String>(Arrays.asList(string.split("\n")))) {
            if (string2.contains(bEW)) continue;
            matcher = bEY.matcher(C04570_asC.kk(string2));
            if (matcher.matches()) {
                String string3 = C04570_asC.ki(matcher.group("firstPart"));
                if (!string3.contains("\u00a7l")) {
                    string3 = " " + string3;
                }
                c04439_ape.iy(string3);
                string2 = matcher.group("secondPart");
            }
            if (!(string2 = C04570_asC.ki(string2)).contains("\u00a7l")) {
                string2 = " " + string2;
            }
            c04439_ape.iy(string2);
        }
        return c04439_ape;
    }

    private void aq(List<C04439_ape> list) {
        for (C04439_ape c04439_ape : list) {
            C04440_apf c04440_apf = null;
            for (String string : c04439_ape.aSz()) {
                if (C04570_asC.ki(string).isEmpty()) {
                    c04440_apf = null;
                    continue;
                }
                if (c04440_apf == null) {
                    c04440_apf = new C04440_apf(c04439_ape);
                    c04439_ape.a(c04440_apf);
                }
                c04440_apf.iy(string);
            }
        }
    }

    private void a(List<C04439_ape> list, C04441_apg c04441_apg) {
        String string = null;
        for (C04439_ape c04439_ape : list) {
            for (C04440_apf c04440_apf : c04439_ape.aMi()) {
                int n = c04440_apf.size();
                boolean bl = false;
                if (string != c04440_apf.aSA().getTitle()) {
                    bl = true;
                    ++n;
                }
                int n2 = c04441_apg.size();
                if (n >= 12) {
                    if (n2 >= 25) {
                        c04441_apg = new C04441_apg();
                        this.bFb.add(c04441_apg);
                        n2 = 1;
                    } else if (c04441_apg.size() > 0) {
                        c04441_apg.a(new C04442_aph("", C04446_apl.TEXT));
                    }
                    if (bl) {
                        string = c04440_apf.aSA().getTitle();
                        c04441_apg.a(new C04442_aph(string, C04446_apl.TITLE));
                        ++n2;
                    }
                    for (String string2 : c04440_apf.aSz()) {
                        if (n2 >= 25) {
                            c04441_apg = new C04441_apg();
                            this.bFb.add(c04441_apg);
                            n2 = 1;
                        }
                        c04441_apg.a(new C04442_aph(string2, C04446_apl.fromLine(string2)));
                        ++n2;
                    }
                    continue;
                }
                if (n2 + n > 25) {
                    c04441_apg = new C04441_apg();
                    this.bFb.add(c04441_apg);
                } else if (c04441_apg.size() > 0) {
                    c04441_apg.a(new C04442_aph("", C04446_apl.TEXT));
                }
                if (bl) {
                    string = c04440_apf.aSA().getTitle();
                    c04441_apg.a(new C04442_aph(string, C04446_apl.TITLE));
                }
                for (String string2 : c04440_apf.aSz()) {
                    c04441_apg.a(new C04442_aph(string2, C04446_apl.fromLine(string2)));
                }
            }
        }
    }

    public static void ar(List<C02419_VI> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean bl = false;
        ArrayList<C04447_apm> arrayList3 = new ArrayList<C04447_apm>();
        C04447_apm c04447_apm = null;
        boolean bl2 = true;
        for (int i = 0; i < list.size(); ++i) {
            String string;
            String string2;
            C02555_Xm c02555_Xm;
            C02419_VI c02419_VI = list.get(i);
            if (c02419_VI == null || (c02555_Xm = c02419_VI.Zb()) == null || c02555_Xm.aju() == null || (string2 = c02555_Xm.ajp()) == null) continue;
            if (string2.startsWith("     ")) {
                string = string2.trim();
                if ("Info".equals(string)) {
                    bl = true;
                }
            } else if (bl) {
                if (string2.startsWith(" ")) {
                    bl2 = true;
                    if (c04447_apm != null) {
                        c04447_apm.M(string2, c02555_Xm.ajr());
                    }
                } else if (string2.trim().isEmpty()) {
                    bl2 = true;
                } else {
                    if (bl2) {
                        c04447_apm = new C04447_apm();
                        c04447_apm.iE(string2);
                        arrayList3.add(c04447_apm);
                    } else {
                        c04447_apm.iE(string2);
                    }
                    bl2 = false;
                }
            }
            string2 = string2.trim();
            if (!string2.startsWith("Profile: ") || C04617_asx.isInTheRift()) continue;
            string = string2.replace("Profile: ", "").replaceAll(bEZ, "").trim();
            if (string.startsWith("Not Allowed")) {
                string = "Not Allowed To Quit Skyblock Ever Again";
            } else if (string.startsWith("Complain")) {
                string = "Complain Everyday";
            }
            if (string.equals(C04617_asx.getProfileName())) continue;
            C04083_ait.bhB.iz(string);
        }
        C04083_ait.bhB.as(arrayList3);
    }

    private void as(List<C04447_apm> list) {
        HashMap<String, C04447_apm> hashMap = new HashMap<String, C04447_apm>();
        for (C04447_apm c04447_apm : list) {
            hashMap.put(c04447_apm.getName(), c04447_apm);
        }
        this.bFc = hashMap;
    }

    public Optional<C04447_apm> iA(String string) {
        return Optional.ofNullable(this.bFc.get(string));
    }

    public static N05640_a iB(String string) {
        int n;
        Matcher matcher = bFa.matcher(string);
        if (!matcher.matches()) {
            return null;
        }
        try {
            n = Integer.parseInt(matcher.group("sbLvl"));
        }
        catch (Exception exception) {
            return null;
        }
        String string2 = matcher.group("rank");
        String string3 = matcher.group("name");
        String string4 = matcher.group("emblem");
        String string5 = matcher.group("gamemode");
        String string6 = matcher.group("faction");
        String string7 = matcher.group("dungeonClass");
        String string8 = matcher.group("classLevelRoman");
        return new N05640_a(n, string2, string3, string4, string5, string6, string7, string8);
    }

    private void setProfileName(String string) {
        this.profileName = string;
        C04617_asx.setProfileName(string);
    }

    public String getProfileName() {
        return this.profileName;
    }

    public static class N05640_a {
        private final int level;
        private final String bFf;
        private final String playerName;
        private final String bFg;
        private final String bFh;
        private final String bFi;
        private final String bFj;
        private final String bFk;

        public N05640_a(int n, String string, String string2, String string3, String string4, String string5, String string6, String string7) {
            this.level = n;
            this.bFf = string;
            this.playerName = string2;
            this.bFg = string3;
            this.bFh = string4;
            this.bFi = string5;
            this.bFj = string6;
            this.bFk = string7;
        }

        public int getLevel() {
            return this.level;
        }

        public String aSE() {
            return this.bFf;
        }

        public String getPlayerName() {
            return this.playerName;
        }

        public String aSF() {
            return this.bFg;
        }

        public String aSG() {
            return this.bFh;
        }

        public String aSH() {
            return this.bFi;
        }

        public String aSI() {
            return this.bFj;
        }

        public String aSJ() {
            return this.bFk;
        }
    }
}

