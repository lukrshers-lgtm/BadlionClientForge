/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06310_zu;

public class C01455_Cz<T extends C01455_Cz<T>>
extends C06310_zu<T> {
    Runnable abe;

    public C01455_Cz(Runnable runnable) {
        this.abe = runnable;
    }

    @Override
    public void nQ() {
        super.nQ();
        if (this.abe != null) {
            this.abe.run();
        }
    }
}

