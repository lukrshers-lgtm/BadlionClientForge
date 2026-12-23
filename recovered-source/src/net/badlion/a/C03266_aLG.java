/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C03264_aLE;
import net.badlion.a.C03345_aMg;
import net.badlion.clientcommon.util.C07040_co;

class C03266_aLG
implements C07040_co<List<C03345_aMg>> {
    final /* synthetic */ C03264_aLE cOc;

    C03266_aLG(C03264_aLE c03264_aLE) {
        this.cOc = c03264_aLE;
    }

    @Override
    public List<C03345_aMg> get() {
        return Collections.singletonList(new C03345_aMg("minecraft:" + this.cOc.bGs().getFileName(), null));
    }
}

