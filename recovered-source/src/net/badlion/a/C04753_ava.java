/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04697_auX;

final class C04753_ava
implements Comparator<C04697_auX> {
    C04753_ava() {
    }

    public int a(C04697_auX c04697_auX, C04697_auX c04697_auX2) {
        return Long.compare(c04697_auX2.getTimestamp(), c04697_auX.getTimestamp());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C04697_auX)object, (C04697_auX)object2);
    }
}

