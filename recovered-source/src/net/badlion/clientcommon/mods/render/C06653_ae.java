/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C04709_auj;
import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.util.C07049_cx;

class C06653_ae
implements C07049_cx<C04709_auj> {
    final /* synthetic */ C06621_Z cbb;

    C06653_ae(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    public void a(C04709_auj c04709_auj) {
        C06621_Z.a(this.cbb, c04709_auj);
        C06621_Z.e(this.cbb).update(null);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C04709_auj)((Object)object));
    }
}

