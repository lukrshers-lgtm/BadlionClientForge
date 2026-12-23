/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02321_TQ;
import net.badlion.a.C02322_TR;
import net.badlion.a.C02326_TV;
import net.badlion.a.C02328_TX;
import net.badlion.a.C02329_TY;

public class C02327_TW {
    private static final List<C02321_TQ> aKE = new ArrayList<C02321_TQ>();
    private final List<C02321_TQ> elements = new ArrayList<C02321_TQ>();
    private final List<C02329_TY> aKF = new ArrayList<C02329_TY>();
    public final int screenWidth;
    public final int screenHeight;

    public C02327_TW(List<C02321_TQ> list, int n, int n2) {
        this.elements.addAll(list);
        Collections.sort(this.elements, new C02328_TX(this));
        this.screenWidth = n;
        this.screenHeight = n2;
    }

    public C02329_TY Uu() {
        C02329_TY c02329_TY = new C02329_TY(Collections.singletonList(this.elements.get(0)));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY Uv() {
        C02329_TY c02329_TY = new C02329_TY(Collections.singletonList(this.elements.get(this.elements.size() - 1)));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY aN(int n, int n2) {
        C02329_TY c02329_TY = new C02329_TY(Collections.unmodifiableList(this.elements.subList(n, n2)));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY cD(int n) {
        C02329_TY c02329_TY = new C02329_TY(Collections.unmodifiableList(this.elements.subList(0, n)));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY cE(int n) {
        C02329_TY c02329_TY = new C02329_TY(Collections.unmodifiableList(this.elements.subList(Math.min(this.elements.size() - 1, n + 1), this.elements.size())));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public int a(C02322_TR c02322_TR) {
        for (int i = 0; i < this.elements.size(); ++i) {
            if (!c02322_TR.b(this.elements, i)) continue;
            return i;
        }
        return -1;
    }

    public C02329_TY cF(int n) {
        C02329_TY c02329_TY = new C02329_TY(Collections.singletonList(this.elements.get(n)));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY a(C02329_TY c02329_TY) {
        int n = this.elements.indexOf(c02329_TY.getElements().get(0));
        return this.cF(n - 1);
    }

    public C02329_TY b(C02329_TY c02329_TY) {
        int n = this.elements.indexOf(c02329_TY.getElements().get(c02329_TY.getElements().size() - 1));
        return this.cF(n + 1);
    }

    public C02329_TY b(C02322_TR c02322_TR) {
        ArrayList<C02321_TQ> arrayList = new ArrayList<C02321_TQ>();
        List<C02321_TQ> list = Collections.unmodifiableList(this.elements);
        int n = 0;
        for (C02321_TQ c02321_TQ : this.elements) {
            if (!c02322_TR.b(list, n++)) continue;
            arrayList.add(c02321_TQ);
        }
        C02329_TY c02329_TY = new C02329_TY(Collections.unmodifiableList(arrayList));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY Uw() {
        C02329_TY c02329_TY = new C02329_TY(Collections.unmodifiableList(this.elements));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public C02329_TY a(C02117_PY ... c02117_PYArray) {
        ArrayList<C02321_TQ> arrayList = new ArrayList<C02321_TQ>();
        for (C02117_PY c02117_PY : c02117_PYArray) {
            arrayList.add(new C02321_TQ(c02117_PY));
        }
        C02329_TY c02329_TY = new C02329_TY(arrayList);
        c02329_TY.UA().add(new C02326_TV<C02326_TV.N03185_a>(C02326_TV.N03187_c.INSERT, new C02326_TV.N03185_a(c02117_PYArray)));
        this.aKF.add(c02329_TY);
        return c02329_TY;
    }

    public List<C02321_TQ> getElements() {
        return this.elements;
    }

    public List<C02329_TY> Ux() {
        return this.aKF;
    }

    public static C02327_TW Uy() {
        return new C02327_TW(aKE, 0, 0);
    }
}

