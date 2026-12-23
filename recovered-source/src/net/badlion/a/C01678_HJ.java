/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01343_At;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01679_HK;
import net.badlion.a.C01680_HL;
import net.badlion.a.C01681_HM;
import net.badlion.a.C01682_HN;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06283_zT;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C06920_aF;

public class C01678_HJ
extends C06283_zT<C01678_HJ> {
    private final List<C01681_HM> Ea = new ArrayList<C01681_HM>();
    private final C01343_At.N02094_a ajG;
    private final C06309_zt ajH;
    private final int minWidth;
    private final int ajI;
    private final int maxWidth;
    private final int ajJ;
    private C01678_HJ ajK;
    private final C01325_Ab<?> ajL;
    private C06310_zu<?> ajM;
    private long ajN;

    public C01678_HJ(int n, int n2, C01343_At.N02094_a n02094_a) {
        this(n, n2, null, n02094_a);
    }

    public C01678_HJ(C01678_HJ c01678_HJ, int n, int n2, C01343_At.N02094_a n02094_a) {
        this(n, n2, null, n02094_a);
        this.ajK = c01678_HJ;
    }

    public C01678_HJ(int n, int n2, C01512_EC c01512_EC, C01343_At.N02094_a n02094_a) {
        this(100, 50, n, n2, c01512_EC, n02094_a);
    }

    public C01678_HJ(int n, int n2, int n3, int n4, C01343_At.N02094_a n02094_a) {
        this(n, n2, n3, n4, null, n02094_a);
    }

    public C01678_HJ(int n, int n2, int n3, int n4, C01512_EC c01512_EC, C01343_At.N02094_a n02094_a) {
        this.ajG = n02094_a;
        this.minWidth = n;
        this.ajI = n2;
        this.maxWidth = n3;
        this.ajJ = n4;
        int n5 = 0;
        ((C01678_HJ)this.bT("right-click-screen")).h(n, n2, n3, n4);
        this.ajL = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("right-click-container")).h(n, n2, n3, n4);
        if (c01512_EC != null) {
            this.ajL.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("right-click-search")).y((C06310_zu<?>)c01512_EC.bT("right-click-search-input")));
            n5 = 56;
        }
        this.ajH = (C06309_zt)((C06309_zt)new C06309_zt().bT("right-click-sub")).h(n, n2 - n5, n3, n4 - n5);
        this.ajL.y(this.ajH);
        this.y(this.ajL);
        this.ajL.bn(false);
        this.aH(5);
        this.a(C01856_Kc.LOSE_FOCUS, C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            for (C06310_zu c06310_zu : this.children) {
                if (!c06310_zu.AW().contains((Object)C01856_Kc.MOUSE_CLICK)) continue;
                c06310_zu.m(n, n2, n3);
            }
            for (C06310_zu c06310_zu : this.Ea) {
                c06310_zu.m(n, n2, n3);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (!bl && this.H(n, n2)) {
            for (C06310_zu c06310_zu : this.children) {
                if (!c06310_zu.AW().contains((Object)C01856_Kc.MOUSE_HOVER)) continue;
                c06310_zu.d(n, n2, false);
            }
            return true;
        }
        return false;
    }

    @Override
    public void c(C01739_IR c01739_IR) {
        super.c(c01739_IR);
        C06920_aF.glTranslatef(0.0f, 0.0f, -1.0f);
    }

    @Override
    public void nO() {
        super.nO();
        C06920_aF.glTranslatef(0.0f, 0.0f, 1.0f);
    }

    @Override
    public void init() {
        super.init();
        this.ajN = System.currentTimeMillis();
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
    }

    public C01678_HJ a(C01343_At.N02094_a n02094_a, C06310_zu<?> ... c06310_zuArray) {
        return this.a(C06312_zw.N07717_c.FLEX_START, n02094_a, c06310_zuArray);
    }

    public C01678_HJ a(int n, C01343_At.N02094_a n02094_a, C06310_zu<?> ... c06310_zuArray) {
        return this.a(C06312_zw.N07717_c.FLEX_START, n, n02094_a, c06310_zuArray);
    }

    public C01678_HJ a(C06312_zw.N07717_c n07717_c, C01343_At.N02094_a n02094_a, C06310_zu<?> ... c06310_zuArray) {
        return this.a(n07717_c, 0, n02094_a, c06310_zuArray);
    }

    public C01678_HJ a(C06312_zw.N07717_c n07717_c, int n, C01343_At.N02094_a n02094_a, C06310_zu<?> ... c06310_zuArray) {
        C01681_HM c01681_HM = new C01681_HM(this);
        this.a(c01681_HM, n07717_c, n, c06310_zuArray);
        c01681_HM.h(this.minWidth, this.ajI, 1000.0f, 1000.0f);
        c01681_HM.l(new C01679_HK(this, n02094_a));
        return this;
    }

    public C01678_HJ g(C06310_zu<?> ... c06310_zuArray) {
        return this.a(C06312_zw.N07717_c.FLEX_START, c06310_zuArray);
    }

    public C01678_HJ a(int n, C06310_zu<?> ... c06310_zuArray) {
        return this.a(C06312_zw.N07717_c.FLEX_START, n, c06310_zuArray);
    }

    public C01678_HJ a(C06312_zw.N07717_c n07717_c, C06310_zu<?> ... c06310_zuArray) {
        return this.a(n07717_c, 0, c06310_zuArray);
    }

    public C01678_HJ a(C06312_zw.N07717_c n07717_c, int n, C06310_zu<?> ... c06310_zuArray) {
        C01678_HJ c01678_HJ = (C01678_HJ)((C01678_HJ)new C01678_HJ(this, this.maxWidth, this.ajJ, (C01343_At.N02094_a)new C01680_HL(this)).bT("right-click-right-margin")).g(this.Wf + 1, true);
        C01682_HN c01682_HN = new C01682_HN(this, c01678_HJ);
        this.a(c01682_HN, n07717_c, n, c06310_zuArray);
        c01682_HN.h(this.minWidth, this.ajI, 1000.0f, 1000.0f);
        c01682_HN.y((C06310_zu<?>)new C01328_Ae(C05272_gP.uY).bT("right-click-sub-option-arrow"));
        return c01678_HJ;
    }

    public C01678_HJ FZ() {
        return this.aL(2.0f);
    }

    public C01678_HJ aL(float f2) {
        this.ajH.y((C06310_zu)((C01427_CX)((C01427_CX)new C01427_CX().bT("right-click-divider")).a(new C01860_Kg())).N(f2));
        return this;
    }

    public C01678_HJ J(C06310_zu<?> c06310_zu) {
        this.ajM = c06310_zu;
        return this;
    }

    public List<C01681_HM> Ga() {
        return this.Ea;
    }

    public C01325_Ab<?> Gb() {
        return this.ajL;
    }

    public C06309_zt Gc() {
        return this.ajH;
    }

    @Override
    public boolean H(int n, int n2) {
        return this.ajL.H(n, n2);
    }

    public void Gd() {
        for (C06310_zu<?> c06310_zu : this.ajH.getChildren()) {
            c06310_zu.rE();
        }
        this.ajH.getChildren().clear();
        this.Ea.clear();
    }

    @Override
    public void o(int n, int n2, int n3) {
        if (this.ajN + 100L > System.currentTimeMillis()) {
            return;
        }
        if (this.ajM != null && this.ajM.H(n, n2)) {
            return;
        }
        if (!(this.ajG == null || this.H(n, n2) || this.ajK != null && this.ajK.H(n, n2))) {
            this.ajG.onClick();
        }
    }

    private void a(C01681_HM c01681_HM, C06312_zw.N07717_c n07717_c, int n, C06310_zu<?> ... c06310_zuArray) {
        ((C01681_HM)((C01681_HM)((C01681_HM)c01681_HM.bT("right-click-option")).a(C06312_zw.N07716_b.ROW, n07717_c, C06312_zw.N07718_d.VISIBLE, C06312_zw.N07718_d.VISIBLE)).W(n)).Y(n);
        for (C06310_zu<?> c06310_zu : c06310_zuArray) {
            if (c06310_zu == null) continue;
            c06310_zu.oc();
            c01681_HM.y(c06310_zu);
        }
        this.ajH.y(c01681_HM);
        this.Ea.add(c01681_HM);
        List<C06310_zu<?>> list = this.ajH.getChildren();
        if (list.size() == 1) {
            c01681_HM.bT("right-click-option-top");
        } else {
            if (list.size() > 2) {
                ((C06310_zu)list.get(list.size() - 2)).bU("right-click-option-bottom");
            }
            ((C06310_zu)list.get(list.size() - 1)).bT("right-click-option-bottom");
        }
    }

    static /* synthetic */ C01343_At.N02094_a a(C01678_HJ c01678_HJ) {
        return c01678_HJ.ajG;
    }
}

