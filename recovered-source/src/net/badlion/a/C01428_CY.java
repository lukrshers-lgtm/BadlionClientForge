/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01429_CZ;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public class C01428_CY
extends C06310_zu<C01428_CY> {
    private final List<C01483_Da> abQ = new ArrayList<C01483_Da>();
    private final List<C06310_zu<?>> abR = new ArrayList();
    private N02183_a abS;
    private N02183_a abT;
    private N02183_a abU;
    private N02183_a abV;
    private N02183_a abW;
    private boolean abX = true;
    private boolean abY = true;
    private boolean isDragging;

    public C01428_CY() {
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    public void e(C06223_yM c06223_yM, boolean bl) {
        if (!this.isRegistered()) {
            c06223_yM.zG().a(this);
        }
        super.e(c06223_yM, bl);
    }

    @Override
    public void an(boolean bl) {
        if (this.isRegistered()) {
            this.Hv.zG().b(this);
        }
        super.an(bl);
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        C01429_CZ c01429_CZ = this.Hv.zG();
        if (n02652_a == C01857_Kd.N02652_a.DRAG && c01429_CZ.Dl() == null && n3 == 0 && this.H(n, n2)) {
            for (C01483_Da c01483_Da : this.abQ) {
                boolean bl;
                if (!c01483_Da.Do() || !c01483_Da.H(n, n2)) continue;
                if (this.abS == null || (bl = this.abS.onMove(c01483_Da, null, null))) {
                    c01429_CZ.e(c01483_Da);
                    c01429_CZ.aU(n - (int)c01483_Da.BP().getX());
                    c01429_CZ.aV(n2 - (int)c01483_Da.BP().getY());
                    this.isDragging = true;
                }
                break;
            }
        } else {
            this.isDragging = false;
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2) && this.isDragging) {
            return C05263_gG.N06624_a.MOVE_DROP;
        }
        return null;
    }

    public void c(C01483_Da c01483_Da, C01483_Da c01483_Da2) {
        boolean bl;
        if (!this.abX) {
            return;
        }
        if (!c01483_Da2.Dp()) {
            return;
        }
        int n = this.abQ.indexOf(c01483_Da);
        int n2 = this.abQ.indexOf(c01483_Da2);
        if (c01483_Da2.Dq() && n2 == 0 || c01483_Da2.Dr() && n2 == this.abQ.size() - 1) {
            return;
        }
        boolean bl2 = c01483_Da.Du() == c01483_Da2.Du();
        int n3 = -1;
        if (n > n2 && n2 - 1 >= 0) {
            n3 = n2 - 1;
        } else if (n < n2 && n2 + 1 < this.abQ.size()) {
            n3 = n2 + 1;
        }
        boolean bl3 = bl = n3 == -1 || this.abQ.get(n3).Du() == c01483_Da.Du();
        if (!bl2 && !bl) {
            return;
        }
        if (n2 >= 0) {
            if (this.abT != null && !this.abT.onMove(c01483_Da, n2 == 0 ? null : c01483_Da2, this)) {
                return;
            }
            this.abQ.remove(c01483_Da);
            this.abQ.add(n2, c01483_Da);
            this.b(c01483_Da);
        }
    }

    public void a(C01483_Da c01483_Da) {
        if (!this.abX) {
            return;
        }
        if (!this.abQ.isEmpty() && this.abQ.get(this.abQ.size() - 1).Dr()) {
            return;
        }
        if (this.abT != null && !this.abT.onMove(c01483_Da, null, this)) {
            return;
        }
        this.abQ.remove(c01483_Da);
        this.abQ.add(c01483_Da);
        this.b(c01483_Da);
    }

    public void refresh() {
        this.getChildren().clear();
        for (C01483_Da object : this.abQ) {
            super.y(object.BP());
        }
        for (C06310_zu c06310_zu : this.abR) {
            super.y(c06310_zu);
        }
    }

    private void b(C01483_Da c01483_Da) {
        this.refresh();
        if (c01483_Da != null) {
            float f2 = c01483_Da.BP().x;
            float f3 = c01483_Da.BP().y;
            this.De();
            float f4 = f2 - c01483_Da.BP().nt();
            float f5 = f3 - c01483_Da.BP().nu();
            c01483_Da.BP().w(f4, f5);
        } else {
            this.De();
        }
    }

    private void De() {
        C06310_zu c06310_zu = this;
        if (this.Bd() != null) {
            c06310_zu = this.Bd();
        }
        if (c06310_zu instanceof C06312_zw) {
            c06310_zu = c06310_zu.Bd();
        }
        c06310_zu.bm(true);
    }

    public int c(C01483_Da c01483_Da) {
        return this.abQ.indexOf(c01483_Da);
    }

    public List<C01483_Da> Df() {
        return this.abQ;
    }

    public C01428_CY d(C01483_Da c01483_Da) {
        this.abQ.add(c01483_Da);
        c01483_Da.e(this);
        super.y(c01483_Da.BP());
        return this;
    }

    public C01428_CY a(int n, C01483_Da c01483_Da) {
        this.abQ.add(n, c01483_Da);
        c01483_Da.e(this);
        return this;
    }

    public C01428_CY a(C01483_Da ... c01483_DaArray) {
        for (C01483_Da c01483_Da : c01483_DaArray) {
            this.d(c01483_Da);
        }
        return this;
    }

    public C01428_CY o(Collection<C01483_Da> collection) {
        for (C01483_Da c01483_Da : collection) {
            this.d(c01483_Da);
        }
        return this;
    }

    public C01428_CY a(N02183_a n02183_a) {
        this.abS = n02183_a;
        return this;
    }

    public C01428_CY b(N02183_a n02183_a) {
        this.abT = n02183_a;
        return this;
    }

    public N02183_a Dg() {
        return this.abT;
    }

    public C01428_CY c(N02183_a n02183_a) {
        this.abU = n02183_a;
        return this;
    }

    public N02183_a Dh() {
        return this.abU;
    }

    public C01428_CY d(N02183_a n02183_a) {
        this.abV = n02183_a;
        return this;
    }

    public N02183_a Di() {
        return this.abV;
    }

    public C01428_CY e(N02183_a n02183_a) {
        this.abW = n02183_a;
        return this;
    }

    public N02183_a Dj() {
        return this.abW;
    }

    public C01428_CY C(C06310_zu<?> c06310_zu) {
        throw new IllegalStateException("Please use DragDropElement#addSegment to add segments to the container!");
    }

    public C01428_CY c(int n, C06310_zu<?> c06310_zu) {
        throw new IllegalStateException("Please use DragDropElement#addSegment to add segments to the container!");
    }

    public C01428_CY D(C06310_zu<?> c06310_zu) {
        this.abR.add(c06310_zu);
        super.y(c06310_zu);
        return this;
    }

    public boolean Dk() {
        return this.abY;
    }

    public C01428_CY bR(boolean bl) {
        this.abY = bl;
        return this;
    }

    public C01428_CY bS(boolean bl) {
        this.abX = bl;
        return this;
    }

    @Override
    public /* synthetic */ C06310_zu a(int n, C06310_zu c06310_zu) {
        return this.c(n, c06310_zu);
    }

    @Override
    public /* synthetic */ C06310_zu y(C06310_zu c06310_zu) {
        return this.C(c06310_zu);
    }

    public static interface N02183_a {
        public boolean onMove(C01483_Da var1, C01483_Da var2, C01428_CY var3);
    }
}

