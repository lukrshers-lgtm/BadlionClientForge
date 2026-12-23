/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01397_Bu;
import net.badlion.a.C02882_aDu;
import net.badlion.a.C05446_je;
import net.badlion.clientcommon.util.C07049_cx;

class C05453_jl
implements C07049_cx<Boolean> {
    final /* synthetic */ C02882_aDu BG;
    final /* synthetic */ C01397_Bu BH;
    final /* synthetic */ C05446_je BD;

    C05453_jl(C05446_je c05446_je, C02882_aDu c02882_aDu, C01397_Bu c01397_Bu) {
        this.BD = c05446_je;
        this.BG = c02882_aDu;
        this.BH = c01397_Bu;
    }

    public void f(Boolean bl) {
        for (C01397_Bu c01397_Bu : this.BD.BB) {
            c01397_Bu.setSelected(false);
        }
        this.BD.BC = this.BG;
        this.BH.setSelected(true);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

