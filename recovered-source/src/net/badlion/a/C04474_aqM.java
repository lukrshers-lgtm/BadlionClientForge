/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04152_akI;
import net.badlion.a.C04153_akJ;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04475_aqN;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07022_cB;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04474_aqM
extends C04084_aiu {
    private static final String bQm = "https://assets.badlion.net/mods/dungeon-timers.json";
    private static final Logger LOGGER = LogManager.getLogger(C04474_aqM.class);
    public static final Map<C04153_akJ, C04152_akI> bQn = new HashMap<C04153_akJ, C04152_akI>();
    private final transient MutableInt[] bHM = new MutableInt[15];
    private transient Map<C04153_akJ, N05676_a> bQo = new HashMap<C04153_akJ, N05676_a>();
    private transient C04083_ait bGg;
    private transient int bGH = 0;
    private transient int bGI = 0;
    private transient List<String> dH;
    private transient int bGJ = 0;
    private transient C02599_Yd aVd;

    public C04474_aqM() {
        super("DungeonTimers", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.7f, 245.0f, 161.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        C07068_t.c(bQm, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                LOGGER.warn("Failed to fetch dungeon timers: " + (Object)((Object)n08665_a.bAs()));
                return;
            }
            this.bQo = (Map)C05125_db.iR.fromJson(n08665_a.getContent(), new C04475_aqN(this).getType());
        });
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        if (this.bGg.isEnabled() && this.bGg.enableDungeonTimers.isTrue()) {
            return C04617_asx.isInDungeon() || this.bGg.dungeonTimersShowStats.isTrue() && C04617_asx.isOnSkyblock();
        }
        return false;
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.dungeonTimersShowStats.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dungeon Timers - Show Timer Stats", new Object[0]);
    }

    public void b(C04146_akC c04146_akC) {
        if (c04146_akC == null) {
            return;
        }
        List<C04153_akJ> list = C04153_akJ.getTimers(c04146_akC);
        Object object = list.iterator();
        while (object.hasNext()) {
            C04153_akJ c04153_akJ = object.next();
            C04152_akI c04152_akI = C04361_aoF.aRU().aRP().c(c04153_akJ);
            bQn.put(c04153_akJ, c04152_akI);
        }
        if (this.bGg.enableDungeonTimers.isTrue() && this.bQo.isEmpty() && (object = C05125_db.minecraft.UQ()) != null) {
            C05125_db.jp.b(() -> C04474_aqM.n((C02374_UQ)object), 35L);
        }
    }

    public void aXz() {
        this.f(C04153_akJ.BLOOD_OPEN);
        C04146_akC c04146_akC = C04083_ait.bhE.aJf();
        if (c04146_akC == null) {
            return;
        }
        switch (c04146_akC) {
            case FLOOR_III: {
                this.f(C04153_akJ.F3_BOSS_ENTERED);
                break;
            }
            case FLOOR_IV: {
                this.f(C04153_akJ.F4_THORN_ENTERED);
                break;
            }
            case FLOOR_V: {
                this.f(C04153_akJ.F5_LIVID_ENTERED);
                break;
            }
            case FLOOR_VI: {
                this.f(C04153_akJ.F6_ENTRY);
                break;
            }
            case FLOOR_VII: {
                this.f(C04153_akJ.F7_ENTRY);
            }
        }
    }

    public void aXA() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (this.aVd == null) {
            this.aVd = c02599_Yd;
        } else if (!this.aVd.equals(c02599_Yd)) {
            this.aVd = c02599_Yd;
            C04083_ait.bhr.save();
            for (Map.Entry<C04153_akJ, C04152_akI> entry : bQn.entrySet()) {
                entry.getValue().d(entry.getKey());
            }
            if (!C04617_asx.isInDungeon()) {
                bQn.clear();
            }
        }
    }

    public void aXB() {
        this.e(C04153_akJ.BLOOD_OPEN);
        this.f(C04153_akJ.BLOOD_CLEAR);
    }

    public void aXC() {
        this.e(C04153_akJ.BLOOD_CLEAR);
    }

    public void aXD() {
        C04146_akC c04146_akC = C04083_ait.bhE.aJf();
        if (c04146_akC == null) {
            return;
        }
        switch (c04146_akC) {
            case FLOOR_III: {
                this.e(C04153_akJ.F3_BOSS_ENTERED);
                break;
            }
            case FLOOR_IV: {
                this.e(C04153_akJ.F4_THORN_ENTERED);
                break;
            }
            case FLOOR_V: {
                this.e(C04153_akJ.F5_LIVID_ENTERED);
                break;
            }
            case FLOOR_VI: {
                this.e(C04153_akJ.F6_ENTRY);
                break;
            }
            case FLOOR_VII: {
                this.e(C04153_akJ.F7_ENTRY);
            }
        }
    }

    private void e(C04153_akJ c04153_akJ) {
        C04152_akI c04152_akI = bQn.get((Object)c04153_akJ);
        if (c04152_akI != null) {
            c04152_akI.a(c04153_akJ, System.currentTimeMillis());
        }
    }

    private void f(C04153_akJ c04153_akJ) {
        C04152_akI c04152_akI = bQn.get((Object)c04153_akJ);
        if (c04152_akI != null) {
            c04152_akI.L(System.currentTimeMillis());
        }
    }

    @Override
    public boolean apJ() {
        return false;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            if (this.bGH == 0 || this.bGI == 0) {
                this.aTk();
            }
            this.bn(this.bGH, this.bGI);
            int n = 3;
            for (String string : this.dH) {
                this.a(this.bHM[this.bGJ++], 0.0f, (float)n, string, this.bGg.fancyFont.booleanValue(), C07022_cB.bIr);
                n += 11;
            }
            this.aEa();
            this.bGJ = 0;
        } else if (event instanceof C05223_fT) {
            this.aTk();
        }
        super.onEvent(event);
    }

    public void jc(String string) {
        if (string.startsWith("[") && (string.contains("BOSS") || string.contains("CROWD"))) {
            for (Map.Entry<C04153_akJ, C04152_akI> entry : bQn.entrySet()) {
                N05676_a n05676_a;
                C04153_akJ c04153_akJ = entry.getKey();
                if (c04153_akJ == C04153_akJ.BLOOD_CLEAR || c04153_akJ == C04153_akJ.BLOOD_OPEN || (n05676_a = this.bQo.get((Object)c04153_akJ)) == null) continue;
                C04152_akI c04152_akI = entry.getValue();
                if (!c04152_akI.isStarted() && n05676_a.jz(string)) {
                    c04152_akI.L(System.currentTimeMillis());
                    continue;
                }
                if (!c04152_akI.isFinished() && c04152_akI.isStarted() && n05676_a.jA(string)) {
                    c04152_akI.a(c04153_akJ, System.currentTimeMillis());
                    continue;
                }
                if (c04152_akI.aJT() || !n05676_a.jy(string)) continue;
                c04152_akI.fp(true);
            }
        }
    }

    public List<Map.Entry<C04153_akJ, C04152_akI>> aXE() {
        ArrayList<Map.Entry<C04153_akJ, C04152_akI>> arrayList = new ArrayList<Map.Entry<C04153_akJ, C04152_akI>>(bQn.entrySet());
        Collections.sort(arrayList, (entry, entry2) -> {
            C04152_akI c04152_akI = (C04152_akI)entry.getValue();
            C04152_akI c04152_akI2 = (C04152_akI)entry2.getValue();
            if (c04152_akI.isActive() && !c04152_akI2.isActive()) {
                return -1;
            }
            if (!c04152_akI.isActive() && c04152_akI2.isActive()) {
                return 1;
            }
            return Long.compare(((C04152_akI)entry.getValue()).aJQ(), ((C04152_akI)entry2.getValue()).aJQ());
        });
        return arrayList;
    }

    public void aTk() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (C05125_db.getInstance().fD().isOpen()) {
            arrayList.add((Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + "Example Floor");
            for (int i = 0; i < 6; ++i) {
                this.a(arrayList, true, null, null);
            }
            this.dH = arrayList;
            this.bGH = this.ayh();
            this.bGI = this.ayg();
            return;
        }
        C04146_akC c04146_akC = C04083_ait.bhE.aJf();
        if (C04617_asx.isInDungeon() && c04146_akC != null) {
            arrayList.add((Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + c04146_akC.getNameTranslated());
            for (Map.Entry entry : this.aXE()) {
                this.a(arrayList, false, (C04153_akJ)((Object)entry.getKey()), (C04152_akI)entry.getValue());
            }
        } else if (this.bGg.dungeonTimersShowStats.isTrue() && this.bGg.selectedTimer != null) {
            C04152_akI c04152_akI = C04361_aoF.aRU().aRP().c(this.bGg.selectedTimer);
            arrayList.add((Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + this.bGg.selectedTimer.getName());
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Best Time: " + (c04152_akI.aJO() > 0L ? (Object)((Object)C02489_WZ.GREEN) + C04474_aqM.formatTime(c04152_akI.aJO()) : (Object)((Object)C02489_WZ.WHITE) + "N/A"));
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Worst Time: " + (c04152_akI.aJP() > 0L ? (Object)((Object)C02489_WZ.RED) + C04474_aqM.formatTime(c04152_akI.aJP()) : (Object)((Object)C02489_WZ.WHITE) + "N/A"));
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Average: " + (c04152_akI.aJO() > 0L && c04152_akI.aJP() > 0L ? (Object)((Object)C02489_WZ.WHITE) + C04474_aqM.formatTime((c04152_akI.aJP() + c04152_akI.aJO()) / 2L) : (Object)((Object)C02489_WZ.WHITE) + "N/A"));
        }
        double d2 = 0.0;
        int n = 3;
        for (String string : arrayList) {
            double d3 = this.iJ(string);
            d2 = Math.max(d3, d2);
            n += 11;
        }
        this.dH = arrayList;
        this.bGH = (int)(d2 * 2.0) + 2;
        this.bGI = n * 2 + 2;
    }

    public void a(List<String> list, boolean bl, C04153_akJ c04153_akJ, C04152_akI c04152_akI) {
        if (bl) {
            list.add((Object)((Object)C02489_WZ.GRAY) + "Example Timer: " + (Object)((Object)C02489_WZ.GREEN) + C04474_aqM.formatTime(0L));
            return;
        }
        C02489_WZ c02489_WZ = c04152_akI.aJO() > 0L ? (c04152_akI.aJQ() < c04152_akI.aJO() || c04152_akI.aJV() ? C02489_WZ.GREEN : (!c04152_akI.aJV() && c04152_akI.aJQ() == c04152_akI.aJO() ? C02489_WZ.YELLOW : C02489_WZ.RED)) : C02489_WZ.GREEN;
        String string = C04474_aqM.formatTime(c04152_akI.aJQ());
        if (c04152_akI.aJT()) {
            string = string + (Object)((Object)C02489_WZ.RED) + C02489_WZ.BOLD.toString() + " (\u2715)";
        }
        list.add((Object)((Object)C02489_WZ.GRAY) + c04153_akJ.getName() + ": " + (Object)((Object)c02489_WZ) + string);
    }

    public static String formatTime(long l) {
        long l2 = l / 1000L % 60L;
        long l3 = l / 60000L % 60L;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((l %= 1000L) / 100L);
        stringBuilder.append((l %= 100L) / 10L).append(l % 10L);
        return String.format(Locale.ROOT, "%02d:%02d.%s", l3, l2, stringBuilder);
    }

    public double iJ(String string) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    private static /* synthetic */ void n(C02374_UQ c02374_UQ) {
        C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.b("[BLC] ", C02489_WZ.GOLD, 2), C06942_ab.a(C01883_LC.b("It appears that some important data failed to load, without it certain dungeon timers won't work. Try to restart your client to fix this problem.", new Object[0]), C02489_WZ.RED));
        c02374_UQ.f(c02555_Xm);
        c02374_UQ.b("note.bass", 1.0f, 0.5f);
    }

    @C02744_aBO
    public static class N05676_a {
        private final List<String> failed;
        private final List<String> started;
        private final List<String> ended;

        public N05676_a(List<String> list, List<String> list2, List<String> list3) {
            this.failed = list;
            this.started = list2;
            this.ended = list3;
        }

        public boolean jy(String string) {
            for (String string2 : this.failed) {
                if (!string.equalsIgnoreCase(string2) && !string.toLowerCase(Locale.ROOT).contains(string2.toLowerCase(Locale.ROOT))) continue;
                return true;
            }
            return false;
        }

        public boolean jz(String string) {
            for (String string2 : this.started) {
                if (!string.equalsIgnoreCase(string2) && !string.toLowerCase(Locale.ROOT).contains(string2.toLowerCase(Locale.ROOT))) continue;
                return true;
            }
            return false;
        }

        public boolean jA(String string) {
            for (String string2 : this.ended) {
                if (!string.equalsIgnoreCase(string2) && !string.toLowerCase(Locale.ROOT).contains(string2.toLowerCase(Locale.ROOT))) continue;
                return true;
            }
            return false;
        }
    }
}

