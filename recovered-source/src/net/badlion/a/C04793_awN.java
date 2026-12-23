/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04795_awP;

final class C04793_awN
implements Comparator<C04795_awP> {
    C04793_awN() {
    }

    public int a(C04795_awP c04795_awP, C04795_awP c04795_awP2) {
        return c04795_awP.total - c04795_awP2.total;
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C04795_awP)object, (C04795_awP)object2);
    }
}

