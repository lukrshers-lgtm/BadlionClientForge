/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03177_aJX;
import net.badlion.a.C03234_aKb;
import net.badlion.a.C03236_aKd;
import net.badlion.a.C03240_aKh;
import net.badlion.a.C03241_aKi;

public abstract class C03178_aJY<T extends C03241_aKi<?, ?>, I> {
    private final C03240_aKh<T> cKi;
    private final C03234_aKb<T> cKj;

    public C03178_aJY(C03240_aKh<T> c03240_aKh, C03234_aKb<T> c03234_aKb) {
        this.cKi = c03240_aKh;
        this.cKj = c03234_aKb;
    }

    public C03177_aJX<I> mK(String string) {
        List<T> list = this.cKi.mI(string);
        C03236_aKd<T> c03236_aKd = this.cKj.aQ(list);
        return new C03177_aJX<I>(this.a(c03236_aKd));
    }

    protected abstract List<I> a(C03236_aKd<T> var1);
}

