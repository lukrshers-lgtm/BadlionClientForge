/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04462_aqA;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04497_aqj;
import net.badlion.a.C04498_aqk;
import net.badlion.a.C04501_aqn;
import net.badlion.a.C04502_aqo;
import net.badlion.a.C04503_aqp;
import net.badlion.a.C04504_aqq;
import net.badlion.a.C04505_aqr;
import net.badlion.a.C04506_aqs;
import net.badlion.a.C04507_aqt;
import net.badlion.a.C04508_aqu;
import net.badlion.a.C04509_aqv;
import net.badlion.a.C04510_aqw;
import net.badlion.a.C04511_aqx;
import net.badlion.a.C05125_db;

public class C04495_aqh {
    private final Deque<C04497_aqj> bND = new ArrayDeque<C04497_aqj>();
    private final C04511_aqx bNE = new C04511_aqx(this);
    private final C04462_aqA bNF = new C04462_aqA(this);
    private final C04510_aqw bNG = new C04510_aqw(this);
    private final C04508_aqu bNH = new C04508_aqu(this);
    private final C04509_aqv bNI = new C04509_aqv(this);
    private final C04506_aqs bNJ = new C04506_aqs(this);
    private final C04505_aqr bNK = new C04505_aqr(this);
    private final C04507_aqt bNL = new C04507_aqt(this);
    private final C04504_aqq bNM = new C04504_aqq(this);
    private final C04502_aqo bNN = new C04502_aqo(this);
    private final C04501_aqn bNO = new C04501_aqn(this);
    private final List<C04496_aqi> bNP = new ArrayList<C04496_aqi>();
    private C04498_aqk bNQ = C04498_aqk.DEFAULT_LIGHT;
    private C02508_Ws bNR = null;
    private String bNS = "";

    public C04495_aqh() {
        this.bNP.add(this.bNE);
        this.bNP.add(this.bNF);
        this.bNP.add(this.bNG);
        this.bNP.add(this.bNH);
        this.bNP.add(this.bNI);
        this.bNP.add(this.bNJ);
        this.bNP.add(this.bNK);
        this.bNP.add(this.bNL);
        this.bNP.add(this.bNM);
        this.bNP.add(this.bNN);
        this.bNP.add(this.bNO);
    }

    public void a(String string, C02508_Ws c02508_Ws, int n, int n2) {
        if (this.bNR != null) {
            throw new IllegalStateException("Called start twice before calling end!");
        }
        this.bNR = c02508_Ws;
        this.bNS = string;
        this.bNN.bx(n, n2);
        this.bND.clear();
        this.bND.add(new C04497_aqj());
        C05125_db.iW.aek();
        for (C04496_aqi c04496_aqi : this.bNP) {
            c04496_aqi.start();
        }
    }

    public void end(String string) {
        if (this.bNR == null) {
            throw new IllegalStateException("Called end without calling start!");
        }
        for (C04496_aqi c04496_aqi : this.bNP) {
            c04496_aqi.end();
        }
        this.bNR = null;
        this.bNS = "";
        this.bND.clear();
        C05125_db.iW.aej();
    }

    C04497_aqj aWe() {
        return this.bND.peek();
    }

    public void pushState() {
        this.bND.push(this.aWe().aWw());
    }

    public void aWf() {
        this.bND.pop();
        this.bNF.update();
    }

    public void ji(String string) {
        this.bNI.ji(string);
    }

    public void jj(String string) {
        this.bNE.jp(string);
    }

    public void R(String string, String string2) {
        this.bNE.R(string, string2);
    }

    public boolean S(String string, String string2) {
        return this.bNI.S(string, string2);
    }

    public void T(String string, String string2) {
        this.bNI.T(string, string2);
    }

    public void fV(boolean bl) {
        this.aWe().bNU = bl;
    }

    public void fW(boolean bl) {
        this.aWe().bNZ = bl;
    }

    public void fX(boolean bl) {
        this.aWe().bOa = bl;
    }

    public void jk(String string) {
        if (string == null) {
            this.aWe().bNY = null;
            return;
        }
        this.aWe().bNY = string.toLowerCase(Locale.ROOT);
    }

    public void fY(boolean bl) {
        this.aWe().bNV = bl;
    }

    public void fZ(boolean bl) {
        this.aWe().bNW = bl;
    }

    public void w(int n, int n2, int n3, int n4) {
        this.bNF.w(n, n2, n3, n4);
    }

    public void x(int n, int n2, int n3, int n4) {
        this.bNF.x(n, n2, n3, n4);
    }

    public void y(double d2, double d3, double d4) {
        this.aWe().bOb *= d2;
        this.aWe().bOc *= d3;
        this.aWe().bOd *= d4;
    }

    public int d(C02444_Vh c02444_Vh, int n, int n2) {
        return this.bNJ.a(c02444_Vh, n, n2, false);
    }

    public int a(C02444_Vh c02444_Vh, int n, int n2, boolean bl) {
        return this.bNJ.a(c02444_Vh, n, n2, bl);
    }

