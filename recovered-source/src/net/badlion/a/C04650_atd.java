/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C04647_ata;

class C04650_atd
implements Comparator<C03840_aeO> {
    final /* synthetic */ C04647_ata bYs;

    C04650_atd(C04647_ata c04647_ata) {
        this.bYs = c04647_ata;
    }

    public int a(C03840_aeO c03840_aeO, C03840_aeO c03840_aeO2) {
        return Integer.compare(C04647_ata.a(this.bYs, c03840_aeO2), C04647_ata.a(this.bYs, c03840_aeO));
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03840_aeO)object, (C03840_aeO)object2);
    }
}

