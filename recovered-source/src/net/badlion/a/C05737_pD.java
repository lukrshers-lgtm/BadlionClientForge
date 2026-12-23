/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01656_Go;
import net.badlion.a.C05784_py;

class C05737_pD
implements C01343_At.N02094_a {
    final /* synthetic */ C01656_Go Kr;
    final /* synthetic */ C05784_py Kq;

    C05737_pD(C05784_py c05784_py, C01656_Go c01656_Go) {
        this.Kq = c05784_py;
        this.Kr = c01656_Go;
    }

    @Override
    public void onClick() {
        this.Kq.close();
        this.Kr.EX().connect();
    }
}

