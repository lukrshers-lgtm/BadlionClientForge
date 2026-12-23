/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01460_DD;
import net.badlion.a.C01487_De;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01493_Dk;
import net.badlion.a.C01494_Dl;
import net.badlion.clientcommon.util.C07049_cx;

public class C01492_Dj<T>
extends C01489_Dg<T> {
    public C01492_Dj(String string, T t, T[] TArray) {
        this(string, t, TArray, null);
    }

    public C01492_Dj(String string, T t, T[] TArray, C07049_cx<T> c07049_cx) {
        this(string, t, TArray, c07049_cx, null);
    }

    public C01492_Dj(String string, T t, T[] TArray, C07049_cx<T> c07049_cx, Function<T, String> function) {
        super(string, t, TArray, c07049_cx, function);
    }

    @Override
    public void setTitle(String string) {
    }

    @Override
    protected C01487_De<T, ?> j(T t) {
        return (C01487_De)new C01460_DD<T>(t, new C01494_Dl(this)).l(new C01493_Dk(this, t)).s(this.nk().Ky(), this.nl().Ky());
    }
}

