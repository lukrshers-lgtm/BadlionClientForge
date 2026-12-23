/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01616_GA;
import net.badlion.a.C01620_GE;
import net.badlion.a.C01778_JD;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01667_Gz
extends C01325_Ab<C01667_Gz> {
    private final List<C06310_zu<?>> Jj = new ArrayList();
    private final C06310_zu<?> AG;
    private final C06309_zt aii;
    private final C01620_GE aij;
    private final boolean aik;

    public C01667_Gz(int n) {
        this(true, n);
    }

    public C01667_Gz(int n, boolean bl) {
        this(true, n, bl);
    }

    public C01667_Gz(boolean bl, int n) {
        this(bl, n, false);
    }

    public C01667_Gz(boolean bl, int n, boolean bl2) {
        this.aik = bl2;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.AG = new C06309_zt().bT("page-element-content");
        c06310_zuArray[0] = this.AG;
        this.aij = ((C01620_GE)new C01620_GE(bl, n).bT("page-element-navigation-element")).H(new C01616_GA(this));
        this.aii = (C06309_zt)((C06309_zt)new C06309_zt().bT("page-element-navigation")).y(this.aij);
        c06310_zuArray[1] = this.aii;
        ((C01667_Gz)this.bT("page-element")).d(c06310_zuArray);
        if (this.aik) {
            this.c(C01856_Kc.MOUSE_SCROLL);
        }
    }

    private void Fg() {
        Iterator<C06310_zu<?>> iterator = this.AG.getChildren().iterator();
        while (iterator.hasNext()) {
            C06310_zu<?> c06310_zu = iterator.next();
            c06310_zu.rE();
            iterator.remove();
        }
        int n = this.aij.Fk();
        if (n == 0) {
            return;
        }
        C06310_zu<?> c06310_zu = this.Jj.get(n - 1);
        this.AG.y(c06310_zu);
        if (this.Hv != null) {
            c06310_zu.k(this.Hv);
            this.AG.Bl();
        }
    }

    public C01667_Gz I(C06310_zu<?> c06310_zu) {
        this.Jj.add(c06310_zu);
        this.aij.br(this.Jj.size());
        this.Fg();
        return this;
    }

    public C01667_Gz f(C06310_zu<?> ... c06310_zuArray) {
        return this.q(Arrays.asList(c06310_zuArray));
    }

    public C01667_Gz q(Collection<C06310_zu<?>> collection) {
        this.Jj.addAll(collection);
        this.aij.br(this.Jj.size());
        this.Fg();
        return this;
    }

    public C01667_Gz Fh() {
        for (C06310_zu<?> c06310_zu : this.Jj) {
            c06310_zu.nQ();
        }
        this.Jj.clear();
        return this;
    }

    @Override
    public boolean aj(int n) {
        C01778_JD c01778_JD;
        if (this.aik && this.Hv.tj() && this.Hv.tk() && this.H((c01778_JD = C05125_db.getInstance().fI().Ae()).getX(), c01778_JD.getY())) {
            boolean bl;
            boolean bl2 = bl = n < 0;
            if (bl) {
                if (this.aij.Fk() + 1 <= this.aij.Fl()) {
                    this.aij.bq(this.aij.Fk() + 1);
                }
            } else if (this.aij.Fk() > 1) {
                this.aij.bq(this.aij.Fk() - 1);
            }
        }
        return super.aj(n);
    }

    public C06310_zu<?> Et() {
        return this.AG;
    }

    public C06309_zt Fi() {
        return this.aii;
    }

    public C01620_GE Fj() {
        return this.aij;
    }

    static /* synthetic */ void a(C01667_Gz c01667_Gz) {
        c01667_Gz.Fg();
    }
}

