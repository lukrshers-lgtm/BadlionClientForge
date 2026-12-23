/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01303_AF;
import net.badlion.a.C01304_AG;
import net.badlion.a.C01305_AH;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C05270_gN;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01302_AE<K, T extends C01302_AE<?, ?>>
extends C01300_AC<T> {
    private final K[] values;
    private final C07049_cx<K> Pk;
    private final Function<K, String> YD;
    private C01678_HJ Dw;
    private long PP = -1L;
    private boolean YE = false;

    public C01302_AE(String string, K[] KArray, C07049_cx<K> c07049_cx) {
        this("", string, KArray, c07049_cx);
    }

    public C01302_AE(C05270_gN c05270_gN, K[] KArray, C07049_cx<K> c07049_cx) {
        this(c05270_gN.nz(), KArray, c07049_cx);
    }

    public C01302_AE(String string, String string2, K[] KArray, C07049_cx<K> c07049_cx) {
        this(string, string2, KArray, c07049_cx, new C01303_AF());
    }

    public C01302_AE(String string, C05270_gN c05270_gN, K[] KArray, C07049_cx<K> c07049_cx) {
        this(string, c05270_gN.nz(), KArray, c07049_cx);
    }

    public C01302_AE(String string, K[] KArray, C07049_cx<K> c07049_cx, Function<K, String> function) {
        this("", string, KArray, c07049_cx, function);
    }

    public C01302_AE(C05270_gN c05270_gN, K[] KArray, C07049_cx<K> c07049_cx, Function<K, String> function) {
        this(c05270_gN.nz(), KArray, c07049_cx, function);
    }

    public C01302_AE(String string, String string2, K[] KArray, C07049_cx<K> c07049_cx, Function<K, String> function) {
        this(string, string2, KArray, c07049_cx, function, new String[0]);
    }

    public C01302_AE(String string, C05270_gN c05270_gN, K[] KArray, C07049_cx<K> c07049_cx, Function<K, String> function) {
        this(string, c05270_gN.nz(), KArray, c07049_cx, function);
    }

    public C01302_AE(String string, String string2, K[] KArray, C07049_cx<K> c07049_cx, Function<K, String> function, String ... stringArray) {
        super(string, string2, stringArray);
        this.values = KArray;
        this.Pk = c07049_cx;
        this.YD = function;
    }

    public C01302_AE(String string, C05270_gN c05270_gN, K[] KArray, C07049_cx<K> c07049_cx, Function<K, String> function, String ... stringArray) {
        this(string, c05270_gN.nz(), KArray, c07049_cx, function, stringArray);
    }

    public C01302_AE<?, ?> bG(boolean bl) {
        this.YE = bl;
        return this;
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            this.T(n, n2);
            return true;
        }
        return false;
    }

    private void T(int n, int n2) {
        long l = System.currentTimeMillis();
        if (this.Dw != null) {
            this.Dw.rE();
            this.Hv.getElements().remove(this.Dw);
            this.Dw = null;
            this.PP = l;
            return;
        }
        if (this.PP > l - 100L) {
            return;
        }
        this.PP = l;
        this.Dw = ((C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, new C01304_AG(this)).bT("right-click-right-margin")).g(10, true)).J(this);
        if (this.YE) {
            this.Dw.a(new C01874_Ku(this.x), new C01874_Ku(this.y + this.width + 10.0f));
        } else {
            this.Dw.a(new C01874_Ku(n), new C01874_Ku(n2 + 10));
        }
        for (int i = 0; i < this.values.length; ++i) {
            K k = this.values[i];
            this.Dw.a(10, (C01343_At.N02094_a)new C01305_AH(this, k), new C06310_zu[]{new C01331_Ah((String)this.YD.apply(k)).bT("right-click-option-text")});
            if (i >= this.values.length - 1) continue;
            this.Dw.FZ();
        }
        this.Hv.p(this.Dw);
        this.Dw.k(this.Hv);
        this.Dw.Bl();
    }

    public C01678_HJ Cb() {
        return this.Dw;
    }

    static /* synthetic */ void a(C01302_AE c01302_AE, int n, int n2) {
        c01302_AE.T(n, n2);
    }

    static /* synthetic */ C07049_cx a(C01302_AE c01302_AE) {
        return c01302_AE.Pk;
    }
}

