/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01520_EK;
import net.badlion.a.C01530_EU;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01519_EJ
extends C01325_Ab<C01519_EJ> {
    private final C01512_EC aeW;
    private final C01325_Ab<?> aeX;
    private final C01325_Ab<?> aeY;
    private Integer aeZ = null;
    private Integer afa = null;
    private final C07049_cx<Integer> Pk;

    public C01519_EJ() {
        this(null);
    }

    public C01519_EJ(String string) {
        this(string, null);
    }

    public C01519_EJ(String string, C07049_cx<Integer> c07049_cx) {
        this(string, "", c07049_cx);
    }

    public C01519_EJ(String string, String string2, C07049_cx<Integer> c07049_cx) {
        this.Pk = c07049_cx;
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
        this.bT("transparent-integer-input-element");
        if (string != null) {
            this.d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string + ":").bT("transparent-integer-input-element-label")).bT(string2 + "-label")});
        }
        this.aeW = new C01512_EC.N02272_a().b(C01530_EU.afg).bg(11).w(new C01520_EK(this, c07049_cx)).DX();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01512_EC)this.aeW.bT("transparent-integer-input-element-input")).cf("0");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.aeX = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("transparent-integer-input-element-button-container")).bT("transparent-integer-input-element-plus")).a(new C01809_Ji(false, true, false, false))).y((C06310_zu<?>)new C01331_Ah("+").bT("transparent-integer-input-element-text"));
        c06310_zuArray2[0] = this.aeX;
        this.aeY = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("transparent-integer-input-element-button-container")).bT("transparent-integer-input-element-minus")).a(new C01809_Ji(false, false, false, true))).y((C06310_zu<?>)new C01331_Ah("-").bT("transparent-integer-input-element-text"));
        c06310_zuArray2[1] = this.aeY;
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("transparent-integer-input-element-buttons-container")).d(c06310_zuArray2);
        this.d(c06310_zuArray);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        int n4 = 0;
        if (this.aeX.H(n, n2)) {
            n4 = 1;
        } else if (this.aeY.H(n, n2)) {
            n4 = -1;
        }
        if (n4 != 0) {
            int n5 = this.getValue() + n4;
            if (this.aeZ != null && n5 < this.aeZ) {
                return true;
            }
            if (this.afa != null && n5 > this.afa) {
                return true;
            }
            this.aeW.cf(Integer.toString(n5));
            if (this.Pk != null) {
                this.Pk.update(n5);
            }
            return true;
        }
        return super.m(n, n2, n3);
    }

    public C01519_EJ cl(String string) {
        try {
            int n = Integer.parseInt(string);
            if (this.aeZ != null && n < this.aeZ) {
                return this;
            }
            if (this.afa != null && n > this.afa) {
                return this;
            }
            this.aeW.cf(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return this;
    }

    public int getValue() {
        String string = this.aeW.DU();
        if (!this.aeW.DT().a(string)) {
            if (this.aeZ != null) {
                return this.aeZ;
            }
            return 0;
        }
        try {
            if (this.aeZ != null && this.afa != null) {
                return C02524_XH.O(Integer.parseInt(string), this.aeZ, this.afa);
            }
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            if (this.aeZ != null) {
                return this.aeZ;
            }
            return 0;
        }
    }

    public Integer Eh() {
        return this.aeZ;
    }

    public C01519_EJ g(Integer n) {
        this.aeZ = n;
        return this;
    }

    public Integer Ei() {
        return this.afa;
    }

    public C01519_EJ h(Integer n) {
        this.afa = n;
        return this;
    }

    static /* synthetic */ Integer a(C01519_EJ c01519_EJ) {
        return c01519_EJ.aeZ;
    }

    static /* synthetic */ Integer b(C01519_EJ c01519_EJ) {
        return c01519_EJ.afa;
    }
}

