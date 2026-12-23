/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03263_aLD;
import net.badlion.a.C03264_aLE;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07040_co;

class C03268_aLI
implements C07040_co<C06908_U> {
    final /* synthetic */ C03264_aLE cOc;

    C03268_aLI(C03264_aLE c03264_aLE) {
        this.cOc = c03264_aLE;
    }

    public C06908_U bFL() {
        C03264_aLE.N04298_a n04298_a = (C03264_aLE.N04298_a)((Object)C03264_aLE.a(this.cOc).get());
        if (n04298_a == C03264_aLE.N04298_a.VANILLA) {
            Integer n = this.cOc.iW(127 + 127 * C03264_aLE.b(this.cOc));
            if (n == null) {
                return null;
            }
            int n2 = n >> 16 & 0xFF;
            int n3 = n >> 8 & 0xFF;
            int n4 = n & 0xFF;
            return new C06908_U(n2, n3, n4);
        }
        if (n04298_a == C03264_aLE.N04298_a.GRID) {
            return this.cOc.b(C03263_aLD.cNP, 0, 64, 0);
        }
        return null;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.bFL();
    }
}

