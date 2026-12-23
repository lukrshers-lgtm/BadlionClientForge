/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01440_Ck;
import net.badlion.clientcommon.util.C07040_co;

class C01442_Cm
implements C07040_co<String> {
    final /* synthetic */ int aay;
    final /* synthetic */ C01440_Ck aax;

    C01442_Cm(C01440_Ck c01440_Ck, int n) {
        this.aax = c01440_Ck;
        this.aay = n;
    }

    @Override
    public String get() {
        return C01440_Ck.b(this.aax).R(this.aay).getName();
    }
}

