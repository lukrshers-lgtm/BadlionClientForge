/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05679_nz;
import net.badlion.clientcommon.util.C07049_cx;

class C05628_nA
implements C07049_cx<String> {
    final /* synthetic */ C05679_nz He;

    C05628_nA(C05679_nz c05679_nz) {
        this.He = c05679_nz;
    }

    public void av(String string) {
        C05679_nz.a(this.He).rE();
        C05679_nz.b(this.He);
        C05679_nz.a(this.He).l(C05679_nz.a(this.He, string));
        C05679_nz.a(this.He).k(this.He);
        C05679_nz.a(this.He).Bl();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

