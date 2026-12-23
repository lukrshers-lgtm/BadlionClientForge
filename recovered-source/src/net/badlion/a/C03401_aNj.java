/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03403_aNl;
import net.badlion.a.C03405_aNn;
import net.badlion.a.C03406_aNo;
import net.badlion.a.C05125_db;

public class C03401_aNj
extends C03343_aMe {
    public static final C03354_aMp<C02474_WK> cSf = (string, n04384_a) -> {
        String[] stringArray = string.split(":");
        if (stringArray.length == 1) {
            return C03355_aMq.na("shaders/").parse(string, n04384_a);
        }
        string = string.substring(string.indexOf(":") + 1);
        return C05125_db.jd.n("minecraft", string);
    };
    private static final C03354_aMp<Map<String, C03405_aNn>> cSg = (string, n04384_a) -> {
        HashMap<String, C03405_aNn> hashMap = new HashMap<String, C03405_aNn>();
        for (Map.Entry<String, String> entry : n04384_a.getProperties().entrySet()) {
            String string2 = entry.getKey();
            String string3 = entry.getValue();
            if (!string2.startsWith(string)) continue;
            String string4 = string2.replace("program.", "").replace(".enabled", "");
            C03405_aNn c03405_aNn = new C03405_aNn(string4, C03405_aNn.N04453_a.BOOL, string3);
            hashMap.put(string4, c03405_aNn);
        }
        return hashMap;
    };
    private static final C03354_aMp<Map<String, C03405_aNn>> cSh = (string, n04384_a) -> {
        HashMap<String, C03405_aNn> hashMap = new HashMap<String, C03405_aNn>();
        for (Map.Entry<String, String> entry : n04384_a.getProperties().entrySet()) {
            String string2 = entry.getKey();
            if (!string2.startsWith(string)) continue;
            C03405_aNn c03405_aNn = C03405_aNn.cNy.parse(string2, n04384_a);
            hashMap.put(c03405_aNn.name, c03405_aNn);
        }
        return hashMap;
    };
    public final C03344_aMf<String> cSi = new C03344_aMf();
    public final C03344_aMf<Boolean> cSj = new C03344_aMf();
    public final C03344_aMf<Boolean> cSk = new C03344_aMf();
    public final C03344_aMf<Boolean> cSl = new C03344_aMf();
    public final C03344_aMf<Boolean> cSm = new C03344_aMf();
    public final C03344_aMf<Boolean> cSn = new C03344_aMf();
    public final C03344_aMf<Boolean> cSo = new C03344_aMf();
    public final C03344_aMf<Boolean> cSp = new C03344_aMf();
    public final C03344_aMf<Boolean> cSq = new C03344_aMf();
    public final C03344_aMf<Boolean> cSr = new C03344_aMf();
    public final C03344_aMf<Boolean> cSs = new C03344_aMf();
    public final C03344_aMf<Boolean> cSt = new C03344_aMf();
    public final C03344_aMf<Boolean> cSu = new C03344_aMf();
    public final C03344_aMf<Boolean> cSv = new C03344_aMf();
    public final C03344_aMf<Boolean> cSw = new C03344_aMf();
    public final C03344_aMf<Boolean> cSx = new C03344_aMf();
    public final C03344_aMf<Boolean> cSy = new C03344_aMf();
    public final C03344_aMf<Boolean> cSz = new C03344_aMf();
    public final C03344_aMf<Boolean> cSA = new C03344_aMf();
    public final C03344_aMf<Boolean> cSB = new C03344_aMf();
    public final C03344_aMf<Boolean> cSC = new C03344_aMf();
    public final C03344_aMf<Boolean> cSD = new C03344_aMf();
    public final C03344_aMf<Map<String, C03403_aNl>> cSE = new C03344_aMf();
    public final C03344_aMf<Map<String, C03403_aNl>> cSF = new C03344_aMf();
    public final C03344_aMf<Map<String, C03403_aNl>> cSG = new C03344_aMf();
    public final C03344_aMf<C03403_aNl> cSH = new C03344_aMf();
    public final C03344_aMf<C03406_aNo> cSI = new C03344_aMf();
    public final C03344_aMf<Map<String, C03405_aNn>> cSJ = new C03344_aMf();
    public final C03344_aMf<Map<String, C03405_aNn>> cSK = new C03344_aMf();
    public final C03344_aMf<Map<String, C03405_aNn>> cSL = new C03344_aMf();

    public C03401_aNj(String string, List<String> list) {
        this.c(C03341_aMc.N04384_a.d(string, list));
        this.bED();
        this.bGn();
    }

    @Override
    protected void bED() {
        this.a("clouds", this.cSi, C03355_aMq.cQs);
        this.a("oldHandLight", this.cSj, C03355_aMq.cQo);
        this.a("dynamicHandLight", this.cSk, C03355_aMq.cQo);
        this.a("oldLighting", this.cSl, C03355_aMq.cQo);
        this.a("shadowTerrain", this.cSm, C03355_aMq.cQo);
        this.a("shadowTranslucent", this.cSn, C03355_aMq.cQo);
        this.a("shadowEntities", this.cSo, C03355_aMq.cQo);
        this.a("shadowBlockEntities", this.cSp, C03355_aMq.cQo);
        this.a("underwaterOverlay", this.cSq, C03355_aMq.cQo);
        this.a("sun", this.cSr, C03355_aMq.cQo);
        this.a("moon", this.cSs, C03355_aMq.cQo);
        this.a("vignette", this.cSt, C03355_aMq.cQo);
        this.a("backFace.solid", this.cSu, C03355_aMq.cQo);
        this.a("backFace.cutout", this.cSv, C03355_aMq.cQo);
        this.a("backFace.cutoutMipped", this.cSw, C03355_aMq.cQo);
        this.a("backFace.translucent", this.cSx, C03355_aMq.cQo);
        this.a("rain.depth", this.cSy, C03355_aMq.cQo);
        this.a("beacon.beam.depth", this.cSz, C03355_aMq.cQo);
        this.a("separateAo", this.cSA, C03355_aMq.cQo);
        this.a("frustum.culling", this.cSB, C03355_aMq.cQo);
        this.a("shadow.culling", this.cSC, C03355_aMq.cQo);
        this.a("particles.before.deferred", this.cSD, C03355_aMq.cQo);
        this.a("texture.gbuffers.", this.cSE, C03355_aMq.c(C03403_aNl.cNy));
        this.a("texture.deferred.", this.cSF, C03355_aMq.c(C03403_aNl.cNy));
        this.a("texture.composite.", this.cSG, C03355_aMq.c(C03403_aNl.cNy));
        this.a("texture.noise", this.cSH, C03403_aNl.cNy);
        this.a(".", this.cSI, C03406_aNo.cNy);
        this.a("uniform.", this.cSJ, cSh);
        this.a("variable.", this.cSK, cSh);
        this.a("program.", this.cSL, cSg);
    }
}

