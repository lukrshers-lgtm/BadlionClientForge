/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;

public abstract class C02178_Qg<V>
extends C02117_PY {
    private final C02396_Um<V> aHq;
    private final C02392_Ui<V> aHr;
    private C02392_Ui<V> aHv;
    private String text;
    private float aHw;

    public C02178_Qg(C02172_Qa c02172_Qa, int n, int n2, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        super(c02172_Qa, n, n2);
        this.aHq = c02396_Um;
        this.aHr = c02392_Ui;
    }

    public abstract void u(V var1);

    public abstract V TQ();

    protected abstract void bS(float var1);

    public void bT(float f2) {
        this.aHw = f2;
        this.t(this.TQ());
    }

    public void TR() {
        V v = this.TQ();
        this.bS(this.aHw);
        V v2 = this.TQ();
        if (!Objects.equals(v, v2)) {
            this.t(v2);
            if (this.aHr != null) {
                this.aHr.onChange(v2);
            }
        }
    }

    public void TS() {
        if (this.aHv != null) {
            this.aHv.onChange(this.TQ());
        }
    }

    public void t(Object object) {
        C02396_Um<Object> c02396_Um = this.aHq;
        this.text = c02396_Um != null ? c02396_Um.format(object) : String.valueOf(object);
    }

    public String getText() {
        if (this.text == null) {
            this.t(this.TQ());
        }
        return this.text;
    }

    public void e(C02392_Ui<V> c02392_Ui) {
        this.aHv = c02392_Ui;
    }

    public float TT() {
        return this.aHw;
    }
}

