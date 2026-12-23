/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04861_axc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C04862_axd
implements C07049_cx<Float> {
    final /* synthetic */ C04861_axc clx;

    C04862_axd(C04861_axc c04861_axc) {
        this.clx = c04861_axc;
    }

    public void a(Float f) {
        C05125_db.jA.cq((int)(1024.0f * f.floatValue()));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((Float)object);
    }
}

