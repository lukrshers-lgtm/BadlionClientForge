/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01461_DE;
import net.badlion.a.C01484_Db;
import net.badlion.a.C01487_De;
import net.badlion.a.C01506_Dx;
import net.badlion.a.C01507_Dy;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01505_Dw<T>
extends C01484_Db<T, C01505_Dw<T>> {
    private final List<N02264_a<T>> values = new ArrayList<N02264_a<T>>();

    public C01505_Dw(T t) {
        this(t, null);
    }

    public C01505_Dw(T t, C07049_cx<T> c07049_cx) {
        this(t, c07049_cx, new C01506_Dx());
    }

    public C01505_Dw(T t, C07049_cx<T> c07049_cx, Function<T, String> function) {
        super(t, (String)function.apply(t), c07049_cx, function);
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
        int n = 0;
        for (N02264_a<T> n02264_a : this.values) {
            Object t = n02264_a.acK;
            C01461_DE c01461_DE = (C01461_DE)((C01461_DE)new C01461_DE(t, new C01507_Dy(this)).s(this.nk().Ky(), this.nl().Ky())).d(new C06310_zu[]{((C01331_Ah)((C01331_Ah)new C01331_Ah((String)this.YJ.apply(t)).bT("dropdown-segment-text")).b(this.nl())).aH(6), ((C01312_AO)((C01312_AO)new C01312_AO(n02264_a.acL).bT("dropdown-segment-btn")).f(n02264_a.acM)).aH(6)});
            if (n == 0) {
                c01461_DE.bT("dropdown-segment-top");
            } else if (n == this.values.size() - 1) {
                c01461_DE.bT("dropdown-segment-bottom");
            }
            this.a(c01461_DE);
            ++n;
        }
        super.init();
    }

    public C01505_Dw<T> a(T t, String string, C01343_At.N02094_a n02094_a) {
        this.values.add(new N02264_a<T>(t, string, n02094_a));
        return this;
    }

    public void clean() {
        this.values.clear();
        for (C01487_De c01487_De : this.Df()) {
            this.acp.x(c01487_De);
        }
        this.Dv();
    }

    private static class N02264_a<T> {
        public T acK;
        public String acL;
        public C01343_At.N02094_a acM;

        public N02264_a(T t, String string, C01343_At.N02094_a n02094_a) {
            this.acK = t;
            this.acL = string;
            this.acM = n02094_a;
        }
    }
}

