/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04503_aqp;
import net.badlion.a.C05125_db;

public class C04502_aqo
extends C04496_aqi {
    private Map<String, List<C04503_aqp>> bOm = new HashMap<String, List<C04503_aqp>>();
    private Map<String, List<C04503_aqp>> bOn = new HashMap<String, List<C04503_aqp>>();
    private boolean bOo = false;
    private int hn = 0;
    private int ho = 0;

    public C04502_aqo(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    @Override
    public void start() {
        this.bOm = this.bOn;
        this.bOn = new HashMap<String, List<C04503_aqp>>();
        if (!this.bOm.isEmpty()) {
            this.aWn().aWB();
        }
    }

    public void bx(int n, int n2) {
        this.hn = n;
        this.ho = n2;
    }

    public void c(String string, int n, int n2, int n3) {
        if (n3 > 1) {
            return;
        }
        this.bOo = true;
    }

    public void d(String string, int n, int n2, int n3) {
        if (n3 > 1) {
            return;
        }
        if (!this.bOo) {
            return;
        }
        this.bOo = false;
        if (!this.bOn.containsKey(string)) {
            this.bOn.put(string, new ArrayList());
        }
        this.bOn.get(string).add(new C04503_aqp(n, n2, n3));
        this.aWp().ga(true);
    }

    public C04503_aqp B(int n, int n2, int n3, int n4) {
        if (!this.aWe().bNV) {
            return null;
        }
        if (!this.bOm.containsKey(this.aWi())) {
            return null;
        }
        Iterator<C04503_aqp> iterator = this.bOm.get(this.aWi()).iterator();
        while (iterator.hasNext()) {
            C04503_aqp c04503_aqp = iterator.next();
            if (!c04503_aqp.E(n, n2, n3, n4) || !this.aWk().by(c04503_aqp.x, c04503_aqp.y)) continue;
            iterator.remove();
            return c04503_aqp;
        }
        return null;
    }

    public boolean D(int n, int n2, int n3, int n4) {
        return this.hn >= n && this.hn <= n + n3 && this.ho >= n2 && this.ho <= n2 + n4 && this.aWk().by(this.hn, this.ho);
    }

    public boolean mT() {
        return C05125_db.minecraft.cG(0) || C05125_db.minecraft.cG(1);
    }

    public int kY() {
        return this.hn;
    }

    public int kZ() {
        return this.ho;
    }
}

