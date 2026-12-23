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
import net.badlion.a.C01457_DA;
import net.badlion.a.C01458_DB;
import net.badlion.a.C01461_DE;
import net.badlion.a.C01484_Db;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01508_Dz<T>
extends C01484_Db<T, C01508_Dz<T>> {
    private T[] values;

    public C01508_Dz(T t, T[] TArray) {
        this(t, TArray, null);
    }

    public C01508_Dz(T t, T[] TArray, C07049_cx<T> c07049_cx) {
        this(t, TArray, c07049_cx, new C01457_DA());
    }

    public C01508_Dz(T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        super(t, (String)function.apply(t), c07049_cx, function);
        this.values = TArray;
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
        this.DB();
        super.init();
    }

    public void b(T[] TArray) {
        this.values = TArray;
        this.Dv();
        this.DB();
        this.Bl();
    }

    private void DB() {
        int n = 0;
        for (T t : this.values) {
            C01461_DE c01461_DE = (C01461_DE)new C01461_DE<T>(t, new C01458_DB(this)).s(this.nk().Ky(), this.nl().Ky());
            if (t instanceof C01488_Df) {
                c01461_DE.y((C06310_zu<?>)((C01328_Ae)((C01328_Ae)new C01328_Ae(((C01488_Df)t).getTexture()).bT("dropdown-segment-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH));
            }
            c01461_DE.y((C06310_zu<?>)((C01331_Ah)((C01331_Ah)new C01331_Ah((String)this.YJ.apply(t)).bT("dropdown-segment-text")).b(this.nl())).aH(6));
            if (n == 0) {
                c01461_DE.bT("dropdown-segment-top");
            } else if (n == this.values.length - 1) {
                c01461_DE.bT("dropdown-segment-bottom");
            }
            this.a(c01461_DE);
            ++n;
        }
    }
}

