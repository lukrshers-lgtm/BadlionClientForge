/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02595_YZ;
import net.badlion.a.C02660_Zl;
import net.badlion.clientcommon.util.C07049_cx;

class C02651_Zc
implements C07049_cx<Boolean> {
    final /* synthetic */ C02660_Zl aSk;
    final /* synthetic */ C02595_YZ aSn;

    C02651_Zc(C02595_YZ c02595_YZ, C02660_Zl c02660_Zl) {
        this.aSn = c02595_YZ;
        this.aSk = c02660_Zl;
    }

    public void f(Boolean bl) {
        C02595_YZ.aoA().update(bl);
        if (this.aSk.aoP() != null) {
            this.aSk.aoP().update(bl);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

