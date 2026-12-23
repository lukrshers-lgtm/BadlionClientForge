/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03241_aKi;

public class C03233_aKa<T extends C03241_aKi<?, ?>> {
    T cKk;
    List<T> cKl;
    int cKm;

    public T bDK() {
        return this.cKk;
    }

    public T iM(int n) {
        return (T)((C03241_aKi)this.cKl.get(n));
    }

    public int bDL() {
        return this.cKl.size();
    }

    public int bDM() {
        return this.cKm;
    }
}

