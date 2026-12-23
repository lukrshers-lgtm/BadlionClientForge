/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04500_aqm;
import net.badlion.a.C05125_db;

public class C04501_aqn
extends C04496_aqi {
    private Map<String, List<C04500_aqm>> bOk = new HashMap<String, List<C04500_aqm>>();
    private Map<String, List<C04500_aqm>> bOl = new HashMap<String, List<C04500_aqm>>();

    public C04501_aqn(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    @Override
    public void start() {
        this.bOk = this.bOl;
        this.bOl = new HashMap<String, List<C04500_aqm>>();
    }

    public boolean isShiftDown() {
        return C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT);
    }

    public boolean a(String string, int n, char c2, boolean bl) {
        if (!this.bOl.containsKey(string)) {
            this.bOl.put(string, new ArrayList());
        }
        this.bOl.get(string).add(new C04500_aqm(n, c2, bl));
        return this.aWn().jo(string);
    }

    public List<C04500_aqm> aWx() {
        if (!this.bOk.containsKey(this.aWi())) {
            return new ArrayList<C04500_aqm>();
        }
        return this.bOk.get(this.aWi());
    }
}

