/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03992_ahH;
import net.badlion.a.C04031_ahu;

class C04032_ahv
implements Comparator<C03992_ahH> {
    final /* synthetic */ C04031_ahu bfC;

    C04032_ahv(C04031_ahu c04031_ahu) {
        this.bfC = c04031_ahu;
    }

    public int a(C03992_ahH c03992_ahH, C03992_ahH c03992_ahH2) {
        return Long.compare(c03992_ahH.aBc().getTime(), c03992_ahH2.aBc().getTime());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03992_ahH)object, (C03992_ahH)object2);
    }
}

