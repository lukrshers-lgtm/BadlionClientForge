/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02178_Qg;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;

public class C02179_Qh<V>
extends C02178_Qg<V> {
    private final V[] values;
    private int valueIndex;

    public C02179_Qh(C02172_Qa c02172_Qa, int n, int n2, V[] VArray, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        super(c02172_Qa, n, n2, c02396_Um, c02392_Ui);
        this.values = VArray;
    }

    public void cC(int n) {
        this.valueIndex = Math.min(this.values.length - 1, Math.max(0, n));
        super.bT((float)this.valueIndex / (float)(this.values.length - 1));
    }

    @Override
    public void u(V v) {
        if (v == null) {
            return;
        }
        for (int i = 0; i < this.values.length; ++i) {
            if (!Objects.equals(this.values[i], v)) continue;
            this.cC(i);
            break;
        }
    }

    @Override
    public V TQ() {
        return this.values[this.valueIndex];
    }

    @Override
    public void bT(float f2) {
        super.bT(f2);
    }

    @Override
    protected void bS(float f2) {
        this.valueIndex = Math.round(f2 * (float)(this.values.length - 1));
    }
}

