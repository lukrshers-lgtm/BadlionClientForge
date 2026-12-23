/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06639_aQ;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06640_aR
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06639_aQ cbQ;

    C06640_aR(C06639_aQ c06639_aQ) {
        this.cbQ = c06639_aQ;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.getValue().booleanValue()) {
            this.cbQ.H(230, 1, 180, 30);
        } else {
            this.cbQ.H(230, 2, 180, 45);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

