/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01459_DC;
import net.badlion.a.C01484_Db;
import net.badlion.a.C01487_De;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01490_Dh;
import net.badlion.a.C01491_Di;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01489_Dg<T>
extends C01484_Db<T, C01489_Dg<T>> {
    private T[] values;

    public C01489_Dg(T t, T[] TArray) {
        this(t, TArray, null);
    }

    public C01489_Dg(T t, T[] TArray, C07049_cx<T> c07049_cx) {
        this(t, TArray, c07049_cx, new C01490_Dh());
    }

    public C01489_Dg(T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        this((String)function.apply(t), t, TArray, c07049_cx, function);
    }

    public C01489_Dg(T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function, boolean bl) {
        this((String)function.apply(t), t, TArray, c07049_cx, function, bl);
    }

    public C01489_Dg(String string, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        this(string, t, TArray, c07049_cx, function, false);
    }

    public C01489_Dg(String string, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function, boolean bl) {
        super(t, string, c07049_cx, function, bl);
        this.values = TArray;
        this.acp.bT("lite-dropdown-sub");
        this.aco.bT("lite-dropdown-title");
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
        this.DB();
        super.init();
    }

    @Override
    public void bX(boolean bl) {
        super.bX(bl);
        if (bl) {
            this.bT("lite-dropdown-open");
        } else {
            this.bU("lite-dropdown-open");
        }
    }

    public void b(T[] TArray) {
        this.values = TArray;
        this.Dv();
        this.DB();
        this.Bl();
    }

    protected C01487_De<T, ?> j(T t) {
        return (C01487_De)new C01459_DC<T>(t, new C01491_Di(this)).s(this.nk().Ky(), this.nl().Ky());
    }

    private void DB() {
        int n = 0;
        for (T t : this.values) {
            C01487_De<T, ?> c01487_De = this.j(t);
            if (t instanceof C01488_Df && !this.act) {
                c01487_De.y((C06310_zu<?>)((C01328_Ae)((C01328_Ae)new C01328_Ae(((C01488_Df)t).getTexture()).bT("lite-dropdown-segment-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH));
            }
            c01487_De.y((C06310_zu<?>)((C01331_Ah)((C01331_Ah)new C01331_Ah((String)this.YJ.apply(t)).bT("lite-dropdown-segment-text")).b(this.nl())).aH(6));
            if (n == this.values.length - 1) {
                c01487_De.bT("lite-dropdown-segment-bottom");
            }
            this.a(c01487_De);
            ++n;
        }
    }
}

