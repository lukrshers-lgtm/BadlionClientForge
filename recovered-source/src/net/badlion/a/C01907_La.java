/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C01849_KV;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03026_aGf;

class C01907_La
implements Comparator<C03022_aGb> {
    final /* synthetic */ C01849_KV aqT;

    C01907_La(C01849_KV c01849_KV) {
        this.aqT = c01849_KV;
    }

    public int a(C03022_aGb c03022_aGb, C03022_aGb c03022_aGb2) {
        if (c03022_aGb.bxp() == C03026_aGf.OFFLINE && c03022_aGb2.bxp() != C03026_aGf.OFFLINE) {
            return 1;
        }
        if (c03022_aGb.bxp() != C03026_aGf.OFFLINE && c03022_aGb2.bxp() == C03026_aGf.OFFLINE) {
            return -1;
        }
        return c03022_aGb.getUsername().compareTo(c03022_aGb2.getUsername());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03022_aGb)object, (C03022_aGb)object2);
    }
}

