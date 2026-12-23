/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03943_agL;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03996_ahL;
import net.badlion.a.C03997_ahM;

class C03944_agM
extends C03996_ahL<C03979_agv> {
    final /* synthetic */ C03943_agL bej;

    C03944_agM(C03943_agL c03943_agL, C03997_ahM c03997_ahM, boolean bl, double d) {
        this.bej = c03943_agL;
        super(c03997_ahM, bl, d);
    }

    public double b(C03979_agv c03979_agv) {
        return c03979_agv.aAd();
    }

    @Override
    public C03979_agv a(C03979_agv c03979_agv, double d) {
        return new C03979_agv((float)d, c03979_agv.aAe(), c03979_agv.aAf());
    }

    @Override
    public /* synthetic */ double E(Object object) {
        return this.b((C03979_agv)((Object)object));
    }
}

