/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02589_YT;
import net.badlion.a.C02661_Zm;
import net.badlion.clientcommon.util.C07049_cx;

class C02591_YV
implements C07049_cx<Boolean> {
    final /* synthetic */ C02661_Zm aSi;
    final /* synthetic */ C02589_YT aSj;

    C02591_YV(C02589_YT c02589_YT, C02661_Zm c02661_Zm) {
        this.aSj = c02589_YT;
        this.aSi = c02661_Zm;
    }

    public void f(Boolean bl) {
        C02589_YT.aoA().update(bl);
        C07049_cx<Boolean> c07049_cx = this.aSi.aoP();
        if (c07049_cx != null) {
            c07049_cx.update(bl);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

