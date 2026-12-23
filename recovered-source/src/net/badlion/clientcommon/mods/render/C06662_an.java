/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.util.C07049_cx;

class C06662_an
implements C07049_cx<String> {
    final /* synthetic */ C06621_Z cbb;

    C06662_an(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    public void av(String string) {
        C06621_Z.c(this.cbb, string);
        C06621_Z.e(this.cbb).update(null);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

