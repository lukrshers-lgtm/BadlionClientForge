/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02717_aAo;

final class C06199_xp
implements Comparator<C02717_aAo> {
    C06199_xp() {
    }

    public int a(C02717_aAo c02717_aAo, C02717_aAo c02717_aAo2) {
        return c02717_aAo.getName().compareToIgnoreCase(c02717_aAo2.getName());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02717_aAo)object, (C02717_aAo)object2);
    }
}

