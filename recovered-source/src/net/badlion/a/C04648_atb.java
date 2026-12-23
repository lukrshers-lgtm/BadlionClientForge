/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C04647_ata;
import net.badlion.a.C05125_db;

class C04648_atb
implements Function<C02442_Vf, C03840_aeO> {
    final /* synthetic */ C04647_ata bYs;

    C04648_atb(C04647_ata c04647_ata) {
        this.bYs = c04647_ata;
    }

    public C03840_aeO f(C02442_Vf c02442_Vf) {
        return new C03840_aeO(C05125_db.minecraft.UX().b(c02442_Vf));
    }

    public /* synthetic */ Object apply(Object object) {
        return this.f((C02442_Vf)object);
    }
}

