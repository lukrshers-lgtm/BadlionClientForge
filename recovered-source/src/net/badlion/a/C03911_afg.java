/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03906_afb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03911_afg
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03906_afb baY;

    C03911_afg(C03906_afb c03906_afb) {
        this.baY = c03906_afb;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

