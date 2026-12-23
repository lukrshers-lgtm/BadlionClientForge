/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04661_ato;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04665_ats
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04661_ato bZg;

    C04665_ats(C04661_ato c04661_ato) {
        this.bZg = c04661_ato;
    }

    public void g(MutableBoolean mutableBoolean) {
        C04661_ato.a(this.bZg).getGraphicModeSettings().jq().setValue(mutableBoolean.getValue());
        C05125_db.jn.clearCache();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

