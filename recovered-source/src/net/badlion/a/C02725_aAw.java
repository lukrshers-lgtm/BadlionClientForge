/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C02119_Pa;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02678_aAB;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02688_aAL;
import net.badlion.a.C02690_aAN;
import net.badlion.a.C02692_aAP;
import net.badlion.a.C02694_aAR;
import net.badlion.a.C02696_aAT;
import net.badlion.a.C02698_aAV;
import net.badlion.a.C02700_aAX;
import net.badlion.a.C02702_aAZ;
import net.badlion.a.C02724_aAv;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C02728_aAz;
import net.badlion.a.C02757_aBb;
import net.badlion.a.C02759_aBd;
import net.badlion.a.C02762_aBg;
import net.badlion.a.C02771_aBp;
import net.badlion.a.C02772_aBq;
import net.badlion.a.C03679_abM;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02725_aAw {
    private static final Logger LOGGER = LogManager.getLogger(C02725_aAw.class);
    private static final int cqB = 20;
    private final Map<N03633_a, C02724_aAv> cqC = new LinkedHashMap<N03633_a, C02724_aAv>();
    private final Map<C02491_Wb.N03367_a, C02726_aAx> cqD = new EnumMap<C02491_Wb.N03367_a, C02726_aAx>(C02491_Wb.N03367_a.class);
    private final Map<C02491_Wb.N03367_a, C02726_aAx> cqE = new EnumMap<C02491_Wb.N03367_a, C02726_aAx>(C02491_Wb.N03367_a.class);
    private final C02678_aAB cqF = new C02678_aAB(this);
    private final C02759_aBd cqG = new C02759_aBd();
    private final C02757_aBb cqH = new C02757_aBb();

    public C02725_aAw() {
        this.a(false, new C02698_aAV(), new C02696_aAT(), new C02688_aAL(), new C02692_aAP(), new C02700_aAX(), new C02702_aAZ());
        this.a(true, new C02698_aAV(), new C02696_aAT(), new C02690_aAN(), new C02694_aAR(), new C02700_aAX(), new C02702_aAZ());
    }

    private void a(boolean bl, C02726_aAx ... c02726_aAxArray) {
        for (C02726_aAx c02726_aAx : c02726_aAxArray) {
            if (bl) {
                this.cqE.put(c02726_aAx.bpt(), c02726_aAx);
                continue;
            }
            this.cqD.put(c02726_aAx.bpt(), c02726_aAx);
        }
    }

    public void update() {
        this.cqF.update();
        int n = 0;
        for (C02724_aAv c02724_aAv : this.cqC.values()) {
            if (!c02724_aAv.bpm()) continue;
            ++n;
        }
        if (n >= 20) {
            this.bpo();
        }
    }

    public void invalidateAll() {
        this.cqH.bpE();
        this.cqC.clear();
        this.cqF.clear();
        LOGGER.debug("Cleared all skin overlays");
    }

    public void bpo() {
        this.cqH.bpE();
        this.cqF.clear();
        int n = this.cqC.size();
        Iterator<C02724_aAv> iterator = this.cqC.values().iterator();
        while (iterator.hasNext()) {
            C02724_aAv c02724_aAv = iterator.next();
            if (c02724_aAv.bpl()) {
                iterator.remove();
                continue;
            }
            c02724_aAv.clearIdentifiers();
        }
        int n2 = this.cqC.size();
        LOGGER.debug("Cleared expired skin overlays: {}  -> {}", (Object)n, (Object)n2);
    }

    public void JM() {
        C03679_abM c03679_abM = C05125_db.getInstance().getActiveModProfile().getSkinsMod();
        if (c03679_abM.isEnabled() && this.cqH.isSupported()) {
            this.cqH.JM();
        }
        if (C05125_db.iV.isPresent()) {
            C05125_db.iV.get().Wg();
        }
    }

    public void a(C02366_UI c02366_UI, boolean bl, boolean bl2, int n, int n2) {
        boolean bl3;
        C02119_Pa c02119_Pa = C05125_db.jA;
        boolean bl4 = c02119_Pa != null && c02119_Pa.ei();
        boolean bl5 = bl3 = C05125_db.iV.isPresent() && C05125_db.iV.get().Wb();
        if (bl4 || bl3) {
            return;
        }
        C02491_Wb c02491_Wb = c02366_UI.Wz();
        C02724_aAv c02724_aAv = this.c(c02366_UI.WA(), bl);
        if (c02491_Wb == null || c02724_aAv == null || !c02724_aAv.isCompleted()) {
            return;
        }
        for (C02491_Wb.N03367_a n03367_a : C02491_Wb.N03367_a.BODY_PARTS) {
            C02726_aAx c02726_aAx;
            if (!C03679_abM.b(n03367_a) || (c02726_aAx = this.a(n03367_a, bl)) == null && c02724_aAv.c(n03367_a)) continue;
            if (bl2 && this.cqH.isSupported()) {
                C02685_aAI c02685_aAI = c02724_aAv.d(n03367_a);
                this.cqH.a(new C02762_aBg(c02366_UI, c02685_aAI, c02726_aAx, n2));
                continue;
            }
            this.cqG.a(c02366_UI, c02724_aAv, c02726_aAx, n, n2, false);
        }
    }

    public void a(C02374_UQ c02374_UQ, boolean bl, int n, int n2, boolean bl2) {
        if (!C05125_db.getInstance().getActiveModProfile().getSkinsMod().isEnabled()) {
            return;
        }
        C02724_aAv c02724_aAv = this.c(c02374_UQ.WA(), bl);
        C02491_Wb c02491_Wb = c02374_UQ.Wz();
        if (c02491_Wb == null || c02724_aAv == null || !c02724_aAv.isCompleted()) {
            return;
        }
        for (C02491_Wb.N03367_a n03367_a : C02491_Wb.N03367_a.BODY_PARTS) {
            if (!C03679_abM.b(n03367_a)) continue;
            C02726_aAx c02726_aAx = this.a(n03367_a, bl);
            if (!c02724_aAv.c(n03367_a) || !c02491_Wb.a(c02726_aAx.bpt()).JV()) continue;
            this.cqG.a(c02374_UQ, c02724_aAv, c02726_aAx, n, n2, false, bl2);
        }
    }

    public void b(boolean bl, int n, int n2) {
        this.a(C02491_Wb.N03367_a.PLAYER_RIGHT_ARMWEAR, bl, n, n2);
    }

    public void c(boolean bl, int n, int n2) {
        this.a(C02491_Wb.N03367_a.PLAYER_LEFT_ARMWEAR, bl, n, n2);
    }

    private void a(C02491_Wb.N03367_a n03367_a, boolean bl, int n, int n2) {
        if (!C03679_abM.b(n03367_a)) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02491_Wb c02491_Wb = c02374_UQ.Wz();
        C02724_aAv c02724_aAv = this.c(c02374_UQ.WA(), bl);
        C02726_aAx c02726_aAx = this.a(n03367_a, bl);
        if (c02491_Wb != null && c02724_aAv != null && c02724_aAv.isCompleted() && c02724_aAv.c(n03367_a) && c02491_Wb.a(c02726_aAx.bpt()).JV()) {
            this.cqG.a(c02374_UQ, c02724_aAv, c02726_aAx, n, n2, true);
        }
    }

    private C02724_aAv c(C02474_WK c02474_WK, boolean bl) {
        if (c02474_WK.eE() == -1) {
            LOGGER.debug("Skin overlay texture not loaded: {}", (Object)c02474_WK.ait());
            return null;
        }
        N03633_a n03633_a = N03633_a.d(c02474_WK, bl);
        C02724_aAv c02724_aAv = this.cqC.get(n03633_a);
        if (c02724_aAv == null) {
            try {
                C02771_aBp c02771_aBp = C05125_db.jj.x(c02474_WK);
                c02724_aAv = new C02724_aAv();
                this.cqC.put(n03633_a, c02724_aAv);
                this.a(c02724_aAv, c02771_aBp, bl);
            }
            catch (C02772_aBq c02772_aBq) {
                LOGGER.debug("Could not get image access: {}", (Object)c02772_aBq.getMessage());
            }
            catch (Exception exception) {
                LOGGER.warn("Could not load skin overlay: {}", (Object)exception.getMessage());
            }
        } else {
            c02724_aAv.bpn();
        }
        return c02724_aAv;
    }

    private void a(C02724_aAv c02724_aAv, C02771_aBp c02771_aBp, boolean bl) {
        C02728_aAz c02728_aAz = new C02728_aAz(c02724_aAv, bl, c02771_aBp);
        this.cqF.a(c02728_aAz);
    }

    public C02726_aAx a(C02491_Wb.N03367_a n03367_a, boolean bl) {
        if (bl) {
            return this.cqE.get((Object)n03367_a);
        }
        return this.cqD.get((Object)n03367_a);
    }

    private static class N03633_a {
        private final C02474_WK aAK;
        private final int aaS;
        private final boolean cqI;

        private N03633_a(C02474_WK c02474_WK, int n, boolean bl) {
            this.aAK = c02474_WK;
            this.aaS = n;
            this.cqI = bl;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N03633_a n03633_a = (N03633_a)object;
            return this.aaS == n03633_a.aaS && this.cqI == n03633_a.cqI && Objects.equals(this.aAK, n03633_a.aAK);
        }

        public int hashCode() {
            return Objects.hash(this.aAK, this.aaS, this.cqI);
        }

        public static N03633_a d(C02474_WK c02474_WK, boolean bl) {
            return new N03633_a(c02474_WK, c02474_WK.eE(), bl);
        }
    }
}

