/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03997_ahM;
import net.badlion.a.C03999_ahO;

public abstract class C03996_ahL<T>
implements C03999_ahO<T> {
    private final C03997_ahM<T> bfh;
    private final boolean bfO;
    private final double bfP;

    public C03996_ahL(C03997_ahM<T> c03997_ahM, boolean bl) {
        this(c03997_ahM, bl, Double.NaN);
    }

    public C03996_ahL(C03997_ahM<T> c03997_ahM, boolean bl, double d2) {
        this.bfh = c03997_ahM;
        this.bfO = bl;
        this.bfP = d2;
    }

    @Override
    public C03997_ahM<T> aBw() {
        return this.bfh;
    }

    @Override
    public boolean aBx() {
        return this.bfO;
    }

    @Override
    public double aBy() {
        return this.bfP;
    }
}

