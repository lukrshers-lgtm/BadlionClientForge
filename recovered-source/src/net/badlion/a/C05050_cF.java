/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Callable;
import net.badlion.a.C05047_cC;
import net.badlion.a.C05092_cv;

class C05050_cF
implements Callable {
    final /* synthetic */ C05092_cv ii;
    final /* synthetic */ C05047_cC ih;

    C05050_cF(C05047_cC c05047_cC, C05092_cv c05092_cv) {
        this.ih = c05047_cC;
        this.ii = c05092_cv;
    }

    public String call() {
        return this.ii.getClass().getName();
    }
}

