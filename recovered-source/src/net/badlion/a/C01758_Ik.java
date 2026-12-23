/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01759_Il;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01758_Ik
extends C06310_zu<C01758_Ik> {
    private final List<List<C06310_zu<?>>> elements;
    private final C07049_cx<Integer> aiu;
    private final N02544_b akB;
    private final N02544_b akC;
    private final C06310_zu<?> akx;
    private int page;

    public C01758_Ik(List<List<C06310_zu<?>>> list, C07049_cx<Integer> c07049_cx) {
        this(list, c07049_cx, "");
    }

    public C01758_Ik(List<List<C06310_zu<?>>> list, C07049_cx<Integer> c07049_cx, String string) {
        this.aiu = c07049_cx;
        this.elements = list;
        this.page = 0;
        this.akB = (N02544_b)new N02544_b(C05272_gP.vg, -1, null).bT("sba-profile-viewer-page-navigator-arrow");
        this.y(this.akB);
        this.akx = new C06309_zt().bT("sba-profile-viewer-page-navigator-container" + string);
        this.y(this.akx);
        this.akC = (N02544_b)new N02544_b(C05272_gP.vh, 1, null).bT("sba-profile-viewer-page-navigator-arrow");
        this.y(this.akC);
        this.a(new C01856_Kc[]{C01856_Kc.RENDER});
    }

    @Override
    public void init() {
        this.refresh();
        super.init();
    }

    @Override
    public void Bl() {
        this.refresh();
        super.Bl();
    }

    private void refresh() {
        int n = this.elements.size();
        if (this.page < 0) {
            this.page = 0;
        }
        if (this.page >= n) {
            this.page = n - 1;
        }
        this.akB.akz = this.page > 0;
        this.akC.akz = this.page < n - 1;
        for (C06310_zu<?> c06310_zu : this.akx.getChildren()) {
            c06310_zu.rE();
        }
        this.akx.Bi();
        for (C06310_zu<?> c06310_zu : this.elements.get(this.page)) {
            this.akx.y(c06310_zu);
        }
        for (C06310_zu<?> c06310_zu : this.akx.getChildren()) {
            c06310_zu.k(this.Hv);
        }
    }

    public static enum N02543_a {
        ABOVE,
        BELOW;

    }

    private class N02544_b
    extends C06310_zu<N02544_b> {
        private final String resource;
        private final int aky;
        private boolean akz;

        private N02544_b(String string, int n) {
            this.resource = string;
            this.aky = n;
            this.akz = false;
            this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK);
        }

        private N02544_b(C05270_gN c05270_gN, int n) {
            this(c05270_gN.nz(), n);
        }

        @Override
        public void a(C01739_IR c01739_IR) {
            if (this.akz && C05125_db.jl.lZ(this.resource)) {
                C05265_gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.height);
            }
        }

        @Override
        public boolean m(int n, int n2, int n3) {
            if (this.akz && this.H(n, n2)) {
                C01758_Ik c01758_Ik = C01758_Ik.this;
                c01758_Ik.page = c01758_Ik.page + this.aky;
                C01758_Ik.this.Bl();
                C01758_Ik.this.aiu.update(C01758_Ik.this.page);
                return true;
            }
            return super.m(n, n2, n3);
        }

        /* synthetic */ N02544_b(C05270_gN c05270_gN, int n, C01759_Il c01759_Il) {
            this(c05270_gN, n);
        }
    }
}

