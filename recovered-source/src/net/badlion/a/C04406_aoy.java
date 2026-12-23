/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04405_aox;
import net.badlion.a.C04407_aoz;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public abstract class C04406_aoy {
    private final transient Map<C04617_asx.N05869_a, C04405_aox[]> bEm = new HashMap<C04617_asx.N05869_a, C04405_aox[]>();
    private final transient Map<String, C04405_aox> bEn = new HashMap<String, C04405_aox>();
    protected transient C02797_aCO color = null;
    protected transient boolean bEo = false;
    protected transient List<String> bEp = new ArrayList<String>();
    @C02746_aBQ
    private final Map<String, N05598_b> collectionStatusSave = new HashMap<String, N05598_b>();

    public abstract void aRt();

    public abstract boolean shouldRender();

    public void aRv() {
        this.aRt();
        for (C04405_aox[] c04405_aoxArray : this.bEm.values()) {
            for (C04405_aox c04405_aox : c04405_aoxArray) {
                this.bEn.put(c04405_aox.getIngameName(), c04405_aox);
            }
        }
    }

    public void aRw() {
        this.aRx();
    }

    private void aRx() {
        N05598_b n05598_b = this.collectionStatusSave.get(C04617_asx.getProfileName());
        if (n05598_b == null) {
            return;
        }
        for (C04405_aox[] c04405_aoxArray : this.bEm.values()) {
            for (C04405_aox c04405_aox : c04405_aoxArray) {
                C04405_aox.N05595_a n05595_a = n05598_b.io(c04405_aox.getApiName());
                if (n05595_a == null) continue;
                c04405_aox.a(n05595_a);
            }
        }
    }

    private void aRy() {
        N05598_b n05598_b = this.collectionStatusSave.get(C04617_asx.getProfileName());
        if (n05598_b == null) {
            n05598_b = new N05598_b(null);
            this.collectionStatusSave.put(C04617_asx.getProfileName(), n05598_b);
        }
        n05598_b.clear();
        for (C04405_aox[] c04405_aoxArray : this.bEm.values()) {
            for (C04405_aox c04405_aox : c04405_aoxArray) {
                n05598_b.a(c04405_aox.getApiName(), c04405_aox.aRu());
            }
        }
    }

    public void cZ(float f2) {
        if (!C04617_asx.isInTheRift() || !this.shouldRender()) {
            return;
        }
        C04617_asx.N05869_a n05869_a = C04617_asx.getCurrentRiftArea();
        if (n05869_a == null) {
            return;
        }
        C04405_aox[] c04405_aoxArray = this.bEm.get((Object)n05869_a);
        if (c04405_aoxArray == null) {
            return;
        }
        for (C04405_aox c04405_aox : c04405_aoxArray) {
            c04405_aox.a(f2, this.color);
        }
    }

    public void in(String string) {
        if (this.bEp.contains(string)) {
            C04405_aox c04405_aox = this.t(this.bEm.values());
            if (c04405_aox == null) {
                return;
            }
            c04405_aox.a(C04405_aox.N05595_a.COLLECTED);
            this.aRy();
        }
    }

    public void KO() {
        Object object;
        if (!C04617_asx.isInTheRift() || C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().Zi() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            return;
        }
        List<N05597_a> list = this.aRz();
        List<C04617_asx.N05869_a> list2 = this.fI(this.bEo);
        boolean bl = false;
        List<C04617_asx.N05869_a> list3 = this.aRA();
        for (C04617_asx.N05869_a object2 : list3) {
            if (!this.bEm.containsKey((Object)object2)) continue;
            for (C04405_aox c04405_aox : this.bEm.get((Object)object2)) {
                c04405_aox.a(C04405_aox.N05595_a.UNKNOWN);
                bl = true;
            }
        }
        for (N05597_a n05597_a : list) {
            object = this.bEn.get(n05597_a.getName());
            if (object == null) continue;
            ((C04405_aox)object).a(n05597_a.isCompleted() ? C04405_aox.N05595_a.COLLECTED : C04405_aox.N05595_a.NOT_COLLECTED);
            bl = true;
        }
        for (C04617_asx.N05869_a n05869_a : list2) {
            if (!this.bEm.containsKey((Object)n05869_a)) continue;
            for (C04405_aox c04405_aox : this.bEm.get((Object)n05869_a)) {
                c04405_aox.a(C04405_aox.N05595_a.COLLECTED);
                bl = true;
            }
        }
        for (C04617_asx.N05869_a n05869_a : list3) {
            object = this.bEm.get((Object)n05869_a);
            if (object == null) continue;
            for (Object object2 : object) {
                if (((C04405_aox)object2).aRu() != C04405_aox.N05595_a.UNKNOWN) continue;
                ((C04405_aox)object2).a(C04405_aox.N05595_a.COLLECTED);
                bl = true;
            }
        }
        if (bl) {
            this.aRy();
        }
    }

    private C04405_aox t(Collection<C04405_aox[]> collection) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return null;
        }
        double d2 = c02374_UQ.lO();
        double d3 = c02374_UQ.lP();
        double d4 = c02374_UQ.lQ();
        double d5 = Double.POSITIVE_INFINITY;
        C04405_aox c04405_aox = null;
        for (C04405_aox[] c04405_aoxArray : collection) {
            for (C04405_aox c04405_aox2 : c04405_aoxArray) {
                double d6 = c04405_aox2.R(d2, d3, d4);
                if (!(d6 < d5)) continue;
                d5 = d6;
                c04405_aox = c04405_aox2;
            }
        }
        return c04405_aox;
    }

    private List<N05597_a> aRz() {
        ArrayList<N05597_a> arrayList;
        block5: {
            arrayList = new ArrayList<N05597_a>();
            C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
            if (c02437_Va.ZR() == null) break block5;
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
            if (string.equals("Rift Guide")) {
                for (C02444_Vh c02444_Vh : c02437_Va.getContents()) {
                    List<String> list;
                    if (c02444_Vh.isEmpty() || (list = c02444_Vh.dB(false)).size() < 10) continue;
                    for (String string2 : list) {
                        this.a(arrayList, string2);
                    }
                }
            } else {
                for (C02444_Vh c02444_Vh : c02437_Va.getContents()) {
                    if (c02444_Vh.isEmpty()) continue;
                    String string3 = c02444_Vh.getDisplayName();
                    this.a(arrayList, string3);
                }
            }
        }
        return arrayList;
    }

    private void a(List<N05597_a> list, String string) {
        if ((string = C02489_WZ.getTextWithoutFormattingCodes(string).trim()).startsWith("\u2714")) {
            if (!(string = string.replace("\u2714", "").trim()).startsWith("Enigma: ") && !string.startsWith("Montezuma")) {
                return;
            }
            list.add(new N05597_a(true, string));
            return;
        }
        if (string.startsWith("\u21e8")) {
            string = string.replace("\u21e8", "").trim();
        }
        if (!string.startsWith("Enigma: ") && !string.startsWith("Montezuma")) {
            return;
        }
        list.add(new N05597_a(false, string));
    }

    private List<C04617_asx.N05869_a> fI(boolean bl) {
        String string;
        ArrayList<C04617_asx.N05869_a> arrayList = new ArrayList<C04617_asx.N05869_a>();
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        if (c02437_Va.ZR() != null && (string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR())).equals("Rift Guide")) {
            for (C02444_Vh c02444_Vh : c02437_Va.getContents()) {
                List<String> list;
                if (c02444_Vh.isEmpty() || (list = c02444_Vh.dB(false)).size() < 10) continue;
                block1: for (String string2 : list) {
                    String string3 = C02489_WZ.getTextWithoutFormattingCodes(string2);
                    if (!string3.equals("IT'S ALL DONE!") && (!bl || !string3.equals("Enigma Souls: 8/8"))) continue;
                    String string4 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
                    for (C04617_asx.N05869_a n05869_a : C04617_asx.N05869_a.values()) {
                        if (!string4.startsWith(n05869_a.getIngameName())) continue;
                        arrayList.add(n05869_a);
                        continue block1;
                    }
                }
            }
        }
        return arrayList;
    }

    private List<C04617_asx.N05869_a> aRA() {
        String string;
        ArrayList<C04617_asx.N05869_a> arrayList = new ArrayList<C04617_asx.N05869_a>();
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        if (c02437_Va.ZR() != null && (string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR())).equals("Rift Guide")) {
            block0: for (C02444_Vh c02444_Vh : c02437_Va.getContents()) {
                List<String> list;
                if (c02444_Vh.isEmpty() || (list = c02444_Vh.dB(false)).size() < 10) continue;
                for (String string2 : list) {
                    String string3 = C02489_WZ.getTextWithoutFormattingCodes(string2);
                    if (!string3.startsWith("\u2714")) continue;
                    String string4 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
                    for (C04617_asx.N05869_a n05869_a : C04617_asx.N05869_a.values()) {
                        if (!string4.startsWith(n05869_a.getIngameName())) continue;
                        arrayList.add(n05869_a);
                        continue block0;
                    }
                }
            }
        }
        return arrayList;
    }

    protected void a(C04617_asx.N05869_a n05869_a, C04405_aox ... c04405_aoxArray) {
        this.bEm.put(n05869_a, c04405_aoxArray);
    }

    private static class N05598_b {
        @C02746_aBQ
        private final Map<String, C04405_aox.N05595_a> waypointStatus = new HashMap<String, C04405_aox.N05595_a>();

        private N05598_b() {
        }

        public C04405_aox.N05595_a io(String string) {
            return this.waypointStatus.get(string);
        }

        public void a(String string, C04405_aox.N05595_a n05595_a) {
            this.waypointStatus.put(string, n05595_a);
        }

        public void clear() {
            this.waypointStatus.clear();
        }

        /* synthetic */ N05598_b(C04407_aoz c04407_aoz) {
            this();
        }
    }

    private static class N05597_a {
        private final boolean bty;
        private final String name;

        public N05597_a(boolean bl, String string) {
            this.bty = bl;
            this.name = string;
        }

        public boolean isCompleted() {
            return this.bty;
        }

        public String getName() {
            return this.name;
        }
    }
}

