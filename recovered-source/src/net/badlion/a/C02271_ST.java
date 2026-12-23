/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02179_Qh;
import net.badlion.a.C02180_Qi;
import net.badlion.a.C02270_SS;
import net.badlion.a.C02272_SU;
import net.badlion.a.C02273_SV;
import net.badlion.a.C02274_SW;
import net.badlion.a.C02275_SX;
import net.badlion.a.C02276_SY;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;

public class C02271_ST
extends C02270_SS {
    protected <V> void a(String string, boolean bl, V[] VArray) {
        this.a(string, new String[0], bl, null, null, VArray, null);
    }

    protected <V> void a(String string, boolean bl, C02396_Um<V> c02396_Um, V[] VArray) {
        this.a(string, new String[0], bl, c02396_Um, null, VArray, null);
    }

    protected <V> void a(String string, String[] stringArray, boolean bl, V[] VArray) {
        this.a(string, stringArray, bl, null, null, VArray, null);
    }

    protected <V> void a(String string, boolean bl, V[] VArray, V v) {
        this.a(string, new String[0], bl, null, null, VArray, v);
    }

    protected <V> void a(String string, String[] stringArray, boolean bl, V[] VArray, V v) {
        this.a(string, stringArray, bl, null, null, VArray, v);
    }

    protected <V> void a(String string, boolean bl, C02392_Ui<V> c02392_Ui, V[] VArray, V v) {
        this.a(string, new String[0], bl, null, c02392_Ui, VArray, v);
    }

    protected <V> void a(String string, String[] stringArray, boolean bl, C02392_Ui<V> c02392_Ui, V[] VArray, V v) {
        this.a(string, stringArray, bl, null, c02392_Ui, VArray, v);
    }

    protected <V> void a(String string, boolean bl, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui, V[] VArray, V v) {
        this.a(string, new String[0], bl, c02396_Um, c02392_Ui, VArray, v);
    }

    @Override
    protected <V> void a(String string, String[] stringArray, boolean bl, C02396_Um<V> c02396_Um, C02392_Ui<V> c02272_SU, V[] VArray, V v) {
        if (VArray == null || VArray.length == 0) {
            return;
        }
        if (c02272_SU == null) {
            c02272_SU = new C02272_SU(this);
        }
        if (v == null) {
            v = VArray[0];
        }
        C02172_Qa c02172_Qa = new C02172_Qa(new C02276_SY(-155 + this.aJB % 2 * 160, 21 * (this.aJB / 2) - 12));
        C02108_PP.N02956_a n02956_a = C02108_PP.N02956_a.aGI;
        if (bl) {
            if (VArray[0] instanceof Float && VArray.length == 2) {
                float f2 = ((Float)VArray[0]).floatValue();
                float f3 = ((Float)VArray[1]).floatValue();
                C02272_SU c02272_SU2 = c02272_SU;
                C02396_Um<V> c02396_Um2 = c02396_Um;
                Float f4 = (Float)v;
                C02180_Qi c02180_Qi = (C02180_Qi)this.aJC.a(c02172_Qa, n02956_a.width, n02956_a.height, f2, f3, true, new C02273_SV(this, c02396_Um2, string), (C02392_Ui<Float>)c02272_SU2).Tq();
                c02180_Qi.c(f4);
            } else {
                C02179_Qh c02179_Qh = (C02179_Qh)this.aJC.a(c02172_Qa, C02108_PP.N02956_a.aGI, VArray, new C02274_SW(this, c02396_Um, string), c02272_SU).Tq();
                c02179_Qh.u(v);
            }
        } else {
            C02175_Qd c02175_Qd = (C02175_Qd)this.aJC.b(c02172_Qa, C02108_PP.N02956_a.aGI, VArray, new C02275_SX(this, c02396_Um, string), c02272_SU).Tq();
            c02175_Qd.s(v);
        }
        if (stringArray.length > 0) {
            this.aJC.a(false, stringArray);
        }
        ++this.aJB;
    }
}

