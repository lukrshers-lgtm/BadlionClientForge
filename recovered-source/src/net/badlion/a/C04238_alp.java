/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01343_At;
import net.badlion.a.C01570_FH;
import net.badlion.a.C02583_YN;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C04237_alo;
import net.badlion.a.C05125_db;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04238_alp<V>
extends C02584_YO<C04238_alp<V>, V> {
    private static final Map<String, MutableBoolean> buT = new HashMap<String, MutableBoolean>();
    private final List<C02583_YN> elements;
    private final C02584_YO buU;
    private final String label;
    private final Runnable buQ;
    private MutableBoolean buO;

    public C04238_alp(String string, String string2, Runnable runnable) {
        this(string, string2, runnable, null);
    }

    public C04238_alp(String string2, String string3, Runnable runnable, String string4) {
        this(string2, buT.computeIfAbsent(string3, string -> new MutableBoolean()), runnable, string4);
    }

    public C04238_alp(String string, MutableBoolean mutableBoolean, Runnable runnable) {
        this(string, mutableBoolean, runnable, null);
    }

    public C04238_alp(String string, MutableBoolean mutableBoolean, Runnable runnable, String string2) {
        super(string, string2);
        this.buU = null;
        this.label = string;
        this.buO = mutableBoolean;
        this.elements = new ArrayList<C02583_YN>();
        this.buQ = runnable;
    }

    public C04238_alp(C02584_YO c02584_YO, String string2, Runnable runnable) {
        this(c02584_YO, buT.computeIfAbsent(string2, string -> new MutableBoolean()), runnable);
    }

    public C04238_alp(C02584_YO c02584_YO, MutableBoolean mutableBoolean, Runnable runnable) {
        super(c02584_YO.getName(), c02584_YO.getDescription());
        this.buU = c02584_YO;
        this.label = null;
        this.buO = mutableBoolean;
        this.elements = new ArrayList<C02583_YN>();
        this.buQ = runnable;
    }

    @Override
    public C06310_zu<?> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        ArrayList arrayList = new ArrayList();
        float f3 = C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? (f2 -= 16.0f) - 16.0f : (f2 -= 12.0f) - 12.0f;
        for (C02583_YN c02583_YN : this.elements) {
            arrayList.add(c02583_YN.a(c02613_Yr, f2));
        }
        C01570_FH c01570_FH = this.buU != null ? (C01570_FH)this.buU.a(c02588_YS, c02613_Yr, f2 - (float)(this.buO == null ? 0 : 35)) : new C01570_FH(f2 - (float)(this.buO == null ? 0 : 35), this.label, new C06309_zt());
        return new C04237_alo(f3, c01570_FH, this.buO, this.buQ, arrayList);
    }

    public C04238_alp<V> b(C02584_YO<?, ?> c02584_YO) {
        if (c02584_YO != null) {
            this.elements.add(c02584_YO);
        }
        return this;
    }

    public C04238_alp<V> hC(String string) {
        this.elements.add(new C02587_YR.N03482_c(string));
        return this;
    }

    public C04238_alp<V> b(boolean bl, String string, C01343_At.N02094_a n02094_a) {
        if (bl) {
            return this.c(string, n02094_a);
        }
        return this;
    }

    public C04238_alp<V> c(String string, C01343_At.N02094_a n02094_a) {
        this.elements.add(new C02587_YR.N03480_a(string, n02094_a));
        return this;
    }

    public C04238_alp<V> b(boolean bl, String string, String string2, C01343_At.N02094_a n02094_a) {
        if (bl) {
            return this.c(string, string2, n02094_a);
        }
        return this;
    }

    public C04238_alp<V> c(String string, String string2, C01343_At.N02094_a n02094_a) {
        this.elements.add(new C02587_YR.N03480_a(string, string2, n02094_a));
        return this;
    }

    public C04238_alp<V> b(boolean bl, String string, String string2, C01343_At.N02094_a n02094_a, boolean bl2) {
        if (bl) {
            return this.b(string, string2, n02094_a, bl2);
        }
        return this;
    }

    public C04238_alp<V> b(String string, String string2, C01343_At.N02094_a n02094_a, boolean bl) {
        this.elements.add(new C02587_YR.N03480_a(string, string2, n02094_a, bl));
        return this;
    }

    public C04238_alp<V> b(boolean bl, C02584_YO<?, ?> ... c02584_YOArray) {
        if (bl) {
            return this.b(c02584_YOArray);
        }
        return this;
    }

    public C04238_alp<V> b(C02584_YO<?, ?> ... c02584_YOArray) {
        for (C02584_YO<?, ?> c02584_YO : c02584_YOArray) {
            if (c02584_YO == null) continue;
            this.elements.add(c02584_YO);
        }
        return this;
    }

    public C04238_alp<V> ae(List<C02584_YO<?, ?>> list) {
        for (C02584_YO<?, ?> c02584_YO : list) {
            if (c02584_YO == null) continue;
            this.elements.add(c02584_YO);
        }
        return this;
    }

    @Deprecated
    public C04238_alp<V> a(boolean bl, String string, C06310_zu<?> c06310_zu) {
        if (bl) {
            return this.c(string, c06310_zu);
        }
        return this;
    }

    @Deprecated
    public C04238_alp<V> c(String string, C06310_zu<?> c06310_zu) {
        this.elements.add(new C02587_YR.N03483_d(string, c06310_zu));
        return this;
    }

    @Deprecated
    public C04238_alp<V> L(C06310_zu<?> c06310_zu) {
        this.c("", c06310_zu);
        return this;
    }
}

