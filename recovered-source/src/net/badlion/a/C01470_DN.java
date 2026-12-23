/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01469_DM;
import net.badlion.a.C02572_YC;
import net.badlion.a.C05333_hX;
import net.badlion.clientcommon.util.C07040_co;

class C01470_DN
implements C07040_co<Boolean> {
    final /* synthetic */ C05333_hX acZ;
    final /* synthetic */ C02572_YC Md;
    final /* synthetic */ C01469_DM ada;

    C01470_DN(C01469_DM c01469_DM, C05333_hX c05333_hX, C02572_YC c02572_YC) {
        this.ada = c01469_DM;
        this.acZ = c05333_hX;
        this.Md = c02572_YC;
    }

    public Boolean oX() {
        return this.acZ.pm() == this.Md;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