    public void a(String string, int n, int n2, boolean bl, float f2) {
        this.bNH.a(string, n, n2, bl, f2);
    }

    public void a(String string, int n, int n2, boolean bl) {
        this.bNH.a(string, n, n2, bl, 1.0f);
    }

    public void b(String string, int n, int n2, boolean bl, float f2) {
        this.bNH.b(string, n, n2, bl, f2);
    }

    public void b(String string, int n, int n2, boolean bl) {
        this.bNH.b(string, n, n2, bl, 1.0f);
    }

    public int cq(String string) {
        return this.bNH.cq(string);
    }

    public void c(String string, int n, int n2, int n3) {
        this.bNN.c(string, n, n2, n3);
    }

    public void d(String string, int n, int n2, int n3) {
        this.bNN.d(string, n, n2, n3);
    }

    public boolean a(String string, int n, char c2, boolean bl) {
        return this.bNO.a(string, n, c2, bl);
    }

    public int b(int n, int n2, List<C02444_Vh> list) {
        return this.a(null, n, n2, list);
    }

    public int a(String string, int n, int n2, List<C02444_Vh> list) {
        return this.bNK.a(string, n, n2, list);
    }

    public int a(String string, int n, int n2, List<C02444_Vh> list, boolean bl) {
        return this.bNK.a(string, n, n2, list, bl);
    }

    public void a(String string, int n, int n2, List<C02448_Vl> list, boolean bl, boolean bl2) {
        this.bNK.a(string, n, n2, list, bl, bl2);
    }

    public int y(int n, int n2, int n3, int n4) {
        return this.bNM.b(null, n, n2, n3, n4);
    }

    public int b(String string, int n, int n2, int n3, int n4) {
        return this.bNM.b(string, n, n2, n3, n4);
    }

    public int a(String string, int n, int n2, int n3, int n4, int n5) {
        return this.bNM.a(string, n, n2, n3, n4, n5);
    }

    public void z(int n, int n2, int n3, int n4) {
        this.bNL.z(n, n2, n3, n4);
    }

    public void A(int n, int n2, int n3, int n4) {
        this.bNL.A(n, n2, n3, n4);
    }

    public void aj(int n, int n2, int n3) {
        this.bNL.aj(n, n2, n3);
    }

    public C04503_aqp B(int n, int n2, int n3, int n4) {
        return this.bNN.B(n, n2, n3, n4);
    }

    public int C(int n, int n2, int n3, int n4) {
        C04503_aqp c04503_aqp = this.B(n, n2, n3, n4);
        if (c04503_aqp == null) {
            return -1;
        }
        return c04503_aqp.getButton();
    }

    public boolean D(int n, int n2, int n3, int n4) {
        return this.bNN.D(n, n2, n3, n4);
    }

    public void f(int n, int n2, int n3, int n4, int n5) {
        if (this.aWk().G(n, n2, n3, n4)) {
            return;
        }
        if (this.aWe().bNZ) {
            C05125_db.iY.f(n, n2, n + n3, n2 + n4, n5);
        }
    }

    public C02508_Ws aWg() {
        return this.bNR;
    }

    public String a(String string, int n, int n2, int n3, int n4, String string2, boolean bl) {
        return this.bNI.a(string, n, n2, n3, n4, string2, bl);
    }

    public void c(String string, int n, int n2, int n3, int n4) {
        this.bNE.c(string, n, n2, n3, n4);
    }

    public void jl(String string) {
        this.bNE.jl(string);
    }

    public void U(String string, String string2) {
        this.bNE.U(string, string2);
    }

    public void jm(String string) {
        this.bNE.jm(string);
    }

    public float f(String string, int n, int n2) {
        return this.bNH.f(string, n, n2);
    }

    public void jn(String string) {
        this.ji(string);
    }

    public void aWh() {
        this.bNJ.aWh();
    }

    public void a(C04498_aqk c04498_aqk) {
        this.bNQ = c04498_aqk;
    }

    public void au(List<String> list) {
        this.bNG.au(list);
    }

    public void c(List<String> list, boolean bl) {
        this.bNG.c(list, bl);
    }

    String aWi() {
        return this.bNS;
    }

    C04511_aqx aWj() {
        return this.bNE;
    }

    C04462_aqA aWk() {
        return this.bNF;
    }

    C04510_aqw aWl() {
        return this.bNG;
    }

    C04508_aqu aWm() {
        return this.bNH;
    }

    C04509_aqv aWn() {
        return this.bNI;
    }

    C04506_aqs aWo() {
        return this.bNJ;
    }

    C04505_aqr aWp() {
        return this.bNK;
    }

    C04507_aqt aWq() {
        return this.bNL;
    }

    C04504_aqq aWr() {
        return this.bNM;
    }

    C04502_aqo aWs() {
        return this.bNN;
    }

    C04501_aqn aWt() {
        return this.bNO;
    }

    C04498_aqk aWu() {
        return this.bNQ;
    }
}

