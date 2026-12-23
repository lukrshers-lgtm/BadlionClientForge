/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02321_TQ;
import net.badlion.a.C02326_TV;

public class C02329_TY {
    private final List<C02326_TV<?>> aKH = new ArrayList();
    private final List<C02321_TQ> elements;
    public final Rectangle bounds;

    public C02329_TY(List<C02321_TQ> list) {
        this.elements = list;
        int n = Integer.MAX_VALUE;
        int n2 = Integer.MIN_VALUE;
        int n3 = Integer.MAX_VALUE;
        int n4 = Integer.MIN_VALUE;
        for (C02321_TQ c02321_TQ : list) {
            n = Math.min(c02321_TQ.aKw, n);
            n2 = Math.max(c02321_TQ.aKw + c02321_TQ.width, n2);
            n3 = Math.min(c02321_TQ.aKx, n3);
            n4 = Math.max(c02321_TQ.aKx + c02321_TQ.height, n4);
        }
        this.bounds = new Rectangle(n, n3, n2 - n, n4 - n3);
    }

    public C02329_TY Uz() {
        this.aKH.add(new C02326_TV<C02326_TV.N03186_b>(C02326_TV.N03187_c.REMOVE, C02326_TV.aKB));
        return this;
    }

    public C02329_TY b(C02117_PY ... c02117_PYArray) {
        if (this.getElements().size() != c02117_PYArray.length) {
            throw new IllegalArgumentException("Can't replace a subset of " + this.getElements().size() + " elements with " + c02117_PYArray.length + " elements!");
        }
        this.aKH.add(new C02326_TV<C02326_TV.N03185_a>(C02326_TV.N03187_c.REPLACE, new C02326_TV.N03185_a(c02117_PYArray)));
        return this;
    }

    public C02329_TY c(C02117_PY ... c02117_PYArray) {
        this.aKH.add(new C02326_TV<C02326_TV.N03185_a>(C02326_TV.N03187_c.INSERT_BEFORE, new C02326_TV.N03185_a(c02117_PYArray)));
        return this;
    }

    public C02329_TY d(C02117_PY ... c02117_PYArray) {
        this.aKH.add(new C02326_TV<C02326_TV.N03185_a>(C02326_TV.N03187_c.INSERT_AFTER, new C02326_TV.N03185_a(c02117_PYArray)));
        return this;
    }

    public List<C02326_TV<?>> UA() {
        return this.aKH;
    }

    public List<C02321_TQ> getElements() {
        return this.elements;
    }
}

