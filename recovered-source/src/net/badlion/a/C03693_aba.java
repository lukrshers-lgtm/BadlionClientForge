/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03637_aaX;
import net.badlion.clientcommon.mods.render.crosshair.C06776_b;
import net.badlion.clientcommon.util.C07049_cx;

class C03693_aba
implements C07049_cx<C06776_b> {
    final /* synthetic */ C03637_aaX aUB;

    C03693_aba(C03637_aaX c03637_aaX) {
        this.aUB = c03637_aaX;
    }

    public void d(C06776_b c06776_b) {
        C03637_aaX.c(this.aUB).setValue(C03637_aaX.a(this.aUB, c06776_b));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C06776_b)((Object)object));
    }
}

