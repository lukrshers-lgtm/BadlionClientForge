/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02589_YT;
import net.badlion.a.C02660_Zl;
import net.badlion.clientcommon.util.C07049_cx;

class C02592_YW
implements C07049_cx<Boolean> {
    final /* synthetic */ C02660_Zl aSk;
    final /* synthetic */ C02589_YT aSj;

    C02592_YW(C02589_YT c02589_YT, C02660_Zl c02660_Zl) {
        this.aSj = c02589_YT;
        this.aSk = c02660_Zl;
    }

    public void f(Boolean bl) {
        C02589_YT.aoA().update(bl);
        if (this.aSk.aoP() != null) {
            this.aSk.aoP().update(bl);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

