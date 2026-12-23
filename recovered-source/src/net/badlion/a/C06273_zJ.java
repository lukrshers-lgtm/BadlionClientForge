/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01316_AS;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05678_ny;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06274_zK;
import net.badlion.a.C06275_zL;
import net.badlion.a.C06276_zM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import org.jetbrains.annotations.Nullable;

public class C06273_zJ
extends C06309_zt {
    private static final C02797_aCO WR = new C02797_aCO(0x70FFFFFF);
    private final C03840_aeO WS;
    private boolean Hx;
    private final long WT = System.currentTimeMillis();
    private C06272_zI WU;
    private C01316_AS Hy;
    private N07669_a WV;
    private N07670_b WW;

    public C06273_zJ(C03840_aeO c03840_aeO, N07669_a n07669_a) {
        this.bT("jei-item-stack");
        if (c03840_aeO != null) {
            this.WU = (C06272_zI)new C06272_zI(c03840_aeO.BB()).bT("jei-item-stack-item");
            this.y(this.WU);
        }
        this.WS = c03840_aeO;
        this.WV = n07669_a;
        this.WW = new C06274_zK(this);
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE, C01856_Kc.MOUSE_HOVER, C01856_Kc.RENDER, C01856_Kc.LOSE_FOCUS);
    }

    public C06273_zJ(C03840_aeO c03840_aeO) {
        this(c03840_aeO, null);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            this.sU();
            return false;
        }
        this.Hx = this.WS != null && !this.WS.BB().isEmpty() && this.H(n, n2);
        this.sU();
        return this.Hx;
    }

    @Override
    public void o(int n, int n2, int n3) {
        if (this.Hx) {
            this.Hx = false;
            this.sU();
        }
    }

    private void sU() {
        if (this.Hx && this.WU != null) {
            if (this.Hy == null) {
                this.Hy = new C06275_zL(this);
                List list = (List)this.WW.get();
                for (String string : list) {
                    this.Hy.y((C06310_zu<?>)new C06276_zM(this, string).bT("jei-item-stack-text"));
                }
                if (this.Hy.getLayer() == 0) {
                    this.Hy.aH(5);
                }
                this.WU.y(this.Hy);
                this.Hy.k(this.Hv);
                this.WU.bm(true);
            }
            return;
        }
        if (this.Hy != null) {
            this.Hy.rE();
            this.WU.x(this.Hy);
            this.Hy = null;
            this.WU.bm(true);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        this.a(c05269_gM.op(), c05269_gM.oe());
        if (this.Hx) {
            C05125_db.iW.s(0.0f, 0.0f, -100.0f);
            C05265_gI.a(this.x, this.y, this.width, this.height, c05269_gM.oe(), WR);
            C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        }
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        N07669_a n07669_a = this.WV;
        if (n07669_a != null && this.H(n, n2)) {
            return n07669_a.q(n, n2, n3);
        }
        if (n3 == 0) {
            this.Q(n, n2);
        }
        return super.m(n, n2, n3);
    }

    public boolean Q(int n, int n2) {
        if (System.currentTimeMillis() - this.WT >= 100L && this.H(n, n2)) {
            this.BG();
            return true;
        }
        return false;
    }

    @Nullable
    public C06272_zI BC() {
        return this.WU;
    }

    public C03840_aeO BD() {
        return this.WS;
    }

    public void bv(boolean bl) {
        this.Hx = bl;
    }

    public N07669_a BE() {
        return this.WV;
    }

    public C06273_zJ a(N07669_a n07669_a) {
        this.WV = n07669_a;
        return this;
    }

    public N07670_b BF() {
        return this.WW;
    }

    public C06273_zJ a(N07670_b n07670_b) {
        this.WW = n07670_b;
        return this;
    }

    private void BG() {
        boolean bl;
        C05678_ny c05678_ny = C05125_db.getInstance().fI().r(C05678_ny.class);
        boolean bl2 = bl = c05678_ny != null && c05678_ny.sQ() != null && c05678_ny.sQ().BD() != null && this.WS != null && this.WS.BB() != null && c05678_ny.sQ().BD().BB() != null && c05678_ny.sQ().BD().BB().l(this.WS.BB());
        if (!(this.WS == null || this.WS.avZ() == null || c05678_ny != null && bl)) {
            C05125_db.getInstance().fI().o(C05678_ny.class);
            C05125_db.getInstance().fI().f(new C05678_ny(this.WS));
            if (!(C05125_db.minecraft.UT() instanceof C02509_Wt)) {
                C05125_db.minecraft.k((C02508_Ws)null);
            }
        }
    }

    static /* synthetic */ C03840_aeO a(C06273_zJ c06273_zJ) {
        return c06273_zJ.WS;
    }

    public static interface N07670_b
    extends C07040_co<List<String>> {
    }

    public static interface N07669_a {
        public boolean q(int var1, int var2, int var3);
    }
}

