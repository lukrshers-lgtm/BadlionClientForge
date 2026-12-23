/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Collections;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02109_PQ;
import net.badlion.a.C02110_PR;
import net.badlion.a.C02111_PS;
import net.badlion.a.C02112_PT;
import net.badlion.a.C02113_PU;
import net.badlion.a.C02114_PV;
import net.badlion.a.C02115_PW;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02174_Qc;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02176_Qe;
import net.badlion.a.C02177_Qf;
import net.badlion.a.C02178_Qg;
import net.badlion.a.C02179_Qh;
import net.badlion.a.C02180_Qi;
import net.badlion.a.C02181_Qj;
import net.badlion.a.C02182_Qk;
import net.badlion.a.C02390_Ug;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C02395_Ul;
import net.badlion.a.C02396_Um;
import net.badlion.a.C02399_Up;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.clientcommon.util.C07040_co;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02108_PP {
    public static final C02391_Uh aGB = new C02390_Ug(Collections.singletonList("optifine/lang/"));
    private final C02107_PO aGC;
    private C02115_PW aGD = null;

    public C02108_PP(C02107_PO c02107_PO) {
        this.aGC = c02107_PO;
    }

    public C02108_PP dw(String string) {
        this.aGC.setTitle(string);
        return this;
    }

    public C02108_PP To() {
        this.aGC.m(true);
        return this;
    }

    public C02108_PP b(C02394_Uk c02394_Uk) {
        this.aGC.a(c02394_Uk);
        return this;
    }

    public C02108_PP b(C02395_Ul c02395_Ul) {
        this.aGC.a(c02395_Ul);
        return this;
    }

    public <V> C02108_PP a(C02172_Qa c02172_Qa, int n, int n2, @NotNull V[] VArray, @Nullable C02396_Um<V> c02109_PQ, C02392_Ui<V> c02392_Ui) {
        C02179_Qh<V> c02179_Qh = new C02179_Qh<V>(c02172_Qa, n, n2, VArray, c02109_PQ != null ? c02109_PQ : new C02109_PQ(this), c02392_Ui);
        this.a(c02179_Qh);
        return this;
    }

    public <V> C02108_PP a(String string, C02172_Qa c02172_Qa, int n, int n2, @NotNull V[] VArray, C02392_Ui<V> c02392_Ui) {
        return this.a(c02172_Qa, n, n2, VArray, new C02110_PR(this, string), c02392_Ui);
    }

    public C02108_PP a(C02172_Qa c02172_Qa, int n, int n2, float f2, float f3, boolean bl, @Nullable C02396_Um<Float> c02111_PS, C02392_Ui<Float> c02392_Ui) {
        C02180_Qi c02180_Qi = new C02180_Qi(c02172_Qa, n, n2, f2, f3, bl, c02111_PS != null ? c02111_PS : new C02111_PS(this), c02392_Ui);
        this.a(c02180_Qi);
        return this;
    }

    public C02108_PP a(String string, C02172_Qa c02172_Qa, int n, int n2, float f2, float f3, boolean bl, C02392_Ui<Float> c02392_Ui) {
        C02180_Qi c02180_Qi = new C02180_Qi(c02172_Qa, n, n2, f2, f3, bl, new C02112_PT(this, string), c02392_Ui);
        this.a(c02180_Qi);
        return this;
    }

    public <V> C02108_PP a(C02172_Qa c02172_Qa, N02956_a n02956_a, @NotNull V[] VArray, @Nullable C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        return this.a(c02172_Qa, n02956_a.width, n02956_a.height, VArray, c02396_Um, c02392_Ui);
    }

    public C02108_PP a(C02172_Qa c02172_Qa, N02956_a n02956_a, float f2, float f3, boolean bl, @Nullable C02396_Um<Float> c02396_Um, C02392_Ui<Float> c02392_Ui) {
        return this.a(c02172_Qa, n02956_a.width, n02956_a.height, f2, f3, bl, c02396_Um, c02392_Ui);
    }

    public <V> C02108_PP a(String string, C02172_Qa c02172_Qa, N02956_a n02956_a, @NotNull V[] VArray, C02392_Ui<V> c02392_Ui) {
        return this.a(string, c02172_Qa, n02956_a.width, n02956_a.height, VArray, c02392_Ui);
    }

    public C02108_PP a(String string, C02172_Qa c02172_Qa, N02956_a n02956_a, float f2, float f3, boolean bl, C02392_Ui<Float> c02392_Ui) {
        return this.a(string, c02172_Qa, n02956_a.width, n02956_a.height, f2, f3, bl, c02392_Ui);
    }

    public <V> C02108_PP b(C02172_Qa c02172_Qa, int n, int n2, @Nullable V[] VArray, @Nullable C02396_Um<V> c02113_PU, C02392_Ui<V> c02392_Ui) {
        C02175_Qd<V> c02175_Qd = new C02175_Qd<V>(c02172_Qa, n, n2, VArray, c02113_PU != null ? c02113_PU : new C02113_PU(this), c02392_Ui);
        this.a(c02175_Qd);
        return this;
    }

    public <V> C02108_PP b(String string, C02172_Qa c02172_Qa, int n, int n2, @Nullable V[] VArray, C02392_Ui<V> c02392_Ui) {
        return this.b(c02172_Qa, n, n2, VArray, new C02114_PV(this, VArray, string), c02392_Ui);
    }

    public <V> C02108_PP b(C02172_Qa c02172_Qa, N02956_a n02956_a, @Nullable V[] VArray, @Nullable C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        return this.b(c02172_Qa, n02956_a.width, n02956_a.height, VArray, c02396_Um, c02392_Ui);
    }

    public <V> C02108_PP b(String string, C02172_Qa c02172_Qa, N02956_a n02956_a, @Nullable V[] VArray, C02392_Ui<V> c02392_Ui) {
        return this.b(string, c02172_Qa, n02956_a.width, n02956_a.height, VArray, c02392_Ui);
    }

    public C02108_PP a(String string, C02172_Qa c02172_Qa, N02956_a n02956_a, C02392_Ui<String> c02392_Ui) {
        return this.b(c02172_Qa, n02956_a.width, n02956_a.height, new String[]{string}, null, c02392_Ui);
    }

    public C02108_PP a(String string, int n, C02172_Qa c02172_Qa) {
        this.a(new C02177_Qf(string, n, c02172_Qa));
        return this;
    }

    public C02108_PP a(String string, C02172_Qa c02172_Qa) {
        this.a(new C02177_Qf(string, c02172_Qa));
        return this;
    }

    public C02108_PP a(C07040_co<String> c07040_co, int n, boolean bl, C02172_Qa c02172_Qa) {
        this.a(new C02177_Qf(c02172_Qa, c07040_co, n, bl));
        return this;
    }

    public C02108_PP b(String string, int n, C02172_Qa c02172_Qa) {
        this.a(new C02177_Qf(string, n, c02172_Qa, true));
        return this;
    }

    public C02108_PP b(String string, C02172_Qa c02172_Qa) {
        this.a(new C02177_Qf(string, c02172_Qa, true));
        return this;
    }

    public C02108_PP a(boolean bl, String ... stringArray) {
        if (stringArray == null || stringArray.length == 0) {
            return this;
        }
        this.aGC.dc().b(bl, stringArray);
        return this;
    }

    public C02108_PP a(C02399_Up c02399_Up) {
        this.aGC.dc().b(c02399_Up);
        return this;
    }

    public C02108_PP cx(int n) {
        if (this.aGD != null) {
            throw new IllegalStateException("A container is already being built!");
        }
        this.aGD = this.aGC.C(n);
        return this;
    }

    public <V> C02108_PP a(C02392_Ui<V> c02392_Ui) {
        C02117_PY c02117_PY = this.aGC.dc();
        if (!(c02117_PY instanceof C02175_Qd)) {
            throw new IllegalStateException("Can't apply a right click callback to a non-button element!");
        }
        ((C02175_Qd)c02117_PY).c(c02392_Ui);
        return this;
    }

    public <V> C02108_PP b(C02392_Ui<V> c02392_Ui) {
        C02117_PY c02117_PY = this.aGC.dc();
        if (!(c02117_PY instanceof C02178_Qg)) {
            throw new IllegalStateException("Can't apply a stop sliding callback to a non-slider element!");
        }
        ((C02178_Qg)c02117_PY).e(c02392_Ui);
        return this;
    }

    public C02108_PP Tp() {
        this.aGC.dc().setDisabled(true);
        return this;
    }

    public C02182_Qk a(C02174_Qc c02174_Qc, int n, int n2) {
        C02182_Qk c02182_Qk = new C02182_Qk(this.aGC, c02174_Qc, n, n2);
        this.a(c02182_Qk);
        return c02182_Qk;
    }

    public C02108_PP a(C05270_gN c05270_gN, C02172_Qa c02172_Qa, N02956_a n02956_a) {
        this.a(new C02176_Qe(c05270_gN, c02172_Qa, n02956_a));
        return this;
    }

    public C02108_PP a(C02172_Qa c02172_Qa, N02956_a n02956_a, C02392_Ui<String> c02392_Ui, String string) {
        this.a(new C02181_Qj(c02172_Qa, n02956_a.width, n02956_a.height, string, c02392_Ui));
        return this;
    }

    public C02117_PY Tq() {
        return this.aGC.dc();
    }

    public C02107_PO Tr() {
        return this.aGC;
    }

    private void a(C02117_PY c02117_PY) {
        this.aGC.a(c02117_PY);
        if (this.aGD != null) {
            if (this.aGD.isFull()) {
                this.aGD = null;
            } else {
                this.aGD.a(c02117_PY);
            }
        }
    }

    public void d(@Nullable C02508_Ws c02508_Ws) {
        C05125_db.minecraft.k(c02508_Ws);
        C02394_Uk c02394_Uk = this.aGC.de();
        if (c02394_Uk != null) {
            c02394_Uk.c(this.aGC);
        }
    }

    public static String[] h(String string, int n) {
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            stringArray[i] = aGB.translate(string + ".tooltip." + (i + 1), new Object[0]);
        }
        return stringArray;
    }

    public static class N02956_a {
        public static final N02956_a aGH = new N02956_a(310, 20);
        public static final N02956_a aGI = new N02956_a(150, 20);
        public static final N02956_a aGJ = new N02956_a(200, 20);
        public static final N02956_a aGK = new N02956_a(98, 20);
        public static final N02956_a aGL = new N02956_a(125, 20);
        public static final N02956_a aGM = new N02956_a(72, 20);
        public static final N02956_a aGN = new N02956_a(70, 20);
        public static final N02956_a aGO = new N02956_a(20, 20);
        public final int width;
        public final int height;

        public N02956_a(int n, int n2) {
            this.width = n;
            this.height = n2;
        }
    }
}

