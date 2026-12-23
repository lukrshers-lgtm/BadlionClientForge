/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03947_agP;
import net.badlion.a.C03964_agg;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04079_aip;

public class C03963_agf {
    private C04079_aip bds;
    private Map<String, C03993_ahI> bdt;
    private List<C03947_agP> ajg;
    private C03935_agD bdu;
    private String bdv;

    public C03963_agf(C04079_aip c04079_aip, Map<String, C03993_ahI> map, List<C03947_agP> list) {
        this.bds = c04079_aip;
        this.bdt = map;
        this.ajg = list;
        if (this.ajg == null) {
            this.ajg = new ArrayList<C03947_agP>();
        }
        if (this.bdt == null) {
            this.bdt = new LinkedHashMap<String, C03993_ahI>();
        }
        String string = "";
        this.gb(string);
        C03993_ahI c03993_ahI = this.bdt.get(string);
        if (c03993_ahI == null) {
            C03935_agD c03935_agD = C03964_agg.bdA.aAv();
            this.a(c03935_agD);
            return;
        }
        this.a((C03935_agD)c03993_ahI);
    }

    public C04079_aip azj() {
        return this.bds;
    }

    public Map<String, C03993_ahI> azk() {
        return this.bdt;
    }

    public List<C03947_agP> azl() {
        return this.ajg;
    }

    public C03935_agD azm() {
        return this.bdu;
    }

    public void a(C03935_agD c03935_agD) {
        this.bdu = c03935_agD;
        for (C03990_ahF c03990_ahF : this.bdu.getPaths()) {
            c03990_ahF.aBa();
        }
        this.bdt.put(this.bdv, c03935_agD);
    }

    public String azn() {
        return this.bdv;
    }

    public void gb(String string) {
        this.bdv = string;
    }

    public C03935_agD gc(String string) {
        return (C03935_agD)this.bdt.get(string);
    }
}

