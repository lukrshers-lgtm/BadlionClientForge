/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;

public class C02175_Qd<V>
extends C02117_PY {
    private final V[] values;
    private final C02396_Um<V> aHq;
    private final C02392_Ui<V> aHr;
    private C02392_Ui<V> aHs;
    private C02392_Ui<String> aHt;
    private int valueIndex;
    private String text;

    public C02175_Qd(C02172_Qa c02172_Qa, int n, int n2, V[] VArray, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        super(c02172_Qa, n, n2);
        this.values = VArray;
        this.aHq = c02396_Um;
        this.aHr = c02392_Ui;
    }

    public V TL() {
        if (this.values == null || this.values.length == 0) {
            return null;
        }
        return this.values[this.valueIndex];
    }

    public void cB(int n) {
        if (this.values == null || this.values.length == 0) {
            return;
        }
        this.valueIndex = Math.min(this.values.length - 1, Math.max(0, n));
    }

    public void s(V v) {
        if (this.values == null || this.values.length == 0) {
            return;
        }
        for (int i = 0; i < this.values.length; ++i) {
            if (!this.values[i].equals(v) && (!(v instanceof String) || !((String)v).equalsIgnoreCase((String)this.values[i]))) continue;
            this.valueIndex = i;
            return;
        }
    }

    public void TM() {
        if (this.values == null || this.values.length == 0) {
            return;
        }
        ++this.valueIndex;
        this.valueIndex %= this.values.length;
    }

    public void TN() {
        if (this.values == null || this.values.length == 0) {
            return;
        }
        int n = this.values.length;
        int n2 = (this.valueIndex - 1) % n;
        if ((n2 ^ n) < 0 && n2 != 0) {
            n2 += n;
        }
        this.valueIndex = n2;
    }

    public void TO() {
        this.TM();
        C02392_Ui<V> c02392_Ui = this.aHr;
        if (c02392_Ui != null) {
            c02392_Ui.onChange(this.TL());
        }
        this.t(this.TL());
    }

    public String getText() {
        if (this.text == null) {
            this.t(this.TL());
        }
        return this.text;
    }

    public void t(Object object) {
        C02396_Um<Object> c02396_Um = this.aHq;
        this.text = c02396_Um != null ? c02396_Um.format(object) : String.valueOf(object);
        if (this.aHt != null) {
            this.aHt.onChange(this.text);
        }
    }

    public C02392_Ui<V> TP() {
        return this.aHs;
    }

    public void c(C02392_Ui<V> c02392_Ui) {
        this.aHs = c02392_Ui;
    }

    public void d(C02392_Ui<String> c02392_Ui) {
        this.aHt = c02392_Ui;
    }
}

