/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03264_aLE;
import net.badlion.a.C03270_aLK;
import net.badlion.a.C03341_aMc;
import net.badlion.clientcommon.util.C07040_co;

class C03265_aLF
implements C07040_co<C03264_aLE.N04298_a> {
    final /* synthetic */ C03264_aLE cOc;

    C03265_aLF(C03264_aLE c03264_aLE) {
        this.cOc = c03264_aLE;
    }

    public C03264_aLE.N04298_a bFK() {
        C03270_aLK c03270_aLK = C03341_aMc.b("color.properties", C03270_aLK.class);
        if (c03270_aLK != null) {
            return c03270_aLK.cOz.get();
        }
        return C03264_aLE.N04298_a.VANILLA;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.bFK();
    }
}

