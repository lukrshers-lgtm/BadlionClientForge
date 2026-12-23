/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01724_IC;
import net.badlion.a.C01725_ID;
import net.badlion.a.C01726_IE;
import net.badlion.a.C01727_IF;
import net.badlion.a.C01728_IG;
import net.badlion.a.C01729_IH;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01723_IB<V, T extends C01723_IB<V, ?>>
extends C06310_zu<C01723_IB<V, T>> {
    private final C01331_Ah<?> alh;
    private final V[] values;
    private final Function<V, String> ali;
    private V YK;
    private C07049_cx<V> Ln;
    private int index;

    public C01723_IB(V v, V[] VArray) {
        this(v, VArray, null);
    }

    public C01723_IB(V v, V[] VArray, C07049_cx<V> c07049_cx) {
        this(v, VArray, c07049_cx, new C01724_IC());
    }

    public C01723_IB(V v, V[] VArray, C07049_cx<V> c07049_cx, Function<V, String> function) {
        this.values = VArray;
        this.ali = function;
        this.YK = v;
        this.Ln = c07049_cx;
        this.index = this.k(v);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01300_AC("lite-swipe", C05272_gP.uX).f(new C01725_ID(this));
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.alh = (C01331_Ah)new C01331_Ah((String)function.apply(v)).bT("lite-swipe-content-text");
        c06310_zuArray2[0] = this.alh;
        c06310_zuArray2[1] = this.Gz();
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("lite-swipe-content-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = new C01300_AC("lite-swipe", C05272_gP.uY).f(new C01726_IE(this));
        ((C01723_IB)this.bT("lite-swipe")).d(c06310_zuArray);
    }

    private C06310_zu<?> Gz() {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("lite-swipe-index-anchor");
        int n = 0;
        while (n < this.values.length) {
            int n2 = n++;
            c06309_zt.y(((C01729_IH)((C01729_IH)new C01729_IH("").bT("lite-swipe-index-tab")).f(new C01728_IG(this, n2))).s(new C01727_IF(this, n2)));
        }
        return c06309_zt;
    }

    private void a(V v, boolean bl) {
        this.YK = v;
        this.alh.ca((String)this.ali.apply(v));
        if (this.Ln != null && bl) {
            this.Ln.update(this.YK);
        }
    }

    public int getIndex() {
        return this.index;
    }

    public T bt(int n) {
        return this.j(n, true);
    }

    public T j(int n, boolean bl) {
        this.index = n % this.values.length;
        if (this.index < 0) {
            this.index = this.values.length + this.index;
        }
        this.a(this.values[this.index], bl);
        return (T)this;
    }

    public T GA() {
        return this.bt(this.index + 1);
    }

    public T GB() {
        return this.bt(this.index - 1);
    }

    public int k(V v) {
        for (int i = 0; i < this.values.length; ++i) {
            if (!v.equals(this.values[i])) continue;
            return i;
        }
        return -1;
    }

    public V GC() {
        return this.YK;
    }

    public T J(C07049_cx<V> c07049_cx) {
        this.Ln = c07049_cx;
        return (T)this;
    }

    public C07049_cx<V> Dw() {
        return this.Ln;
    }

    static /* synthetic */ int a(C01723_IB c01723_IB) {
        return c01723_IB.index;
    }
}

