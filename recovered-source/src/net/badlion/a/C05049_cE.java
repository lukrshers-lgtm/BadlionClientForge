/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Callable;
import net.badlion.a.C05048_cD;
import net.badlion.a.C05092_cv;

class C05049_cE
implements Callable {
    final /* synthetic */ C05092_cv ii;
    final /* synthetic */ C05048_cD ij;

    C05049_cE(C05048_cD c05048_cD, C05092_cv c05092_cv) {
        this.ij = c05048_cD;
        this.ii = c05092_cv;
    }

    public String call() {
        return this.ii.getClass().getName();
    }
}

