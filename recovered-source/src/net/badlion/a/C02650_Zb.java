/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02595_YZ;
import net.badlion.a.C02661_Zm;
import net.badlion.clientcommon.util.C07049_cx;

class C02650_Zb
implements C07049_cx<Boolean> {
    final /* synthetic */ C02661_Zm aSi;
    final /* synthetic */ C02595_YZ aSn;

    C02650_Zb(C02595_YZ c02595_YZ, C02661_Zm c02661_Zm) {
        this.aSn = c02595_YZ;
        this.aSi = c02661_Zm;
    }

    public void f(Boolean bl) {
        C02595_YZ.aoA().update(bl);
        this.aSi.aoP().update(bl);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

