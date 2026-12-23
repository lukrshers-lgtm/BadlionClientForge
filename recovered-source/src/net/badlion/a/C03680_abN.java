/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03679_abM;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03680_abN
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03679_abM aUZ;

    C03680_abN(C03679_abM c03679_abM) {
        this.aUZ = c03679_abM;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.getInstance().fc().invalidateAll();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

