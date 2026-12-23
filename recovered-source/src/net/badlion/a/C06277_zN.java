/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C03785_adM;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05268_gL;
import net.badlion.a.C06310_zu;

public class C06277_zN<T>
extends C06310_zu<C06277_zN<T>> {
    private final int WY;
    private final int WZ;
    private final Function<T, C06310_zu<?>> Xa;
    private final Map<T, C06310_zu<?>> Xb = new HashMap();
    private List<T> Jw;
    private List<T> Xc;
    private int currentIndex;
    private C03785_adM<T, String, Boolean> Xd;

    public C06277_zN(int n, int n2, List<T> list, Function<T, C06310_zu<?>> function) {
        this.WY = n;
        this.WZ = n2;
        this.Jw = list;
        this.Xa = function;
        this.Xc = list;
        this.c(C01856_Kc.TICK);
        this.aI(this.WY);
    }

    @Override
    public void init() {
        super.init();
        if (this.VZ != null) {
            C03786_adN<C05268_gL.N06630_a> c03786_adN = n06630_a -> {
                if (n06630_a == C05268_gL.N06630_a.END) {
                    this.BH();
                }
            };
            this.VZ.Bz().a(c03786_adN);
            this.VZ.By().a(c03786_adN);
        }
    }

    @Override
    public void tick() {
        if (this.getChildren().isEmpty() || !this.getChildren().get(this.getChildren().size() - 1).AX()) {
            this.BH();
        }
    }

    @Override
    public void an(boolean bl) {
        this.Xb.clear();
        super.an(bl);
    }

    public C06277_zN<T> b(C03785_adM<T, String, Boolean> c03785_adM) {
        this.Xd = c03785_adM;
        return this;
    }

    public void m(List<T> list) {
        this.Xb.clear();
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.rE();
        }
        this.Bi();
        this.Jw = list;
        this.Xc = list;
        this.currentIndex = 0;
        this.aI(this.WY);
        this.bm(true);
        this.VZ.By().nF();
        this.VZ.Bz().nF();
    }

    public void aK(String string) {
        this.Xc = new ArrayList<T>();
        for (T object : this.Jw) {
            if (!this.Xd.apply(object, string).booleanValue()) continue;
            this.Xc.add(object);
        }
        for (C06310_zu c06310_zu : this.getChildren()) {
            c06310_zu.rE();
        }
        this.Bi();
        this.currentIndex = 0;
        this.aI(this.WY);
        this.bm(true);
        this.VZ.By().nF();
        this.VZ.Bz().nF();
    }

    private void BH() {
        int n = this.aI(this.WZ);
        if (n == 0) {
            return;
        }
        this.bm(true);
    }

    private int aI(int n) {
        int n2 = this.currentIndex;
        int n3 = Math.min(n2 + n, this.Xc.size());
        for (int i = n2; i < n3; ++i) {
            this.addElement(i);
        }
        this.currentIndex = n3;
        return n3 - n2;
    }

    private void addElement(int n) {
        T t = this.Xc.get(n);
        C06310_zu c06310_zu = this.Xb.get(t);
        if (c06310_zu == null) {
            c06310_zu = (C06310_zu)this.Xa.apply(t);
            this.Xb.put(t, c06310_zu);
        }
        if (c06310_zu != null) {
            this.y(c06310_zu);
            if (this.Hv != null) {
                c06310_zu.k(this.Hv);
            }
        }
    }
}

