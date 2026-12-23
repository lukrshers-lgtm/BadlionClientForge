/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05298_gp;
import net.badlion.clientcommon.mods.render.C06742_cN;
import net.badlion.clientcommon.util.C07049_cx;

class C06744_cP
implements C07049_cx<String> {
    final /* synthetic */ C06742_cN ceD;

    C06744_cP(C06742_cN c06742_cN) {
        this.ceD = c06742_cN;
    }

    public void av(String string) {
        C06742_cN.a(this.ceD, string);
        C06742_cN.a(this.ceD, new C05298_gp(string));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

