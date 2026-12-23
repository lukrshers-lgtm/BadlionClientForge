/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04795_awP;

final class C04792_awM
implements Comparator<C04795_awP> {
    C04792_awM() {
    }

    public int a(C04795_awP c04795_awP, C04795_awP c04795_awP2) {
        String string = c04795_awP.bkP();
        String string2 = c04795_awP2.bkP();
        return string2.compareTo(string);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C04795_awP)object, (C04795_awP)object2);
    }
}

