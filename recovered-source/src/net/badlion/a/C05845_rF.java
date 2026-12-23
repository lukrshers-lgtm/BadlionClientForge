/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05844_rE;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C05845_rF
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C05844_rE Mv;

    C05845_rF(C05844_rE c05844_rE) {
        this.Mv = c05844_rE;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

