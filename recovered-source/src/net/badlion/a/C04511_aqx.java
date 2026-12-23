/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04497_aqj;
import net.badlion.a.C04512_aqy;

public class C04511_aqx
extends C04496_aqi {
    private final Map<String, Map<String, C04512_aqy>> bOB = new HashMap<String, Map<String, C04512_aqy>>();
    private int bOC = 0;
    private Set<String> bOD = new HashSet<String>();
    private String bOE = null;

    public C04511_aqx(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    @Override
    public void start() {
        this.bOC = 0;
        this.bOD.clear();
    }

    @Override
    public void end() {
        Map<String, C04512_aqy> map = this.bOB.get(this.aWi());
        if (map == null) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : map.keySet()) {
            if (this.bOD.contains(string)) continue;
            arrayList.add(string);
        }
        for (String string : arrayList) {
            map.remove(string).delete();
        }
    }

    public void jp(String string) {
        Map<String, C04512_aqy> map = this.bOB.get(string);
        if (map != null) {
            for (C04512_aqy c04512_aqy : map.values()) {
                c04512_aqy.delete();
            }
        }
        this.bOB.remove(string);
    }

    public void R(String string, String string2) {
        C04512_aqy c04512_aqy;
        Map<String, C04512_aqy> map = this.bOB.get(string);
        if (map != null && (c04512_aqy = map.get(string2)) != null) {
            c04512_aqy.delete();
            map.remove(string);
        }
    }

    public C04512_aqy jq(String string) {
        Map<String, C04512_aqy> map = this.bOB.get(this.aWi());
        if (map == null) {
            map = new HashMap<String, C04512_aqy>();
            this.bOB.put(this.aWi(), map);
        }
        return map.get(string);
    }

    private C04512_aqy a(String string, int n, int n2, C04511_aqx c04511_aqx) {
        C04512_aqy c04512_aqy;
        this.bOD.add(string);
        Map<String, C04512_aqy> map = this.bOB.get(this.aWi());
        if (map == null) {
            map = new HashMap<String, C04512_aqy>();
            this.bOB.put(this.aWi(), map);
        }
        if ((c04512_aqy = map.get(string)) == null) {
            c04512_aqy = new C04512_aqy(string, n, n2, c04511_aqx);
            map.put(string, c04512_aqy);
        }
        return c04512_aqy;
    }

    public void c(String string, int n, int n2, int n3, int n4) {
        if (!this.isSupported()) {
            return;
        }
        if (this.aWk().G(n, n2, n3, n4)) {
            return;
        }
        this.bOE = string;
        if (this.bOC++ > 1) {
            return;
        }
        C04512_aqy c04512_aqy = this.a(string, n3, n4, this);
        c04512_aqy.F(n, n2, n3, n4);
        this.bNT.pushState();
        if (!c04512_aqy.bOL) {
            this.bNT.fW(false);
            return;
        }
        this.aWk().update();
        c04512_aqy.aWE();
        this.bNT.fX(false);
    }

    private boolean isSupported() {
        return C02018_Nf.isSupported();
    }

    public void jl(String string) {
        if (!this.isSupported()) {
            return;
        }
        if (!string.equals(this.bOE)) {
            return;
        }
        this.bOE = null;
        if (this.bOC-- > 1) {
            return;
        }
        C04512_aqy c04512_aqy = this.jq(string);
        if (c04512_aqy.bOL) {
            c04512_aqy.aWF();
            c04512_aqy.bOL = false;
        }
        this.bNT.aWf();
        c04512_aqy.render();
    }

    public void U(String string, String string2) {
        C04512_aqy c04512_aqy;
        Map<String, C04512_aqy> map = this.bOB.get(string);
        if (map != null && (c04512_aqy = map.get(string2)) != null) {
            c04512_aqy.bOL = true;
        }
    }

    public void jm(String string) {
        C04512_aqy c04512_aqy = this.jq(string);
        if (c04512_aqy != null) {
            c04512_aqy.bOL = true;
        }
    }

    public int aWC() {
        return this.bOC;
    }

    public C04497_aqj aWD() {
        return this.aWe();
    }
}

