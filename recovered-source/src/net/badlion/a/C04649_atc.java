/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C04647_ata;

class C04649_atc
implements Predicate<C02442_Vf> {
    final /* synthetic */ C04647_ata bYs;

    C04649_atc(C04647_ata c04647_ata) {
        this.bYs = c04647_ata;
    }

    public boolean g(C02442_Vf c02442_Vf) {
        return c02442_Vf.aam();
    }

    public /* synthetic */ boolean apply(Object object) {
        return this.g((C02442_Vf)object);
    }
}

