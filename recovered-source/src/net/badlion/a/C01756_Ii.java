/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01757_Ij;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01756_Ii
extends C06310_zu<C01756_Ii> {
    private final int count;
    private final Function<Integer, String> akt;
    private final List<C06310_zu<?>> elements;
    private final List<List<C06310_zu<?>>> aku;
    private final N02540_b akv;
    private final N02540_b akw;
    private final C06310_zu<?> akx;
    private final C01331_Ah<?> aco;
    private int page;

    public C01756_Ii(N02539_a n02539_a, String string, int n) {
        this(n02539_a, string, n, "");
    }

    public C01756_Ii(N02539_a n02539_a, String string, int n, String string2) {
        this(n02539_a, string, n, string2, null);
    }

    public C01756_Ii(N02539_a n02539_a, String string, int n, String string2, Function<Integer, String> function) {
        this.count = n;
        this.akt = function;
        this.elements = new ArrayList();
        this.aku = new ArrayList();
        this.page = 0;
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("sba-profile-viewer-page-header" + string2);
        this.akv = (N02540_b)new N02540_b(C05272_gP.vg, -1, null).bT("sba-profile-viewer-page-arrow");
        c06309_zt.y(this.akv);
        if (string != null) {
            this.aco = (C01331_Ah)new C01331_Ah(string).bT("sba-profile-viewer-page-title");
            c06309_zt.y(this.aco);
        } else {
            this.aco = null;
        }
        this.akw = (N02540_b)new N02540_b(C05272_gP.vh, 1, null).bT("sba-profile-viewer-page-arrow");
        c06309_zt.y(this.akw);
        this.akx = new C06309_zt().bT("sba-profile-viewer-page-container" + string2);
        if (n02539_a == N02539_a.ABOVE) {
            this.d(c06309_zt, this.akx);
        } else {
            this.d(this.akx, c06309_zt);
        }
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

    public void p(C06310_zu<?> c06310_zu) {
        this.elements.add(c06310_zu);
    }

    public void r(List<C06310_zu<?>> list) {
        this.aku.add(list);
    }

    private void refresh() {
        if (!this.aku.isEmpty()) {
            this.Gk();
            return;
        }
        int n = this.Gl();
        if (this.page < 0) {
            this.page = 0;
        }
        if (this.page >= n) {
            this.page = n - 1;
        }
        this.akv.akz = this.page > 0;
        this.akw.akz = this.page < n - 1;
        int n2 = this.page * this.count;
        int n3 = (this.page + 1) * this.count;
        for (C06310_zu<?> iterator : this.akx.getChildren()) {
            iterator.rE();
        }
        this.akx.Bi();
        if (this.aco != null && this.akt != null) {
            this.aco.ca((String)this.akt.apply((Object)this.page));
        }
        int n4 = 0;
        for (C06310_zu<?> c06310_zu : this.elements) {
            if (n4 >= n2) {
                if (n4 >= n3) break;
                this.akx.y(c06310_zu);
            }
            ++n4;
        }
        for (C06310_zu<?> c06310_zu : this.akx.getChildren()) {
            this.Hv.o(c06310_zu);
        }
    }

    private void Gk() {
        int n = this.aku.size();
        if (this.page < 0) {
            this.page = 0;
        }
        if (this.page >= n) {
            this.page = n - 1;
        }
        this.akv.akz = this.page > 0;
        this.akw.akz = this.page < n - 1;
        List<C06310_zu<?>> list = this.aku.get(this.page);
        for (C06310_zu<?> c06310_zu : this.akx.getChildren()) {
            c06310_zu.rE();
        }
        this.akx.Bi();
        if (this.aco != null && this.akt != null) {
            this.aco.ca((String)this.akt.apply((Object)this.page));
        }
        for (C06310_zu<?> c06310_zu : list) {
            this.akx.y(c06310_zu);
        }
        for (C06310_zu<?> c06310_zu : this.akx.getChildren()) {
            this.Hv.o(c06310_zu);
        }
    }

    public void bq(int n) {
        this.page = n;
    }

    public int Gl() {
        return Math.max(0, this.elements.size() - 1) / this.count + 1;
    }

    public static enum N02539_a {
        ABOVE,
        BELOW;

    }

    private class N02540_b
    extends C06310_zu<N02540_b> {
        private final String resource;
        private final int aky;
        private boolean akz;

        private N02540_b(String string, int n) {
            this.resource = string;
            this.aky = n;
            this.akz = false;
            this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK);
        }

        private N02540_b(C05270_gN c05270_gN, int n) {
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
                C01756_Ii c01756_Ii = C01756_Ii.this;
                c01756_Ii.page = c01756_Ii.page + this.aky;
                C01756_Ii.this.refresh();
                C01756_Ii.this.akx.Bl();
                return true;
            }
            return super.m(n, n2, n3);
        }

        /* synthetic */ N02540_b(C05270_gN c05270_gN, int n, C01757_Ij c01757_Ij) {
            this(c05270_gN, n);
        }
    }
}

