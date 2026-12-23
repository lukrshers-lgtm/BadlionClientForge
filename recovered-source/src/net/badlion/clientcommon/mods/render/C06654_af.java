/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06621_Z;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06654_af
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06621_Z cbb;

    C06654_af(C06621_Z c06621_Z) {
        this.cbb = c06621_Z;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
        C06621_Z.e(this.cbb).update(null);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

