/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.clientcommon.util.C06942_ab;

public final class C02485_WV {
    private final List<C02485_WV> aNt = new LinkedList<C02485_WV>();
    private C02555_Xm qE;
    private C02485_WV aNu;

    private C02485_WV(C02555_Xm c02555_Xm, C02485_WV c02485_WV) {
        this.qE = c02555_Xm;
        this.aNu = c02485_WV;
    }

    private C02485_WV(C02555_Xm c02555_Xm) {
        this.qE = c02555_Xm;
    }

    public C02485_WV ez(String string) {
        this.qE = C06942_ab.mp(string);
        return this;
    }

    public C02485_WV f(String string, Object ... objectArray) {
        this.qE = C06942_ab.p(string, C06942_ab.m(objectArray));
        return this;
    }

    public C02485_WV eA(String string) {
        this.qE = C06942_ab.mq(string);
        return this;
    }

    public C02485_WV p(String string, String string2) {
        this.qE = C06942_ab.af(string, string2);
        return this;
    }

    public C02485_WV c(String string, C02555_Xm c02555_Xm) {
        this.qE = C06942_ab.f(string, c02555_Xm);
        return this;
    }

    public C02485_WV a(C02564_Xv c02564_Xv) {
        this.aiZ().c(c02564_Xv);
        return this;
    }

    public C02485_WV a(C02381_UX.N03248_a n03248_a, C02555_Xm c02555_Xm) {
        this.aiZ().b(n03248_a, c02555_Xm);
        return this;
    }

    public C02485_WV a(C02380_UW.N03246_a n03246_a, String string) {
        this.aiZ().b(n03246_a, string);
        return this;
    }

    public C02485_WV dF(int n) {
        this.aiZ().dJ(n);
        return this;
    }

    public C02485_WV d(C02489_WZ c02489_WZ) {
        this.aiZ().e(c02489_WZ);
        return this;
    }

    public C02485_WV dG(int n) {
        this.aiZ().dI(n);
        return this;
    }

    public C02485_WV aiO() {
        return this.dF(1);
    }

    public C02485_WV aiP() {
        return this.dF(2);
    }

    public C02485_WV aiQ() {
        return this.dF(4);
    }

    public C02485_WV aiR() {
        return this.dF(8);
    }

    public C02485_WV aiS() {
        return this.dF(16);
    }

    public C02485_WV aiT() {
        return this.dF(32);
    }

    public C02485_WV o(C02555_Xm c02555_Xm) {
        C02485_WV c02485_WV = new C02485_WV(c02555_Xm, this);
        this.aNt.add(c02485_WV);
        return c02485_WV;
    }

    public C02485_WV aiU() {
        return this.o(C06942_ab.bBb());
    }

    public C02485_WV eB(String string) {
        return this.o(C06942_ab.mp(string));
    }

    public C02485_WV aiV() {
        C02485_WV c02485_WV = this.aNu;
        if (c02485_WV == null) {
            throw new IllegalStateException("No parent builder");
        }
        return c02485_WV;
    }

    public C02555_Xm aiW() {
        C02555_Xm c02555_Xm = this.qE.ajv();
        for (C02485_WV c02485_WV : this.aNt) {
            c02555_Xm.s(c02485_WV.aiW());
        }
        return c02555_Xm;
    }

    public C02555_Xm aiX() {
        C02555_Xm c02555_Xm = C06942_ab.bBb();
        this.q(c02555_Xm);
        return c02555_Xm;
    }

    public static C02485_WV p(C02555_Xm c02555_Xm) {
        return new C02485_WV(c02555_Xm);
    }

    public static C02485_WV aiY() {
        return new C02485_WV(C06942_ab.bBb());
    }

    public static C02485_WV eC(String string) {
        return C02485_WV.aiY().ez(string);
    }

    private void q(C02555_Xm c02555_Xm) {
        c02555_Xm.s(this.qE.ajv());
        for (C02485_WV c02485_WV : this.aNt) {
            c02485_WV.q(c02555_Xm);
        }
    }

    private C02555_Xm aiZ() {
        C02555_Xm c02555_Xm = this.qE;
        if (c02555_Xm == null) {
            throw new IllegalStateException("not building");
        }
        return c02555_Xm;
    }
}

