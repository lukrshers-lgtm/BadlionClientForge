/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07022_cB;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04433_apY
extends C04084_aiu {
    private final transient List<MutableInt> bGG = new ArrayList<MutableInt>();
    private transient String bNe = null;
    private transient Long bNf = null;
    private transient C04083_ait bGg;
    private transient int bGH = 0;
    private transient int bGI = 0;
    private transient List<String> dH;
    private transient List<String> bNg = new ArrayList<String>();

    public C04433_apY() {
        super("KuudraTimers", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.7f, 230.0f, 115.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_SWITCH);
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        return C04617_asx.isOnSkyblock() && this.bGg.isEnabled() && this.bGg.enableKuudraTimers.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableKuudraTimers.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Kuudra Splits", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        C05244_fo c05244_fo;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            if (this.bGH == 0 || this.bGI == 0) {
                this.aTk();
            }
            this.bn(this.bGH, this.bGI);
            int n = 3;
            int n2 = 0;
            for (String string : this.dH) {
                int n3 = n2++;
                while (n3 >= this.bGG.size()) {
                    this.bGG.add(new MutableInt(-1));
                }
                this.a(this.bGG.get(n3), 0.0f, (float)n, string, this.bGg.fancyFont.booleanValue(), C07022_cB.bIr);
                n += 11;
            }
            this.aEa();
        } else if (event instanceof C05223_fT) {
            this.aTk();
        } else if (event instanceof C05244_fo && (c05244_fo = (C05244_fo)event).kw().lb()) {
            this.aVH();
            this.bNg.clear();
        }
        super.onEvent(event);
    }

    public void jc(String string) {
        if (string.equals("[NPC] Elle: Okay adventurers, I will go and fish up Kuudra!")) {
            this.jd("Supplies");
        }
        if (string.equals("[NPC] Elle: OMG! Great work collecting my supplies!")) {
            this.jd("Build Ballista");
        }
        if (string.equals("[NPC] Elle: Phew! The Ballista is finally ready! It should be strong enough to tank Kuudra's blows now!")) {
            this.jd("Fuel Ballista");
        }
        if (string.endsWith("recovered a Fuel Cell and charged the Ballista! (100%)")) {
            this.jd("Killed");
        }
        if (string.equals("[NPC] Elle: What just happened!? Is this Kuudra's real lair?")) {
            this.jd("P5");
        }
        if (string.equals("[NPC] Elle: POW! SURELY THAT'S IT! I don't think he has any more in him!")) {
            this.aVH();
        }
        if (string.contains("        KUUDRA DOWN!")) {
            this.aVH();
        }
        if (string.contains("        DEFEAT")) {
            this.aVH();
        }
    }

    public void aTk() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add((Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + "Kuudra Splits:");
        if (C05125_db.getInstance().fD().isOpen()) {
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Supplies: " + (Object)((Object)C02489_WZ.GREEN) + "12:34:567");
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Build Ballista: " + (Object)((Object)C02489_WZ.GREEN) + "12:34:567");
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Fuel Ballista: " + (Object)((Object)C02489_WZ.YELLOW) + "12:34:567");
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Killed: " + (Object)((Object)C02489_WZ.YELLOW) + "12:34:567");
            this.dH = arrayList;
            this.bGH = this.ayh();
            this.bGI = this.ayg();
            return;
        }
        arrayList.addAll(this.bNg);
        if (this.bNe != null) {
            arrayList.add(this.fO(true));
        }
        if (arrayList.size() == 1) {
            arrayList.clear();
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

    private void jd(String string) {
        this.aVH();
        this.bNe = string;
        this.bNf = System.currentTimeMillis();
    }

    private void aVH() {
        if (this.bNe == null) {
            return;
        }
        this.bNg.add(this.fO(false));
        this.bNe = null;
    }

    private String fO(boolean bl) {
        if (this.bNe == null) {
            return null;
        }
        return (Object)((Object)C02489_WZ.GRAY) + this.bNe + ": " + (Object)((Object)(bl ? C02489_WZ.YELLOW : C02489_WZ.GREEN)) + C04433_apY.formatTime(System.currentTimeMillis() - this.bNf);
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

    public String aVI() {
        return this.bNe;
    }
}

