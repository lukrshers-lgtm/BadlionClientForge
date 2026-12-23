/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02602_Yg;
import net.badlion.a.C03264_aLE;
import net.badlion.a.C03271_aLL;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03270_aLK
extends C03343_aMe {
    private static final Logger LOGGER = LogManager.getLogger(C03270_aLK.class);
    final C03344_aMf<C06908_U> cOd = new C03344_aMf();
    final C03344_aMf<C06908_U> cOe = new C03344_aMf();
    final C03344_aMf<C06908_U> cOf = new C03344_aMf();
    final C03344_aMf<C06908_U> cOg = new C03344_aMf();
    final C03344_aMf<C06908_U> cOh = new C03344_aMf();
    final C03344_aMf<C06908_U> cOi = new C03344_aMf();
    final C03344_aMf<Map<String, C06908_U>> cOj = new C03344_aMf();
    final C03344_aMf<Map<String, C06908_U>> cOk = new C03344_aMf();
    final C03344_aMf<Map<String, C06908_U>> cOl = new C03344_aMf();
    final C03344_aMf<Map<C02602_Yg, C06908_U>> cOm = new C03344_aMf();
    final C03344_aMf<Map<C02538_XV, C06908_U>> cOn = new C03344_aMf();
    final C03344_aMf<Map<C02538_XV, C06908_U>> cOo = new C03344_aMf();
    final C03344_aMf<Map<C02538_XV, C06908_U>> cOp = new C03344_aMf();
    final C03344_aMf<C06908_U> cOq = new C03344_aMf();
    final C03344_aMf<C06908_U> cOr = new C03344_aMf();
    final C03344_aMf<C06908_U> cOs = new C03344_aMf();
    final C03344_aMf<C06908_U> cOt = new C03344_aMf();
    final C03344_aMf<C06908_U> cOu = new C03344_aMf();
    final C03344_aMf<C06908_U> cOv = new C03344_aMf();
    final C03344_aMf<C06908_U> cOw = new C03344_aMf();
    final C03344_aMf<List<String>> cOx = new C03344_aMf();
    final C03344_aMf<Integer> cOy = new C03344_aMf();
    final C03344_aMf<C03264_aLE.N04298_a> cOz = new C03344_aMf<C03264_aLE.N04298_a>().Y(C03264_aLE.N04298_a.VANILLA);
    final C03344_aMf<Map<String, List<C03345_aMg>>> cOA = new C03344_aMf();
    private final Map<N04307_c, C06908_U> cOB = new ConcurrentHashMap<N04307_c, C06908_U>();
    public N04305_a cOC;

    @Override
    protected void bED() {
        this.a("particle.water", this.cOd, C03355_aMq.cQr);
        this.a("particle.portal", this.cOe, C03355_aMq.cQr);
        this.a("fog.nether", this.cOf, C03355_aMq.cQr);
        this.a("fog.end", this.cOg, C03355_aMq.cQr);
        this.a("sky.end", this.cOh, C03355_aMq.cQr);
        this.a("lilypad", this.cOi, C03355_aMq.cQr);
        this.a("egg.shell.", this.cOk, C03355_aMq.c(C03355_aMq.cQr));
        this.a("egg.spots.", this.cOl, C03355_aMq.c(C03355_aMq.cQr));
        this.a("potion.", this.cOj, C03355_aMq.b(C03355_aMq.cQs, C03355_aMq.cQr));
        this.a("map.", this.cOm, this.a(C03355_aMq.q(C02602_Yg.aPS.toArray(new C02602_Yg[0])), C03355_aMq.cQr));
        this.a("sheep.", this.cOn, this.a(C03355_aMq.q(C02538_XV.values()), C03355_aMq.cQr));
        this.a("collar.", this.cOo, this.a(C03355_aMq.q(C02538_XV.values()), C03355_aMq.cQr));
        this.a("dye.", this.cOp, this.a(C03355_aMq.q(C02538_XV.values()), C03355_aMq.cQr));
        this.a("text.xpbar", this.cOq, C03355_aMq.cQr);
        this.a("text.boss", this.cOr, C03355_aMq.cQr);
        this.a("text.sign", this.cOs, C03355_aMq.cQr);
        this.a("screen.loading", this.cOt, C03355_aMq.cQr);
        this.a("screen.loading.bar", this.cOu, C03355_aMq.cQr);
        this.a("screen.loading.progress", this.cOw, C03355_aMq.cQr);
        this.a("screen.loading.outline", this.cOv, C03355_aMq.cQr);
        this.a("screen.loading.blend", this.cOx, C03355_aMq.a(C03355_aMq.cQs));
        this.a("xporb.time", this.cOy, C03355_aMq.cQp);
        this.a("palette.format", this.cOz, C03355_aMq.q(C03264_aLE.N04298_a.values()));
        this.a("palette.block.", this.cOA, C03355_aMq.c(C03355_aMq.a(C03355_aMq.cQx)));
    }

    private <K, V> C03354_aMp<Map<K, V>> a(C03354_aMp<K> c03354_aMp, C03354_aMp<V> c03354_aMp2) {
        return new C03271_aLL(this, c03354_aMp, c03354_aMp2);
    }

    private void bFM() {
        int n;
        List<String> list = this.cOx.get();
        if (list != null && ((n = list.size()) == 2 || n == 4)) {
            int n2 = N04306_b.getBlendstateByName(list.get(0));
            int n3 = N04306_b.getBlendstateByName(list.get(1));
            int n4 = n2;
            int n5 = n3;
            if (n == 4) {
                n4 = N04306_b.getBlendstateByName(list.get(2));
                n5 = N04306_b.getBlendstateByName(list.get(3));
            }
            if (n2 != -1 && n3 != -1 && n4 != -1 && n5 != -1) {
                this.cOC = new N04305_a(n2, n3, n4, n5);
                return;
            }
        }
        this.cOC = new N04305_a();
    }

    private void bFN() {
        if (!this.cOB.isEmpty()) {
            return;
        }
        C06908_U c06908_U = this.cOt.get();
        C06908_U c06908_U2 = this.cOv.get();
        C06908_U c06908_U3 = this.cOu.get();
        C06908_U c06908_U4 = this.cOw.get();
        if (c06908_U != null) {
            this.cOB.put(N04307_c.SCREEN, c06908_U);
        }
        if (c06908_U2 != null) {
            this.cOB.put(N04307_c.OUTLINE, c06908_U2);
        }
        if (c06908_U3 != null) {
            this.cOB.put(N04307_c.BAR, c06908_U3);
        }
        if (c06908_U4 != null) {
            this.cOB.put(N04307_c.PROGRESS, c06908_U4);
        }
    }

    public void bFO() {
        if (this.cOC != null) {
            this.cOC.bFO();
        } else {
            this.bFM();
        }
    }

    public C06908_U a(N04307_c n04307_c) {
        if (this.cOB.isEmpty()) {
            this.bFN();
            return null;
        }
        return this.cOB.get((Object)n04307_c);
    }

    public static enum N04306_b {
        CONSTANT_ALPHA(32771),
        CONSTANT_COLOR(32769),
        DST_ALPHA(772),
        DST_COLOR(774),
        ONE(1),
        ONE_MINUS_CONSTANT_ALPHA(32772),
        ONE_MINUS_CONSTANT_COLOR(32770),
        ONE_MINUS_DST_ALPHA(773),
        ONE_MINUS_DST_COLOR(775),
        ONE_MINUS_SRC_ALPHA(771),
        ONE_MINUS_SRC_COLOR(769),
        SRC_ALPHA(770),
        SRC_ALPHA_SATURATE(776),
        SRC_COLOR(768),
        ZERO(0);

        public final int value;

        private N04306_b(int n2) {
            this.value = n2;
        }

        public static int getBlendstateByName(String string) {
            try {
                return N04306_b.valueOf((String)string.toUpperCase((Locale)Locale.ROOT)).value;
            }
            catch (Exception exception) {
                LOGGER.warn("Invalid blend mode in colors.properties " + string);
                return -1;
            }
        }
    }

    public class N04305_a {
        private int cOG;
        private int cOH;
        private int cOI;
        private int cOJ;
        private boolean bCu;

        public N04305_a() {
            this.bCu = false;
        }

        public N04305_a(int n, int n2, int n3, int n4) {
            this.cOG = n;
            this.cOH = n2;
            this.cOI = n3;
            this.cOJ = n4;
            this.bCu = true;
        }

        public void bFO() {
            if (this.bCu) {
                C05125_db.iW.o(this.cOG, this.cOH, this.cOI, this.cOJ);
            }
        }
    }

    public static enum N04307_c {
        SCREEN("screen"),
        OUTLINE("outline"),
        BAR("bar"),
        PROGRESS("progress");

        public String name;

        private N04307_c(String string2) {
            this.name = string2;
        }

        public String toString() {
            return this.name;
        }
    }
}

