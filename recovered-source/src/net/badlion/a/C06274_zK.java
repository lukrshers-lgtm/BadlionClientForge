/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C06273_zJ;

class C06274_zK
implements C06273_zJ.N07670_b {
    final /* synthetic */ C06273_zJ WX;

    C06274_zK(C06273_zJ c06273_zJ) {
        this.WX = c06273_zJ;
    }

    @Override
    public List<String> get() {
        if (C06273_zJ.a(this.WX) == null) {
            return Collections.emptyList();
        }
        return C06273_zJ.a(this.WX).BB().dB(false);
    }
}

